package com.ss.android.ugc.aweme.specact.pendant.manager;

import X.C1FQ0;
import X.C1FQA;
import X.C1FQE;
import X.C1FQF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel;
import com.ss.android.ugc.aweme.specact.pendant.PendantConditionChangeCaller;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class GlobalAcViewModelImpl implements IGlobalAcViewModel {
    public static volatile GlobalAcViewModelImpl LIZIZ;
    public final ArrayList<WeakReference<C1FQA>> LIZ = new ArrayList<>();

    public static GlobalAcViewModelImpl LJIIL() {
        if (LIZIZ == null) {
            synchronized (GlobalAcViewModelImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GlobalAcViewModelImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final void LJIILL() {
        C1FQE.LIZ().getClass();
    }

    public static IGlobalAcViewModel LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGlobalAcViewModel.class, false);
        if (serviceFromMap != null) {
            return (IGlobalAcViewModel) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final void LJII() {
        try {
            C1FQF.LJFF().LJIILLIIL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.glo17", "sto1mil2untfin2tsto2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final boolean LIZ() {
        ArrayList<WeakReference<C1FQA>> arrayList = this.LIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<WeakReference<C1FQA>> it = arrayList.iterator();
        while (it.hasNext()) {
            C1FQA c1fqa = it.next().get();
            if (c1fqa != null) {
                arrayList2.add(c1fqa);
            }
        }
        C1FQA c1fqa2 = (C1FQA) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
        if (c1fqa2 != null) {
            return c1fqa2.LIZ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final String getActivityId() {
        UgAwemeActivitySetting ugAwemeActivitySettingLJJIIJ;
        if (this.LIZ.isEmpty()) {
            return "";
        }
        C1FQA c1fqa = (C1FQA) ((Reference) CollectionsKt___CollectionsKt.last((List) this.LIZ)).get();
        if (c1fqa != null && (ugAwemeActivitySettingLJJIIJ = c1fqa.LJJIIJ()) != null) {
            return ugAwemeActivitySettingLJJIIJ.getActivityId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final void LJI(int i) {
        C1FQE c1fqeLIZ = C1FQE.LIZ();
        c1fqeLIZ.getClass();
        if (!C1FQE.LIZJ(i)) {
            c1fqeLIZ.LIZIZ = false;
            C1FQF.LJFF().LJIIIIZZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final void LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1FQ0 c1fq0 = (C1FQ0) ViewModelProviders.of(activity).get(C1FQ0.class);
        c1fq0.getClass();
        CampaignLogger.INSTANCE.d("GlobalAcViewModel", "attachActivity");
        activity.getLifecycle().addObserver(c1fq0.h);
        c1fq0.a = new WeakReference<>(activity);
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final void LJIIJ(PendantConditionChangeCaller caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        ArrayList<WeakReference<C1FQA>> arrayList = this.LIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<WeakReference<C1FQA>> it = arrayList.iterator();
        while (it.hasNext()) {
            C1FQA c1fqa = it.next().get();
            if (c1fqa != null) {
                arrayList2.add(c1fqa);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((C1FQA) it2.next()).LJI(false, caller);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[PHI: r1
      0x002e: PHI (r1v12 com.ss.android.ugc.aweme.specact.pendant.method.UpdateKProjectStateMethodImpl$KProjectStatus) = 
      (r1v11 com.ss.android.ugc.aweme.specact.pendant.method.UpdateKProjectStateMethodImpl$KProjectStatus)
      (r1v13 com.ss.android.ugc.aweme.specact.pendant.method.UpdateKProjectStateMethodImpl$KProjectStatus)
      (r1v14 com.ss.android.ugc.aweme.specact.pendant.method.UpdateKProjectStateMethodImpl$KProjectStatus)
     binds: [B:8:0x001c, B:10:0x0024, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(org.json.JSONObject r12) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl.LIZIZ(org.json.JSONObject):void");
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final void LJ(int i, Aweme aweme) {
        C1FQE.LIZ().LIZLLL(i, aweme);
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final void LJFF(int i, Aweme aweme) {
        C1FQE c1fqeLIZ = C1FQE.LIZ();
        c1fqeLIZ.getClass();
        if (!C1FQE.LIZJ(i)) {
            if (aweme != null && aweme.getAid() != null) {
                ((HashSet) c1fqeLIZ.LIZ).add(aweme.getAid());
            }
            c1fqeLIZ.LIZLLL(i, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final void LJIIIIZZ(int i, Aweme aweme) {
        C1FQE c1fqeLIZ = C1FQE.LIZ();
        c1fqeLIZ.getClass();
        if (!C1FQE.LIZJ(i)) {
            c1fqeLIZ.LIZIZ = true;
            if (!C1FQE.LIZIZ(aweme)) {
                if (aweme != null) {
                    if (((HashSet) c1fqeLIZ.LIZ).contains(aweme.getAid())) {
                        return;
                    }
                }
                C1FQF.LJFF().LJIILJJIL();
                C1FQF.LJFF().LJIIL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final UniversalPendantManager LJIIIZ(View layout, FragmentActivity fragmentActivity, UgAwemeActivitySetting ugAwemeActivitySetting) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        UniversalPendantManager universalPendantManager = new UniversalPendantManager(layout, fragmentActivity, ugAwemeActivitySetting);
        this.LIZ.add(new WeakReference<>(universalPendantManager));
        return universalPendantManager;
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel
    public final void LIZLLL(LifecycleOwner mainFragment, FragmentActivity activity, FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(mainFragment, "mainFragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (frameLayout == null) {
            return;
        }
        C1FQ0 c1fq0 = (C1FQ0) ViewModelProviders.of(activity).get(C1FQ0.class);
        c1fq0.getClass();
        CampaignLogger.INSTANCE.d("GlobalAcViewModel", "attachMainFragment");
        new WeakReference(mainFragment);
        c1fq0.b = new WeakReference<>(frameLayout);
        if (c1fq0.d) {
            c1fq0.Yk1(c1fq0.e);
        }
    }
}
