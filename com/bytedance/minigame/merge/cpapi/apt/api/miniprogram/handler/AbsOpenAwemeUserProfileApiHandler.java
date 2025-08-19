package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes43.dex */
public abstract class AbsOpenAwemeUserProfileApiHandler extends AbsGameAsyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder hasFollowed(Boolean bool) {
            this.params.put("hasFollowed", bool);
            return this;
        }
    }

    public final void callbackActivityIsNull() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "activity is null", 21101, 91, "F").build());
    }

    public final void callbackNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not login", 21100, 96, "D").build());
    }

    public final void callbackUidIsNull() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "aweme uid is null", 21102, 98, "D").build());
    }

    public final void callbackFailure(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("openAwemeUserProfile:%s", str), 21103, 1, "F").build());
    }

    public AbsOpenAwemeUserProfileApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
