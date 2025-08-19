package com.ss.android.ugc.aweme.flowfeed.utils;

import android.graphics.Rect;
import java.util.Set;

/* loaded from: classes15.dex */
public interface IHittingArea {

    public static final class DefaultImpls {
        public static boolean canImmediatelyPlay(IHittingArea iHittingArea) {
            return false;
        }
    }

    boolean LIZJ();

    void LIZLLL();

    boolean LJIIIIZZ(Rect rect);

    boolean LJIILIIL(Rect rect);

    ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> set);

    int getOrientation();

    void setOrientation(int i);
}
