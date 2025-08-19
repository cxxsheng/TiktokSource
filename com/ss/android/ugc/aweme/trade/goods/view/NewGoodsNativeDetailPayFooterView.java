package com.ss.android.ugc.aweme.trade.goods.view;

import X.C03MG;
import X.C0XNL;
import X.C16QA;
import X.InterfaceC1918100zu9;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NewGoodsNativeDetailPayFooterView extends BaseDitoView<C16QA> {
    public final InterfaceC1918100zu9 v;
    public Map<Integer, View> w;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        super.onCreate();
        setVisibility(8);
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = this.v.r0();
        goodsDetailBizContainerFragmentR0.z4().g.observe(goodsDetailBizContainerFragmentR0, new C03MG(new ALambdaS888S0100000_4(this, 781)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2905, this, true);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.NewGoodsNativeDetailPayFooterView", "com_ss_android_ugc_aweme_trade_goods_view_NewGoodsNativeDetailPayFooterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewGoodsNativeDetailPayFooterView(Context context, InterfaceC1918100zu9 bizContext) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        this.v = bizContext;
        this.w = new LinkedHashMap();
    }
}
