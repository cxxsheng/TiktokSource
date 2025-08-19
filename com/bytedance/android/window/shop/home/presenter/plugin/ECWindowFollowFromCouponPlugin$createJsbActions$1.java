package com.bytedance.android.window.shop.home.presenter.plugin;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowFollowFromCouponPlugin$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECWindowFollowFromCouponPlugin$createJsbActions$1(Object obj) {
        super(1, obj, ECWindowFollowFromCouponPlugin.class, "onFollowStatusChanged", "onFollowStatusChanged(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ECWindowFollowFromCouponPlugin eCWindowFollowFromCouponPlugin = (ECWindowFollowFromCouponPlugin) this.receiver;
        eCWindowFollowFromCouponPlugin.getClass();
        int iOptInt = p0.optInt("follow_status", -1);
        if (iOptInt != -1) {
            String strOptString = p0.optString("sec_author_id");
            Intrinsics.checkNotNull(strOptString);
            if (!StringsKt__StringsKt.isBlank(strOptString) && Intrinsics.areEqual(strOptString, eCWindowFollowFromCouponPlugin.b.invoke()) && iOptInt == 1) {
                eCWindowFollowFromCouponPlugin.c.invoke();
            }
        }
    }
}
