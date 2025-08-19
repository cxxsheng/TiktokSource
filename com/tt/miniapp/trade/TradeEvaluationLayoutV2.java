package com.tt.miniapp.trade;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TradeEvaluationLayoutV2 extends AbsTradeEvaluationLayout {
    public Map<Integer, View> _$_findViewCache;

    public boolean com_tt_miniapp_trade_TradeEvaluationLayoutV2__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.trade.AbsTradeEvaluationLayout
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d2523;
    }

    @Override // com.tt.miniapp.trade.AbsTradeEvaluationLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_trade_TradeEvaluationLayoutV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.trade.AbsTradeEvaluationLayout
    public TextView getScoreTextView() {
        return (TextView) _$_findCachedViewById(R.id.sk__res_0x7f0a7ac5);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TradeEvaluationLayoutV2(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01b2  */
    @Override // com.tt.miniapp.trade.AbsTradeEvaluationLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateInner(com.tt.miniapp.trade.MicroAppCommentOverviewModel r13) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.trade.TradeEvaluationLayoutV2.updateInner(com.tt.miniapp.trade.MicroAppCommentOverviewModel):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TradeEvaluationLayoutV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_trade_TradeEvaluationLayoutV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TradeEvaluationLayoutV2 tradeEvaluationLayoutV2, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(tradeEvaluationLayoutV2.com_tt_miniapp_trade_TradeEvaluationLayoutV2__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, tradeEvaluationLayoutV2);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tra16.TradeEvaluationLayoutV2", "com_tt_miniapp_trade_TradeEvaluationLayoutV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradeEvaluationLayoutV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
    }
}
