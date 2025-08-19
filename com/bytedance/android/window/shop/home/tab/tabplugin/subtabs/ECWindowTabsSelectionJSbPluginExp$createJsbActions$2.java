package com.bytedance.android.window.shop.home.tab.tabplugin.subtabs;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowTabsSelectionJSbPluginExp$createJsbActions$2 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECWindowTabsSelectionJSbPluginExp$createJsbActions$2(Object obj) {
        super(1, obj, ECWindowTabsSelectionJSbPluginExp.class, "doTabAnchor", "doTabAnchor(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ECWindowTabsSelectionJSbPluginExp eCWindowTabsSelectionJSbPluginExp = (ECWindowTabsSelectionJSbPluginExp) this.receiver;
        eCWindowTabsSelectionJSbPluginExp.getClass();
        String strOptString = p0.optString("sec_author_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (Intrinsics.areEqual(strOptString, eCWindowTabsSelectionJSbPluginExp.b.i.getSecAuthorId())) {
            String strOptString2 = p0.optString("category_id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            eCWindowTabsSelectionJSbPluginExp.c.invoke(strOptString2, eCWindowTabsSelectionJSbPluginExp.d);
        }
    }
}
