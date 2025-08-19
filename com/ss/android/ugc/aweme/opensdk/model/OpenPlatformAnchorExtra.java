package com.ss.android.ugc.aweme.opensdk.model;

import X.C1340500ksX;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class OpenPlatformAnchorExtra implements Serializable {

    @SerializedName("anchor")
    public final AnchorInfo anchorInfo;

    @SerializedName("base")
    public final BaseInfo baseInfo;

    @SerializedName("share")
    public final ShareInfo shareInfo;

    public static final class AnchorInfo implements Serializable {

        @SerializedName("icon")
        public final String icon;

        @SerializedName("name")
        public final String name;

        @SerializedName("new_url")
        public final String schema;

        @SerializedName("subtitle")
        public final SubTitleStruct subTitleStruct;

        @SerializedName("url")
        public final String url;

        public final String getIcon() {
            return this.icon;
        }

        public final String getName() {
            return this.name;
        }

        public final String getSchema() {
            return this.schema;
        }

        public final SubTitleStruct getSubTitleStruct() {
            return this.subTitleStruct;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    public static final class BaseInfo implements Serializable {

        @SerializedName("app_icon")
        public final String appIcon;

        @SerializedName("app_name")
        public final String appName;

        @SerializedName("client_key")
        public final String clientKey;

        public final String getAppIcon() {
            return this.appIcon;
        }

        public final String getAppName() {
            return this.appName;
        }

        public final String getClientKey() {
            return this.clientKey;
        }
    }

    public static final class ShareInfo implements Serializable {

        @SerializedName("share_id")
        public final String shareId;

        @SerializedName("style_id")
        public final String styleId;

        public final String getShareId() {
            return this.shareId;
        }

        public final String getStyleId() {
            return this.styleId;
        }
    }

    public static final class SubTitleStruct implements Serializable {
        public static final C1340500ksX Companion = new Object() { // from class: X.0ksX
        };

        @SerializedName("exp_time")
        public final Integer expTime;

        @SerializedName("exp_type")
        public final Integer expType;

        @SerializedName("name")
        public final String name;

        public final Integer getExpTime() {
            return this.expTime;
        }

        public final Integer getExpType() {
            return this.expType;
        }

        public final String getName() {
            return this.name;
        }
    }

    public final AnchorInfo getAnchorInfo() {
        return this.anchorInfo;
    }

    public final BaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final ShareInfo getShareInfo() {
        return this.shareInfo;
    }
}
