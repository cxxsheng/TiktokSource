package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BusinessStyleConfig {
    public final String business;
    public final int delayStyle;
    public final int delayTime;
    public final int preloadDelayTime;
    public final int preloadType;
    public final boolean recoverOnlyByUser;

    public final BusinessStyleConfig copy(String business, int i, int i2, int i3, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(business, "business");
        return new BusinessStyleConfig(business, i, i2, i3, i4, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BusinessStyleConfig)) {
            return false;
        }
        BusinessStyleConfig businessStyleConfig = (BusinessStyleConfig) obj;
        return Intrinsics.areEqual(this.business, businessStyleConfig.business) && this.delayStyle == businessStyleConfig.delayStyle && this.delayTime == businessStyleConfig.delayTime && this.preloadType == businessStyleConfig.preloadType && this.preloadDelayTime == businessStyleConfig.preloadDelayTime && this.recoverOnlyByUser == businessStyleConfig.recoverOnlyByUser;
    }

    public int hashCode() {
        return (((((((((this.business.hashCode() * 31) + this.delayStyle) * 31) + this.delayTime) * 31) + this.preloadType) * 31) + this.preloadDelayTime) * 31) + (this.recoverOnlyByUser ? 1231 : 1237);
    }

    public final String getBusiness() {
        return this.business;
    }

    public final int getDelayStyle() {
        return this.delayStyle;
    }

    public final int getDelayTime() {
        return this.delayTime;
    }

    public final int getPreloadDelayTime() {
        return this.preloadDelayTime;
    }

    public final int getPreloadType() {
        return this.preloadType;
    }

    public final boolean getRecoverOnlyByUser() {
        return this.recoverOnlyByUser;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.business);
        sb.append(',');
        sb.append(this.delayStyle);
        sb.append(',');
        sb.append(this.delayTime);
        sb.append(',');
        sb.append(this.preloadType);
        sb.append(',');
        sb.append(this.preloadDelayTime);
        sb.append(',');
        sb.append(this.recoverOnlyByUser);
        return StringBuilderCache.release(sb);
    }

    public BusinessStyleConfig(String business, int i, int i2, int i3, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(business, "business");
        this.business = business;
        this.delayStyle = i;
        this.delayTime = i2;
        this.preloadType = i3;
        this.preloadDelayTime = i4;
        this.recoverOnlyByUser = z;
    }
}
