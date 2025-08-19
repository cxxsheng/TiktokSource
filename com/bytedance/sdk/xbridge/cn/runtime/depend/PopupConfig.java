package com.bytedance.sdk.xbridge.cn.runtime.depend;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PopupConfig {
    public final Integer disableMaskClickClose;
    public final Integer enableInterceptTouchEvent;
    public final Integer enablePullDownClose;

    public final PopupConfig copy(Integer num, Integer num2, Integer num3) {
        return new PopupConfig(num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopupConfig)) {
            return false;
        }
        PopupConfig popupConfig = (PopupConfig) obj;
        return Intrinsics.areEqual(this.disableMaskClickClose, popupConfig.disableMaskClickClose) && Intrinsics.areEqual(this.enablePullDownClose, popupConfig.enablePullDownClose) && Intrinsics.areEqual(this.enableInterceptTouchEvent, popupConfig.enableInterceptTouchEvent);
    }

    public int hashCode() {
        Integer num = this.disableMaskClickClose;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.enablePullDownClose;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.enableInterceptTouchEvent;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupConfig(disableMaskClickClose=");
        sb.append(this.disableMaskClickClose);
        sb.append(", enablePullDownClose=");
        sb.append(this.enablePullDownClose);
        sb.append(", enableInterceptTouchEvent=");
        sb.append(this.enableInterceptTouchEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getDisableMaskClickClose() {
        return this.disableMaskClickClose;
    }

    public final Integer getEnableInterceptTouchEvent() {
        return this.enableInterceptTouchEvent;
    }

    public final Integer getEnablePullDownClose() {
        return this.enablePullDownClose;
    }

    public PopupConfig() {
        this(null, null, null);
    }

    public PopupConfig(Integer num, Integer num2, Integer num3) {
        this.disableMaskClickClose = num;
        this.enablePullDownClose = num2;
        this.enableInterceptTouchEvent = num3;
    }
}
