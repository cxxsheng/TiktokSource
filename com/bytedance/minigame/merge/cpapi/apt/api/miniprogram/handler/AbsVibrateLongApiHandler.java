package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsVibrateLongApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackVibratorDisable() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "vibrator disable", 21100, 77, "U").build());
    }

    public AbsVibrateLongApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
