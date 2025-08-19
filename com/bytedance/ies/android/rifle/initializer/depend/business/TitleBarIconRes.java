package com.bytedance.ies.android.rifle.initializer.depend.business;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes26.dex */
public final class TitleBarIconRes {
    public final Integer backIcon;
    public final Integer closeAllIcon;
    public final Integer moreIcon;
    public final Integer reportIcon;
    public final Integer shareIcon;

    private Object[] getObjects() {
        return new Object[]{this.backIcon, this.closeAllIcon, this.reportIcon, this.shareIcon, this.moreIcon};
    }

    public final TitleBarIconRes copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        return new TitleBarIconRes(num, num2, num3, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TitleBarIconRes) {
            return CheckNpe.checkEqual(((TitleBarIconRes) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TitleBarIconRes:%s,%s,%s,%s,%s", getObjects());
    }

    public final Integer getBackIcon() {
        return this.backIcon;
    }

    public final Integer getCloseAllIcon() {
        return this.closeAllIcon;
    }

    public final Integer getMoreIcon() {
        return this.moreIcon;
    }

    public final Integer getReportIcon() {
        return this.reportIcon;
    }

    public final Integer getShareIcon() {
        return this.shareIcon;
    }

    public TitleBarIconRes() {
        this(null, null, null, null, null);
    }

    public TitleBarIconRes(Integer num) {
        this(num, null, null, null, null);
    }

    public TitleBarIconRes(Integer num, Integer num2) {
        this(num, num2, null, null, null);
    }

    public TitleBarIconRes(Integer num, Integer num2, Integer num3) {
        this(num, num2, num3, null, null);
    }

    public TitleBarIconRes(Integer num, Integer num2, Integer num3, Integer num4) {
        this(num, num2, num3, num4, null);
    }

    public TitleBarIconRes(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.backIcon = num;
        this.closeAllIcon = num2;
        this.reportIcon = num3;
        this.shareIcon = num4;
        this.moreIcon = num5;
    }
}
