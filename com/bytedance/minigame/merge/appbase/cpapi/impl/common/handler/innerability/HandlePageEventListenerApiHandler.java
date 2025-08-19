package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability;

import X.AbstractC2227721C0x;
import X.C2227711C0w;
import X.C2227731C0y;
import android.os.Bundle;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.BdpOpenSchemaTimelineManageService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS48S2200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class HandlePageEventListenerApiHandler extends AbstractC2227721C0x {
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlePageEventListenerApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "HandlePageEventListenerApiHandler";
    }

    public final JSONObject addInTimingData(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("timingData");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectOptJSONObject.put(next, jSONObject2.optLong(next));
            }
        }
        return jSONObjectOptJSONObject;
    }

    @Override // X.AbstractC2227721C0x
    public void handleApi(final C2227711C0w paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        String str = paramParser.LIZIZ;
        Boolean bool = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.isRegister");
        boolean zBooleanValue = bool.booleanValue();
        Boolean bool2 = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.inMainProcess");
        bdpAwemeService.handlePageEventListener(str, zBooleanValue, bool2.booleanValue(), new BdpAwemeService.JsEventCallback() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.HandlePageEventListenerApiHandler.handleApi.1
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public final void onReceiveJsEvent(String eventName, JSONObject params) throws JSONException {
                String str2 = HandlePageEventListenerApiHandler.this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("origin eventName=");
                sb.append(eventName);
                sb.append(" data=");
                sb.append(params);
                BdpLogger.i(str2, StringBuilderCache.release(sb));
                HandlePageEventListenerApiHandler handlePageEventListenerApiHandler = HandlePageEventListenerApiHandler.this;
                Intrinsics.checkNotNullExpressionValue(eventName, "eventName");
                Intrinsics.checkNotNullExpressionValue(params, "params");
                String str3 = paramParser.LJ;
                Intrinsics.checkNotNullExpressionValue(str3, "paramParser.from");
                handlePageEventListenerApiHandler.handleEvent(eventName, params, str3);
            }
        });
        callbackOk();
    }

    public final void sendEvent(String str, JSONObject jSONObject, String str2) throws JSONException {
        String str3 = str;
        BdpPool.postIOQuickly(new ALambdaS48S2200000_47(this, str3, jSONObject, str2, 1));
        if (Intrinsics.areEqual(str2, "tmg")) {
            JsRuntimeService jsRuntimeService = (JsRuntimeService) getContext().getService(JsRuntimeService.class);
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
            if (str3 == null) {
                str3 = "";
            }
            C2227731C0y c2227731C0y = new C2227731C0y();
            c2227731C0y.LIZ.put("data", jSONObject);
            jsRuntimeService.handleApiInvoke(companion.create(currentApiRuntime, str3, new BdpCpApiInvokeParam(c2227731C0y.LIZ)).build());
            return;
        }
        if (jSONObject.has("__client_forward__")) {
            return;
        }
        jSONObject.put("__client_forward__", true);
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).sendPageEvent(str3, jSONObject, false);
    }

    public final void handleEvent(final String str, final JSONObject jSONObject, final String str2) throws JSONException {
        if (Intrinsics.areEqual(str, "game_cashier_pay_result")) {
            final String uuid = jSONObject.optString("container_event_extra_id");
            if (uuid != null && uuid.length() != 0) {
                BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                if (!getContext().getAppInfo().isLandScape() ? !bdpAwemeService.isNoNeedBdpTransferActivity() : !(bdpAwemeService.getIsNoNeedOpenSchemaMiddleActivity() && bdpAwemeService.isNoNeedBdpTransferActivity())) {
                    ((AwemeMainIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeMainIpcProvider.class)).getMainProcessPayTimelineData(uuid, new IpcBaseCallback<Bundle>() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.HandlePageEventListenerApiHandler.handleEvent.1
                        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                        public void onResponse(int i, String str3, Bundle bundle) throws JSONException {
                            Set<String> setKeySet;
                            BdpOpenSchemaTimelineManageService bdpOpenSchemaTimelineManageService = (BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class);
                            String uuid2 = uuid;
                            Intrinsics.checkNotNullExpressionValue(uuid2, "uuid");
                            JSONObject timelineData = bdpOpenSchemaTimelineManageService.getTimelineData(uuid2);
                            String str4 = this.TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("uuid:");
                            sb.append(uuid);
                            sb.append(" child process timelineData:");
                            sb.append(timelineData);
                            BdpLogger.i(str4, StringBuilderCache.release(sb));
                            if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                                for (String str5 : setKeySet) {
                                    if (timelineData != null) {
                                        timelineData.put(str5, bundle.getLong(str5));
                                    }
                                }
                            }
                            jSONObject.put("timingData", this.addInTimingData(jSONObject, timelineData));
                            String str6 = this.TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handlePayEvent eventName=");
                            sb2.append(str);
                            sb2.append(" data=");
                            sb2.append(jSONObject);
                            BdpLogger.i(str6, StringBuilderCache.release(sb2));
                            this.sendEvent(str, jSONObject, str2);
                        }
                    });
                    return;
                }
                BdpOpenSchemaTimelineManageService bdpOpenSchemaTimelineManageService = (BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class);
                Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                JSONObject timelineData = bdpOpenSchemaTimelineManageService.getTimelineData(uuid);
                String str3 = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uuid:");
                sb.append(uuid);
                sb.append(" timelineData:");
                sb.append(timelineData);
                BdpLogger.i(str3, StringBuilderCache.release(sb));
                jSONObject.put("timingData", addInTimingData(jSONObject, timelineData));
                String str4 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handlePayEvent eventName=");
                sb2.append(str);
                sb2.append(" data=");
                sb2.append(jSONObject);
                BdpLogger.i(str4, StringBuilderCache.release(sb2));
                sendEvent(str, jSONObject, str2);
                return;
            }
            return;
        }
        sendEvent(str, jSONObject, str2);
    }
}
