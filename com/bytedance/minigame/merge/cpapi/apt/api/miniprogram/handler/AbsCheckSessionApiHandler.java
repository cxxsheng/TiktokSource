package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsCheckSessionApiHandler extends AbsGameAsyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder session(String str) {
            this.params.put("session", str);
            return this;
        }
    }

    public final void callbackIsEmptySession() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "session is empty", 21101, 1, "D").build());
    }

    public final void callbackIsExpiredSession() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "session is expired", 21102, 3, "D").build());
    }

    public final void callbackNoValidSession() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no valid session", 21100, 2, "D").build());
    }

    public AbsCheckSessionApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
