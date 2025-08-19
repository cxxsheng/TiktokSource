package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes6.dex */
public class SharePoiContent extends BaseContent {

    @SerializedName("cover_url")
    public List<UrlModel> coverUrl;

    @SerializedName("location")
    public String location;

    @SerializedName("map_url")
    public UrlModel mapUrl;

    @SerializedName("poi_icon_url")
    public UrlModel poiIconUrl;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_track_params")
    public PoiTrackParams poiTrackParams;

    @SerializedName("type")
    public String poiType;

    @SerializedName("price")
    public String price;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("share_source")
    public int source;

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_count")
    public int userCount;

    /* loaded from: classes29.dex */
    public static class PoiTrackParams implements Serializable {

        @SerializedName("city_code")
        public String cityCode;

        @SerializedName("life_share_ext")
        public String lifeShareExt;

        @SerializedName("poi_backend_type")
        public String poiBackendType;

        @SerializedName("poi_device_samecity")
        public String poiDeviceSamecity;

        @SerializedName("product_bizline")
        public String productBizLine;

        @SerializedName("product_type")
        public String productType;

        @SerializedName("service_type")
        public String serviceType;
    }

    public List<UrlModel> getCoverUrl() {
        return this.coverUrl;
    }

    public String getLocation() {
        return this.location;
    }

    public UrlModel getMapUrl() {
        return this.mapUrl;
    }

    public UrlModel getPoiIconUrl() {
        return this.poiIconUrl;
    }

    public String getPoiId() {
        return this.poiId;
    }

    public PoiTrackParams getPoiTrackParams() {
        return this.poiTrackParams;
    }

    public String getPoiType() {
        return this.poiType;
    }

    public String getPrice() {
        return this.price;
    }

    public String getPushDetail() {
        return this.pushDetail;
    }

    public int getSource() {
        return this.source;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public int getUserCount() {
        return this.userCount;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("poi");
        sharePackageLIZ.getExtras().putSerializable("video_cover", getMapUrl());
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114657));
            sb.append(" ");
            sb.append(this.pushDetail);
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114657);
        }
        return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114656, this.pushDetail);
    }

    public void setCoverUrl(List<UrlModel> list) {
        this.coverUrl = list;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setMapUrl(UrlModel urlModel) {
        this.mapUrl = urlModel;
    }

    public void setPoiIconUrl(UrlModel urlModel) {
        this.poiIconUrl = urlModel;
    }

    public void setPoiId(String str) {
        this.poiId = str;
    }

    public void setPoiTrackParams(PoiTrackParams poiTrackParams) {
        this.poiTrackParams = poiTrackParams;
    }

    public void setPoiType(String str) {
        this.poiType = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUserCount(int i) {
        this.userCount = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114657));
            sb.append(" ");
            sb.append(this.pushDetail);
            return StringBuilderCache.release(sb);
        }
        if (i == 2) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114657);
        }
        return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114656, this.pushDetail);
    }

    public static SharePoiContent fromSharePackage(SharePackage sharePackage) {
        String string = sharePackage.getExtras().getString("poi_id");
        String string2 = sharePackage.getExtras().getString("poi_name");
        String string3 = sharePackage.getExtras().getString("simple_addr");
        int i = sharePackage.getExtras().getInt("user_count");
        String string4 = sharePackage.getExtras().getString("subtitle");
        String string5 = sharePackage.getExtras().getString("map_url");
        String string6 = sharePackage.getExtras().getString("cover_url");
        String string7 = sharePackage.getExtras().getString("poi_icon_url");
        String string8 = sharePackage.getExtras().getString("type");
        String string9 = sharePackage.getExtras().getString("price");
        String string10 = sharePackage.getExtras().getString("location");
        String string11 = sharePackage.getExtras().getString("poi_track_params");
        int i2 = sharePackage.getExtras().getInt("share_source");
        SharePoiContent sharePoiContent = new SharePoiContent();
        sharePoiContent.poiId = string;
        sharePoiContent.title = string2;
        sharePoiContent.pushDetail = string3;
        sharePoiContent.userCount = i;
        sharePoiContent.subtitle = string4;
        sharePoiContent.poiType = string8;
        sharePoiContent.price = string9;
        sharePoiContent.location = string10;
        sharePoiContent.setSource(i2);
        try {
            sharePoiContent.poiTrackParams = (PoiTrackParams) GsonUtil.LIZ(string11, PoiTrackParams.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha91", "fshpac", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!TextUtils.isEmpty(string5)) {
            sharePoiContent.mapUrl = (UrlModel) JsonParseUtils.LIZJ(string5, UrlModel.class);
        }
        if (!TextUtils.isEmpty(string6)) {
            sharePoiContent.coverUrl = (List) JsonParseUtils.LIZJ(string6, List.class);
        }
        if (!TextUtils.isEmpty(string7)) {
            sharePoiContent.poiIconUrl = (UrlModel) JsonParseUtils.LIZJ(string7, UrlModel.class);
        }
        sharePoiContent.type = 0;
        return sharePoiContent;
    }
}
