package com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor;

import X.C1564560qhv;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C18MI;
import X.C18NE;
import X.C18NF;
import X.C18T0;
import X.C18T4;
import X.C18T7;
import X.C18T8;
import X.C18TJ;
import X.C21330518Su;
import X.C21330618Sv;
import X.C21330818Sx;
import X.C21331018Sz;
import X.C21335018Un;
import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockNotMainExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCheckDuplicateExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashDisableLogReport;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.InnerService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.setting.EnableWarmStartOpenSplashSetting;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.vivo.push.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAdInterceptorManager {
    public static final Map<String, C18T0> LIZ = new LinkedHashMap();
    public static boolean LIZIZ = true;
    public static final Disposable LIZJ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(7), 9));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InterceptStrategy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InterceptStrategy[] $VALUES;
        public static final InterceptStrategy CACHE;
        public static final InterceptStrategy CUSTOM;
        public static final InterceptStrategy ENTRY;
        public static final InterceptStrategy INSERT;
        public static final InterceptStrategy PICK;
        public static final InterceptStrategy PRELOAD;
        public static final InterceptStrategy PRE_PICK;
        public static final InterceptStrategy REQUEST;
        public static final InterceptStrategy REQUEST_RESULT;
        public static final InterceptStrategy STOCK;
        public C21330518Su cachedResultModel;

        public InterceptStrategy() {
            throw null;
        }

        public static EnumEntries<InterceptStrategy> getEntries() {
            return $ENTRIES;
        }

        public abstract List<C18T0> initInterceptors();

        public abstract void onIntercepted(C21330618Sv c21330618Sv, C21330518Su c21330518Su, boolean z);

        public static final class CACHE extends InterceptStrategy {
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C18T7());
                return arrayList;
            }

            public CACHE(String str, int i) {
                super(str, i, null);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(C21330618Sv interceptorContext, C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
                C18TJ.LJ(resultModel.LIZJ);
                SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name());
                sb.append(" intercept: ");
                sb.append(resultModel.LJ);
                splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
            }
        }

        public static final class PRELOAD extends InterceptStrategy {
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C21335018Un());
                return arrayList;
            }

            public PRELOAD(String str, int i) {
                super(str, i, null);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(C21330618Sv interceptorContext, C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
                SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name());
                sb.append(" intercept: ");
                sb.append(resultModel.LJ);
                splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
            }
        }

        public static final class REQUEST_RESULT extends InterceptStrategy {
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C18T0() { // from class: X.18T2
                    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
                    
                        if (r0.size() <= 0) goto L17;
                     */
                    @Override // X.C18T0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C21330518Su LIZ(X.C21330618Sv r5) {
                        /*
                            r4 = this;
                            java.lang.String r0 = "interceptorContext"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r5.LJ
                            if (r2 != 0) goto L14
                            X.18Su r3 = new X.18Su
                            java.lang.String r2 = "aweme parse except"
                            r1 = 505(0x1f9, float:7.08E-43)
                            r0 = 2
                            r3.<init>(r1, r0, r2)
                            return r3
                        L14:
                            java.lang.Class<com.ss.android.ugc.aweme.live.ILiveFilterTopLive> r1 = com.ss.android.ugc.aweme.live.ILiveFilterTopLive.class
                            r0 = 0
                            java.lang.Object r1 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r1, r0)
                            if (r1 == 0) goto L55
                            com.ss.android.ugc.aweme.live.ILiveFilterTopLive r1 = (com.ss.android.ugc.aweme.live.ILiveFilterTopLive) r1
                        L1f:
                            if (r1 == 0) goto L5a
                            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJLIIJ(r2)
                            if (r0 == 0) goto L43
                            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
                            if (r0 == 0) goto L33
                            boolean r0 = r0.isLiveAvailable()
                            if (r0 != 0) goto L43
                        L33:
                            java.lang.String r0 = "3"
                            r1.LIZIZ(r2, r0)
                        L38:
                            X.18Su r3 = new X.18Su
                            java.lang.String r2 = "直播不在线"
                            r1 = 506(0x1fa, float:7.09E-43)
                            r0 = 3
                            r3.<init>(r1, r0, r2)
                            return r3
                        L43:
                            java.util.ArrayList r0 = new java.util.ArrayList
                            r0.<init>()
                            r0.add(r2)
                            r1.LIZ(r0)
                            int r0 = r0.size()
                            if (r0 > 0) goto L5a
                            goto L38
                        L55:
                            com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp r1 = com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp.LIZLLL()
                            goto L1f
                        L5a:
                            X.18Su r0 = new X.18Su
                            r0.<init>()
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C18T2.LIZ(X.18Sv):X.18Su");
                    }
                });
                return arrayList;
            }

            public REQUEST_RESULT(String str, int i) {
                super(str, i, null);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(final C21330618Sv interceptorContext, final C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.18Sw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str = interceptorContext.LIZJ;
                        if (str != null) {
                            C18NF.LIZ(str, new C18MI(this.name(), resultModel.LIZIZ));
                        }
                        C18NE.LIZ(new C18MI(this.name(), resultModel.LIZIZ));
                    }
                });
                C21330818Sx.LIZIZ(null, resultModel.LIZJ, 0, null);
                SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name());
                sb.append(" intercept: ");
                sb.append(resultModel.LJ);
                splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
            }
        }

        public static InterceptStrategy[] values() {
            return (InterceptStrategy[]) $VALUES.clone();
        }

        public static final class CUSTOM extends InterceptStrategy {
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(((LinkedHashMap) SplashAdInterceptorManager.LIZ).values());
                return arrayList;
            }

            public CUSTOM(String str, int i) {
                super(str, i, null);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(C21330618Sv interceptorContext, C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
                C18NE.LIZ(new C18MI(name(), resultModel.LIZIZ));
                C18TJ.LJFF(resultModel.LIZLLL, true);
                SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name());
                sb.append(" intercept: ");
                sb.append(resultModel.LJ);
                splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
            }
        }

        public static final class ENTRY extends InterceptStrategy {
            public volatile boolean handledInMainThread;

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C21335018Un());
                arrayList.add(new C18T8());
                return arrayList;
            }

            public ENTRY(String str, int i) {
                super(str, i, null);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(C21330618Sv interceptorContext, C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
                if (!z) {
                    C18TJ.LJFF(resultModel.LIZLLL, true);
                    SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(name());
                    sb.append(" intercept: ");
                    sb.append(resultModel.LJ);
                    splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
                    this.handledInMainThread = false;
                }
                if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) && !this.handledInMainThread) {
                    C18NE.LIZ(new C18MI(name(), resultModel.LIZIZ));
                    this.handledInMainThread = true;
                }
            }
        }

        public static final class REQUEST extends InterceptStrategy {
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(((LinkedHashMap) SplashAdInterceptorManager.LIZ).values());
                arrayList.add(new C18T0() { // from class: X.18T3
                    @Override // X.C18T0
                    public final C21330518Su LIZ(C21330618Sv interceptorContext) {
                        Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                        if (((Boolean) SplashAdBlockNotMainExperiment.LIZ.getValue()).booleanValue() && interceptorContext.LIZIZ && ActivityStack.getMainActivity() != ActivityStack.getTopActivity()) {
                            return new C21330518Su(21002, 11, "shouldShowTopView no show 在其他activity");
                        }
                        if (!interceptorContext.LIZIZ) {
                            Activity mainActivity = ActivityStack.getMainActivity();
                            if (mainActivity != ActivityStack.getTopActivity()) {
                                return new C21330518Su(21002, 11, "shouldShowTopView no show 在其他activity");
                            }
                            if (!InnerService.LIZIZ.LIZ().LIZLLL) {
                                return new C21330518Su(21007, 18, "feedFragment热启动没有创建");
                            }
                            if (C1005890cAq.LIZ(mainActivity)) {
                                return new C21330518Su(1002, 11, "shouldShowTopView no show 没在feed下面");
                            }
                            if (GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible()) {
                                return new C21330518Su(21005, 17, "no show 激励活动页正在展示");
                            }
                        }
                        return new C21330518Su();
                    }
                });
                return arrayList;
            }

            public REQUEST(String str, int i) {
                super(str, i, null);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(C21330618Sv interceptorContext, C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
                C21330818Sx.LIZIZ(null, resultModel.LIZJ, 0, null);
                SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name());
                sb.append(" intercept: ");
                sb.append(resultModel.LJ);
                splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
            }
        }

        public static final class INSERT extends InterceptStrategy {
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(((LinkedHashMap) SplashAdInterceptorManager.LIZ).values());
                arrayList.add(new C18T4());
                arrayList.add(new C18T0() { // from class: X.18T5
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
                    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.Boolean] */
                    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
                    @Override // X.C18T0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C21330518Su LIZ(X.C21330618Sv r8) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "interceptorContext"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            androidx.fragment.app.Fragment r6 = r8.LIZLLL
                            r5 = 10010(0x271a, float:1.4027E-41)
                            r2 = 21004(0x520c, float:2.9433E-41)
                            if (r6 != 0) goto L15
                            X.18Su r1 = new X.18Su
                            java.lang.String r0 = "preCheck context null"
                            r1.<init>(r2, r5, r0)
                            return r1
                        L15:
                            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r8.LJ
                            if (r4 != 0) goto L24
                            X.18Su r3 = new X.18Su
                            java.lang.String r2 = "showOn aweme is null"
                            r1 = 500(0x1f4, float:7.0E-43)
                            r0 = 2
                            r3.<init>(r1, r0, r2)
                            return r3
                        L24:
                            boolean r0 = r4.isAd()
                            if (r0 != 0) goto L36
                            X.18Su r3 = new X.18Su
                            java.lang.String r2 = "showOn aweme not ad"
                            r1 = 20504(0x5018, float:2.8732E-41)
                            r0 = 10009(0x2719, float:1.4026E-41)
                            r3.<init>(r1, r0, r2)
                            return r3
                        L36:
                            com.ss.aweme.paas.CallScope r3 = new com.ss.aweme.paas.CallScope
                            r3.<init>()
                            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                            boolean r0 = r3.getHasMatched()
                            if (r0 != 0) goto L62
                            com.ss.aweme.paas.CallResult r1 = r3.getCallResult()
                            com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService r0 = com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl.LIZ()
                            boolean r0 = r0.isTaskTabPageVisible()
                            if (r0 == 0) goto L5e
                            X.18Su r3 = new X.18Su
                            java.lang.String r2 = "tryShowBrandTopView no show 激励活动页正在展示"
                            r1 = 21005(0x520d, float:2.9434E-41)
                            r0 = 10012(0x271c, float:1.403E-41)
                            r3.<init>(r1, r0, r2)
                            return r3
                        L5e:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            r1.value = r0
                        L62:
                            r3.getCallResult()
                            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCheckDuplicateExperiment.LIZJ
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 != 0) goto La9
                            com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService r0 = com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService.LJJIFFI()
                            java.util.List r3 = r0.LJIILLIIL(r6)
                            if (r3 != 0) goto Laf
                            X.18Su r1 = new X.18Su
                            java.lang.String r0 = "showOn BaseListFragmentPanel is null"
                            r1.<init>(r2, r5, r0)
                            return r1
                        L85:
                            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
                            r2.<init>()
                            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                            boolean r0 = r2.getHasMatched()
                            if (r0 != 0) goto L9b
                            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            r1.value = r0
                        L9b:
                            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
                            T r0 = r0.value
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 != 0) goto Lbc
                        La9:
                            X.18Su r0 = new X.18Su
                            r0.<init>()
                            return r0
                        Laf:
                            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
                            r1 = 1
                            if (r0 == 0) goto L85
                            boolean r0 = r0.isEnableFilterSameVideo()
                            if (r0 != r1) goto L85
                        Lbc:
                            java.util.Iterator r3 = r3.iterator()
                        Lc0:
                            boolean r0 = r3.hasNext()
                            if (r0 == 0) goto La9
                            java.lang.Object r2 = r3.next()
                            r0 = r2
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
                            if (r0 == r4) goto Ldd
                            java.lang.String r1 = r0.getAid()
                            java.lang.String r0 = r4.getAid()
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto Lc0
                        Ldd:
                            if (r2 == 0) goto La9
                            X.18Su r3 = new X.18Su
                            java.lang.String r2 = "showOn feed has same aweme"
                            r1 = 504(0x1f8, float:7.06E-43)
                            r0 = 12
                            r3.<init>(r1, r0, r2)
                            return r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C18T5.LIZ(X.18Sv):X.18Su");
                    }
                });
                return arrayList;
            }

            public INSERT(String str, int i) {
                super(str, i, null);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(C21330618Sv interceptorContext, C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
                C18NE.LIZ(new C18MI(name(), resultModel.LIZIZ));
                String str = interceptorContext.LIZJ;
                if (str != null) {
                    C18NF.LIZ(str, new C18MI(name(), resultModel.LIZIZ));
                }
                C18TJ.LJ(resultModel.LIZJ);
                int i = resultModel.LIZJ;
                if (!SplashDisableLogReport.LIZ() && C21330818Sx.LIZJ.length() != 0 && C21330818Sx.LIZIZ == 1) {
                    C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "show_failed", null, null, null, null, "top_view", 60));
                    c1570200qr1LIZ.LJIILIIL.LIZJ(C21330818Sx.LIZJ, "splash_id");
                    c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C21330818Sx.LIZIZ), "splash_ad_type");
                    c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C21330818Sx.LIZLLL), "splash_show_type");
                    c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i), "topview_show_fail_type");
                    c1570200qr1LIZ.LJIILIIL.LIZJ(Boolean.valueOf(C21330818Sx.LIZ), "is_cold_start");
                    c1570200qr1LIZ.LJIILIIL.LIZJ(0, "is_for_real_time");
                    c1570200qr1LIZ.LIZIZ();
                }
                SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name());
                sb.append(" intercept: ");
                sb.append(resultModel.LJ);
                splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
            }
        }

        public static final class PICK extends InterceptStrategy {
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(((LinkedHashMap) SplashAdInterceptorManager.LIZ).values());
                arrayList.add(new C18T4());
                arrayList.add(new C18T7());
                arrayList.add(new C18T0() { // from class: X.18T6
                    @Override // X.C18T0
                    public final C21330518Su LIZ(C21330618Sv interceptorContext) {
                        Fragment fragmentLIZIZ;
                        List<Aweme> listLJIILLIIL;
                        Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                        String str = interceptorContext.LIZJ;
                        boolean z = interceptorContext.LIZIZ;
                        if (str != null && str.length() != 0) {
                            C18TA c18taLJFF = SplashAdDataManagerSelector.LIZ.LJFF(str);
                            if (c18taLJFF == null) {
                                return new C21330518Su(20502, 2, "filter aweme null");
                            }
                            if (!z && c18taLJFF.LJFF) {
                                return new C21330518Su(1001, 7, "filter  isAwesomeSplashDisableHotStart");
                            }
                            if (c18taLJFF.LJI == 1 && InnerService.LIZIZ.LIZ().LJFF) {
                                return new C21330518Su(1004, 11, "filter 有评论、分享、dislike蒙层");
                            }
                            if (((Boolean) SplashAdCheckDuplicateExperiment.LIZIZ.getValue()).booleanValue() && !z && (fragmentLIZIZ = InnerService.LIZIZ.LIZ().LIZIZ()) != null && (listLJIILLIIL = CommercializeGlueService.LJJIFFI().LJIILLIIL(fragmentLIZIZ)) != null) {
                                Iterator<T> it = listLJIILLIIL.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) next);
                                    if (awemeRawAdLIZIZ != null) {
                                        Long creativeId = awemeRawAdLIZIZ.getCreativeId();
                                        long j = c18taLJFF.LIZIZ;
                                        if (creativeId != null && creativeId.longValue() == j) {
                                            if (next != null) {
                                                return new C21330518Su(BuildConfig.VERSION_CODE, 12, "showOn feed has same aweme");
                                            }
                                        }
                                    }
                                }
                            }
                            return new C21330518Su();
                        }
                        return new C21330518Su(20503, 10008, "splashAdId null");
                    }
                });
                return arrayList;
            }

            public PICK(String str, int i) {
                super(str, i, null);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(C21330618Sv interceptorContext, C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
                String str = interceptorContext.LIZJ;
                if (str != null) {
                    C18NF.LIZ(str, new C18MI(name(), resultModel.LIZIZ));
                }
                C18NE.LIZ(new C18MI(name(), resultModel.LIZIZ));
                C18TJ.LJ(resultModel.LIZJ);
                SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name());
                sb.append(" intercept: ");
                sb.append(resultModel.LJ);
                splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
            }
        }

        public static final class PRE_PICK extends InterceptStrategy {
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C21335018Un());
                arrayList.add(new C18T0() { // from class: X.18Tn
                    @Override // X.C18T0
                    public final C21330518Su LIZ(C21330618Sv interceptorContext) {
                        EzHomePage ezHomePage;
                        IMFPageAbility iMFPageAbility;
                        InterfaceC21628319du mainPageAbility;
                        Aweme selectedAwemeInCurTab;
                        Activity activity;
                        Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                        Context context = interceptorContext.LIZ;
                        if (context == null) {
                            return new C21330518Su(21000, "context_null", "preCheck context null");
                        }
                        if (SplashAdServices.LJ().LJIIL(context)) {
                            return new C21330518Su(21003, "AwemeAuthorizedActivity", "preCheck 认证页面");
                        }
                        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                        C21337318Vk value = C03HC.LIZ().LIZJ.getValue();
                        if (value != null && value.LIZ) {
                            return new C21330518Su(4, "splash_showing", "preCheck isSplashShowing");
                        }
                        boolean z = interceptorContext.LIZIZ;
                        Intent intent = null;
                        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                            intent = activity.getIntent();
                        }
                        if (!EnableWarmStartOpenSplashSetting.enablePushWarmSplashShow(z, intent)) {
                            return new C21330518Su(20010, "enablePushWarmSplashShow", "enablePushWarmSplashShow");
                        }
                        if (interceptorContext.LIZIZ || (((iMFPageAbility = (ezHomePage = EzHomePage.INSTANCE).getIMFPageAbility()) != null && !iMFPageAbility.HE(false)) || (mainPageAbility = ezHomePage.getMainPageAbility()) == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || selectedAwemeInCurTab.getAwemeType() != 7000)) {
                            return new C21330518Su();
                        }
                        if (C18VN.LIZLLL != null) {
                            C18WS.LIZJ().getClass();
                            C18WS.LJIIIZ(1, false);
                        }
                        return new C21330518Su(1, "anti_addiction", "preCheck 防沉迷");
                    }
                });
                arrayList.addAll(((LinkedHashMap) SplashAdInterceptorManager.LIZ).values());
                return arrayList;
            }

            public PRE_PICK(String str, int i) {
                super(str, i, null);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(C21330618Sv interceptorContext, C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
                C18NE.LIZ(new C18MI(name(), resultModel.LIZIZ));
                C18TJ.LJFF(resultModel.LIZLLL, false);
                SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name());
                sb.append(" intercept: ");
                sb.append(resultModel.LJ);
                splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
            }
        }

        public static final class STOCK extends InterceptStrategy {
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public void onIntercepted(C21330618Sv interceptorContext, C21330518Su resultModel, boolean z) {
                Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                Intrinsics.checkNotNullParameter(resultModel, "resultModel");
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager.InterceptStrategy
            public List<C18T0> initInterceptors() {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(((LinkedHashMap) SplashAdInterceptorManager.LIZ).values());
                arrayList.add(new C21335018Un());
                arrayList.add(new C18T8());
                arrayList.add(new C18T4());
                arrayList.add(new C18T0() { // from class: X.18Sy
                    @Override // X.C18T0
                    public final C21330518Su LIZ(C21330618Sv interceptorContext) {
                        Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
                        if (InnerService.LIZIZ.LIZ().LJFF) {
                            return new C21330518Su(1004, 11, "filter 有评论、分享、dislike蒙层");
                        }
                        return new C21330518Su();
                    }
                });
                return arrayList;
            }

            public STOCK(String str, int i) {
                super(str, i, null);
            }
        }

        static {
            ENTRY entry = new ENTRY("ENTRY", 0);
            ENTRY = entry;
            CUSTOM custom = new CUSTOM("CUSTOM", 1);
            CUSTOM = custom;
            PRE_PICK pre_pick = new PRE_PICK("PRE_PICK", 2);
            PRE_PICK = pre_pick;
            PICK pick = new PICK("PICK", 3);
            PICK = pick;
            PRELOAD preload = new PRELOAD("PRELOAD", 4);
            PRELOAD = preload;
            INSERT insert = new INSERT("INSERT", 5);
            INSERT = insert;
            REQUEST request = new REQUEST("REQUEST", 6);
            REQUEST = request;
            REQUEST_RESULT request_result = new REQUEST_RESULT("REQUEST_RESULT", 7);
            REQUEST_RESULT = request_result;
            CACHE cache = new CACHE("CACHE", 8);
            CACHE = cache;
            STOCK stock = new STOCK("STOCK", 9);
            STOCK = stock;
            InterceptStrategy[] interceptStrategyArr = {entry, custom, pre_pick, pick, preload, insert, request, request_result, cache, stock};
            $VALUES = interceptStrategyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(interceptStrategyArr);
        }

        public static InterceptStrategy valueOf(String str) {
            return (InterceptStrategy) Enum.valueOf(InterceptStrategy.class, str);
        }

        public final C21330518Su LIZIZ(C21330618Sv c21330618Sv, List<? extends C18T0> list) {
            C21330518Su c21330518Su;
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    c21330518Su = ((C18T0) it.next()).LIZ(c21330618Sv);
                    if (c21330518Su.LIZ) {
                        break;
                    }
                } else {
                    c21330518Su = new C21330518Su();
                    break;
                }
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name());
            sb.append(" intercept:");
            sb.append(c21330518Su.LIZ);
            splashAdLogger.i("SplashAdInterceptorManager", StringBuilderCache.release(sb));
            return c21330518Su;
        }

        public InterceptStrategy(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final boolean intercept(C21330618Sv interceptorContext, boolean z, Function2<? super C21330518Su, ? super Boolean, Unit> function2) {
            Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
            C21330518Su c21330518Su = this.cachedResultModel;
            if (z && c21330518Su != null) {
                if (c21330518Su.LIZ) {
                    if (function2 != null) {
                        function2.invoke(c21330518Su, Boolean.TRUE);
                    } else {
                        onIntercepted(interceptorContext, c21330518Su, true);
                    }
                }
                return c21330518Su.LIZ;
            }
            C21330518Su c21330518SuLIZIZ = LIZIZ(interceptorContext, initInterceptors());
            this.cachedResultModel = c21330518SuLIZIZ;
            if (c21330518SuLIZIZ.LIZ) {
                if (function2 != null) {
                    function2.invoke(c21330518SuLIZIZ, Boolean.FALSE);
                } else {
                    onIntercepted(interceptorContext, c21330518SuLIZIZ, false);
                }
            }
            return c21330518SuLIZIZ.LIZ;
        }

        public final C21330518Su interceptWithResult(C21330618Sv interceptorContext, boolean z, Function2<? super C21330518Su, ? super Boolean, Unit> function2) {
            Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
            C21330518Su c21330518Su = this.cachedResultModel;
            if (z && c21330518Su != null) {
                if (c21330518Su.LIZ) {
                    if (function2 != null) {
                        function2.invoke(c21330518Su, Boolean.TRUE);
                    } else {
                        onIntercepted(interceptorContext, c21330518Su, true);
                        return c21330518Su;
                    }
                }
                return c21330518Su;
            }
            C21330518Su c21330518SuLIZIZ = LIZIZ(interceptorContext, initInterceptors());
            this.cachedResultModel = c21330518SuLIZIZ;
            if (c21330518SuLIZIZ.LIZ) {
                if (function2 != null) {
                    function2.invoke(c21330518SuLIZIZ, Boolean.FALSE);
                } else {
                    onIntercepted(interceptorContext, c21330518SuLIZIZ, false);
                    return c21330518SuLIZIZ;
                }
            }
            return c21330518SuLIZIZ;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean intercept$default(InterceptStrategy interceptStrategy, C21330618Sv c21330618Sv, boolean z, Function2 function2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                if ((i & 4) != 0) {
                    function2 = null;
                }
                return interceptStrategy.intercept(c21330618Sv, z, function2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: intercept");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ C21330518Su interceptWithResult$default(InterceptStrategy interceptStrategy, C21330618Sv c21330618Sv, boolean z, Function2 function2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                if ((i & 4) != 0) {
                    function2 = null;
                }
                return interceptStrategy.interceptWithResult(c21330618Sv, z, function2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: interceptWithResult");
        }
    }

    public static boolean LJIIIZ(boolean z) {
        InterceptStrategy interceptStrategy = InterceptStrategy.ENTRY;
        new C21330618Sv().LIZIZ = LIZIZ;
        return !InterceptStrategy.intercept$default(interceptStrategy, r2, !z, null, 4, null);
    }

    public static boolean LJI(List awesomeSplashAds) {
        Intrinsics.checkNotNullParameter(awesomeSplashAds, "awesomeSplashAds");
        C21330618Sv c21330618Sv = new C21330618Sv();
        c21330618Sv.LIZIZ = LIZIZ;
        C21330518Su c21330518SuInterceptWithResult$default = InterceptStrategy.interceptWithResult$default(InterceptStrategy.PRELOAD, c21330618Sv, false, null, 6, null);
        boolean z = c21330518SuInterceptWithResult$default.LIZ;
        if (z) {
            Iterator it = awesomeSplashAds.iterator();
            while (it.hasNext()) {
                C18TJ.LIZJ((Aweme) it.next(), Integer.valueOf(c21330518SuInterceptWithResult$default.LIZJ), c21330518SuInterceptWithResult$default.LJ);
            }
        }
        return z;
    }

    public static Pair LJII(Context context) {
        C21330618Sv c21330618Sv = new C21330618Sv();
        c21330618Sv.LIZIZ = LIZIZ;
        c21330618Sv.LIZ = context;
        C21330518Su c21330518SuInterceptWithResult$default = InterceptStrategy.interceptWithResult$default(InterceptStrategy.STOCK, c21330618Sv, false, null, 6, null);
        return new Pair(Boolean.valueOf(c21330518SuInterceptWithResult$default.LIZ), Integer.valueOf(c21330518SuInterceptWithResult$default.LIZIZ));
    }

    public static boolean LIZIZ(Context context, String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        C21330618Sv c21330618Sv = new C21330618Sv();
        c21330618Sv.LIZ = context;
        c21330618Sv.LIZJ = splashAdId;
        return InterceptStrategy.intercept$default(InterceptStrategy.CACHE, c21330618Sv, false, null, 6, null);
    }

    public static boolean LJ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        C21330618Sv c21330618Sv = new C21330618Sv();
        c21330618Sv.LIZ = context;
        c21330618Sv.LIZIZ = z;
        return InterceptStrategy.intercept$default(InterceptStrategy.PRE_PICK, c21330618Sv, false, null, 6, null);
    }

    public static boolean LJIIIIZZ(Function2 onInterceptedCallback, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(onInterceptedCallback, "onInterceptedCallback");
        InterceptStrategy interceptStrategy = InterceptStrategy.ENTRY;
        new C21330618Sv().LIZIZ = LIZIZ;
        if (!z) {
            z2 = true;
        } else {
            z2 = false;
        }
        return !interceptStrategy.intercept(r3, z2, new ALambdaS981S0100000_44(onInterceptedCallback, (Function2<? super C21330518Su, ? super Boolean, Unit>) 3));
    }

    public static void LIZ(int i, int i2, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Map<String, C18T0> map = LIZ;
        if (map.containsKey("single_use")) {
            return;
        }
        map.put("single_use", new C21331018Sz("single_use", i, i2, reason));
    }

    public static boolean LIZLLL(Context context, String adId, boolean z) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        C21330618Sv c21330618Sv = new C21330618Sv();
        c21330618Sv.LIZIZ = LIZIZ;
        c21330618Sv.LIZ = context;
        c21330618Sv.LIZJ = adId;
        c21330618Sv.LJI = true;
        c21330618Sv.LJII = z;
        return InterceptStrategy.intercept$default(InterceptStrategy.PICK, c21330618Sv, false, null, 6, null);
    }

    public static boolean LJFF(boolean z, Context context, Function2 onInterceptedCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onInterceptedCallback, "onInterceptedCallback");
        C21330618Sv c21330618Sv = new C21330618Sv();
        c21330618Sv.LIZ = context;
        c21330618Sv.LIZIZ = z;
        return InterceptStrategy.intercept$default(InterceptStrategy.PRE_PICK, c21330618Sv, false, new ALambdaS981S0100000_44(onInterceptedCallback, (Function2<? super C21330518Su, ? super Boolean, Unit>) 2), 2, null);
    }

    public static boolean LIZJ(FragmentActivity fragmentActivity, Fragment fragment, Aweme aweme, boolean z) {
        C21330618Sv c21330618Sv = new C21330618Sv();
        c21330618Sv.LIZ = fragmentActivity;
        c21330618Sv.LJ = aweme;
        c21330618Sv.LIZLLL = fragment;
        c21330618Sv.LIZJ = C1564560qhv.LJIIIZ(aweme);
        c21330618Sv.LJFF = true;
        c21330618Sv.LIZIZ = LIZIZ;
        return InterceptStrategy.intercept$default(InterceptStrategy.INSERT, c21330618Sv, false, null, 6, null);
    }
}
