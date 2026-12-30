package gov.epa.exp_data_gathering.parse.QSAR_ToolBox;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.commons.text.WordUtils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import gov.epa.QSAR.utilities.JsonUtilities;
import gov.epa.api.ExperimentalConstants;
import gov.epa.exp_data_gathering.parse.BCFUtilities;
import gov.epa.exp_data_gathering.parse.BiodegradationPropertyValues;
import gov.epa.exp_data_gathering.parse.ChemicalNameFixer;
import gov.epa.exp_data_gathering.parse.EstimateParser;
import gov.epa.exp_data_gathering.parse.EstimateParser.Estimate;
import gov.epa.exp_data_gathering.parse.ExcelSourceReader;
import gov.epa.exp_data_gathering.parse.ExperimentalRecord;
import gov.epa.exp_data_gathering.parse.LiteratureSource;
import gov.epa.exp_data_gathering.parse.ParameterValue;
import gov.epa.exp_data_gathering.parse.Parse;
import gov.epa.exp_data_gathering.parse.ParseUtilities;
import gov.epa.exp_data_gathering.parse.PublicSource;
import gov.epa.exp_data_gathering.parse.TextUtilities;
import gov.epa.exp_data_gathering.parse.UnitConverter;
import gov.epa.exp_data_gathering.parse.EChemPortal.RecordEChemPortal;
import gov.epa.exp_data_gathering.parse.EChemPortal.RecordEChemPortal.RecordDegradation;
import gov.epa.ghs_data_gathering.Utilities.Utilities;

public class RecordQSAR_ToolBox {

	public static String sourceName="QSAR_Toolbox";
	public Integer Row;
	public String Chemical_Number;
	public String RecordNumber;
	public String CAS_Number;
	public String Chemical_name_s;

	public String SMILES;
	public String Molecular_formula;
	public String Predefined_substance_type;
	public String Additional_Ids;
	public String Identity;
	public String CAS_SMILES_relation;
	public String Comment;
	public String EndpointPath;
	public String Database;
	public String URL;
	public String Strain;

	public String Endpoint;
	public String Endpoint_other;
	public String Endpoint_type;

	public String Calculation_basis;
	public String Calculation_basis_other;

	public String Basis_for_the_BCF;
	public String Basis_for_the_BCF_other;

	public String Test_type;
	public String Conclusions;
	public String Reliability;
	public String Purpose_flag;
	public String GLP_compliance;
	public String Test_guideline;
	public String Study_result_type;
	public String Applied_transforms;
	public String Harmonized_Template;
	public String Qualifier_of_guideline;
	public String Route_of_administration;
	public String Test_organisms_species;
	public String Substance_Test_material_equality;
	public String APPLICANT_S_SUMMARY_AND_CONCLUSION_executive_summary;
	public String Assigned_SMILES;

	public String Year;
	public String Year_0;
	public String Year_1;
	public String Year_2;
	public String Year_3;
	public String Year_4;
	public String Year_5;
	public String Year_6;
	public String Year_7;
	public String Year_8;
	public String Year_9;
	public String Year_10;
	public String Year_11;
	public String Year_12;
	public String Year_13;
	public String Year_14;
	public String Year_15;
	public String Year_16;
	public String Year_17;
	public String Year_18;
	public String Year_19;

	public String Title;
	public String Title_0;
	public String Title_1;
	public String Title_2;
	public String Title_3;
	public String Title_4;
	public String Title_5;
	public String Title_6;
	public String Title_7;
	public String Title_8;
	public String Title_9;
	public String Title_10;
	public String Title_11;
	public String Title_12;
	public String Title_13;
	public String Title_14;
	public String Title_15;
	public String Title_16;
	public String Title_17;
	public String Title_18;
	public String Title_19;

	public String Strain_other;
	public String Test_type_other;
	public String Test_guideline_other;

	public String Authors_or_transferred_reference;
	public String Author_s_or_transferred_reference_0;
	public String Author_s_or_transferred_reference_1;
	public String Author_s_or_transferred_reference_2;
	public String Author_s_or_transferred_reference_3;
	public String Author_s_or_transferred_reference_4;
	public String Author_s_or_transferred_reference_5;
	public String Author_s_or_transferred_reference_6;

	public String Bibliographic_source;
	public String Bibliographic_source_0;
	public String Bibliographic_source_1;
	public String Bibliographic_source_2;
	public String Bibliographic_source_3;
	public String Bibliographic_source_4;
	public String Bibliographic_source_5;
	public String Bibliographic_source_6;

	public String Year_20;
	public String Title_20;
	public String Bibliographic_source_20;
	public String Author_s_or_transferred_reference_20;

	public String Type_of_inhalation_exposure;
	public String Route_of_administration_original;
	public String Type_of_coverage;
	public String Author_s_or_transferred_reference;

	public String Test_guideline_0;
	public String Test_guideline_1;
	public String Test_guideline_2;
	public String Test_guideline_3;
	public String Test_guideline_4;
	public String Test_guideline_5;
	public String Test_guideline_6;
	public String Test_guideline_7;

	public String Test_guideline_other_0;
	public String Test_guideline_other_1;
	public String Test_guideline_other_2;
	public String Test_guideline_other_3;
	public String Test_guideline_other_4;
	public String Test_guideline_other_5;
	public String Test_guideline_other_6;
	public String Test_guideline_other_7;

	public String Qualifier_of_guideline_0;
	public String Qualifier_of_guideline_1;
	public String Qualifier_of_guideline_2;
	public String Qualifier_of_guideline_3;
	public String Qualifier_of_guideline_4;
	public String Qualifier_of_guideline_5;
	public String Qualifier_of_guideline_6;
	public String Qualifier_of_guideline_7;

	public String Decomposition;

	public String TestMaterialIsNull;

	public String Any_other_information_on_results_incl_tables;
	public String Test_organisms_species_other;
	public String Type_of_inhalation_exposure_other;
	public String Route_of_administration_other;
	public String Type_of_coverage_other;
	public String Route_of_administration_other_original;

	public String Duration_MinValue;
	public String Duration_MeanValue;
	public String Duration_MaxValue;

	public String Duration_MaxQualifier;
	public String Duration_MinQualifier;
	public String Duration_Qualifier;

	public String Duration;
	public String Duration_Unit;

	public String Duration_of_test_contact_time_MeanValue;
	public String Duration_of_test_contact_time_Qualifier;
	public String Duration_of_test_contact_time_Unit;
	public String Duration_of_test_contact_time_Scale;
	public String Duration_of_test_contact_time_MinValue;
	public String Duration_of_test_contact_time_MinQualifier;
	public String Duration_of_test_contact_time_MaxValue;
	public String Duration_of_test_contact_time_MaxQualifier;
	public String Duration_Scale;

	public String Oxygen_conditions;
	public String Details_on_results;
	public String Oxygen_conditions_other;

	public String Unit_details;
	public String Qualifier;// always duplicative of Value_Qualifier?
	public String Value_MeanValue;
	public String Value_Qualifier;
	public String Value_Unit;
	public String Value_Scale;
	public String Value_MinValue;
	public String Value_MinQualifier;
	public String Value_MaxValue;
	public String Value_MaxQualifier;
	public String Original_value_MeanValue;
	public String Original_value_Qualifier;
	public String Original_value_Unit;
	public String Original_value_Scale;
	public String Original_value_MinValue;
	public String Original_value_MinQualifier;
	public String Original_value_MaxValue;
	public String Original_value_MaxQualifier;

	// Echa reach skin sensitization
	public String Organ;
	public String Type_of_method;
	public String Assay;
	public String Assay_original;
	public String Interpretation_of_results;
	public String Interpretation_of_results_other;
	public String Route_Of_Challenge_Exposure;
	public String Route_Of_Induction_Exposure;
	public String Assay_other;
	public String Route_Of_Challenge_Exposure_other;
	public String Route_Of_Induction_Exposure_other;

	// Extra info for skin sensitization:
	public String Author;
	public String Comments;
	public String Identity_in_file;
	public String Institution_and_country;
	public String Test_method_Data_source;
	public String Reference_source;
	public String Record_ID;
	public String Test_guideline_qualifier;
	public String Type_of_method_detail_if_other;
	public String Test_guideline_detail_if_other;
	public String Test_guideline_qualifier_detail;
	public String Test_organisms_species_detail_if_other;

	// BCF
	public String Type;
	public String Reliability_score;
	public String pH;
	public String Temperature;
	public String Statistics;
	public String Water_type;
	public String Superclass;
	public String Species_common_name;
	public String BCFss_lipid_MeanValue;
	public String BCFss_lipid_Unit;
	public String Exposure_concentration_MeanValue;
	public String Tissue_analyzed;

	// physchem properties
	public String PH_MeanValue;
	public String PH_Qualifier;
	public String PH_Scale;
	public String PH_MinValue;
	public String PH_MinQualifier;
	public String PH_MaxValue;
	public String PH_MaxQualifier;

	public String Temperature_MeanValue;
	public String Temperature_Qualifier;
	public String Temperature_Unit;
	public String Temperature_Scale;

	public String Atmospheric_pressure_MeanValue;
	public String Atmospheric_pressure_Qualifier;
	public String Atmospheric_pressure_Unit;
	public String Atmospheric_pressure_Scale;
	public String Atmospheric_pressure_MinValue;
	public String Atmospheric_pressure_MinQualifier;
	public String Atmospheric_pressure_MaxValue;
	public String Atmospheric_pressure_MaxQualifier;

	public String Atmospheric_Pressure_MeanValue;
	public String Atmospheric_Pressure_Qualifier;
	public String Atmospheric_Pressure_Unit;
	public String Atmospheric_Pressure_Scale;
	public String Atmospheric_Pressure_MinValue;
	public String Atmospheric_Pressure_MinQualifier;
	public String Atmospheric_Pressure_MaxValue;
	public String Atmospheric_Pressure_MaxQualifier;

	public String Water_media_type;
	public String Water_media_type_other;
	public String Media;
	public String Media_other;
	public String Type_of_method_other;
	public String Principles_of_method_if_other_than_guideline;

	public String Org_carbon_MeanValue;
	public String Org_carbon_Qualifier;
	public String Org_carbon_Scale;
	public String Org_carbon_MinValue;
	public String Org_carbon_MinQualifier;
	public String Org_carbon_MaxValue;
	public String Org_carbon_MaxQualifier;

	// New fields
	public String BCFk_lipid_BCFk_ww_lipid;
	public String BCFk_ww_k1_k2;
	public String BCFss_lipid_Scale;

	public String Elimination_phase_duration_MeanValue;
	public String Elimination_phase_duration_Scale;
	public String Elimination_phase_duration_Unit;
	public String Exposure_concentration_Scale;
	public String Exposure_concentration_Unit;

	public String Lipid_MaxValue;
	public String Lipid_MeanValue;
	public String Lipid_MinValue;
	public String Lipid_Scale;
	public String Lipid_Unit;
	public String Lipid_content_0_MaxQualifier;
	public String Lipid_content_0_MaxValue;
	public String Lipid_content_0_MeanValue;
	public String Lipid_content_0_MinQualifier;
	public String Lipid_content_0_MinValue;
	public String Lipid_content_0_Qualifier;
	public String Lipid_content_0_Scale;
	public String Lipid_content_0_Unit;
	public String Lipid_content_1_MeanValue;
	public String Lipid_content_1_Qualifier;
	public String Lipid_content_1_Scale;
	public String Lipid_content_1_Unit;
	public String Lipid_content_2_MeanValue;
	public String Lipid_content_2_Qualifier;
	public String Lipid_content_2_Scale;
	public String Lipid_content_2_Unit;
	public String Lipid_content_3_MeanValue;
	public String Lipid_content_3_Qualifier;
	public String Lipid_content_3_Scale;
	public String Lipid_content_3_Unit;
	public String Lipid_content_4_MeanValue;
	public String Lipid_content_4_Qualifier;
	public String Lipid_content_4_Scale;
	public String Lipid_content_4_Unit;
	public String Lipid_content_5_MeanValue;
	public String Lipid_content_5_Scale;
	public String Lipid_content_5_Unit;
	public String Lipid_content_6_MeanValue;
	public String Lipid_content_6_Scale;
	public String Lipid_content_6_Unit;
	public String Lipid_content_MaxQualifier;
	public String Lipid_content_MaxValue;
	public String Lipid_content_MeanValue;
	public String Lipid_content_MinQualifier;
	public String Lipid_content_MinValue;
	public String Lipid_content_Qualifier;
	public String Lipid_content_Scale;
	public String Lipid_content_Unit;
	public String Lipid_method;

	public String Reason_for_reliability_3_4;
	public String Refference_ID;
	public String Route_of_exposure;
	public String Route_of_exposure_other;
	public String Sexual_maturation_offspring;

	public String Order;
	public String Phylum;
	public String Class;
	public String Division;
	public String Subclass;
	public String Subdivision;
	public String Subfamily;
	public String Subgenus;
	public String Subkingdom;
	public String Suborder;
	public String Subphylum;
	public String Superdivision;
	public String Superfamily;
	public String Superorder;
	public String Superphylum;
	public String Family;
	public String Genus;
	public String Infraclass;
	public String Infrakingdom;
	public String Infraorder;
	public String Infraphylum;
	public String Kingdom;

	public String T50_Elimination_MeanValue;
	public String T50_Elimination_Scale;
	public String T50_Elimination_Unit;
	public String Test_specificity;
	public String Tribe;
	public String Vehicle;

	public static transient Set<String> toms_other = new HashSet<>();
	public static transient Set<String> poms_other = new HashSet<>();
	public static transient Set<String> printedHandleMessages = new HashSet<>();

	public static final String[] fieldNames = { "RecordNumber", "CAS_Number", "Chemical_name_s", "SMILES",
			"Molecular_formula", "Predefined_substance_type", "Additional_Ids", "Identity", "CAS_SMILES_relation",
			"Comment", "EndpointPath", "Database", "URL", "Strain", "Year_0", "Year_1", "Endpoint", "Title_0",
			"Title_1", "Test_type", "Conclusions", "Reliability", "Purpose_flag", "Strain_other", "GLP_compliance",
			"Test_guideline", "Test_type_other", "Study_result_type", "Applied_transforms", "Harmonized_Template",
			"Test_guideline_other", "Qualifier_of_guideline", "Bibliographic_source_0", "Bibliographic_source_1",
			"Route_of_administration", "Test_organisms_species", "Interpretation_of_results",
			"Author_s_or_transferred_reference_0", "Author_s_or_transferred_reference_1",
			"Substance_Test_material_equality", "Principles_of_method_if_other_than_guideline", "Assigned_SMILES",
			"Qualifier", "Year", "Title", "Bibliographic_source", "Type_of_inhalation_exposure",
			"Route_of_administration_original", "Author_s_or_transferred_reference", "Interpretation_of_results_other",
			"Year_2", "Title_2", "Bibliographic_source_2", "Author_s_or_transferred_reference_2", "Test_guideline_0",
			"Test_guideline_1", "Test_guideline_2", "Qualifier_of_guideline_0", "Qualifier_of_guideline_1",
			"Qualifier_of_guideline_2", "Type_of_coverage", "Unit_details", "Endpoint_other",
			"Any_other_information_on_results_incl_tables", "Test_organisms_species_other",
			"APPLICANT_S_SUMMARY_AND_CONCLUSION_executive_summary", "Test_guideline_other_2", "Test_guideline_3",
			"Qualifier_of_guideline_3", "Type_of_inhalation_exposure_other", "Route_of_administration_other",
			"Type_of_coverage_other", "TestMaterialIsNull", "Route_of_administration_other_original", "Year_3",
			"Title_3", "Test_guideline_other_1", "Bibliographic_source_3", "Author_s_or_transferred_reference_3",
			"Test_guideline_other_0", "Year_4", "Title_4", "Bibliographic_source_4",
			"Author_s_or_transferred_reference_4", "Year_5", "Title_5", "Bibliographic_source_5",
			"Author_s_or_transferred_reference_5", "Test_guideline_other_3", "Year_6", "Title_6",
			"Bibliographic_source_6", "Author_s_or_transferred_reference_6", "Year_7", "Year_8", "Year_9", "Title_7",
			"Title_8", "Title_9", "Year_10", "Title_10", "Bibliographic_source_7", "Bibliographic_source_8",
			"Bibliographic_source_9", "Bibliographic_source_10", "Author_s_or_transferred_reference_7",
			"Author_s_or_transferred_reference_8", "Author_s_or_transferred_reference_9",
			"Author_s_or_transferred_reference_10", "Year_11", "Title_11", "Bibliographic_source_11",
			"Author_s_or_transferred_reference_11", "Year_12", "Year_13", "Year_14", "Year_15", "Year_16", "Year_17",
			"Year_18", "Year_19", "Title_12", "Title_13", "Title_14", "Title_15", "Title_16", "Title_17", "Title_18",
			"Title_19", "Bibliographic_source_12", "Bibliographic_source_13", "Bibliographic_source_14",
			"Bibliographic_source_15", "Bibliographic_source_16", "Bibliographic_source_17", "Bibliographic_source_18",
			"Bibliographic_source_19", "Author_s_or_transferred_reference_12", "Author_s_or_transferred_reference_13",
			"Author_s_or_transferred_reference_14", "Author_s_or_transferred_reference_15",
			"Author_s_or_transferred_reference_16", "Author_s_or_transferred_reference_17",
			"Author_s_or_transferred_reference_18", "Author_s_or_transferred_reference_19", "Test_guideline_4",
			"Test_guideline_5", "Test_guideline_other_4", "Test_guideline_other_5", "Qualifier_of_guideline_4",
			"Qualifier_of_guideline_5", "Duration_MeanValue", "Duration_Qualifier", "Duration_Unit", "Duration_Scale",
			"Duration_MinValue", "Duration_MinQualifier", "Duration_MaxValue", "Duration_MaxQualifier", "Duration",
			"Value_MeanValue", "Value_Qualifier", "Value_Unit", "Value_Scale", "Value_MinValue", "Value_MinQualifier",
			"Value_MaxValue", "Value_MaxQualifier", "Original_value_MeanValue", "Original_value_Qualifier",
			"Original_value_Unit", "Original_value_Scale", "Original_value_MinValue", "Original_value_MinQualifier",
			"Original_value_MaxValue", "Original_value_MaxQualifier", "Organ", "Type_of_method", "Assay",
			"Assay_original", "Interpretation_Of_Results", "Interpretation_Of_Results_other",
			"Route_Of_Challenge_Exposure", "Route_Of_Induction_Exposure", "Assay_other",
			"Route_Of_Challenge_Exposure_other", "Route_Of_Induction_Exposure_other", "Test_guideline_6",
			"Test_guideline_7", "Test_guideline_other_6", "Test_guideline_other_7", "Qualifier_of_guideline_6",
			"Qualifier_of_guideline_7", "Author", "Comments", "Identity_in_file", "Institution_and_country",
			"Test_method_Data_source", "Reference_source", "Record_ID", "Test_guideline_qualifier",
			"Type_of_method_detail_if_other", "Test_guideline_detail_if_other", "Test_guideline_qualifier_detail",
			"Test_organisms_species_detail_if_other", "Reliability_score", "pH", "Temperature", "Statistics",
			"Water_Type", "Species_common_name", "BCFss_lipid_MeanValue", "BCFss_lipid_Unit", "Duration_MinValue",
			"Duration_MeanValue", "Duration_MaxValue", "Superclass", "Temperature_MeanValue",
			"Exposure_Concentration_MeanValue", "Tissue_analyzed" };

	public String lastUpdated;

	// public static final String[] fieldNames =
	// {"field0","CAS_Number","Chemical_name_s","SMILES","Molecular_formula","Predefined_substance_type","Additional_Ids","Identity","CAS_SMILES_relation","Comment","EndpointPath","Database","URL","Year","Title","Strain","Endpoint","Test_type","Conclusions","Reliability","Purpose_flag","GLP_compliance","Test_guideline","Study_result_type","Applied_transforms","Harmonized_Template","Qualifier_of_guideline","Route_of_administration","Test_organisms_species","Substance_Test_material_equality","APPLICANT_S_SUMMARY_AND_CONCLUSION_executive_summary","Assigned_SMILES","Qualifier","Year_0","Year_1","Title_0","Title_1","Strain_other","Test_type_other","Test_guideline_other","Year_2","Title_2","Bibliographic_source_2","Author_s_or_transferred_reference_2","Type_of_inhalation_exposure","Route_of_administration_original","Type_of_coverage","Bibliographic_source","Author_s_or_transferred_reference","Unit_details","Test_guideline_0","Test_guideline_1","Test_guideline_2","Test_guideline_other_2","Qualifier_of_guideline_0","Qualifier_of_guideline_1","Qualifier_of_guideline_2","TestMaterialIsNull","Test_guideline_3","Qualifier_of_guideline_3","Any_other_information_on_results_incl_tables","Test_organisms_species_other","Endpoint_other","Test_guideline_other_3","Type_of_inhalation_exposure_other","Route_of_administration_other","Type_of_coverage_other","Route_of_administration_other_original","Year_3","Year_4","Title_3","Title_4","Year_5","Title_5","Bibliographic_source_5","Author_s_or_transferred_reference_5","Test_guideline_other_1","Test_guideline_other_0","Year_6","Title_6","Year_7","Year_8","Year_9","Title_7","Title_8","Title_9","Year_10","Title_10","Year_11","Title_11","Year_12","Year_13","Year_14","Year_15","Year_16","Year_17","Year_18","Year_19","Title_12","Title_13","Title_14","Title_15","Title_16","Title_17","Title_18","Title_19","Test_guideline_4","Test_guideline_5","Test_guideline_other_4","Test_guideline_other_5","Qualifier_of_guideline_4","Qualifier_of_guideline_5","Duration_MaxQualifier","Duration","Value_MeanValue","Value_Qualifier","Value_Unit","Value_Scale","Value_MinValue","Value_MinQualifier","Value_MaxValue","Value_MaxQualifier","Original_value_MeanValue","Original_value_Qualifier","Original_value_Unit","Original_value_Scale","Original_value_MinValue","Original_value_MinQualifier","Original_value_MaxValue","Original_value_MaxQualifier"};

//	public static String sourceName = "QSAR_Toolbox";
//	public static String outputTestGuideline;
//	public static String outputProperty;

	static final transient UnitConverter unitConverter = new UnitConverter("data/density.txt");
	static Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().serializeSpecialFloatingPointValues()
			.create();


	private static void logUniqueHandle(String message) {
		if (message == null || message.isBlank()) {
			return;
		}
		if (!printedHandleMessages.contains(message)) {
			printedHandleMessages.add(message);
			System.out.println(message);
		}
	}

	private static transient final Set<String> L_PER_KG_UNITS = Set.of("l/kg", "ml/g", "dm3/kg", "(ml/g)", "cm3/g",
			"cm^3/g", "cm3.g-1", "cm3g-1", "mlg^-1");
	private static transient final Set<String> LOG_L_PER_KG_UNITS = Set.of("log(l/kg)");
	private static transient final Set<String> DIMENSIONLESS_UNITS = Set.of("dimensionless");

	boolean hasNoLettersAscii(String s) {
		return s != null && s.matches("[^A-Za-z]*");
	}

	// Split on either '|' or ';', ignoring surrounding whitespace
	private static final Pattern SYN_SPLIT = Pattern.compile("\\s*[;|]\\s*");
	public static boolean omitBasedOnGLPCompliance = false;

	private void setIdentifiers(ExperimentalRecord er) {
		if (this.CAS_Number != null && !this.CAS_Number.equals("No CAS number")
				&& !this.CAS_Number.contains("Missing")) {
			er.casrn = this.CAS_Number;
			if (er.casrn.contains("Invalid"))
				er.casrn = null;
		}

		// Build names from Chemical_name_s: split on ; and |, then convert underscores
		// to spaces
		List<String> names = null;
		if (this.Chemical_name_s != null && !this.Chemical_name_s.isBlank()) {

			this.Chemical_name_s = ChemicalNameFixer.replaceCommonHtmlEntities(this.Chemical_name_s);

			names = SYN_SPLIT.splitAsStream(this.Chemical_name_s.trim()).map(String::trim).filter(s -> !s.isEmpty())
					.map(s -> s.replace('_', ' ')) // convert underscores to spaces AFTER splitting
					.map(s -> s.replaceAll("\\s+", " ")) // normalize whitespace
					.map(String::trim).filter(s -> !s.equals(".")).collect(Collectors.toCollection(LinkedHashSet::new)) // preserve
																														// order,
																														// dedupe
					.stream().collect(Collectors.toList());
		}

		// Set synonyms as a single ; delimited list
		er.synonyms = (names == null || names.isEmpty()) ? null : String.join("; ", names);

		// Pick the first usable name
		if (names != null && !names.isEmpty()) {

			int counter = 0;
			for (String name : names) {
				counter++;
				if (ParseUtilities.isValidCAS(name) && er.casrn == null) {
					er.casrn = ParseUtilities.fixCASLeadingZero(name);
					continue;
				}
				if (hasNoLettersAscii(name)) {
					continue;
				}
//				er.chemical_name = name;
//				String name2 = ChemicalNameFixer.fixName(name);
				er.chemical_name = ChemicalNameFixer.fixName(name);

//				if (!er.chemical_name.equals(name)) {
//					System.out.println("Fixed: \"" + name + "\" to \"" + er.chemical_name + "\"");
//				}
				break;
			}
		}

//		if (this.Additional_Ids != null && this.Additional_Ids.contains("DTXSID :")) {
//			String[] ids = this.Additional_Ids.split(";");
//			for (String id : ids) {
//				if (id.contains("DTXSID")) {
//					er.dsstox_substance_id = "DTXSID" + id.substring(id.indexOf(':') + 1);
//				}
//			}
//		}
		
		if (this.Additional_Ids != null && this.Additional_Ids.contains("DTXSID :")) {
			er.dsstox_substance_id =parseDtxsid(Additional_Ids);
		}
		

		er.smiles = this.SMILES;

		// TODO if Assigned_SMILES=true should we omit? i.e they looked it up?
		// TODO what about CAS_SMILES_relation field?

		if (er.smiles != null && er.smiles.contains("missing"))
			er.smiles = null;

		if (er.casrn == null && er.chemical_name == null && er.smiles == null) {
			er.keep = false;
			er.updateReason("No chemical identifiers");
		}

	}
	
	private static final Pattern DTXSID_PATTERN = Pattern.compile("DTXSID\\s*: ?\\s*(DTXSID\\d+)", Pattern.CASE_INSENSITIVE);

    public static String parseDtxsid(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }

        Matcher matcher = DTXSID_PATTERN.matcher(input);
        if (matcher.find()) {
            return matcher.group(1);
        }

        return null;
    }

	/**
	 * For skin sensitization and acute toxicity
	 * 
	 * TODO break into separate methods
	 * 
	 * @param originalSourceName
	 * @return
	 */
	public ExperimentalRecord toExperimentalRecord(ParseQSAR_ToolBox pqt) {
		
//		System.out.println(this.CAS_Number);
		
		
		ExperimentalRecord er = new ExperimentalRecord();
		er.experimental_parameters = new Hashtable<>();
		er.parameter_values = new ArrayList<>();
		
		setSourceInformation(er);
		setIdentifiers(er);
		setGuidelines(er);
		setMeasurementMethod(er);
		
//		System.out.println(er.measurement_method);
		
		if (Test_organisms_species != null)
			er.experimental_parameters.put("species", this.Test_organisms_species);
		if (this.Strain != null)
			er.experimental_parameters.put("Strain", this.Strain);

		if (this.GLP_compliance != null)
			er.experimental_parameters.put("Test guideline compliance", this.GLP_compliance);

		if (this.Details_on_results != null) {
			er.experimental_parameters.put("Biodegradation records", this.Details_on_results);
//			System.out.println(er.casrn+"\t"+Details_on_results);
		}
		

		if (this.Endpoint != null)
			er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod,
					WordUtils.capitalizeFully(this.Endpoint));

		addNewExperimentalParameters(er);

		if (EndpointPath != null) {

			if (EndpointPath.equals("Human Health Hazards#Sensitisation")) {

				setPropertyNameSensitization(er);
				setPropertyValuesLLNA(er);

				if (this.Reference_source != null) {
					er.literatureSource = new LiteratureSource();
					if (Year != null)
						Year = Year.substring(0, Year.indexOf("."));
					er.literatureSource.year = Year;
					er.literatureSource.author = this.Author;
					er.literatureSource.title = this.Title;
					er.literatureSource.journal = this.Reference_source;
					er.literatureSource.citation = "";

					if (this.Author != null)
						er.literatureSource.citation += Author + " ";
					if (this.Year != null)
						er.literatureSource.citation += "(" + Year + "). ";
					if (this.Title != null)
						er.literatureSource.citation += Title + " ";
					if (this.Reference_source != null)
						er.literatureSource.citation += Reference_source + " ";
					er.literatureSource.citation = er.literatureSource.citation.trim();
					er.literatureSource.citation = er.literatureSource.citation.replace("?", "-");
					er.literatureSource.citation = er.literatureSource.citation.replace("Ã»", "-");

				}

			} else if (EndpointPath
					.equals("Environmental Fate and Transport#Biodegradation#in water: screening tests")) {
				handleBiodegWaterScreening(er,pqt);
			} else if (EndpointPath.equals("Human Health Hazards#Acute Toxicity")) {
				setUnitsAcute(er);
				setPropertyValues(er,true);
				setPropertyNameAcuteToxicity(er);
				unitConverter.convertRecord(er);
			} else if (EndpointPath.equals("Physical Chemical Properties#Partition Coefficient:#N-Octanol/Water")) {
				er.property_name = ExperimentalConstants.strLogKOW;
				setPropertyValues(er,true);
				setPropertyValueLogKow(er);
				setExperimentalParameters(er);
			} else if (EndpointPath.equals("Physical Chemical Properties#Water solubility")) {
				er.property_name = ExperimentalConstants.strWaterSolubility;
				setPropertyValues(er, true);
				setPropertyValueWS(er);
				setExperimentalParameters(er);

			} else if (EndpointPath
					.equals("Environmental Fate and Transport#Transport and Distribution#Adsorption/desorption")) {

				handleKoc(er);

			} else if (EndpointPath.equals("Environmental Fate and Transport#Bioaccumulation#aquatic / sediment")) {

				System.out.println("Need to handle EndpointPath=" + EndpointPath);
				return null;

			} else {
				System.out.println("Need to handle EndpointPath=" + EndpointPath);
				return null;
			}

		} else {
			er.keep = false;
			er.reason = "EndpointPath not set";
		}

		if (Database == null) {
			er.keep = false;
			er.reason = "Database is missing";

		} else if (Database.equals("ECHA REACH")) {
			er.experimental_parameters.put(ExperimentalConstants.expParamReliability, Reliability);
			if (this.Reliability == null || this.Reliability.contains("3") || this.Reliability.contains("4")) {
				er.keep = false;
				er.reason = "Insufficient reliability";
			}
		}


		er.date_accessed = lastUpdated;
				
		return er;
	}

	private static String normUnit(String u) {
		return u == null ? null : u.trim().toLowerCase(Locale.ROOT).replace(" ", "");
	}

	private static boolean isLPerKg(String u) {
		String n = normUnit(u);
		return n != null && L_PER_KG_UNITS.contains(n);
	}

	private static boolean isLogLPerKg(String u) {
		String n = normUnit(u);
		return n != null && LOG_L_PER_KG_UNITS.contains(n);
	}

	private static boolean isDimensionless(String u) {
		String n = normUnit(u);
		return n != null && DIMENSIONLESS_UNITS.contains(n);
	}

	private static boolean couldNotDetermine(String u) {
		return u != null && u.toLowerCase(Locale.ROOT).contains("value could not be determined");
	}

	private void reject(ExperimentalRecord er, String reason, String note) {
		er.keep = false;
		er.reason = reason;
		if (note != null)
			er.updateNote(note);
	}

	private void handleKoc(ExperimentalRecord er) {

		setExperimentalParameters(er);
		setPropertyValues(er, true);

		final double cutoff = 8.0;
		final boolean exceedsCutoff = haveValueExceedingLogKocCutoff(er, cutoff);

		if (Endpoint == null) {
			reject(er, "Endpoint is missing", null);
			return;
		}

		er.property_name = ExperimentalConstants.strKOC; // same for Koc/log Koc

		final String endpoint = Endpoint.trim();

		if (endpoint.equalsIgnoreCase("Koc") || endpoint.equalsIgnoreCase("Kd")) {
			// Koc (linear)
			if (Value_Unit == null || isDimensionless(Value_Unit)) {
				if (exceedsCutoff) {
					er.property_value_units_original = ExperimentalConstants.str_L_KG;
					er.updateNote("non-log value, original units changed from " + Value_Unit + " to L/kg (value > "
							+ cutoff + ")");
				} else {
					if (isDimensionless(Value_Unit)) {
						er.property_value_units_original = ExperimentalConstants.str_dimensionless;
					}
					String msg = "non-log value but original units=" + Value_Unit + " (value < " + cutoff
							+ " so can't tell if log value or not)";
					reject(er, msg, msg);
					// (original code did not return here; preserve behavior by not returning)
				}

			} else if (isLogLPerKg(Value_Unit)) {
				er.property_value_units_original = ExperimentalConstants.str_LOG_L_KG;
				if (exceedsCutoff) {
					reject(er, "non-log value but original units=" + Value_Unit + " (value > " + cutoff + ")", null);
					// preserve behavior (no return)
				}

			} else if (isLPerKg(Value_Unit)) {
				er.property_value_units_original = ExperimentalConstants.str_L_KG;

			} else if (couldNotDetermine(Value_Unit)) {
				reject(er, "value could not be determined", Value_Unit);
				return;

			} else {
				er.property_value_units_original = Value_Unit;
				reject(er, "Invalid units", null);
				return;
			}

		} else if (endpoint.equalsIgnoreCase("log Koc") || endpoint.equalsIgnoreCase("log Kd")) {
			if (Value_Unit == null || isDimensionless(Value_Unit) || isLPerKg(Value_Unit) || isLogLPerKg(Value_Unit)) {
				if (Value_Unit != null) {
					if (isLogLPerKg(Value_Unit)) {
						er.property_value_units_original = ExperimentalConstants.str_LOG_L_KG;
					} else if (isDimensionless(Value_Unit)) {
						er.property_value_units_original = ExperimentalConstants.str_dimensionless;
					} else {
						er.property_value_units_original = Value_Unit;
					}
				}

				if (exceedsCutoff) {
					reject(er, "log value and but value>" + cutoff, "log value but original units=" + Value_Unit
							+ " (value > " + cutoff + " so can't tell if log value or not)");
					// preserve behavior (no return)
				} else {
					er.property_value_units_original = ExperimentalConstants.str_LOG_L_KG;
					er.updateNote("log value, original units changed from " + Value_Unit + " to "
							+ ExperimentalConstants.str_LOG_L_KG);
				}

			} else {
				reject(er, "invalid units", "endpoint=log Koc but units=" + Value_Unit);
				// preserve behavior (no return)
			}

		} else {
			reject(er, "Other endpoint", null);
			return;
		}

		unitConverter.convertRecord(er);

		if (Endpoint != null && (Endpoint.contains("Kd"))) {

			boolean badQualifier = false;

			if (Org_carbon_Qualifier != null
					&& (Org_carbon_Qualifier.equals("<") || Org_carbon_Qualifier.equals("\u2265"))) { // ≥
				badQualifier = true;
			}

			if (Org_carbon_MeanValue == null || badQualifier) {
				er.keep = false;
				er.reason = "Kd value is provided but organic carbon fraction is unavailable to convert to Koc";
			} else {

				if (Org_carbon_Qualifier != null && !Org_carbon_Qualifier.equals("ca."))
					System.out.println(er.casrn + "\t" + Org_carbon_MeanValue + "\t" + Org_carbon_Qualifier);

				Double oc = null;

				try {
					oc = Double.parseDouble(Org_carbon_MeanValue) / 100.0;

					if (oc > 1e-3) {// otherwise not feasible
						if (er.property_value_point_estimate_final != null) {
							er.property_value_point_estimate_final /= oc;
						}

						if (er.property_value_min_final != null) {
							er.property_value_min_final /= oc;
						}

						if (er.property_value_max_final != null) {
							er.property_value_max_final /= oc;
						}
						er.experimental_parameters.put("Percentage_Organic_Carbon", Org_carbon_MeanValue);
						er.updateNote("Kd converted to Koc via % organic carbon = " + Org_carbon_MeanValue);

					} else {
						er.keep = false;
						er.reason = "Kd value is provided but organic carbon fraction is unavailable to convert to Koc";
					}

				} catch (Exception ex) {
					System.out.println("Error converting Kd to Koc");
					er.keep = false;
					er.reason = "Can't convert Kd to Koc";
				}
			}
		}

		if (er.measurement_method == null) {
			reject(er, "measurement method unavailable", null);
		} else {
			if (!er.measurement_method.equals("HPLC Estimation Method")
					&& !er.measurement_method.equals("Batch Equilibrium Method")) {
				reject(er, "measurement method not Batch Equilibrium Method or HPLC Estimation Method", null);
			}
		}
	}

	private boolean isEstimated(String str) {

		Set<String> bad_types = Set.of("estimat", "regression", "qsar", "equation", "model", "calculat", "caculation");

		Set<String> good_types = Set.of("field measurements", "leaching", "field-derived", "batch equilibrium", "hplc",
				"sorption study", "handbook data", "astm", "kinetic batch laboratory");

		if (str == null)
			return false;

		for (String good_type : good_types) {
			if (str.toLowerCase().contains(good_type)) {
				return false;
			}
		}

		for (String bad_type : bad_types) {
			if (str.toLowerCase().contains(bad_type)) {
				return true;
			}
		}
		return false;
	}


	private void handleBiodegWaterScreening(ExperimentalRecord er,ParseQSAR_ToolBox pqt) {

		er.property_name = pqt.propertyName;
//		er.source_name=pqt.sourceName+"_"+pqt.fileDate;
		er.source_name=pqt.sourceName;
		lastUpdated=pqt.fileDate;
		
		if(this.Details_on_results!=null) {
			if(Details_on_results.toLowerCase().contains("biowin")) {
				er.keep=false;
				er.updateReason("possible BIOWIN estimation");
			}
		}
		
		
//		er.experimental_parameters.put("Biodegradation records", this.convertRecordsDegradationToString());
		
		if(Reliability!=null)
			er.experimental_parameters.put("Reliability", this.Reliability);

		if (GLP_compliance != null) {
			er.experimental_parameters.put("Test guideline compliance", this.GLP_compliance);
		
			if (omitBasedOnGLPCompliance) {
				if (!this.GLP_compliance.startsWith("yes")) {
//				if (this.GLP_compliance.equals("no")) {	
					// if(!BiodegradationPropertyValues.isValidGuidelineCompliance(GLP_compliance))
					// {
					er.keep = false;
					er.updateReason("GLP compliance = " + this.GLP_compliance);
//					System.out.println(er.casrn+"\tGLP compliance = " + this.GLP_compliance);
				}
			}
		}
		
		if (GLP_compliance == null && omitBasedOnGLPCompliance) {
			er.keep = false;
			er.updateReason("GLP compliance is missing");
		}
		
		
		if(!er.original_source_name.equals("Biodegradation NITE")) {
			if (this.Oxygen_conditions != null) {
				er.experimental_parameters.put("Oxygen conditions", this.Oxygen_conditions);
				if (!this.Oxygen_conditions.startsWith("aerobic")) {
					er.keep = false;
					er.updateReason("Oxygen conditions = " + this.Oxygen_conditions);
				}
			} else {
				er.keep = false;
				er.updateReason("Oxygen conditions is N/A");
			}
		}
		
		
//		System.out.println(this.Interpretation_Of_Results);

		if (this.Interpretation_of_results != null) {
			
			if(this.Interpretation_of_results.equals("Other Interpretation of results")) {
				this.Interpretation_of_results = Interpretation_of_results_other;
			}
					
			er.experimental_parameters.put("Interpretation of results", this.Interpretation_of_results);
		}
		
		er.property_value_units_original = ExperimentalConstants.str_dimensionless;

		setPropertyValues(er,false);

		if(er.measurement_method==null) {
			er.keep = false;
			er.updateReason("measurement method is missing");
		}
				
		Double duration = getDuration();

		if (duration == null) {
			er.keep = false;
			er.updateReason("Duration is unavailable");
		} else if (Duration_Unit == null) {
			er.keep = false;
			er.updateReason("Duration_Unit is null");
		}

		DecimalFormat df = new DecimalFormat("0.#");

		if (duration != null && er.property_value_string != null)
			er.property_value_string += " in " + df.format(duration) + " days";

		if (er.property_value_string != null) {
			er.property_value_string = er.property_value_string.replace("Dimensionless", "% degradation");
			// TODO add duration and the interpretation of results
		}
			

		er.experimental_parameters.remove(ExperimentalConstants.expParamGuideline);
		er.experimental_parameters.remove(ExperimentalConstants.expParamExposureType);		
		er.experimental_parameters.remove(ExperimentalConstants.expParamTestLocation);
		er.experimental_parameters.remove(ExperimentalConstants.expParamExposureDuration);
		er.experimental_parameters.remove(ExperimentalConstants.expParamWetDry);

		
		
		
//		er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod,
//				WordUtils.capitalizeFully(this.Endpoint));

		er.experimental_parameters.remove(ExperimentalConstants.expParamMeasurementMethod);		
		if(this.Endpoint!=null) {
			if(Endpoint.equals("Other Endpoint")) {
				er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod,this.Endpoint_other);		
			} else {
				er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod, this.Endpoint);		
			}
		}

		
		setObservationDuration(er);
		
		
		if (this.Test_guideline != null) {
			
			if(Test_guideline.equals("Other Test Guideline")) {
				
//	   			if (Principles_of_method_if_other_than_guideline!=null) {
//	   				
////	   				if(Principles_of_method_if_other_than_guideline.contains("301")) {
////	   					System.out.println(Principles_of_method_if_other_than_guideline+"\t"+pqt.outputTestGuideline);
////	   				}
//	   				
//					er.experimental_parameters.put(ExperimentalConstants.expParamGuideline, Principles_of_method_if_other_than_guideline);
	
	   			if (Test_guideline_other!=null) {
					er.experimental_parameters.put(ExperimentalConstants.expParamGuideline, Test_guideline_other);	
	//					System.out.println(Principles_of_method_if_other_than_guideline);
				} 
				
			} else {
				er.experimental_parameters.put(ExperimentalConstants.expParamGuideline, Test_guideline);
			}

			String tg = (String)er.experimental_parameters.get(ExperimentalConstants.expParamGuideline);
						
			if (!tg.contains(pqt.outputTestGuideline) && !tg.contains(pqt.outputTestGuideline.replace(" ", ""))) {
				er.keep = false;
				er.updateReason("wrong guideline");
//				System.out.println(this.Test_guideline+"\t"+outputTestGuideline);
			} else {
				
				BiodegradationPropertyValues.methods.add(er.measurement_method);

				
				if (pqt.outputTestGuideline.equals(ExperimentalConstants.str301F)
						&& !BiodegradationPropertyValues.OECD301Classifier.isValidFor301F(er.measurement_method)) {
					er.keep = false;
					er.updateReason(er.measurement_method + " is not valid for " + pqt.outputTestGuideline);
				} else if (pqt.outputTestGuideline.equals(ExperimentalConstants.str301C)
						&& !BiodegradationPropertyValues.OECD301Classifier.isValidFor301C(er.measurement_method)) {
					er.keep = false;
					er.updateReason(er.measurement_method + " is not valid for " + pqt.outputTestGuideline);
				}
			}
		} else {
			er.keep = false;
			er.updateReason("guideline unavailable");
		}
		
//		System.out.println(er.casrn +"\t"+er.experimental_parameters.get(ExperimentalConstants.expParamGuideline));

		
		if (Title != null) {
			er.document_name = Title;
			if (Year != null) {
				try {
					er.document_name += " " + df.format(Double.parseDouble(Year));
				} catch (Exception ex) {
					er.document_name += " " + Year;
					System.out.println(er.document_name);
				}
			}
		}
				
		if(!this.Value_Unit.equals("%")) {
			System.out.println(this.Endpoint+"\t"+Value_Unit+"\tNot % units!");
			er.keep=false;
			er.reason="Units = "+Value_Unit;
		}
		
		if (er.keep) {
			Estimate estimate = getDegradationEstimate();
			BiodegradationPropertyValues.setPropertyValues(er, estimate, duration, this.Interpretation_of_results);
		}
		
		er.measurement_method=null;//already have in experimental_parameters
		

	}

	private Double getDuration() {

		Double duration = null;

		if (Duration_MeanValue != null) {
			duration = Double.parseDouble(Duration_MeanValue);
		}

		if (Duration_Unit == null) {
			return null;
		} else if (Duration_Unit.equals("d")) {
			// OK

		} else if (Duration_Unit.equals("min")) {
			if (duration != null) {
				duration /= (24.0 * 60);
			}

		} else if (Duration_Unit.equals("h")) {
			if (duration != null) {
				duration /= 24.0;
			}
		} else if (Duration_Unit.equals("wk")) {
			if (duration != null) {
				duration *= 7.0;
			}
		} else if (Duration_Unit.equals("mo")) {
			if (duration != null) {
				duration *= 30;
			}

		} else {
			System.out.println("Bad duration units:" + Duration_Unit);
		}
		return duration;
	}

//	private Estimate getDegradationEstimate() {
//
//		Estimate estimate = new Estimate();
//		
//		if (Value_MeanValue != null) {
//			if (Value_Qualifier == null || Value_Qualifier.equals("ca.")) {
//				estimate.point = Double.parseDouble(Value_MeanValue);
//			} else if (Value_Qualifier.equals("<") || Value_Qualifier.equals("\u2264")) { // ≤
//				estimate.max = Double.parseDouble(Value_MeanValue);
//			} else if (Value_Qualifier.equals(">") || Value_Qualifier.equals("\u2265")) { // ≥
//				estimate.min = Double.parseDouble(Value_MeanValue);
//			} else {
//				System.out.println(
//						this.CAS_Number + "\t" + Value_Qualifier + "\t" + Value_MinValue + "\t" + Value_MaxValue);
//			}
//		}
//
//		if (Value_MinValue != null) {
//			estimate.min = Double.parseDouble(Value_MinValue);
//		}
//
//		if (Value_MaxValue != null) {
//			estimate.max = Double.parseDouble(Value_MaxValue);
//		}
//		return estimate;
//	}
	
	
	private Estimate getDegradationEstimate() {
		Estimate estimate = new Estimate();

		// 1. Guard against null or non-percentage units (prevents mg O2/L from being treated as %)
		if (this.Value_Unit == null || !this.Value_Unit.trim().equals("%")) {
			System.out.println(this.Endpoint + "\t" + Value_Unit + "\tNot % units!");
			return estimate; // Returns empty estimate so record is rejected cleanly
		}

		if (Value_MeanValue != null && !Value_MeanValue.trim().isEmpty()) {
			double meanVal = Double.parseDouble(Value_MeanValue.trim());
			String qual = (Value_Qualifier == null) ? "" : Value_Qualifier.trim();

			if (qual.isEmpty() || qual.equals("ca.") || qual.equals("ca") || qual.equals("~") || qual.equals("approx.")) {
				estimate.point = meanVal;
			} else if (qual.equals("<") || qual.equals("\u2264")) { // < or ≤
				estimate.max = meanVal;
			} else if (qual.equals(">") || qual.equals("\u2265")) { // > or ≥
				estimate.min = meanVal;
			} else {
				System.out.println(
						this.CAS_Number + "\tUnhandled qualifier: " + Value_Qualifier + "\t" + Value_MinValue + "\t" + Value_MaxValue);
			}
		}

		if (Value_MinValue != null && !Value_MinValue.trim().isEmpty() && estimate.min == null) {
			estimate.min = Double.parseDouble(Value_MinValue.trim());
		}

		if (Value_MaxValue != null && !Value_MaxValue.trim().isEmpty() && estimate.max == null) {
			estimate.max = Double.parseDouble(Value_MaxValue.trim());
		}

		return estimate;
	}

	private Integer setBinaryScoreFromInterpretationOfResults(ExperimentalRecord er) {

		if (Interpretation_of_results == null) {
			return null;
		}

		if (this.Interpretation_of_results.equals("Other Interpretation of results")) {

			String interpretationOther = this.Interpretation_of_results_other.toLowerCase();

			if (interpretationOther.equals("does not meet the criteria for ready biodegradability")
					|| interpretationOther.contains("not readily biodegradable")
					|| interpretationOther.equals("poorly biodegradable")) {

				return 0;
			} else {
				return null;
			}

		} else if (this.Interpretation_of_results.equals("readily biodegradable")
				|| this.Interpretation_of_results.equals("readily biodegradable, but failing 10-day window")) {
			return 1;

		} else if (this.Interpretation_of_results.equals("not readily biodegradable")
				|| this.Interpretation_of_results.equals("under test conditions no biodegradation observed")
				|| this.Interpretation_of_results.equals("not inherently biodegradable")) {
			return 0;
		} else {
			// System.out.println(er.chemical_name+"\t"+
			// er.casrn+"\t"+er.property_value_numeric_qualifier+"\t"+
			// er.property_value_point_estimate_original+"\t"+er.property_value_min_original+"\t"+er.property_value_max_original+"\t"+this.Interpretation_Of_Results+"\t"+this.Interpretation_Of_Results_other);
		}

//		System.out.println(Interpretation_Of_Results);

		return null;

	}

	private boolean haveValueExceedingLogKocCutoff(ExperimentalRecord er, double cutoff) {

		boolean exceedCutoff = false;

		if (er.property_value_point_estimate_original != null && er.property_value_point_estimate_original > cutoff) {
			exceedCutoff = true;
		}
		if (er.property_value_min_original != null && er.property_value_min_original > cutoff) {
			exceedCutoff = true;
		}
		if (er.property_value_max_original != null && er.property_value_max_original > cutoff) {
			exceedCutoff = true;
		}
		return exceedCutoff;

	}

	private void setMeasurementMethod(ExperimentalRecord er) {

		/**
		 * Guideline Media Method EPA OPPTS 835.1110 Activated Sludge batch equilibrium
		 * OECD Guideline 106 Soils batch equilibrium OECD Guideline 121 soil and sewage
		 * sludge HPLC Estimation Method
		 * 
		 * 
		 */

		String guidelines = "";

		if (er.experimental_parameters.get(ExperimentalConstants.expParamGuideline) != null)
			guidelines = er.experimental_parameters.get(ExperimentalConstants.expParamGuideline).toString();

		if (Media != null && !Media.isEmpty() && !Media.equalsIgnoreCase("not specified")) {
			if (Media.equalsIgnoreCase("fresh water")) {
				Media = "freshwater";
			} else if (Media.equalsIgnoreCase("natural water: freshwater")) {
				Media = "freshwater";
			} else if (Media.equalsIgnoreCase("natural water: marine")) {
				Media = "marine";
			}
			er.experimental_parameters.put(ExperimentalConstants.expParamMediaType, Media);
		}

		if (Type_of_method != null) {

			String tom = Type_of_method.toLowerCase();

			if (tom.contains("other") && Type_of_method_other != null) {
				String tom2 = Type_of_method_other.toLowerCase();
				if (!tom2.contains("not ") && !tom2.contains("no ")) {
					er.measurement_method = Type_of_method_other;
//							System.out.println(er.casrn+"\t"+Type_of_method_other);
				} else {
//							System.out.println("here1\t"+er.casrn+"\t"+tom+"\t"+tom2);
				}
			} else if (!tom.contains("other") && !tom.contains("not ") && !tom.contains("no ")) {
//						System.out.println(er.casrn+"\t"+Type_of_method);
				er.measurement_method = Type_of_method;
//						System.out.println("here2\t"+er.casrn+"\t"+tom);
			} else {
//				System.out.println("here3\t"+er.casrn+"\t"+Type_of_method+"\t"+Type_of_method_other);
			}
		} else if (this.Endpoint != null) {
			er.measurement_method = this.Endpoint;
			
			
			if(this.Endpoint.equals("Other Endpoint")) {
				er.measurement_method=this.Endpoint_other;
			}
			
//			System.out.println(Endpoint+"\t"+Endpoint_other+"\t"+er.measurement_method);

			
		} else {
//					System.out.println("here4\t"+er.casrn+"\t"+Type_of_method+"\t"+Type_of_method_other);
		}

		if (Principles_of_method_if_other_than_guideline != null) {
			poms_other.add(Principles_of_method_if_other_than_guideline);
			er.experimental_parameters.put("Principles_of_method_if_other_than_guideline",
					Principles_of_method_if_other_than_guideline);
		}

		if (Type_of_method_other != null) {
			er.experimental_parameters.put("Type_of_method_other", Type_of_method_other);
			toms_other.add(Type_of_method_other);
		}

		if (er.measurement_method == null) {

			if (guidelines.contains("Guideline 121") || guidelines.contains("Method C.19")
					|| guidelines.contains("94.75") || guidelines.contains("HPLC")) {
				er.measurement_method = "HPLC Estimation Method";
			} else if (guidelines.contains("Guideline 106") || guidelines.contains("Method C.18")
					|| guidelines.contains("796.2750") || guidelines.contains("835.1220")
					|| guidelines.contains("835.1110")) {
				er.measurement_method = "Batch Equilibrium Method";
			}

		} else if (er.measurement_method.contains("HPLC")) {
			er.measurement_method = "HPLC Estimation Method";

		} else if (er.measurement_method.equals("Batch Equilibrium Method")) {

		} else {
//			System.out.println(er.measurement_method+"\t"+guidelines);
		}

		if (Conclusions != null && er.keep) {

			String conc = Conclusions.toLowerCase();

		}

	}

	private void setExperimentalParameters(ExperimentalRecord er) {
		// TODO Auto-generated method stub
		// PH.MeanValue PH.Qualifier PH.MinValue PH.MinQualifier PH.MaxValue

		if (PH_MeanValue != null) {

			double dbl_pH = Double.parseDouble(PH_MeanValue);

			if (dbl_pH <= 14) {
				ParameterValue pv = new ParameterValue();
				pv.parameter.name = ExperimentalConstants.expParamPh;
				pv.unit.abbreviation = ExperimentalConstants.str_LOG_UNITS;
				pv.value_point_estimate = dbl_pH;
				if (PH_Qualifier != null) {
					pv.value_qualifier = PH_Qualifier.replace("ca.", "~");
				}
				er.parameter_values.add(pv);
			} else {
				// System.out.println("bad pH="+PH_MeanValue);
			}

		} else if (PH_MaxValue != null || PH_MinValue != null) {

			ParameterValue pv = new ParameterValue();
			pv.parameter.name = ExperimentalConstants.expParamPh;
			pv.unit.abbreviation = ExperimentalConstants.str_LOG_UNITS;
			if (PH_MinValue != null) {
				pv.value_min = Double.parseDouble(PH_MinValue);
			}
			if (PH_MaxValue != null) {
				pv.value_max = Double.parseDouble(PH_MaxValue);
			}
			if (PH_Qualifier != null) {
				pv.value_qualifier = PH_Qualifier.replace("ca.", "~");
			}
			er.parameter_values.add(pv);

		} else if (pH != null && !pH.isEmpty()) {
			ParameterValue pv = new ParameterValue();
			pv.parameter.name = ExperimentalConstants.expParamPh;
			pv.unit.abbreviation = ExperimentalConstants.str_LOG_UNITS;

			if (pH.contains("-")) {
				String[] pHRange = pH.split("-");
				pv.value_min = Double.parseDouble(pHRange[0]);
				pv.value_max = Double.parseDouble(pHRange[1]);
			} else {
				Pattern phPattern = Pattern.compile("\\d+");
				Matcher phMatcher = phPattern.matcher(pH);
				if (phMatcher.find()) {
					pv.value_point_estimate = Double.parseDouble(phMatcher.group());
				}
			}

			if (PH_Qualifier != null) {
				pv.value_qualifier = PH_Qualifier.replace("ca.", "~");
			}

			if (pv.value_point_estimate != null || pv.value_min != null || pv.value_max != null) {
				er.parameter_values.add(pv);
			}
		}

		// System.out.println("pH:\t"+er.pH);

		if (Temperature_MeanValue != null) {
			String temperatureMean = null;
			if (Temperature_Unit != null) {
				if (Temperature_Unit.contains("C")) {
					temperatureMean = Temperature_MeanValue;
				} else if (Temperature_Unit.contains("F")) {
					temperatureMean = String.valueOf(5 / 9 * (Double.parseDouble(Temperature_MeanValue) - 32));
				} else if (Temperature_Unit.equals("K")) {
					temperatureMean = String.valueOf(Double.parseDouble(Temperature_MeanValue) - 273.15);
				} else {
					logUniqueHandle("Handle temp unit=" + Temperature_Unit);
				}
			} else {
				// System.out.println("null temp units for "+Temperature_MeanValue);
				temperatureMean = Temperature_MeanValue;
				er.updateNote("°C assumed for temperature");

			}

			if (temperatureMean != null && !temperatureMean.isEmpty()) {
				ParameterValue pv = new ParameterValue();
				pv.parameter.name = ExperimentalConstants.expParamTemperature;
				pv.unit.abbreviation = "C";
				Pattern tempPattern = Pattern.compile("\\d+");
				Matcher tempMatcher = tempPattern.matcher(temperatureMean);
				if (tempMatcher.find()) {
					pv.value_point_estimate = Double.parseDouble(tempMatcher.group());
				}
				if (pv.value_point_estimate != null) {
					er.parameter_values.add(pv);
				}
			}

		} else if (Temperature != null && !Temperature.isEmpty()) {
			ParameterValue pv = new ParameterValue();
			pv.parameter.name = ExperimentalConstants.expParamTemperature;
			pv.unit.abbreviation = "C";
			Pattern tempPattern = Pattern.compile("\\d+");
			Matcher tempMatcher = tempPattern.matcher(Temperature);
			if (tempMatcher.find()) {
				pv.value_point_estimate = Double.parseDouble(tempMatcher.group());
			}
			if (pv.value_point_estimate != null) {
				er.parameter_values.add(pv);
			}
			er.updateNote("°C assumed for temperature");
		}
		if (Temperature_Qualifier != null) {
			System.out.println("Temperature_Qualifier=" + Temperature_Qualifier);
		}

	}

	private void setPropertyValueLogKow(ExperimentalRecord er) {

		if (Type == null) {
			er.keep = false;
			er.reason = "Pow type missing";
			return;
		}

		if (Type.equals("log Pow")) {
			er.property_value_units_original = ExperimentalConstants.str_LOG_UNITS;

		} else if (Type.equals("Pow")) {
			er.property_value_units_original = ExperimentalConstants.str_dimensionless;
		}

		unitConverter.convertRecord(er);

		if (Type.equals("Pow") && er.property_value_point_estimate_original != null
				&& er.property_value_point_estimate_original == 0.0) {
			er.keep = false;
			er.reason = "Pow=0 and Type=Pow";
		}
	}

	private void setPropertyValueWS(ExperimentalRecord er) {

		if (Value_Unit != null) {

			if (er.property_value_string != null) {
				er.property_value_string += " " + Value_Unit;
			}

			if (Value_Unit.contains("salt water")) {
				er.keep = false;
				er.reason = "salt water";
			}

			List<String> wtpct = Arrays.asList("w/w-%", "% w/w", "W/W", "(% w/w)", "(%w/w)", "% w/w", "%wt",
					"% w/w solution", "% by weight", "% (m/m)", "% [m/m]", "%(m/m)", "Wt%", "w/w", "W/W %", "mass%",
					"(w/w)", "S/mass %", "S/mass %", "S/mass%", "wt. %", "% weight", "% w/w of solution",
					"%w/w of solution", "% (w/w)", "Mass %", "mass %", "wt.%", "wt %", "w/w%", "wt%", "%w/w", "% w/w",
					"wt-%");

			List<String> volpct = Arrays.asList("vol%");

			if (wtpct.contains(Value_Unit)) {
				er.property_value_units_original = ExperimentalConstants.str_pctWt;
			} else if (volpct.contains(Value_Unit)) {
				er.property_value_units_original = ExperimentalConstants.str_pctVol;
			} else if (Value_Unit.equals("µg a.i./L")) {
				er.property_value_units_original = ExperimentalConstants.str_ug_L;
			} else {
				er.property_value_units_original = Value_Unit;
			}
		}

		unitConverter.convertRecord(er);
	}

	private void flagBadLogKow(ExperimentalRecord er) {
		int bigLogKow = 11;
		int smallLogKow = -6;

		if (er.property_value_point_estimate_final != null) {
			if (er.property_value_point_estimate_final > bigLogKow) {
				er.keep = false;
				er.reason = "LogPow > " + bigLogKow;
			} else if (er.property_value_point_estimate_final < smallLogKow) {
				er.keep = false;
				er.reason = "LogPow < " + smallLogKow;
			}

		} else {

			if (er.property_value_min_final != null) {
				if (er.property_value_min_final > bigLogKow) {
					er.keep = false;
					er.reason = "LogPow > " + bigLogKow;
				} else if (er.property_value_min_final < smallLogKow) {
					er.keep = false;
					er.reason = "LogPow < " + smallLogKow;
				}
			}

			if (er.property_value_max_final != null) {
				if (er.property_value_max_final > bigLogKow) {
					er.keep = false;
					er.reason = "LogPow > " + bigLogKow;
				} else if (er.property_value_max_final < smallLogKow) {
					er.keep = false;
					er.reason = "LogPow < " + smallLogKow;
				}
			}

		}
	}

	private void setSourceInformation(ExperimentalRecord er) {
		er.source_name = sourceName;
		er.original_source_name = Database;
		// er.original_source_name=originalSourceName;
		er.url = this.URL;
	}

	private void setPropertyValuesLLNA(ExperimentalRecord er) {

		DecimalFormat df = new DecimalFormat("0.0");
		double nonSensitizing = 0;
		double sensitizing = 1;

		if (Database.equals("Skin Sensitization")) {
			if (Assay.equals("LLNA")) {

				if (Value_Scale.equals("Skin sensitization EC3(ratio)")) {

					double value = Double.parseDouble(Value_MeanValue);

					er.property_value_string = "EC3 = " + df.format(value) + "%";
					er.property_value_point_estimate_original = value;
					er.property_value_units_original = "%";
					er.property_value_numeric_qualifier = Value_Qualifier;

					if (Value_Qualifier != null)
						er.property_value_string = Value_Qualifier + er.property_value_string;

					if (Value_Qualifier != null && Value_Qualifier.equals(">")) {

						if (value >= 100) {
							er.property_value_qualitative = "Not sensitizing";
							er.updateNote("EC3 (>" + value + "%) was greater than 100%");
						} else {
							er.keep = false;
							er.reason = "Ambiguous";
							er.property_value_qualitative = "Ambiguous";
							er.updateNote("unknown if EC3 (>" + value + "%) is > 100%");
						}
					} else if (Value_Qualifier != null && Value_Qualifier.equals("<")) {
						er.property_value_qualitative = "Sensitizing";
						er.updateNote("EC3 (" + Value_Qualifier + " " + df.format(value) + "%) < 100%");
					} else if (value >= 100) {
						er.property_value_qualitative = "Not sensitizing";
						er.updateNote("EC3 (" + value + "%) was greater than 100%");
					} else {
						er.property_value_qualitative = "Sensitizing";
						er.updateNote("0% < EC3 (" + df.format(value) + "%) < 100%");
					}

				} else if (Value_Scale.equals("Skin sensitisation I (Oasis)")) {

					er.property_value_string = Value_MeanValue;

					if (Value_MeanValue.equals("Negative") || Value_MeanValue.equals("Not sensitising")) {
						er.property_value_qualitative = "Not sensitizing";
						er.property_value_point_estimate_original = nonSensitizing;
						er.property_value_units_original = ExperimentalConstants.str_binary;
						er.updateNote("call = " + Value_MeanValue);
					} else if (Value_MeanValue.equals("Strongly positive")
							|| Value_MeanValue.equals("Weakly positive")) {
						er.property_value_qualitative = "Sensitizing";
						er.property_value_point_estimate_original = sensitizing;
						er.property_value_units_original = ExperimentalConstants.str_binary;
						er.updateNote("call = " + Value_MeanValue);
					} else {
						System.out.println("Need to handle Value_MeanValue=" + Value_MeanValue);
					}

				} else {
					System.out.println("Need to handle Value_Scale=" + Value_Scale + " for Assay=" + Assay);
				}

			} else {
				// System.out.println("Need to handle Value_Scale="+Value_Scale+" for
				// Assay="+Assay);
			}

			if (er.property_value_qualitative != null) {
				if (er.property_value_qualitative.contains("Not sensitizing")) {
					er.property_value_point_estimate_final = nonSensitizing;

				} else if (er.property_value_qualitative.contains("Sensitizing")) {
					er.property_value_point_estimate_final = sensitizing;
				}
				er.property_value_units_final = ExperimentalConstants.str_binary;

				// System.out.println(er.property_value_qualitative);
			}

		} else if (Database.equals("ECHA REACH")) {
			logUniqueHandle("Handle ECHA REACH");
			// TODO: Doesnt look like it exports usable data

		}
	}

	private void setGuidelines(ExperimentalRecord er) {
		List<String> guidelines = new ArrayList<>();
		List<String> guidelineQualifiers = new ArrayList<>();

		// TODO add testguide_other values using reflection...

		if (this.Test_guideline != null) {
			guidelines.add(this.Test_guideline);
			guidelineQualifiers.add(this.Qualifier_of_guideline);
		}
		if (this.Test_guideline_0 != null) {
			guidelines.add(this.Test_guideline_0);
			guidelineQualifiers.add(this.Qualifier_of_guideline_0);
		}
		if (this.Test_guideline_1 != null) {
			guidelines.add(this.Test_guideline_1);
			guidelineQualifiers.add(this.Qualifier_of_guideline_1);
		}
		if (this.Test_guideline_2 != null) {
			guidelines.add(this.Test_guideline_2);
			guidelineQualifiers.add(this.Qualifier_of_guideline_2);
		}
		if (this.Test_guideline_3 != null) {
			guidelines.add(this.Test_guideline_3);
			guidelineQualifiers.add(this.Qualifier_of_guideline_3);
		}
		if (this.Test_guideline_4 != null) {
			guidelines.add(this.Test_guideline_4);
			guidelineQualifiers.add(this.Qualifier_of_guideline_4);
		}

		if (this.Test_guideline_5 != null) {
			guidelines.add(this.Test_guideline_5);
			guidelineQualifiers.add(this.Qualifier_of_guideline_5);
		}

		if (this.Test_guideline_6 != null) {
			guidelines.add(this.Test_guideline_6);
			guidelineQualifiers.add(this.Qualifier_of_guideline_6);
		}

		if (this.Test_guideline_7 != null) {
			guidelines.add(this.Test_guideline_7);
			guidelineQualifiers.add(this.Qualifier_of_guideline_7);
		}

		if (this.Test_guideline_other != null) {
			guidelines.add(this.Test_guideline_other);
			guidelineQualifiers.add("");
		}

		// TODO use all the various guideline and qualifier fields to assemble all the
		// guidelines into one string...
		// TODO set keep = false if none of the guidelines are a good guideline

		String strGuidelinesQualifiers = "";
		for (int g = 0; g < guidelines.size(); g++) {
			if (g > 0)
				strGuidelinesQualifiers += "; ";
			if (guidelineQualifiers.get(g) != null && guidelineQualifiers.get(g).trim().length() > 0) {
				strGuidelinesQualifiers += guidelineQualifiers.get(g) + " ";
			}
			strGuidelinesQualifiers += guidelines.get(g);
		}

		if (strGuidelinesQualifiers != null && strGuidelinesQualifiers.length() > 0) {
			String guideline = BCFUtilities.TestGuidelineFormatter.normalizeTestGuideline(strGuidelinesQualifiers);

			if (guideline != null && guideline.length() > 0) {
				er.experimental_parameters.put(ExperimentalConstants.expParamGuideline, guideline);
			}
		}
	}

	private void checkLLNA_Guideline(ExperimentalRecord er) {

		String strGuidelinesQualifiers = er.experimental_parameters.get(ExperimentalConstants.expParamGuideline) + "";

		List<String> goodGuidelines = Arrays.asList("429", "870.2600", "B.42", "442A", "442B", "442 B", "B.51", "406",
				"595.12", "B.6");

		if (er.keep) {
			if (er.experimental_parameters.get(ExperimentalConstants.expParamGuideline) != null
					&& !hasString(goodGuidelines, strGuidelinesQualifiers)) {
				// System.out.println(er.property_name+"\t"+strGuidelinesQualifiers);
				System.out.println("Invalid guideline:\t" + strGuidelinesQualifiers);
				er.keep = false;
				er.reason = "Invalid guideline";
			}
		}

	}

	boolean hasString(List<String> examples, String str) {
		for (String example : examples) {
			if (str.contains(example)) {
				return true;
			}
		}

		return false;
	}

	private void setPropertyValues(ExperimentalRecord er,boolean checkQualifier) {

		// 2026-06-26, for some reason the character encoding is now causing problems so
		// quick fix:
		Value_MeanValue = TextUtilities.fixMojibake(Value_MeanValue);
		Value_MinValue = TextUtilities.fixMojibake(Value_MinValue);
		Value_MaxValue = TextUtilities.fixMojibake(Value_MaxValue);
		Qualifier = TextUtilities.fixMojibake(Qualifier);

		String infStr = "\u221E";

		if (this.Value_MinValue != null && this.Original_value_MaxValue != null) {

			if (Value_MinValue.contains(infStr) || Value_MaxValue.contains(infStr)) {
				er.keep = false;
				er.updateReason("Property value is infinite");
				return;
			}

			try {
				er.property_value_min_original = Double.parseDouble(this.Value_MinValue);
			} catch (Exception ex) {
				System.out.println("Row " + Row + ", error parsing min value: " + Value_MinValue);
				er.keep = false;
				er.reason = "Could not parse min value";
				return;
			}
			try {
				er.property_value_max_original = Double.parseDouble(this.Value_MaxValue);
			} catch (Exception ex) {
				System.out.println("Row " + Row + ", error parsing max value: " + Value_MaxValue);
				er.keep = false;
				er.reason = "Could not parse max value";
				return;
			}

			er.property_value_string = Parse.formatValue(er.property_value_min_original) + " - "
					+ Parse.formatValue(er.property_value_max_original);

			// System.out.println(er.property_value_min_original+"\t"+er.property_value_max_original);

		} else if (this.Value_MinValue != null) {

			if (Value_MinValue.contains(infStr)) {
				er.keep = false;
				er.updateReason("Property value is infinite");
				return;
			}

			er.property_value_min_original = Double.parseDouble(this.Value_MinValue);
			er.property_value_string = "> " + Parse.formatValue(er.property_value_min_original);
			// System.out.println(er.property_value_min_original);

		} else if (this.Value_MaxValue != null) {

			if (Value_MaxValue.contains(infStr)) {
				er.keep = false;
				er.updateReason("Property value is infinite");
				return;
			}

			er.property_value_max_original = Double.parseDouble(this.Value_MaxValue);
			// System.out.println(er.property_value_max_original);
			er.property_value_string = "< " + Parse.formatValue(er.property_value_max_original);

		} else if (this.Value_MeanValue != null) {

			if (Value_MeanValue.contains(infStr)) {
				er.keep = false;
				er.reason = "Infinite property value";
				return;
			}

			if (Value_MeanValue.contains("NaN")) {
				er.keep = false;
				er.reason = "NaN value";
				return;
			}

			if (Value_MeanValue.contains("not specified")) {
				er.keep = false;
				er.reason = "Property value is not specified";
				return;
			}

			try {
				er.property_value_point_estimate_original = Double.parseDouble(this.Value_MeanValue);
			} catch (Exception ex) {
				System.out.println("Row " + Row + ", error parsing Value_MeanValue: " + Value_MeanValue);
				
				System.out.println(JsonUtilities.gsonPretty.toJson(this));
				
				er.keep = false;
				er.reason = "Could not parse Value_MeanValue";
				return;
			}

			er.property_value_string = "";

			
			if (this.Qualifier != null && checkQualifier) {

				if (Qualifier.contentEquals("No qualifier")) {
					er.property_value_numeric_qualifier = null;
				} else if (Qualifier.equals("ca.")) {
					er.property_value_numeric_qualifier = "~";
					// System.out.println("here:"+er.property_value_numeric_qualifier.length());
				} else if (Qualifier.contentEquals("?")) {
					er.property_value_numeric_qualifier = "?";
					er.keep = false;
					er.reason = "Unknown numeric qualifier";
				} else if (Qualifier.contentEquals(">")) {
					er.property_value_numeric_qualifier = ">";
				} else if (Qualifier.contentEquals(">=")) {
					er.property_value_numeric_qualifier = ">=";
				} else if (Qualifier.contentEquals("<=")) {
					er.property_value_numeric_qualifier = "<=";
				} else if (Qualifier.contentEquals("<")) {
					er.property_value_numeric_qualifier = "<";
				} else if (Qualifier.contentEquals("\u2264")) { // ≤
					er.property_value_numeric_qualifier = "\u2264"; // ≤
				} else if (Qualifier.contentEquals("\u2265")) { // ≥
					er.property_value_numeric_qualifier = "\u2265"; // ≥
				} else {
					System.out.println("Row " + this.Row + ", Unhandled qualifier:\t" + this.Qualifier);

					System.out.println("Qualifier = [" + Qualifier + "]");
					Qualifier.codePoints().forEach(cp -> System.out.printf("U+%04X ", cp));
					System.out.println();

				}

				// System.out.println("here:"+er.property_value_numeric_qualifier);
				if (er.property_value_numeric_qualifier != null && er.property_value_numeric_qualifier.length() > 0) {
					er.property_value_string += er.property_value_numeric_qualifier + " ";
				}

			}

			er.property_value_string += Parse.formatValue(er.property_value_point_estimate_original);

		}

		if (er.property_value_string != null && er.property_value_units_original != null) {
			er.property_value_string += " " + er.property_value_units_original;
		}

		if (er.property_value_string == null) {
			er.keep = false;
			er.reason = "No property_value_string";
		}

	}

	Double getMeanOrganicCarbonValue() {

		if (this.Org_carbon_MinValue != null && this.Org_carbon_MaxValue != null) {

			try {

				double minValue = Double.parseDouble(this.Org_carbon_MinValue);
				double maxValue = Double.parseDouble(this.Org_carbon_MaxValue);

				if (Org_carbon_MinValue.equals("0"))
					return null;

				if (Math.abs(Math.log10(minValue / maxValue)) < 1) {
					return Math.sqrt(minValue * maxValue);
				} else {
//					System.out.println("OC range:"+Org_carbon_MinValue+"\t"+Org_carbon_MaxValue);
				}

			} catch (Exception ex) {
				ex.printStackTrace();
				System.out.println("Error parsing min/max OC:" + Org_carbon_MinValue + "\t" + Org_carbon_MaxValue);

			}
		} else if (this.Org_carbon_MeanValue != null) {

			if (Org_carbon_Qualifier == null || Org_carbon_Qualifier.equals("ca.")) {
				return Double.parseDouble(Org_carbon_MeanValue);
			} else {
//				System.out.println(Org_carbon_Qualifier+"\t"+Org_carbon_MeanValue);
			}
		}

		return null;

	}

	private void setUnitsAcute(ExperimentalRecord er) {
		if (this.Value_Unit != null) {

			String units = this.Value_Unit;
			units = units.replace(", (5.8 mg/L air)", "");
			units = units.replace("(22,948 mg/m3, 23 mg/L nominal)", "");
			units = units.replace("(5300 mg/m3, 5.3 mg/L)", "");
			units = units.replace("(4500 mg/kg bw)", "");

			units = units.replace("(analytical)", "");
			units = units.replace("(nominal)", "");

			units = units.replace("mg/Kg", ExperimentalConstants.str_mg_kg);

			units = units.replace("mL/kg bw", ExperimentalConstants.str_mL_kg);
			units = units.replace("ul/kg bw", ExperimentalConstants.str_uL_kg);
			units = units.replace("Âµl/kg bw", ExperimentalConstants.str_uL_kg);

			units = units.replace("cm3/kg bw", ExperimentalConstants.str_mL_kg);
			units = units.replace("cc/kg", ExperimentalConstants.str_mL_kg);

			units = units.replace("mg/L air", ExperimentalConstants.str_mg_L);
			units = units.replace("mg/L in drinking water", ExperimentalConstants.str_mg_L);

			units = units.replace("Âµl/L air", ExperimentalConstants.str_uL_L);

			units = units.replace("mg/m^3 air", ExperimentalConstants.str_mg_m3);
			units = units.replace("mg/m3", ExperimentalConstants.str_mg_m3);

			units = units.replace("gm/kg bw", ExperimentalConstants.str_g_kg);
			units = units.replace("g/kg/ bw", ExperimentalConstants.str_g_kg);
			units = units.replace("g/Kg", ExperimentalConstants.str_g_kg);
			units = units.replace("g/kg bw.", ExperimentalConstants.str_g_kg);
			units = units.replace("g/kg/bw", ExperimentalConstants.str_g_kg);

			units = units.replace("g/m3 air", ExperimentalConstants.str_g_m3);

			er.property_value_units_original = units.trim();

		} else {
			er.keep = false;
			er.reason = "Missing units";
		}
	}

	private void setPropertyNameAcuteToxicity(ExperimentalRecord er) {

		if (this.Harmonized_Template == null) {
			er.property_name = "Not set";
			er.keep = false;
			er.reason = "Missing Harmonized_Template";
		} else if (this.Harmonized_Template.equals("SkinSensitisation")) {

			if (Assay.contains("LLNA")) {
				er.property_name = ExperimentalConstants.strSkinSensitizationLLNA;
			}

		} else if (this.Test_organisms_species == null) {
			er.property_name = "Not set";
			er.keep = false;
			er.reason = "Missing Test_organisms_species";

		} else if (this.Endpoint_other != null && !this.Harmonized_Template.equals("SkinSensitisation")) {
			er.keep = false;
			er.reason = "Property not handled";
			er.property_name = Harmonized_Template.replace("AcuteToxicity", "") + " " + Test_organisms_species + " "
					+ this.Endpoint_other;

		} else if (this.Harmonized_Template.equals("AcuteToxicityOral")) {

			if (this.Test_organisms_species.equals("rat")) {
				er.property_name = ExperimentalConstants.strORAL_RAT_LD50;
			} else if (this.Test_organisms_species.equals("mouse")) {
				er.property_name = ExperimentalConstants.strORAL_MOUSE_LD50;
			} else if (this.Test_organisms_species.equals("rabbit")) {
				er.property_name = ExperimentalConstants.strORAL_RABBIT_LD50;
			} else {
				// System.out.println("oral\t"+this.Harmonized_Template+"\t"+this.Test_organisms_species+"\t"+this.Test_organisms_species_other);
			}

			er.property_category = ExperimentalConstants.strAcuteOralToxicity;

		} else if (this.Harmonized_Template.equals("AcuteToxicityInhalation")) {
			if (this.Test_organisms_species.equals("rat")) {
				er.property_name = ExperimentalConstants.strInhalationRatLC50;
			} else if (this.Test_organisms_species.equals("mouse")) {
				er.property_name = ExperimentalConstants.strInhalationMouseLC50;
			} else if (this.Test_organisms_species.equals("rabbit")) {
				er.property_name = ExperimentalConstants.strInhalationRabbitLC50;
			} else {
				// System.out.println("inhalation\t"+this.Harmonized_Template+"\t"+this.Test_organisms_species+"\t"+this.Test_organisms_species_other);
			}

			er.property_category = ExperimentalConstants.strAcuteInhalationToxicity;

		} else if (this.Harmonized_Template.equals("AcuteToxicityDermal")) {
			if (this.Test_organisms_species.equals("rat")) {
				er.property_name = ExperimentalConstants.strDERMAL_RAT_LD50;
			} else if (this.Test_organisms_species.equals("mouse")) {
				er.property_name = ExperimentalConstants.strDERMAL_MOUSE_LD50;
			} else if (this.Test_organisms_species.equals("rabbit")) {
				er.property_name = ExperimentalConstants.strDERMAL_RABBIT_LD50;
			} else {
				// System.out.println("dermal\t"+this.Harmonized_Template+"\t"+this.Test_organisms_species+"\t"+this.Test_organisms_species_other);

			}
			er.property_category = ExperimentalConstants.strAcuteDermalToxicity;
		}

		if (er.property_name == null) {
			er.property_name = "Not set";
			er.keep = false;
			er.reason = "Property name not set";
		}

	}

	private void setPropertyNameSensitization(ExperimentalRecord er) {

		if (Database.equals("ECHA REACH")) {
			if (this.Harmonized_Template == null && this.Harmonized_Template.equals("SkinSensitisation")) {
				er.property_name = ExperimentalConstants.strSkinSensitizationLLNA;
			}
		} else if (Database.equals("Skin Sensitization")) {
			if (Assay.contains("LLNA")) {
				er.property_name = ExperimentalConstants.strSkinSensitizationLLNA;
				checkLLNA_Guideline(er);
			}
		}

		if (er.property_name == null) {
			er.property_name = "Not set";
			er.keep = false;
			er.reason = "Property name not set";
		}

	}

	public static Vector<JsonObject> parseQSAR_ToolBoxRecordsFromExcel(String fileName, String sourceName) {
		ExcelSourceReader esr = new ExcelSourceReader(fileName, sourceName);
		esr.headerRowNum = 2;

		Vector<JsonObject> records = esr.parseRecordsFromExcel(2); // TODO Chemical name index guessed from header. Is
																	// this accurate?

		// System.out.println(gson.toJson(records.get(0)));

		return records;
	}

	public static List<JsonObject> parseQSAR_ToolBoxRecordsFromTextFile(String fileName, String sourceName) {

		// Vector<JsonObject> records = esr.parseRecordsFromExcel(2); // TODO Chemical
		// name index guessed from header. Is this accurate?

		// System.out.println(gson.toJson(records.get(0)));

		String folder = "data\\experimental\\" + sourceName + "\\text files\\";
		String filePath = folder + fileName;

		// Get all fields from the class
		Field[] fields = RecordQSAR_ToolBox.class.getDeclaredFields();

		Set<String> classFieldNames = new HashSet<>();
		for (Field field : fields) {
			classFieldNames.add(field.getName());
		}

		try (FileInputStream fis = new FileInputStream(filePath);
				InputStreamReader isr = new InputStreamReader(fis, ExcelSourceReader.encoding);
				BufferedReader br = new BufferedReader(isr)) {

			String headerLine = br.readLine();
			LinkedList<String> headersOriginal = Utilities.Parse3(headerLine, "\t");

			List<String> headers = new ArrayList<>();

			for (String header : headersOriginal) {

				if (header.equals("#"))
					header = "Chemical_Number";
				if (header.equals("Interpretation of results"))
					header = "Interpretation Of Results";
				if (header.equals("Interpretation of results other"))
					header = "Interpretation Of Results other";

				if (header.substring(0, 1).equals("1"))
					header = "One" + header.substring(1, header.length());
				if (header.substring(0, 1).equals("2"))
					header = "Two" + header.substring(1, header.length());
				if (header.substring(0, 1).equals("3"))
					header = "Three" + header.substring(1, header.length());
				if (header.substring(0, 1).equals("4"))
					header = "Four" + header.substring(1, header.length());
				if (header.substring(0, 1).equals("5"))
					header = "Five" + header.substring(1, header.length());
				if (header.substring(0, 1).equals("6"))
					header = "Six" + header.substring(1, header.length());
				if (header.substring(0, 1).equals("7"))
					header = "Seven" + header.substring(1, header.length());
				if (header.substring(0, 1).equals("8"))
					header = "Eight" + header.substring(1, header.length());
				if (header.substring(0, 1).equals("9"))
					header = "Nine" + header.substring(1, header.length());
				if (header.substring(0, 1).equals("0"))
					header = "Zero" + header.substring(1, header.length());

				header = header.trim().replaceAll("[^\\p{Alnum}]+", "_").replaceAll("^_", "").replaceAll("_$", "");

				if (!classFieldNames.contains(header))
					System.out.println(header + "\t" + classFieldNames.contains(header));

				headers.add(header);
				;

			}

			// System.out.println(headerLine);

			List<JsonObject> records = new ArrayList<>();

			HashSet<String> bobs = new HashSet<>();

			while (true) {

				String line = br.readLine();

				if (line == null)
					break;

				LinkedList<String> values = Utilities.Parse3(line, "\t");

				// if(values.length<headers.length) {
				// System.out.println("Not enough values:"+values.length+"\n"+line+"\n");
				// continue;
				// }

				JsonObject jo = new JsonObject();

				for (int j = 0; j < values.size(); j++) {

					String header = headers.get(j);
					String value = values.get(j);

					if (!value.isBlank()) {
						jo.addProperty(header, values.get(j));
					}
				}

				// if(jo.get("Type_of_method")!=null) {
				// System.out.println(jo.get("Type_of_method")+"\t"+jo.get("Purpose_flag"));
				// }

				if (jo.get("Type_of_method") != null) {
					bobs.add(jo.get("Type_of_method").getAsString() + "\t" + jo.get("Purpose_flag").getAsString());
				}

				records.add(jo);

				// System.out.println(gson.toJson(jo));

				// if(records.size()>100) break;
				// if(true)break;

				// System.out.println(i+"\t"+values.length);
			}

			// for(String bob:bobs) {
			// System.out.println(bob);
			// }

			br.close();

			// System.out.println(lines.length);

			return records;

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

	private static void printChars(String value) {
		for (int i = 0; i < value.length(); i++) {
			char ch = value.charAt(i);
			// Print the character and its Unicode code point in hexadecimal format
			System.out.printf("Character: '%c' | Unicode: \\u%04X%n", ch, (int) ch);
		}
	}

	private void setpH(ExperimentalRecord er) {
		if (!pH.equals("Not reported")) {
			pH = pH.replace(",", ".");
			pH = pH.replace(" - ", "-");
			if (pH.contains("-")) {
				String[] pHsplit = pH.split("-");
				double pHmin = Double.parseDouble(pHsplit[0]);
				double pHmax = Double.parseDouble(pHsplit[1]);
				double pHavg = (pHmin + pHmax) / 2.0;
				er.pH = "" + pHavg;
			} else {
				er.pH = pH;
			}
		}
	}

	private String convertLipidUnits(String value, String unit) {
		if (value == null || unit == null) {
			return "";
		}
		// Implementation for converting lipid units
		if (unit.contains("%")) {
			return value;
		} else if (unit.contains("/")) {
			String[] unitStrings = unit.split("/");

			double conversionNumerator = 1.0;
			if (unitStrings[0].contains("mg")) {
				conversionNumerator = 1 / 1000.0;
			} else if (unitStrings[0].contains("µg")) {
				conversionNumerator = 1 / 1000000.0;
			}

			double conversionDenominator = (unitStrings[1].contains("kg")) ? 1 / 1000.0 : 1.0;

			double valueDouble = Double.parseDouble(value);
			valueDouble = valueDouble * conversionNumerator * conversionDenominator * 100.0;

			return String.valueOf(valueDouble);
		} else {
			return value;
		}
	}

	private void addNewExperimentalParameters(ExperimentalRecord er) {
		// Water type (freshwater vs saltwater)
		if (this.Water_media_type != null && !this.Water_media_type.isEmpty()
				&& !this.Water_media_type.equalsIgnoreCase("not specified")) {
			if (this.Water_media_type.equalsIgnoreCase("fresh water")) {
				this.Water_media_type = "freshwater";
			} else if (this.Water_media_type.equalsIgnoreCase("natural water: freshwater")) {
				this.Water_media_type = "freshwater";
			} else if (this.Water_media_type.equalsIgnoreCase("natural water: marine")) {
				this.Water_media_type = "marine";
			}

			er.experimental_parameters.put(ExperimentalConstants.expParamMediaType,
					this.Water_media_type.toLowerCase().trim());
		}

		// Test location (lab vs field)
		if (this.Test_type != null && !this.Test_type.isEmpty()) {
			if (this.Test_type.equalsIgnoreCase("Field Study")) {
				er.experimental_parameters.put(ExperimentalConstants.expParamTestLocation, "Field");
			} else {
				er.experimental_parameters.put(ExperimentalConstants.expParamTestLocation, "Lab");
				if (Test_type.toLowerCase().contains("semi")) {
					er.experimental_parameters.put(ExperimentalConstants.expParamExposureType, "Renewal");
				} else {
					er.experimental_parameters.put(ExperimentalConstants.expParamExposureType,
							WordUtils.capitalizeFully(Test_type));
				}
			}
		}

		// Wet/Dry measurement (Wet vs Dry)
		if (this.Database != null && List.of(ExperimentalConstants.sourceNite, ExperimentalConstants.sourceCefic,
				ExperimentalConstants.sourceCanada).contains(this.Database)) {
			if (this.Test_specificity != null && !this.Test_specificity.isEmpty()) {
				if (this.Test_specificity.toLowerCase().contains("wet")
						&& !this.Test_specificity.toLowerCase().contains("dry")) {
					er.experimental_parameters.put(ExperimentalConstants.expParamWetDry, "Wet");
				} else if (this.Test_specificity.toLowerCase().contains("dry")
						&& !this.Test_specificity.toLowerCase().contains("wet")) {
					er.experimental_parameters.put(ExperimentalConstants.expParamWetDry, "Dry");
				} else if (this.Test_specificity.toLowerCase().contains("wet")
						&& this.Test_specificity.toLowerCase().contains("dry")) {
					er.experimental_parameters.put(ExperimentalConstants.expParamWetDry, "Wet and Dry");
				}
			}
		} else if (this.Database != null && List.of(ExperimentalConstants.sourceEcha).contains(this.Database)) {
			Boolean dryBoolean = false;
			Boolean wetBoolean = false;

			List<String> fields = new ArrayList<>(Arrays.asList(this.Basis_for_the_BCF, this.Basis_for_the_BCF_other,
					this.Details_on_results, this.Conclusions));
			fields.removeIf(Objects::isNull);

			List<String> dryTerms = List.of("d.w", "dry weight", "dry wt", "dried seaweed", "dw", "dry");

			List<String> wetTerms = List.of("w.w", "wet weight", "wet wt", "ww", "wet");

			for (String field : fields) {
				if (field != null && !field.isEmpty()) {
					for (String dry : dryTerms) {
						if (field.toLowerCase().contains(dry)) {
							dryBoolean = true;
						}
					}
					for (String wet : wetTerms) {
						if (field.toLowerCase().contains(wet)) {
							wetBoolean = true;
						}
					}
				}
			}

			if (dryBoolean && !wetBoolean) {
				er.experimental_parameters.put(ExperimentalConstants.expParamWetDry, "Dry");
			} else if (!dryBoolean && wetBoolean) {
				er.experimental_parameters.put(ExperimentalConstants.expParamWetDry, "Wet");
			} else if (dryBoolean && wetBoolean) {
				er.experimental_parameters.put(ExperimentalConstants.expParamWetDry, "Wet and Dry");
				er.updateNote(
						"Might need to check if the original record is specified properly as wet weight or dry weight");
			}

			// if (this.Basis_for_the_BCF != null) {
			// if (this.Basis_for_the_BCF.toLowerCase().contains("w.w")) {
			// // er.experimental_parameters.put(ExperimentalConstants.expParamWetDry,
			// "Wet");
			// // dryWetBoolean = true;
			// wetBoolean = true;
			// }
			// if (this.Basis_for_the_BCF.toLowerCase().contains("d.w")) {
			// // er.experimental_parameters.put(ExperimentalConstants.expParamWetDry,
			// "Dry");
			// // dryWetBoolean = true;
			// dryBoolean = true;
			// }
			// }

			// if (this.Basis_for_the_BCF_other != null) {
			// if (this.Basis_for_the_BCF_other.toLowerCase().contains("w.w")) {
			// // er.experimental_parameters.put(ExperimentalConstants.expParamWetDry,
			// "Wet");
			// // dryWetBoolean = true;
			// wetBoolean = true;
			// }
			// if (this.Basis_for_the_BCF_other.toLowerCase().contains("d.w")) {
			// // er.experimental_parameters.put(ExperimentalConstants.expParamWetDry,
			// "Dry");
			// // dryWetBoolean = true;
			// dryBoolean = true;
			// }
			// }

			// if (this.Details_on_results != null) {
			// if (this.Details_on_results.toLowerCase().contains("dry")) {
			// // er.experimental_parameters.put(ExperimentalConstants.expParamWetDry,
			// "Dry");
			// // dryWetBoolean = true;
			// dryBoolean = true;
			// }
			// if (this.Details_on_results.toLowerCase().contains("wet")) {
			// // er.experimental_parameters.put(ExperimentalConstants.expParamWetDry,
			// "Wet");
			// // dryWetBoolean = true;
			// wetBoolean = true;
			// }
			// }

			// if (this.Conclusions != null) {
			// if (this.Conclusions.toLowerCase().contains("dry")) {
			// // er.experimental_parameters.put(ExperimentalConstants.expParamWetDry,
			// "Dry");
			// // dryWetBoolean = true;
			// dryBoolean = true;
			// }
			// if (this.Conclusions.toLowerCase().contains("wet")) {
			// // er.experimental_parameters.put(ExperimentalConstants.expParamWetDry,
			// "Wet");
			// // dryWetBoolean = true;
			// wetBoolean = true;
			// }
			// }

			// if (!dryWetBoolean) {
			// er.experimental_parameters.put(ExperimentalConstants.expParamWetDry, "Not
			// Specified");
			// }
		}

		// Lipid concentration (% lipid)
		String lipidContentMax = null;
		String lipidContentMin = null;
		String lipidContentMean = null;
		String lipidContentUnit = null;
		if (this.Lipid_content_Unit != null && !this.Lipid_content_Unit.isEmpty()
				&& !this.Lipid_content_Unit.equalsIgnoreCase("Published Data")) {
			lipidContentMax = this.Lipid_content_MaxValue;
			lipidContentMin = this.Lipid_content_MinValue;
			lipidContentMean = this.Lipid_content_MeanValue;
			lipidContentUnit = this.Lipid_content_Unit;
		} else if (this.Lipid_Unit != null && !this.Lipid_Unit.isEmpty()) {
			lipidContentMax = this.Lipid_MaxValue;
			lipidContentMin = this.Lipid_MinValue;
			lipidContentMean = this.Lipid_MeanValue;
			lipidContentUnit = this.Lipid_Unit;
		} else if (this.Database.equals(ExperimentalConstants.sourceCanada)) {
			// Handle Canada-specific logic
			if (this.Comments != null && this.Comments.toLowerCase().contains("lipid content")) {
				Pattern lipidPattern = Pattern.compile("(\\d+\\.?\\d*)\\s*%");
				// Pattern lipidPattern = Pattern.compile("([0-9]+(?:\\.[0-9]+)?)\\s*%");
				Matcher lipidMatcher = lipidPattern.matcher(this.Comments);
				if (lipidMatcher.find()) {
					lipidContentMean = lipidMatcher.group(1);
					lipidContentUnit = "%";
					// er.experimental_parameters.put(ExperimentalConstants.expParamLipidPercent,
					// lipidString);
				}
			}
		}
		if (lipidContentMax != null || lipidContentMin != null || lipidContentMean != null) {
			lipidContentMax = convertLipidUnits(lipidContentMax, lipidContentUnit);
			lipidContentMin = convertLipidUnits(lipidContentMin, lipidContentUnit);
			lipidContentMean = convertLipidUnits(lipidContentMean, lipidContentUnit);

			ParameterValue pv = new ParameterValue();
			pv.parameter.name = ExperimentalConstants.expParamLipidPercent;
			pv.unit.abbreviation = ExperimentalConstants.str_dimensionless;

			if (lipidContentMax != null && !lipidContentMax.isEmpty()) {
				pv.value_max = Double.parseDouble(lipidContentMax);
			}
			if (lipidContentMin != null && !lipidContentMin.isEmpty()) {
				pv.value_min = Double.parseDouble(lipidContentMin);
			}
			if (lipidContentMean != null && !lipidContentMean.isEmpty()) {
				pv.value_point_estimate = Double.parseDouble(lipidContentMean);
			}

			er.parameter_values.add(pv);
		}

		// Method (SS vs kinetic)
		if (this.Calculation_basis != null && !this.Calculation_basis.isEmpty()) {
			er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod,
					WordUtils.capitalizeFully(this.Calculation_basis));
		}

		// Exposure duration (Quantiative exposure duration)
		if (this.Duration_Unit != null && !this.Duration_Unit.isEmpty()) {
			if (this.Duration_MaxValue != null && !this.Duration_MaxValue.isEmpty() && this.Duration_MinValue != null
					&& !this.Duration_MinValue.isEmpty()) {
				er.experimental_parameters.put(ExperimentalConstants.expParamExposureDuration,
						this.Duration_MinValue + " - " + this.Duration_MaxValue + " " + this.Duration_Unit);
			} else if (this.Duration_MeanValue != null && !this.Duration_MeanValue.isEmpty()) {
				er.experimental_parameters.put(ExperimentalConstants.expParamExposureDuration,
						this.Duration_MeanValue + " " + this.Duration_Unit);
			} else if (this.Duration_MinValue != null && !this.Duration_MinValue.isEmpty()) {
				er.experimental_parameters.put(ExperimentalConstants.expParamExposureDuration,
						"> " + this.Duration_MinValue + " " + this.Duration_Unit);
			} else if (this.Duration_MaxValue != null && !this.Duration_MaxValue.isEmpty()) {
				er.experimental_parameters.put(ExperimentalConstants.expParamExposureDuration,
						"< " + this.Duration_MaxValue + " " + this.Duration_Unit);
			}
		}

		// Tissue type (whole body, organ, lipid)
		String tissueType = null;
		if (this.Basis_for_the_BCF != null && !this.Basis_for_the_BCF.isEmpty()
				&& !this.Basis_for_the_BCF.toLowerCase().contains("other")) {
			tissueType = this.Basis_for_the_BCF;
		} else if (this.Basis_for_the_BCF_other != null && !this.Basis_for_the_BCF_other.isEmpty()
				&& !this.Basis_for_the_BCF_other.toLowerCase().contains("other")) {
			tissueType = this.Basis_for_the_BCF_other;
		} else if (this.Tissue_analyzed != null && !this.Tissue_analyzed.isEmpty()) {
			tissueType = this.Tissue_analyzed;
		} else if (this.Organ != null && !this.Organ.isEmpty()) {
			tissueType = this.Organ;
		}

		String responseSiteFinal = BCFUtilities.ResponseSiteFormatter.normalizeResponseSite(tissueType, er);
		if (responseSiteFinal != null && !responseSiteFinal.isEmpty()) {
			// Only put in the properly cleaned and formatted response site values
			er.experimental_parameters.put(ExperimentalConstants.expParamResponseSite, responseSiteFinal);
		}

		if(Basis_for_the_BCF!=null)
			er.experimental_parameters.put("Basis_for_the_BCF",Basis_for_the_BCF);
		
		// Temperature and pH
		setExperimentalParameters(er);

		// Handle propagation of assumed guideline information
		if (er.experimental_parameters.get(ExperimentalConstants.expParamGuideline) != null) {
			if (er.experimental_parameters.get(ExperimentalConstants.expParamGuideline)
					.equals(ExperimentalConstants.GUIDELINE_OECD_305)) {
				BCFUtilities.setOecd305Parameters(er);
			} else if (er.experimental_parameters.get(ExperimentalConstants.expParamGuideline).toString()
					.contains(ExperimentalConstants.GUIDELINE_EPA_OPPTS_850)) {
				BCFUtilities.setOecd305Parameters(er);
				er.updateNote("OPPTS 850.1730 guideline assumed to be similar enough to OECD 305 to update parameters");
			}
		}
	}

	// Adds all metadata for each of BCF data sets
	private void addMetadata(ExperimentalRecord er) {
		if (Database == null) {
			er.keep = false;
			er.reason = "Database is missing";
		} else if (Database.equals("Bioaccumulation fish CEFIC LRI")) {
			setObservationDuration(er);

			if (this.Reliability_score.contains("3") || this.Reliability_score.contains("4")) {
				er.keep = false;
				er.reason = "Insufficient reliability";
			} else {
				er.experimental_parameters.put(ExperimentalConstants.expParamReliability, Reliability_score);
			}
			if (Comments != null) {
				er.note = Comments;
			}
			er.reference = Reference_source;

			if (Water_type != null && !Water_type.isEmpty() && !Water_type.equalsIgnoreCase("not specified")) {
				Water_type = Water_type.toLowerCase().replace("fresh water", "freshwater")
						.replace("salt water", "saltwater").trim();
				if (Water_type.equalsIgnoreCase("fresh water")) {
					Water_type = "freshwater";
				} else if (Water_type.equalsIgnoreCase("natural water: freshwater")) {
					Water_type = "freshwater";
				} else if (Water_type.equalsIgnoreCase("natural water: marine")) {
					Water_type = "marine";
				}

				er.experimental_parameters.put(ExperimentalConstants.expParamMediaType, Water_type);
			}

			// er.experimental_parameters.put("Tissue", Organ);
			er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesLatin, Test_organisms_species);
			er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesCommon, Species_common_name);

//			setTemperature(er);
			// TemperatureCondition.getTemperatureCondition(er, Temperature);

			// setpH(er);
			if (Statistics != null) {
				er.note = Statistics;
			}

			LiteratureSource ls = new LiteratureSource();
			er.literatureSource = ls;
			if (Author != null) {
				ls.name = Author + " (" + Year + ")";
				ls.author = Author;
				ls.title = Title;
				ls.citation = Author + " (" + Year + "). " + ls.title + ". " + Reference_source;
			} else {
				ls.citation = Reference_source + " (" + Year + ")";
			}
		} else if (Database.equals("Bioaccumulation Canada")) {
			setObservationDuration(er);
			er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesLatin, Test_organisms_species);
		} else if (Database.equals("Bioconcentration and logKow NITE")) {
			setObservationDuration(er);

			// Water concentration (Quantitative water concentration)
			if (this.Exposure_concentration_MeanValue != null && !this.Exposure_concentration_MeanValue.isEmpty()
					&& this.Exposure_concentration_Unit != null && !this.Exposure_concentration_Unit.isEmpty()) {
				ParameterValue pv = new ParameterValue();
				pv.parameter.name = ExperimentalConstants.expParamWaterConcentration;
				pv.unit.abbreviation = ExperimentalConstants.str_g_L;
				pv.unit.name = "G_L";
				if (this.Exposure_concentration_Unit.equalsIgnoreCase(ExperimentalConstants.str_g_L)) {
					pv.value_point_estimate = Double.parseDouble(this.Exposure_concentration_MeanValue);
				} else if (this.Exposure_concentration_Unit.equalsIgnoreCase(ExperimentalConstants.str_mg_L)) {
					pv.value_point_estimate = Double.parseDouble(this.Exposure_concentration_MeanValue) / 1000.0;
				} else if (this.Exposure_concentration_Unit.equalsIgnoreCase(ExperimentalConstants.str_ug_L)) {
					pv.value_point_estimate = Double.parseDouble(this.Exposure_concentration_MeanValue) / 1000000.0;
				} else {
					System.out.println("Unhandled water concentration unit: " + this.Exposure_concentration_Unit);
				}
				er.parameter_values.add(pv);
			}

			if (Water_type != null && !Water_type.isEmpty() && !Water_type.equalsIgnoreCase("not specified")) {
//				System.out.println(Water_type);
				er.experimental_parameters.put(ExperimentalConstants.expParamMediaType, Water_type);
			}

			if (this.Water_media_type != null && !this.Water_media_type.isEmpty()
					&& !this.Water_media_type.equalsIgnoreCase("not specified")) {
				if (this.Water_media_type.equalsIgnoreCase("fresh water")) {
					this.Water_media_type = "freshwater";
				} else if (this.Water_media_type.equalsIgnoreCase("natural water: freshwater")) {
					this.Water_media_type = "freshwater";
				} else if (this.Water_media_type.equalsIgnoreCase("natural water: marine")) {
					this.Water_media_type = "marine";
				}
				System.out.println(this.Water_media_type);

				er.experimental_parameters.put(ExperimentalConstants.expParamMediaType, this.Water_media_type);
			}

			if (Test_guideline != null) {
				String guideline = BCFUtilities.TestGuidelineFormatter.normalizeTestGuideline(Test_guideline);
				if (guideline != null && !guideline.isEmpty()) {
					er.experimental_parameters.put(ExperimentalConstants.expParamGuideline, guideline);
				}
			}

			if (Year != null) {
				er.document_name = "NITE " + Year;
			}

			er.publicSourceOriginal = new PublicSource();

			// Simplify it because we cant find matching data in J-check:
			er.publicSourceOriginal.name = "Bioconcentration and logKow NITE";
			er.publicSourceOriginal.url = "https://www.nite.go.jp/en/chem/qsar/evaluation.html";
			er.publicSourceOriginal.description = "National Institute of Technology and Evaluation (Japan)";

			// if (Tissue_analyzed != null) {
			// er.experimental_parameters.put(ExperimentalConstants.expParamMediaType,
			// Water_type.toLowerCase().trim());
			// // er.experimental_parameters.put(ExperimentalConstants.expParamResponseSite,
			// Tissue_analyzed.toLowerCase().trim());
			// String responseSiteFinal =
			// BCFUtilities.ResponseSiteFormatter.normalizeResponseSite(Tissue_analyzed);
			// if (responseSiteFinal != null && !responseSiteFinal.isEmpty()) {
			// er.experimental_parameters.put(
			// ExperimentalConstants.expParamResponseSite,
			// responseSiteFinal
			// );
			// }
			er.updateNote(Statistics);
			// }
		} else if (Database.equals("ECHA REACH")) {
			setObservationDuration(er);
			setGuideline(er);

			DecimalFormat df = new DecimalFormat("0");

			if (Title != null) {
				er.document_name = Title;
				if (Year != null) {
					try {
						er.document_name += " " + df.format(Double.parseDouble(Year));
					} catch (Exception ex) {
						er.document_name += " " + Year;
						System.out.println(er.document_name);
					}
				}
			}

		}
	}

	private void setGuideline(ExperimentalRecord er) {

		JsonObject jo = new JsonObject();

		jo.addProperty("Test_guideline", Test_guideline);
		jo.addProperty("Test_guideline_0", Test_guideline_0);
		jo.addProperty("Test_guideline_other", Test_guideline_other);
		jo.addProperty("Test_guideline_other_0", Test_guideline_other_0);

		if (Test_guideline != null) {
			if (Test_guideline.toLowerCase().contains("other test guideline")) {
				String guideline = BCFUtilities.TestGuidelineFormatter.normalizeTestGuideline(Test_guideline_other);
				if (guideline != null && !guideline.isEmpty()) {
					er.experimental_parameters.put(ExperimentalConstants.expParamGuideline, guideline);
				}
				// System.out.println(gson.toJson(jo));
				// if(Test_guideline_other.contains("not reported")) return;
				// System.out.println("Test_guideline_other="+Test_guideline_other);
			} else {
				String guideline = BCFUtilities.TestGuidelineFormatter.normalizeTestGuideline(Test_guideline);
				if (guideline != null && !guideline.isEmpty()) {
					er.experimental_parameters.put(ExperimentalConstants.expParamGuideline, guideline);
				}
				// System.out.println("Test_guideline="+Test_guideline);
			}
		} else {
			if (Test_guideline_0 != null) {
				if (Test_guideline_0.toLowerCase().contains("other test guideline")) {
					String guideline = BCFUtilities.TestGuidelineFormatter
							.normalizeTestGuideline(Test_guideline_other_0);
					if (guideline != null && !guideline.isEmpty()) {
						er.experimental_parameters.put(ExperimentalConstants.expParamGuideline, guideline);
					}
					// System.out.println("Test_guideline_other_0="+Test_guideline_other_0);
				} else {
					String guideline = BCFUtilities.TestGuidelineFormatter.normalizeTestGuideline(Test_guideline_0);
					if (guideline != null && !guideline.isEmpty()) {
						er.experimental_parameters.put(ExperimentalConstants.expParamGuideline, guideline);
					}
					// System.out.println("Test_guideline_0="+Test_guideline_0);
				}
			} else {
				// System.out.println(gson.toJson(jo));
			}
		}

	}

	private void setObservationDuration(ExperimentalRecord er) {
		if (Duration_Unit == null) {
			// er.keep = false;
			// er.reason = "Missing duration unit";
			return;
		}

//		System.out.println(Duration_Qualifier);
		Double mean = getValueInDays(Duration_MeanValue, Duration_Unit);
		Double min = getValueInDays(Duration_MinValue, Duration_Unit);
		Double max = getValueInDays(Duration_MaxValue, Duration_Unit);

		String parameterName = "Observation duration";
		ParameterValue pv = new ParameterValue();
		pv.parameter.name = parameterName;
		if (min != null && max != null) {
			pv.value_min = min;
			pv.value_max = max;
		} else if (mean != null) {
			pv.value_point_estimate = mean;
		} else if (min != null) {
			pv.value_min = min;
		} else if (max != null) {
			pv.value_max = max;
		} else {
			pv.value_point_estimate = mean;
		}
		pv.unit.name = "DAYS";
		pv.unit.abbreviation = "days";

		er.parameter_values.add(pv);

	}

	public Double getValueInDays(String obs_duration, String units) {

		if (obs_duration == null)
			return null;

		if (obs_duration.contains("-")) {
			// Handle range values, e.g., "1-5"
			String[] parts = obs_duration.split("-");
			if (parts.length == 2) {
				try {
					Double low = Double.parseDouble(parts[0]);
					Double high = Double.parseDouble(parts[1]);
					obs_duration = String.valueOf((low + high) / 2);
				} catch (NumberFormatException e) {
					return null;
				}
			}
		}

		Double studyDurationValue = Double.parseDouble(obs_duration);

		switch (units) {

		case "d":
		case "dpf":
		case "dph":
		case "dpu":
			return studyDurationValue;
		case "wk":
			return studyDurationValue *= 7.0;
		case "mo":
			return studyDurationValue *= 30.0;
		case "yr":
			return studyDurationValue *= 365.0;
		case "h":
		case "hpf":
		case "hph":
			return studyDurationValue /= 24.0;
		case "mi":// minutes
			return studyDurationValue /= 1440.0;
		case "min": // minutes
			return studyDurationValue /= 1440.0;
		case "s":// seconds
			return studyDurationValue /= (1440.0 * 60);

		case "-":
		case "NR":
			// System.out.println("No study duration units for ToxVal ID " + toxval_id);
			return null;
		default:
			// System.out.println("Unknown observation duration units for ToxVal ID " +
			// test_id + ": " + obs_duration_unit);
			return null;
		}

	}

	/**
	 * Directly separates steady state and kinetic BCF values for NITE dataset and
	 * converts to experimental records different from other BCF data
	 * 
	 * @param propertyName
	 * @param htSpecies
	 * @return
	 */
	public ExperimentalRecord toExperimentalRecordBCF(Hashtable<String, Species> htSpeciesByBinomialName) {

		ExperimentalRecord er = new ExperimentalRecord();
		er.parameter_values = new ArrayList<>();
		setSourceInformation(er);
		setIdentifiers(er);

//		er.property_name=propertyName;
		er.experimental_parameters = new Hashtable<>();

		if (Endpoint == null) {
			er.keep = false;
			er.updateReason("Endpoint is null");
		} else if (Endpoint.equals("BCF")) {
			er.property_name = ExperimentalConstants.strBCF;
		} else if (Endpoint.equals("BCFss")) {
			er.property_name = ExperimentalConstants.strBCF;
			er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod,
					WordUtils.capitalizeFully(ExperimentalConstants.strMethodSteadyState));
		} else if (Endpoint.equals("BAF")) {
			er.property_name = ExperimentalConstants.strBAF;
		} else {
			logUniqueHandle("Handle Endpoint=" + Endpoint);
			er.keep=false;
			er.updateReason("Unknown endpoint:"+Endpoint);
			return er;
		}

		if (Predefined_substance_type != null) {
			if (!Predefined_substance_type.toLowerCase().contains("mono")) {
				// Chemicals can be Mono constituent, Polymer, UVCB, Unspecified
				er.keep = false;
				er.updateReason("Chemical is not a mono-constituent");
			}
		} else {
			// Do all QSAR Toolbox records utilize this field?
			// Shouldn't notate records that don't have this field to begin with
			// er.updateNote("No value for predefined substance type, chemical could be a
			// polymer or UVCB");
		}

		if (Calculation_basis != null) {
			// System.out.println(this.Row+"\t"+this.CAS_Number+"\t"+Endpoint + "\t" +
			// this.Calculation_basis);
			if (Calculation_basis.toLowerCase().contains("kinetic")) {
				er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod,
						ExperimentalConstants.strMethodKinetic);
			} else if (Calculation_basis.toLowerCase().contains("steady state")) {
				er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod,
						ExperimentalConstants.strMethodSteadyState);
			} else if (Calculation_basis.toLowerCase().contains("other")) {
				er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod,
						ExperimentalConstants.strMethodOther);
			}
		}

		if (Calculation_basis_other != null) {
			// System.out.println(this.Row+"\t"+this.CAS_Number+"\tCalculation_basis_other:"+Endpoint
			// + "\t" + this.Calculation_basis_other);
		}

		if (Basis_for_the_BCF != null) {
			// System.out.println(this.Row+"\t"+this.CAS_Number+"\tBasis_for_the_BCF:"+Endpoint
			// + "\t" + this.Basis_for_the_BCF);
		}

		if (Basis_for_the_BCF_other != null) {
			// System.out.println(this.Row+"\t"+this.CAS_Number+"\tBasis_for_the_BCF_other:"+Endpoint
			// + "\t" + this.Basis_for_the_BCF_other);
		}
		
		if (GLP_compliance != null) {
			er.experimental_parameters.put("Test guideline compliance", this.GLP_compliance);
		
			if (omitBasedOnGLPCompliance) {
				if (!this.GLP_compliance.startsWith("yes")) {
//				if (this.GLP_compliance.equals("no")) {	
					// if(!BiodegradationPropertyValues.isValidGuidelineCompliance(GLP_compliance))
					// {
					er.keep = false;
					er.updateReason("GLP compliance = " + this.GLP_compliance);
//					System.out.println(er.casrn+"\tGLP compliance = " + this.GLP_compliance);
				}
			}
		}


		setSpeciesParameters(htSpeciesByBinomialName, er);

		er.property_category = "bioconcentration";
		addMetadata(er);

		setPropertyValues(er, true);

		addNewExperimentalParameters(er);

		if (Value_Unit == null) {
			er.keep = false;
			er.updateReason("Units are null");
			return er;
		} else if (Value_Unit.equals("log(L/kg)")) {
			er.property_value_units_original = ExperimentalConstants.str_LOG_L_KG;
		} else if (Value_Unit.equals("dimensionless") || Value_Unit.equals("whole body w.w.") || Value_Unit.equals("%")
				|| Value_Unit.equals("BCF: bioconcentration factor") || Value_Unit.equals("L/Kg ww")) {
			er.property_value_units_original = ExperimentalConstants.str_L_KG;
		} else if (Value_Unit.toLowerCase().equals("folds") || Value_Unit.toLowerCase().equals("x")
				|| Value_Unit.toLowerCase().equals("kg/d") || Value_Unit.toLowerCase().contains("conc.")) {
			er.keep = false;
			er.updateReason("Units are invalid");
			return er;
		} else {
			logUniqueHandle("Handle Value_Unit=" + Value_Unit);
		}

		if (er.property_name != null)
			unitConverter.convertRecord(er);

		if (!er.hasNumericFinalValue()) {
			er.keep = false;
			er.reason = "No numeric final value";
		}

		return er;
	}

	public ExperimentalRecord toExperimentalRecordFishTox(String propertyName,
			Hashtable<String, List<Species>> htSpecies) {

		unitConverter.debug = false;// turns off warning about bad units- should only be turned off when satisfied
									// that all good units are handled

		ExperimentalRecord er = new ExperimentalRecord();
		er.parameter_values = new ArrayList<>();
		setSourceInformation(er);
		setIdentifiers(er);

		er.property_name = propertyName;
		er.experimental_parameters = new Hashtable<>();

		// boolean limitToFish=true;

		// setSpeciesParameters(htSpecies, limitToFish, er);

		if (Test_organisms_species != null && Test_organisms_species.contains("Other Test organisms")) {
			er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesLatin, Test_organisms_species_other);
		} else if (Test_organisms_species != null) {
			er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesLatin, Test_organisms_species);
		}

		if (Superclass != null) {
			if (Superclass.contains("Actinopterygii")) {
				er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesSupercategory, "Fish");
				// System.out.println(Test_organisms_species+"\tFish");
			} else {
				er.keep = false;
				er.reason = "Not fish";
				// System.out.println(Test_organisms_species+"\tNot fish");
			}
		} else {
			String supercategory = getSpeciesSupercategoryFishTox(htSpecies);
			if (supercategory != null) {
				er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesSupercategory, supercategory);
			}

			if (supercategory == null || !supercategory.equals("Fish")) {
				er.keep = false;
				er.reason = "Not a fish species";
			}
		}

		if (this.Water_media_type != null && !this.Water_media_type.isEmpty()
				&& !this.Water_media_type.equalsIgnoreCase("not specified")) {
			if (this.Water_media_type.equalsIgnoreCase("fresh water")) {
				this.Water_media_type = "freshwater";
			} else if (this.Water_media_type.equalsIgnoreCase("natural water: freshwater")) {
				this.Water_media_type = "freshwater";
			} else if (this.Water_media_type.equalsIgnoreCase("natural water: marine")) {
				this.Water_media_type = "marine";
			}

			er.experimental_parameters.put(ExperimentalConstants.expParamMediaType, this.Water_media_type);
		}

		// if(er.experimental_parameters.get("Species supercategory")==null) {
		// System.out.println(Test_organisms_species+"\t"+Superclass);
		// }

		if (Test_type == null) {
			er.keep = false;
			er.reason = "Missing exposure type";
		} else {
			if (Test_type.toLowerCase().contains("semi")) {
				er.experimental_parameters.put(ExperimentalConstants.expParamExposureType, "Renewal");
			} else {
				er.experimental_parameters.put(ExperimentalConstants.expParamExposureType, Test_type);
			}
			if (!Test_type.equals("Static") && !Test_type.equals("Flow-through") && !Test_type.equals("Semi-static")
					&& !Test_type.equals("Renewal")) {
				er.keep = false;
				er.reason = "Invalid exposure type";
			}
		}

		if (Endpoint == null || !Endpoint.equals("LC50")) {
			er.keep = false;
			er.reason = "Not LC50";
		}

		er.property_value_units_original = Value_Unit;

		if (Value_Qualifier != null) {
			if (Value_Qualifier.equals("ca."))
				Value_Qualifier = "~";
			er.property_value_numeric_qualifier = Value_Qualifier;
		}

		try {

			if (Value_MeanValue != null) {
				er.property_value_point_estimate_original = Double.parseDouble(Value_MeanValue);
				er.property_value_string = Value_MeanValue + " " + er.property_value_units_original;
			} else if (Value_MinValue != null && Value_MaxValue != null) {
				er.property_value_min_original = Double.parseDouble(Value_MinValue);
				er.property_value_max_original = Double.parseDouble(Value_MaxValue);
				er.property_value_string = Value_MinValue + " - " + Value_MaxValue + " "
						+ er.property_value_units_original;
			} else if (Value_MinValue != null) {
				er.property_value_min_original = Double.parseDouble(Value_MinValue);
				er.property_value_string = "> " + Value_MinValue + " " + er.property_value_units_original;
			} else if (Value_MaxValue != null) {
				er.property_value_min_original = Double.parseDouble(Value_MaxValue);
				er.property_value_string = "< " + Value_MaxValue + " " + er.property_value_units_original;
			}

		} catch (Exception e) {
			System.out.println("Parse error:\n" + gson.toJson(this));
			e.printStackTrace();
		}

		er.property_category = ExperimentalConstants.strAcuteAquaticToxicity;

		addMetadata(er);

		unitConverter.convertRecord(er);

		if (!er.hasNumericFinalValue()) {
			er.keep = false;
			er.reason = "No numeric final value";
			// System.out.println(ParseUtilities.gson.toJson(this));
		}

		if (er.keep) {
			if (er.chemical_name != null && er.chemical_name.contains("&"))
				System.out.println(er.chemical_name);
		}

		return er;

	}

	/**
	 * Filters BCF values based on whole organism and fish. Only used if no common
	 * name
	 * 
	 * @param er
	 * @param propertyName
	 */
	private void filterRecord(ExperimentalRecord er, String propertyName) {

		boolean limitToFish = false;
		if (propertyName.toLowerCase().contains("fish"))
			limitToFish = true;

		boolean limitToWholeBody = false;
		if (propertyName.toLowerCase().contains("whole"))
			limitToWholeBody = true;

		if (limitToWholeBody) {
			if (Organ == null || !Organ.toLowerCase().equals("whole body")) {
				er.keep = false;
				er.reason = "Not whole body";
			}
		}

		if (limitToFish) {
			if (Superclass != null) {
				if (!Superclass.toLowerCase().contains("actinopterygii")) {
					er.keep = false;
					er.reason = "not a fish";
				}
			} else {
				if (Test_organisms_species != null) {
					if (!Test_organisms_species.equals("Gnathopogon coerulescens")
							&& !Test_organisms_species.equals("Chasmichthys gulosus")
							&& !Test_organisms_species.equals("Cyprinodontidae")
							&& !Test_organisms_species.equals("Tilapia nilotica")
							&& !Test_organisms_species.equals("Salmo gairdneri")) {
						er.keep = false;
						er.reason = "not a fish";
					}
				}
			}
		}
	}

	private void setSpeciesParameters(Hashtable<String, Species> htSpeciesByBinomialName, ExperimentalRecord er) {
		if (Test_organisms_species != null) {

			if (Test_organisms_species.equalsIgnoreCase("Other Test Organisms (species)")) {
				er.keep = false;
				er.updateReason("Test_organisms_species is missing");
			} else if (htSpeciesByBinomialName.containsKey(Test_organisms_species.toLowerCase())) {
				Species species = htSpeciesByBinomialName.get(Test_organisms_species.toLowerCase());

				if (species.species_common != null) {
					er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesCommon, species.species_common);
				}

				if (species.species_scientific != null) {
					er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesLatin,
							species.species_scientific);
				}

				if (species.species_supercategory != null) {
					String supercategory = standardizeSupercategory(species);
					if (supercategory == null || supercategory.equals("not specified")) {
						er.keep = false;
						er.updateReason("unspecified supercategory");
					}
					er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesSupercategory, supercategory);
				} else {
					System.out.println("Couldnt set supercategory for " + Test_organisms_species);
					er.keep = false;
					er.updateReason("Couldn't set species supercategory");
				}
			} else {

				if (Test_organisms_species.equals("Gnathopogon Coerulescens")
						|| Test_organisms_species.equals("Ictalurus Nebulosus")
						|| Test_organisms_species.equals("Chasmichthys Gulosus")) {
					er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesSupercategory, "Fish");

				} else if (Test_organisms_species.equals("Asellus Brevicaudus")
						|| Test_organisms_species.equals("Porcellus Scaber")
						|| Test_organisms_species.equals("Paratya Compressa Compressa")) {
					er.experimental_parameters.put(ExperimentalConstants.expParamSpeciesSupercategory, "Crustaceans");
				} else {
					// System.out.println(Test_organisms_species+" not in species ht");
					er.keep = false;
					er.updateReason("Test_organisms_species not in species ht");
					System.out.println(Test_organisms_species + " not in species ht");
				}
			}
		} else {
			er.keep = false;
			er.updateReason("Test_organisms_species is missing");
		}
	}

	private String standardizeSupercategory(Species species) {
		if (species.species_supercategory.contains("fish")) {
			return "Fish";
		} else if (species.species_supercategory.contains("algae")) {
			return "Algae";
		} else if (species.species_supercategory.contains("crustaceans")) {
			return "Crustaceans";
		} else if (species.species_supercategory.contains("insects/spiders")) {
			return "Insects/spiders";
		} else if (species.species_supercategory.contains("molluscs")) {
			return "Molluscs";
		} else if (species.species_supercategory.contains("worms")) {
			return "Worms";
		} else if (species.species_supercategory.contains("invertebrates")) {
			return "Invertebrates";
		} else if (species.species_supercategory.contains("flowers, trees, shrubs, ferns")) {
			return "Flowers, trees, shrubs, ferns";
		} else if (species.species_supercategory.contains("microorganisms")) {
			return "Microorganisms";
		} else if (species.species_supercategory.contains("amphibians")) {
			return "Amphibians";
		} else if (species.species_supercategory.equals("omit")) {
			return "Omit";
		} else if (species.species_supercategory.equals("not specified")) {
			return "not specified";
		} else {
			logUniqueHandle("Handle\t" + Species_common_name + "\t" + species.species_supercategory);
			return null;
		}
	}

	private String getSpeciesSupercategoryFishTox(Hashtable<String, List<Species>> htSpecies) {

		if (Test_organisms_species != null && Test_organisms_species.contains("Other Test organisms")
				&& htSpecies.containsKey(Test_organisms_species_other.toLowerCase())) {
			List<Species> speciesList = htSpecies.get(Test_organisms_species_other.toLowerCase());

			for (Species species : speciesList) {
				if (species.species_supercategory.contains("fish")) {
					return "Fish";
				} else if (species.species_supercategory.contains("algae")) {
					return "Algae";
				} else if (species.species_supercategory.contains("crustaceans")) {
					return "Crustaceans";
				} else if (species.species_supercategory.contains("insects/spiders")) {
					return "Insects/spiders";
				} else if (species.species_supercategory.contains("molluscs")) {
					return "Molluscs";
				} else if (species.species_supercategory.contains("worms")) {
					return "Worms";
				} else if (species.species_supercategory.contains("invertebrates")) {
					return "Invertebrates";
				} else if (species.species_supercategory.contains("flowers, trees, shrubs, ferns")) {
					return "Flowers, trees, shrubs, ferns";
				} else if (species.species_supercategory.contains("microorganisms")) {
					return "Microorganisms";
				} else if (species.species_supercategory.equals("amphibians")
						|| species.species_supercategory.equals("amphibians; standard test species")) {
					return "Amphibians";
				} else if (species.species_supercategory.equals("reptiles")) {
					return "Reptiles";
				} else if (species.species_supercategory.equals("omit")) {
					return "Omit";
				} else if (!Test_organisms_species_other.toLowerCase().contains("see below")
						&& !Test_organisms_species_other.contains("see below")
						&& !Test_organisms_species_other.contains("not specified")
						&& !Test_organisms_species_other.equals("Other")
						&& !Test_organisms_species_other.contains("no data")) {
					System.out
							.println("Handle\t" + Test_organisms_species_other + "\t" + species.species_supercategory);
				}
			}
		} else if (Test_organisms_species != null && htSpecies.containsKey(Test_organisms_species.toLowerCase())) {

			List<Species> speciesList = htSpecies.get(Test_organisms_species.toLowerCase());

			for (Species species : speciesList) {

				// if(species.species_scientific!=null) {
				// if
				// (!species.species_scientific.toLowerCase().equals(this.scientific_name.toLowerCase()))
				// {
				// System.out.println(this.scientific_name+"\t"+species.species_scientific+"\tmismatch");
				// }
				// } else {
				//// System.out.println(common_name+"\tspecies has null scientific");
				// }

				if (species.species_supercategory.contains("fish")) {
					return "Fish";
				} else if (species.species_supercategory.contains("algae")) {
					return "Algae";
				} else if (species.species_supercategory.contains("crustaceans")) {
					return "Crustaceans";
				} else if (species.species_supercategory.contains("insects/spiders")) {
					return "Insects/spiders";
				} else if (species.species_supercategory.contains("molluscs")) {
					return "Molluscs";
				} else if (species.species_supercategory.contains("worms")) {
					return "Worms";
				} else if (species.species_supercategory.contains("invertebrates")) {
					return "Invertebrates";
				} else if (species.species_supercategory.contains("flowers, trees, shrubs, ferns")) {
					return "Flowers, trees, shrubs, ferns";
				} else if (species.species_supercategory.contains("microorganisms")) {
					return "Microorganisms";
				} else if (species.species_supercategory.equals("amphibians")
						|| species.species_supercategory.equals("amphibians; standard test species")) {
					return "Amphibians";
				} else if (species.species_supercategory.equals("reptiles")) {
					return "Reptiles";
				} else if (species.species_supercategory.equals("omit")) {
					return "Omit";
				} else if (!Test_organisms_species.toLowerCase().contains("see below")
						&& !Test_organisms_species.contains("see below")
						&& !Test_organisms_species.contains("not specified") && !Test_organisms_species.equals("Other")
						&& !Test_organisms_species.contains("no data")) {
					logUniqueHandle("Handle\t" + Test_organisms_species + "\t" + species.species_supercategory);
				}
			}
		} else if (Test_organisms_species != null && !Test_organisms_species.toLowerCase().contains("other")) {
			System.out.println("missing in hashtable:\t" + "*" + Test_organisms_species.toLowerCase() + "*");
		}

		return null;
	}

	static class Species {
		Integer id;
		String species_common;
		String species_scientific;
		String species_supercategory;
		String habitat;
	}

	/**
	 * this works for prod_dsstox- not v93 version since species table is different
	 * 
	 * @param tvq
	 * @return
	 */
	public static Hashtable<String, List<Species>> createSupercategoryHashtable(Connection conn) {
		Hashtable<String, List<Species>> htSpecies = new Hashtable<>();

		String sql = "select species_id, species_common, species_scientific, species_supercategory, habitat from species";

		try {

			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(sql);

			while (rs.next()) {

				Species species = new Species();

				species.id = rs.getInt(1);
				species.species_common = rs.getString(2);
				species.species_scientific = rs.getString(3);
				species.species_supercategory = rs.getString(4);
				species.habitat = rs.getString(5);

				if (htSpecies.get(species.species_common) == null) {
					List<Species> speciesList = new ArrayList<>();
					speciesList.add(species);
					htSpecies.put(species.species_common, speciesList);
				} else {
					List<Species> speciesList = htSpecies.get(species.species_common);
					speciesList.add(species);
				}
			}

			// System.out.println(sql);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return htSpecies;
	}

	void putEntry(Hashtable<String, List<Species>> htSpecies, String species_common, String supercategory) {

		if (htSpecies.get(species_common) == null) {
			List<Species> speciesList = new ArrayList<>();
			Species species = new Species();
			species.species_common = species_common;
			species.species_supercategory = supercategory;
			speciesList.add(species);
			htSpecies.put(species_common, speciesList);
		} else {
			List<Species> speciesList = htSpecies.get(species_common);

			Species species = new Species();
			species.species_common = species_common;
			species.species_supercategory = supercategory;
			speciesList.add(species);
		}

	}

//	public ExperimentalRecord toExperimentalRecordBAFNITE(String propertyName,
//			Hashtable<String, List<Species>> htSpecies) {
//		// TODO Auto-generated method stub
//		return null;
//	}

}