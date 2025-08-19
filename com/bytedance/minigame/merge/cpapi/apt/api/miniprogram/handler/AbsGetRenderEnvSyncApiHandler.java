package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsGetRenderEnvSyncApiHandler extends AbsGameSyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder enableCanvasRenderInBrowser(Boolean bool) {
            this.params.put("enableCanvasRenderInBrowser", bool);
            return this;
        }

        public CallbackParamBuilder useTTWebviewRender(Boolean bool) {
            this.params.put("useTTWebviewRender", bool);
            return this;
        }

        public CallbackParamBuilder useWebLivePlayer(Boolean bool) {
            this.params.put("useWebLivePlayer", bool);
            return this;
        }

        public CallbackParamBuilder useWebVideo(Boolean bool) {
            this.params.put("useWebVideo", bool);
            return this;
        }
    }

    public AbsGetRenderEnvSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
