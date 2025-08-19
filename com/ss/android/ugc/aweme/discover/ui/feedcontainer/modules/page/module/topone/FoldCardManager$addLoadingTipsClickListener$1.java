package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone;

import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* loaded from: classes15.dex */
public final class FoldCardManager$addLoadingTipsClickListener$1 implements View.OnClickListener {
    public final /* synthetic */ FoldCardManager a;

    public FoldCardManager$addLoadingTipsClickListener$1(FoldCardManager foldCardManager) {
        this.a = foldCardManager;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, FoldCardManager$addLoadingTipsClickListener$1.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[PHI: r7
      0x006e: PHI (r7v4 java.lang.Object) = (r7v0 java.lang.Object), (r7v5 java.lang.Object) binds: [B:27:0x006c, B:25:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076 A[PHI: r7
      0x0076: PHI (r7v3 java.lang.Object) = (r7v0 java.lang.Object), (r7v4 java.lang.Object) binds: [B:27:0x006c, B:29:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[PHI: r7 r8
      0x0079: PHI (r7v1 java.lang.Object) = (r7v3 java.lang.Object), (r7v4 java.lang.Object) binds: [B:31:0x0077, B:29:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0079: PHI (r8v0 java.lang.Object) = (r8v2 java.lang.Object), (r8v3 java.lang.Object) binds: [B:31:0x0077, B:29:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager$addLoadingTipsClickListener$1 r11, android.view.View r12) {
        /*
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r0 = r11.a
            X.0ZHL r0 = r0.r
            r3 = 0
            if (r0 == 0) goto L34
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L34
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L13
        L21:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L26
            r1 = r3
        L26:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto L34
            X.0YfX r1 = r1.LJJLIIIJJIZ()
            if (r1 == 0) goto L34
            r0 = 0
            r1.scrollToPositionWithOffset(r0, r0)
        L34:
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r2 = r11.a
            java.lang.String r1 = "onResume"
            r0 = 43
            kotlin.jvm.internal.AFLambdaS379S0000000_21 r0 = kotlin.jvm.internal.AFLambdaS379S0000000_21.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS379S0000000_21 r0 = (kotlin.jvm.internal.AFLambdaS379S0000000_21) r0
            r2.LJIIJ(r1, r0)
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r1 = r11.a
            r0 = 1
            r1.w = r0
            r1.LJIILLIIL(r0)
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r0 = r11.a
            X.0hc7 r0 = r0.f9531O
            if (r0 == 0) goto L54
            r0.LJJIZ()
        L54:
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r6 = r11.a
            r6.getClass()
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.google.gson.JsonObject r1 = r6.c
            java.lang.String r9 = ""
            if (r1 == 0) goto L6b
            java.lang.String r0 = "impr_id"
            com.google.gson.JsonElement r7 = r1.get(r0)
            if (r7 != 0) goto L6e
        L6b:
            r7 = r9
            if (r1 == 0) goto L76
        L6e:
            java.lang.String r0 = "search_result_id"
            com.google.gson.JsonElement r8 = r1.get(r0)
            if (r8 != 0) goto L79
        L76:
            r8 = r9
            if (r1 == 0) goto L82
        L79:
            java.lang.String r0 = "token_type"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L82
            r9 = r0
        L82:
            Y.ACallableS10S0500000_21 r4 = new Y.ACallableS10S0500000_21
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getBackgroundExecutor()
            bolts.Task.call(r4, r0)
            goto L92
        L90:
            r1 = r3
            goto L21
        L92:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lde
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lde
            if (r0 == 0) goto Lea
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lde
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lde
            if (r0 == 0) goto Lea
            java.lang.String r4 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lde
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lde
            r2.<init>()     // Catch: java.lang.Exception -> Lde
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lde
            r2.append(r0)     // Catch: java.lang.Exception -> Lde
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lde
            java.lang.String r0 = r11.toString()     // Catch: java.lang.Exception -> Lde
            r2.append(r0)     // Catch: java.lang.Exception -> Lde
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lde
            if (r12 == 0) goto Lcb
            java.lang.Class r0 = r12.getClass()     // Catch: java.lang.Exception -> Lde
            java.lang.String r3 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lde
        Lcb:
            r2.append(r3)     // Catch: java.lang.Exception -> Lde
            r2.append(r1)     // Catch: java.lang.Exception -> Lde
            r2.append(r4)     // Catch: java.lang.Exception -> Lde
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lde
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lde
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lde
            return
        Lde:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.FoldCardManager$addLoadingTipsClickListener$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_topone_FoldCardManager$addLoadingTipsClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager$addLoadingTipsClickListener$1.LIZ(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager$addLoadingTipsClickListener$1, android.view.View):void");
    }
}
