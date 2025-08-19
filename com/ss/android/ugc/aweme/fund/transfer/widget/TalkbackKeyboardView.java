package com.ss.android.ugc.aweme.fund.transfer.widget;

import X.C0XNL;
import X.InterfaceC1390905Ps;
import X.InterfaceC1391005Pt;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView;
import com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView$countDownCoroutine$1$1;
import com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView$countDownCoroutine$1$2;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes23.dex */
public final class TalkbackKeyboardView extends LinearLayout implements View.OnClickListener, View.OnTouchListener {
    public final FrameLayout a;
    public InterfaceC1390905Ps b;
    public InterfaceC1391005Pt c;
    public Job d;

    public final void setDoneListener(InterfaceC1391005Pt interfaceC1391005Pt) {
        this.c = interfaceC1391005Pt;
    }

    public final void setKeyBoardListener(InterfaceC1390905Ps interfaceC1390905Ps) {
        this.b = interfaceC1390905Ps;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(view, this);
        } else {
            OperateMonitor.onClick(view, TalkbackKeyboardView.class.getName());
            LIZ(view, this);
        }
    }

    public final <T extends View> T LIZIZ(int i) {
        TextView textView = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        if (textView instanceof DuxTextView) {
            textView.getPaint().setFakeBoldText(true);
        }
        IMExtKt.LJIJJLI(new ALambdaS833S0100000_2((View) textView, 269), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, this);
        Intrinsics.checkNotNullExpressionValue(textView, "apply(...)");
        return textView;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.w.TalkbackKeyboardView", "com_ss_android_ugc_aweme_fund_transfer_widget_TalkbackKeyboardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Job job;
        if (motionEvent != null && motionEvent.getAction() == 1 && view != null && view.getId() == R.id.ovk && (job = this.d) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TalkbackKeyboardView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1ade, this, true);
        LIZIZ(R.id.ova);
        LIZIZ(R.id.ovb);
        LIZIZ(R.id.ovc);
        LIZIZ(R.id.ovd);
        LIZIZ(R.id.ove);
        LIZIZ(R.id.ovf);
        LIZIZ(R.id.ovg);
        LIZIZ(R.id.ovh);
        LIZIZ(R.id.ovi);
        LIZIZ(R.id.ovj);
        LIZIZ(R.id.ovm);
        FrameLayout frameLayout = (FrameLayout) LIZIZ(R.id.ovk);
        this.a = frameLayout;
        LIZIZ(R.id.ovl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04gn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1205004gn.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1205004gn viewOnClickListenerC1205004gn, View view) {
                String simpleName;
                viewOnClickListenerC1205004gn.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1205004gn.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.w.TalkbackKeyboardView$1", "com_ss_android_ugc_aweme_fund_transfer_widget_TalkbackKeyboardView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout, new View.OnLongClickListener() { // from class: X.05fP
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1451205fP.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1451205fP viewOnLongClickListenerC1451205fP, View view) {
                LifecycleCoroutineScope lifecycleScope;
                String simpleName;
                Job jobLaunchIn = null;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1451205fP.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.w.TalkbackKeyboardView$2", "com_ss_android_ugc_aweme_fund_transfer_widget_TalkbackKeyboardView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                TalkbackKeyboardView talkbackKeyboardView = viewOnLongClickListenerC1451205fP.a;
                Context context2 = talkbackKeyboardView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context2);
                if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                    jobLaunchIn = FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.flow(new TalkbackKeyboardView$countDownCoroutine$1$1(null)), new TalkbackKeyboardView$countDownCoroutine$1$2(talkbackKeyboardView, null)), Dispatchers.getMain()), lifecycleScope);
                }
                talkbackKeyboardView.d = jobLaunchIn;
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.view.View r5, com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView r6) {
        /*
            r6.getClass()
            r4 = 0
            if (r5 == 0) goto L32
            int r0 = r5.getId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L32
            int r1 = r2.intValue()
            r0 = 2131387179(0x7f0a632b, float:1.8394837E38)
            if (r1 != r0) goto L21
            X.05Ps r0 = r6.b
            if (r0 == 0) goto L3c
            r0.onDelete()
            goto L3c
        L21:
            int r1 = r2.intValue()
            r0 = 2131387180(0x7f0a632c, float:1.839484E38)
            if (r1 != r0) goto L32
            X.05Pt r0 = r6.c
            if (r0 == 0) goto L3c
            r0.onDone()
            goto L3c
        L32:
            kotlin.jvm.internal.ALambdaS527S0200000_2 r1 = new kotlin.jvm.internal.ALambdaS527S0200000_2
            r0 = 40
            r1.<init>(r5, r6, r0)
            com.im.infra.utils.IMExtKt.LJIL(r1)
        L3c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L88
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L88
            if (r0 == 0) goto L94
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L88
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L88
            if (r0 == 0) goto L94
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L88
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L88
            r2.<init>()     // Catch: java.lang.Exception -> L88
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L88
            r2.append(r0)     // Catch: java.lang.Exception -> L88
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L88
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> L88
            r2.append(r0)     // Catch: java.lang.Exception -> L88
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L88
            if (r5 == 0) goto L75
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L88
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L88
        L75:
            r2.append(r4)     // Catch: java.lang.Exception -> L88
            r2.append(r1)     // Catch: java.lang.Exception -> L88
            r2.append(r3)     // Catch: java.lang.Exception -> L88
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L88
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L88
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L88
            return
        L88:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.fun.tra.w.TalkbackKeyboardView"
            java.lang.String r2 = "com_ss_android_ugc_aweme_fund_transfer_widget_TalkbackKeyboardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView.LIZ(android.view.View, com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView):void");
    }
}
