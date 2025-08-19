package com.ss.android.ugc.aweme.horizon.viewmodel;

import X.C1657820t8L;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HolderAbilityVM extends ViewModel {
    public WeakReference<View> a;
    public Reference<Function0<Integer>> b;
    public WeakReference<View> c;
    public final C1657820t8L<Boolean> d = new C1657820t8L<>();
    public final C1657820t8L<Unit> e = new C1657820t8L<>();
    public final C1657820t8L<Unit> f = new C1657820t8L<>();
    public final C1657820t8L<Unit> g = new C1657820t8L<>();
    public final C1657820t8L<Pair<String, Integer>> h = new C1657820t8L<>();
    public final C1657820t8L<Boolean> i = new C1657820t8L<>();
    public IImageContext imageContext;

    public final View Yk1() {
        WeakReference<View> weakReference = this.a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final View getSearchTagViewGroup() {
        WeakReference<View> weakReference = this.c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void al1(View view) {
        WeakReference<View> weakReference;
        if (view == null) {
            weakReference = null;
        } else {
            weakReference = new WeakReference<>(view);
        }
        this.a = weakReference;
        this.b = null;
    }

    public final void Zk1(boolean z, Unit value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (z) {
            this.f.LJII(value);
        } else {
            this.f.LJI(value);
        }
    }
}
