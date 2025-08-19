package com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.filter.custom_view;

import X.C0XNL;
import X.C10CJ;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PadChannelFilterLayout extends LinearLayout {
    public C10CJ a;
    public C10CJ b;
    public String c;
    public Boolean d;
    public Map<String, ? extends ArrayList<String>> e;
    public final LinkedHashMap<String, String> f;
    public final Function2<String, String, Unit> g;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.fi.cus5.PadChannelFilterLayout", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_filter_custom_view_PadChannelFilterLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChannelFilterLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C10CJ c10cj = C10CJ.LIZIZ;
        C10CJ c10cj2 = C10CJ.LJIILJJIL;
        this.a = c10cj2;
        this.b = c10cj2;
        this.c = "";
        this.d = Boolean.FALSE;
        this.f = new LinkedHashMap<>();
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        this.g = new ALambdaS957S0100000_20(this, 19);
    }
}
