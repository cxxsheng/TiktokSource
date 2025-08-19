package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes54.dex */
public class SearchMovieBanner {

    @SerializedName("agid")
    public String agid;

    @SerializedName("aid")
    public String aid;

    @SerializedName("cid")
    public String cid;

    @SerializedName("eid")
    public String eid;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("poster")
    public UrlModel poster;

    @SerializedName("schema")
    public String schema;

    @SerializedName("schema_type")
    public int schemaType;

    @SerializedName("source_type")
    public String sourceType;

    @SerializedName("sub_title")
    public String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
}
