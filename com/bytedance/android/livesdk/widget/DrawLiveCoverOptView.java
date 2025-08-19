package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import X.C946830ada;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes52.dex */
public class DrawLiveCoverOptView extends LiveCoverOptView {
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f6936t;

    @Override // com.bytedance.android.livesdk.widget.LiveCoverOptView
    public String getFrom() {
        return "draw";
    }

    @Override // com.bytedance.android.livesdk.widget.LiveCoverOptView
    public int getLayoutId() {
        if (getDrawCoverStyle() != 0) {
            return R.layout.__res_0x7f0d3c9d;
        }
        return super.getLayoutId();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveCoverOptView
    public final void LIZLLL(boolean z) {
        int i;
        super.LIZLLL(z);
        View view = this.s;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(view, i);
        ImageView imageView = this.f6936t;
        if (!z) {
            i2 = 8;
        }
        UIUtils.setViewVisibility(imageView, i2);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveCoverOptView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.DrawLiveCoverOptView", "com_bytedance_android_livesdk_widget_DrawLiveCoverOptView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DrawLiveCoverOptView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o6u);
        this.f6936t = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o6t);
    }

    public final void LJ(IRoom iRoom, boolean z) {
        ImageView imageView = this.f6936t;
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setVisibility(0);
            if (C946830ada.LIZJ() && C946830ada.LJ(iRoom)) {
                this.f6936t.setVisibility(8);
                return;
            }
            return;
        }
        imageView.setVisibility(8);
    }
}
