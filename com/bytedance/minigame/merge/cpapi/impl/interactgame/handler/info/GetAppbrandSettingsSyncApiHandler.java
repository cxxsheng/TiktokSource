package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.info;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsGetAppbrandSettingsSyncApiHandler;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class GetAppbrandSettingsSyncApiHandler extends AbsGetAppbrandSettingsSyncApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAppbrandSettingsSyncApiHandler(IApiRuntimeBase sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsGetAppbrandSettingsSyncApiHandler
    public ApiCallbackData handleApi(AbsGetAppbrandSettingsSyncApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        JSONObject settings;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (paramParser.names.length() == 0) {
            ApiCallbackData apiCallbackDataBuildInvalidSettingsParams = buildInvalidSettingsParams("names", "");
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidSettingsParams, "buildInvalidSettingsParams(\"names\", \"\")");
            return apiCallbackDataBuildInvalidSettingsParams;
        }
        JSONObject jSONObject = new JSONObject();
        int length = paramParser.names.length();
        for (int i = 0; i < length; i++) {
            String name = paramParser.names.optString(i);
            Intrinsics.checkNotNullExpressionValue(name, "name");
            if (name.length() != 0) {
                if (Intrinsics.areEqual("host", paramParser.from)) {
                    settings = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(name);
                } else {
                    settings = MiniAppSettingsHelper.getSettings(name);
                }
                if (settings == null) {
                    jSONObject.put(name, new JSONObject());
                } else {
                    JSONObject jSONObject2 = paramParser.fields;
                    if (jSONObject2 != null && (jSONArrayOptJSONArray = jSONObject2.optJSONArray(name)) != null && jSONArrayOptJSONArray.length() != 0) {
                        int length2 = jSONArrayOptJSONArray.length();
                        int i2 = 0;
                        while (true) {
                            if (i2 < length2) {
                                String key = jSONArrayOptJSONArray.optString(i2);
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                if (key.length() == 0 || settings == null) {
                                    break;
                                }
                                settings = settings.optJSONObject(key);
                                i2++;
                            } else if (settings == null) {
                                break;
                            }
                        }
                        settings = new JSONObject();
                        jSONObject.put(name, settings);
                    } else {
                        jSONObject.put(name, settings);
                    }
                }
            }
        }
        AbsGetAppbrandSettingsSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetAppbrandSettingsSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.data(jSONObject);
        return buildOkResult(callbackParamBuilderCreate.build());
    }
}
