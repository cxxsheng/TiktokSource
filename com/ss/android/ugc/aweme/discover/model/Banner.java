package com.ss.android.ugc.aweme.discover.model;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes44.dex */
public class Banner implements InterfaceC1331780keT, Serializable {
    public static final long serialVersionUID = 1;

    @SerializedName("ad_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public BannerAdData adData;

    @SerializedName("banner_url")
    public UrlModel bannerUrl;

    @SerializedName("bid")
    public String bid;

    @SerializedName("height")
    public int height;
    public String requestId;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("width")
    public int width;

    public static class BannerAdData implements Serializable {

        @SerializedName("ad_label")
        public AdLabel adLabel;

        @SerializedName("click_track_url_list")
        public List<String> clickTrackUrlList;

        @SerializedName("creative_id")
        public long creativeId;

        @SerializedName("is_ad")
        public boolean isAd = true;

        @SerializedName("log_extra")
        public String logExtra;

        @SerializedName(Constants.PACKAGE_NAME)
        public String packageName;

        @SerializedName("track_url_list")
        public List<String> trackUrlList;

        @SerializedName("type")
        public String type;

        public AdLabel getAdLabel() {
            return this.adLabel;
        }
    }

    public BannerAdData getAdData() {
        return this.adData;
    }

    public UrlModel getBannerUrl() {
        return this.bannerUrl;
    }

    public String getBid() {
        return this.bid;
    }

    public int getHeight() {
        return this.height;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getTitle() {
        return this.title;
    }

    public int getWidth() {
        return this.width;
    }

    public List<String> getClickTrackUrlList() {
        BannerAdData bannerAdData = this.adData;
        if (bannerAdData == null) {
            return null;
        }
        return bannerAdData.clickTrackUrlList;
    }

    public long getCreativeId() {
        BannerAdData bannerAdData = this.adData;
        if (bannerAdData == null) {
            return 0L;
        }
        return bannerAdData.creativeId;
    }

    public String getLogExtra() {
        BannerAdData bannerAdData = this.adData;
        if (bannerAdData == null) {
            return null;
        }
        return bannerAdData.logExtra;
    }

    public String getPackageName() {
        BannerAdData bannerAdData = this.adData;
        if (bannerAdData == null) {
            return null;
        }
        return bannerAdData.packageName;
    }

    public List<String> getTrackUrlList() {
        BannerAdData bannerAdData = this.adData;
        if (bannerAdData == null) {
            return null;
        }
        return bannerAdData.trackUrlList;
    }

    public String getType() {
        BannerAdData bannerAdData = this.adData;
        if (bannerAdData == null) {
            return null;
        }
        return bannerAdData.type;
    }

    public boolean isAd() {
        BannerAdData bannerAdData = this.adData;
        if (bannerAdData != null && bannerAdData.isAd) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.bid;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.title;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        UrlModel urlModel = this.bannerUrl;
        if (urlModel != null) {
            iHashCode3 = urlModel.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (((((i2 + iHashCode3) * 31) + this.height) * 31) + this.width) * 31;
        String str3 = this.schema;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        }
        return i3 + iHashCode4;
    }

    public void setBannerUrl(UrlModel urlModel) {
        this.bannerUrl = urlModel;
    }

    public void setBid(String str) {
        this.bid = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Banner banner = (Banner) obj;
        if (this.height != banner.height || this.width != banner.width) {
            return false;
        }
        String str = this.bid;
        if (str != null) {
            if (!str.equals(banner.bid)) {
                return false;
            }
        } else if (banner.bid != null) {
            return false;
        }
        String str2 = this.title;
        if (str2 != null) {
            if (!str2.equals(banner.title)) {
                return false;
            }
        } else if (banner.title != null) {
            return false;
        }
        UrlModel urlModel = this.bannerUrl;
        if (urlModel != null) {
            if (!urlModel.equals(banner.bannerUrl)) {
                return false;
            }
        } else if (banner.bannerUrl != null) {
            return false;
        }
        String str3 = this.schema;
        String str4 = banner.schema;
        if (str3 != null) {
            return str3.equals(str4);
        }
        if (str4 == null) {
            return true;
        }
        return false;
    }
}
