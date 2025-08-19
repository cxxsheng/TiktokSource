package com.bytedance.android.livesdk.livecommerce.iron.widgets;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECShopETAView extends LinearLayout {
    public List<Integer> a;

    public final Pair<Boolean, Boolean> getETARealShowInfo() {
        boolean zContains;
        List<Integer> list = this.a;
        boolean zContains2 = false;
        if (list != null) {
            zContains = list.contains(1);
        } else {
            zContains = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zContains);
        List<Integer> list2 = this.a;
        if (list2 != null) {
            zContains2 = list2.contains(2);
        }
        return new Pair<>(boolValueOf, Boolean.valueOf(zContains2));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.ECShopETAView", "com_bytedance_android_livesdk_livecommerce_iron_widgets_ECShopETAView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopETAView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(16)));
        setOrientation(0);
        setGravity(16);
    }
}
