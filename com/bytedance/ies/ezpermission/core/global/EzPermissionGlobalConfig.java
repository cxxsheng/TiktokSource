package com.bytedance.ies.ezpermission.core.global;

import X.C1I20;
import X.C1I21;
import X.C1I28;
import X.C443480HKl;
import X.InterfaceC2273541Ds5;
import X.InterfaceC2380851I1w;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.ALambdaS883S0100000_52;

/* loaded from: classes49.dex */
public final class EzPermissionGlobalConfig {
    public C1I21 LIZIZ;
    public C1I28 LIZLLL;
    public InterfaceC2380851I1w LJFF;
    public C1I20 LJII;
    public InterfaceC2273541Ds5 LJIIIZ;
    public PermissionOnPermanentDeniedListener LJIIJJI;
    public PermissionResultListener LJIILIIL;
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final AtomicInteger LIZJ = new AtomicInteger(0);
    public final AtomicInteger LJ = new AtomicInteger(0);
    public final AtomicInteger LJI = new AtomicInteger(0);
    public final AtomicInteger LJIIIIZZ = new AtomicInteger(0);
    public final AtomicInteger LJIIJ = new AtomicInteger(0);
    public final AtomicInteger LJIIL = new AtomicInteger(0);

    public final InterfaceC2380851I1w LIZ() {
        if (this.LJ.get() < 2 && this.LJFF == null) {
            C443480HKl c443480HKl = C443480HKl.LIZ;
            AtomicInteger atomicInteger = this.LJ;
            ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 26);
            c443480HKl.getClass();
            C443480HKl.LIZ(atomicInteger, aLambdaS883S0100000_52);
        }
        return this.LJFF;
    }

    public final C1I20 LIZIZ() {
        if (this.LJI.get() < 2 && this.LJII == null) {
            C443480HKl c443480HKl = C443480HKl.LIZ;
            AtomicInteger atomicInteger = this.LJI;
            ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 27);
            c443480HKl.getClass();
            C443480HKl.LIZ(atomicInteger, aLambdaS883S0100000_52);
        }
        return this.LJII;
    }

    public final C1I28 LIZJ() {
        if (this.LIZJ.get() < 2 && this.LIZLLL == null) {
            C443480HKl c443480HKl = C443480HKl.LIZ;
            AtomicInteger atomicInteger = this.LIZJ;
            ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 28);
            c443480HKl.getClass();
            C443480HKl.LIZ(atomicInteger, aLambdaS883S0100000_52);
        }
        return this.LIZLLL;
    }

    public final C1I21 LIZLLL() {
        if (this.LIZ.get() < 2 && this.LIZIZ == null) {
            C443480HKl c443480HKl = C443480HKl.LIZ;
            AtomicInteger atomicInteger = this.LIZ;
            ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 29);
            c443480HKl.getClass();
            C443480HKl.LIZ(atomicInteger, aLambdaS883S0100000_52);
        }
        return this.LIZIZ;
    }

    public final InterfaceC2273541Ds5 LJ() {
        if (this.LJIIIIZZ.get() < 2 && this.LJIIIZ == null) {
            C443480HKl c443480HKl = C443480HKl.LIZ;
            AtomicInteger atomicInteger = this.LJIIIIZZ;
            ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 30);
            c443480HKl.getClass();
            C443480HKl.LIZ(atomicInteger, aLambdaS883S0100000_52);
        }
        return this.LJIIIZ;
    }

    public final PermissionOnPermanentDeniedListener LJFF() {
        if (this.LJIIJ.get() < 2 && this.LJIIJJI == null) {
            C443480HKl c443480HKl = C443480HKl.LIZ;
            AtomicInteger atomicInteger = this.LJIIJ;
            ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 31);
            c443480HKl.getClass();
            C443480HKl.LIZ(atomicInteger, aLambdaS883S0100000_52);
        }
        return this.LJIIJJI;
    }

    public final PermissionResultListener LJI() {
        if (this.LJIIL.get() < 2 && this.LJIILIIL == null) {
            C443480HKl c443480HKl = C443480HKl.LIZ;
            AtomicInteger atomicInteger = this.LJIIL;
            ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 32);
            c443480HKl.getClass();
            C443480HKl.LIZ(atomicInteger, aLambdaS883S0100000_52);
        }
        return this.LJIILIIL;
    }

    public EzPermissionGlobalConfig(C1I21 c1i21, C1I28 c1i28, InterfaceC2380851I1w interfaceC2380851I1w, C1I20 c1i20, InterfaceC2273541Ds5 interfaceC2273541Ds5, PermissionOnPermanentDeniedListener permissionOnPermanentDeniedListener, PermissionResultListener permissionResultListener) {
        this.LIZIZ = c1i21;
        this.LIZLLL = c1i28;
        this.LJFF = interfaceC2380851I1w;
        this.LJII = c1i20;
        this.LJIIIZ = interfaceC2273541Ds5;
        this.LJIIJJI = permissionOnPermanentDeniedListener;
        this.LJIILIIL = permissionResultListener;
    }
}
