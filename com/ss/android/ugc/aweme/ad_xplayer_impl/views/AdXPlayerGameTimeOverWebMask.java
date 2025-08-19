package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.C12EX;
import X.C1556810qVQ;
import X.C1881280ywl;
import X.C19718311yc;
import X.C19718511ye;
import X.C19766412Ff;
import X.InterfaceC19721511z8;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AdXPlayerGameTimeOverWebMask extends FrameLayout {
    public View a;
    public InterfaceC19721511z8 b;
    public int c;
    public int d;
    public Function0<Unit> e;

    public final Function0<Unit> getExitCloudGame() {
        return this.e;
    }

    public final void setExitCloudGame(Function0<Unit> function0) {
        this.e = function0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerGameTimeOverWebMask", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerGameTimeOverWebMask_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Activity activity) {
        String str;
        InterfaceC19721511z8 interfaceC19721511z8;
        View view;
        C1556810qVQ c1556810qVQLIZIZ;
        String str2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (this.b == null) {
            C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
            BulletContainerView bulletContainerViewLIZLLL = null;
            if (c19766412Ff != null && (str2 = c19766412Ff.LIZJ) != null) {
                c1556810qVQLIZIZ = C19718311yc.LIZ.LIZIZ(str2);
            } else {
                c1556810qVQLIZIZ = null;
            }
            this.b = c1556810qVQLIZIZ;
            if (c1556810qVQLIZIZ != null) {
                bulletContainerViewLIZLLL = c1556810qVQLIZIZ.LIZLLL(activity, "xplayer_end_mask");
            }
            this.a = bulletContainerViewLIZLLL;
            if (bulletContainerViewLIZLLL != null) {
                addView(bulletContainerViewLIZLLL, 0);
            }
        }
        if (C19718511ye.LIZ() && (view = this.a) != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int[] iArrLJI = C12EX.LJI(context);
            this.c = iArrLJI[0];
            this.d = iArrLJI[1];
            view.setRotation(90.0f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.height = this.c;
            layoutParams2.width = this.d;
            layoutParams2.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
        C19766412Ff c19766412Ff2 = C1881280ywl.LIZ.LIZ;
        if (c19766412Ff2 != null && (str = c19766412Ff2.LJIIZILJ) != null && (interfaceC19721511z8 = this.b) != null) {
            interfaceC19721511z8.LIZIZ(this.a, str, "xplayer_end_mask", new ALambdaS976S0100000_39(this, 47));
        }
        View view2 = this.a;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerGameTimeOverWebMask(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06251a));
    }
}
