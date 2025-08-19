package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsGetThermalInfoSyncApiHandler extends AbsGameSyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder batteryTemperature(double d) {
            this.params.put("batteryTemperature", Double.valueOf(d));
            return this;
        }

        public CallbackParamBuilder thermalStatus(int i) {
            this.params.put("thermalStatus", Integer.valueOf(i));
            return this;
        }
    }

    public AbsGetThermalInfoSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
