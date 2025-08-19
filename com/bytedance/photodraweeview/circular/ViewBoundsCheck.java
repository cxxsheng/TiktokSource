package com.bytedance.photodraweeview.circular;

import X.C2289501Ecj;
import X.C2289511Eck;
import X.InterfaceC2289551Eco;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes46.dex */
public final class ViewBoundsCheck {
    public final InterfaceC2289551Eco LIZ;
    public final C2289511Eck LIZIZ = new C2289511Eck();

    public ViewBoundsCheck(C2289501Ecj c2289501Ecj) {
        this.LIZ = c2289501Ecj;
    }

    public final View LIZ(int i, int i2, int i3, int i4) {
        int i5;
        int paddingLeft = ((C2289501Ecj) this.LIZ).LIZ.getPaddingLeft();
        C2289501Ecj c2289501Ecj = (C2289501Ecj) this.LIZ;
        int width = c2289501Ecj.LIZ.getWidth() - c2289501Ecj.LIZ.getPaddingRight();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View childAt = ((C2289501Ecj) this.LIZ).LIZ.getChildAt(i);
            C2289501Ecj c2289501Ecj2 = (C2289501Ecj) this.LIZ;
            c2289501Ecj2.getClass();
            int decoratedLeft = c2289501Ecj2.LIZ.getDecoratedLeft(childAt) - ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).leftMargin;
            C2289501Ecj c2289501Ecj3 = (C2289501Ecj) this.LIZ;
            c2289501Ecj3.getClass();
            int decoratedRight = c2289501Ecj3.LIZ.getDecoratedRight(childAt) + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).rightMargin;
            C2289511Eck c2289511Eck = this.LIZIZ;
            c2289511Eck.LIZIZ = paddingLeft;
            c2289511Eck.LIZJ = width;
            c2289511Eck.LIZLLL = decoratedLeft;
            c2289511Eck.LJ = decoratedRight;
            if (i3 != 0) {
                c2289511Eck.LIZ = i3;
                if (c2289511Eck.LIZ()) {
                    return childAt;
                }
            }
            if (i4 != 0) {
                C2289511Eck c2289511Eck2 = this.LIZIZ;
                c2289511Eck2.LIZ = i4;
                if (c2289511Eck2.LIZ()) {
                    view = childAt;
                }
            }
            i += i5;
        }
        return view;
    }
}
