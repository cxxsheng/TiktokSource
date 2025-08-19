package com.bytedance.android.livesdk.livecommerce.hybrid;

import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class LiveCommerceBridgeProvider implements IECBridgeProviderFactory {
    public static final LiveCommerceBridgeProvider LIZ = new LiveCommerceBridgeProvider();

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory
    public final Function0<List<ECBaseBridgeMethod>> getBulletBridgeProvider() {
        return AFLambdaS311S0000000_14.get$arr$(146);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory
    public final Function0<List<ECBaseBridgeMethod>> getHostBridgeProvider() {
        return AFLambdaS311S0000000_14.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory
    public final Function0<List<ECBaseBridgeMethod>> getLiveBridgeProvider() {
        return AFLambdaS311S0000000_14.get$arr$(148);
    }
}
