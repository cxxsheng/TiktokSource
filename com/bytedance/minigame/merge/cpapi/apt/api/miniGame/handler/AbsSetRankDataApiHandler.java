package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes43.dex */
public abstract class AbsSetRankDataApiHandler extends AbsGameAsyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder result(String str) {
            this.params.put("result", str);
            return this;
        }
    }

    public final void callbackRequestFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "request fail", 21101).build());
    }

    public AbsSetRankDataApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
