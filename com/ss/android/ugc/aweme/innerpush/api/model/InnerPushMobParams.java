package com.ss.android.ugc.aweme.innerpush.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class InnerPushMobParams {
    public String actionType;
    public String bannerRequestId;
    public Map<String, String> extra;

    public final InnerPushMobParams copy(String str, Map<String, String> extra, String str2) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new InnerPushMobParams(str, extra, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerPushMobParams)) {
            return false;
        }
        InnerPushMobParams innerPushMobParams = (InnerPushMobParams) obj;
        return Intrinsics.areEqual(this.actionType, innerPushMobParams.actionType) && Intrinsics.areEqual(this.extra, innerPushMobParams.extra) && Intrinsics.areEqual(this.bannerRequestId, innerPushMobParams.bannerRequestId);
    }

    public int hashCode() {
        String str = this.actionType;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.extra.hashCode()) * 31;
        String str2 = this.bannerRequestId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerPushMobParams(actionType=");
        sb.append(this.actionType);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", bannerRequestId=");
        sb.append(this.bannerRequestId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getBannerRequestId() {
        return this.bannerRequestId;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public InnerPushMobParams() {
        this("", new LinkedHashMap(), "");
    }

    public final void setActionType(String str) {
        this.actionType = str;
    }

    public final void setBannerRequestId(String str) {
        this.bannerRequestId = str;
    }

    public final void setExtra(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extra = map;
    }

    public InnerPushMobParams(String str, Map<String, String> extra, String str2) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.actionType = str;
        this.extra = extra;
        this.bannerRequestId = str2;
    }
}
