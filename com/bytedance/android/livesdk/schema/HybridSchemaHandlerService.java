package com.bytedance.android.livesdk.schema;

import X.C1408090mdY;
import X.InterfaceC1449530niO;
import android.content.Context;
import com.bytedance.android.live.schema.IHybridSchemaHandlerService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.interfaces.IMiddlewareHandlerWithCallback;
import com.bytedance.android.livesdk.schema.interfaces.ISchemaHandler;
import com.bytedance.android.livesdk.schema.model.RedirectSchemaModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class HybridSchemaHandlerService implements IHybridSchemaHandlerService {
    @Override // com.bytedance.android.live.schema.IHybridSchemaHandlerService
    public IMiddlewareHandlerWithCallback<BaseSchemaModel> getCommerceWebViewSchemaHandler() {
        return new CommerceWebActionHandler();
    }

    @Override // com.bytedance.android.live.schema.IHybridSchemaHandlerService
    public IMiddlewareHandlerWithCallback<BaseSchemaModel> getLynxViewSchemaHandler() {
        return new LynxSchemaHandler();
    }

    @Override // com.bytedance.android.live.schema.IHybridSchemaHandlerService
    public ISchemaHandler<RedirectSchemaModel> getRedirectSchemaHandler() {
        return new RedirectHandler();
    }

    @Override // com.bytedance.android.live.schema.IHybridSchemaHandlerService
    public InterfaceC1449530niO getWebViewHandler() {
        return new WebViewActionHandler();
    }

    @Override // com.bytedance.android.live.schema.IHybridSchemaHandlerService
    public IMiddlewareHandlerWithCallback<BaseSchemaModel> getWebViewSchemaHandler() {
        return new WebViewActionHandler();
    }

    @Override // com.bytedance.android.live.schema.IHybridSchemaHandlerService
    public boolean show(Context context, LiveDialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        return C1408090mdY.LIZ(context, dialogFragment);
    }
}
