package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes6.dex */
public class ShareGoodWindowContent extends BaseContent {

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("ecom_share_track_params")
    public String ecomShareTrackParams;

    @SerializedName("name")
    public String name;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_id")
    public String userId;

    @SerializedName("sec_user_id")
    public String secUserId = "";

    @SerializedName("entrance_location")
    public String entranceLocation = "message";

    public UrlModel getAvatar() {
        return this.avatar;
    }

    public String getEcomShareTrackParams() {
        return this.ecomShareTrackParams;
    }

    public String getEntranceLocation() {
        return this.entranceLocation;
    }

    public String getName() {
        return this.name;
    }

    public String getSecUserId() {
        return this.secUserId;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUserId() {
        return this.userId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("good_window");
        Bundle extras = sharePackageLIZ.getExtras();
        extras.putSerializable("video_cover", getAvatar());
        extras.putString("user_id", getUserId());
        if (!TextUtils.isEmpty(getSecUserId())) {
            sharePackageLIZ.getExtras().putString("sec_user_id", getSecUserId());
        }
        if (this.ecomShareTrackParams != null) {
            PlatformAbility.LIZIZ.getShopping().LJJ();
            extras.putString("ecom_share_track_params", this.ecomShareTrackParams);
        }
        sharePackageLIZ.getExtras().putString("name", getName());
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114062));
            sb.append(" ");
            sb.append(getName());
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114062);
        }
        return String.format(Locale.getDefault(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114061), getName());
    }

    public void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public void setEcomShareTrackParams(String str) {
        this.ecomShareTrackParams = str;
    }

    public void setEntranceLocation(String str) {
        this.entranceLocation = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSecUserId(String str) {
        this.secUserId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public static UrlModel tryParseUrlModel(Serializable serializable) {
        if (serializable == null) {
            return null;
        }
        try {
            return (UrlModel) new Gson().fromJson(new Gson().toJson(serializable), UrlModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha147", "trpaurmod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static ShareGoodWindowContent fromSharePackage(SharePackage sharePackage) {
        ShareGoodWindowContent shareGoodWindowContent = new ShareGoodWindowContent();
        String string = sharePackage.getExtras().getString("user_id");
        String string2 = sharePackage.getExtras().getString("sec_user_id");
        sharePackage.getExtras().getString("user_count");
        sharePackage.getExtras().getString("promotion_id");
        sharePackage.getExtras().getString("product_id");
        String string3 = sharePackage.getExtras().getString("name");
        Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
        if (serializable instanceof UrlModel) {
            shareGoodWindowContent.avatar = (UrlModel) serializable;
        } else {
            shareGoodWindowContent.avatar = tryParseUrlModel(serializable);
        }
        shareGoodWindowContent.name = string3;
        shareGoodWindowContent.userId = string;
        if (!TextUtils.isEmpty(string2)) {
            shareGoodWindowContent.secUserId = string2;
        }
        Bundle extras = sharePackage.getExtras();
        PlatformAbility.LIZIZ.getShopping().LJJ();
        shareGoodWindowContent.ecomShareTrackParams = extras.getString("ecom_share_track_params");
        shareGoodWindowContent.type = 0;
        return shareGoodWindowContent;
    }
}
