package com.ss.android.ugc.aweme.legoImp.inflate;

import X.C566090M2a;
import X.InterfaceC550730Lc4;
import Y.ACListenerS62S0100000_25;
import Y.ACListenerS64S0100000_27;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.BaseRecyclerView;
import com.ss.android.ugc.aweme.experiment.NitaStartupPreloadOpt;
import com.ss.android.ugc.aweme.inflate.LegoInflaterRazorOpt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockTypeExperiment;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes21.dex */
public class MainBottomInflate implements IMainBottomInflate {
    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public final Class<? extends Activity> activity() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoInflate.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoComponent.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return Task.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return ResourceType.DIRECT;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return ScheduleType.IMMEDIATELY;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "MainBottomInflate";
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoInflate.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public final int theme() {
        return R.style.__res_0x7f1200b0;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public final /* synthetic */ boolean threadSafe() {
        return LegoInflate.CC.$default$threadSafe(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    public MainBottomInflate() {
        new View.OnClickListener() { // from class: X.04kM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1227104kM.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1227104kM viewOnClickListenerC1227104kM, View view) {
                String simpleName;
                viewOnClickListenerC1227104kM.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1227104kM.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.inf4.MainBottomInflate$ProxyListener", "com_ss_android_ugc_aweme_legoImp_inflate_MainBottomInflate$ProxyListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public final void inflate(final Context context, Activity activity) {
        try {
            if (!LegoInflaterRazorOpt.LIZ()) {
                if (activity != null) {
                    context = activity;
                }
                new BaseRecyclerView(context) { // from class: X.05VR
                    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
                    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
                        /*
                            r6 = this;
                            int r2 = r7.getAction()
                            r1 = 1
                            if (r2 == 0) goto L27
                            if (r2 == r1) goto L1e
                            r0 = 2
                            if (r2 == r0) goto L27
                            r0 = 3
                            if (r2 == r0) goto L1e
                        Lf:
                            boolean r0 = super.onInterceptTouchEvent(r7)
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                            if (r0 == 0) goto L4e
                            boolean r5 = r0.booleanValue()
                            goto L2f
                        L1e:
                            android.view.ViewParent r1 = r6.getParent()
                            r0 = 0
                            r1.requestDisallowInterceptTouchEvent(r0)
                            goto Lf
                        L27:
                            android.view.ViewParent r0 = r6.getParent()
                            r0.requestDisallowInterceptTouchEvent(r1)
                            goto Lf
                        L2f:
                            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L41
                            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L41
                            if (r0 == 0) goto L4d
                            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L41
                            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L41
                            if (r0 == 0) goto L4d
                            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L41
                            return r5
                        L41:
                            r4 = move-exception
                            java.lang.String r3 = "java/lang/Exception"
                            java.lang.String r2 = "1"
                            java.lang.String r1 = "c.s.a.u.aw.le.inf4.MainBottomInflate$1"
                            java.lang.String r0 = "com_ss_android_ugc_aweme_legoImp_inflate_MainBottomInflate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        L4d:
                            return r5
                        L4e:
                            java.lang.NullPointerException r1 = new java.lang.NullPointerException
                            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C05VR.onInterceptTouchEvent(android.view.MotionEvent):boolean");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
                    @Override // com.ss.android.ugc.aweme.base.widget.BaseRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean onTouchEvent(android.view.MotionEvent r7) {
                        /*
                            r6 = this;
                            int r2 = r7.getAction()
                            r1 = 1
                            if (r2 == r1) goto L24
                            r0 = 2
                            if (r2 == r0) goto L1c
                            r0 = 3
                            if (r2 == r0) goto L24
                        Ld:
                            boolean r0 = super.onTouchEvent(r7)
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                            if (r0 == 0) goto L4c
                            boolean r5 = r0.booleanValue()
                            goto L2d
                        L1c:
                            android.view.ViewParent r0 = r6.getParent()
                            r0.requestDisallowInterceptTouchEvent(r1)
                            goto Ld
                        L24:
                            android.view.ViewParent r1 = r6.getParent()
                            r0 = 0
                            r1.requestDisallowInterceptTouchEvent(r0)
                            goto Ld
                        L2d:
                            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L3f
                            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L3f
                            if (r0 == 0) goto L4b
                            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L3f
                            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L3f
                            if (r0 == 0) goto L4b
                            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L3f
                            return r5
                        L3f:
                            r4 = move-exception
                            java.lang.String r3 = "java/lang/Exception"
                            java.lang.String r2 = "1"
                            java.lang.String r1 = "c.s.a.u.aw.le.inf4.MainBottomInflate$1"
                            java.lang.String r0 = "com_ss_android_ugc_aweme_legoImp_inflate_MainBottomInflate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        L4b:
                            return r5
                        L4c:
                            java.lang.NullPointerException r1 = new java.lang.NullPointerException
                            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C05VR.onTouchEvent(android.view.MotionEvent):boolean");
                    }
                };
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.inf4.mai27", "inf", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.IMainBottomInflate
    public final DmtStatusView LIZIZ(final Context context, ACListenerS64S0100000_27 aCListenerS64S0100000_27) {
        C566090M2a c566090M2a = new C566090M2a(context);
        InterfaceC550730Lc4 interfaceC550730Lc4 = new InterfaceC550730Lc4() { // from class: X.0LcA
            @Override // X.InterfaceC550730Lc4
            public final View LIZ(View view) {
                if (NitaStartupPreloadOpt.LIZ()) {
                    return new DmtLoadingLayout(view.getContext()) { // from class: X.0Lc9
                        @Override // com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.inf4.DmtLoadingLayoutWithNita", "com_ss_android_ugc_aweme_legoImp_inflate_DmtLoadingLayoutWithNita_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        @Override // com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout
                        public final View inflateLoadingLayout(Context context2, int i, ViewGroup viewGroup, boolean z) {
                            View reuseViewWithActvity = ((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("main_bottom_dmt_status_nita_view")).getReuseViewWithActvity(i, (Activity) context2, true);
                            if (z) {
                                viewGroup.addView(reuseViewWithActvity);
                                return viewGroup;
                            }
                            return reuseViewWithActvity;
                        }
                    };
                }
                return new DmtLoadingLayout(view.getContext());
            }
        };
        InterfaceC550730Lc4 interfaceC550730Lc42 = new InterfaceC550730Lc4() { // from class: X.0M2P
            @Override // X.InterfaceC550730Lc4
            public final View LIZ(View view) {
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(view.getContext());
                builder.desc(R.string.__res_0x7f112b49);
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                DmtDefaultView dmtDefaultView = new DmtDefaultView(view.getContext(), null);
                dmtDefaultView.setStatus(dmtDefaultStatusBuild);
                return dmtDefaultView;
            }
        };
        FeedNetworkStateManager.LIZ.getClass();
        final ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(aCListenerS64S0100000_27);
        c566090M2a.LIZIZ(interfaceC550730Lc4, interfaceC550730Lc42, new InterfaceC550730Lc4() { // from class: X.0M4p
            @Override // X.InterfaceC550730Lc4
            public final View LIZ(View view) {
                DmtDefaultStatus dmtDefaultStatusBuild;
                Context context2 = context;
                View.OnClickListener onClickListener = aCListenerS62S0100000_25LJFF;
                if (SeekBarBufferBlockTypeExperiment.LIZ()) {
                    return C1501805nZ.LIZ(context2, onClickListener);
                }
                if (!C428901eu.LIZ()) {
                    DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context2);
                    builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context2, R.drawable.__res_0x7f0840bf));
                    builder.title(R.string.__res_0x7f11b48d);
                    builder.desc(R.string.__res_0x7f11b489);
                    builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, onClickListener);
                    builder.needLimitedRefreshWhenFestival();
                    dmtDefaultStatusBuild = builder.build();
                } else {
                    dmtDefaultStatusBuild = null;
                }
                DmtDefaultView dmtDefaultView = new DmtDefaultView(view.getContext(), null);
                dmtDefaultView.setStatus(dmtDefaultStatusBuild);
                return dmtDefaultView;
            }
        });
        c566090M2a.updateColorMode(1);
        c566090M2a.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        c566090M2a.LIZ(0);
        c566090M2a.setForceDarkTheme(Boolean.TRUE);
        return c566090M2a;
    }
}
