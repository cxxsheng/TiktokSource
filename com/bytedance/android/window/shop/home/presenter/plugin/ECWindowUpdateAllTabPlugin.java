package com.bytedance.android.window.shop.home.presenter.plugin;

import X.C612140Nsv;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowUpdateAllTabPlugin extends ECWindowJsbPlugin {
    public final Function0<String> b;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C612140Nsv("ecom.window.refresh_all_tab", new ECWindowUpdateAllTabPlugin$createJsbActions$1(this)));
    }

    public ECWindowUpdateAllTabPlugin(Function0<String> getSecAuthorId) {
        Intrinsics.checkNotNullParameter(getSecAuthorId, "getSecAuthorId");
        this.b = getSecAuthorId;
    }
}
