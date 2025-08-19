package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TeenABTestParams implements Serializable {

    @SerializedName("enable_new_desc")
    public final boolean enableNewDesc;

    @SerializedName("teen_enable_new_out_flow")
    public final boolean enableNewOutFlow;

    @SerializedName("intro_style")
    public final Integer introStyle;

    @SerializedName("skip_intro")
    public final boolean skipIntro;

    public final TeenABTestParams copy(boolean z, Integer num, boolean z2, boolean z3) {
        return new TeenABTestParams(z, num, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenABTestParams)) {
            return false;
        }
        TeenABTestParams teenABTestParams = (TeenABTestParams) obj;
        return this.skipIntro == teenABTestParams.skipIntro && Intrinsics.areEqual(this.introStyle, teenABTestParams.introStyle) && this.enableNewOutFlow == teenABTestParams.enableNewOutFlow && this.enableNewDesc == teenABTestParams.enableNewDesc;
    }

    public int hashCode() {
        int i = (this.skipIntro ? 1231 : 1237) * 31;
        Integer num = this.introStyle;
        return ((((i + (num == null ? 0 : num.hashCode())) * 31) + (this.enableNewOutFlow ? 1231 : 1237)) * 31) + (this.enableNewDesc ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenABTestParams(skipIntro=");
        sb.append(this.skipIntro);
        sb.append(", introStyle=");
        sb.append(this.introStyle);
        sb.append(", enableNewOutFlow=");
        sb.append(this.enableNewOutFlow);
        sb.append(", enableNewDesc=");
        sb.append(this.enableNewDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnableNewDesc() {
        return this.enableNewDesc;
    }

    public final boolean getEnableNewOutFlow() {
        return this.enableNewOutFlow;
    }

    public final Integer getIntroStyle() {
        return this.introStyle;
    }

    public final boolean getSkipIntro() {
        return this.skipIntro;
    }

    public TeenABTestParams() {
        this(false, null, false, false);
    }

    public TeenABTestParams(boolean z, Integer num, boolean z2, boolean z3) {
        this.skipIntro = z;
        this.introStyle = num;
        this.enableNewOutFlow = z2;
        this.enableNewDesc = z3;
    }
}
