package com.ss.android.vesdk;

import X.InterfaceC1759900vmz;

/* loaded from: classes30.dex */
public class VELensCallBacks {
    public volatile InterfaceC1759900vmz mLensStateListener;

    public void setmLensStateListener(Object obj) {
        this.mLensStateListener = (InterfaceC1759900vmz) obj;
    }

    public static boolean onAlgorithmProcess(Object obj, int i) {
        if (obj instanceof VELensCallBacks) {
            VELensCallBacks vELensCallBacks = (VELensCallBacks) obj;
            if (vELensCallBacks.mLensStateListener != null && vELensCallBacks.mLensStateListener.getState()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
