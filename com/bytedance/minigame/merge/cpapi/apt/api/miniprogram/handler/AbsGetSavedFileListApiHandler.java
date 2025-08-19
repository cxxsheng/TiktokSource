package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public abstract class AbsGetSavedFileListApiHandler extends AbsGameAsyncApiHandler {

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder fileList(JSONArray jSONArray) {
            this.params.put("fileList", jSONArray);
            return this;
        }
    }

    public final void callbackFileTypeError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get saved file list fail", 21101, 3, "D").build());
    }

    public final void callbackGetFileListFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get saved file list fail", 21101, 91, "F").build());
    }

    public final void callbackNoSuchFile() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get saved file list fail", 21101, 2, "D").build());
    }

    public final void callbackParamError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get saved file list fail", 21101, 93, "F").build());
    }

    public final void callbackPermissionDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get saved file list fail", 21101, 1, "D").build());
    }

    public AbsGetSavedFileListApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
