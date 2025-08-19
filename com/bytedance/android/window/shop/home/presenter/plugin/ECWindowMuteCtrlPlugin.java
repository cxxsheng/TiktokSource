package com.bytedance.android.window.shop.home.presenter.plugin;

import X.C612140Nsv;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowMuteCtrlPlugin extends ECWindowJsbPlugin {
    public final ECWindowViewModel b;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C612140Nsv("ecom.window.video.mute.event", new ECWindowMuteCtrlPlugin$createJsbActions$1(this)));
    }

    public ECWindowMuteCtrlPlugin(ECWindowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.b = viewModel;
    }
}
