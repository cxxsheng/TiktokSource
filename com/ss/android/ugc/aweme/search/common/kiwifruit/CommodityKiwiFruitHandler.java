package com.ss.android.ugc.aweme.search.common.kiwifruit;

import X.C1182080gl1;
import X.C1182310glO;
import X.C1182930gmO;
import X.C1182940gmP;
import X.C1212270hXi;
import X.C1212300hXl;
import X.C383750EuQ;
import X.C881690Ybc;
import X.InterfaceC1184090goG;
import X.InterfaceC1184100goH;
import X.InterfaceC1184130goK;
import X.InterfaceC1212250hXg;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CommodityKiwiFruitHandler implements InterfaceC1184090goG, InterfaceC1212250hXg, ByteXGenericLifecycleObserver {
    public final InterfaceC1184130goK a;
    public final Function1<KiwiFruitViewModel, InterfaceC1184100goH> b;
    public InterfaceC1184100goH c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onViewDestroy();
        }
    }

    @Override // X.InterfaceC1212250hXg
    public final InterfaceC1184130goK LIZ() {
        return this.a;
    }

    public final Fragment LIZIZ() {
        return this.a.LIZJ();
    }

    @Override // X.InterfaceC1184090goG
    public final void PM0() {
        InterfaceC1184100goH interfaceC1184100goH = this.c;
        if (interfaceC1184100goH != null) {
            interfaceC1184100goH.PM0();
        }
    }

    @Override // X.InterfaceC1184090goG
    public final void hideKiwiSheetWindow() {
        InterfaceC1184100goH interfaceC1184100goH = this.c;
        if (interfaceC1184100goH != null) {
            interfaceC1184100goH.hideKiwiSheetWindow();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onViewDestroy() {
        LIZIZ().getViewLifecycleOwner().getLifecycle().removeObserver(this);
        this.c = null;
    }

    @Override // X.InterfaceC1184090goG
    public final boolean lx0(C1212270hXi data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1184100goH interfaceC1184100goH = this.c;
        if (interfaceC1184100goH == null || !interfaceC1184100goH.lx0(data)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1184090goG
    public final boolean closeKiwiMode(Function1<? super C1212300hXl, Boolean> function1, Function1<? super C1212300hXl, Boolean> function12) {
        InterfaceC1184100goH interfaceC1184100goH = this.c;
        if (interfaceC1184100goH != null) {
            return interfaceC1184100goH.closeKiwiMode(function1, function12);
        }
        return false;
    }

    public CommodityKiwiFruitHandler(C1182080gl1 kiwiFruitHost, Function1 buildFruitManager) {
        Intrinsics.checkNotNullParameter(kiwiFruitHost, "kiwiFruitHost");
        Intrinsics.checkNotNullParameter(buildFruitManager, "buildFruitManager");
        this.a = kiwiFruitHost;
        this.b = buildFruitManager;
    }

    @Override // X.InterfaceC1184090goG
    public final boolean ne1(C1212270hXi data, boolean z, C881690Ybc c881690Ybc) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1184100goH interfaceC1184100goH = this.c;
        if (interfaceC1184100goH != null) {
            return interfaceC1184100goH.ne1(data, z, c881690Ybc);
        }
        return false;
    }

    @Override // X.InterfaceC1184090goG
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle, Function2<? super C1182310glO, ? super ViewGroup, Unit> onInflateContentView) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(onInflateContentView, "onInflateContentView");
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(this);
        KiwiFruitViewModel injectModel = C383750EuQ.LIZ(LIZIZ());
        C1182940gmP c1182940gmPLIZIZ = C1182930gmO.LIZIZ(LIZIZ());
        c1182940gmPLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(injectModel, "injectModel");
        c1182940gmPLIZIZ.a = injectModel;
        injectModel.s = new ALambdaS857S0100000_26(this, 806);
        InterfaceC1184100goH interfaceC1184100goHInvoke = this.b.invoke(injectModel);
        interfaceC1184100goHInvoke.Lt(this);
        this.c = interfaceC1184100goHInvoke;
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(interfaceC1184100goHInvoke);
        return interfaceC1184100goHInvoke.onCreateView(inflater, viewGroup, bundle, onInflateContentView);
    }
}
