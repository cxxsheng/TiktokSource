package com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class SicilyCommon {

    public static final class SicilyUrlStruct implements Serializable {
        public static final long serialVersionUID = 0;

        @SerializedName("dark_cover_color")
        public String darkCoverColor;

        @SerializedName("data_size")
        public long dataSize;

        @SerializedName("download_url_list")
        public List<String> downloadUrlList;

        @SerializedName("file_cs")
        public String fileCs;

        @SerializedName("file_hash")
        public String fileHash;
        public String format;
        public int height;
        public boolean invalid;
        public String key;

        @SerializedName("light_cover_color")
        public String lightCoverColor;

        @SerializedName("player_access_key")
        public String playerAccessKey;
        public String uri;

        @SerializedName("url_key")
        public String urlKey;

        @SerializedName("url_list")
        public List<String> urlList;
        public int width;
    }
}
