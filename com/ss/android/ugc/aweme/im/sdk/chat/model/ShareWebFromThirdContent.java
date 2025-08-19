package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import X.C503220Jhd;
import X.C579310Mh4;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes6.dex */
public class ShareWebFromThirdContent extends BaseContent implements IThirdShareContent {

    @SerializedName("client_key")
    public String clientKey;

    @SerializedName("desc")
    public String desc;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName(Constants.PACKAGE_NAME)
    public String packageName;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("source_icon")
    public UrlModel sourceIcon;

    @SerializedName("source_title")
    public String sourceTitle;

    @SerializedName("sub_type")
    public int subType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type_desc")
    public String typeDesc;

    public String getClientKey() {
        return this.clientKey;
    }

    public String getDesc() {
        return this.desc;
    }

    public UrlModel getIcon() {
        return this.icon;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getPushDetail() {
        return this.pushDetail;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.IThirdShareContent
    public String getSDKClientKey() {
        return this.clientKey;
    }

    public UrlModel getSourceIcon() {
        return this.sourceIcon;
    }

    public String getSourceTitle() {
        return this.sourceTitle;
    }

    public int getSubType() {
        return this.subType;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTypeDesc() {
        return this.typeDesc;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("web");
        sharePackageLIZ.getExtras().putBoolean("share_from_third", true);
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114d0e));
            sb.append(" ");
            sb.append(getTitle());
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114d0e);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d0d, getTitle());
    }

    public void setClientKey(String str) {
        this.clientKey = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public void setSourceIcon(UrlModel urlModel) {
        this.sourceIcon = urlModel;
    }

    public void setSourceTitle(String str) {
        this.sourceTitle = str;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTypeDesc(String str) {
        this.typeDesc = str;
    }

    public static ShareWebFromThirdContent fromSharePackage(SharePackage sharePackage) {
        ShareWebFromThirdContent shareWebFromThirdContent = new ShareWebFromThirdContent();
        shareWebFromThirdContent.setSubType(1);
        shareWebFromThirdContent.setTitle(sharePackage.getTitle());
        shareWebFromThirdContent.setDesc(sharePackage.getDescription());
        String string = sharePackage.getExtras().getString("thumb_url");
        if (C579310Mh4.LJFF == null) {
            C579310Mh4.LJFF = new C503220Jhd();
        }
        C579310Mh4.LJFF.getClass();
        shareWebFromThirdContent.setIcon(C503220Jhd.LIZ(string));
        String string2 = sharePackage.getExtras().getString("url_for_im_share");
        if (TextUtils.isEmpty(string2)) {
            string2 = sharePackage.getUrl();
        }
        shareWebFromThirdContent.setOpenUrl(string2);
        shareWebFromThirdContent.setPushDetail(sharePackage.getTitle());
        String string3 = sharePackage.getExtras().getString("app_name");
        shareWebFromThirdContent.setSourceTitle(string3);
        shareWebFromThirdContent.setTypeDesc(string3);
        String string4 = sharePackage.getExtras().getString("app_icon");
        if (C579310Mh4.LJFF == null) {
            C579310Mh4.LJFF = new C503220Jhd();
        }
        C579310Mh4.LJFF.getClass();
        shareWebFromThirdContent.setSourceIcon(C503220Jhd.LIZ(string4));
        if (shareWebFromThirdContent.getIcon() == null) {
            shareWebFromThirdContent.setIcon(shareWebFromThirdContent.getSourceIcon());
        }
        shareWebFromThirdContent.setPackageName(sharePackage.getExtras().getString(Constants.PACKAGE_NAME));
        shareWebFromThirdContent.setType(6001);
        shareWebFromThirdContent.setClientKey(sharePackage.getExtras().getString("client_key"));
        return shareWebFromThirdContent;
    }
}
