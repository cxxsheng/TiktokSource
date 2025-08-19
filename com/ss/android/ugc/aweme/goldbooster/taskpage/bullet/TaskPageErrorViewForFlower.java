package com.ss.android.ugc.aweme.goldbooster.taskpage.bullet;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TaskPageErrorViewForFlower extends DmtStatusView implements IErrorView {
    public boolean com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageErrorViewForFlower__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageErrorViewForFlower_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.ies.bullet.service.base.IErrorView
    public void hide() {
        IErrorView.DefaultImpls.hide(this);
        setVisibility(4);
    }

    @Override // com.bytedance.ies.bullet.service.base.IErrorView
    public void show() {
        IErrorView.DefaultImpls.show(this);
        setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskPageErrorViewForFlower(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskPageErrorViewForFlower(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageErrorViewForFlower_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TaskPageErrorViewForFlower taskPageErrorViewForFlower, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(taskPageErrorViewForFlower.com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageErrorViewForFlower__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, taskPageErrorViewForFlower);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.bul.TaskPageErrorViewForFlower", "com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageErrorViewForFlower_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.bullet.service.base.IErrorView
    public View getView(Function0<Unit> function0, Function0<Unit> function02) {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840ac);
        builder.title(R.string.__res_0x7f1136cb);
        builder.desc(R.string.__res_0x7f11365c);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f1136ff, new ACListenerS40S0100000_2(function02, 2293));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        dmtDefaultView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0606e2));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        setBuilder(builderCreateDefaultBuilder);
        setStatus(2);
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskPageErrorViewForFlower(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
