package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AntiAddiction implements Serializable {

    @SerializedName("block_relative_time_period")
    public final int BlockRelativeTimePeriod;

    @SerializedName("block_time_type")
    public final int blockTime;

    @SerializedName("need_verify")
    public final boolean needVerify;

    @SerializedName("u14_18_show_guardian_verify")
    public final int showGuardianVerify;

    @SerializedName("u1418blockText")
    public final AddictionBlockText teenBlockText;

    @SerializedName("u14_18_need_block")
    public final boolean teenNeedBlock;

    @SerializedName("u14_18_trigger_time_limit")
    public final int teenTimeLimit;

    @SerializedName("trigger_time_limit")
    public final int timeLimit;

    @SerializedName("u18blockText")
    public final AddictionBlockText u18BlockText;

    public final AntiAddiction copy(boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, AddictionBlockText addictionBlockText, AddictionBlockText addictionBlockText2) {
        return new AntiAddiction(z, i, i2, i3, z2, i4, i5, addictionBlockText, addictionBlockText2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntiAddiction)) {
            return false;
        }
        AntiAddiction antiAddiction = (AntiAddiction) obj;
        return this.needVerify == antiAddiction.needVerify && this.timeLimit == antiAddiction.timeLimit && this.blockTime == antiAddiction.blockTime && this.BlockRelativeTimePeriod == antiAddiction.BlockRelativeTimePeriod && this.teenNeedBlock == antiAddiction.teenNeedBlock && this.teenTimeLimit == antiAddiction.teenTimeLimit && this.showGuardianVerify == antiAddiction.showGuardianVerify && Intrinsics.areEqual(this.u18BlockText, antiAddiction.u18BlockText) && Intrinsics.areEqual(this.teenBlockText, antiAddiction.teenBlockText);
    }

    public int hashCode() {
        int i = (((((((((((((this.needVerify ? 1231 : 1237) * 31) + this.timeLimit) * 31) + this.blockTime) * 31) + this.BlockRelativeTimePeriod) * 31) + (this.teenNeedBlock ? 1231 : 1237)) * 31) + this.teenTimeLimit) * 31) + this.showGuardianVerify) * 31;
        AddictionBlockText addictionBlockText = this.u18BlockText;
        int iHashCode = (i + (addictionBlockText == null ? 0 : addictionBlockText.hashCode())) * 31;
        AddictionBlockText addictionBlockText2 = this.teenBlockText;
        return iHashCode + (addictionBlockText2 != null ? addictionBlockText2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AntiAddiction(needVerify=");
        sb.append(this.needVerify);
        sb.append(", timeLimit=");
        sb.append(this.timeLimit);
        sb.append(", blockTime=");
        sb.append(this.blockTime);
        sb.append(", BlockRelativeTimePeriod=");
        sb.append(this.BlockRelativeTimePeriod);
        sb.append(", teenNeedBlock=");
        sb.append(this.teenNeedBlock);
        sb.append(", teenTimeLimit=");
        sb.append(this.teenTimeLimit);
        sb.append(", showGuardianVerify=");
        sb.append(this.showGuardianVerify);
        sb.append(", u18BlockText=");
        sb.append(this.u18BlockText);
        sb.append(", teenBlockText=");
        sb.append(this.teenBlockText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBlockRelativeTimePeriod() {
        return this.BlockRelativeTimePeriod;
    }

    public final int getBlockTime() {
        return this.blockTime;
    }

    public final boolean getNeedVerify() {
        return this.needVerify;
    }

    public final int getShowGuardianVerify() {
        return this.showGuardianVerify;
    }

    public final AddictionBlockText getTeenBlockText() {
        return this.teenBlockText;
    }

    public final boolean getTeenNeedBlock() {
        return this.teenNeedBlock;
    }

    public final int getTeenTimeLimit() {
        return this.teenTimeLimit;
    }

    public final int getTimeLimit() {
        return this.timeLimit;
    }

    public final AddictionBlockText getU18BlockText() {
        return this.u18BlockText;
    }

    public AntiAddiction() {
        this(false, 0, 0, 0, false, 0, 0, null, null);
    }

    public AntiAddiction(boolean z, int i, int i2, int i3, boolean z2, int i4, int i5, AddictionBlockText addictionBlockText, AddictionBlockText addictionBlockText2) {
        this.needVerify = z;
        this.timeLimit = i;
        this.blockTime = i2;
        this.BlockRelativeTimePeriod = i3;
        this.teenNeedBlock = z2;
        this.teenTimeLimit = i4;
        this.showGuardianVerify = i5;
        this.u18BlockText = addictionBlockText;
        this.teenBlockText = addictionBlockText2;
    }
}
