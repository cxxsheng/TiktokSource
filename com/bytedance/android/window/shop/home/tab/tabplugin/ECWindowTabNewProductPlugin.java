package com.bytedance.android.window.shop.home.tab.tabplugin;

import X.C606450Njk;
import X.C606660Nk5;
import X.C606820NkL;
import X.C607310Nl8;
import X.C612140Nsv;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowTabNewProductPlugin extends ECWindowJsbPlugin {
    public final ECWindowViewModel b;
    public final C606820NkL c;
    public final Function1<TabNavigationParams, Unit> d;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin, X.InterfaceC607970NmC
    public final void LIZ() {
        EventBusWrapper.unregister(this);
        super.LIZ();
    }

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin, X.InterfaceC607970NmC
    public final void LIZJ() {
        super.LIZJ();
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C612140Nsv[]{new C612140Nsv("ecom.coupon.receive_result", new ECWindowTabNewProductPlugin$createJsbActions$1(this)), new C612140Nsv("ecom.window.category_anchor", new ECWindowTabNewProductPlugin$createJsbActions$2(this))});
    }

    public final void onReceiveCategoryAnchorEvent(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("sec_author_id", "");
        if (!(!Intrinsics.areEqual(strOptString, "")) || strOptString == null || Intrinsics.areEqual(strOptString, this.b.i.getSecAuthorId())) {
            Function1<TabNavigationParams, Unit> function1 = this.d;
            TabNavigationParams.Companion.getClass();
            function1.invoke(C606660Nk5.LIZ(jSONObject));
        }
    }

    public final void onReceiveCouponEvent(JSONObject jSONObject) {
        boolean zOptBoolean = jSONObject.optBoolean("success", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("is_category_coupon", false);
        ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap = C606820NkL.LIZIZ;
        if (jSONObject.optInt("tab_select", C606820NkL.LIZJ.LIZ) == this.c.LIZ && zOptBoolean && zOptBoolean2) {
            onReceiveCategoryAnchorEvent(jSONObject);
        }
    }

    @Subscribe
    public final void onReceiveAnchorEvent(C606450Njk anchorParam) {
        WindowNavigationParam windowNavigationParamLIZIZ;
        Intrinsics.checkNotNullParameter(anchorParam, "anchorParam");
        if (!Intrinsics.areEqual(this.c, C606820NkL.LIZJ) || !Intrinsics.areEqual(anchorParam.LIZ, this.b.i.getSecAuthorId())) {
            return;
        }
        String str = anchorParam.LIZIZ;
        if (str == null) {
            WindowNavigationParam.Companion.getClass();
            windowNavigationParamLIZIZ = WindowNavigationParam.useLastParam;
            Intrinsics.checkNotNull(windowNavigationParamLIZIZ, "null cannot be cast to non-null type com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam<T of com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam.Companion.useLast>");
        } else {
            WindowNavigationParam.Companion.getClass();
            windowNavigationParamLIZIZ = C607310Nl8.LIZIZ(str);
        }
        String str2 = anchorParam.LIZJ;
        if (str2 == null) {
            str2 = "";
        }
        Long l = anchorParam.LIZLLL;
        Function1<TabNavigationParams, Unit> function1 = this.d;
        WindowNavigationParam.Companion.getClass();
        WindowNavigationParam windowNavigationParam = WindowNavigationParam.useLastParam;
        Intrinsics.checkNotNull(windowNavigationParam, "null cannot be cast to non-null type com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam<T of com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam.Companion.useLast>");
        Intrinsics.checkNotNull(windowNavigationParam, "null cannot be cast to non-null type com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam<T of com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam.Companion.useLast>");
        function1.invoke(new TabNavigationParams(windowNavigationParam, l, windowNavigationParamLIZIZ, str2, null, windowNavigationParam));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECWindowTabNewProductPlugin(ECWindowViewModel viewModel, C606820NkL currentTabType, Function1<? super TabNavigationParams, Unit> actionPerformer) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(currentTabType, "currentTabType");
        Intrinsics.checkNotNullParameter(actionPerformer, "actionPerformer");
        this.b = viewModel;
        this.c = currentTabType;
        this.d = actionPerformer;
    }
}
