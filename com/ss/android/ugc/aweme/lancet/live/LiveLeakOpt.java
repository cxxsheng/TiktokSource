package com.ss.android.ugc.aweme.lancet.live;

import X.AbstractC1526910pjC;
import X.C2272511DqQ;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.SettingLiveKitLeakOptControlExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class LiveLeakOpt {
    public static long lastCheckRecordTime;
    public static long lastCheckTime;
    public static int version;
    public static final LiveLeakOpt INSTANCE = new LiveLeakOpt();
    public static final Lazy exitActs$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(211));
    public static final Lazy exitFrags$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(212));
    public static final Lazy enterFrags$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(210));
    public static final Lazy mainHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(430));
    public static final Lazy isWidgetContextFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(143));
    public static final Lazy isLogEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(142));

    private final List<WeakReference<Fragment>> getExitFrags() {
        return (List) exitFrags$delegate.getValue();
    }

    private final boolean isLogEnable() {
        return ((Boolean) isLogEnable$delegate.getValue()).booleanValue();
    }

    public final Map<Long, WeakReference<Fragment>> getEnterFrags() {
        return (Map) enterFrags$delegate.getValue();
    }

    public final List<WeakReference<Activity>> getExitActs() {
        return (List) exitActs$delegate.getValue();
    }

    public final Handler getMainHandler() {
        return (Handler) mainHandler$delegate.getValue();
    }

    public final boolean isWidgetContextFix() {
        return ((Boolean) isWidgetContextFix$delegate.getValue()).booleanValue();
    }

    public final boolean isOver() {
        int size = KitHolder.INSTANCE.getWidgets().size();
        C2272511DqQ c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ();
        if (c2272511DqQLIZ == null) {
            c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ;
        }
        if (size > c2272511DqQLIZ.LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    public final void checkHolder() {
        WidgetManager widgetManager;
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = KitHolder.INSTANCE.getWidgets().iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                Widget widget = (Widget) weakReference.get();
                if (widget != null) {
                    Widget.WidgetCallback widgetCallback = widget.widgetCallback;
                    if (widgetCallback != null && (widgetManager = widgetCallback.getWidgetManager()) != null) {
                        if (widgetManager.getActivity() == null) {
                            if (widget != null) {
                            }
                        }
                    }
                    if (widget.context == null) {
                    }
                }
                linkedHashSet.add(weakReference);
            }
            KitHolder.INSTANCE.getWidgets().removeAll(linkedHashSet);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.l.LiveLeakOpt", "checkHolder", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("LiveLeakOpt", "checkHolder error", e);
        }
    }

    public final void exitFrag(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        getExitFrags().add(new WeakReference<>(fragment));
        QmiHandler.removeCallbacksAndMessages2(getMainHandler(), getExitFrags());
        Handler mainHandler = getMainHandler();
        RunnableC2432091 runnableC2432091 = new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt.exitFrag.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveLeakOpt.INSTANCE.delayFixFragLeak(false);
            }
        };
        List<WeakReference<Fragment>> exitFrags = getExitFrags();
        C2272511DqQ c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ();
        if (c2272511DqQLIZ == null) {
            c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ;
        }
        mainHandler.postDelayed(runnableC2432091, exitFrags, c2272511DqQLIZ.LJFF());
    }

    private final boolean isInList(Activity activity) {
        String name;
        List<String> listLIZ;
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        if (name == null || name.length() == 0) {
            return false;
        }
        C2272511DqQ c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ();
        if (((c2272511DqQLIZ == null || (listLIZ = c2272511DqQLIZ.LIZ()) == null) && (listLIZ = SettingLiveKitLeakOptControlExp.LIZ.LIZ()) == null) || listLIZ.isEmpty()) {
            return false;
        }
        log("leakFix_act", name);
        for (Object obj : listLIZ) {
            if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) obj, false, 2, (Object) null)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void enter(Activity activity) {
        Boolean boolLJIIL;
        if (!SettingLiveKitLeakOptControlExp.LIZIZ() || !isInList(activity)) {
            return;
        }
        version++;
        KitHolder.INSTANCE.setEnable(true);
        if (activity instanceof FragmentActivity) {
            C2272511DqQ c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ();
            if (((c2272511DqQLIZ != null && (boolLJIIL = c2272511DqQLIZ.LJIIL()) != null) || (boolLJIIL = SettingLiveKitLeakOptControlExp.LIZ.LJIIL()) != null) && boolLJIIL.booleanValue()) {
                FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                supportFragmentManager.registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt.enter.1
                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public void onFragmentDestroyed(FragmentManager fm, Fragment fragment) {
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        super.onFragmentDestroyed(fm, fragment);
                        if (SettingLiveKitLeakOptControlExp.LIZJ() && StringsKt__StringsKt.contains$default((CharSequence) fragment.getClass().getName(), (CharSequence) "WidgetManager", false, 2, (Object) null)) {
                            LiveLeakOpt.INSTANCE.exitFrag(fragment);
                            return;
                        }
                        C2272511DqQ c2272511DqQLIZ2 = SettingLiveKitLeakOptControlExp.LIZ();
                        if (c2272511DqQLIZ2 == null) {
                            c2272511DqQLIZ2 = SettingLiveKitLeakOptControlExp.LIZ;
                        }
                        long jLIZLLL = c2272511DqQLIZ2.LIZLLL();
                        if (jLIZLLL <= 0 || !StringsKt__StringsKt.contains$default((CharSequence) fragment.getClass().getName(), (CharSequence) "LivePlayFragment", false, 2, (Object) null)) {
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() - LiveLeakOpt.lastCheckTime;
                        C2272511DqQ c2272511DqQLIZ3 = SettingLiveKitLeakOptControlExp.LIZ();
                        if (c2272511DqQLIZ3 == null) {
                            c2272511DqQLIZ3 = SettingLiveKitLeakOptControlExp.LIZ;
                        }
                        if (jCurrentTimeMillis <= c2272511DqQLIZ3.LJIIIZ()) {
                            return;
                        }
                        LiveLeakOpt liveLeakOpt = LiveLeakOpt.INSTANCE;
                        if (!liveLeakOpt.isOver()) {
                            return;
                        }
                        LiveLeakOpt.lastCheckTime = System.currentTimeMillis();
                        liveLeakOpt.getMainHandler().postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt$enter$1$onFragmentDestroyed$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LiveLeakOpt liveLeakOpt2 = LiveLeakOpt.INSTANCE;
                                liveLeakOpt2.delayFixFragLeak(false);
                                liveLeakOpt2.checkHolder();
                            }
                        }, jLIZLLL);
                    }

                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public void onFragmentCreated(FragmentManager fm, Fragment fragment, Bundle bundle) {
                        Boolean boolLJIILJJIL;
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        super.onFragmentCreated(fm, fragment, bundle);
                        C2272511DqQ c2272511DqQLIZ2 = SettingLiveKitLeakOptControlExp.LIZ();
                        if (((c2272511DqQLIZ2 != null && (boolLJIILJJIL = c2272511DqQLIZ2.LJIILJJIL()) != null) || (boolLJIILJJIL = SettingLiveKitLeakOptControlExp.LIZ.LJIILJJIL()) != null) && boolLJIILJJIL.booleanValue() && StringsKt__StringsKt.contains$default((CharSequence) fragment.getClass().getName(), (CharSequence) "WidgetManager", false, 2, (Object) null)) {
                            LiveLeakOpt.INSTANCE.getEnterFrags().put(Long.valueOf(System.currentTimeMillis()), new WeakReference<>(fragment));
                        }
                    }
                }, true);
            }
        }
    }

    public final void exit(Activity activity) {
        if (!SettingLiveKitLeakOptControlExp.LIZIZ() || !isInList(activity)) {
            return;
        }
        int i = version - 1;
        version = i;
        if (i <= 0) {
            KitHolder.INSTANCE.setEnable(false);
        }
        getExitActs().add(new WeakReference<>(activity));
        QmiHandler.removeCallbacksAndMessages2(getMainHandler(), null);
        lastCheckTime = System.currentTimeMillis();
        Handler mainHandler = getMainHandler();
        RunnableC2432081 runnableC2432081 = new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt.exit.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity activity2;
                Activity activity3;
                WidgetManager widgetManager;
                Context context;
                ViewGroup viewGroup;
                Context context2;
                ViewGroup viewGroup2;
                DefaultLynxDelegate defaultLynxDelegate;
                ViewGroup viewGroup3;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    LiveLeakOpt liveLeakOpt = LiveLeakOpt.INSTANCE;
                    liveLeakOpt.delayFixFragLeak(true);
                    Iterator<T> it = liveLeakOpt.getExitActs().iterator();
                    while (it.hasNext()) {
                        Activity activity4 = (Activity) ((WeakReference) it.next()).get();
                        if (activity4 != null) {
                            for (Map.Entry<String, WeakReference<LynxView>> entry : KitHolder.INSTANCE.getLynxViewMap().entrySet()) {
                                LynxView lynxView = entry.getValue().get();
                                if (lynxView instanceof AnnieXLynxView) {
                                    if (((AnnieXLynxView) lynxView).getContext() == null) {
                                        arrayList.add(entry.getKey());
                                    } else if (Intrinsics.areEqual(((AnnieXLynxView) lynxView).getContext(), activity4)) {
                                        ((AnnieXLynxView) lynxView).destroy();
                                        ViewParent parent = ((AnnieXLynxView) lynxView).getParent();
                                        if ((parent instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent) != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, lynxView);
                                        }
                                        arrayList.add(entry.getKey());
                                        LiveLeakOpt.INSTANCE.log("leakFix_lynx", entry.getKey());
                                    }
                                } else {
                                    arrayList.add(entry.getKey());
                                }
                            }
                            for (Map.Entry<String, WeakReference<LynxKitView>> entry2 : KitHolder.INSTANCE.getKitViewMap().entrySet()) {
                                LynxKitView lynxKitView = entry2.getValue().get();
                                if (lynxKitView != null) {
                                    LynxView lynxViewRealView = lynxKitView.realView();
                                    if (lynxViewRealView != null && lynxViewRealView.getContext() != null) {
                                        if (lynxViewRealView == null) {
                                            context2 = null;
                                        } else {
                                            context2 = lynxViewRealView.getContext();
                                        }
                                        if (Intrinsics.areEqual(context2, activity4)) {
                                            lynxKitView.a.getServiceContext().LIZIZ();
                                            IKitViewService.DefaultImpls.destroy$default(lynxKitView, false, 1, null);
                                            AbstractC1526910pjC delegate = lynxKitView.getDelegate();
                                            if ((delegate instanceof DefaultLynxDelegate) && (defaultLynxDelegate = (DefaultLynxDelegate) delegate) != null) {
                                                defaultLynxDelegate.setLynxBDXBridge(null);
                                            }
                                            ViewParent parent2 = lynxViewRealView.getParent();
                                            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, lynxViewRealView);
                                            }
                                            arrayList2.add(entry2.getKey());
                                            LiveLeakOpt.INSTANCE.log("leakFix_kit", entry2.getKey());
                                        }
                                    } else {
                                        arrayList2.add(entry2.getKey());
                                    }
                                } else {
                                    arrayList2.add(entry2.getKey());
                                }
                            }
                            for (Map.Entry<String, WeakReference<WebKitView>> entry3 : KitHolder.INSTANCE.getWebKitViewMap().entrySet()) {
                                WebKitView webKitView = entry3.getValue().get();
                                if (webKitView != null) {
                                    SSWebView sSWebView = webKitView.h;
                                    if ((sSWebView instanceof View) && sSWebView != null && sSWebView.getContext() != null) {
                                        if (sSWebView == null) {
                                            context = null;
                                        } else {
                                            context = sSWebView.getContext();
                                        }
                                        if (Intrinsics.areEqual(context, activity4)) {
                                            webKitView.a.getServiceContext().LIZIZ();
                                            IKitViewService.DefaultImpls.destroy$default(webKitView, false, 1, null);
                                            ViewParent parent3 = sSWebView.getParent();
                                            if ((parent3 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent3) != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, sSWebView);
                                            }
                                            arrayList2.add(entry3.getKey());
                                            LiveLeakOpt.INSTANCE.log("leakFix_web", entry3.getKey());
                                        }
                                    } else {
                                        arrayList2.add(entry3.getKey());
                                    }
                                } else {
                                    arrayList2.add(entry3.getKey());
                                }
                            }
                            Iterator<T> it2 = KitHolder.INSTANCE.getWidgets().iterator();
                            while (it2.hasNext()) {
                                WeakReference weakReference = (WeakReference) it2.next();
                                Widget widget = (Widget) weakReference.get();
                                if (widget != null) {
                                    Widget.WidgetCallback widgetCallback = widget.widgetCallback;
                                    if (widgetCallback != null && (widgetManager = widgetCallback.getWidgetManager()) != null) {
                                        activity2 = widgetManager.getActivity();
                                    } else {
                                        activity2 = null;
                                    }
                                    Context context3 = widget.context;
                                    if (context3 instanceof Activity) {
                                        activity3 = (Activity) context3;
                                    } else {
                                        activity3 = null;
                                    }
                                    if (activity2 == null && activity3 == null) {
                                        linkedHashSet.add(weakReference);
                                    } else {
                                        String str = "";
                                        if (activity2 != null && Intrinsics.areEqual(activity2, activity4)) {
                                            widget.widgetCallback = DummyWidgetCallback.INSTANCE;
                                            linkedHashSet.add(weakReference);
                                            LiveLeakOpt liveLeakOpt2 = LiveLeakOpt.INSTANCE;
                                            String widgetTag = widget.getWidgetTag();
                                            if (widgetTag == null) {
                                                widgetTag = "";
                                            }
                                            liveLeakOpt2.log("leakFix_wCallback", widgetTag);
                                        }
                                        LiveLeakOpt liveLeakOpt3 = LiveLeakOpt.INSTANCE;
                                        if (liveLeakOpt3.isWidgetContextFix() && activity3 != null && Intrinsics.areEqual(activity3, activity4)) {
                                            widget.context = null;
                                            linkedHashSet.add(weakReference);
                                            String widgetTag2 = widget.getWidgetTag();
                                            if (widgetTag2 != null) {
                                                str = widgetTag2;
                                            }
                                            liveLeakOpt3.log("leakFix_wContext", str);
                                        }
                                    }
                                } else {
                                    linkedHashSet.add(weakReference);
                                }
                            }
                        }
                    }
                    KitHolder kitHolder = KitHolder.INSTANCE;
                    CollectionsKt__MutableCollectionsKt.removeAll(kitHolder.getLynxViewMap().entrySet(), new Function1<Map.Entry<? extends String, ? extends WeakReference<LynxView>>, Boolean>() { // from class: com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt.exit.1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends WeakReference<LynxView>> entry4) {
                            Map.Entry<? extends String, ? extends WeakReference<LynxView>> it3 = entry4;
                            Intrinsics.checkNotNullParameter(it3, "it");
                            return Boolean.valueOf(arrayList.contains(it3.getKey()));
                        }
                    });
                    CollectionsKt__MutableCollectionsKt.removeAll(kitHolder.getKitViewMap().entrySet(), new Function1<Map.Entry<? extends String, ? extends WeakReference<LynxKitView>>, Boolean>() { // from class: com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt.exit.1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends WeakReference<LynxKitView>> entry4) {
                            Map.Entry<? extends String, ? extends WeakReference<LynxKitView>> it3 = entry4;
                            Intrinsics.checkNotNullParameter(it3, "it");
                            return Boolean.valueOf(arrayList2.contains(it3.getKey()));
                        }
                    });
                    CollectionsKt__MutableCollectionsKt.removeAll(kitHolder.getWebKitViewMap().entrySet(), new Function1<Map.Entry<? extends String, ? extends WeakReference<WebKitView>>, Boolean>() { // from class: com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt.exit.1.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<? extends String, ? extends WeakReference<WebKitView>> entry4) {
                            Map.Entry<? extends String, ? extends WeakReference<WebKitView>> it3 = entry4;
                            Intrinsics.checkNotNullParameter(it3, "it");
                            return Boolean.valueOf(arrayList2.contains(it3.getKey()));
                        }
                    });
                    kitHolder.getWidgets().removeAll(linkedHashSet);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.l.LiveLeakOpt$exit$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("LiveLeakOpt", "release error", e);
                }
                LiveLeakOpt.INSTANCE.getExitActs().clear();
            }
        };
        C2272511DqQ c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ();
        if (c2272511DqQLIZ == null) {
            c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ;
        }
        mainHandler.postDelayed(runnableC2432081, c2272511DqQLIZ.LJFF());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void delayFixFragLeak(boolean r13) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt.delayFixFragLeak(boolean):void");
    }

    public final void log(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        isLogEnable();
    }
}
