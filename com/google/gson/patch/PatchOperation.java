package com.google.gson.patch;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;

/* loaded from: classes21.dex */
public class PatchOperation {

    @SerializedName("op")
    public String op;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("value")
    public JsonElement value;
}
