package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.widget;

import X.C0XNL;
import X.C346360DbD;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CombinationView extends C346360DbD {
    public final List<ECNetImageView> b;
    public int c;
    public final int d;
    public final ECDraweeView e;

    @Override // X.C346360DbD, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.w.CombinationView", "com_bytedance_android_livesdk_livecommerce_room_widgets_promotion_card_refactor_widget_CombinationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList();
        setOrientation(0);
        setBackgroundResource(R.drawable.__res_0x7f0818a7);
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UtilityKotlinExtentionsKt.LIZIZ(10), (int) UtilityKotlinExtentionsKt.LIZIZ(24));
        layoutParams.setMargins((int) UtilityKotlinExtentionsKt.LIZIZ(5), (int) UtilityKotlinExtentionsKt.LIZIZ(2), (int) UtilityKotlinExtentionsKt.LIZIZ(3), (int) UtilityKotlinExtentionsKt.LIZIZ(3));
        imageView.setImageResource(R.drawable.__res_0x7f0819db);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        addView(imageView);
        int childCount = getChildCount();
        this.c = childCount;
        this.d = childCount;
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(eCDraweeView.getDp(4), eCDraweeView.getDp(7));
        layoutParams2.setMargins(eCDraweeView.getDp(1), eCDraweeView.getDp(12), eCDraweeView.getDp(3), eCDraweeView.getDp(10));
        eCDraweeView.setImageResource(R.drawable.__res_0x7f0819dc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams2);
        this.e = eCDraweeView;
        addView(eCDraweeView);
    }
}
