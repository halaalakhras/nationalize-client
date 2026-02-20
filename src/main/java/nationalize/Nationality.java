package nationalize;

import com.google.gson.annotations.SerializedName;

import java.util.List;

import org.apache.commons.lang3.builder.ReflectionToStringBuilder;

import org.apache.commons.lang3.builder.ToStringStyle;

@lombok.Data
public class Nationality {

    private long count;
    private String name;

    @SerializedName("country")
    private List<Country> countries;


    @lombok.Data
    public static class Country {

        private String countryId;
        private float probability;


        }

    //we are missing a tostring method to print the argument on the command line. the task in lab 1 is to add it as follows
    }


