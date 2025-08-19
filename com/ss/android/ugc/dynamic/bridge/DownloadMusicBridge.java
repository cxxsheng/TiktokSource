package com.ss.android.ugc.dynamic.bridge;

import X.C2268221DjV;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS442S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DownloadMusicBridge extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "x.studioDownloadMusicSource";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Activity activity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String string = params.getString("musicID");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory != null && (activity = (Activity) contextProviderFactory.provideInstance(FragmentActivity.class)) != null) {
            activity.finish();
        }
        C2268221DjV.LIZ().LJIILLIIL().getEffectService().createStickerMusicFetcher().LIZIZ(string, AFLambdaS327S0000000_29.get$arr$(741), AFLambdaS365S0000000_12.get$arr$(922), AFLambdaS442S0000000_29.get$arr$(10), true);
    }
}
