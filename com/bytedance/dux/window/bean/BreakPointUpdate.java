package com.bytedance.dux.window.bean;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class BreakPointUpdate {
    public final int LIZ;
    public final BreakPointClass LIZIZ;
    public final BreakPointClass LIZJ;
    public final AvailableWindowSize LIZLLL;
    public final WeakReference<View> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BreakPointUpdate)) {
            return false;
        }
        BreakPointUpdate breakPointUpdate = (BreakPointUpdate) obj;
        return this.LIZ == breakPointUpdate.LIZ && Intrinsics.areEqual(this.LIZIZ, breakPointUpdate.LIZIZ) && Intrinsics.areEqual(this.LIZJ, breakPointUpdate.LIZJ) && Intrinsics.areEqual(this.LIZLLL, breakPointUpdate.LIZLLL) && Intrinsics.areEqual(this.LJ, breakPointUpdate.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        WeakReference<View> weakReference = this.LJ;
        return iHashCode + (weakReference == null ? 0 : weakReference.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreakPointUpdate(orientation=");
        sb.append(this.LIZ);
        sb.append(", horizontalBreakPoint=");
        sb.append(this.LIZIZ);
        sb.append(", verticalBreakPoint=");
        sb.append(this.LIZJ);
        sb.append(", pageSize=");
        sb.append(this.LIZLLL);
        sb.append(", viewWR=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BreakPointClass getHorizontalBreakPoint() {
        return this.LIZIZ;
    }

    public final AvailableWindowSize getPageSize() {
        return this.LIZLLL;
    }

    public /* synthetic */ BreakPointUpdate(int i, BreakPointClass breakPointClass, BreakPointClass breakPointClass2, AvailableWindowSize availableWindowSize) {
        this(i, breakPointClass, breakPointClass2, availableWindowSize, null);
    }

    public BreakPointUpdate(int i, BreakPointClass horizontalBreakPoint, BreakPointClass verticalBreakPoint, AvailableWindowSize pageSize, WeakReference<View> weakReference) {
        Intrinsics.checkNotNullParameter(horizontalBreakPoint, "horizontalBreakPoint");
        Intrinsics.checkNotNullParameter(verticalBreakPoint, "verticalBreakPoint");
        Intrinsics.checkNotNullParameter(pageSize, "pageSize");
        this.LIZ = i;
        this.LIZIZ = horizontalBreakPoint;
        this.LIZJ = verticalBreakPoint;
        this.LIZLLL = pageSize;
        this.LJ = weakReference;
    }
}
