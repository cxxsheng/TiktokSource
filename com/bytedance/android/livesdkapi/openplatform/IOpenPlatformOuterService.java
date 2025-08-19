package com.bytedance.android.livesdkapi.openplatform;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.openplatform.impl.base.OpenPlatformOuterServiceImpl")
@ServiceDummyLookup("com.bytedance.android.livesdkapi.openplatform.OpenPlatformOuterServiceDummy")
/* loaded from: classes30.dex */
public interface IOpenPlatformOuterService extends IService {
    void invokeLiveOpenApi(String str, JSONObject jSONObject, LiveOpenApiCallback liveOpenApiCallback);

    void openExplainCardSettingDialog(String str, JSONObject jSONObject, LiveOpenApiCallback liveOpenApiCallback);

    void openMiniGameAnchorPanel(Context context, JSONObject jSONObject);
}
