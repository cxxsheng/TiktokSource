package com.bytedance.android.livesdk.utils;

import X.C1387205Oh;
import com.bytedance.android.livesdkapi.service.ILiveResourceService;
import com.bytedance.android.livesdkapi.util.LiveResourceModel;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveSdkResource implements ILiveResourceService {
    public static final C1387205Oh Companion = new Object() { // from class: X.05Oh
    };
    public static final Map<LiveResourceModel, Integer> resourceMap = MapsKt__MapsKt.mapOf(TuplesKt.to(LiveResourceModel.TTLIVE_NO_NETWORK, Integer.valueOf(R.drawable.__res_0x7f0863c3)), TuplesKt.to(LiveResourceModel.TTLIVE_FEED_EMPTY, Integer.valueOf(R.drawable.__res_0x7f086780)));

    @Override // com.bytedance.android.livesdkapi.service.ILiveResourceService
    public int getResourceId(LiveResourceModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Integer num = resourceMap.get(model);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
