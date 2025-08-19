package com.ss.android.ugc.aweme.specact.f2;

import X.C1352560lBz;
import X.C1354570lFE;
import X.C2002107m4;
import X.InterfaceC2137908Ja;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.specact.experiment.GlobalPopupExperiment;
import com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FestivalF2Impl implements IFestivalF2 {
    public static volatile FestivalF2Impl LIZ;

    public static FestivalF2Impl LJFF() {
        if (LIZ == null) {
            synchronized (FestivalF2Impl.class) {
                if (LIZ == null) {
                    LIZ = new FestivalF2Impl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IFestivalF2
    public final void getCurrentTab() {
    }

    public static IFestivalF2 LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFestivalF2.class, false);
        if (serviceFromMap != null) {
            return (IFestivalF2) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IFestivalF2
    public final boolean LIZLLL(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return false;
        }
        return C1352560lBz.LIZ(fragmentActivity).a;
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IFestivalF2
    public final boolean LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return false;
        }
        C1354570lFE c1354570lFELIZ = C1352560lBz.LIZ(fragmentActivity);
        if (!c1354570lFELIZ.a || !c1354570lFELIZ.b) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IFestivalF2
    public final void LIZIZ(Fragment lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
        if (!((Boolean) GlobalPopupExperiment.LIZ.getValue()).booleanValue()) {
            GlobalPopupManager.LJFF("GlobalPopupManager [registerGlobalPopupStateWatcher]=false: Global Popup is not Available!");
            return;
        }
        GlobalPopupManager.LIZ = new WeakReference<>(lifecycleOwner);
        GlobalPopupManager.LJIIIIZZ(AFLambdaS339S0000000_41.get$arr$(647));
        FragmentActivity activity = lifecycleOwner.getActivity();
        if (activity != null) {
            GlobalPopupManager.LJIIIIZZ = C1352560lBz.LIZ(activity);
        }
        C2002107m4.Yk1(lifecycleOwner.getActivity(), lifecycleOwner, new InterfaceC2137908Ja() { // from class: X.0ero
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                WeakReference<LifecycleOwner> weakReference2 = GlobalPopupManager.LIZ;
                if (GlobalPopupManager.LJIIIZ && GlobalPopupManager.LJIIJ > 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GlobalPopupManager [awemeChange] tryShowing=");
                    sb.append(GlobalPopupManager.LJIIIZ);
                    sb.append(", changeCount=");
                    sb.append(GlobalPopupManager.LJIIJ);
                    sb.append(", clear!");
                    GlobalPopupManager.LJFF(StringBuilderCache.release(sb));
                    GlobalPopupManager.LJIIIZ = false;
                    GlobalPopupManager.LJIIJ = 0;
                } else if (GlobalPopupManager.LJIIIZ) {
                    GlobalPopupManager.LJIIJ++;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("GlobalPopupManager [awemeChange] tryShowing=");
                    sb2.append(GlobalPopupManager.LJIIIZ);
                    sb2.append(", changeCount=");
                    sb2.append(GlobalPopupManager.LJIIJ);
                    GlobalPopupManager.LJFF(StringBuilderCache.release(sb2));
                }
                if (aweme == null || aweme.getAid() == null) {
                    return;
                }
                if (aweme.isAd() && (!CommonAdDataBaseUtils.LJJJJL(aweme) || CommonAdDataBaseUtils.LJJJJLI(aweme))) {
                    return;
                }
                GlobalPopupManager.LJI = true;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IFestivalF2
    public final void LIZJ(int i, FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        C1352560lBz.LIZ(fragmentActivity).d.setValue(Integer.valueOf(i));
    }
}
