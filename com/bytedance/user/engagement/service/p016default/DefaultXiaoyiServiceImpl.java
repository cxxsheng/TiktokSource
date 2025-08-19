package com.bytedance.user.engagement.service.p016default;

import X.C463080Hz5;
import X.C463140HzB;
import com.bytedance.user.engagement.service.XiaoyiService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class DefaultXiaoyiServiceImpl implements XiaoyiService {
    public static final DefaultXiaoyiServiceImpl INSTANCE = new DefaultXiaoyiServiceImpl();

    @Override // com.bytedance.user.engagement.service.XiaoyiService
    public void onItemClickEd(String schema, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C463080Hz5.LJ("XiaoyiServiceImpl", "com.bytedance.user.engagement.service.default.XiaoyiServiceImpl.onItemClickEd");
    }

    @Override // com.bytedance.user.engagement.service.XiaoyiService
    public void xiaoyiDonate(C463140HzB deviceInfo, boolean z) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        C463080Hz5.LJ("XiaoyiServiceImpl", "com.bytedance.user.engagement.service.default.XiaoyiServiceImpl.xiaoyiDonate");
    }
}
