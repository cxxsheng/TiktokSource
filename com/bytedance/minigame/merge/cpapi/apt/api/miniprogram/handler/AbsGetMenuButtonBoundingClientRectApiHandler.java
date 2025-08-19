package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsGetMenuButtonBoundingClientRectApiHandler extends AbsGameSyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder bottom(Integer num) {
            this.params.put("bottom", num);
            return this;
        }

        public CallbackParamBuilder height(Integer num) {
            this.params.put("height", num);
            return this;
        }

        public CallbackParamBuilder left(Integer num) {
            this.params.put("left", num);
            return this;
        }

        public CallbackParamBuilder right(Integer num) {
            this.params.put("right", num);
            return this;
        }

        public CallbackParamBuilder top(Integer num) {
            this.params.put("top", num);
            return this;
        }

        public CallbackParamBuilder width(Integer num) {
            this.params.put("width", num);
            return this;
        }
    }

    public AbsGetMenuButtonBoundingClientRectApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
