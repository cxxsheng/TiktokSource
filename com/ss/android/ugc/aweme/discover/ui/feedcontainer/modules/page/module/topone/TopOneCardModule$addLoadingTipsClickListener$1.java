package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone;

import X.C0XNL;
import X.C0ZHL;
import X.C874120YAt;
import X.InterfaceC1215000hc7;
import X.InterfaceC884120YfX;
import X.InterfaceC891850Ys0;
import Y.ACallableS10S0500000_21;
import android.view.View;
import bolts.Task;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;

/* loaded from: classes15.dex */
public final class TopOneCardModule$addLoadingTipsClickListener$1 implements View.OnClickListener {
    public final /* synthetic */ TopOneCardModule a;

    public TopOneCardModule$addLoadingTipsClickListener$1(TopOneCardModule topOneCardModule) {
        this.a = topOneCardModule;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, TopOneCardModule$addLoadingTipsClickListener$1.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(TopOneCardModule$addLoadingTipsClickListener$1 topOneCardModule$addLoadingTipsClickListener$1, View view) {
        Object obj;
        Object obj2;
        Object obj3;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        C0ZHL c0zhlB0 = topOneCardModule$addLoadingTipsClickListener$1.a.B0();
        String simpleName = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                interfaceC884120YfXLJJLIIIJJIZ.scrollToPositionWithOffset(0, 0);
            }
        }
        topOneCardModule$addLoadingTipsClickListener$1.a.B("onResume", AFLambdaS379S0000000_21.get$arr$(44));
        TopOneCardModule topOneCardModule = topOneCardModule$addLoadingTipsClickListener$1.a;
        topOneCardModule.f9539t = 1;
        topOneCardModule.a1(true);
        InterfaceC1215000hc7 interfaceC1215000hc7 = topOneCardModule$addLoadingTipsClickListener$1.a.Q;
        if (interfaceC1215000hc7 != null) {
            interfaceC1215000hc7.LJJIZ();
        }
        TopOneCardModule topOneCardModule2 = topOneCardModule$addLoadingTipsClickListener$1.a;
        topOneCardModule2.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        JsonObject jsonObject = topOneCardModule2.e;
        Object obj4 = "";
        if (jsonObject == null || (obj = jsonObject.get("impr_id")) == null) {
            obj = "";
        }
        JsonObject jsonObject2 = topOneCardModule2.e;
        if (jsonObject2 == null || (obj2 = jsonObject2.get("search_result_id")) == null) {
            obj2 = "";
        }
        JsonObject jsonObject3 = topOneCardModule2.e;
        if (jsonObject3 != null && (obj3 = jsonObject3.get("token_type")) != null) {
            obj4 = obj3;
        }
        Task.call(new ACallableS10S0500000_21(eventMapBuilderNewBuilder, topOneCardModule2, obj, obj2, obj4, 1), ThreadPoolHelper.getBackgroundExecutor());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(topOneCardModule$addLoadingTipsClickListener$1.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.TopOneCardModule$addLoadingTipsClickListener$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_topone_TopOneCardModule$addLoadingTipsClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
