package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC532560Knr;
import X.C532590Knu;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XHideSearchLoading extends AbstractC532560Knr implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 68));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        FragmentActivity fragmentActivity;
        C532590Knu c532590Knu;
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) this.d.getValue();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (c532590Knu = (C532590Knu) ViewModelProviders.of(fragmentActivity).get(C532590Knu.class)) != null && (nextLiveData = c532590Knu.b) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
    }
}
