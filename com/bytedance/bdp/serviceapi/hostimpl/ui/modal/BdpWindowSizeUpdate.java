package com.bytedance.bdp.serviceapi.hostimpl.ui.modal;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BdpWindowSizeUpdate {
    public final int orientation;
    public final WeakReference<View> viewWR;
    public final BdpAvailableWindowSize windowSize;

    public final BdpWindowSizeUpdate copy(int i, BdpAvailableWindowSize windowSize, WeakReference<View> weakReference) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        return new BdpWindowSizeUpdate(i, windowSize, weakReference);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BdpWindowSizeUpdate)) {
            return false;
        }
        BdpWindowSizeUpdate bdpWindowSizeUpdate = (BdpWindowSizeUpdate) obj;
        return this.orientation == bdpWindowSizeUpdate.orientation && Intrinsics.areEqual(this.windowSize, bdpWindowSizeUpdate.windowSize) && Intrinsics.areEqual(this.viewWR, bdpWindowSizeUpdate.viewWR);
    }

    public int hashCode() {
        int iHashCode = ((this.orientation * 31) + this.windowSize.hashCode()) * 31;
        WeakReference<View> weakReference = this.viewWR;
        return iHashCode + (weakReference == null ? 0 : weakReference.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpWindowSizeUpdate(orientation=");
        sb.append(this.orientation);
        sb.append(", windowSize=");
        sb.append(this.windowSize);
        sb.append(", viewWR=");
        sb.append(this.viewWR);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final WeakReference<View> getViewWR() {
        return this.viewWR;
    }

    public final BdpAvailableWindowSize getWindowSize() {
        return this.windowSize;
    }

    public final View getView() {
        WeakReference<View> weakReference = this.viewWR;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public BdpWindowSizeUpdate(int i, BdpAvailableWindowSize windowSize, WeakReference<View> weakReference) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        this.orientation = i;
        this.windowSize = windowSize;
        this.viewWR = weakReference;
    }
}
