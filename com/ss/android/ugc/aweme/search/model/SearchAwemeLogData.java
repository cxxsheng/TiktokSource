package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import java.util.Map;

/* loaded from: classes15.dex */
public class SearchAwemeLogData extends DynamicPatch {

    @SerializedName("index")
    public int index;

    @SerializedName("log_data")
    public Map<String, String> serverLogData;
}
