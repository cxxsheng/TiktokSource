package com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea;

import X.C0N4B;
import X.C0N4C;
import X.C0XNL;
import X.C5643021u;
import X.C590830Mze;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.widget.BadgeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ToolViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int j = 0;
    public final C0N4B a;
    public final C590830Mze b;
    public final C0N4C c;
    public final Function0<Boolean> d;
    public final Context e;
    public final SimpleDraweeView f;
    public final TextView g;
    public final BadgeView h;
    public ToolVO i;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038 A[Catch: Exception -> 0x003f, TRY_LEAVE, TryCatch #0 {Exception -> 0x003f, blocks: (B:16:0x0038, B:13:0x002d, B:15:0x0033), top: B:37:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: Exception -> 0x0084, TRY_LEAVE, TryCatch #1 {Exception -> 0x0084, blocks: (B:28:0x0072, B:30:0x0078, B:31:0x007d), top: B:40:0x0072 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2() {
        /*
            r8 = this;
            X.0Mze r0 = r8.b
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r0.LIZIZ()
            r7 = 0
            if (r0 == 0) goto L2b
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle$SearchStyle r0 = r0.getSearchStyle()
            if (r0 == 0) goto L2b
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle$BadgeStyle r0 = r0.getBadgeStyle()
            if (r0 == 0) goto L2b
            java.lang.String r0 = r0.getTextColor()
        L19:
            java.lang.String r2 = X.C01SQ.LIZ(r0)
            r1 = 2131106285(0x7f0619ed, float:1.7825117E38)
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "sebadsty"
            java.lang.String r3 = "c.b.a.sh.ma.ho.car.hea1.too11.too15"
            if (r2 == 0) goto L38
            goto L2d
        L2b:
            r0 = r7
            goto L19
        L2d:
            int r0 = r2.length()     // Catch: java.lang.Exception -> L3f
            if (r0 == 0) goto L38
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)     // Catch: java.lang.Exception -> L3f
            goto L4c
        L38:
            android.content.Context r0 = r8.e     // Catch: java.lang.Exception -> L3f
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)     // Catch: java.lang.Exception -> L3f
            goto L4c
        L3f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            android.content.Context r0 = r8.e
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
        L4c:
            com.bytedance.android.shopping.mall.homepage.card.headercard.widget.BadgeView r0 = r8.h
            r0.setTextColor(r1)
            X.0Mze r0 = r8.b
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r0.LIZIZ()
            if (r0 == 0) goto L69
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle$SearchStyle r0 = r0.getSearchStyle()
            if (r0 == 0) goto L69
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle$BadgeStyle r0 = r0.getBadgeStyle()
            if (r0 == 0) goto L69
            java.lang.String r7 = r0.getBgColor()
        L69:
            java.lang.String r2 = X.C01SQ.LIZ(r7)
            r1 = 2131106281(0x7f0619e9, float:1.7825108E38)
            if (r2 == 0) goto L7d
            int r0 = r2.length()     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L7d
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)     // Catch: java.lang.Exception -> L84
            goto L91
        L7d:
            android.content.Context r0 = r8.e     // Catch: java.lang.Exception -> L84
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)     // Catch: java.lang.Exception -> L84
            goto L91
        L84:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            android.content.Context r0 = r8.e
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
        L91:
            com.bytedance.android.shopping.mall.homepage.card.headercard.widget.BadgeView r0 = r8.h
            r0.setBadgeColor(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolViewHolder.h2():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolViewHolder(C0N4B toolItemView, C590830Mze mallContext, C0N4C toolReporter, Function0<Boolean> function0) {
        super(toolItemView);
        Intrinsics.checkNotNullParameter(toolItemView, "toolItemView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        Intrinsics.checkNotNullParameter(toolReporter, "toolReporter");
        this.a = toolItemView;
        this.b = mallContext;
        this.c = toolReporter;
        this.d = function0;
        this.e = toolItemView.getContext();
        this.f = toolItemView.getIconSdView();
        this.g = toolItemView.getTitleTextView();
        this.h = toolItemView.getBadeView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(toolItemView, new View.OnClickListener() { // from class: com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolViewHolder.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                Function0<Boolean> function02 = ToolViewHolder.this.d;
                if (function02 == null || function02.invoke().booleanValue()) {
                    C5643021u.LIZIZ(new ALambdaS845S0100000_14(ToolViewHolder.this, 291));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.too11.ToolViewHolder$1", "com_bytedance_android_shopping_mall_homepage_card_headercard_toolarea_ToolViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
