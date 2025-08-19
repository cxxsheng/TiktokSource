package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ShareMessageModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;
    public final long errno;
    public final String errtips;
    public String message;

    @JvmStatic
    public static final ShareMessageModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    /* loaded from: classes30.dex */
    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public String activityId;
        public boolean canMountAnchor;
        public String cardType;
        public String carddata;
        public String description;
        public String imageurl;
        public Boolean isDefaultDesc;
        public Boolean isDefaultImageUrl;
        public Boolean isDefaultTitle;
        public String miniimageurl;
        public String shareextra;
        public String title;
        public String token;
        public String ugurl;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public DataModel(JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this._rawJson_ = _rawJson_;
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                DataModel dataModel = new DataModel(json);
                dataModel.token = json.optString("token", null);
                dataModel.ugurl = json.optString("ug_url", null);
                dataModel.title = json.optString(MiPushMessage.KEY_TITLE, null);
                dataModel.description = json.optString(MiPushMessage.KEY_DESC, null);
                dataModel.imageurl = json.optString("image_url", null);
                dataModel.miniimageurl = json.optString("mini_image_url", null);
                dataModel.shareextra = json.optString("share_extra", null);
                dataModel.isDefaultTitle = Boolean.valueOf(json.optBoolean("is_default_title", false));
                dataModel.isDefaultImageUrl = Boolean.valueOf(json.optBoolean("is_default_image_url", false));
                dataModel.isDefaultDesc = Boolean.valueOf(json.optBoolean("is_default_desc", false));
                dataModel.carddata = json.optString("card_data", null);
                dataModel.activityId = json.optString("activity_id", null);
                dataModel.canMountAnchor = json.optBoolean("can_mount_anchor", false);
                dataModel.cardType = json.optString("card_type", null);
                return dataModel;
            }
        }
    }

    public static final class Companion {
        @JvmStatic
        public final ShareMessageModel parseModel(JSONObject json) throws RespParamError {
            Intrinsics.checkNotNullParameter(json, "json");
            long j = JSONObjectProtectorUtils.getLong(json, "err_no");
            String errtipsPm = JSONObjectProtectorUtils.getString(json, "err_tips");
            Intrinsics.checkNotNullExpressionValue(errtipsPm, "errtipsPm");
            if (errtipsPm.length() == 0) {
                throw new RespParamError("server data:err_tips is empty!");
            }
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            ShareMessageModel shareMessageModel = new ShareMessageModel(j, errtipsPm, companion.parseModel(jSONObject), json);
            shareMessageModel.message = json.optString("message", null);
            return shareMessageModel;
        }
    }

    public ShareMessageModel(long j, String errtips, DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(errtips, "errtips");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this.errtips = errtips;
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
