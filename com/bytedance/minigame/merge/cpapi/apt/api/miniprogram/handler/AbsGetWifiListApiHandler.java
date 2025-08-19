package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes30.dex */
public abstract class AbsGetWifiListApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackGpsNotTurnedOn() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "gps not turned on", 21101).build());
    }

    public final void callbackInvokeFrequent() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invoke is too frequent", 21300).build());
    }

    public final void callbackWifiNotTurnedOn() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "wifi not turned on", 21100).build());
    }

    public AbsGetWifiListApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
