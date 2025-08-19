package com.ss.android.ugc.aweme.service;

import X.AbstractC21647719h2;
import X.C0M1D;
import X.C1BQH;
import X.C2208711BPu;
import X.C565630M0g;
import X.InterfaceC997803oT;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MainActivityTabServiceImpl implements MainActivityTabService {
    public static volatile MainActivityTabServiceImpl LIZ;

    public static MainActivityTabServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (MainActivityTabServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainActivityTabServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static MainActivityTabService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(MainActivityTabService.class, false);
        if (serviceFromMap != null) {
            return (MainActivityTabService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean isUnderMainTab(Activity activity) {
        return LIZJ(activity, false);
    }

    public static C1BQH LJIIIIZZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C0M1D.LIZ((FragmentActivity) activity);
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean LIZ(Activity activity) {
        if (activity != null && (activity instanceof IMainActivity)) {
            return Intrinsics.areEqual("USER", LJIIIIZZ(activity).sc());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean LIZIZ(Activity activity) {
        if (activity != null && (activity instanceof IMainActivity)) {
            return Intrinsics.areEqual("FOLLOW", LJIIIIZZ(activity).sc());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean LJ(Activity activity) {
        if (activity != null && (activity instanceof IMainActivity)) {
            return TextUtils.equals("MALL", LJIIIIZZ(activity).sc());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean LJFF(Activity activity) {
        if (activity != null && (activity instanceof IMainActivity) && (activity instanceof FragmentActivity)) {
            AbstractC21647719h2.w.getClass();
            return C565630M0g.LIZ((FragmentActivity) activity).isCurrentPager("page_profile");
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean LLIIL(Activity activity) {
        if (activity != null && (activity instanceof IMainActivity)) {
            return TextUtils.equals("FAMILIAR", LJIIIIZZ(activity).sc());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean U(Activity activity) {
        if (activity != null && (activity instanceof IMainActivity)) {
            return Intrinsics.areEqual("NOTIFICATION", LJIIIIZZ(activity).sc());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean b0(Activity activity) {
        if (activity != null && (activity instanceof IMainActivity)) {
            return Intrinsics.areEqual("NEARBY", LJIIIIZZ(activity).sc());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean x5(Activity activity) {
        if (activity != null && (activity instanceof IMainActivity)) {
            return TextUtils.equals("FOLLOW", LJIIIIZZ(activity).sc());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean LIZLLL(Activity activity) {
        if (activity instanceof InterfaceC997803oT) {
            return true;
        }
        if (activity != null && (activity instanceof IMainActivity) && (activity instanceof FragmentActivity) && LIZJ(activity, false)) {
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ((FragmentActivity) activity).isCurrentPager("page_feed")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.MainActivityTabService
    public final boolean LIZJ(Activity activity, boolean z) {
        if (activity instanceof InterfaceC997803oT) {
            return true;
        }
        if (activity != null && (activity instanceof IMainActivity)) {
            return Intrinsics.areEqual(C2208711BPu.LIZ(z), LJIIIIZZ(activity).sc());
        }
        return false;
    }
}
