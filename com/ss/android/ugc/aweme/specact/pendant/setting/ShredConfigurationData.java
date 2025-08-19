package com.ss.android.ugc.aweme.specact.pendant.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShredConfigurationData {

    @SerializedName("fragment_display_switch")
    public final boolean twinkleEnabled;

    @SerializedName("vv_of_fragments")
    public final int[] vvList;

    public final ShredConfigurationData copy(boolean z, int[] vvList) {
        Intrinsics.checkNotNullParameter(vvList, "vvList");
        return new ShredConfigurationData(z, vvList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShredConfigurationData)) {
            return false;
        }
        ShredConfigurationData shredConfigurationData = (ShredConfigurationData) obj;
        return this.twinkleEnabled == shredConfigurationData.twinkleEnabled && Intrinsics.areEqual(this.vvList, shredConfigurationData.vvList);
    }

    public int hashCode() {
        return ((this.twinkleEnabled ? 1231 : 1237) * 31) + Arrays.hashCode(this.vvList);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShredConfigurationData(twinkleEnabled=");
        sb.append(this.twinkleEnabled);
        sb.append(", vvList=");
        sb.append(Arrays.toString(this.vvList));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getTwinkleEnabled() {
        return this.twinkleEnabled;
    }

    public final int[] getVvList() {
        return this.vvList;
    }

    public ShredConfigurationData(boolean z, int[] vvList) {
        Intrinsics.checkNotNullParameter(vvList, "vvList");
        this.twinkleEnabled = z;
        this.vvList = vvList;
    }
}
