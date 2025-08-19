package com.ss.android.ugc.aweme.feed.experiment;

import X.C0CX5;
import X.C19909712oO;
import X.C19909812oP;
import X.C20122513hc;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ClickVideoPreOptConfig {

    @SerializedName("auto_config")
    public final C0CX5 _autoConfig;

    @SerializedName("opt_type")
    public final String _optType;

    @SerializedName("preload_config")
    public final C19909712oO _preloadConfig;

    @SerializedName("prerender_config")
    public final C19909812oP _prerenderConfig;

    @SerializedName("call_cancel_preload")
    public final boolean callCancelPreload;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enable_continue_time")
    public final boolean enableContinueTime;

    @SerializedName("just_for_type_0")
    public final boolean justForAwemeType0;

    @SerializedName("white_list")
    public final List<String> whiteList;

    private final String component3() {
        return this._optType;
    }

    private final C19909712oO component4() {
        return this._preloadConfig;
    }

    private final C19909812oP component5() {
        return this._prerenderConfig;
    }

    private final C0CX5 component6() {
        return this._autoConfig;
    }

    public final ClickVideoPreOptConfig copy(boolean z, List<String> list, String str, C19909712oO c19909712oO, C19909812oP c19909812oP, C0CX5 c0cx5, boolean z2, boolean z3, boolean z4) {
        return new ClickVideoPreOptConfig(z, list, str, c19909712oO, c19909812oP, c0cx5, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickVideoPreOptConfig)) {
            return false;
        }
        ClickVideoPreOptConfig clickVideoPreOptConfig = (ClickVideoPreOptConfig) obj;
        return this.enable == clickVideoPreOptConfig.enable && Intrinsics.areEqual(this.whiteList, clickVideoPreOptConfig.whiteList) && Intrinsics.areEqual(this._optType, clickVideoPreOptConfig._optType) && Intrinsics.areEqual(this._preloadConfig, clickVideoPreOptConfig._preloadConfig) && Intrinsics.areEqual(this._prerenderConfig, clickVideoPreOptConfig._prerenderConfig) && Intrinsics.areEqual(this._autoConfig, clickVideoPreOptConfig._autoConfig) && this.justForAwemeType0 == clickVideoPreOptConfig.justForAwemeType0 && this.callCancelPreload == clickVideoPreOptConfig.callCancelPreload && this.enableContinueTime == clickVideoPreOptConfig.enableContinueTime;
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        List<String> list = this.whiteList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this._optType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C19909712oO c19909712oO = this._preloadConfig;
        int iHashCode3 = (iHashCode2 + (c19909712oO == null ? 0 : c19909712oO.hashCode())) * 31;
        C19909812oP c19909812oP = this._prerenderConfig;
        int iHashCode4 = (iHashCode3 + (c19909812oP == null ? 0 : c19909812oP.hashCode())) * 31;
        C0CX5 c0cx5 = this._autoConfig;
        return ((((((iHashCode4 + (c0cx5 != null ? c0cx5.hashCode() : 0)) * 31) + (this.justForAwemeType0 ? 1231 : 1237)) * 31) + (this.callCancelPreload ? 1231 : 1237)) * 31) + (this.enableContinueTime ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickVideoPreOptConfig(enable=");
        sb.append(this.enable);
        sb.append(", whiteList=");
        sb.append(this.whiteList);
        sb.append(", _optType=");
        sb.append(this._optType);
        sb.append(", _preloadConfig=");
        sb.append(this._preloadConfig);
        sb.append(", _prerenderConfig=");
        sb.append(this._prerenderConfig);
        sb.append(", _autoConfig=");
        sb.append(this._autoConfig);
        sb.append(", justForAwemeType0=");
        sb.append(this.justForAwemeType0);
        sb.append(", callCancelPreload=");
        sb.append(this.callCancelPreload);
        sb.append(", enableContinueTime=");
        sb.append(this.enableContinueTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCallCancelPreload() {
        return this.callCancelPreload;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableContinueTime() {
        return this.enableContinueTime;
    }

    public final boolean getJustForAwemeType0() {
        return this.justForAwemeType0;
    }

    public final List<String> getWhiteList() {
        return this.whiteList;
    }

    public ClickVideoPreOptConfig(boolean z, List<String> list, String str, C19909712oO c19909712oO, C19909812oP c19909812oP, C0CX5 c0cx5) {
        this(z, list, str, c19909712oO, c19909812oP, c0cx5, false, false, true);
    }

    public ClickVideoPreOptConfig(boolean z, List<String> list, String str, C19909712oO c19909712oO, C19909812oP c19909812oP, C0CX5 c0cx5, boolean z2, boolean z3) {
        this(z, list, str, c19909712oO, c19909812oP, c0cx5, z2, z3, true);
    }

    public final C0CX5 getAutoConfig() {
        C0CX5 c0cx5 = this._autoConfig;
        if (c0cx5 == null) {
            return new C0CX5(0);
        }
        return c0cx5;
    }

    public final C19909712oO getPreloadConfig() {
        C19909712oO c19909712oO = this._preloadConfig;
        if (c19909712oO == null) {
            return new C19909712oO(false);
        }
        return c19909712oO;
    }

    public final C19909812oP getPrerenderConfig() {
        C19909812oP c19909812oP = this._prerenderConfig;
        if (c19909812oP == null) {
            return new C19909812oP(false, false, 3, null);
        }
        return c19909812oP;
    }

    public final ClickVideoOptType getOptType() {
        if (this.enable && this._optType == null) {
            return ClickVideoOptType.PRERENDER;
        }
        C20122513hc c20122513hc = ClickVideoOptType.Companion;
        String str = this._optType;
        c20122513hc.getClass();
        ClickVideoOptType clickVideoOptType = ClickVideoOptType.map$delegate.getValue().get(str);
        if (clickVideoOptType == null) {
            return ClickVideoOptType.NOTHING;
        }
        return clickVideoOptType;
    }

    public ClickVideoPreOptConfig() {
        this(false, null, null, new C19909712oO(false), new C19909812oP(false, false, 3, null), new C0CX5(0), false, false, true);
    }

    public ClickVideoPreOptConfig(boolean z) {
        this(z, null, null, new C19909712oO(false), new C19909812oP(false, false, 3, null), new C0CX5(0), false, false, true);
    }

    public ClickVideoPreOptConfig(boolean z, List<String> list) {
        this(z, list, null, new C19909712oO(false), new C19909812oP(false, false, 3, null), new C0CX5(0), false, false, true);
    }

    public ClickVideoPreOptConfig(boolean z, List<String> list, String str) {
        this(z, list, str, new C19909712oO(false), new C19909812oP(false, false, 3, null), new C0CX5(0), false, false, true);
    }

    public ClickVideoPreOptConfig(boolean z, List<String> list, String str, C19909712oO c19909712oO) {
        this(z, list, str, c19909712oO, new C19909812oP(false, false, 3, null), new C0CX5(0), false, false, true);
    }

    public ClickVideoPreOptConfig(boolean z, List<String> list, String str, C19909712oO c19909712oO, C19909812oP c19909812oP) {
        this(z, list, str, c19909712oO, c19909812oP, new C0CX5(0), false, false, true);
    }

    public ClickVideoPreOptConfig(boolean z, List<String> list, String str, C19909712oO c19909712oO, C19909812oP c19909812oP, C0CX5 c0cx5, boolean z2) {
        this(z, list, str, c19909712oO, c19909812oP, c0cx5, z2, false, true);
    }

    public ClickVideoPreOptConfig(boolean z, List<String> list, String str, C19909712oO c19909712oO, C19909812oP c19909812oP, C0CX5 c0cx5, boolean z2, boolean z3, boolean z4) {
        this.enable = z;
        this.whiteList = list;
        this._optType = str;
        this._preloadConfig = c19909712oO;
        this._prerenderConfig = c19909812oP;
        this._autoConfig = c0cx5;
        this.justForAwemeType0 = z2;
        this.callCancelPreload = z3;
        this.enableContinueTime = z4;
    }
}
