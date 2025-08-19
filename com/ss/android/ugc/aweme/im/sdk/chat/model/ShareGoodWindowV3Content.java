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
public class ShareGoodWindowV3Content extends BaseContent {

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("ecom_share_track_params")
    public String ecomShareTrackParams;

    @SerializedName("name")
    public String name;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("sec_shop_id")
    public String secShopId = "";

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

    public String getSecShopId() {
        return this.secShopId;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("good_window_v3");
        Bundle extras = sharePackageLIZ.getExtras();
        extras.putSerializable("video_cover", getAvatar());
        sharePackageLIZ.getExtras().putString("sec_shop_id", getSecShopId());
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
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114067));
            sb.append(" ");
            sb.append(getName());
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114067);
        }
        return String.format(Locale.getDefault(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114066), getName());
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

    public void setSecShopId(String str) {
        this.secShopId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public static UrlModel tryParseUrlModel(Serializable serializable) {
        if (serializable == null) {
            return null;
        }
        try {
            return (UrlModel) new Gson().fromJson(new Gson().toJson(serializable), UrlModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha103", "trpaurmod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static ShareGoodWindowV3Content fromSharePackage(SharePackage sharePackage) {
        ShareGoodWindowV3Content shareGoodWindowV3Content = new ShareGoodWindowV3Content();
        String string = sharePackage.getExtras().getString("sec_shop_id");
        sharePackage.getExtras().getString("user_count");
        sharePackage.getExtras().getString("promotion_id");
        sharePackage.getExtras().getString("product_id");
        String string2 = sharePackage.getExtras().getString("name");
        Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
        if (serializable instanceof UrlModel) {
            shareGoodWindowV3Content.avatar = (UrlModel) serializable;
        } else {
            shareGoodWindowV3Content.avatar = tryParseUrlModel(serializable);
        }
        shareGoodWindowV3Content.name = string2;
        if (!TextUtils.isEmpty(string)) {
            shareGoodWindowV3Content.secShopId = string;
        }
        Bundle extras = sharePackage.getExtras();
        PlatformAbility.LIZIZ.getShopping().LJJ();
        shareGoodWindowV3Content.ecomShareTrackParams = extras.getString("ecom_share_track_params");
        shareGoodWindowV3Content.type = 6400;
        return shareGoodWindowV3Content;
    }
}
