package com.ss.android.ugc.aweme.search.visualsearch.searchvtag;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchVTagInfo implements Serializable {

    @SerializedName("bbox")
    public BBox bBox;

    @SerializedName("end")
    public Integer end;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, ? extends Object> extra;

    @SerializedName("mob_extra")
    public Map<String, String> mobExtra;

    @SerializedName("top1_product")
    public ProductInfo productInfo;

    @SerializedName("score")
    public Float score;

    @SerializedName("screen_shot_title")
    public ScreenShotTitle screenShotTitle;

    @SerializedName("start")
    public Integer start;

    @SerializedName("tag_coord")
    public TagCoordination tagCoordination;

    @SerializedName("tag_id")
    public String tagId;

    @SerializedName("tag_name")
    public String tagName;

    @SerializedName("tag_space")
    public String tagSpace;

    @SerializedName("tag_type")
    public String tagType;

    @SerializedName("tag_uid")
    public String tagUid;

    @SerializedName("target_channel")
    public String targetChannel;

    public final boolean isDrawCircleTag() {
        return Intrinsics.areEqual(this.tagUid, "search_select_item");
    }

    public final boolean isMovieTag() {
        return Intrinsics.areEqual(this.tagSpace, "film");
    }
}
