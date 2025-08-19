package com.ss.android.ugc.aweme.setting.ui.widget;

import X.C0XNL;
import X.C18NZ;
import X.RunnableC818820VxV;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiment.PersonalRecommendBottomBarConfig;
import com.ss.android.ugc.aweme.setting.ui.widget.SelfInfoItemView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class SelfInfoItemView extends CommonItemView implements C18NZ {
    public final CharSequence getRightTextWords() {
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            return dmtTextView.getText();
        }
        return null;
    }

    @Override // com.bytedance.ies.dmt.ui.common.views.CommonItemView
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        LJIILIIL(R.drawable.__res_0x7f0857f9, ComplianceServiceProvider.businessService().selfInfoSettingTitle());
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            PersonalRecommendBottomBarConfig.LIZ.getClass();
            if (PersonalRecommendBottomBarConfig.LIZ()) {
                setRightTextSizeStyle(1);
                setRightText(ResUtilKt.getString(R.string.__res_0x7f117fe5));
                String strValueOf = String.valueOf(getRightTextWords());
                DmtTextView dmtTextView = this.d;
                if (dmtTextView != null) {
                    TimonTransmit.android_view_View_post(dmtTextView, new RunnableC818820VxV(this, strValueOf));
                }
            }
        }
    }

    @Override // X.C18NZ
    public final void LJJLL(boolean z) {
        PersonalRecommendBottomBarConfig.LIZ.getClass();
        if (PersonalRecommendBottomBarConfig.LIZ()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Vyb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                        this.a.setRightText(null);
                        return;
                    }
                    SelfInfoItemView selfInfoItemView = this.a;
                    selfInfoItemView.getClass();
                    selfInfoItemView.setRightText(ResUtilKt.getString(R.string.__res_0x7f117fe5));
                    SelfInfoItemView selfInfoItemView2 = this.a;
                    String strValueOf = String.valueOf(selfInfoItemView2.getRightTextWords());
                    DmtTextView dmtTextView = selfInfoItemView2.d;
                    if (dmtTextView == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_post(dmtTextView, new RunnableC818820VxV(selfInfoItemView2, strValueOf));
                }
            });
        }
    }

    @Override // com.bytedance.ies.dmt.ui.common.views.CommonItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.w.SelfInfoItemView", "com_ss_android_ugc_aweme_setting_ui_widget_SelfInfoItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfInfoItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
