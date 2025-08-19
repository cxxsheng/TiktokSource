package com.tt.miniapp.webbridge.sync.reader;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.tt.miniapp.reader.IBdpReaderService;
import kotlin.jvm.internal.ALambdaS842S0100000_11;

/* loaded from: classes4.dex */
public final class UpdateNovelRenderHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("tma_UpdateNovelRenderHandler", this.mArgs);
        if (!((IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class)).isSupportReader()) {
            callbackAppUnSupportFeature();
            return CharacterUtils.empty();
        }
        if (this.mRender == null) {
            callbackFailInternalError("render is null");
            return CharacterUtils.empty();
        }
        BdpPool.postMain(new ALambdaS842S0100000_11(this, 699));
        return CharacterUtils.empty();
    }
}
