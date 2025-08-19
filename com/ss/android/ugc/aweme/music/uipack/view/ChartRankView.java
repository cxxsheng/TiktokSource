package com.ss.android.ugc.aweme.music.uipack.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChartRankView extends RelativeLayout {
    public DmtTextView a;
    public DmtTextView b;

    public final void setRankNumber(String str) {
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            dmtTextView.setText(str);
        }
    }

    public final void setRankNumberColor(int i) {
        DmtTextView dmtTextView = this.b;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(i);
        }
    }

    public final void setTrackTitle(String str) {
        DmtTextView dmtTextView = this.a;
        if (dmtTextView != null) {
            dmtTextView.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.ChartRankView", "com_ss_android_ugc_aweme_music_uipack_view_ChartRankView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartRankView(Context context, AttributeSet attributeSet) {
        Integer numValueOf;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        Integer numValueOf2;
        DmtTextView dmtTextView3;
        DmtTextView dmtTextView4;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1e44, this);
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3g9_res_0x7f0abf79);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._225_res_0x7f0abca1);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040324, R.attr.__res_0x7f040325, R.attr.__res_0x7f040326, R.attr.__res_0x7f040327, R.attr.__res_0x7f040328});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(2);
            if (string != null && string.length() != 0 && (dmtTextView4 = this.b) != null) {
                dmtTextView4.setText(string);
            }
            Resources resources = getResources();
            if (resources != null && (numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextReverse)))) != null && (dmtTextView3 = this.b) != null) {
                dmtTextView3.setTextColor(numValueOf2.intValue());
            }
            String string2 = typedArrayObtainStyledAttributes.getString(0);
            if (string2 != null && string2.length() != 0 && (dmtTextView2 = this.a) != null) {
                dmtTextView2.setText(string2);
            }
            Resources resources2 = getResources();
            if (resources2 != null && (numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, R.color.TextReverse)))) != null && (dmtTextView = this.a) != null) {
                dmtTextView.setTextColor(numValueOf.intValue());
            }
            float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            if (dimension != 0.0f) {
                DmtTextView dmtTextView5 = this.a;
                if (dmtTextView5 != null) {
                    dmtTextView5.setTextSize(dimension);
                }
                DmtTextView dmtTextView6 = this.b;
                if (dmtTextView6 != null) {
                    dmtTextView6.setTextSize(dimension);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
