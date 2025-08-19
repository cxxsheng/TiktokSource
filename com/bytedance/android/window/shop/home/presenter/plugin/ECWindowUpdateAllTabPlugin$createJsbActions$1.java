package com.bytedance.android.window.shop.home.presenter.plugin;

import X.C606450Njk;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowUpdateAllTabPlugin$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECWindowUpdateAllTabPlugin$createJsbActions$1(Object obj) {
        super(1, obj, ECWindowUpdateAllTabPlugin.class, "onReceiveRefresh", "onReceiveRefresh(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ECWindowUpdateAllTabPlugin eCWindowUpdateAllTabPlugin = (ECWindowUpdateAllTabPlugin) this.receiver;
        eCWindowUpdateAllTabPlugin.getClass();
        String strOptString = p0.optString("sec_author_id");
        Intrinsics.checkNotNull(strOptString);
        if (!StringsKt__StringsKt.isBlank(strOptString) && Intrinsics.areEqual(strOptString, eCWindowUpdateAllTabPlugin.b.invoke())) {
            EventBusWrapper.post(new C606450Njk(strOptString, null, null, null));
        }
    }
}
