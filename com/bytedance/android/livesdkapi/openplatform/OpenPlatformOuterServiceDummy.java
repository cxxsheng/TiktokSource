package com.bytedance.android.livesdkapi.openplatform;

import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenPlatformOuterServiceDummy implements IOpenPlatformOuterService {
    @Override // com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService
    public void invokeLiveOpenApi(String appId, JSONObject params, LiveOpenApiCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService
    public void openExplainCardSettingDialog(String appId, JSONObject params, LiveOpenApiCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService
    public void openMiniGameAnchorPanel(Context context, JSONObject params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public OpenPlatformOuterServiceDummy() {
        ServiceManager.registerService(IOpenPlatformOuterService.class, this);
    }
}
