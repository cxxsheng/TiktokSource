package com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;

/* loaded from: classes43.dex */
public abstract class AbsGetHostInfoSyncApiHandler extends AbsGameSyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public SandboxJsonObject build() {
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            sandboxJsonObject.put("data", this.params.toJson());
            return sandboxJsonObject;
        }

        public CallbackParamBuilder aid(String str) {
            this.params.put("aid", str);
            return this;
        }

        public CallbackParamBuilder channel(String str) {
            this.params.put("channel", str);
            return this;
        }

        public CallbackParamBuilder deviceBrand(String str) {
            this.params.put("deviceBrand", str);
            return this;
        }

        public CallbackParamBuilder devicePlatform(String str) {
            this.params.put("devicePlatform", str);
            return this;
        }

        public CallbackParamBuilder deviceType(String str) {
            this.params.put("deviceType", str);
            return this;
        }

        public CallbackParamBuilder did(String str) {
            this.params.put("did", str);
            return this;
        }

        public CallbackParamBuilder hostSession(String str) {
            this.params.put("hostSession", str);
            return this;
        }

        public CallbackParamBuilder iid(String str) {
            this.params.put("iid", str);
            return this;
        }

        public CallbackParamBuilder isLogin(Boolean bool) {
            this.params.put("isLogin", bool);
            return this;
        }

        public CallbackParamBuilder osVersion(String str) {
            this.params.put("osVersion", str);
            return this;
        }

        public CallbackParamBuilder uid(String str) {
            this.params.put("uid", str);
            return this;
        }

        public CallbackParamBuilder updateVersion(String str) {
            this.params.put("updateVersion", str);
            return this;
        }

        public CallbackParamBuilder version(String str) {
            this.params.put("version", str);
            return this;
        }

        public CallbackParamBuilder versionName(String str) {
            this.params.put(AwarenessInBean.VERSION_NAME, str);
            return this;
        }
    }

    public AbsGetHostInfoSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
