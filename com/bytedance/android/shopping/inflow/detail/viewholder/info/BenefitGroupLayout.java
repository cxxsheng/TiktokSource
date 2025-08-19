package com.bytedance.android.shopping.inflow.detail.viewholder.info;

import X.C0D55;
import X.C0XNL;
import X.C337520D4x;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BenefitGroupLayout extends FrameLayout implements SecKillCountDownTimer.CountDownTimerListener {
    public TextView a;
    public ImageView b;
    public String c;
    public final boolean d;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.de.vie.inf7.ben1", "com_bytedance_android_shopping_inflow_detail_viewholder_info_BenefitGroupLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        String str;
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UICountDown countDown = companion.getCountDown(context, j, false);
        TextView textView = this.a;
        if (textView != null) {
            String str2 = this.c;
            if (str2 != null) {
                str = String.format(str2, Arrays.copyOf(new Object[]{countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString()}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                str = null;
            }
            textView.setText(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BenefitGroupLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        boolean zLJ = C337520D4x.LJ(C337520D4x.LIZIZ());
        this.d = zLJ;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ceb, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j4j);
        TextView textView = this.a;
        if (textView != null) {
            C0D55.LIZJ(textView, 2, 12.0f);
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            C0D55.LIZIZ(imageView);
        }
        if (zLJ) {
            setPadding(C357840Dtj.LIZIZ(4), C357840Dtj.LIZIZ(4), C357840Dtj.LIZIZ(4), C357840Dtj.LIZIZ(4));
        }
    }
}
