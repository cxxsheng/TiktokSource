package com.ss.android.ugc.aweme.homepage.tab.mob;

import X.C1241530iIu;
import X.C1BTG;
import X.C2208461BOv;
import X.C409880FvT;
import X.C781740Uen;
import X.InterfaceC2208311BOg;
import X.InterfaceC854610XXs;
import Y.AConsumerS107S0100000_20;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.adaptation.AdaptationScreenUtils;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.HpTopTabShowEventAddParamsExp;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageTabMobHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HomepageTabMobHelper {
    public static String LIZ = "";

    static {
        AppMonitor.INSTANCE.getAppQuitOb().subscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(155), 38));
    }

    @JvmStatic
    public static final void LIZJ(final String str, final C781740Uen c781740Uen, final C409880FvT c409880FvT) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            C1241530iIu.LIZIZ.LIZ().post(new Runnable() { // from class: X.0Xb3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = HomepageTabMobHelper.LIZ;
                    HomepageTabMobHelper.LIZ(str, c781740Uen, c409880FvT);
                }
            });
        } else {
            LIZ(str, c781740Uen, c409880FvT);
        }
    }

    public static void LIZ(String str, C781740Uen c781740Uen, C409880FvT c409880FvT) {
        Object objCreateFailure;
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        try {
            List<String> listLIZLLL = interfaceC2208311BOgLIZIZ.LIZLLL();
            LIZIZ(listLIZLLL.size(), c409880FvT, listLIZLLL, interfaceC2208311BOgLIZIZ.LIZJ(), str, c781740Uen);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.mob.hom21", "dord", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobTopTabShow failed, ");
            sb.append(thM1869exceptionOrNullimpl);
            c1btg.LIZ("HomepageTabMobHelper", StringBuilderCache.release(sb));
        }
    }

    @JvmStatic
    public static final void LIZIZ(int i, C409880FvT c409880FvT, List<String> list, List<String> list2, String str, C781740Uen c781740Uen) {
        Object objValueOf;
        boolean z;
        String str2;
        float f;
        Object objCreateFailure;
        Map<? extends String, ? extends String> map;
        Map<String, Map<String, String>> map2;
        int i2;
        Boolean bool;
        Map<String, Boolean> map3;
        InterfaceC854610XXs interfaceC854610XXs;
        String currentTabId;
        Map<String, Object> map4;
        Set<Map.Entry<String, Object>> setEntrySet;
        List listReversed = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_num", i);
        if (c409880FvT != null) {
            objValueOf = Integer.valueOf(c409880FvT.LIZIZ);
        } else {
            objValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("total_tab_num", objValueOf);
        int i3 = 0;
        if (c409880FvT != null && c409880FvT.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_slidable", str2);
        eventMapBuilderNewBuilder.appendParam("report_reason", str);
        if (c781740Uen != null && (map4 = c781740Uen.LIZIZ) != null && (setEntrySet = map4.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        Iterator it2 = listReversed.iterator();
        int i4 = 0;
        while (true) {
            if (it2.hasNext()) {
                Object next = it2.next();
                C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                if (Intrinsics.areEqual(next, C2208461BOv.LJ("homepage_home", true))) {
                    break;
                } else {
                    i4++;
                }
            } else {
                i4 = -1;
                break;
            }
        }
        int i5 = 0;
        for (Object obj : listReversed) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) obj;
            if (i5 >= i4) {
                i2 = (i5 - i4) + 1;
            } else {
                i2 = i5 - i4;
            }
            String str4 = "homepage_hot_container";
            if (Intrinsics.areEqual(str3, "homepage_hot_container")) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && (interfaceC854610XXs = (InterfaceC854610XXs) topTabAbility.getTabAbility(InterfaceC854610XXs.class)) != null && (currentTabId = interfaceC854610XXs.getCurrentTabId()) != null) {
                    str4 = currentTabId;
                }
            } else {
                str4 = str3;
            }
            if (i2 >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hp_order_plus_");
                sb.append(Math.abs(i2));
                eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb), str4);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hp_order_minus_");
                sb2.append(Math.abs(i2));
                eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb2), str4);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("order_");
            sb3.append(i6);
            eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb3), str4);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str4);
            sb4.append("_order");
            eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb4), i6);
            C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
            eventMapBuilderNewBuilder.appendParam("hp_anchor_tab", C2208461BOv.LJ("homepage_home", true));
            if (c409880FvT != null && (map3 = c409880FvT.LIZJ) != null) {
                bool = map3.get(str3);
            } else {
                bool = null;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str4);
            sb5.append("_show");
            eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb5), Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
            i5 = i6;
        }
        for (Object obj2 : list2) {
            int i7 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str5 = (String) obj2;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("hp_bottom_order_");
            sb6.append(i7);
            eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb6), str5);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("hp_bottom_");
            sb7.append(str5);
            sb7.append("_order");
            eventMapBuilderNewBuilder.appendParam(StringBuilderCache.release(sb7), i7);
            i3 = i7;
        }
        eventMapBuilderNewBuilder.appendParam("hp_bottom_tab_num", list2.size());
        float f2 = 0.0f;
        if (c409880FvT != null) {
            f = c409880FvT.LIZLLL;
        } else {
            f = 0.0f;
        }
        eventMapBuilderNewBuilder.appendParam("left_tab_show_percent", Float.valueOf(f));
        if (c409880FvT != null) {
            f2 = c409880FvT.LJ;
        }
        eventMapBuilderNewBuilder.appendParam("right_tab_show_percent", Float.valueOf(f2));
        if (CollectionsKt___CollectionsKt.contains((List) HpTopTabShowEventAddParamsExp.LIZIZ.getValue(), str)) {
            try {
                Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                WindowManager windowManager = (WindowManager) systemService;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                eventMapBuilderNewBuilder.appendParam("screen_scale", Float.valueOf(displayMetrics.density));
                if (Build.VERSION.SDK_INT >= 30) {
                    Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
                    Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                    eventMapBuilderNewBuilder.appendParam("hp_width_px", bounds.width());
                    eventMapBuilderNewBuilder.appendParam("hp_height_px", bounds.height());
                    eventMapBuilderNewBuilder.appendParam("hp_logic_width", (int) (bounds.width() / displayMetrics.density));
                    eventMapBuilderNewBuilder.appendParam("hp_logic_height", (int) (bounds.height() / displayMetrics.density));
                } else {
                    eventMapBuilderNewBuilder.appendParam("hp_width_px", displayMetrics.widthPixels);
                    eventMapBuilderNewBuilder.appendParam("hp_height_px", displayMetrics.heightPixels);
                    eventMapBuilderNewBuilder.appendParam("hp_logic_width", (int) (displayMetrics.widthPixels / displayMetrics.density));
                    eventMapBuilderNewBuilder.appendParam("hp_logic_height", (int) (displayMetrics.heightPixels / displayMetrics.density));
                }
                if (c409880FvT == null) {
                    map = null;
                } else {
                    map = c409880FvT.LJFF;
                }
                eventMapBuilderNewBuilder.appendParam(map);
                if (c409880FvT != null && (map2 = c409880FvT.LJI) != null) {
                    for (Map.Entry<String, Map<String, String>> entry2 : map2.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                    }
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.mob.hom21", "mtoptabs", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1BTG.LIZIZ.LIZIZ("HomepageTabMobHelper", "HpTopTabShowEventAddParamsExp failed", thM1869exceptionOrNullimpl);
            }
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            eventMapBuilderNewBuilder.appendParam("hp_bottom_navigation_bar_height", UIUtils.px2dip(topActivity, AdaptationScreenUtils.LIZ(topActivity)));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("top_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomepageTabMobHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomepageTabMobHelper", "mobTopTabShow", "(ILcom/ss/android/ugc/aweme/homepage/tab/top/TabMetaInfo;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/ss/android/ugc/aweme/homepage/multitabs/utils/MultiTabChangeEvent$TabChangeParams;)V", ProfileManager.VERSION);
    }
}
