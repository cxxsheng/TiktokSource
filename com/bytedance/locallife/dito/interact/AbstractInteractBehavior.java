package com.bytedance.locallife.dito.interact;

import X.AbstractC1914740zoj;
import X.C1EB4;
import X.C1EB7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class AbstractInteractBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public AbstractC1914740zoj f;
    public float g;
    public final List<C1EB7> h;
    public final ArrayList<C1EB4> i;

    public abstract boolean LJI();

    public boolean LJII() {
        return false;
    }

    public int LJIIIIZZ() {
        return 0;
    }

    public abstract void LJIIIZ();

    public abstract void LJIIJ();

    public void setState(int i) {
    }

    public final void LJFF(C1EB4 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.i.contains(callback)) {
            this.i.add(callback);
        }
    }

    public final void LJIIJJI(int i) {
        int size = this.i.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.i.get(i2).LIZIZ(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractInteractBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 5;
        this.d = 1;
        this.e = -1;
        this.h = new ArrayList();
        this.i = new ArrayList<>();
    }

    public final void LJIILIIL(View bottomSheet, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        int size = this.i.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.i.get(i2).LJII(bottomSheet, i);
        }
    }

    public final void LJIIL(int i, View bottomSheet) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (i == this.e) {
            return;
        }
        this.e = i;
        int size = this.i.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.i.get(i2).LJ(i, bottomSheet);
        }
    }
}
