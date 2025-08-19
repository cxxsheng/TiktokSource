package com.ss.android.ugc.aweme.helper.ambient;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ResourceHolder {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Drawable LJ;
    public final Drawable LJFF;
    public final Drawable LJI;
    public final Drawable LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceHolder)) {
            return false;
        }
        ResourceHolder resourceHolder = (ResourceHolder) obj;
        return this.LIZ == resourceHolder.LIZ && this.LIZIZ == resourceHolder.LIZIZ && this.LIZJ == resourceHolder.LIZJ && this.LIZLLL == resourceHolder.LIZLLL && Intrinsics.areEqual(this.LJ, resourceHolder.LJ) && Intrinsics.areEqual(this.LJFF, resourceHolder.LJFF) && Intrinsics.areEqual(this.LJI, resourceHolder.LJI) && Intrinsics.areEqual(this.LJII, resourceHolder.LJII);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Drawable drawable = this.LJ;
        int iHashCode = (i + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.LJFF;
        int iHashCode2 = (iHashCode + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Drawable drawable3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (drawable3 == null ? 0 : drawable3.hashCode())) * 31;
        Drawable drawable4 = this.LJII;
        return iHashCode3 + (drawable4 != null ? drawable4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceHolder(mSelectedTextColorOrigin=");
        sb.append(this.LIZ);
        sb.append(", mUnselectedTextColorOrigin=");
        sb.append(this.LIZIZ);
        sb.append(", mSelectedTextColorInAmbient=");
        sb.append(this.LIZJ);
        sb.append(", mUnSelectedColorInAmbient=");
        sb.append(this.LIZLLL);
        sb.append(", mSelectTextBgOrigin=");
        sb.append(this.LJ);
        sb.append(", mSelectTextBgInAmbient=");
        sb.append(this.LJFF);
        sb.append(", mUnSelectTextBgOrigin=");
        sb.append(this.LJI);
        sb.append(", mUnSelectTextBgInAmbient=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Drawable getMSelectTextBgInAmbient() {
        return this.LJFF;
    }

    public final Drawable getMSelectTextBgOrigin() {
        return this.LJ;
    }

    public final int getMSelectedTextColorInAmbient() {
        return this.LIZJ;
    }

    public final int getMSelectedTextColorOrigin() {
        return this.LIZ;
    }

    public final Drawable getMUnSelectTextBgInAmbient() {
        return this.LJII;
    }

    public final Drawable getMUnSelectTextBgOrigin() {
        return this.LJI;
    }

    public final int getMUnSelectedColorInAmbient() {
        return this.LIZLLL;
    }

    public final int getMUnselectedTextColorOrigin() {
        return this.LIZIZ;
    }

    public ResourceHolder() {
        this(0, 0, 0, 0, null, null, null, null);
    }

    public ResourceHolder(int i, int i2, int i3, int i4, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = drawable;
        this.LJFF = drawable2;
        this.LJI = drawable3;
        this.LJII = drawable4;
    }
}
