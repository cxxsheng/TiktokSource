package com.bytedance.android.window.shop.home.presenter.plugin;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowFansClubPlugin$createJsbActions$2 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECWindowFansClubPlugin$createJsbActions$2(Object obj) {
        super(1, obj, ECWindowFansClubPlugin.class, "onFansClubRedPackReceived", "onFansClubRedPackReceived(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ECWindowFansClubPlugin eCWindowFansClubPlugin = (ECWindowFansClubPlugin) this.receiver;
        eCWindowFansClubPlugin.getClass();
        String strOptString = p0.optString("sec_author_id");
        Intrinsics.checkNotNull(strOptString);
        if (!StringsKt__StringsKt.isBlank(strOptString) && Intrinsics.areEqual(strOptString, eCWindowFansClubPlugin.c.i.getSecAuthorId())) {
            eCWindowFansClubPlugin.g = Intrinsics.areEqual(p0.optString("red_packet_type"), "101");
            eCWindowFansClubPlugin.d.invoke(Boolean.FALSE);
        }
    }
}
