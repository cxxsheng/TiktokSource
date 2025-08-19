package com.bytedance.android.livesdk.livecommerce.iron.widgets;

import X.C0OP6;
import X.C0XNL;
import X.RunnableC623900OSj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS427S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ExplainingPromotionBar extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final RunnableC623900OSj c;
    public String d;
    public Function0<Unit> e;

    public final String getCurrentPromotionId() {
        String str = this.d;
        if (str == null || getVisibility() != 0) {
            return null;
        }
        return str;
    }

    public final void LIZIZ() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.c);
        setVisibility(8);
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setPreviousPromotionId(String str) {
        this.d = str;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.ExplainingPromotionBar", "com_bytedance_android_livesdk_livecommerce_iron_widgets_ExplainingPromotionBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0OSj] */
    public ExplainingPromotionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new Runnable() { // from class: X.0OSj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        };
        setOrientation(0);
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3469, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wqe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._21k_res_0x7f0abc64);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public final void LIZ(PromotionParams promotionParams, final Map<String, ? extends Object> map) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C0OP6 c0op6 = promotionParams.a;
        BstItemBuilder bstItemBuilder = new BstItemBuilder(this);
        bstItemBuilder.setBtm("a1.b0715.c9204.d10885");
        if (c0op6.isLottery()) {
            str = "livesdk_unrec_show_product";
        } else {
            str = "livesdk_show_product";
        }
        bstItemBuilder.setEvent(str);
        if (c0op6.isLottery()) {
            str2 = "live_shopping_lottery";
        } else {
            str2 = "live_shopping";
        }
        bstItemBuilder.setRuleKey(str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0op6.getUniTag());
        sb.append("explain_bar");
        bstItemBuilder.setUniqueKey(StringBuilderCache.release(sb));
        bstItemBuilder.setBusinessTagId(R.id.grq);
        bstItemBuilder.setReporter(new LiveBstReport(new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.android.livesdk.livecommerce.iron.widgets.ExplainingPromotionBar$bindNewBst$builder$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                String string;
                Map<String, Object> map2 = map;
                if (map2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                    Iterator<T> it = map2.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == null || (string = value.toString()) == null) {
                            string = "";
                        }
                        linkedHashMap.put(key, string);
                    }
                    return linkedHashMap;
                }
                return MapsKt__MapsKt.emptyMap();
            }
        }, AFLambdaS427S0000000_14.get$arr$(2)));
        BstSDK.INSTANCE.autoShowTrack(BtmUtilsKt.LJII(bstItemBuilder));
    }
}
