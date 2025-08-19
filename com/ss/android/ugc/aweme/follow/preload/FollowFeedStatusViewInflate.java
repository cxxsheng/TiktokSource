package com.ss.android.ugc.aweme.follow.preload;

import X.AnonymousClass1400;
import X.C12ZW;
import X.C143X;
import X.C202377140m;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS62S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.group.FollowFeedGroupManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedStatusViewInflate implements LegoInflate {
    public SoftReference<DmtStatusView> a;
    public WeakReference<Function0<Boolean>> b;
    public SoftReference<AnonymousClass1400> c;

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
        return "FollowFeedStatusViewInflate";
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoInflate.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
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

    public final DmtStatusView LIZ(Context context) {
        AnonymousClass1400 anonymousClass1400;
        View emptyView;
        ViewGroup viewGroup;
        if (context == null) {
            return null;
        }
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 2205);
        FeedNetworkStateManager.LIZ.getClass();
        ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(aCListenerS40S0100000_2);
        String string = context.getString(R.string.__res_0x7f11b48d);
        String string2 = context.getString(R.string.__res_0x7f11b489);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.LJFF(string);
        builder.LIZJ(string2);
        builder.needLimitedRefreshWhenFestival();
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        Intrinsics.checkNotNull(aCListenerS62S0100000_25LJFF);
        builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS62S0100000_25LJFF);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context);
        builder2.placeHolderDrawable(C12ZW.LIZLLL(context, R.drawable.__res_0x7f0840be));
        builder2.LJFF("该分组为空");
        builder2.LIZJ("当前分组下无内容");
        builder2.LIZ(buttonStyle, "返回全部关注", new View.OnClickListener() { // from class: X.04oT
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1252604oT.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1252604oT viewOnClickListenerC1252604oT, View view) {
                String simpleName;
                viewOnClickListenerC1252604oT.getClass();
                FollowFeedGroupManager.LJ();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1252604oT.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre1.FollowFeedStatusViewInflate$createDmtStatusView$groupEmptyStatus$1", "com_ss_android_ugc_aweme_follow_preload_FollowFeedStatusViewInflate$createDmtStatusView$groupEmptyStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.LJIIIIZZ(dmtDefaultStatusBuild2);
        builderCreateDefaultBuilder.setColorMode(1);
        SoftReference<AnonymousClass1400> softReference = this.c;
        if (softReference != null && (anonymousClass1400 = softReference.get()) != null && (emptyView = anonymousClass1400.getEmptyView()) != null) {
            ViewParent parent = emptyView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, emptyView);
            }
            builderCreateDefaultBuilder.setEmptyView(emptyView);
        }
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
        this.a = new SoftReference<>(dmtStatusView);
        C143X.LIZJ("createDmtStatusView");
        return dmtStatusView;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public final void inflate(Context context, Activity activity) {
        if (C202377140m.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FollowFeedStatusViewInflate, inflate start, context=");
            sb.append(context);
            sb.append(", activity=");
            sb.append(activity);
            C143X.LIZJ(StringBuilderCache.release(sb));
            LIZ(context);
        }
    }
}
