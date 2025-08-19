package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.pkg.PkgSources;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class AbsMergeVideoApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackUnknownCommand() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Unknown command", 20000).build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        ApiCallbackData apiCallbackData = paramParser.errorCallbackData;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(paramParser, apiInvokeInfo);
        }
    }

    public AbsMergeVideoApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public JSONArray mVideoPaths;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("videoPaths", JSONArray.class);
            if (param instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) param;
                PathService pathService = (PathService) AbsMergeVideoApiHandler.this.getContext().getService(PathService.class);
                if (pathService == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "videoPaths");
                    return;
                }
                this.mVideoPaths = new JSONArray();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String strOptString = jSONArray.optString(i);
                    if (pathService.isSchemaFile(strOptString)) {
                        this.mVideoPaths.put(pathService.toRealPath(strOptString));
                    } else {
                        String strSyncExtractFile = ((PkgSources) AbsMergeVideoApiHandler.this.getContext().getService(PkgSources.class)).syncExtractFile(strOptString);
                        if (!TextUtils.equals(strSyncExtractFile, strOptString)) {
                            this.mVideoPaths.put(strSyncExtractFile);
                        } else {
                            AbsApiHandler.Companion companion = AbsApiHandler.Companion;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("path error: ");
                            sb.append(strOptString);
                            this.errorCallbackData = companion.buildParamInvalid(apiName, StringBuilderCache.release(sb));
                        }
                    }
                }
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "videoPaths");
                this.mVideoPaths = null;
            }
            JSONArray jSONArray2 = this.mVideoPaths;
            if (jSONArray2 == null) {
                return;
            }
            if (jSONArray2.length() == 0) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "videoPaths");
            }
            BdpLogger.i("AbsMergeVideoApiHandler$ParamParser", "mergeVideo parse succeed");
        }
    }
}
