package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC1192480h1n;
import X.C1192520h1r;
import X.InterfaceC1192490h1o;
import X.InterfaceC1192500h1p;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public final class XSwitchScanResultTabMethod extends AbstractC1192480h1n {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 221));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        C1192520h1r c1192520h1r;
        VisualSearchResultViewModel visualSearchResultViewModel;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        InterfaceC1192490h1o params = (InterfaceC1192490h1o) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) this.d.getValue();
        if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null) {
            c1192520h1r = (C1192520h1r) ViewModelProviders.of(fragmentActivity2).get(C1192520h1r.class);
        } else {
            c1192520h1r = null;
        }
        Context context2 = (Context) this.d.getValue();
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            visualSearchResultViewModel = (VisualSearchResultViewModel) ViewModelProviders.of(fragmentActivity).get(VisualSearchResultViewModel.class);
        } else {
            visualSearchResultViewModel = null;
        }
        if (c1192520h1r != null) {
            c1192520h1r.b = params.getEnterMethod();
            c1192520h1r.c = params.getClientEngineExtra();
            c1192520h1r.a = params.getTransEventExtra();
        }
        String targetTab = params.getTargetTab();
        if (Intrinsics.areEqual(targetTab, "general")) {
            if (visualSearchResultViewModel != null && (mutableLiveData2 = visualSearchResultViewModel.e) != null) {
                mutableLiveData2.setValue(0);
            }
        } else if (Intrinsics.areEqual(targetTab, "goods") && visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.e) != null) {
            mutableLiveData.setValue(1);
        }
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1192500h1p.class)), null, 2, null);
    }
}
