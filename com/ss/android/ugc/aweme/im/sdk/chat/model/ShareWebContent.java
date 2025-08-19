package com.ss.android.ugc.aweme.im.sdk.chat.model;

import O.O;
import X.C0MPM;
import X.C1740710vI2;
import X.C1745020vOz;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes6.dex */
public class ShareWebContent extends AbsShareWebContent {

    @SerializedName("activity_slogan")
    public String activityText;

    @SerializedName("awe_type")
    public int aweType;

    @SerializedName("bg_url")
    public String bgUrl;

    @SerializedName("big_pic_url")
    public String bigPicUrl;

    @SerializedName("disable_forward")
    public boolean disableForward;

    @SerializedName("disable_recall")
    public boolean disableRecall;

    @SerializedName("ecom_share_track_params")
    public String ecomShareTrackParams;

    @SerializedName("hint")
    public String hint;

    @SerializedName("im_extra")
    public ImExtra imExtra;

    @SerializedName("im_local_image")
    public String imLocalImage;

    @SerializedName("msg_track")
    public String msgTrack;

    @SerializedName("scene_type")
    public String sceneType;

    @SerializedName("share_id")
    public String shareId;

    @SerializedName("small_icon_url")
    public String smallIconUrl;

    @SerializedName("ui_extra")
    public UIExtraInfo uiExtraInfo;

    /* loaded from: classes31.dex */
    public static class GroupBuyTrackParams implements Serializable {

        @SerializedName("city_code")
        public String cityCode;

        @SerializedName("detail_enter_page")
        public String detailEnterPage;

        @SerializedName("enter_from")
        public String enterFrom;

        @SerializedName("enter_method")
        public String enterMethod;

        @SerializedName("life_share_ext")
        public String lifeShareExt;

        @SerializedName("order_id")
        public String orderId;

        @SerializedName("poi_backend_type")
        public String poiBackendType;

        @SerializedName("poi_device_samecity")
        public String poiDeviceSamecity;

        @SerializedName("poi_enter_page")
        public String poiEnterPage;

        @SerializedName("poi_id")
        public String poiId;

        @SerializedName("product_bizline")
        public String productBizLine;

        @SerializedName("product_id")
        public String productId;

        @SerializedName("product_type")
        public String productType;

        @SerializedName("service_type")
        public String serviceType;

        @SerializedName("supplier_id")
        public String supplierId;
    }

    public static class ImExtra implements Serializable {

        @SerializedName("disable_recall")
        public boolean disableRecall;

        @SerializedName("ds_installed_desc")
        public String dsInstalledDesc;

        @SerializedName("forbid_group_chat")
        public boolean forbidGroupChat;

        @SerializedName("forbid_multi_select")
        public boolean forbidMultiSelect;

        @SerializedName("groupbuy_cover_urls")
        public List<String> groupBuyCoverUrls;

        @SerializedName("groupbuy_discount_price")
        public String groupBuyDiscountPrice;

        @SerializedName("groupbuy_goods_name")
        public String groupBuyGoodsName;

        @SerializedName("groupbuy_price")
        public String groupBuyPrice;

        @SerializedName("groupbuy_track_params")
        public GroupBuyTrackParams groupBuyTrackParams;

        @SerializedName("groupbuy_type")
        public String groupBuyType;

        @SerializedName("im_card_track_data_str")
        public String imCardTrackDataStr;

        @SerializedName("push_detail")
        public String pushDetail;

        @SerializedName("share_source")
        public int source;
    }

    public static class UIExtraInfo implements Serializable {

        @SerializedName("bg_color")
        public List<String> bgColor;

        @SerializedName("bg_color_location")
        public List<Float> bgColorPosition;

        @SerializedName("bg_color_type")
        public int bgColorRenderWay;

        @SerializedName("desc_color")
        public String descColor;

        @SerializedName("desc_color_night")
        public String descColorNight;

        @SerializedName("ds_installed_desc_color")
        public String dsInstalledDescColor;

        @SerializedName("ds_installed_desc_color_night")
        public String dsInstalledDescColorNight;

        @SerializedName("hint_color")
        public String hintColor;

        @SerializedName("line_color")
        public String lineColor;

        @SerializedName("title_color")
        public String titleColor;

        @SerializedName("title_color_night")
        public String titleColorNight;
    }

    public String getActivityText() {
        return this.activityText;
    }

    public int getAweType() {
        return this.aweType;
    }

    public String getBgUrl() {
        return this.bgUrl;
    }

    public String getBigPicUrl() {
        return this.bigPicUrl;
    }

    public boolean getDisableForward() {
        return this.disableForward;
    }

    public String getEcomShareTrackParams() {
        return this.ecomShareTrackParams;
    }

    public String getHint() {
        return this.hint;
    }

    public ImExtra getImExtra() {
        return this.imExtra;
    }

    public String getImLocalImage() {
        return this.imLocalImage;
    }

    public String getMsgTrack() {
        return this.msgTrack;
    }

    public String getSceneType() {
        return this.sceneType;
    }

    public String getShareId() {
        return this.shareId;
    }

    public String getSmallIconUrl() {
        return this.smallIconUrl;
    }

    public UIExtraInfo getUiExtraInfo() {
        return this.uiExtraInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return getTitle();
    }

    public boolean isDisableRecall() {
        ImExtra imExtra = this.imExtra;
        if (imExtra != null && imExtra.disableRecall) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("web");
        sharePackageLIZ.getExtras().putSerializable("thumb_url", getImage());
        if (this.aweType != 0) {
            sharePackageLIZ.getExtras().putString("hint", this.hint);
            sharePackageLIZ.getExtras().putString("uiExtra", GsonUtil.LJIIJJI(this.uiExtraInfo));
            sharePackageLIZ.getExtras().putString("bgUrl", this.bgUrl);
            sharePackageLIZ.getExtras().putString("msgTrack", this.msgTrack);
            sharePackageLIZ.getExtras().putString("aweType", String.valueOf(this.aweType));
            sharePackageLIZ.getExtras().putString("share_id", this.shareId);
            sharePackageLIZ.getExtras().putString("activity_slogan", this.activityText);
            sharePackageLIZ.getExtras().putString("small_icon_url", this.smallIconUrl);
            sharePackageLIZ.getExtras().putString("big_pic_url", this.bigPicUrl);
            sharePackageLIZ.getExtras().putString("scene_type", this.sceneType);
            sharePackageLIZ.getExtras().putInt("disable_forward", this.disableForward ? 1 : 0);
        }
        if (this.ecomShareTrackParams != null) {
            Bundle extras = sharePackageLIZ.getExtras();
            PlatformAbility.LIZIZ.getShopping().LJJ();
            extras.putString("ecom_share_track_params", this.ecomShareTrackParams);
        }
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.AbsShareWebContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (this.aweType != 0) {
            ImExtra imExtra = this.imExtra;
            if (imExtra != null && !TextUtils.isEmpty(imExtra.groupBuyType) && !TextUtils.isEmpty(this.imExtra.groupBuyGoodsName) && this.aweType == 2604) {
                if (IMShareMsgHintV2OptExp.LIZIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d10, this.imExtra.groupBuyType));
                    sb.append(" ");
                    sb.append(this.imExtra.groupBuyGoodsName);
                    return StringBuilderCache.release(sb);
                }
                if (IMShareMsgHintV2OptExp.LIZJ()) {
                    return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d10, this.imExtra.groupBuyType);
                }
                Context contextLIZJ = C1740710vI2.LIZJ();
                ImExtra imExtra2 = this.imExtra;
                return contextLIZJ.getString(R.string.__res_0x7f114d0f, imExtra2.groupBuyType, imExtra2.groupBuyGoodsName);
            }
            int i = this.aweType;
            if (i == 2605) {
                if (IMShareMsgHintV2OptExp.LIZ()) {
                    return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d0c, getTitle());
                }
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d0b, getTitle());
            }
            if (i == 2606) {
                if (IMShareMsgHintV2OptExp.LIZIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114d0a));
                    sb2.append(" ");
                    sb2.append(getTitle());
                    return StringBuilderCache.release(sb2);
                }
                if (IMShareMsgHintV2OptExp.LIZJ()) {
                    return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114d0a);
                }
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d09, getTitle());
            }
            if (i == 2611) {
                if (IMShareMsgHintV2OptExp.LIZIZ()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114d0a));
                    sb3.append(" ");
                    sb3.append(getPushDetail());
                    return StringBuilderCache.release(sb3);
                }
                if (IMShareMsgHintV2OptExp.LIZJ()) {
                    return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114d0a);
                }
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d09, getPushDetail());
            }
            return getTitle();
        }
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114d0e));
            sb4.append(" ");
            sb4.append(getTitle());
            return StringBuilderCache.release(sb4);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114d0e);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d0d, getTitle());
    }

    public void setActivityText(String str) {
        this.activityText = str;
    }

    public void setAweType(int i) {
        this.aweType = i;
    }

    public void setBgUrl(String str) {
        this.bgUrl = str;
    }

    public void setBigPicUrl(String str) {
        this.bigPicUrl = str;
    }

    public void setDisableForward(boolean z) {
        this.disableForward = z;
    }

    public void setEcomShareTrackParams(String str) {
        this.ecomShareTrackParams = str;
    }

    public void setHint(String str) {
        this.hint = str;
    }

    public void setImExtra(ImExtra imExtra) {
        this.imExtra = imExtra;
    }

    public void setImLocalImage(String str) {
        this.imLocalImage = str;
    }

    public void setMsgTrack(String str) {
        this.msgTrack = str;
    }

    public void setSceneType(String str) {
        this.sceneType = str;
    }

    public void setShareId(String str) {
        this.shareId = str;
    }

    public void setSmallIconUrl(String str) {
        this.smallIconUrl = str;
    }

    public void setUiExtraInfo(UIExtraInfo uIExtraInfo) {
        this.uiExtraInfo = uIExtraInfo;
    }

    public static boolean isSupportCurPlatform(String str) {
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("supportPlatform");
            if (TextUtils.isEmpty(queryParameter)) {
                return true;
            }
            if (queryParameter.contains(String.valueOf(C1740710vI2.LIZ()))) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha33", "issupcur1pla1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.SHARE_WEB_VIEWHOLDER, O.C("isSupportCurPlatform, e", e.getMessage()));
            return true;
        }
    }

    public static ShareWebContent fromSharePackage(SharePackage sharePackage) {
        boolean z;
        ShareWebContent shareWebContent = new ShareWebContent();
        shareWebContent.setTitle(sharePackage.getTitle());
        shareWebContent.setDesc(sharePackage.getDescription());
        shareWebContent.setImage(sharePackage.getExtras().getString("thumb_url"));
        String string = sharePackage.getExtras().getString("im_image_path");
        if (!TextUtils.isEmpty(string) && IMInternalProxy.get().getExperimentService() != null && IMInternalProxy.get().getExperimentService().LJJIJLIJ()) {
            if (string.startsWith("http")) {
                shareWebContent.setImage(string);
            } else {
                shareWebContent.setImLocalImage(string);
            }
        }
        String string2 = sharePackage.getExtras().getString("url_for_im_share");
        try {
            shareWebContent.imExtra = (ImExtra) GsonUtil.LJ(ImExtra.class, sharePackage.getExtras().getString("im_extra"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha33", "fshpac", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (TextUtils.isEmpty(string2)) {
            string2 = sharePackage.getUrl();
        }
        String urlV2 = sharePackage.getUrlV2();
        decodeFromExtraUIInfo(sharePackage, shareWebContent);
        shareWebContent.setUrl(string2);
        shareWebContent.setUrlV2(urlV2);
        shareWebContent.setUrlV2Version(sharePackage.getUrlV2Version());
        ImExtra imExtra = shareWebContent.imExtra;
        if (imExtra != null) {
            shareWebContent.setPushDetail(imExtra.pushDetail);
        }
        Bundle extras = sharePackage.getExtras();
        PlatformAbility.LIZIZ.getShopping().LJJ();
        shareWebContent.ecomShareTrackParams = extras.getString("ecom_share_track_params");
        shareWebContent.setBigPicUrl(sharePackage.getExtras().getString("big_pic_url"));
        shareWebContent.setActivityText(sharePackage.getExtras().getString("activity_slogan"));
        shareWebContent.setSceneType(sharePackage.getExtras().getString("scene_type"));
        if (sharePackage.getExtras().getInt("disable_forward") != 0) {
            z = true;
        } else {
            z = false;
        }
        shareWebContent.setDisableForward(z);
        shareWebContent.setShareId(sharePackage.getExtras().getString("share_id"));
        shareWebContent.setSmallIconUrl(sharePackage.getExtras().getString("small_icon_url"));
        return shareWebContent;
    }

    public static boolean checkSupportAndShowToast(Context context, String str) {
        if (isSupportCurPlatform(str)) {
            return true;
        }
        C1745020vOz.LJI(context, DefaultFlavorService.LIZIZ().LJIJI());
        return false;
    }

    public static void decodeFromExtraUIInfo(SharePackage sharePackage, ShareWebContent shareWebContent) {
        String string = sharePackage.getExtras().getString("aweType");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        String string2 = sharePackage.getExtras().getString("hint");
        String string3 = sharePackage.getExtras().getString("uiExtra");
        String string4 = sharePackage.getExtras().getString("msgTrack");
        shareWebContent.aweType = Integer.parseInt(string);
        shareWebContent.type = Integer.parseInt(string);
        shareWebContent.hint = string2;
        shareWebContent.msgTrack = string4;
        try {
            shareWebContent.uiExtraInfo = (UIExtraInfo) GsonUtil.LJ(UIExtraInfo.class, Uri.decode(string3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha33", "decfexuii", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        shareWebContent.bgUrl = sharePackage.getExtras().getString("bgUrl");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.AbsShareWebContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        return getMsgHint();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        return getSearchContent();
    }
}
