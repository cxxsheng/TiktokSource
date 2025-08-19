package com.ss.android.ugc.aweme.live.livehostimpl;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes.dex */
public class LiveNetworkConfig {

    @SerializedName("black_headers")
    public List<String> headers;

    @SerializedName("black_params")
    public List<String> params;

    @SerializedName("paths")
    public List<String> paths;
}
