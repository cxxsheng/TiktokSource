package com.bytedance.user.engagement.service.p016default;

import X.C463080Hz5;
import X.C463140HzB;
import com.bytedance.user.engagement.service.HwSearchService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class DefaultHwSearchServiceImpl implements HwSearchService {
    public static final DefaultHwSearchServiceImpl INSTANCE = new DefaultHwSearchServiceImpl();

    @Override // com.bytedance.user.engagement.service.HwSearchService
    public void init() {
        C463080Hz5.LJ("DefaultHwSearchServiceImpl", "com.bytedance.user.engagement.service.default.DefaultHwSearchServiceImpl.init");
    }

    @Override // com.bytedance.user.engagement.service.HwSearchService
    public void donate(C463140HzB deviceInfo, boolean z) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        C463080Hz5.LJ("DefaultHwSearchServiceImpl", "com.bytedance.user.engagement.service.default.DefaultHwSearchServiceImpl.donate");
    }

    @Override // com.bytedance.user.engagement.service.HwSearchService
    public void onItemClickEd(String schema, boolean z, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C463080Hz5.LJ("DefaultHwSearchServiceImpl", "com.bytedance.user.engagement.service.default.DefaultHwSearchServiceImpl.onItemClickEd");
    }
}
