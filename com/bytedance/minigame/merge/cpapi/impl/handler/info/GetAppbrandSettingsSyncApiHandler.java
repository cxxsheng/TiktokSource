package com.bytedance.minigame.merge.cpapi.impl.handler.info;

import X.AbstractC1794780whF;
import X.C1794770whE;
import X.C1794790whG;
import X.C485420Iu1;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class GetAppbrandSettingsSyncApiHandler extends AbstractC1794780whF {
    private final JSONObject getHostSDKRootSetting(String str) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(str);
    }

    private final JSONObject getSDKRootSetting(String str) {
        if (HostAppInfoUtil.getHostApplication() == null) {
            return null;
        }
        return C485420Iu1.LJIIIIZZ().optJSONObject(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAppbrandSettingsSyncApiHandler(IApiRuntimeBase sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    private final Object getSettingData(JSONObject jSONObject, List<String> list) {
        if (list == null) {
            return jSONObject;
        }
        Object objOpt = jSONObject;
        for (String str : list) {
            if (objOpt instanceof JSONObject) {
                objOpt = ((JSONObject) objOpt).opt(str);
            } else {
                return null;
            }
        }
        return objOpt;
    }

    @Override // X.AbstractC1794780whF
    public ApiCallbackData handleApi(C1794770whE paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        String string;
        JSONObject hostSDKRootSetting;
        JSONObject sDKRootSetting;
        Object settingData;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Object obj = paramParser.LIZIZ.get(0);
        if (obj != null && (string = obj.toString()) != null) {
            if (Intrinsics.areEqual("sdk", paramParser.LIZJ)) {
                hostSDKRootSetting = getSDKRootSetting(string);
                sDKRootSetting = getHostSDKRootSetting(string);
            } else {
                hostSDKRootSetting = getHostSDKRootSetting(string);
                sDKRootSetting = getSDKRootSetting(string);
            }
            ArrayList arrayList = new ArrayList();
            int length = paramParser.LIZIZ.length();
            for (int i = 1; i < length; i++) {
                Object obj2 = paramParser.LIZIZ.get(i);
                if (obj2 == null) {
                    return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "fields");
                }
                arrayList.add(obj2.toString());
            }
            if ((hostSDKRootSetting == null || (settingData = getSettingData(hostSDKRootSetting, arrayList)) == null) && (sDKRootSetting == null || (settingData = getSettingData(sDKRootSetting, arrayList)) == null)) {
                if (hostSDKRootSetting == null && sDKRootSetting == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getAppbrandSettingsSync clientNotFetchSetting, rootKey=");
                    sb.append(string);
                    sb.append(", keyList=");
                    sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
                    sb.append(", priority=");
                    sb.append(paramParser.LIZJ);
                    BdpLogger.e("GetAppbrandSettingsSyncApiHandler", StringBuilderCache.release(sb));
                    ApiCallbackData apiCallbackDataBuildClientNotFetchSetting = buildClientNotFetchSetting();
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildClientNotFetchSetting, "buildClientNotFetchSetting()");
                    return apiCallbackDataBuildClientNotFetchSetting;
                }
                ApiCallbackData apiCallbackDataBuildNoTargetFieldSettingData = buildNoTargetFieldSettingData();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoTargetFieldSettingData, "buildNoTargetFieldSettingData()");
                return apiCallbackDataBuildNoTargetFieldSettingData;
            }
            C1794790whG c1794790whG = new C1794790whG();
            c1794790whG.LIZ.put("data", settingData);
            return buildOkResult(c1794790whG.LIZ);
        }
        return AbsApiHandler.Companion.buildParamInvalid(getApiName(), "fields");
    }
}
