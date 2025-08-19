package com.bytedance.android.window.shop.home.tab.tabplugin.subtabs;

import X.C606450Njk;
import X.C610750Nqg;
import X.C612140Nsv;
import X.C612710Ntq;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes7.dex */
public final class ECWindowTabsSelectionJSbPluginExp extends ECWindowJsbPlugin {
    public final ECWindowViewModel b;
    public final Function2<String, List<C610750Nqg>, Unit> c;
    public final List<C610750Nqg> d;
    public final List<Runnable> e;
    public Disposable f;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin, X.InterfaceC607970NmC
    public final void LIZJ() {
        super.LIZJ();
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin, X.InterfaceC607970NmC
    public final void LIZ() {
        super.LIZ();
        EventBusWrapper.unregister(this);
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C612140Nsv[]{new C612140Nsv("ecom.coupon.receive_result", new ECWindowTabsSelectionJSbPluginExp$createJsbActions$1(this)), new C612140Nsv("ecom.window.tab_anchor", new ECWindowTabsSelectionJSbPluginExp$createJsbActions$2(this))});
    }

    @Subscribe
    public final void onReceiveAnchorEvent(C606450Njk anchorParam) {
        Intrinsics.checkNotNullParameter(anchorParam, "anchorParam");
        if (!Intrinsics.areEqual(anchorParam.LIZ, this.b.i.getSecAuthorId())) {
            return;
        }
        this.c.invoke(anchorParam.LIZIZ, this.d);
    }

    public ECWindowTabsSelectionJSbPluginExp(ECWindowViewModel viewModel, Function2 onTabSelected, C612710Ntq categoryListSource) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onTabSelected, "onTabSelected");
        Intrinsics.checkNotNullParameter(categoryListSource, "categoryListSource");
        this.b = viewModel;
        this.c = onTabSelected;
        this.d = new ArrayList();
        this.e = new ArrayList();
        categoryListSource.subscribe(new Observer<List<? extends C610750Nqg>>() { // from class: X.0NkJ
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.f = d;
            }

            @Override // io.reactivex.Observer
            public final void onNext(List<? extends C610750Nqg> list) {
                List<? extends C610750Nqg> category = list;
                Intrinsics.checkNotNullParameter(category, "category");
                if (!category.isEmpty()) {
                    ((ArrayList) this.a.d).clear();
                    ((ArrayList) this.a.d).addAll(category);
                    while (!((ArrayList) this.a.e).isEmpty()) {
                        ((Runnable) ((ArrayList) this.a.e).remove(0)).run();
                    }
                }
            }
        });
    }
}
