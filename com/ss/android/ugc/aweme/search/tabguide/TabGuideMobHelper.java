package com.ss.android.ugc.aweme.search.tabguide;

import X.C1174960gZX;
import X.C1180540giX;
import X.C1180760git;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent;
import com.ss.android.ugc.aweme.search.tabguide.mob.TabGuideClickMobEvent;
import com.ss.android.ugc.aweme.search.tabguide.mob.TabGuideHideMobEvent;
import com.ss.android.ugc.aweme.search.tabguide.mob.TabGuideRequestMobEvent;
import com.ss.android.ugc.aweme.search.tabguide.mob.TabGuideShowFailedMobEvent;
import com.ss.android.ugc.aweme.search.tabguide.mob.TabGuideShowMobEvent;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class TabGuideMobHelper {
    public static final TabGuideMobHelper LIZ = new TabGuideMobHelper();
    public static ExecutorService LIZIZ;

    public static void LJII() {
        final C1180540giX c1180540giXLIZIZ = C1174960gZX.LIZIZ();
        if (c1180540giXLIZIZ == null) {
            return;
        }
        c1180540giXLIZIZ.f = null;
        c1180540giXLIZIZ.e.clear();
        if (TabGuideHighCpuOpt.LIZ()) {
            ExecutorService executorService = LIZIZ;
            if (executorService != null) {
                executorService.shutdownNow();
            }
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            LIZIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.execute(new Runnable() { // from class: X.0giu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    while (true) {
                        if (c1180540giXLIZIZ.f != null) {
                            TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                            C1180540giX c1180540giX = c1180540giXLIZIZ;
                            tabGuideMobHelper.getClass();
                            TabGuideMobHelper.LIZLLL(c1180540giX);
                        }
                    }
                }
            });
            ThreadsKt.thread$default(false, false, null, null, 0, AFLambdaS324S0000000_26.get$arr$(816), 31, null);
        }
    }

    public static void LIZLLL(C1180540giX c1180540giX) {
        String str;
        String str2;
        while (!c1180540giX.e.isEmpty()) {
            try {
                BaseTabGuideMobEvent<?> baseTabGuideMobEventPoll = c1180540giX.e.poll();
                if (baseTabGuideMobEventPoll != null) {
                    C1180760git c1180760git = c1180540giX.f;
                    String str3 = null;
                    if (c1180760git != null) {
                        str = c1180760git.LIZ;
                    } else {
                        str = null;
                    }
                    baseTabGuideMobEventPoll.LJJLL(str);
                    C1180760git c1180760git2 = c1180540giX.f;
                    if (c1180760git2 != null) {
                        str2 = c1180760git2.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    baseTabGuideMobEventPoll.LJJLIIIJ(str2);
                    C1180760git c1180760git3 = c1180540giX.f;
                    if (c1180760git3 != null) {
                        str3 = c1180760git3.LIZJ;
                    }
                    baseTabGuideMobEventPoll.LJJLIIIJL(str3);
                    baseTabGuideMobEventPoll.post();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.tab6.tab29", "mpen1liinn", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
    }

    public static void LIZJ(C1180760git generalSearchMobData, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(generalSearchMobData, "generalSearchMobData");
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1180540giX c1180540giXLIZ = C1174960gZX.LIZ(activity);
        c1180540giXLIZ.f = generalSearchMobData;
        LIZLLL(c1180540giXLIZ);
    }

    public static void LIZIZ(IconInfo iconInfo, String str, String str2) {
        TabGuideShowFailedMobEvent tabGuideShowFailedMobEvent = new TabGuideShowFailedMobEvent();
        tabGuideShowFailedMobEvent.LJJI("fail_type", str2);
        LJIIIIZZ(iconInfo, str, tabGuideShowFailedMobEvent);
    }

    public static void LJFF(IconInfo iconInfo, String str, String str2) {
        TabGuideHideMobEvent tabGuideHideMobEvent = new TabGuideHideMobEvent();
        tabGuideHideMobEvent.LJJI("hide_type", str2);
        LJIIIIZZ(iconInfo, str, tabGuideHideMobEvent);
    }

    public static void LIZ(IconInfo iconInfo, String str, Long l) {
        String string;
        TabGuideShowMobEvent tabGuideShowMobEvent = new TabGuideShowMobEvent();
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        tabGuideShowMobEvent.LJJI("request_time_gap", string);
        LJIIIIZZ(iconInfo, str, tabGuideShowMobEvent);
    }

    public static void LJI(String str, String returnType, List list) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IconInfo iconInfo = (IconInfo) it.next();
            TabGuideMobHelper tabGuideMobHelper = LIZ;
            TabGuideRequestMobEvent tabGuideRequestMobEvent = new TabGuideRequestMobEvent();
            tabGuideRequestMobEvent.LJJI("return_type", returnType);
            tabGuideMobHelper.getClass();
            LJIIIIZZ(iconInfo, str, tabGuideRequestMobEvent);
        }
    }

    public static void LJ(IconInfo iconInfo, String str, String str2) {
        String text;
        String str3;
        String string;
        String tabType;
        String str4;
        TabGuideClickMobEvent tabGuideClickMobEvent = new TabGuideClickMobEvent();
        tabGuideClickMobEvent.LJJZ(str);
        Boolean boolValueOf = null;
        if (iconInfo != null) {
            text = iconInfo.getText();
        } else {
            text = null;
        }
        tabGuideClickMobEvent.LJJI("words_content", text);
        Intrinsics.checkNotNull(tabGuideClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent");
        if (iconInfo != null && iconInfo.getFromCommodityCenter()) {
            str3 = "search_order_center";
        } else {
            str3 = "general_search";
        }
        tabGuideClickMobEvent.LJJIJIIJI(str3);
        if (iconInfo != null) {
            string = Integer.valueOf(iconInfo.getType()).toString();
        } else {
            string = null;
        }
        tabGuideClickMobEvent.LJJI("guide_type", string);
        Intrinsics.checkNotNull(tabGuideClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent");
        if (iconInfo != null) {
            tabType = iconInfo.getTabType();
        } else {
            tabType = null;
        }
        tabGuideClickMobEvent.LJJI("tab_name", tabType);
        Intrinsics.checkNotNull(tabGuideClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent");
        if (iconInfo != null) {
            boolValueOf = Boolean.valueOf(iconInfo.getClickable());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        tabGuideClickMobEvent.LJJI("clickable", str4);
        Intrinsics.checkNotNull(tabGuideClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent");
        tabGuideClickMobEvent.LJJLL(str2);
        tabGuideClickMobEvent.LJJLIIIJ(str2);
        tabGuideClickMobEvent.LJJLIIIJL(str2);
        tabGuideClickMobEvent.post();
    }

    public static void LJIIIIZZ(IconInfo iconInfo, String str, BaseTabGuideMobEvent baseTabGuideMobEvent) {
        String text;
        String str2;
        String string;
        String tabType;
        String str3;
        baseTabGuideMobEvent.LJJZ(str);
        Boolean boolValueOf = null;
        if (iconInfo != null) {
            text = iconInfo.getText();
        } else {
            text = null;
        }
        baseTabGuideMobEvent.LJJI("words_content", text);
        Intrinsics.checkNotNull(baseTabGuideMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent");
        if (iconInfo != null && iconInfo.getFromCommodityCenter()) {
            str2 = "search_order_center";
        } else {
            str2 = "general_search";
        }
        baseTabGuideMobEvent.LJJIJIIJI(str2);
        if (iconInfo != null) {
            string = Integer.valueOf(iconInfo.getType()).toString();
        } else {
            string = null;
        }
        baseTabGuideMobEvent.LJJI("guide_type", string);
        Intrinsics.checkNotNull(baseTabGuideMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent");
        if (iconInfo != null) {
            tabType = iconInfo.getTabType();
        } else {
            tabType = null;
        }
        baseTabGuideMobEvent.LJJI("tab_name", tabType);
        Intrinsics.checkNotNull(baseTabGuideMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent");
        if (iconInfo != null) {
            boolValueOf = Boolean.valueOf(iconInfo.getClickable());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        baseTabGuideMobEvent.LJJI("clickable", str3);
        Intrinsics.checkNotNull(baseTabGuideMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.tabguide.mob.BaseTabGuideMobEvent");
        C1180540giX c1180540giXLIZIZ = C1174960gZX.LIZIZ();
        if (c1180540giXLIZIZ != null) {
            C1180760git c1180760git = c1180540giXLIZIZ.f;
            if (c1180760git != null) {
                baseTabGuideMobEvent.LJJLL(c1180760git.LIZ);
                baseTabGuideMobEvent.LJJLIIIJ(c1180760git.LIZIZ);
                baseTabGuideMobEvent.LJJLIIIJL(c1180760git.LIZJ);
                baseTabGuideMobEvent.post();
                return;
            }
            try {
                LinkedBlockingQueue<BaseTabGuideMobEvent<?>> linkedBlockingQueue = c1180540giXLIZIZ.e;
                if (linkedBlockingQueue == null) {
                    return;
                }
                linkedBlockingQueue.add(baseTabGuideMobEvent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.tab6.tab29", "rea1m", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
