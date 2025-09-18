package com.example.irisclient.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetResponse {
    private String status;
    private String message;
    private DataWrapper data;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DataWrapper {
        private List<Asset> assets;
        private State state;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Asset {
        private Integer asset_id;
        private String asset_uuid;
        private String asset_name;
        private String asset_type;
        private String asset_icon_compromised;
        private String asset_icon_not_compromised;
        private String asset_description;
        private String asset_domain;
        private Integer asset_compromise_status_id;
        private String asset_ip;
        private Integer asset_type_id;
        private String analysis_status;
        private Integer analysis_status_id;
        private String asset_tags;
        private List<Link> link;
        private List<IocLink> ioc_links;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Link {
        private String case_name;
        private String case_open_date;
        private String asset_description;
        private Integer asset_compromise_status_id;
        private Integer asset_id;
        private Integer case_id;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class IocLink {
        private Integer ioc_id;
        private String ioc_value;
        private Integer asset_id;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class State {
        private Integer object_state;
        private String object_last_update;
    }
}
