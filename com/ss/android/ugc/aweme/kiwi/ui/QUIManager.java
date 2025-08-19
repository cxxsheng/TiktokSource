package com.ss.android.ugc.aweme.kiwi.ui;

import X.C1654380t2n;
import X.C1655100t3x;
import X.C1655150t42;
import X.C1655160t43;
import X.C1672170tVU;
import X.C1672760tWR;
import X.C19853012fF;
import X.C792810Uwe;
import X.C792820Uwf;
import X.C818080VwJ;
import X.C842510Wuc;
import X.InterfaceC1652780t0D;
import X.InterfaceC816060Vt3;
import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.SlidePhase;
import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.util.ViewModelStoreOwnerDelegate;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__IteratorsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS122S0201000_33;
import kotlin.jvm.internal.ALambdaS152S0400000_33;
import kotlin.jvm.internal.ALambdaS307S0300000_33;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS66S0200100_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class QUIManager {
    public static boolean bindInnerGlobalOpt;
    public final boolean DEBUG_TRACE;
    public final CopyOnWriteArrayList<QIManagerBindListener> bindFinishListeners;
    public boolean bindInnerOpt;
    public QIManagerBindListener bindListener;
    public QIManagerBindListener bindListener2;
    public boolean bindScatterOpt;
    public Context context;
    public Fragment fragment;
    public final HashMap<String, ArrayList<QUIModule>> groupModule;
    public volatile boolean hasSyncBind;
    public boolean init;
    public boolean innerCheckBindState;
    public boolean insight;
    public boolean isHighPerfModeActive;
    public boolean isPostScatter;
    public boolean isScatterUnbind;
    public C842510Wuc main;
    public final HashMap<Class<?>, QUIModule> moduleCache;
    public final ConcurrentHashMap<String, Long> moduleCreatedTimeRecord;
    public final ConcurrentHashMap<String, Long> moduleVisibilityTimeRecord;
    public InterfaceC1652780t0D prefMonitor;
    public boolean qContextLifecycleLeakFix;
    public QUIModule rootUIModule;
    public View rootView;
    public final Lazy uiManagerKey$delegate;
    public final List<Function1<QUIModule, Unit>> unBindFinishListeners;
    public final Map<String, Integer> visibilityTracker;
    public final ViewModelStoreOwnerDelegate vmStoreOwner;
    public C842510Wuc work;
    public static final C1654380t2n Companion = new Object() { // from class: X.0t2n
    };
    public static final ConcurrentHashMap<Integer, Long> startTimeMap = new ConcurrentHashMap<>();
    public static final AtomicInteger taskId = new AtomicInteger(0);

    public final QIManagerBindListener getBindListener() {
        return this.bindListener;
    }

    public final QIManagerBindListener getBindListener2() {
        return this.bindListener2;
    }

    public final boolean getBindScatterOpt() {
        return this.bindScatterOpt;
    }

    public final boolean getDEBUG_TRACE() {
        return this.DEBUG_TRACE;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final boolean getHasSyncBind() {
        return this.hasSyncBind;
    }

    public final boolean getInnerCheckBindState() {
        return this.innerCheckBindState;
    }

    public final boolean getInsight() {
        return this.insight;
    }

    public final InterfaceC1652780t0D getPrefMonitor() {
        return this.prefMonitor;
    }

    public final boolean getQContextLifecycleLeakFix() {
        return this.qContextLifecycleLeakFix;
    }

    public final List<Function1<QUIModule, Unit>> getUnBindFinishListeners() {
        return this.unBindFinishListeners;
    }

    public final ViewModelStoreOwnerDelegate getVmStoreOwner$kiwi_release() {
        return this.vmStoreOwner;
    }

    public final boolean isHighPerfModeActive() {
        return this.isHighPerfModeActive;
    }

    public final boolean isPostScatter() {
        return this.isPostScatter;
    }

    public final boolean isScatterUnbind() {
        return this.isScatterUnbind;
    }

    public static final boolean getBindInnerGlobalOpt() {
        Companion.getClass();
        return bindInnerGlobalOpt;
    }

    public static final ConcurrentHashMap<Integer, Long> getStartTimeMap() {
        Companion.getClass();
        return startTimeMap;
    }

    public static final AtomicInteger getTaskId() {
        Companion.getClass();
        return taskId;
    }

    public final Context context() {
        return getContext();
    }

    public final boolean getBindInnerOpt() {
        if (!this.bindInnerOpt && !bindInnerGlobalOpt) {
            return false;
        }
        return true;
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final C842510Wuc getMain() {
        C842510Wuc c842510Wuc = this.main;
        if (c842510Wuc != null) {
            return c842510Wuc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("main");
        return null;
    }

    public final QUIModule getRootModule() {
        QUIModule qUIModule = this.rootUIModule;
        if (qUIModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            return null;
        }
        return qUIModule;
    }

    public final String getUiManagerKey() {
        return (String) this.uiManagerKey$delegate.getValue();
    }

    public final C842510Wuc getWork() {
        C842510Wuc c842510Wuc = this.work;
        if (c842510Wuc != null) {
            return c842510Wuc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("work");
        return null;
    }

    public final void notifyAllModuleVisibilityChanged() {
        getWork().LIZ(new ALambdaS864S0100000_33(this, 483));
    }

    public final View rootView() {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view;
    }

    public QUIManager() {
        QConfig qConfigLIZ = C1672760tWR.LIZ();
        Intrinsics.checkNotNull(qConfigLIZ);
        this.qContextLifecycleLeakFix = qConfigLIZ.LIZLLL();
        this.bindFinishListeners = new CopyOnWriteArrayList<>();
        this.unBindFinishListeners = new ArrayList();
        this.vmStoreOwner = new ViewModelStoreOwnerDelegate();
        this.groupModule = new HashMap<>();
        this.moduleCache = new HashMap<>();
        this.moduleVisibilityTimeRecord = new ConcurrentHashMap<>();
        this.moduleCreatedTimeRecord = new ConcurrentHashMap<>();
        this.visibilityTracker = new LinkedHashMap();
        this.uiManagerKey$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.ss.android.ugc.aweme.kiwi.ui.QUIManager$uiManagerKey$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.this$0.getClass().getSimpleName());
                sb.append('_');
                QUIModule qUIModule = this.this$0.rootUIModule;
                if (qUIModule == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
                    qUIModule = null;
                }
                sb.append(qUIModule.getClass().getSimpleName());
                sb.append('_');
                sb.append(this.this$0.hashCode());
                return StringBuilderCache.release(sb);
            }
        });
        this.isPostScatter = true;
    }

    public final void setBindInnerOpt(boolean z) {
        this.bindInnerOpt = z;
    }

    public final void setBindListener(QIManagerBindListener qIManagerBindListener) {
        this.bindListener = qIManagerBindListener;
    }

    public final void setBindListener2(QIManagerBindListener qIManagerBindListener) {
        this.bindListener2 = qIManagerBindListener;
    }

    public final void setBindScatterOpt(boolean z) {
        this.bindScatterOpt = z;
    }

    public final void setFragment(Fragment fragment) {
        this.fragment = fragment;
    }

    public final void setHighPerfModeActive(boolean z) {
        this.isHighPerfModeActive = z;
    }

    public final void setInnerCheckBindState(boolean z) {
        this.innerCheckBindState = z;
    }

    public final void setInsight(boolean z) {
        this.insight = z;
    }

    public final void setPostScatter(boolean z) {
        this.isPostScatter = z;
    }

    public final void setPrefMonitor(InterfaceC1652780t0D interfaceC1652780t0D) {
        this.prefMonitor = interfaceC1652780t0D;
    }

    public final void setQContextLifecycleLeakFix(boolean z) {
        this.qContextLifecycleLeakFix = z;
    }

    public final void setScatterUnbind(boolean z) {
        this.isScatterUnbind = z;
    }

    public static final void setBindInnerGlobalOpt(boolean z) {
        Companion.getClass();
        bindInnerGlobalOpt = z;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setMain(C842510Wuc c842510Wuc) {
        Intrinsics.checkNotNullParameter(c842510Wuc, "<set-?>");
        this.main = c842510Wuc;
    }

    public final void setWork(C842510Wuc c842510Wuc) {
        Intrinsics.checkNotNullParameter(c842510Wuc, "<set-?>");
        this.work = c842510Wuc;
    }

    public final void addBindFinishListener(QIManagerBindListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<QIManagerBindListener> copyOnWriteArrayList = this.bindFinishListeners;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(listener);
        }
    }

    public final boolean containsBindFinishListener(QIManagerBindListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.bindFinishListeners.contains(listener);
    }

    public final void postBind(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C19853012fF.LIZLLL(runnable, this.isPostScatter);
    }

    public final void removeBindFinishListener(QIManagerBindListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<QIManagerBindListener> copyOnWriteArrayList = this.bindFinishListeners;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(listener);
        }
    }

    private final void reportFeedBindDelayEvent(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("time", j);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("bind_delay_event", jSONObject, "com.ss.android.ugc.aweme.kiwi.ui.QUIManager", "com.ss.android.ugc.aweme.kiwi.ui.QUIManager", "reportFeedBindDelayEvent", "(J)V", "0");
    }

    public final QUIAction action(QUIModule qUIModule) {
        ArrayList<QUIModule> arrayListGroup = group(qUIModule);
        arrayListGroup.remove(qUIModule);
        if (!arrayListGroup.isEmpty()) {
            return qUIModule.handleConflict(arrayListGroup, qUIModule.getModel$kiwi_release());
        }
        return QUIAction.NONE;
    }

    public final <T extends QUIModule> View getRootView(Class<T> moduleClass) {
        QUIModule qUIModule;
        QUIModule parent;
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        if (!this.init || (qUIModule = this.moduleCache.get(moduleClass)) == null || (parent = qUIModule.getParent()) == null) {
            return null;
        }
        return parent.getView();
    }

    private final boolean preloadModuleView(QUIModule qUIModule) {
        if (qUIModule.getView() == null && qUIModule.getVisibility$kiwi_release() == 0) {
            qUIModule.setView(createView(qUIModule));
        }
        if (qUIModule.getVisibility$kiwi_release() == 0 && (qUIModule.getView() instanceof ViewGroup)) {
            return true;
        }
        return false;
    }

    public final ArrayList<QUIModule> group(QUIModule qUIModule) {
        if (this.groupModule.get(qUIModule.groupId()) == null) {
            this.groupModule.put(qUIModule.groupId(), new ArrayList<>());
        }
        ArrayList<QUIModule> arrayList = this.groupModule.get(qUIModule.groupId());
        Intrinsics.checkNotNull(arrayList);
        return arrayList;
    }

    public final <T> Pair<T, Long> recordTime(Function0<? extends T> function0) {
        Long lValueOf;
        InterfaceC1652780t0D interfaceC1652780t0D = this.prefMonitor;
        Long lValueOf2 = null;
        if (interfaceC1652780t0D != null && ((C1655100t3x) interfaceC1652780t0D).LIZ.LJ()) {
            lValueOf = Long.valueOf(System.nanoTime());
        } else {
            lValueOf = null;
        }
        T tInvoke = function0.invoke();
        if (lValueOf != null) {
            lValueOf2 = Long.valueOf(System.nanoTime() - lValueOf.longValue());
        }
        return TuplesKt.to(tInvoke, lValueOf2);
    }

    public final void subVisible(QUIModule qUIModule) {
        if (qUIModule.getView() == null) {
            buildSub(qUIModule, true);
        } else {
            moduleVisibility(qUIModule, 0);
        }
        if (qUIModule.groupId().length() > 0) {
            group(qUIModule).add(qUIModule);
        }
    }

    public final <T extends QUIModule> void unbind(Class<T> moduleClass) throws JSONException {
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        if (this.init) {
            this.hasSyncBind = false;
            QUIModule qUIModule = this.moduleCache.get(moduleClass);
            if (qUIModule == null) {
                return;
            }
            C1672170tVU.LIZJ(new ALambdaS864S0100000_33(this, 484));
            if (this.isScatterUnbind) {
                postBind(new ALambdaS558S0200000_33(this, qUIModule, 45));
            } else {
                unbind$unbindBlock(this, qUIModule);
            }
        }
    }

    private final void unbindInner(QUIModule qUIModule) {
        QIPresenter presenter$kiwi_release;
        if (qUIModule.getPresenter$kiwi_release() instanceof QIMust) {
            QIPresenter presenter$kiwi_release2 = qUIModule.getPresenter$kiwi_release();
            Intrinsics.checkNotNull(presenter$kiwi_release2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.presenter.QIMust");
            ((QIMust) presenter$kiwi_release2).mustUnbind();
        }
        if (qUIModule.getViewCreated$kiwi_release() && (presenter$kiwi_release = qUIModule.getPresenter$kiwi_release()) != null) {
            presenter$kiwi_release.unbind();
        }
        if (qUIModule.getSubModules() != null) {
            List<QUIModule> subModules = qUIModule.getSubModules();
            Intrinsics.checkNotNull(subModules);
            Iterator<QUIModule> it = subModules.iterator();
            while (it.hasNext()) {
                unbindInner(it.next());
            }
        }
    }

    public final void reportFeedBindDelay(int i) throws JSONException {
        ConcurrentHashMap<Integer, Long> concurrentHashMap = startTimeMap;
        Long lRemove = concurrentHashMap.remove(Integer.valueOf(i));
        if (lRemove != null) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - lRemove.longValue()) / 1000;
            if (jCurrentTimeMillis >= FeedBindDelayDataReportAB.LIZ()) {
                reportFeedBindDelayEvent(jCurrentTimeMillis);
            }
        }
        if (concurrentHashMap.size() > 0) {
            Enumeration<Integer> enumerationKeys = concurrentHashMap.keys();
            Intrinsics.checkNotNullExpressionValue(enumerationKeys, "keys(...)");
            Iterator it = CollectionsKt__IteratorsJVMKt.iterator(enumerationKeys);
            while (it.hasNext()) {
                Object next = it.next();
                ConcurrentHashMap<Integer, Long> concurrentHashMap2 = startTimeMap;
                Long l = concurrentHashMap2.get(next);
                if (l != null) {
                    long jCurrentTimeMillis2 = (System.currentTimeMillis() - l.longValue()) / 1000;
                    if (jCurrentTimeMillis2 >= FeedBindDelayDataReportAB.LIZ()) {
                        reportFeedBindDelayEvent(jCurrentTimeMillis2);
                        concurrentHashMap2.remove(next);
                    }
                }
            }
        }
    }

    public final View createView(QUIModule uiModule) throws Throwable {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1672170tVU.LIZJ(new ALambdaS558S0200000_33(this, uiModule, 43));
        if (this.DEBUG_TRACE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreateView:");
            sb.append(uiModule.getClass().getSimpleName());
            Trace.beginSection(StringBuilderCache.release(sb));
        }
        Pair pairRecordTime = recordTime(new ALambdaS553S0200000_28(uiModule, this, 52));
        View view = (View) pairRecordTime.getFirst();
        Long l = (Long) pairRecordTime.getSecond();
        if (l != null) {
            this.moduleCreatedTimeRecord.put(uiModule.moduleName(), Long.valueOf(l.longValue()));
        }
        if (this.DEBUG_TRACE) {
            Trace.endSection();
        }
        if (view instanceof ViewStub) {
            ViewStub viewStub = (ViewStub) view;
            QUIModule parent = uiModule.getParent();
            Intrinsics.checkNotNull(parent);
            ViewGroup viewGroup = (ViewGroup) parent.getView();
            View view2 = this.rootView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view2 = null;
            }
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNullParameter(viewStub, "viewStub");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), viewStub.getLayoutResource(), viewGroup, false);
            if (viewStub.getInflatedId() != -1) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setId(viewStub.getInflatedId());
                SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "com.ss.android.ugc.aweme.kiwi.util.QUtils.inflateViewStub()");
            }
            viewStub.setTag(-2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        C1672170tVU.LIZJ(new ALambdaS66S0200100_33(this, uiModule, jCurrentTimeMillis, 1));
        return view;
    }

    public final void addModuleView(QUIModule uiModule) {
        ViewGroup viewGroup;
        Boolean boolValueOf;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        if (uiModule.getView() instanceof ViewStub) {
            View view = uiModule.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewStub");
            ViewStub viewStub = (ViewStub) view;
            ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            View view2 = uiModule.getView();
            Intrinsics.checkNotNull(view2);
            if (view2.getParent() != null) {
                View view3 = uiModule.getView();
                Intrinsics.checkNotNull(view3);
                ViewParent parent = view3.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                C818080VwJ.LIZIZ((ViewGroup) parent, viewStub, layoutParams, uiModule);
                return;
            }
            if (uiModule.getParentId$kiwi_release() != -1) {
                QUIModule parent2 = uiModule.getParent();
                Intrinsics.checkNotNull(parent2);
                View view4 = parent2.getView();
                Intrinsics.checkNotNull(view4);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, uiModule.getParentId$kiwi_release());
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                QUIModule parent3 = uiModule.getParent();
                Intrinsics.checkNotNull(parent3);
                View view5 = parent3.getView();
                Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type android.view.ViewGroup");
                viewGroup2 = (ViewGroup) view5;
            }
            C818080VwJ.LIZIZ(viewGroup2, viewStub, layoutParams, uiModule);
            return;
        }
        View view6 = uiModule.getView();
        Intrinsics.checkNotNull(view6);
        if (view6.getParent() != null) {
            return;
        }
        if (uiModule.getParent() == null) {
            C1672760tWR.LIZJ("uiModule.parent is null " + Reflection.getOrCreateKotlinClass(uiModule.getClass()).getSimpleName());
        }
        QUIModule qUIModule = null;
        if (uiModule.getParentId$kiwi_release() != -1) {
            QUIModule parent4 = uiModule.getParent();
            if (parent4 == null || parent4.getView() == null) {
                C1672760tWR.LIZJ("uiModule.parent.view is null " + Reflection.getOrCreateKotlinClass(uiModule.getClass()).getSimpleName());
            }
            QUIModule parent5 = uiModule.getParent();
            Intrinsics.checkNotNull(parent5);
            View view7 = parent5.getView();
            Intrinsics.checkNotNull(view7);
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, uiModule.getParentId$kiwi_release());
        } else {
            QUIModule parent6 = uiModule.getParent();
            Intrinsics.checkNotNull(parent6);
            View view8 = parent6.getView();
            if (view8 instanceof ViewGroup) {
                viewGroup = (ViewGroup) view8;
            }
            C1672760tWR.LIZJ("uiModule.view.parent is null " + Reflection.getOrCreateKotlinClass(uiModule.getClass()).getSimpleName());
        }
        if (viewGroup != null) {
            if (uiModule.getParams$kiwi_release() != null) {
                viewGroup.addView(uiModule.getView(), uiModule.getParams$kiwi_release());
                return;
            }
            try {
                viewGroup.addView(uiModule.getView());
                return;
            } catch (StackOverflowError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.ui.qui5", "amod2v", "java/lang/StackOverflowError", ProfileManager.VERSION);
                StringBuilder sb = new StringBuilder("add view error: uiModule[");
                sb.append(uiModule.getModuleKey());
                sb.append('@');
                QUIModule qUIModule2 = uiModule.getUiManager().rootUIModule;
                if (qUIModule2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
                } else {
                    qUIModule = qUIModule2;
                }
                sb.append(qUIModule.getModuleKey());
                sb.append("]/ ");
                sb.append(uiModule.getView());
                sb.append(", error: ");
                sb.append(e.getMessage());
                C1672760tWR.LIZJ(sb.toString());
                if (C1672760tWR.LJ == null) {
                    QConfig qConfigLIZ = C1672760tWR.LIZ();
                    if (qConfigLIZ != null) {
                        boolValueOf = Boolean.valueOf(qConfigLIZ.LIZ());
                    } else {
                        boolValueOf = Boolean.FALSE;
                    }
                    C1672760tWR.LJ = boolValueOf;
                }
                Boolean bool = C1672760tWR.LJ;
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    return;
                } else {
                    throw e;
                }
            }
        }
        C1672760tWR.LIZJ("uiModule.view.parent is null " + Reflection.getOrCreateKotlinClass(uiModule.getClass()).getSimpleName());
    }

    private final void moduleCreated(QUIModule qUIModule, int i) {
        getMain().LIZ(new ALambdaS122S0201000_33(qUIModule, this, i, 2));
    }

    public final void moduleVisibility(QUIModule qUIModule, int i) {
        getMain().LIZ(new ALambdaS122S0201000_33(this, qUIModule, i, 3));
    }

    public final <T extends QUIModule> void setVisibility(Class<T> moduleClass, int i) {
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        setVisibility(this.moduleCache.get(moduleClass), i);
    }

    private final void bindMust(QUIModule qUIModule, QModel qModel) {
        if (qUIModule.getPresenter$kiwi_release() instanceof QIMust) {
            QIPresenter presenter$kiwi_release = qUIModule.getPresenter$kiwi_release();
            Intrinsics.checkNotNull(presenter$kiwi_release, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.presenter.QIMust");
            ((QIMust) presenter$kiwi_release).mustBind(qModel, this);
        }
        if (qUIModule.getSubModules() != null) {
            List<QUIModule> subModules = qUIModule.getSubModules();
            Intrinsics.checkNotNull(subModules);
            Iterator<QUIModule> it = subModules.iterator();
            while (it.hasNext()) {
                bindMust(it.next(), qModel);
            }
        }
    }

    private final void buildSub(QUIModule qUIModule, boolean z) {
        if (qUIModule.visibility(qUIModule.getModel$kiwi_release()) != 8 || z) {
            qUIModule.setView(createView(qUIModule));
            if (qUIModule.getSubModules() != null) {
                List<QUIModule> subModules = qUIModule.getSubModules();
                Intrinsics.checkNotNull(subModules);
                Iterator<QUIModule> it = subModules.iterator();
                while (it.hasNext()) {
                    buildSub(it.next(), false);
                }
            }
            moduleCreated(qUIModule, 0);
        }
    }

    public final void init(QUIModule root, Context context) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        init(root, context, false);
    }

    public final void pendingBind(QUIModule uiModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        uiModule.setPendingBind$kiwi_release(true);
        uiModule.setModel$kiwi_release(qModel);
        if (uiModule.getSubModules() != null) {
            List<QUIModule> subModules = uiModule.getSubModules();
            Intrinsics.checkNotNull(subModules);
            Iterator<QUIModule> it = subModules.iterator();
            while (it.hasNext()) {
                pendingBind(it.next(), qModel);
            }
        }
    }

    public final void setVisibility(final QUIModule qUIModule, final int i) {
        if (this.init && qUIModule != null) {
            getWork().LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.kiwi.ui.QUIManager.setVisibility.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    int i2 = i;
                    if (i2 != 8 && i2 != 4) {
                        int i3 = C792820Uwf.LIZ[this.action(qUIModule).ordinal()];
                        if (i3 != 1 && i3 != 2) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    this.moduleVisibility(qUIModule, 8);
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                Iterator<QUIModule> it = this.group(qUIModule).iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    QUIModule next = it.next();
                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                    this.moduleVisibility(next, 8);
                                }
                                this.group(qUIModule).clear();
                                this.subVisible(qUIModule);
                            }
                        } else {
                            this.subVisible(qUIModule);
                        }
                    } else {
                        this.group(qUIModule).remove(qUIModule);
                        this.moduleVisibility(qUIModule, i);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final <T extends QUIModule> void bind(final Class<T> moduleClass, final QModel qModel) {
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        if (this.init) {
            this.hasSyncBind = true;
            if (getInsight() && !TextUtils.isEmpty(getUiManagerKey())) {
                C1672170tVU.LIZIZ.put(getUiManagerKey(), getRootModule());
            }
            final QUIModule qUIModule = this.moduleCache.get(moduleClass);
            if (qUIModule == null) {
                return;
            }
            InterfaceC1652780t0D interfaceC1652780t0D = this.prefMonitor;
            if (interfaceC1652780t0D != null) {
                int size = this.moduleCache.size();
                C1655100t3x c1655100t3x = (C1655100t3x) interfaceC1652780t0D;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMustBind, modules num = ");
                sb.append(size);
                c1655100t3x.LIZ(StringBuilderCache.release(sb));
                c1655100t3x.LIZ.LIZLLL(SlidePhase.MUST_BIND);
            }
            bindMust(qUIModule, qModel);
            InterfaceC1652780t0D interfaceC1652780t0D2 = this.prefMonitor;
            if (interfaceC1652780t0D2 != null) {
                ((C1655100t3x) interfaceC1652780t0D2).LIZ.LIZJ(SlidePhase.MUST_BIND);
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            if (FeedBindDelayDataReportAB.LIZ() > 0) {
                int andIncrement = taskId.getAndIncrement();
                intRef.element = andIncrement;
                startTimeMap.put(Integer.valueOf(andIncrement), Long.valueOf(System.currentTimeMillis()));
            }
            getWork().LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.kiwi.ui.QUIManager.bind.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    QUIManager qUIManager = QUIManager.this;
                    Long l = (Long) qUIManager.recordTime(new ALambdaS307S0300000_33(qUIManager, qUIModule, qModel, 7)).getSecond();
                    if (l != null) {
                        QUIManager qUIManager2 = QUIManager.this;
                        long jLongValue = l.longValue();
                        InterfaceC1652780t0D prefMonitor = qUIManager2.getPrefMonitor();
                        if (prefMonitor != null) {
                            ((C1655100t3x) prefMonitor).LIZ.LIZIZ(SlidePhase.VISIBILITY, jLongValue);
                        }
                    }
                    if (QUIManager.this.getBindScatterOpt()) {
                        QUIManager.this.getMain().LIZ(new ALambdaS152S0400000_33((Class) moduleClass, QUIManager.this, (QUIManager) qUIModule, (QUIModule) qModel, (QModel) 1));
                    } else {
                        QUIManager.this.getMain().LIZ(new ALambdaS152S0400000_33((Class) moduleClass, QUIManager.this, (QUIManager) qUIModule, (QUIModule) qModel, (QModel) 2));
                    }
                    if (FeedBindDelayDataReportAB.LIZ() > 0) {
                        QUIManager.this.reportFeedBindDelay(intRef.element);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bindInner(com.ss.android.ugc.aweme.kiwi.ui.QUIModule r4, com.ss.android.ugc.aweme.kiwi.model.QModel r5) {
        /*
            r3 = this;
            java.lang.String r0 = "uiModule"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.fragment.app.Fragment r0 = r3.fragment
            if (r0 == 0) goto L12
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 != 0) goto L16
        L12:
            androidx.fragment.app.Fragment r0 = r3.fragment
            if (r0 != 0) goto L60
        L16:
            r4.setModel$kiwi_release(r5)
            int r0 = r4.getVisibility$kiwi_release()
            r1 = 1
            r2 = 8
            if (r0 == r2) goto Ldf
            boolean r0 = r4.getViewCreated$kiwi_release()
            if (r0 == 0) goto L95
            boolean r0 = r3.bindScatterOpt
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter r0 = r4.getPresenter$kiwi_release()
            r3.scatterBind(r4, r5, r0)
        L33:
            boolean r0 = r4.getViewCreated$kiwi_release()
            if (r0 == 0) goto L47
            boolean r0 = r3.bindScatterOpt
            if (r0 == 0) goto L7c
            kotlin.jvm.internal.ALambdaS558S0200000_33 r1 = new kotlin.jvm.internal.ALambdaS558S0200000_33
            r0 = 41
            r1.<init>(r3, r4, r0)
            r3.postBind(r1)
        L47:
            int r0 = r4.getVisibility$kiwi_release()
            if (r0 == r2) goto L60
            java.util.List r0 = r4.getSubModules()
            if (r0 == 0) goto L60
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.kiwi.ui.GraduallyRenderUIModule
            if (r0 == 0) goto L61
            r0 = r4
            com.ss.android.ugc.aweme.kiwi.ui.GraduallyRenderUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.GraduallyRenderUIModule) r0
            boolean r0 = r0.shouldGraduallyRender()
            if (r0 == 0) goto L61
        L60:
            return
        L61:
            java.util.List r0 = r4.getSubModules()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Iterator r1 = r0.iterator()
        L6c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            r3.bindInner(r0, r5)
            goto L6c
        L7c:
            int r0 = r4.getVisibility$kiwi_release()
            r3.setVisibility(r4, r0)
            goto L47
        L84:
            com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter r1 = r4.getPresenter$kiwi_release()
            if (r1 == 0) goto L33
            android.view.View r0 = r4.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.bind(r5, r0, r3)
            goto L33
        L95:
            boolean r0 = r3.getBindInnerOpt()
            if (r0 == 0) goto Lc5
            android.view.View r0 = r4.getView()
            if (r0 != 0) goto La8
            android.view.View r0 = r3.createView(r4)
            r4.setView(r0)
        La8:
            r3.addModuleView(r4)
            r4.setViewCreated$kiwi_release(r1)
            android.view.View r0 = r4.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r4.onViewCreated(r0)
            boolean r0 = r3.bindScatterOpt
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter r0 = r4.getPresenter$kiwi_release()
            r3.scatterBind(r4, r5, r0)
            goto L33
        Lc5:
            android.view.View r0 = r3.createView(r4)
            r4.setView(r0)
            goto La8
        Lcd:
            com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter r1 = r4.getPresenter$kiwi_release()
            if (r1 == 0) goto L33
            android.view.View r0 = r4.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.bind(r5, r0, r3)
            goto L33
        Ldf:
            r3.pendingBind(r4, r5)
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.kiwi.ui.QUIManager.bindInner(com.ss.android.ugc.aweme.kiwi.ui.QUIModule, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void buildModule(QUIModule qUIModule, Context context) {
        if (QUIModule.visibility$default(qUIModule, null, 1, null) == 8) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1672170tVU.LIZJ(new ALambdaS558S0200000_33(this, qUIModule, 42));
        int i = C792810Uwe.LIZ[action(qUIModule).ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    return;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            qUIModule.setView(createView(qUIModule));
            Iterator<QUIModule> it = group(qUIModule).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                QUIModule next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                moduleVisibility(next, 8);
            }
            group(qUIModule).clear();
        } else {
            qUIModule.setView(createView(qUIModule));
        }
        if (qUIModule.groupId().length() > 0) {
            group(qUIModule).add(qUIModule);
        }
        if (qUIModule.getSubModules() != null) {
            List<QUIModule> subModules = qUIModule.getSubModules();
            Intrinsics.checkNotNull(subModules);
            Iterator<QUIModule> it2 = subModules.iterator();
            while (it2.hasNext()) {
                buildModule(it2.next(), context);
            }
        }
        moduleCreated(qUIModule, QUIModule.visibility$default(qUIModule, null, 1, null));
        C1672170tVU.LIZJ(new ALambdaS66S0200100_33(this, qUIModule, jCurrentTimeMillis, 0));
    }

    public static final void unbind$unbindBlock(QUIManager qUIManager, QUIModule qUIModule) throws JSONException {
        long jLongValue;
        Long l;
        Long lValueOf;
        InterfaceC1652780t0D interfaceC1652780t0D = qUIManager.prefMonitor;
        if (interfaceC1652780t0D != null) {
            ((C1655100t3x) interfaceC1652780t0D).LIZ("onUnbind");
        }
        qUIManager.unbindInner(qUIModule);
        Iterator<T> it = qUIManager.unBindFinishListeners.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(qUIModule);
        }
        InterfaceC1652780t0D interfaceC1652780t0D2 = qUIManager.prefMonitor;
        if (interfaceC1652780t0D2 != null) {
            ConcurrentHashMap<String, Long> moduleCreatedTimeRecord = qUIManager.moduleCreatedTimeRecord;
            ConcurrentHashMap<String, Long> moduleVisibilityTimeRecord = qUIManager.moduleVisibilityTimeRecord;
            C1655100t3x c1655100t3x = (C1655100t3x) interfaceC1652780t0D2;
            Intrinsics.checkNotNullParameter(moduleCreatedTimeRecord, "moduleCreatedTimeRecord");
            Intrinsics.checkNotNullParameter(moduleVisibilityTimeRecord, "moduleVisibilityTimeRecord");
            c1655100t3x.LIZ("onUnbindFinish");
            c1655100t3x.LIZ.LIZJ(SlidePhase.UNBIND);
            if (c1655100t3x.LIZ.LJ()) {
                List<Map.Entry> listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(moduleCreatedTimeRecord.entrySet(), new Comparator() { // from class: X.02CF
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Map.Entry) t3).getValue(), (Long) ((Map.Entry) t2).getValue());
                    }
                }), 10);
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10)), 16));
                for (Map.Entry entry : listTake) {
                    Pair pair = TuplesKt.to(entry.getKey(), entry.getValue());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                List<Map.Entry> listTake2 = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(moduleVisibilityTimeRecord.entrySet(), new Comparator() { // from class: X.02CG
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Map.Entry) t3).getValue(), (Long) ((Map.Entry) t2).getValue());
                    }
                }), 10);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake2, 10)), 16));
                for (Map.Entry entry2 : listTake2) {
                    Pair pair2 = TuplesKt.to(entry2.getKey(), entry2.getValue());
                    linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                }
                C1655150t42 c1655150t42 = c1655100t3x.LIZ;
                c1655150t42.getClass();
                ApmAgent.monitorEvent("slardar_module_pref", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("phase", "module_create_view_time"))), new JSONObject(linkedHashMap), null);
                ApmAgent.monitorEvent("slardar_module_pref", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("phase", "module_visibility_time"))), new JSONObject(linkedHashMap2), null);
                ConcurrentHashMap<SlidePhase, C1655160t43> concurrentHashMap = c1655150t42.LIZJ;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(concurrentHashMap.size()));
                Iterator<T> it2 = concurrentHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it2.next();
                    String strName = ((SlidePhase) entry3.getKey()).name();
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = strName.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    linkedHashMap3.put(lowerCase, entry3.getValue());
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap3.size()));
                for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
                    Object key = entry4.getKey();
                    C1655160t43 c1655160t43 = (C1655160t43) entry4.getValue();
                    if (c1655160t43.LIZ != null && (l = c1655160t43.LIZIZ) != null && (lValueOf = Long.valueOf(l.longValue() - c1655160t43.LIZ.longValue())) != null) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    linkedHashMap4.put(key, Long.valueOf(jLongValue / 1000));
                }
                ApmAgent.monitorEvent("slardar_module_pref", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("phase", "summary"))), new JSONObject(linkedHashMap4), null);
                JSONObject jSONObject = new JSONObject(c1655150t42.LIZ());
                for (Map.Entry entry5 : linkedHashMap4.entrySet()) {
                    jSONObject.putOpt((String) entry5.getKey(), entry5.getValue());
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("tea_module_slide_pref", jSONObject, "com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.ModulePreferenceLog", "com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.ModulePreferenceLog", "reportSlide", "(Ljava/util/Map;Ljava/util/Map;)V", "0");
            }
        }
    }

    public final void init(QUIModule root, Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        init(root, context);
    }

    public static final void updateVisibility$setUIModuleVisibility(QUIManager qUIManager, QUIModule qUIModule, QModel qModel) {
        Long l = (Long) qUIManager.recordTime(new ALambdaS558S0200000_33(qUIModule, qModel, 46)).getSecond();
        if (l != null) {
            qUIManager.moduleVisibilityTimeRecord.put(qUIModule.moduleName(), Long.valueOf(l.longValue()));
        }
    }

    public final void addModuleAfterInit(QUIModule uiModule, Class<?> parentModuleCls, Function0<Boolean> function0) {
        List<? extends QUIModule> mutableList;
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        Intrinsics.checkNotNullParameter(parentModuleCls, "parentModuleCls");
        QUIModule qUIModule = this.moduleCache.get(parentModuleCls);
        if (qUIModule == null) {
            return;
        }
        List<QUIModule> subModules = qUIModule.getSubModules();
        if (subModules != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) subModules)) != null) {
            mutableList.add(uiModule);
        } else {
            mutableList = null;
        }
        qUIModule.setSubModules(mutableList);
        initModule(uiModule, getContext(), qUIModule);
        getWork().LIZ(new ALambdaS307S0300000_33((Function0) function0, (Function0<Boolean>) this, (QUIManager) uiModule, (QUIModule) 6));
    }

    public final void scatterBind(QUIModule uiModule, QModel qModel, QIPresenter qIPresenter) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        if (qIPresenter instanceof QGroupPresenter) {
            View view = uiModule.getView();
            Intrinsics.checkNotNull(view);
            ((QGroupPresenter) qIPresenter).scatterBind(qModel, view, this, this.isPostScatter);
            return;
        }
        postBind(new ALambdaS152S0400000_33(qIPresenter, qModel, uiModule, this, 3));
    }

    private final void initModule(QUIModule qUIModule, Context context, QUIModule qUIModule2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1672170tVU.LIZJ(new ALambdaS558S0200000_33(this, qUIModule, 44));
        this.moduleCache.put(qUIModule.getClass(), qUIModule);
        qUIModule.init(context, this, qUIModule2);
        if (qUIModule.getSubModules() != null) {
            List<QUIModule> subModules = qUIModule.getSubModules();
            Intrinsics.checkNotNull(subModules);
            Iterator<QUIModule> it = subModules.iterator();
            while (it.hasNext()) {
                initModule(it.next(), context, qUIModule);
            }
        }
        C1672170tVU.LIZJ(new ALambdaS66S0200100_33(this, qUIModule, jCurrentTimeMillis, 2));
    }

    public final void init(QUIModule root, Context context, boolean z) {
        Long lValueOf;
        final Long lValueOf2;
        Long lValueOf3;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        setContext(context);
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "QUIManager_init");
            setMain(new C842510Wuc(transmitHandler, true));
            TransmitHandler transmitHandler2 = new TransmitHandler();
            QmiHandler.setName2(transmitHandler2, "QUIManager_init");
            setWork(new C842510Wuc(transmitHandler2, true));
        } else {
            QExecutor qExecutor = QExecutor.INSTANCE;
            setMain(new C842510Wuc(qExecutor.main(), false));
            setWork(new C842510Wuc(qExecutor.LIZIZ(), false));
        }
        this.rootUIModule = root;
        C1672170tVU.LIZJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.kiwi.ui.QUIManager.init.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C1672170tVU.LIZ(0L, QUIManager.this.getUiManagerKey(), "", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "uimanager init");
                return Unit.INSTANCE;
            }
        });
        Long lValueOf4 = null;
        if (this.prefMonitor != null) {
            lValueOf = Long.valueOf(-System.nanoTime());
        } else {
            lValueOf = null;
        }
        QUIModule qUIModule = this.rootUIModule;
        if (qUIModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule = null;
        }
        qUIModule.init(context, this, null);
        if (lValueOf != null) {
            lValueOf2 = Long.valueOf(lValueOf.longValue() + System.nanoTime());
        } else {
            lValueOf2 = null;
        }
        if (this.DEBUG_TRACE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreateView:");
            QUIModule qUIModule2 = this.rootUIModule;
            if (qUIModule2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
                qUIModule2 = null;
            }
            sb.append(qUIModule2.getClass().getSimpleName());
            Trace.beginSection(StringBuilderCache.release(sb));
        }
        QUIModule qUIModule3 = this.rootUIModule;
        if (qUIModule3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule3 = null;
        }
        QUIModule qUIModule4 = this.rootUIModule;
        if (qUIModule4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule4 = null;
        }
        qUIModule3.setView(qUIModule4.onCreateView(context, null));
        if (this.DEBUG_TRACE) {
            Trace.endSection();
        }
        C1672170tVU.LIZJ(new ALambdaS864S0100000_33(this, 480));
        QUIModule qUIModule5 = this.rootUIModule;
        if (qUIModule5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule5 = null;
        }
        View view = qUIModule5.getView();
        Intrinsics.checkNotNull(view);
        this.rootView = view;
        QUIModule qUIModule6 = this.rootUIModule;
        if (qUIModule6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule6 = null;
        }
        View view2 = qUIModule6.getView();
        Intrinsics.checkNotNull(view2);
        QUIModule qUIModule7 = this.rootUIModule;
        if (qUIModule7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule7 = null;
        }
        view2.setVisibility(QUIModule.visibility$default(qUIModule7, null, 1, null));
        QUIModule qUIModule8 = this.rootUIModule;
        if (qUIModule8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule8 = null;
        }
        qUIModule8.setViewCreated$kiwi_release(true);
        QUIModule qUIModule9 = this.rootUIModule;
        if (qUIModule9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule9 = null;
        }
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        qUIModule9.onViewCreated(view3);
        C1672170tVU.LIZJ(new ALambdaS864S0100000_33(this, 481));
        HashMap<Class<?>, QUIModule> map = this.moduleCache;
        QUIModule qUIModule10 = this.rootUIModule;
        if (qUIModule10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule10 = null;
        }
        Class<?> cls = qUIModule10.getClass();
        QUIModule qUIModule11 = this.rootUIModule;
        if (qUIModule11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule11 = null;
        }
        map.put(cls, qUIModule11);
        QUIModule qUIModule12 = this.rootUIModule;
        if (qUIModule12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
            qUIModule12 = null;
        }
        if (qUIModule12.getSubModules() != null) {
            QUIModule qUIModule13 = this.rootUIModule;
            if (qUIModule13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
                qUIModule13 = null;
            }
            List<QUIModule> subModules = qUIModule13.getSubModules();
            Intrinsics.checkNotNull(subModules);
            for (QUIModule qUIModule14 : subModules) {
                if (this.DEBUG_TRACE) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initModule:");
                    sb2.append(qUIModule14.getClass().getSimpleName());
                    Trace.beginSection(StringBuilderCache.release(sb2));
                }
                if (lValueOf2 != null) {
                    lValueOf3 = Long.valueOf(lValueOf2.longValue() - System.nanoTime());
                } else {
                    lValueOf3 = null;
                }
                QUIModule qUIModule15 = this.rootUIModule;
                if (qUIModule15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootUIModule");
                    qUIModule15 = null;
                }
                initModule(qUIModule14, context, qUIModule15);
                if (lValueOf3 != null) {
                    lValueOf2 = Long.valueOf(lValueOf3.longValue() + System.nanoTime());
                } else {
                    lValueOf2 = null;
                }
                if (this.DEBUG_TRACE) {
                    Trace.endSection();
                }
                getWork().LIZ(new ALambdaS307S0300000_33(this, qUIModule14, context, 8));
            }
        }
        InterfaceC1652780t0D interfaceC1652780t0D = this.prefMonitor;
        if (interfaceC1652780t0D != null) {
            C1655100t3x c1655100t3x = (C1655100t3x) interfaceC1652780t0D;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onModuleInitialized, cost time ms = ");
            if (lValueOf2 != null) {
                lValueOf4 = Long.valueOf(lValueOf2.longValue() / 1000);
            }
            sb3.append(lValueOf4);
            c1655100t3x.LIZ(StringBuilderCache.release(sb3));
            final C1655150t42 c1655150t42 = c1655100t3x.LIZ;
            c1655150t42.getClass();
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.01bU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jLongValue;
                    C1655150t42 c1655150t422 = c1655150t42;
                    Long l = lValueOf2;
                    try {
                        JSONObject jSONObject = new JSONObject(c1655150t422.LIZ());
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        jSONObject.putOpt("module_init_time", Long.valueOf(jLongValue / 1000));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("tea_module_create_pref", jSONObject, "com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.ModulePreferenceLog", "com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.ModulePreferenceLog$reportModuleInitTime$1", "run", "()V", "0");
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.uim.fun1.ut.ModulePreferenceLog$reportModuleInitTime$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
        this.init = true;
    }

    public final void init(QUIModule root, Context context, Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        this.fragment = fragment;
        init(root, context, z);
    }

    private final void updateVisibility(QUIModule qUIModule, QModel qModel, boolean z, boolean z2) {
        boolean z3;
        if (z && !qUIModule.isOnly(qModel)) {
            qUIModule.setVisibility$kiwi_release(8);
        } else if (this.isHighPerfModeActive) {
            QConfig qConfigLIZ = C1672760tWR.LIZ();
            Intrinsics.checkNotNull(qConfigLIZ);
            InterfaceC816060Vt3 interfaceC816060Vt3LJI = qConfigLIZ.LJI();
            if ((interfaceC816060Vt3LJI.LIZ() == 1 && interfaceC816060Vt3LJI.LIZIZ().contains(qUIModule.moduleName())) || (interfaceC816060Vt3LJI.LIZ() == 2 && !interfaceC816060Vt3LJI.LIZJ().contains(qUIModule.moduleName()))) {
                updateVisibility$setUIModuleVisibility(this, qUIModule, qModel);
            } else {
                this.moduleVisibilityTimeRecord.put(qUIModule.moduleName(), 0L);
                qUIModule.setVisibility$kiwi_release(8);
            }
        } else {
            updateVisibility$setUIModuleVisibility(this, qUIModule, qModel);
        }
        if (z2 && !qUIModule.asyncUIOperated() && preloadModuleView(qUIModule)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (qUIModule.getSubModules() != null) {
            qUIModule.setChildOnly$kiwi_release(false);
            List<QUIModule> subModules = qUIModule.getSubModules();
            Intrinsics.checkNotNull(subModules);
            Iterator<QUIModule> it = subModules.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().isOnly(qModel)) {
                    qUIModule.setChildOnly$kiwi_release(true);
                    break;
                }
            }
            List<QUIModule> subModules2 = qUIModule.getSubModules();
            Intrinsics.checkNotNull(subModules2);
            Iterator<QUIModule> it2 = subModules2.iterator();
            while (it2.hasNext()) {
                updateVisibility(it2.next(), qModel, qUIModule.isChildOnly$kiwi_release(), z3);
            }
        }
    }

    public static /* synthetic */ void updateVisibility$default(QUIManager qUIManager, QUIModule qUIModule, QModel qModel, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                z2 = false;
            }
            qUIManager.updateVisibility(qUIModule, qModel, z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateVisibility");
    }
}
