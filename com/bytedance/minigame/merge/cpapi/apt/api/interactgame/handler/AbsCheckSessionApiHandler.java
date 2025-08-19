package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsCheckSessionApiHandler extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackIsEmptySession() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "session is empty", 21100, 1, "D").build());
    }

    public final void callbackIsExpiredSession() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "session is expired", 21101, 2, "D").build());
    }

    public AbsCheckSessionApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
