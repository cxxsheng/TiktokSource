package com.minigame.merge.miniapp.game.more.api.handler;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowMoreGamesModalApiHandler;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShowMoreGamesModalApiHandler extends AbsShowMoreGamesModalApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowMoreGamesModalApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowMoreGamesModalApiHandler
    public final void handleApi(AbsShowMoreGamesModalApiHandler.ParamParser input, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("input: ");
        sb.append(apiInvokeInfo.getJsonParams());
        AppBrandLogger.d("_MG_ShowMoreGamesModal", StringBuilderCache.release(sb));
        BdpPool.runOnMain(new ALambdaS285S0300000_11(this, input, apiInvokeInfo, 34));
    }
}
