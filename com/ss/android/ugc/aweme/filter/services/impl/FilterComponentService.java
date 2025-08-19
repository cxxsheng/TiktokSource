package com.ss.android.ugc.aweme.filter.services.impl;

import X.C02PL;
import X.C0GU1;
import X.C0R7P;
import X.C0R7R;
import X.C0RIT;
import X.C0S1M;
import X.C0SY2;
import X.C2268221DjV;
import X.InterfaceC1368210lbE;
import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public class FilterComponentService implements C0RIT {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final C0R7R LJ;
    public final Lazy LJFF;
    public C0GU1 LJI;
    public Boolean LJII;

    @Override // X.C0RIT
    public Supplier<String> LIZIZ() {
        return this.LJ;
    }

    @Override // X.C0RIT
    public final C0S1M LIZJ() {
        return (C0S1M) this.LIZ.getValue();
    }

    @Override // X.C0RIT
    public final C0R7P LJ() {
        return (C0R7P) this.LIZLLL.getValue();
    }

    @Override // X.C0RIT
    public final C0SY2 LJFF() {
        return (C0SY2) this.LIZIZ.getValue();
    }

    @Override // X.C0RIT
    public final InterfaceC1368210lbE LJI() {
        return (InterfaceC1368210lbE) this.LIZJ.getValue();
    }

    public boolean LJII() {
        return !C2268221DjV.LIZ().LJJJJL().ultraLowAvailStorage();
    }

    @Override // X.C0RIT
    public final void LIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (TextUtils.equals(Build.BRAND, "Xiaomi") && !C02PL.LIZ("android.content.res.MiuiResourcesImpl")) {
            C02PL.LIZ("android.content.res.MiuiResources");
        }
    }

    @Override // X.C0RIT
    public final void LIZLLL() {
        C0GU1 c0gu1;
        synchronized (this) {
            c0gu1 = this.LJI;
            this.LJI = null;
        }
        if (c0gu1 != null) {
            c0gu1.clearCache(LIZIZ().get());
        }
    }

    @Override // X.C0RIT
    public final C0GU1 getEffectPlatform() {
        C0GU1 c0gu1LIZIZ;
        synchronized (this) {
            c0gu1LIZIZ = this.LJI;
            if (c0gu1LIZIZ == null) {
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, AFLambdaS387S0000000_29.get$arr$(91));
            }
            this.LJI = c0gu1LIZIZ;
        }
        return c0gu1LIZIZ;
    }

    public FilterComponentService() {
        EventBusWrapper.register(this);
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(309));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 352));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 353));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 351));
        this.LJ = C0R7R.a;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 354));
    }

    @Subscribe
    public final void onTeenageModeChange(TeenageModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(this.LJII, Boolean.valueOf(event.getStatus()))) {
            this.LJII = Boolean.valueOf(event.getStatus());
            LJI().LJII();
            LIZLLL();
        }
    }
}
