package com.tt.miniapp.webbridge.sync.reader;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.reader.IBdpReaderService;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InsertNovelRenderHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public final void insertNovelRender() {
        BdpPool.postMain(new ALambdaS842S0100000_11(this, 697));
    }

    private final void ensureTtTextEnv() {
        ((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).ensurePluginReady(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.reader.InsertNovelRenderHandler.ensureTtTextEnv.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InsertNovelRenderHandler.this.insertNovelRender();
            }
        }, new Runnable() { // from class: com.tt.miniapp.webbridge.sync.reader.InsertNovelRenderHandler.ensureTtTextEnv.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpLogger.w("tma_InsertNovelRenderHandler", "TTText env unavailable, miniapp plugin load failed");
                InsertNovelRenderHandler insertNovelRenderHandler = InsertNovelRenderHandler.this;
                insertNovelRenderHandler.invokeHandler(insertNovelRenderHandler.buildInternalError("plugin load failed"));
            }
        });
    }

    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_InsertNovelRenderHandler", this.mArgs);
        if (!((IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class)).isSupportReader()) {
            callbackAppUnSupportFeature();
            return CharacterUtils.empty();
        }
        if (this.mRender == null) {
            callbackFailInternalError("render is null");
            return CharacterUtils.empty();
        }
        Boolean boolIsMiniAppPluginFreeLaunch = ((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).isMiniAppPluginFreeLaunch();
        Intrinsics.checkNotNullExpressionValue(boolIsMiniAppPluginFreeLaunch, "getInst().getService(Bdp…MiniAppPluginFreeLaunch()");
        if (boolIsMiniAppPluginFreeLaunch.booleanValue()) {
            ensureTtTextEnv();
        } else {
            insertNovelRender();
        }
        return CharacterUtils.empty();
    }
}
