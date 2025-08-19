package com.bytedance.android.window.shop.home.presenter.plugin;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowInfoAreaBubblePlugin$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECWindowInfoAreaBubblePlugin$createJsbActions$1(Object obj) {
        super(1, obj, ECWindowInfoAreaBubblePlugin.class, "onCouponComponentClose", "onCouponComponentClose(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ECWindowInfoAreaBubblePlugin eCWindowInfoAreaBubblePlugin = (ECWindowInfoAreaBubblePlugin) this.receiver;
        eCWindowInfoAreaBubblePlugin.getClass();
        if (Intrinsics.areEqual(p0.optString("component_type"), "fans_coupon_default")) {
            Function1<Boolean, Unit> function1 = eCWindowInfoAreaBubblePlugin.d;
            Integer followStatus = eCWindowInfoAreaBubblePlugin.c.i.getFollowStatus();
            boolean z = true;
            if (followStatus != null && followStatus.intValue() == 1) {
                z = false;
            }
            function1.invoke(Boolean.valueOf(z));
            eCWindowInfoAreaBubblePlugin.LJII();
        }
    }
}
