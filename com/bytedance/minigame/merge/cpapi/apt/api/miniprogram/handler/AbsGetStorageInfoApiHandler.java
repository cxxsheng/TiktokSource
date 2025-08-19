package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class AbsGetStorageInfoApiHandler extends AbsGameTwinApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder currentSize(Long l) {
            this.params.put("currentSize", l);
            return this;
        }

        public CallbackParamBuilder keys(JSONArray jSONArray) {
            this.params.put("keys", jSONArray);
            return this;
        }

        public CallbackParamBuilder limitSize(Long l) {
            this.params.put("limitSize", l);
            return this;
        }
    }

    public AbsGetStorageInfoApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
