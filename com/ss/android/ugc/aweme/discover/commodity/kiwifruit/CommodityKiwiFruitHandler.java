package com.ss.android.ugc.aweme.discover.commodity.kiwifruit;

import X.C0ZK1;
import X.C1182750gm6;
import X.C1182930gmO;
import X.C1182940gmP;
import X.C1212290hXk;
import X.C1212310hXm;
import X.InterfaceC1216930hfE;
import X.InterfaceC1217010hfM;
import X.InterfaceC1217030hfO;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.widget.KiwiCreateViewContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CommodityKiwiFruitHandler implements KiwiFruitHandler, InterfaceC1217030hfO, ByteXGenericLifecycleObserver {
    public final InterfaceC1217010hfM a;
    public final Function1<KiwiFruitViewModel, InterfaceC1216930hfE> b;
    public InterfaceC1216930hfE c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onViewDestroy();
        }
    }

    @Override // X.InterfaceC1217030hfO
    public final InterfaceC1217010hfM LIZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final InterfaceC1217010hfM getKiwiFruitHost() {
        return this.a;
    }

    public final Fragment LIZIZ() {
        return this.a.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final void hideKiwiSheetWindow() {
        InterfaceC1216930hfE interfaceC1216930hfE = this.c;
        if (interfaceC1216930hfE != null) {
            interfaceC1216930hfE.hideKiwiSheetWindow();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final void onLoadingStateChange() {
        InterfaceC1216930hfE interfaceC1216930hfE = this.c;
        if (interfaceC1216930hfE != null) {
            interfaceC1216930hfE.onLoadingStateChange();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final boolean needInterceptMobShow() {
        InterfaceC1216930hfE interfaceC1216930hfE = this.c;
        if (interfaceC1216930hfE != null) {
            return interfaceC1216930hfE.needInterceptMobShow();
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onViewDestroy() {
        LIZIZ().getViewLifecycleOwner().getLifecycle().removeObserver(this);
        this.c = null;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final void onChangeTheme(int i) {
        InterfaceC1216930hfE interfaceC1216930hfE = this.c;
        if (interfaceC1216930hfE != null) {
            interfaceC1216930hfE.onChangeTheme(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final void reportMobPosition(int i) {
        InterfaceC1216930hfE interfaceC1216930hfE = this.c;
        if (interfaceC1216930hfE != null) {
            interfaceC1216930hfE.reportMobPosition(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final boolean checkKiwiMode(C1212290hXk data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1216930hfE interfaceC1216930hfE = this.c;
        if (interfaceC1216930hfE == null || !interfaceC1216930hfE.checkKiwiMode(data)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final boolean closeKiwiMode(Function1<? super C1212310hXm, Boolean> function1, Function1<? super C1212310hXm, Boolean> function12) {
        InterfaceC1216930hfE interfaceC1216930hfE = this.c;
        if (interfaceC1216930hfE != null) {
            return interfaceC1216930hfE.closeKiwiMode(function1, function12);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final boolean onBindData(C1212290hXk data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1216930hfE interfaceC1216930hfE = this.c;
        if (interfaceC1216930hfE != null) {
            return interfaceC1216930hfE.onBindData(data, z);
        }
        return false;
    }

    public CommodityKiwiFruitHandler(C0ZK1 kiwiFruitHost, Function1 buildFruitManager) {
        Intrinsics.checkNotNullParameter(kiwiFruitHost, "kiwiFruitHost");
        Intrinsics.checkNotNullParameter(buildFruitManager, "buildFruitManager");
        this.a = kiwiFruitHost;
        this.b = buildFruitManager;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final void changeFormat(View view, C1182750gm6 param) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC1216930hfE interfaceC1216930hfE = this.c;
        if (interfaceC1216930hfE != null) {
            interfaceC1216930hfE.changeFormat(view, param);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle, Function2<? super KiwiCreateViewContext, ? super ViewGroup, Unit> onInflateContentView) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(onInflateContentView, "onInflateContentView");
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(this);
        KiwiFruitViewModel injectModel = KiwiFruitViewModel.Companion.get(LIZIZ());
        C1182940gmP c1182940gmPLIZIZ = C1182930gmO.LIZIZ(LIZIZ());
        c1182940gmPLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(injectModel, "injectModel");
        c1182940gmPLIZIZ.a = injectModel;
        injectModel.setLinkFragment(new ALambdaS857S0100000_26(this, 91));
        InterfaceC1216930hfE interfaceC1216930hfEInvoke = this.b.invoke(injectModel);
        interfaceC1216930hfEInvoke.setOwnerHandler(this);
        this.c = interfaceC1216930hfEInvoke;
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(interfaceC1216930hfEInvoke);
        return interfaceC1216930hfEInvoke.onCreateView(inflater, viewGroup, bundle, onInflateContentView);
    }
}
