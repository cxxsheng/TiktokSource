package com.bytedance.bdp.appbase.base.ui.viewwindow;

import X.AbstractC10751042g;
import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class ViewWindowRoot<T extends AbstractC10751042g> {
    public Activity LIZ;

    public final ViewWindowContainer getContainer() {
        return null;
    }

    public boolean onBackPressed() {
        throw null;
    }

    public final void bindActivity(Activity a) {
        Intrinsics.checkNotNullParameter(a, "a");
        this.LIZ = a;
        throw null;
    }
}
