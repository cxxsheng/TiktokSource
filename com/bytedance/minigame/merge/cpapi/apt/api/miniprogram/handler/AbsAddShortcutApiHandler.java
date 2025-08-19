package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes4.dex */
public abstract class AbsAddShortcutApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackInstallFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "add shortcut fail", 21303, 1, "F").build());
    }

    public final void callbackPermissionDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "system auth deny", 21301, 89, "U").build());
    }

    public final void callbackTimeout() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get results timed out", 21302, 2, "F").build());
    }

    public final void callbackUpdateDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "update deny", 21304, 90, "U").build());
    }

    public final void callbackUserCancel() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user cancel", 21305, 95, "U").build());
    }

    public AbsAddShortcutApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String from;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            Object param = apiInvokeInfo.getParam("from", String.class);
            if (param instanceof String) {
                String str = (String) param;
                if (!"api".equals(str) && !"user_exit".equals(str)) {
                    this.from = null;
                    return;
                } else {
                    this.from = str;
                    return;
                }
            }
            this.from = null;
        }
    }
}
