package com.relax;

import X.C1I06;
import X.C1I0F;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;

/* loaded from: classes49.dex */
public class RelaxEngine {
    public final Context LIZ;
    public RelaxJNI LIZIZ;
    public BackendWorker LIZJ;
    public final C1I06 LIZLLL;

    public final synchronized void LIZIZ(C1I0F c1i0f) {
        if (!this.LIZJ.LIZIZ()) {
            return;
        }
        RelaxJNI relaxJNI = this.LIZIZ;
        if (relaxJNI != null) {
            relaxJNI.LIZJ = c1i0f;
        }
    }

    public RelaxEngine(Context context) {
        this.LIZ = context;
        RelaxJNI relaxJNI = new RelaxJNI();
        this.LIZIZ = relaxJNI;
        this.LIZJ = new BackendWorker(relaxJNI.LJFF);
        this.LIZLLL = new C1I06();
        LIZ(true);
    }

    public final void LIZ(boolean z) {
        Context context = this.LIZ;
        if (context == null) {
            return;
        }
        if (z) {
            Resources resources = context.getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            C1I06 c1i06 = this.LIZLLL;
            c1i06.LIZ = displayMetrics.widthPixels;
            c1i06.LIZIZ = displayMetrics.heightPixels;
            c1i06.LJ = displayMetrics.density;
            c1i06.LJFF = displayMetrics.densityDpi;
            c1i06.LIZJ = resources.getConfiguration().fontScale;
            this.LIZLLL.LIZLLL = resources.getConfiguration().uiMode;
        }
        this.LIZIZ.LJI(this.LIZLLL);
    }

    public final void LIZJ(Configuration configuration) {
        if (!this.LIZJ.LIZIZ() || this.LIZIZ == null) {
            return;
        }
        float f = configuration.fontScale;
        C1I06 c1i06 = this.LIZLLL;
        if (f != c1i06.LIZJ || configuration.uiMode != c1i06.LIZLLL) {
            c1i06.LIZJ = f;
            c1i06.LIZLLL = configuration.uiMode;
            LIZ(true);
        }
    }
}
