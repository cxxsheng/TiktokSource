package com.bytedance.minigame.merge.cpapi.impl.handler.share;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SetShareMenuVisibleApiHandler extends AbsGameAsyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((TitleBarService) getContext().getService(TitleBarService.class)).setShareMenuVisibility(TextUtils.equals(getApiName(), "showShareMenu"));
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetShareMenuVisibleApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
