package com.bytedance.android.livesdk.livecommerce.view;

import X.C043D;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.IStatusView;
import com.bytedance.android.ec.core.widget.StatusDegradeView;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes7.dex */
public class ECLoadingStateView extends LinearLayout {
    public View.OnClickListener a;
    public TextView b;
    public LinearLayout c;
    public C043D d;
    public IStatusView e;

    public final void LIZ() {
        this.c.setVisibility(8);
        this.d.setVisibility(0);
        this.d.setBackgroundGray(false);
        this.e.reset();
    }

    public final void LIZIZ() {
        this.e.showLoading();
        this.d.setVisibility(8);
        this.c.setVisibility(8);
    }

    public void setRetryClickListener(View.OnClickListener onClickListener) {
        this.a = onClickListener;
        this.d.setRetryClickListener(onClickListener);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.ECLoadingStateView", "com_bytedance_android_livesdk_livecommerce_view_ECLoadingStateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ECLoadingStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        setGravity(17);
        View.inflate(context, R.layout.__res_0x7f0d0e00, this);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ya_);
        this.d = (C043D) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hdg);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.puj);
        ECLiveDegradeHelper.LIZ.getClass();
        if (ECLiveDegradeHelper.LIZ(ECLiveDegradeHelper.LIZIZ().getEnablePromotionListLoadingDegrade(), "promotion_list_loading_degrade") == 1) {
            StatusDegradeView statusDegradeView = (StatusDegradeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zkz);
            statusDegradeView.setVisibility(0);
            this.e = statusDegradeView;
        } else {
            StatusView statusView = (StatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zky);
            statusView.setVisibility(0);
            this.e = statusView;
        }
    }
}
