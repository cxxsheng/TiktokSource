package com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child;

import X.C046S;
import X.C0XNL;
import X.C1386500m4j;
import X.C2335081GLv;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.StableFloatFloatGroup;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS110S0201000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class StableFloatChild extends FrameLayout {
    public static final /* synthetic */ int c = 0;
    public C046S a;
    public final View b;

    public final void LIZ() {
        StableFloatFloatGroup stableFloatFloatGroup;
        C046S c046s = this.a;
        if (c046s != null && (stableFloatFloatGroup = c046s.a.get(this)) != null) {
            stableFloatFloatGroup.LIZJ();
        }
    }

    public /* synthetic */ StableFloatChild(Context context) {
        this(context, R.layout.__res_0x7f0d448f, false);
    }

    public final void LIZIZ(C2335081GLv area) {
        StableFloatFloatGroup stableFloatFloatGroup;
        Intrinsics.checkNotNullParameter(area, "area");
        C046S c046s = this.a;
        if (c046s != null && (stableFloatFloatGroup = c046s.a.get(this)) != null) {
            stableFloatFloatGroup.LJFF(area);
        }
    }

    public final void LIZJ(C2335081GLv floatArea) {
        StableFloatFloatGroup stableFloatFloatGroup;
        Intrinsics.checkNotNullParameter(floatArea, "floatArea");
        C046S c046s = this.a;
        if (c046s != null && (stableFloatFloatGroup = c046s.a.get(this)) != null) {
            stableFloatFloatGroup.LJI(floatArea);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.floatmanager.chi.StableFloatChild", "com_ss_android_ugc_aweme_shortvideo_ui_common_floatmanager_child_StableFloatChild_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StableFloatChild(Context context, View content) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        this.b = content;
        addView(content, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StableFloatChild(Context context, int i, boolean z) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        if (z && C1386500m4j.LIZ(i, "StableFloatChild")) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C1386500m4j.LIZIZ(i, (Activity) context, "StableFloatChild", new ALambdaS110S0201000_18(context, i, this, 3));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        }
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, -1));
    }
}
