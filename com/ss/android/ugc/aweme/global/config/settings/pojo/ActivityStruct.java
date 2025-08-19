package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes47.dex */
public class ActivityStruct {

    @SerializedName("activity_name")
    public String activityName;

    @SerializedName("comment_icon")
    public UrlModel commentIcon;

    @SerializedName("digg_icon")
    public UrlModel diggIcon;

    @SerializedName("in_activity")
    public Boolean inActivity;

    @SerializedName("share_icon")
    public UrlModel shareIcon;

    @SerializedName("share_tip_icon")
    public UrlModel shareTipIcon;

    @SerializedName("shot_icon")
    public UrlModel shotIcon;

    @SerializedName("undigg_icon")
    public UrlModel undiggIcon;

    @SerializedName("watermark_struct")
    public WatermarkStruct watermarkStruct;

    @SerializedName("hash_tags")
    public List<String> hashTags = new ArrayList();

    @SerializedName("activity_sticker_id_array")
    public List<String> activityStickerIdArray = new ArrayList();

    public List<String> getActivityStickerIdArray() {
        return this.activityStickerIdArray;
    }

    public List<String> getHashTags() {
        return this.hashTags;
    }

    public String getActivityName() throws NullValueException {
        String str = this.activityName;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public UrlModel getCommentIcon() throws NullValueException {
        UrlModel urlModel = this.commentIcon;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public UrlModel getDiggIcon() throws NullValueException {
        UrlModel urlModel = this.diggIcon;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public Boolean getInActivity() throws NullValueException {
        Boolean bool = this.inActivity;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public UrlModel getShareIcon() throws NullValueException {
        UrlModel urlModel = this.shareIcon;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public UrlModel getShareTipIcon() throws NullValueException {
        UrlModel urlModel = this.shareTipIcon;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public UrlModel getShotIcon() throws NullValueException {
        UrlModel urlModel = this.shotIcon;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public UrlModel getUndiggIcon() throws NullValueException {
        UrlModel urlModel = this.undiggIcon;
        if (urlModel != null) {
            return urlModel;
        }
        throw new NullValueException();
    }

    public WatermarkStruct getWatermarkStruct() throws NullValueException {
        WatermarkStruct watermarkStruct = this.watermarkStruct;
        if (watermarkStruct != null) {
            return watermarkStruct;
        }
        throw new NullValueException();
    }
}
