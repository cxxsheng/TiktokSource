package com.ss.android.ugc.aweme.search.visualsearch;

import X.C0GYV;
import X.C0YR2;
import X.C0Z8X;
import X.C0ZH1;
import X.C1059880dZv;
import X.C1168140gOX;
import X.C1178580gfN;
import X.C1179030gg6;
import X.C1185570gqe;
import X.C1185610gqi;
import X.C1186070grS;
import X.C1190220gy9;
import X.C1190230gyA;
import X.C1190240gyB;
import X.C1190250gyC;
import X.C1190960gzL;
import X.C1194790h5W;
import X.C1194840h5b;
import X.C1195140h65;
import X.C1218180hhF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1E8I;
import X.C1IUN;
import X.C387301Vs;
import X.C837900WnB;
import X.C878160YQh;
import X.C886210Yiu;
import X.C891240Yr1;
import X.C959680ayJ;
import X.C963840b51;
import X.InterfaceC1168150gOY;
import X.InterfaceC1178870gfq;
import X.InterfaceC1180920gj9;
import X.InterfaceC1190660gyr;
import Y.AContinuationS674S0100000_26;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.helper.mermory.activity.SearchActivityInfoMonitorSettings;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.VSearchRequestOptForImg;
import com.ss.android.ugc.aweme.search.abtest.experiment.VSearchRequestOptForImgDefaultRate;
import com.ss.android.ugc.aweme.search.abtest.experiment.VSearchRequestOptForImgStrategy;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.mob.visualsearch.SearchVisionPageExitMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextBlackList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextEnable;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageConfig;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchActivityRecreate;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchRouteOpt;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.network.api.VisualSearchApi;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.settings.SearchMemoryMonitorSettings;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualSearchActivity extends AmeSSActivity implements C1E8I, InterfaceC1168150gOY, InterfaceC1178870gfq, C0ZH1 {
    public static final /* synthetic */ int h = 0;
    public VisualSearchViewModel a;
    public VisualSearchResultViewModel b;
    public VisualSearchParams c;
    public boolean d;
    public final C1185610gqi e;
    public final C1186070grS f;
    public final Lazy g;

    @Override // X.C1E8I
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        C1186070grS c1186070grS = this.f;
    }

    public final VisualSearchResultMainFragment Z3() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("visual_search_result_fragment_tag");
        if (fragmentFindFragmentByTag instanceof VisualSearchResultMainFragment) {
            return (VisualSearchResultMainFragment) fragmentFindFragmentByTag;
        }
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        VisualSearchResultMainFragment visualSearchResultMainFragment;
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("visual_search_result_fragment_tag");
        if ((fragmentFindFragmentByTag instanceof VisualSearchResultMainFragment) && (visualSearchResultMainFragment = (VisualSearchResultMainFragment) fragmentFindFragmentByTag) != null && visualSearchResultMainFragment.IV()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    public final void X3() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("visual_search_history_fragment_tag");
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new C1059880dZv();
        }
        fragmentFindFragmentByTag.setUserVisibleHint(true);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id._4w2_res_0x7f0ac849, fragmentFindFragmentByTag, "visual_search_history_fragment_tag");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void Y3() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("visual_search_result_fragment_tag");
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new VisualSearchResultMainFragment();
        }
        fragmentFindFragmentByTag.setUserVisibleHint(true);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id._4w2_res_0x7f0ac849, fragmentFindFragmentByTag, "visual_search_result_fragment_tag");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        C878160YQh.LIZ.getClass();
        C878160YQh.LJJIJ(this);
        C1178580gfN.LIZ.LIZJ(hashCode());
        C0YR2.LJFF(hashCode());
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZ(hashCode());
        C1186070grS c1186070grS = this.f;
        if (c1186070grS != null) {
            c1186070grS.LIZIZ(this);
        }
        if (VisualSearchRouteOpt.LIZJ) {
            C1190250gyC.LIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        C1185610gqi c1185610gqi = this.e;
        if (c1185610gqi != null && c1185610gqi.LIZ != null) {
            c1185610gqi.LIZIZ.postDelayed(c1185610gqi.LIZLLL, 5000L);
        }
    }

    public VisualSearchActivity() {
        C1185610gqi c1185610gqi;
        if (SearchMemoryMonitorSettings.LIZ()) {
            c1185610gqi = new C1185610gqi();
        } else {
            c1185610gqi = null;
        }
        this.e = c1185610gqi;
        this.f = ((Boolean) SearchActivityInfoMonitorSettings.LIZ.getValue()).booleanValue() ? new C1186070grS() : null;
        this.g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS884S0100000_53(this, 61));
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(905));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        C1185610gqi c1185610gqi = this.e;
        if (c1185610gqi != null) {
            QmiHandler.removeCallbacks2(c1185610gqi.LIZIZ, c1185610gqi.LIZLLL);
            c1185610gqi.LJ = false;
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis1.VisualSearchActivity", "com_ss_android_ugc_aweme_search_visualsearch_VisualSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.vis1.VisualSearchActivity", "com_ss_android_ugc_aweme_search_visualsearch_VisualSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void c4() {
        long jCurrentTimeMillis;
        C963840b51 c963840b51;
        AmeBaseFragment ameBaseFragment;
        int iIntValue;
        String enterFrom;
        String enterFromSecond;
        String searchFrom;
        String str;
        String value;
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        VisualSearchViewModel visualSearchViewModel = this.a;
        if (visualSearchViewModel != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - visualSearchViewModel.k;
        } else {
            jCurrentTimeMillis = 0;
        }
        String searchSessionId = C1IUN.LIZJ.getSearchSessionId();
        VisualSearchResultViewModel visualSearchResultViewModel = this.b;
        if (visualSearchResultViewModel != null) {
            c963840b51 = visualSearchResultViewModel.h;
        } else {
            c963840b51 = null;
        }
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        loop0: while (true) {
            ameBaseFragment = null;
            while (true) {
                iIntValue = 0;
                if (!it.hasNext()) {
                    break loop0;
                }
                Fragment fragment = (Fragment) it.next();
                if (fragment instanceof VisualSearchResultMainFragment) {
                    VisualSearchResultMainFragment visualSearchResultMainFragment = (VisualSearchResultMainFragment) fragment;
                    VisualSearchResultViewModel visualSearchResultViewModel2 = visualSearchResultMainFragment.I;
                    if (visualSearchResultViewModel2 != null && (mutableLiveData2 = visualSearchResultViewModel2.e) != null && (value2 = mutableLiveData2.getValue()) != null) {
                        iIntValue = value2.intValue();
                    }
                    if (((ArrayList) visualSearchResultMainFragment.G).size() > iIntValue) {
                        ameBaseFragment = ((C1195140h65) ((ArrayList) visualSearchResultMainFragment.G).get(iIntValue)).LIZ;
                    }
                }
            }
        }
        if (c963840b51 == null) {
            iIntValue = 1;
        } else if (Intrinsics.areEqual(c963840b51.LIZIZ, Boolean.TRUE)) {
            iIntValue = 2;
        }
        SearchVisionPageExitMobEvent searchVisionPageExitMobEvent = new SearchVisionPageExitMobEvent();
        VisualSearchParams visualSearchParams = this.c;
        if (visualSearchParams != null) {
            enterFrom = visualSearchParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchVisionPageExitMobEvent.LJJIJIIJI(enterFrom);
        VisualSearchParams visualSearchParams2 = this.c;
        if (visualSearchParams2 != null) {
            enterFromSecond = visualSearchParams2.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchVisionPageExitMobEvent.LJJJLL(enterFromSecond);
        VisualSearchParams visualSearchParams3 = this.c;
        if (visualSearchParams3 != null) {
            searchFrom = visualSearchParams3.getSearchFrom();
        } else {
            searchFrom = null;
        }
        searchVisionPageExitMobEvent.LJJJLZIJ(searchFrom);
        searchVisionPageExitMobEvent.LJJJLIIL(jCurrentTimeMillis);
        searchVisionPageExitMobEvent.LJJI("search_session_id", searchSessionId);
        if (c963840b51 != null) {
            str = c963840b51.LIZ;
        } else {
            str = null;
        }
        searchVisionPageExitMobEvent.LJJLL(str);
        searchVisionPageExitMobEvent.LJJI("exit_type", String.valueOf(iIntValue));
        VisualSearchResultViewModel visualSearchResultViewModel3 = this.b;
        if (visualSearchResultViewModel3 != null && (mutableLiveData = visualSearchResultViewModel3.d) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        searchVisionPageExitMobEvent.LJJI("raw_pic", value);
        searchVisionPageExitMobEvent.LJJIII(ameBaseFragment, "c0.d0");
        searchVisionPageExitMobEvent.post();
        VisualSearchResultViewModel visualSearchResultViewModel4 = this.b;
        if (visualSearchResultViewModel4 != null) {
            visualSearchResultViewModel4.h = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String species;
        ScanHistory scanData;
        List<ScanResultCrop> crops;
        ScanResultCrop scanResultCrop;
        if (this.d) {
            c4();
            this.d = false;
            a4();
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("visual_search_result_fragment_tag");
            if (fragmentFindFragmentByTag != null) {
                if (!AvOutsideServiceImpl.LIZ().abTestService().abScanQuestionEnable()) {
                    fragmentFindFragmentByTag.setUserVisibleHint(false);
                    FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
                X3();
                return;
            }
            return;
        }
        Intent intent = new Intent();
        VisualSearchParams visualSearchParams = this.c;
        String searchFrom = null;
        if (visualSearchParams != null && (scanData = visualSearchParams.getScanData()) != null && (crops = scanData.getCrops()) != null && (scanResultCrop = (ScanResultCrop) CollectionsKt___CollectionsKt.firstOrNull((List) crops)) != null) {
            species = scanResultCrop.getSpecies();
        } else {
            species = null;
        }
        intent.putExtra("reality_type", species);
        setResult(-1, intent);
        super.finish();
        VisualSearchParams visualSearchParams2 = this.c;
        if (visualSearchParams2 != null) {
            searchFrom = visualSearchParams2.getSearchFrom();
        }
        if (!Intrinsics.areEqual(searchFrom, "history_pic")) {
            c4();
        }
        overridePendingTransition(0, 0);
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZ(hashCode());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:64|110|65|(1:67)(1:69)|68|(2:114|72)|75|(1:77)(1:79)|78|108|80|(1:82)(1:83)|(2:116|84)|89|112|90|(1:92)(1:94)|93|97|(1:99)(1:106)|100|(1:102)|103|(1:105)) */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0215, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0216, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.s.a.u.aw.sea.vis1.ut.vis4", "gboosaf1", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r5 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020a A[Catch: all -> 0x0215, TryCatch #2 {all -> 0x0215, blocks: (B:90:0x0204, B:92:0x020a, B:93:0x020e), top: B:112:0x0204 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a4() {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity.a4():void");
    }

    public final void init() throws Throwable {
        String enterFrom;
        String enterFromSecond;
        String groupId;
        String enterFromSecond2;
        VisualSearchViewModel visualSearchViewModel;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        VisualSearchResultViewModel visualSearchResultViewModel;
        Bitmap bitmap;
        Bitmap value2;
        MutableLiveData<Bitmap> mutableLiveData;
        MutableLiveData<Bitmap> mutableLiveData2;
        String searchFrom;
        MutableLiveData<Bitmap> mutableLiveData3;
        Bitmap value3;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        VisualSearchParams value4;
        VisualSearchResultViewModel visualSearchResultViewModel2;
        Bitmap bitmap2;
        this.a = C1194790h5W.LIZ(this);
        this.b = C837900WnB.LIZ(this);
        a4();
        String pageType = null;
        if (((C959680ayJ) VSearchRequestOptForImg.LIZIZ.getValue()).LIZ()) {
            C1190230gyA.LIZ();
            VisualSearchViewModel visualSearchViewModel2 = this.a;
            if (visualSearchViewModel2 != null && (nextLiveDataAl12 = visualSearchViewModel2.al1()) != null && (value4 = nextLiveDataAl12.getValue()) != null && (visualSearchResultViewModel2 = this.b) != null) {
                VisualSearchViewModel visualSearchViewModel3 = this.a;
                if (visualSearchViewModel3 != null) {
                    bitmap2 = visualSearchViewModel3.e;
                } else {
                    bitmap2 = null;
                }
                visualSearchResultViewModel2.nl1(bitmap2, value4);
            }
            VisualSearchResultViewModel visualSearchResultViewModel3 = this.b;
            if (visualSearchResultViewModel3 != null && (mutableLiveData3 = visualSearchResultViewModel3.b) != null && (value3 = mutableLiveData3.getValue()) != null) {
                HashMap<Integer, C1190220gy9> map = C1190230gyA.LIZ;
                C1190220gy9 c1190220gy9 = new C1190220gy9(0, 3);
                c1190220gy9.LIZ(value3);
                map.put(1, c1190220gy9);
                C1190220gy9 c1190220gy92 = new C1190220gy9(((Number) VSearchRequestOptForImgDefaultRate.LIZ.getValue()).intValue(), 1);
                c1190220gy92.LIZ(value3);
                map.put(0, c1190220gy92);
                Lazy lazy = VSearchRequestOptForImgStrategy.LIZIZ;
                if (!((List) lazy.getValue()).isEmpty()) {
                    int i = 0;
                    for (C0GYV c0gyv : (List) lazy.getValue()) {
                        int i2 = i + 1;
                        if (i > 2) {
                            break;
                        }
                        HashMap<Integer, C1190220gy9> map2 = C1190230gyA.LIZ;
                        Integer numValueOf = Integer.valueOf(c0gyv.LIZJ());
                        C1190220gy9 c1190220gy93 = new C1190220gy9(c0gyv.LIZIZ());
                        c1190220gy93.LIZ(value3);
                        map2.put(numValueOf, c1190220gy93);
                        i = i2;
                    }
                }
            }
        }
        VisualSearchViewModel visualSearchViewModel4 = this.a;
        if (visualSearchViewModel4 != null) {
            String[] strArrLIZ = ((C387301Vs) VisionCircleSearchPageConfig.LIZIZ.getValue()).LIZ();
            VisualSearchParams visualSearchParams = this.c;
            if (visualSearchParams != null) {
                searchFrom = visualSearchParams.getSearchFrom();
            } else {
                searchFrom = null;
            }
            visualSearchViewModel4.l = ArraysKt___ArraysKt.contains(strArrLIZ, searchFrom);
        }
        VisualSearchViewModel visualSearchViewModel5 = this.a;
        if (visualSearchViewModel5 != null && visualSearchViewModel5.l && VSearchResultTextEnable.LIZ()) {
            String[] strArr = VSearchResultTextBlackList.LIZ;
            VisualSearchParams visualSearchParams2 = this.c;
            if (visualSearchParams2 != null) {
                enterFromSecond2 = visualSearchParams2.getEnterFromSecond();
            } else {
                enterFromSecond2 = null;
            }
            if (VSearchResultTextBlackList.LIZ(enterFromSecond2)) {
                VisualSearchResultViewModel visualSearchResultViewModel4 = this.b;
                if ((visualSearchResultViewModel4 == null || (mutableLiveData2 = visualSearchResultViewModel4.b) == null || mutableLiveData2.getValue() == null) && (visualSearchViewModel = this.a) != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null && (visualSearchResultViewModel = this.b) != null) {
                    VisualSearchViewModel visualSearchViewModel6 = this.a;
                    if (visualSearchViewModel6 != null) {
                        bitmap = visualSearchViewModel6.e;
                    } else {
                        bitmap = null;
                    }
                    visualSearchResultViewModel.nl1(bitmap, value);
                }
                VisualSearchViewModel visualSearchViewModel7 = this.a;
                if (visualSearchViewModel7 != null) {
                    VisualSearchResultViewModel visualSearchResultViewModel5 = this.b;
                    if (visualSearchResultViewModel5 != null && (mutableLiveData = visualSearchResultViewModel5.b) != null) {
                        value2 = mutableLiveData.getValue();
                    } else {
                        value2 = null;
                    }
                    ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 633);
                    if (value2 != null) {
                        C1194840h5b c1194840h5b = new C1194840h5b();
                        c1194840h5b.LJJJJLL(new TypedByteArray("image/jpeg", C1218180hhF.LIZJ(((Number) VSearchRequestOptForImgDefaultRate.LIZ.getValue()).intValue(), value2), "image"));
                        visualSearchViewModel7.f.getValue().getClass();
                        Object value5 = VisualSearchApi.LIZLLL.getValue();
                        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                        ((VisualSearchApi.RealApi) value5).fetchVisionOverlay(c1194840h5b.LJJJJI()).continueWithTask(new AContinuationS674S0100000_26(aLambdaS910S0100000_26, 15), Task.UI_THREAD_EXECUTOR);
                    }
                }
            }
        }
        C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.Companion.newBuilder();
        VisualSearchParams visualSearchParams3 = this.c;
        if (visualSearchParams3 != null) {
            enterFrom = visualSearchParams3.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c1179030gg6NewBuilder.LIZIZ = enterFrom;
        VisualSearchParams visualSearchParams4 = this.c;
        if (visualSearchParams4 != null) {
            enterFromSecond = visualSearchParams4.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        c1179030gg6NewBuilder.LIZ = enterFromSecond;
        VisualSearchParams visualSearchParams5 = this.c;
        if (visualSearchParams5 != null) {
            groupId = visualSearchParams5.getGroupId();
        } else {
            groupId = null;
        }
        c1179030gg6NewBuilder.LJ = groupId;
        SearchEnterParam searchEnterParamLJ = c1179030gg6NewBuilder.LJ();
        C1168140gOX.LJIJI(this).cl1(this, searchEnterParamLJ);
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZJ(hashCode(), searchEnterParamLJ);
        VisualSearchParams visualSearchParams6 = this.c;
        if (visualSearchParams6 != null) {
            pageType = visualSearchParams6.getPageType();
        }
        if (Intrinsics.areEqual(pageType, "history")) {
            X3();
        } else if (Intrinsics.areEqual(pageType, "result")) {
            Y3();
        } else {
            Y3();
        }
    }

    @Override // X.InterfaceC1178870gfq
    public final InterfaceC1190660gyr df(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        VisualSearchResultMainFragment visualSearchResultMainFragmentZ3 = Z3();
        if (visualSearchResultMainFragmentZ3 != null) {
            return visualSearchResultMainFragmentZ3.df(id);
        }
        return null;
    }

    @Override // X.C0ZH1
    public final C891240Yr1 eS(String identification) {
        Intrinsics.checkNotNullParameter(identification, "identification");
        VisualSearchResultMainFragment visualSearchResultMainFragmentZ3 = Z3();
        if (visualSearchResultMainFragmentZ3 != null) {
            return visualSearchResultMainFragmentZ3.eS(identification);
        }
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarBgColor(int i) {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!C0Z8X.LIZ(this));
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context newBase) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ((InterfaceC1180920gj9) this.g.getValue()).LIZJ(newBase);
        super.attachBaseContext(((InterfaceC1180920gj9) this.g.getValue()).LIZIZ(newBase));
        ((InterfaceC1180920gj9) this.g.getValue()).LIZ(newBase);
        SceneContextTracker.pop(zPush);
    }

    public final void d4(VisualSearchParams visualSearchParams) {
        long jCurrentTimeMillis;
        Long clickSearchAt;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchViewModel visualSearchViewModel = this.a;
        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null) {
            nextLiveDataAl1.setValue(visualSearchParams);
        }
        VisualSearchViewModel visualSearchViewModel2 = this.a;
        if (visualSearchViewModel2 != null) {
            if (visualSearchParams != null && (clickSearchAt = visualSearchParams.getClickSearchAt()) != null && clickSearchAt.longValue() > 0) {
                jCurrentTimeMillis = clickSearchAt.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            visualSearchViewModel2.k = jCurrentTimeMillis;
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(1);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && ("VisualSearchActivity".equals("LivePlayActivity") || "VisualSearchActivity".equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = 1;
        }
        super.setRequestedOrientation(1);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String name = VisualSearchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (((Boolean) VisualSearchActivityRecreate.LIZ.getValue()).booleanValue()) {
            bundle = null;
        }
        getWindow().setSoftInputMode(50);
        super.onCreate(bundle);
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZJ(hashCode(), null);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        C1185570gqe.LIZ(intent);
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2ec7);
        C878160YQh.LIZ.getClass();
        C878160YQh.LJJIIJZLJL(this);
        C0YR2.LIZIZ.push(Integer.valueOf(hashCode()));
        init();
        C1185610gqi c1185610gqi = this.e;
        if (c1185610gqi != null) {
            c1185610gqi.LIZ(this);
        }
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(this);
        if (multiColumnViewModelLIZIZ != null) {
            multiColumnViewModelLIZIZ.fl1();
        }
        if (C1190240gyB.LIZ(this.a)) {
            getWindow().setSoftInputMode(18);
            getWindow().setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), 0);
        }
    }

    @Override // X.C0ZH1
    public final void Hu(String identification, C891240Yr1 savedState) {
        Intrinsics.checkNotNullParameter(identification, "identification");
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        VisualSearchResultMainFragment visualSearchResultMainFragmentZ3 = Z3();
        if (visualSearchResultMainFragmentZ3 != null) {
            visualSearchResultMainFragmentZ3.Hu(identification, savedState);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VisualSearchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
