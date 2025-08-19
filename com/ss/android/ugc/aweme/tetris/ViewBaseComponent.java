package com.ss.android.ugc.aweme.tetris;

import X.InterfaceC202376140l;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class ViewBaseComponent<VM extends ViewModel> extends BaseComponent<VM> implements InterfaceC202376140l {
    public View a;
    public View b;
    public int c = -1;

    public View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    public void LLI() {
    }

    public int LLII() {
        return 0;
    }

    private final void LLFZ() {
        View view;
        View view2 = this.a;
        if (view2 instanceof ViewGroup) {
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewLJJJIL = LJJJIL((ViewGroup) view2);
            this.b = viewLJJJIL;
            if (viewLJJJIL != null) {
                View view3 = this.a;
                Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view3).addView(this.b);
            }
        } else if (view2 instanceof ViewStub) {
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewStub");
            this.b = ((ViewStub) view2).inflate();
        }
        View view4 = this.b;
        if ((view4 != null && view4.getVisibility() == this.c) || (view = this.b) == null) {
            return;
        }
        view.setVisibility(this.c);
    }

    @Override // X.InterfaceC202376140l
    public final void LJLI(View holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.a = holder;
        int iLLII = LLII();
        this.c = iLLII;
        if (iLLII == 0 || iLLII == 8 || iLLII == 4) {
            LLFZ();
        }
        LLI();
    }

    public final void LLIIII(int i) {
        int i2 = this.c;
        this.c = 0;
        if (i2 != -1) {
            View view = this.b;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        LLFZ();
    }
}
