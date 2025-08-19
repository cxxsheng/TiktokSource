package com.bytedance.minigame.merge.cpapi.impl.handler.video;

import X.C1783090wOO;
import X.C1793520wfD;
import X.C1793530wfE;
import X.C1793540wfF;
import X.C1793560wfH;
import X.InterfaceC1793510wfC;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsMergeVideoApiHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DecimalFormat;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MergeVideoApiHandler extends AbsMergeVideoApiHandler {
    public final String TAG;

    public final int transformFloat2Int(float f) {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMaximumFractionDigits(2);
        return (int) (Float.valueOf(decimalFormat.format(f)).floatValue() * 100);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeVideoApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "MergeVideoApiHandler";
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [com.bytedance.minigame.merge.cpapi.impl.handler.video.MergeVideoApiHandler$handleApi$1] */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsMergeVideoApiHandler
    public void handleApi(AbsMergeVideoApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final Ref.IntRef intRef = new Ref.IntRef();
        JSONArray jSONArray = paramParser.mVideoPaths;
        final ?? r10 = new InterfaceC1793510wfC() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.video.MergeVideoApiHandler.handleApi.1
            @Override // X.InterfaceC1793510wfC
            public void onProgress(float f) throws JSONException {
                int iTransformFloat2Int = MergeVideoApiHandler.this.transformFloat2Int(f);
                Ref.IntRef intRef2 = intRef;
                if (iTransformFloat2Int > intRef2.element) {
                    intRef2.element = iTransformFloat2Int;
                    MergeVideoApiHandler mergeVideoApiHandler = MergeVideoApiHandler.this;
                    ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("progress", Integer.valueOf(iTransformFloat2Int));
                    mergeVideoApiHandler.createCallback(apiInvokeInfo2, "progressUpdate", "mergeVideoStateChange:progressUpdate", jSONObject);
                }
            }

            @Override // X.InterfaceC1793510wfC
            public void onFail(int i, String str) {
                String str2;
                String str3 = str;
                String str4 = MergeVideoApiHandler.this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mergeVideo error code: ");
                sb.append(i);
                sb.append(" message: ");
                sb.append(str3);
                BdpLogger.e(str4, StringBuilderCache.release(sb));
                MergeVideoApiHandler mergeVideoApiHandler = MergeVideoApiHandler.this;
                ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                if (str3 == null) {
                    str2 = "mergeVideoStateChange:fail";
                } else {
                    str2 = str3;
                }
                mergeVideoApiHandler.createCallback(apiInvokeInfo2, "fail", str2, new JSONObject());
                MergeVideoApiHandler mergeVideoApiHandler2 = MergeVideoApiHandler.this;
                ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                String apiName = mergeVideoApiHandler2.getApiName();
                if (str3 == null) {
                    str3 = "";
                }
                mergeVideoApiHandler2.callbackData(companion.createFail(apiName, str3, i, 1, "F").build());
            }

            @Override // X.InterfaceC1793510wfC
            public void onSuccess(String str, long j) throws JSONException {
                String str2 = MergeVideoApiHandler.this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mergeVideo error duration: ");
                sb.append(j);
                sb.append(" videoPath: ");
                sb.append(str);
                BdpLogger.i(str2, StringBuilderCache.release(sb));
                MergeVideoApiHandler mergeVideoApiHandler = MergeVideoApiHandler.this;
                ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                JSONObject jSONObject = new JSONObject();
                PathService pathService = (PathService) MergeVideoApiHandler.this.getContext().getService(PathService.class);
                Intrinsics.checkNotNull(str);
                jSONObject.putOpt("videoPath", pathService.toSchemePath(str)).putOpt("videoDuration", Long.valueOf(j));
                mergeVideoApiHandler.createCallback(apiInvokeInfo2, "success", "mergeVideoStateChange:ok", jSONObject);
                MergeVideoApiHandler.this.callbackOk();
            }
        };
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpLogger.i("MediaEditUtil", "mergeVideo()");
        C1793530wfE c1793530wfE = new C1793530wfE();
        if (jSONArray.length() <= 1) {
            r10.onFail(-1001, "path should be > 1");
            return;
        }
        String str = "";
        final long jLIZIZ = 0;
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof String) {
                if (i == 0) {
                    str = (String) objOpt;
                }
                jLIZIZ += C1783090wOO.LIZIZ(r8);
                ((ArrayList) c1793530wfE.LIZJ).add(new C1793560wfH((String) objOpt, 0, -1, 1.0f));
            }
        }
        if (TextUtils.isEmpty(str)) {
            r10.onFail(-1001, "videoElements is empty");
        } else {
            if (jLIZIZ > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                r10.onFail(-1001, "ouput video duration should be less than 5 min");
                return;
            }
            c1793530wfE.LIZ = C1783090wOO.LIZ(str);
            c1793530wfE.LIZIZ = C1783090wOO.LIZJ(str);
            C1793520wfD.LIZ.LIZ(new C1793540wfF(c1793530wfE), new InterfaceC1793510wfC() { // from class: X.0wfB
                @Override // X.InterfaceC1793510wfC
                public final void onProgress(float f) {
                    InterfaceC1793510wfC interfaceC1793510wfC = r10;
                    if (interfaceC1793510wfC != null) {
                        interfaceC1793510wfC.onProgress(f);
                    }
                }

                @Override // X.InterfaceC1793510wfC
                public final void onFail(int i2, String str2) {
                    InterfaceC1793510wfC interfaceC1793510wfC = r10;
                    if (interfaceC1793510wfC != null) {
                        interfaceC1793510wfC.onFail(i2, str2);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mergevideo fail cost: ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    BdpLogger.i("MediaEditUtil", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1793510wfC
                public final void onSuccess(String str2, long j) {
                    InterfaceC1793510wfC interfaceC1793510wfC = r10;
                    if (interfaceC1793510wfC != null) {
                        interfaceC1793510wfC.onSuccess(str2, jLIZIZ);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mergevideo succeed cost: ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    BdpLogger.i("MediaEditUtil", StringBuilderCache.release(sb));
                }
            });
        }
    }

    public final void createCallback(ApiInvokeInfo apiInvokeInfo, String str, String str2, JSONObject jSONObject) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(jSONObject);
        sandboxJsonObject.put("state", str);
        sandboxJsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "mergeVideoStateChange", new BdpCpApiInvokeParam(sandboxJsonObject)).build());
    }
}
