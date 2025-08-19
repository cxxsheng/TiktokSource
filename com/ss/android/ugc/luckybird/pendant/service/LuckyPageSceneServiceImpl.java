package com.ss.android.ugc.luckybird.pendant.service;

import X.AbstractC21647719h2;
import X.AnonymousClass1463;
import X.C0ITQ;
import X.C1137170faa;
import X.C1137450fb2;
import X.C1137620fbJ;
import X.C1137640fbL;
import X.C1BN0;
import X.C565630M0g;
import X.C790710UtG;
import X.InterfaceC1137250fai;
import X.InterfaceC1137580fbF;
import X.InterfaceC1181330gjo;
import X.InterfaceC1234520i7b;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckybird.atomicservice.ILuckyAtomicService;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class LuckyPageSceneServiceImpl implements InterfaceC1137250fai {
    public static C790710UtG LIZJ;
    public static C790710UtG LIZLLL;
    public static Disposable LJ;
    public static volatile boolean LJFF;
    public static final LuckyPageSceneServiceImpl LIZ = new LuckyPageSceneServiceImpl();
    public static final CopyOnWriteArrayList<InterfaceC1137580fbF> LIZIZ = new CopyOnWriteArrayList<>();
    public static final C1137620fbJ LJI = new InterfaceC1234520i7b() { // from class: X.0fbJ
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1tab change ");
            sb.append(tabId);
            sb.append(", otherTabChangeInfo:");
            sb.append(otherTabChangeInfo.LIZ);
            C1137170faa.LIZ(3, "LuckyPageSceneServiceImpl", StringBuilderCache.release(sb));
            Boolean value = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().getValue();
            if (!Intrinsics.areEqual(value, Boolean.TRUE)) {
                LuckyPageSceneServiceImpl luckyPageSceneServiceImpl = LuckyPageSceneServiceImpl.LIZ;
                Activity mainActivity = ActivityStack.getMainActivity();
                luckyPageSceneServiceImpl.getClass();
                LuckyPageSceneServiceImpl.LJIIJJI(mainActivity, tabId);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tab onChange bad case trigger taskPageVisible: ");
            sb2.append(value);
            C1137170faa.LIZ(6, "LuckyPageSceneServiceImpl", StringBuilderCache.release(sb2));
        }
    };
    public static final C1137640fbL LJII = C1137640fbL.a;

    @Override // X.InterfaceC1137250fai
    public final C790710UtG getCurrentScene() {
        return LIZJ;
    }

    @Override // com.bytedance.ug.sdk.luckybird.atomicservice.ILuckyAtomicService
    public final ILuckyAtomicService.ServiceName getName() {
        return ILuckyAtomicService.ServiceName.PAGE_SCENE;
    }

    public static void LJII() {
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            C1137620fbJ c1137620fbJ = LJI;
            mPFTabChangeAbility.bH0(c1137620fbJ);
            mPFTabChangeAbility.kf1(c1137620fbJ);
        } else {
            C1137170faa.LIZ(4, "LuckyPageSceneServiceImpl", "获取首页MPFTabChangeAbility is null ，首次正在构建中，需要 post delay 再监听");
            ThreadUtils.LIZJ(200L, new Runnable() { // from class: X.0fbN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
                    if (mPFTabChangeAbility2 != null) {
                        C1137620fbJ c1137620fbJ2 = LuckyPageSceneServiceImpl.LJI;
                        mPFTabChangeAbility2.bH0(c1137620fbJ2);
                        mPFTabChangeAbility2.kf1(c1137620fbJ2);
                    }
                }
            });
        }
    }

    public static void LJIIIIZZ() {
        Application application;
        if (LJFF) {
            return;
        }
        C1137170faa.LIZ(4, "LuckyPageSceneServiceImpl", "initPageScene first");
        LJFF = true;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0fbK
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (!(activity instanceof IMainActivity) && activity.findViewById(R.id.r57) != null) {
                        C1137170faa.LIZ(3, "LuckyPageSceneServiceImpl", "移除activity pendant view");
                        IncentivePendantPresenter.LIZ.getClass();
                        IncentivePendantPresenter.LJIILIIL(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(final Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (EzHomePage.getMPFTabChangeAbility(null) == null && (activity instanceof IMainActivity)) {
                        C1137170faa.LIZ(4, "LuckyPageSceneServiceImpl", "getMPFTabChangeAbility is null post delay 200ms");
                        ThreadUtils.LIZJ(200L, new Runnable() { // from class: X.0fbM
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("deal updatePageResume");
                                sb.append(activity);
                                C1137170faa.LIZ(4, "LuckyPageSceneServiceImpl", StringBuilderCache.release(sb));
                                LuckyPageSceneServiceImpl luckyPageSceneServiceImpl = LuckyPageSceneServiceImpl.LIZ;
                                Activity activity2 = activity;
                                luckyPageSceneServiceImpl.getClass();
                                LuckyPageSceneServiceImpl.LJIIJ(activity2);
                            }
                        });
                    } else {
                        LuckyPageSceneServiceImpl.LIZ.getClass();
                        LuckyPageSceneServiceImpl.LJIIJ(activity);
                    }
                }
            });
        }
        LJII();
        LJ = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(626), 148));
    }

    @Override // X.InterfaceC1137250fai
    public final void LJ(C1137450fb2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<InterfaceC1137580fbF> copyOnWriteArrayList = LIZIZ;
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
    }

    public static void LJIIIZ(String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshScene:");
        sb.append(str);
        C1137170faa.LIZ(4, "LuckyPageSceneServiceImpl", StringBuilderCache.release(sb));
        C790710UtG c790710UtG = LIZJ;
        if (c790710UtG == null || (str2 = c790710UtG.LIZ) == null) {
            str2 = "";
        }
        LJIIJJI(AppMonitor.INSTANCE.getCurrentActivity(), str2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static void LJIIJ(Activity activity) {
        String queryParameter;
        if (activity == null) {
            C1137170faa.LIZ(4, "LuckyPageSceneServiceImpl", "activity is null");
            return;
        }
        if (activity instanceof AnonymousClass1463) {
            AbstractC21647719h2.w.getClass();
            LJIIJJI(activity, C565630M0g.LIZ((FragmentActivity) activity).getCurrentPagerName());
            C0ITQ.LIZ(new ALambdaS856S0100000_25(activity, 444), false);
            return;
        }
        if (activity instanceof IMainActivity) {
            if (Intrinsics.areEqual(GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().getValue(), Boolean.TRUE)) {
                LJIIJJI(activity, "task_page_scene");
            } else {
                AbstractC21647719h2.w.getClass();
                LJIIJJI(activity, C565630M0g.LIZ((FragmentActivity) activity).getCurrentPagerName());
                C0ITQ.LIZ(new ALambdaS856S0100000_25(activity, 444), false);
            }
            LJII();
            return;
        }
        if (activity instanceof InterfaceC1181330gjo) {
            String strN = ISearchService.Companion.LIZ(ISearchService.LIZ).n();
            if (strN != null) {
                switch (strN.hashCode()) {
                    case -80148248:
                        if (strN.equals("general")) {
                            strN = "search_general";
                            break;
                        }
                        break;
                    case 111178:
                        if (strN.equals("poi")) {
                            strN = "search_location";
                            break;
                        }
                        break;
                    case 3322092:
                        if (strN.equals("live")) {
                            strN = "search_live";
                            break;
                        }
                        break;
                    case 3599307:
                        if (strN.equals("user")) {
                            strN = "search_user";
                            break;
                        }
                        break;
                    case 98539350:
                        if (strN.equals("goods")) {
                            strN = "search_goods";
                            break;
                        }
                        break;
                    case 104263205:
                        if (strN.equals("music")) {
                            strN = "search_music";
                            break;
                        }
                        break;
                    case 112202875:
                        if (strN.equals(UGCMonitor.TYPE_VIDEO)) {
                            strN = "search_video";
                            break;
                        }
                        break;
                    case 697547724:
                        if (strN.equals("hashtag")) {
                            strN = "search_topic";
                            break;
                        }
                        break;
                }
            } else {
                strN = "";
            }
            LJIIJJI(activity, strN);
            return;
        }
        Uri data = activity.getIntent().getData();
        if (data == null || (queryParameter = data.getQueryParameter("_proxy_redef_id_")) == null || !StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "luckycat_task_page", false, 2, (Object) null)) {
            return;
        }
        LJIIJJI(activity, "task_page_scene");
    }

    public static void LJIIJJI(Activity activity, String scene) {
        C790710UtG c790710UtG;
        String str;
        CopyOnWriteArrayList<InterfaceC1137580fbF> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LJFF) {
            C1137170faa.LIZ(4, "LuckyPageSceneServiceImpl", "1page scene has not init");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" pre updateScene ");
        sb.append(scene);
        sb.append(", activity:");
        sb.append(activity);
        C1137170faa.LIZ(3, "LuckyPageSceneServiceImpl", StringBuilderCache.release(sb));
        String strLJI = LJI(activity, scene);
        if (strLJI.length() == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("scene ");
            sb2.append(scene);
            sb2.append(", newScene");
            sb2.append(strLJI);
            sb2.append(" is null");
            C1137170faa.LIZ(4, "LuckyPageSceneServiceImpl", StringBuilderCache.release(sb2));
            return;
        }
        C790710UtG c790710UtG2 = LIZJ;
        String str2 = null;
        if (c790710UtG2 == null) {
            LIZLLL = new C790710UtG(strLJI, null);
            LIZJ = new C790710UtG(strLJI, new WeakReference(activity));
        } else {
            if (!Intrinsics.areEqual(c790710UtG2.LIZ, strLJI) && (c790710UtG = LIZLLL) != null) {
                C790710UtG c790710UtG3 = LIZJ;
                if (c790710UtG3 == null || (str = c790710UtG3.LIZ) == null) {
                    str = "";
                }
                c790710UtG.LIZ = str;
            }
            C790710UtG c790710UtG4 = LIZJ;
            if (c790710UtG4 != null) {
                c790710UtG4.LIZ = strLJI;
            }
            C790710UtG c790710UtG5 = LIZJ;
            if (c790710UtG5 != null) {
                c790710UtG5.LIZIZ = new WeakReference<>(activity);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("lastScene: ");
        C790710UtG c790710UtG6 = LIZLLL;
        if (c790710UtG6 != null) {
            str2 = c790710UtG6.LIZ;
        }
        sb3.append(str2);
        sb3.append(", updateScene ");
        sb3.append(strLJI);
        sb3.append(", activity:");
        sb3.append(activity);
        C1137170faa.LIZ(3, "LuckyPageSceneServiceImpl", StringBuilderCache.release(sb3));
        C790710UtG c790710UtG7 = LIZJ;
        if (c790710UtG7 != null && (copyOnWriteArrayList = LIZIZ) != null) {
            Iterator<InterfaceC1137580fbF> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1137580fbF next = it.next();
                if (next != null) {
                    next.LIZ(c790710UtG7);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJI(android.app.Activity r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl.LJI(android.app.Activity, java.lang.String):java.lang.String");
    }
}
