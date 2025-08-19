package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class WallpaperMaskState extends C05I4 {
    public final boolean show;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show)};
    }

    public final WallpaperMaskState copy(boolean z) {
        return new WallpaperMaskState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WallpaperMaskState) {
            return CheckNpe.checkEqual(((WallpaperMaskState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("WallpaperMaskState:%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public WallpaperMaskState() {
        this(false);
    }

    public WallpaperMaskState(boolean z) {
        this.show = z;
    }
}
