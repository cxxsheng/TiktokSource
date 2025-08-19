package com.ss.android.ugc.aweme.feed.widget.interactwidget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PreviewInteractView extends FrameLayout {
    public SmartImageView a;
    public TextView b;

    public final SmartImageView getInteractIcon() {
        return this.a;
    }

    public final TextView getInteractText() {
        return this.b;
    }

    public final void setInteractIcon(SmartImageView smartImageView) {
        this.a = smartImageView;
    }

    public final void setInteractText(TextView textView) {
        this.b = textView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.interactwidget.PreviewInteractView", "com_ss_android_ugc_aweme_feed_widget_interactwidget_PreviewInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewInteractView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (PreviewInteractGroupWidget.p.LIZJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2260, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d225f, this, true);
            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ui8);
        }
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ui5);
    }
}
