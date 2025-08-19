package com.ss.android.ugc.aweme.hotspot.yellowbar.lynx;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import X.InterfaceC893040Ytv;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ShowSearchBubbleMethod extends AbstractC1506330pC0 {
    public final Lazy a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "showSearchBubble";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowSearchBubbleMethod(ContextProviderFactory factory) {
        super(factory);
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 340));
    }

    @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.handle(params, callback);
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        InterfaceC893040Ytv interfaceC893040Ytv;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IContextProvider iContextProvider = (IContextProvider) this.a.getValue();
        if (iContextProvider != null && (interfaceC893040Ytv = (InterfaceC893040Ytv) iContextProvider.provideInstance()) != null) {
            interfaceC893040Ytv.LJIL(ShowSearchBubbleMethod.class, params);
        }
        iReturn.onSuccess(new JSONObject());
    }
}
