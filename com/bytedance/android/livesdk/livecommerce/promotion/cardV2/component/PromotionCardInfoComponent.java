package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component;

import X.C0XNL;
import X.InterfaceC622650ONo;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.info.PromotionCardInfoLineContainer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardInfoComponent extends LinearLayout {
    public final List<PromotionCardInfoLineContainer> a;
    public LivePromotionCardArgsV2 b;
    public InterfaceC622650ONo c;

    public final String getInfoAreaContentDescription() {
        StringBuilder sb = new StringBuilder();
        Iterator<PromotionCardInfoLineContainer> it = this.a.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getLineContentDescription());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setArgument(LivePromotionCardArgsV2 arg) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.b = arg;
    }

    public final void setContainerAbility(InterfaceC622650ONo ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.c = ability;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.PromotionCardInfoComponent", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_component_PromotionCardInfoComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardInfoComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
    }
}
