package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C0XNL;
import X.C858660XfZ;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TeenModeQuikEntranceView extends LinearLayout implements View.OnClickListener, View.OnTouchListener {
    public final int a;
    public ImageView b;
    public TextView c;
    public View d;
    public final float e;
    public float f;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, TeenModeQuikEntranceView.class.getName());
            LIZ(this, view);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.TeenModeQuikEntranceView", "com_ss_android_ugc_aweme_profile_ui_widget_TeenModeQuikEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                float alpha = getAlpha();
                this.f = alpha;
                setAlpha(this.e * alpha);
                return false;
            }
            if (numValueOf.intValue() != 3 && numValueOf.intValue() != 1) {
                return false;
            }
            setAlpha(this.f);
            return false;
        }
        return false;
    }

    public static void LIZ(TeenModeQuikEntranceView teenModeQuikEntranceView, View view) {
        String simpleName;
        int i;
        teenModeQuikEntranceView.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(teenModeQuikEntranceView, R.id.z8n).getVisibility() == 0) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_yellow", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_fast_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.widget.TeenModeQuikEntranceView", "com.ss.android.ugc.aweme.profile.ui.widget.TeenModeQuikEntranceView", "com_ss_android_ugc_aweme_profile_ui_widget_TeenModeQuikEntranceView__onClick$___twin___", "(Landroid/view/View;)V", "0");
            if (SettingServiceImpl.LIZ().isQuickTeenDialogOpen()) {
                if (ComplianceServiceProvider.teenModeService().shouldJumpToTeenModeDirect()) {
                    ITeenModeService iTeenModeServiceTeenModeService = ComplianceServiceProvider.teenModeService();
                    Context context = teenModeQuikEntranceView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iTeenModeServiceTeenModeService.openQuickTeenDialog(context);
                } else {
                    TeenModeServiceProxy teenModeServiceProxy = TeenModeServiceProxy.INSTANCE;
                    Context context2 = teenModeQuikEntranceView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    teenModeServiceProxy.openSetTimeLockActivity(context2, teenModeQuikEntranceView.a, "fast_entrance");
                }
            } else {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    ComplianceServiceProvider.settingsService().LIZJ("TeenModeQuickEntranceView onClick.");
                    ComplianceServiceProvider.teenModeService().switchTeenModeWithQuickSwitch(currentActivity, new C858660XfZ(TokenEnum.PAGE_PROFILE_QUICK_OPEN_TEEN_MODE).LIZJ(), true);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(teenModeQuikEntranceView.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.TeenModeQuikEntranceView", "com_ss_android_ugc_aweme_profile_ui_widget_TeenModeQuikEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TeenModeQuikEntranceView(android.content.Context r8, android.util.AttributeSet r9) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.widget.TeenModeQuikEntranceView.<init>(android.content.Context, android.util.AttributeSet):void");
    }
}
