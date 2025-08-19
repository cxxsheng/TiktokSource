package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsGetLocalPhoneNumberTokenApiHandler extends AbsGameAsyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder code(Integer num) {
            this.params.put("code", num);
            return this;
        }

        public CallbackParamBuilder from(String str) {
            this.params.put("from", str);
            return this;
        }

        public CallbackParamBuilder verifyToken(String str) {
            this.params.put("verifyToken", str);
            return this;
        }
    }

    public AbsGetLocalPhoneNumberTokenApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
