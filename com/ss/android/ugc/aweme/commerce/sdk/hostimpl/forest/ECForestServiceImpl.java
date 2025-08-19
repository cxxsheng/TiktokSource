package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.forest;

import com.bytedance.android.ec.host.api.hybrid.IECForestHostService;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.pollyfill.NetWorker;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECForestServiceImpl implements IECForestHostService {
    public static final ECForestServiceImpl LIZ = new ECForestServiceImpl();

    @Override // com.bytedance.android.ec.host.api.hybrid.IECForestHostService
    public final void fetchLiveResourceAsync(String url, Function1<? super byte[], Unit> callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
        if (liveForest != null) {
            RequestParams requestParams = new RequestParams(null, 1, null);
            requestParams.LJIILLIIL = NetWorker.TTNet;
            liveForest.fetchResourceAsync(url, requestParams, new ALambdaS898S0100000_14(callback, (Function1<? super byte[], Unit>) MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        }
    }
}
