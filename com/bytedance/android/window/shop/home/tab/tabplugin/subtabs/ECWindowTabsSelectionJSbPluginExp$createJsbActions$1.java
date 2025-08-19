package com.bytedance.android.window.shop.home.tab.tabplugin.subtabs;

import X.C606660Nk5;
import X.C607310Nl8;
import com.bytedance.android.window.shop.home.tab.common.CategoryRequestParamKey;
import com.bytedance.android.window.shop.home.tab.tabplugin.TabNavigationParams;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.home.tab.tabplugin.subtabs.ECWindowTabsSelectionJSbPluginExp;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowTabsSelectionJSbPluginExp$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECWindowTabsSelectionJSbPluginExp$createJsbActions$1(Object obj) {
        super(1, obj, ECWindowTabsSelectionJSbPluginExp.class, "onReceiveCouponAction", "onReceiveCouponAction(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final ECWindowTabsSelectionJSbPluginExp eCWindowTabsSelectionJSbPluginExp = (ECWindowTabsSelectionJSbPluginExp) this.receiver;
        eCWindowTabsSelectionJSbPluginExp.getClass();
        boolean zOptBoolean = p0.optBoolean("success");
        boolean zOptBoolean2 = p0.optBoolean("is_category_coupon");
        final String strOptString = p0.optString("category_id", null);
        TabNavigationParams.Companion.getClass();
        TabNavigationParams tabNavigationParamsLIZ = C606660Nk5.LIZ(p0);
        C607310Nl8 c607310Nl8 = WindowNavigationParam.Companion;
        WindowNavigationParam<String> categoryId = tabNavigationParamsLIZ.getCategoryId();
        c607310Nl8.getClass();
        String str = GeckoXAdapter.INVALID_BUCKET_ID;
        String str2 = (String) C607310Nl8.LIZ(categoryId, GeckoXAdapter.INVALID_BUCKET_ID);
        if (str2 != null) {
            str = str2;
        }
        eCWindowTabsSelectionJSbPluginExp.b.i.addAnchorParam(new CategoryRequestParamKey(str, null), tabNavigationParamsLIZ);
        if (zOptBoolean && zOptBoolean2) {
            if (((ArrayList) eCWindowTabsSelectionJSbPluginExp.d).isEmpty()) {
                ((ArrayList) eCWindowTabsSelectionJSbPluginExp.e).add(new Runnable() { // from class: X.0Nl1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ECWindowTabsSelectionJSbPluginExp eCWindowTabsSelectionJSbPluginExp2 = eCWindowTabsSelectionJSbPluginExp;
                        eCWindowTabsSelectionJSbPluginExp2.c.invoke(strOptString, eCWindowTabsSelectionJSbPluginExp2.d);
                    }
                });
                return;
            }
            eCWindowTabsSelectionJSbPluginExp.c.invoke(strOptString, eCWindowTabsSelectionJSbPluginExp.d);
        }
    }
}
