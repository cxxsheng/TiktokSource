package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes30.dex */
public abstract class AbsGetConnectedWifiApiHandler extends AbsGameAsyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder BSSID(String str) {
            this.params.put("BSSID", str);
            return this;
        }

        public CallbackParamBuilder SSID(String str) {
            this.params.put("SSID", str);
            return this;
        }

        public CallbackParamBuilder secure(Boolean bool) {
            this.params.put("secure", bool);
            return this;
        }

        public CallbackParamBuilder signalStrength(Integer num) {
            this.params.put("signalStrength", num);
            return this;
        }
    }

    public final void callbackInvalidSSID() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid SSID", 21101).build());
    }

    public final void callbackWifiNotTurnedOn() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "wifi not turned on", 21100).build());
    }

    public AbsGetConnectedWifiApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
