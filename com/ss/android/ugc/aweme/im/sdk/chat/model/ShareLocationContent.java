package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareLocationContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("cover_info")
    public CoverInfo coverInfo;

    @SerializedName("latitude")
    public double latitude;

    @SerializedName("longitude")
    public double longitude;

    @SerializedName("poi_id")
    public String poiId = "";

    @SerializedName("aweme_poi_id")
    public String awemePoiId = "";

    @SerializedName("poi_name")
    public String poiName = "";

    @SerializedName("poi_address")
    public String poiAddress = "";

    /* loaded from: classes6.dex */
    public static final class CoverInfo implements Serializable {

        @SerializedName("resource_url")
        public UrlModel resourceUrl;

        public final UrlModel getResourceUrl() {
            return this.resourceUrl;
        }

        public final void setResourceUrl(UrlModel urlModel) {
            this.resourceUrl = urlModel;
        }
    }

    public final String getAwemePoiId() {
        return this.awemePoiId;
    }

    public final CoverInfo getCoverInfo() {
        return this.coverInfo;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getPoiAddress() {
        return this.poiAddress;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114409);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.poiAddress);
        sb.append(' ');
        sb.append(this.poiName);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("share_location");
        sharePackageLIZ.getExtras().putString("poi_name", this.poiName);
        sharePackageLIZ.getExtras().putString("poi_address", this.poiAddress);
        sharePackageLIZ.getExtras().putDouble("latitude", this.latitude);
        sharePackageLIZ.getExtras().putDouble("longitude", this.longitude);
        sharePackageLIZ.getExtras().putSerializable("cover_info", this.coverInfo);
        return sharePackageLIZ;
    }

    public final void setAwemePoiId(String str) {
        this.awemePoiId = str;
    }

    public final void setCoverInfo(CoverInfo coverInfo) {
        this.coverInfo = coverInfo;
    }

    public final void setLatitude(double d) {
        this.latitude = d;
    }

    public final void setLongitude(double d) {
        this.longitude = d;
    }

    public final void setPoiAddress(String str) {
        this.poiAddress = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public static final class Companion {
        public final String getLocalPathFromExt(Message message) {
            Map<String, String> localExt;
            if (message != null && (localExt = message.getLocalExt()) != null) {
                return localExt.get("location_image_local_path");
            }
            return null;
        }

        public final ShareLocationContent fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            ShareLocationContent shareLocationContent = new ShareLocationContent();
            shareLocationContent.setPoiName(sharePackage.getExtras().getString("poi_name"));
            shareLocationContent.setPoiAddress(sharePackage.getExtras().getString("poi_address"));
            shareLocationContent.setLatitude(sharePackage.getExtras().getDouble("latitude"));
            shareLocationContent.setLongitude(sharePackage.getExtras().getDouble("longitude"));
            shareLocationContent.setCoverInfo((CoverInfo) sharePackage.getExtras().getSerializable("cover_info"));
            return shareLocationContent;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114409));
            sb.append(this.poiName);
            return StringBuilderCache.release(sb);
        }
        return getMsgHint();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        return getSearchContent();
    }
}
