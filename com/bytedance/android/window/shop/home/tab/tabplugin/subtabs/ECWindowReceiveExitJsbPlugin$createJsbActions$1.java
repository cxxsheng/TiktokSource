package com.bytedance.android.window.shop.home.tab.tabplugin.subtabs;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowReceiveExitJsbPlugin$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECWindowReceiveExitJsbPlugin$createJsbActions$1(Object obj) {
        super(1, obj, ECWindowReceiveExitJsbPlugin.class, "onReceiveCloseEvent", "onReceiveCloseEvent(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ECWindowReceiveExitJsbPlugin) this.receiver).onReceiveCloseEvent(p0);
    }
}
