package com.bytedance.ies.bullet.core;

import X.C1526370piK;
import android.app.Application;

/* loaded from: classes26.dex */
public final class BulletEnv {
    public static final Companion Companion = new Companion();
    public static final BulletEnv LJII;
    public boolean LIZ;
    public boolean LIZIZ = true;
    public volatile boolean LIZJ = true;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public Application application;

    public static final class Companion {
        public final BulletEnv getInstance() {
            return BulletEnv.LJII;
        }
    }

    public final Application getApplication() {
        return this.application;
    }

    static {
        C1526370piK.LIZ.getClass();
        LJII = C1526370piK.LIZIZ;
    }

    public final void LIZ(Application application) {
        this.application = application;
    }
}
