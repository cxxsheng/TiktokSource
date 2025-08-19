package com.ss.android.ugc.aweme.lancet;

import X.C1276170jCm;
import android.view.ViewTreeObserver;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class ViewObserverLancet {
    public void addOnDrawListener(ViewTreeObserver.OnDrawListener onDrawListener) {
        Origin.callVoid();
        C1276170jCm.LIZJ().LIZ((ViewTreeObserver) This.get(), onDrawListener, ViewTreeObserver.OnDrawListener.class);
    }

    public void addOnGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Origin.callVoid();
        C1276170jCm.LIZJ().LIZ((ViewTreeObserver) This.get(), onGlobalLayoutListener, ViewTreeObserver.OnGlobalLayoutListener.class);
    }

    public void addOnPreDrawListener(ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        Origin.callVoid();
        C1276170jCm.LIZJ().LIZ((ViewTreeObserver) This.get(), onPreDrawListener, ViewTreeObserver.OnPreDrawListener.class);
    }

    public void addOnScrollChangedListener(ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        Origin.callVoid();
        C1276170jCm.LIZJ().LIZ((ViewTreeObserver) This.get(), onScrollChangedListener, ViewTreeObserver.OnScrollChangedListener.class);
    }

    public void removeGlobalOnLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Origin.callVoid();
        C1276170jCm.LIZJ().LIZIZ((ViewTreeObserver) This.get(), onGlobalLayoutListener, ViewTreeObserver.OnGlobalLayoutListener.class);
    }

    public void removeOnDrawListener(ViewTreeObserver.OnDrawListener onDrawListener) {
        Origin.callVoid();
        C1276170jCm.LIZJ().LIZIZ((ViewTreeObserver) This.get(), onDrawListener, ViewTreeObserver.OnDrawListener.class);
    }

    public void removeOnGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Origin.callVoid();
        C1276170jCm.LIZJ().LIZIZ((ViewTreeObserver) This.get(), onGlobalLayoutListener, ViewTreeObserver.OnGlobalLayoutListener.class);
    }

    public void removeOnPreDrawListener(ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        Origin.callVoid();
        C1276170jCm.LIZJ().LIZIZ((ViewTreeObserver) This.get(), onPreDrawListener, ViewTreeObserver.OnPreDrawListener.class);
    }

    public void removeOnScrollChangedListener(ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        Origin.callVoid();
        C1276170jCm.LIZJ().LIZIZ((ViewTreeObserver) This.get(), onScrollChangedListener, ViewTreeObserver.OnScrollChangedListener.class);
    }
}
