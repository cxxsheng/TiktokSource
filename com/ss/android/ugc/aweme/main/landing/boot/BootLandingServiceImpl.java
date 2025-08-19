package com.ss.android.ugc.aweme.main.landing.boot;

import X.C1759360vm7;
import X.C1759380vm9;
import X.C192267103q;
import X.C1BRF;
import X.C1BRH;
import X.C1BSE;
import X.C1BSF;
import X.C1BSI;
import X.C1DEQ;
import X.C1DET;
import X.C1DEZ;
import X.C2209211BRs;
import X.InterfaceC2256681DEh;
import Y.AObjectS183S0100000_48;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.GeneralBootLandingExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.land.interceptor.BaseGeneralLandingStrategyInterceptor;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.main.landing.SplashAdAvoidType;
import com.ss.android.ugc.aweme.main.landing.boot.interceptor.LandingStrategyProvider;
import com.ss.android.ugc.aweme.main.landing.boot.interceptor.NearbyBootLandingInterceptor;
import com.ss.android.ugc.aweme.main.landing.exper.LandingStrategyTypeDisableSetting;
import com.ss.android.ugc.aweme.main.landing.newgenerallanding.GeneralBootLandingPitayaManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.page.manager.ObserveManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BootLandingServiceImpl implements IBootLandingService {
    public static volatile BootLandingServiceImpl LJIIL;
    public String LIZIZ;
    public C1BSF LIZJ;
    public final C1759380vm9 LIZLLL = new C1759380vm9();
    public final List<InterfaceC2256681DEh> LJ = new ArrayList();
    public final AObjectS183S0100000_48 LJFF = new AObjectS183S0100000_48(this, 52);
    public final AObjectS183S0100000_48 LJI = new AObjectS183S0100000_48(this, 51);
    public final AObjectS183S0100000_48 LJII = new AObjectS183S0100000_48(this, 54);
    public final AObjectS183S0100000_48 LJIIIIZZ = new AObjectS183S0100000_48(this, 53);
    public List<Class<? extends C1BSI>> LJIIIZ;
    public final List<Class<? extends C1BSI>> LJIIJ;
    public final Lazy LJIIJJI;

    public static BootLandingServiceImpl LJIIJ() {
        if (LJIIL == null) {
            synchronized (BootLandingServiceImpl.class) {
                if (LJIIL == null) {
                    LJIIL = new BootLandingServiceImpl();
                }
            }
        }
        return LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final C1BSF LIZLLL() {
        LJIILIIL(false);
        return this.LIZJ;
    }

    public final List<C1BSI> LJIIJJI() {
        return (List) this.LJIIJJI.getValue();
    }

    public static IBootLandingService LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBootLandingService.class, false);
        if (serviceFromMap != null) {
            return (IBootLandingService) serviceFromMap;
        }
        return LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final boolean LIZIZ() {
        String strLJIILIIL = LJIILIIL(false);
        if (!Intrinsics.areEqual(strLJIILIIL, "HANGOUT") && !Intrinsics.areEqual(strLJIILIIL, "IFeedListType.HANGOUT")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final boolean LJI() {
        String strLJIILIIL = LJIILIIL(false);
        if (!Intrinsics.areEqual(strLJIILIIL, "NEARBY") && !Intrinsics.areEqual(strLJIILIIL, "IFeedListType.NEARBY")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final boolean LJII() {
        String strLJIILIIL = LJIILIIL(false);
        if (!Intrinsics.areEqual(strLJIILIIL, "RECOMMEND") && !Intrinsics.areEqual(strLJIILIIL, "IFeedListType.RECOMMEND")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final boolean LJFF() {
        String str;
        HashMap<Integer, C1759360vm7> map = this.LIZLLL.LIZ;
        C1759360vm7 c1759360vm7 = map.get(2);
        String str2 = null;
        if (c1759360vm7 != null) {
            str = c1759360vm7.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "FAMILIAR")) {
            C1759360vm7 c1759360vm72 = map.get(3);
            if (c1759360vm72 != null) {
                str2 = c1759360vm72.LIZ;
            }
            if (!Intrinsics.areEqual(str2, "IFeedListType.FAMILIAR")) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final void reset() {
        C1BSF c1bsf;
        IAwemeHotsoonService iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class);
        if (iAwemeHotsoonService != null) {
            iAwemeHotsoonService.LJIIIIZZ();
        }
        this.LIZIZ = "IFeedListType.RECOMMEND";
        this.LIZJ = null;
        for (C1BSI c1bsi : LJIIJJI()) {
            if ((c1bsi instanceof C1BSF) && (c1bsf = (C1BSF) c1bsi) != null) {
                c1bsf.onClear();
            }
        }
        LJIIJJI().clear();
    }

    public BootLandingServiceImpl() {
        List<Class<? extends C1BSI>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(NearbyBootLandingInterceptor.class, C1BRH.LIZIZ.LIZIZ());
        LegouExperimentServiceDefault.LJIJJ().LJIILJJIL();
        LandingStrategyProvider.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_main_landing_boot_interceptor_LandingStrategyProvider = MonsterSingleTon.com_ss_android_ugc_aweme_main_landing_boot_interceptor_LandingStrategyProvider(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_main_landing_boot_interceptor_LandingStrategyProvider, "ServiceManager.get().getServices(T::class.java)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_main_landing_boot_interceptor_LandingStrategyProvider, 10));
        Iterator it = setCom_ss_android_ugc_aweme_main_landing_boot_interceptor_LandingStrategyProvider.iterator();
        while (it.hasNext()) {
            arrayList.add(((LandingStrategyProvider) it.next()).LIZ());
        }
        listMutableListOf.addAll(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.filterNotNull(arrayList), new Comparator() { // from class: X.02Cg
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(((Class) t2).getName(), ((Class) t3).getName());
            }
        }));
        this.LJIIIZ = listMutableListOf;
        this.LJIIJ = CollectionsKt__CollectionsKt.mutableListOf(C1BRF.class);
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 344));
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final boolean LIZ() {
        String str;
        Object next;
        String strLIZ;
        List<C1BSI> listLJIIJJI = LJIIJJI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIIJJI) {
            C1BSI c1bsi = (C1BSI) obj;
            if (!(c1bsi instanceof C1BSF) || ((C1BSF) c1bsi).LIZIZ() != SplashAdAvoidType.ShowSplashAd) {
                arrayList.add(obj);
            }
        }
        if (!GeneralBootLandingExperiment.LIZIZ()) {
            Iterator it = arrayList.iterator();
            str = "IFeedListType.RECOMMEND";
            while (it.hasNext()) {
                String strLIZ2 = ((C1BSI) it.next()).LIZ(this, null);
                if (strLIZ2 != null) {
                    str = strLIZ2;
                }
            }
        } else {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Keva keva = C1DEQ.LIZ;
            Intrinsics.checkNotNull(curUserId);
            str = "IFeedListType.RECOMMEND";
            for (C1DEZ c1dez : C1DEQ.LIZ(curUserId)) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((C1BSI) next).LJII().getType(), c1dez.LJ())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1BSI c1bsi2 = (C1BSI) next;
                if (c1bsi2 != null && (strLIZ = c1bsi2.LIZ(this, c1dez)) != null) {
                    str = strLIZ;
                }
            }
        }
        if (Intrinsics.areEqual(str, "RECOMMEND") || Intrinsics.areEqual(str, "IFeedListType.RECOMMEND") || Intrinsics.areEqual(str, "homepage_hot") || Intrinsics.areEqual(str, "homepage_hot_container")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final List<C1BSI> LJ() throws IllegalAccessException, InstantiationException {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            C1BSI c1bsi = (C1BSI) cls.newInstance();
            String[] strArr = LandingStrategyTypeDisableSetting.LIZ;
            if (LandingStrategyTypeDisableSetting.LIZ(c1bsi.LJII().getType())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disable interceptor type: ");
                sb.append(c1bsi.LJII().getType());
                C1BSE.LIZ("BootLandingServiceImpl", StringBuilderCache.release(sb));
            } else {
                Object objNewInstance = cls.newInstance();
                Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
                arrayList.add(objNewInstance);
            }
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null || curUserId.length() == 0) {
            C1BSE.LIZ("BootLandingServiceImpl", "getFinalLandingInterceptors uid is null or empty");
        }
        if (GeneralBootLandingExperiment.LIZIZ()) {
            ServiceManager.get();
            Set<C1BSI> setCom_ss_android_ugc_aweme_homepage_land_interceptor_BaseGeneralLandingStrategyInterceptor = MonsterSingleTon.com_ss_android_ugc_aweme_homepage_land_interceptor_BaseGeneralLandingStrategyInterceptor(false);
            Intrinsics.checkNotNull(setCom_ss_android_ugc_aweme_homepage_land_interceptor_BaseGeneralLandingStrategyInterceptor);
            for (C1BSI c1bsi2 : setCom_ss_android_ugc_aweme_homepage_land_interceptor_BaseGeneralLandingStrategyInterceptor) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("newGeneralLandingInterceptor interceptor type: ");
                sb2.append(c1bsi2.LJII().getType());
                C1BSE.LIZ("BootLandingServiceImpl", StringBuilderCache.release(sb2));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_homepage_land_interceptor_BaseGeneralLandingStrategyInterceptor) {
                String[] strArr2 = LandingStrategyTypeDisableSetting.LIZ;
                if (!LandingStrategyTypeDisableSetting.LIZ(((C1BSI) obj).LJII().getType())) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                BaseGeneralLandingStrategyInterceptor baseGeneralLandingStrategyInterceptor = (BaseGeneralLandingStrategyInterceptor) it2.next();
                Intrinsics.checkNotNull(baseGeneralLandingStrategyInterceptor);
                arrayList3.add(new C1DET(baseGeneralLandingStrategyInterceptor));
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final void LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ObserveManager observeManager = C2209211BRs.LIZ(activity).e.LIZ;
        observeManager.LJ("page_root", this.LJFF);
        observeManager.LJ("page_feed", this.LJI);
        observeManager.LJ("HOME", this.LJII);
        observeManager.LJ("FAMILIAR", this.LJIIIIZZ);
        ((ArrayList) this.LJ).clear();
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService
    public final void LJIIIIZZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LJIIJJI().isEmpty()) {
            LJIIJJI().addAll(LJ());
        }
        if (GeneralBootLandingExperiment.LIZIZ()) {
            if (C192267103q.LIZIZ.compareAndSet(false, true)) {
                AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1DER
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final String getListenerTag() {
                        return "GeneralBootLandingManager";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final void onAccountResult(int i, boolean z, int i2, User user) {
                        String uid;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAccountResult, type: ");
                        sb.append(i);
                        sb.append(", success: ");
                        sb.append(z);
                        sb.append(", loginReasonType: ");
                        sb.append(i2);
                        C1BSE.LIZ("GeneralBootLandingManager", StringBuilderCache.release(sb));
                        Keva keva = C1DEQ.LIZ;
                        if (user == null || (uid = user.getUid()) == null) {
                            uid = "0";
                        }
                        C1DEQ.LIZ.storeInt("current_landing_count", 0);
                        C1DEQ.LIZJ(uid, new C1DEP(null, null, null, null, null, null));
                    }
                });
            }
            GeneralBootLandingPitayaManager.LIZ();
        }
        ObserveManager observeManager = C2209211BRs.LIZ(activity).e.LIZ;
        observeManager.LJ("page_root", this.LJFF);
        observeManager.LJ("page_feed", this.LJI);
        observeManager.LJ("HOME", this.LJII);
        observeManager.LJ("FAMILIAR", this.LJIIIIZZ);
        observeManager.LIZJ(activity, this.LJFF, "page_root");
        observeManager.LIZJ(activity, this.LJI, "page_feed");
        observeManager.LIZJ(activity, this.LJII, "HOME");
        observeManager.LIZJ(activity, this.LJIIIIZZ, "FAMILIAR");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00dd A[PHI: r4
      0x00dd: PHI (r4v6 java.lang.String) = (r4v1 java.lang.String), (r4v8 java.lang.String) binds: [B:46:0x00bb, B:51:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILIIL(boolean r21) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.landing.boot.BootLandingServiceImpl.LJIILIIL(boolean):java.lang.String");
    }

    public final void LJIIL(String parentName, int i, C1759360vm7 currentNode) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(currentNode, "currentNode");
        C1759380vm9 c1759380vm9 = this.LIZLLL;
        C1759360vm7 c1759360vm7 = c1759380vm9.LIZ.get(Integer.valueOf(i - 1));
        if (c1759360vm7 != null && Intrinsics.areEqual(c1759360vm7.LIZ, parentName)) {
            c1759380vm9.LIZ.put(Integer.valueOf(i), currentNode);
            while (true) {
                i++;
                if (i >= 5) {
                    break;
                } else {
                    c1759380vm9.LIZ.remove(Integer.valueOf(i));
                }
            }
            Iterator it = ((ArrayList) this.LJ).iterator();
            while (it.hasNext()) {
                ((InterfaceC2256681DEh) it.next()).onChanged();
            }
        }
    }
}
