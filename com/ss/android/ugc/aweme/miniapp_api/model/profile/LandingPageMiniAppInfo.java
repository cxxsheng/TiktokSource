package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LandingPageMiniAppInfo implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("app_name")
    public String appName;

    @SerializedName("collection_status")
    public int collectionStatus;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("icon")
    public String icon;

    @SerializedName("index")
    public String index;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("orientation")
    public int orientation;

    @SerializedName("schema")
    public String schema;

    @SerializedName("type")
    public int type;

    public static final class Companion {
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final int getCollectionStatus() {
        return this.collectionStatus;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getIndex() {
        return this.index;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getType() {
        return this.type;
    }

    public LandingPageMiniAppInfo() {
        this.collectionStatus = 2;
    }

    public final boolean isCollected() {
        if (this.collectionStatus == 1) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.appId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setCollectionStatus(int i) {
        this.collectionStatus = i;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setIndex(String str) {
        this.index = str;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setCollected(boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        this.collectionStatus = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LandingPageMiniAppInfo(LandingPageMiniAppInfo info) {
        this();
        Intrinsics.checkNotNullParameter(info, "info");
        this.appId = info.appId;
        this.appName = info.appName;
        this.icon = info.icon;
        this.type = info.type;
        this.schema = info.schema;
        this.description = info.description;
        this.collectionStatus = info.collectionStatus;
        this.index = info.index;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(LandingPageMiniAppInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo");
        if (Intrinsics.areEqual(this.appId, ((LandingPageMiniAppInfo) obj).appId)) {
            return true;
        }
        return false;
    }
}
