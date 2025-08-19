package com.ss.android.ugc.aweme.teen.base.utils;

import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenPopoverConfigure {
    public final WeakReference<Activity> LIZ;
    public WeakReference<View> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public final float LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public Function0<Unit> LJIIIZ;
    public Function0<Unit> LJIIJ;
    public long LJIIJJI;
    public boolean LJIIL;
    public float LJIILIIL;
    public Integer LJIILJJIL;

    public final View LIZ() {
        WeakReference<View> weakReference = this.LIZIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static final class Builder {
        public Activity LIZ;
        public View LIZIZ;
        public int LIZJ;
        public int LIZLLL;
        public int LJ;
        public final long LJFF = 800;
        public String LJI = "";
        public final float LJII = 13.0f;
        public final int LJIIIIZZ = UiExtKt.LJII(R.color.ConstTextInverse);
        public final int LJIIIZ = UiExtKt.LJII(R.color.__res_0x7f061b32);
        public long LJIIJ = 5000;
        public Function0<Unit> LJIIJJI;
        public Function0<Unit> LJIIL;

        public final Builder setAutoDismissDelayMillis(long j) {
            this.LJIIJ = j;
            return this;
        }
    }

    public TeenPopoverConfigure(Builder builder) {
        WeakReference<Activity> weakReference;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Activity activity = builder.LIZ;
        if (activity != null) {
            weakReference = new WeakReference<>(activity);
        } else {
            weakReference = null;
        }
        this.LIZ = weakReference;
        View view = builder.LIZIZ;
        this.LIZIZ = view != null ? new WeakReference<>(view) : null;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJI;
        this.LJI = builder.LJII;
        this.LJII = builder.LJIIIIZZ;
        this.LJIIIIZZ = builder.LJIIIZ;
        this.LJIIIZ = builder.LJIIJJI;
        this.LJIIJ = builder.LJIIL;
        this.LJIIJJI = builder.LJIIJ;
        this.LJIIL = true;
    }
}
