package com.ss.android.ugc.aweme.innerpush.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NormativeBannerMobParams {
    public String bannerCenterRequestId;
    public Map<String, String> clickDetailParams;
    public Map<String, String> clickOthersParams;
    public final Map<String, String> clickParams;
    public Map<String, String> closeParams;
    public Map<String, String> generalParams;
    public InnerPushMessage innerPushMessage;
    public Map<String, String> showParams;
    public Map<String, String> slideUpParams;
    public boolean useNewMobRule;

    public final NormativeBannerMobParams copy(boolean z, InnerPushMessage innerPushMessage, Map<String, String> generalParams, Map<String, String> showParams, Map<String, String> clickParams, Map<String, String> clickDetailParams, Map<String, String> clickOthersParams, Map<String, String> slideUpParams, Map<String, String> closeParams, String bannerCenterRequestId) {
        Intrinsics.checkNotNullParameter(generalParams, "generalParams");
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        Intrinsics.checkNotNullParameter(clickParams, "clickParams");
        Intrinsics.checkNotNullParameter(clickDetailParams, "clickDetailParams");
        Intrinsics.checkNotNullParameter(clickOthersParams, "clickOthersParams");
        Intrinsics.checkNotNullParameter(slideUpParams, "slideUpParams");
        Intrinsics.checkNotNullParameter(closeParams, "closeParams");
        Intrinsics.checkNotNullParameter(bannerCenterRequestId, "bannerCenterRequestId");
        return new NormativeBannerMobParams(z, innerPushMessage, generalParams, showParams, clickParams, clickDetailParams, clickOthersParams, slideUpParams, closeParams, bannerCenterRequestId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NormativeBannerMobParams)) {
            return false;
        }
        NormativeBannerMobParams normativeBannerMobParams = (NormativeBannerMobParams) obj;
        return this.useNewMobRule == normativeBannerMobParams.useNewMobRule && Intrinsics.areEqual(this.innerPushMessage, normativeBannerMobParams.innerPushMessage) && Intrinsics.areEqual(this.generalParams, normativeBannerMobParams.generalParams) && Intrinsics.areEqual(this.showParams, normativeBannerMobParams.showParams) && Intrinsics.areEqual(this.clickParams, normativeBannerMobParams.clickParams) && Intrinsics.areEqual(this.clickDetailParams, normativeBannerMobParams.clickDetailParams) && Intrinsics.areEqual(this.clickOthersParams, normativeBannerMobParams.clickOthersParams) && Intrinsics.areEqual(this.slideUpParams, normativeBannerMobParams.slideUpParams) && Intrinsics.areEqual(this.closeParams, normativeBannerMobParams.closeParams) && Intrinsics.areEqual(this.bannerCenterRequestId, normativeBannerMobParams.bannerCenterRequestId);
    }

    public int hashCode() {
        int i = (this.useNewMobRule ? 1231 : 1237) * 31;
        InnerPushMessage innerPushMessage = this.innerPushMessage;
        return ((((((((((((((((i + (innerPushMessage == null ? 0 : innerPushMessage.hashCode())) * 31) + this.generalParams.hashCode()) * 31) + this.showParams.hashCode()) * 31) + this.clickParams.hashCode()) * 31) + this.clickDetailParams.hashCode()) * 31) + this.clickOthersParams.hashCode()) * 31) + this.slideUpParams.hashCode()) * 31) + this.closeParams.hashCode()) * 31) + this.bannerCenterRequestId.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormativeBannerMobParams(useNewMobRule=");
        sb.append(this.useNewMobRule);
        sb.append(", innerPushMessage=");
        sb.append(this.innerPushMessage);
        sb.append(", generalParams=");
        sb.append(this.generalParams);
        sb.append(", showParams=");
        sb.append(this.showParams);
        sb.append(", clickParams=");
        sb.append(this.clickParams);
        sb.append(", clickDetailParams=");
        sb.append(this.clickDetailParams);
        sb.append(", clickOthersParams=");
        sb.append(this.clickOthersParams);
        sb.append(", slideUpParams=");
        sb.append(this.slideUpParams);
        sb.append(", closeParams=");
        sb.append(this.closeParams);
        sb.append(", bannerCenterRequestId=");
        sb.append(this.bannerCenterRequestId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBannerCenterRequestId() {
        return this.bannerCenterRequestId;
    }

    public final Map<String, String> getClickDetailParams() {
        return this.clickDetailParams;
    }

    public final Map<String, String> getClickOthersParams() {
        return this.clickOthersParams;
    }

    public final Map<String, String> getClickParams() {
        return this.clickParams;
    }

    public final Map<String, String> getCloseParams() {
        return this.closeParams;
    }

    public final Map<String, String> getGeneralParams() {
        return this.generalParams;
    }

    public final InnerPushMessage getInnerPushMessage() {
        return this.innerPushMessage;
    }

    public final Map<String, String> getShowParams() {
        return this.showParams;
    }

    public final Map<String, String> getSlideUpParams() {
        return this.slideUpParams;
    }

    public final boolean getUseNewMobRule() {
        return this.useNewMobRule;
    }

    public NormativeBannerMobParams() {
        this(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
    }

    public final void setInnerPushMessage(InnerPushMessage innerPushMessage) {
        this.innerPushMessage = innerPushMessage;
    }

    public final void setUseNewMobRule(boolean z) {
        this.useNewMobRule = z;
    }

    public final void setBannerCenterRequestId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bannerCenterRequestId = str;
    }

    public final void setClickDetailParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.clickDetailParams = map;
    }

    public final void setClickOthersParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.clickOthersParams = map;
    }

    public final void setCloseParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.closeParams = map;
    }

    public final void setGeneralParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.generalParams = map;
    }

    public final void setShowParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.showParams = map;
    }

    public final void setSlideUpParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.slideUpParams = map;
    }

    public NormativeBannerMobParams(boolean z, InnerPushMessage innerPushMessage, Map<String, String> generalParams, Map<String, String> showParams, Map<String, String> clickParams, Map<String, String> clickDetailParams, Map<String, String> clickOthersParams, Map<String, String> slideUpParams, Map<String, String> closeParams, String bannerCenterRequestId) {
        Intrinsics.checkNotNullParameter(generalParams, "generalParams");
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        Intrinsics.checkNotNullParameter(clickParams, "clickParams");
        Intrinsics.checkNotNullParameter(clickDetailParams, "clickDetailParams");
        Intrinsics.checkNotNullParameter(clickOthersParams, "clickOthersParams");
        Intrinsics.checkNotNullParameter(slideUpParams, "slideUpParams");
        Intrinsics.checkNotNullParameter(closeParams, "closeParams");
        Intrinsics.checkNotNullParameter(bannerCenterRequestId, "bannerCenterRequestId");
        this.useNewMobRule = z;
        this.innerPushMessage = innerPushMessage;
        this.generalParams = generalParams;
        this.showParams = showParams;
        this.clickParams = clickParams;
        this.clickDetailParams = clickDetailParams;
        this.clickOthersParams = clickOthersParams;
        this.slideUpParams = slideUpParams;
        this.closeParams = closeParams;
        this.bannerCenterRequestId = bannerCenterRequestId;
    }
}
