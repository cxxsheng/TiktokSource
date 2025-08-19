package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class ShareUserContent extends BaseContent {

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("cover_url")
    public List<UrlModel> awemeCoverList;

    @SerializedName("cover_items")
    public List<String> awemeIdList;

    @SerializedName("desc")
    public String desc;

    @SerializedName("ecom_share_track_params")
    public String ecomShareTrackParams;

    @SerializedName("is_secret")
    public boolean isSecret;

    @SerializedName("life_share_ext")
    public String lifeShareExt;

    @SerializedName("name")
    public String name;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("secUID")
    public String secUid;

    @SerializedName("signature")
    public String signature;

    @SerializedName("source")
    public String source;

    @SerializedName("uid")
    public String uid;

    public UrlModel getAvatar() {
        return this.avatar;
    }

    public List<UrlModel> getAwemeCoverList() {
        return this.awemeCoverList;
    }

    public List<String> getAwemeIdList() {
        return this.awemeIdList;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getEcomShareTrackParams() {
        return this.ecomShareTrackParams;
    }

    public String getLifeShareExt() {
        return this.lifeShareExt;
    }

    public String getName() {
        return this.name;
    }

    public String getPushDetail() {
        return this.pushDetail;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public String getSignature() {
        return this.signature;
    }

    public String getSource() {
        return this.source;
    }

    public String getUid() {
        return this.uid;
    }

    public boolean isSecret() {
        return this.isSecret;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("user");
        sharePackageLIZ.getExtras().putSerializable("video_cover", getAvatar());
        if (this.ecomShareTrackParams != null) {
            Bundle extras = sharePackageLIZ.getExtras();
            PlatformAbility.LIZIZ.getShopping().LJJ();
            extras.putString("ecom_share_track_params", this.ecomShareTrackParams);
        }
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114ca5));
            sb.append(" ");
            sb.append(getName());
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114ca5);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ca4, getName());
    }

    public void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public void setAwemeCoverList(List<UrlModel> list) {
        this.awemeCoverList = list;
    }

    public void setAwemeIdList(List<String> list) {
        this.awemeIdList = list;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setEcomShareTrackParams(String str) {
        this.ecomShareTrackParams = str;
    }

    public void setLifeShareExt(String str) {
        this.lifeShareExt = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public void setSecUid(String str) {
        this.secUid = str;
    }

    public void setSecret(boolean z) {
        this.isSecret = z;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public static ShareUserContent obtainAIContent(IMUser iMUser) {
        ShareUserContent shareUserContent = new ShareUserContent();
        shareUserContent.setType(2502);
        shareUserContent.uid = iMUser.getUid();
        shareUserContent.secUid = iMUser.getSecUid();
        shareUserContent.name = iMUser.getNickName();
        shareUserContent.setSignature(iMUser.getSignature());
        shareUserContent.setAvatar(iMUser.getDisplayAvatar());
        return shareUserContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114ca5));
            sb.append(" ");
            sb.append(getName());
            return StringBuilderCache.release(sb);
        }
        if (i == 2) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114ca5);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ca4, getName());
    }

    public static ShareUserContent fromSharePackage(SharePackage sharePackage) {
        ShareUserContent shareUserContent = new ShareUserContent();
        shareUserContent.uid = sharePackage.getExtras().getString("uid");
        shareUserContent.secUid = sharePackage.getExtras().getString("sec_user_id");
        shareUserContent.name = sharePackage.getExtras().getString("name");
        shareUserContent.desc = sharePackage.getExtras().getString("desc");
        shareUserContent.source = sharePackage.getExtras().getString("source");
        shareUserContent.isSecret = sharePackage.getExtras().getBoolean("is_secret");
        Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
        if (serializable instanceof UrlModel) {
            shareUserContent.avatar = (UrlModel) serializable;
        }
        shareUserContent.pushDetail = sharePackage.getExtras().getString("name");
        shareUserContent.lifeShareExt = sharePackage.getExtras().getString("life_share_ext");
        String string = sharePackage.getExtras().getString("aweme_cover_list");
        if (!TextUtils.isEmpty(string)) {
            shareUserContent.awemeCoverList = (List) JsonParseUtils.LIZJ(string, List.class);
        }
        ArrayList<String> stringArrayList = sharePackage.getExtras().getStringArrayList("aweme_id_list");
        if (!ListUtils.isEmpty(stringArrayList)) {
            shareUserContent.awemeIdList = stringArrayList;
        }
        Bundle extras = sharePackage.getExtras();
        PlatformAbility.LIZIZ.getShopping().LJJ();
        shareUserContent.ecomShareTrackParams = extras.getString("ecom_share_track_params");
        return shareUserContent;
    }
}
