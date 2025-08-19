package com.ss.android.ugc.aweme.flowfeed.utils;

import X.C862400Xlb;
import android.graphics.Rect;
import android.view.View;

/* loaded from: classes15.dex */
public abstract class ScrollStateObserver implements u {
    public int a;
    public int b;
    public boolean c;
    public ScrollStateObserver d;
    public boolean e;
    public boolean f;
    public boolean g;
    public a h;
    public boolean i;

    public interface CoverStateListener {
        void hide(ScrollStateObserver scrollStateObserver);

        void show(ScrollStateObserver scrollStateObserver);
    }

    public interface a {
    }

    public boolean LIZ() {
        return false;
    }

    public boolean LJIIIIZZ() {
        return false;
    }

    public boolean LJIIJ() {
        return true;
    }

    public int LJIIJJI() {
        return 0;
    }

    public abstract String LJIIL();

    public View LJIILIIL() {
        return null;
    }

    public View LJIILJJIL() {
        return null;
    }

    public boolean LJIILL() {
        return true;
    }

    public boolean LJIIZILJ() {
        return this instanceof C862400Xlb;
    }

    public void LJIJ() {
    }

    public void LJIJI() {
    }

    public void LJIJJ() {
    }

    public void LJIL(int i) {
    }

    public void LJJ() {
    }

    public /* synthetic */ void LJJI(int i) {
    }

    public void LJJIFFI(int i, long j) {
    }

    public void LJJII() {
        this.c = true;
    }

    public void LJJIII() {
    }

    public void LJJIIJZLJL() {
    }

    public abstract Rect getLocation();

    public boolean LJIILLIIL() {
        return this.c;
    }

    public final void LJIIIZ() {
        this.a = 0;
        this.f = false;
        this.c = false;
        LJJIII();
    }

    public void LJIJJLI(int i) {
        this.c = true;
    }

    public void LJJIIJ(int i) {
        int i2 = this.b;
        int i3 = this.a;
        if (i2 != i3) {
            this.b = i3;
        }
        this.a = i;
    }
}
