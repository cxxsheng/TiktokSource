package com.ss.android.ugc.aweme.services.coverchoose;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CoverChooseConfig {
    public final String enterFrom;
    public final ICoverChooseJumpResultListener listener;

    public final CoverChooseConfig copy(String str, ICoverChooseJumpResultListener iCoverChooseJumpResultListener) {
        return new CoverChooseConfig(str, iCoverChooseJumpResultListener);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverChooseConfig)) {
            return false;
        }
        CoverChooseConfig coverChooseConfig = (CoverChooseConfig) obj;
        return Intrinsics.areEqual(this.enterFrom, coverChooseConfig.enterFrom) && Intrinsics.areEqual(this.listener, coverChooseConfig.listener);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ICoverChooseJumpResultListener iCoverChooseJumpResultListener = this.listener;
        return iHashCode + (iCoverChooseJumpResultListener != null ? iCoverChooseJumpResultListener.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverChooseConfig(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", listener=");
        sb.append(this.listener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final ICoverChooseJumpResultListener getListener() {
        return this.listener;
    }

    public CoverChooseConfig(String str, ICoverChooseJumpResultListener iCoverChooseJumpResultListener) {
        this.enterFrom = str;
        this.listener = iCoverChooseJumpResultListener;
    }
}
