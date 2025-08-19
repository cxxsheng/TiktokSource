package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.C1881240ywh;
import X.C19718511ye;
import X.InterfaceC1881260ywj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class AdXPlayerCountDownView extends LinearLayout implements InterfaceC1881260ywj {
    public Map<Integer, View> a;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerCountDownView", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1881260ywj
    public void onXPlayerEvent(PlayerEvent playerEvent) {
        Integer numValueOf;
        long jOptLong;
        View view = null;
        if (playerEvent != null && (numValueOf = Integer.valueOf(playerEvent.LIZ)) != null) {
            if (numValueOf.intValue() == 15) {
                if (this.a == null) {
                    this.a = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(R.id.e9o));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9o);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        this.a.put(Integer.valueOf(R.id.e9o), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }
                } else {
                    view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }
                TextView textView = (TextView) view;
                String string = getContext().getString(R.string.__res_0x7f11b99e);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Object[] objArr = new Object[1];
                JSONObject jSONObject = playerEvent.LIZIZ;
                if (jSONObject != null) {
                    jOptLong = jSONObject.optLong("left");
                } else {
                    jOptLong = 0;
                }
                objArr[0] = Long.valueOf(jOptLong / 1000);
                String str = String.format(string, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                return;
            }
            if (numValueOf.intValue() != 11 && numValueOf.intValue() != 17) {
                return;
            }
            setVisibility(8);
            C1881240ywh.LIZ.LIZIZ(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerCountDownView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = new LinkedHashMap();
        if (C19718511ye.LIZ()) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01cf, this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01ce, this);
        }
        C1881240ywh.LIZ.LIZ(this);
    }
}
