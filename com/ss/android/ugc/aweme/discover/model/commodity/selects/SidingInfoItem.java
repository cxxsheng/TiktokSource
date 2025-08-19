package com.ss.android.ugc.aweme.discover.model.commodity.selects;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes49.dex */
public final class SidingInfoItem extends SortItem {
    public static final Companion Companion = new Companion();

    @SerializedName("format")
    public String fromFormat;

    @SerializedName("image")
    public UrlModel fromImage;

    @SerializedName("to_format")
    public String toFormat;

    @SerializedName("to_image")
    public UrlModel toImage;

    public static final class Companion {
    }
}
