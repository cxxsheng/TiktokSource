package com.minigame.merge.miniapphost.game;

import X.C484670Iso;
import X.InterfaceC480990Ims;
import X.InterfaceC484260Is9;
import X.InterfaceC489530J1o;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class IUnityGameManagerService extends ContextService<BdpAppContext> {
    public abstract void cleanOldUnityWebGLCache();

    public abstract void clearUnityGameCache();

    public abstract InterfaceC484260Is9 createUnityEngineProxyHelper();

    public abstract InterfaceC489530J1o createUnityGameActivityProxy(FragmentActivity fragmentActivity);

    public abstract InterfaceC480990Ims createUnityGameActivityProxyHelper();

    public abstract GameEngineType getUnityWebGlEngineType();

    public abstract boolean isNativeGame();

    public abstract boolean isNativeGame(MetaInfo metaInfo);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IUnityGameManagerService(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
