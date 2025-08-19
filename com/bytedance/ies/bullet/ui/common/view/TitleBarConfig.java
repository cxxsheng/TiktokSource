package com.bytedance.ies.bullet.ui.common.view;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TitleBarConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final TitleBarRightBtn LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TitleBarConfig)) {
            return false;
        }
        TitleBarConfig titleBarConfig = (TitleBarConfig) obj;
        return Intrinsics.areEqual(this.LIZ, titleBarConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, titleBarConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, titleBarConfig.LIZJ) && this.LIZLLL == titleBarConfig.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TitleBarRightBtn titleBarRightBtn = this.LIZLLL;
        return iHashCode3 + (titleBarRightBtn != null ? titleBarRightBtn.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleBarConfig(title=");
        sb.append(this.LIZ);
        sb.append(", titleColor=");
        sb.append(this.LIZIZ);
        sb.append(", navBarColor=");
        sb.append(this.LIZJ);
        sb.append(", navBtnType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public TitleBarConfig(String str, String str2, String str3, TitleBarRightBtn titleBarRightBtn) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = titleBarRightBtn;
    }
}
