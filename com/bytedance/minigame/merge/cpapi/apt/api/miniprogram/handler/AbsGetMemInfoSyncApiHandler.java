package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes43.dex */
public abstract class AbsGetMemInfoSyncApiHandler extends AbsGameSyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder platform() {
            this.params.put("platform", "android");
            return this;
        }

        public CallbackParamBuilder appUsed(Long l) {
            this.params.put("appUsed", l);
            return this;
        }

        public CallbackParamBuilder dalvikPss(Long l) {
            this.params.put("dalvikPss", l);
            return this;
        }

        public CallbackParamBuilder javaHeapMax(Long l) {
            this.params.put("javaHeapMax", l);
            return this;
        }

        public CallbackParamBuilder javaHeapUsed(Long l) {
            this.params.put("javaHeapUsed", l);
            return this;
        }

        public CallbackParamBuilder nativePss(Long l) {
            this.params.put("nativePss", l);
            return this;
        }

        public CallbackParamBuilder otherPss(Long l) {
            this.params.put("otherPss", l);
            return this;
        }

        public CallbackParamBuilder systemUsed(Long l) {
            this.params.put("systemUsed", l);
            return this;
        }

        public CallbackParamBuilder totalBytes(Long l) {
            this.params.put("totalBytes", l);
            return this;
        }

        public CallbackParamBuilder totalPss(Long l) {
            this.params.put("totalPss", l);
            return this;
        }
    }

    public AbsGetMemInfoSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
