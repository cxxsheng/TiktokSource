package com.ss.android.ugc.aweme.feed.model;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongPressDialogAnchorConfig {
    public final WeakReference<View> anchorViewWR;
    public final Pair<Integer, Integer> verticalBiasDp;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongPressDialogAnchorConfig)) {
            return false;
        }
        LongPressDialogAnchorConfig longPressDialogAnchorConfig = (LongPressDialogAnchorConfig) obj;
        return Intrinsics.areEqual(this.anchorViewWR, longPressDialogAnchorConfig.anchorViewWR) && Intrinsics.areEqual(this.verticalBiasDp, longPressDialogAnchorConfig.verticalBiasDp);
    }

    public final int hashCode() {
        WeakReference<View> weakReference = this.anchorViewWR;
        return ((weakReference == null ? 0 : weakReference.hashCode()) * 31) + this.verticalBiasDp.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressDialogAnchorConfig(anchorViewWR=");
        sb.append(this.anchorViewWR);
        sb.append(", verticalBiasDp=");
        sb.append(this.verticalBiasDp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Pair<Integer, Integer> LIZIZ() {
        return this.verticalBiasDp;
    }

    public final View LIZ() {
        WeakReference<View> weakReference = this.anchorViewWR;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public LongPressDialogAnchorConfig() {
        this(null, new Pair(0, 0));
    }

    public LongPressDialogAnchorConfig(WeakReference<View> weakReference, Pair<Integer, Integer> verticalBiasDp) {
        Intrinsics.checkNotNullParameter(verticalBiasDp, "verticalBiasDp");
        this.anchorViewWR = weakReference;
        this.verticalBiasDp = verticalBiasDp;
    }
}
