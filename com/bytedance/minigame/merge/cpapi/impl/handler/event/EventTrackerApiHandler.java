package com.bytedance.minigame.merge.cpapi.impl.handler.event;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.event.EventTrackService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCheckFollowAwemeStateApiHandler;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "com.bytedance.minigame.merge.cpapi.impl.handler.analysis.ReportAnalyticsApiHandler")
/* loaded from: classes4.dex */
public final class EventTrackerApiHandler extends AbsCheckFollowAwemeStateApiHandler {
    public final String TAG;

    public static final class ParamParser {
        public JSONObject attributes;
        public String event;

        public final JSONObject getAttributes() {
            return this.attributes;
        }

        public final String getEvent() {
            return this.event;
        }

        public final void setAttributes(JSONObject jSONObject) {
            this.attributes = jSONObject;
        }

        public final void setEvent(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.event = str;
        }

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
            this.event = "";
            Object param = apiInvokeInfo.getParam("event", String.class);
            if (param instanceof String) {
                this.event = (String) param;
            }
            Object param2 = apiInvokeInfo.getParam("attributes", JSONObject.class);
            if (param2 instanceof JSONObject) {
                jSONObject = (JSONObject) param2;
            } else {
                jSONObject = null;
            }
            this.attributes = jSONObject;
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        handleApi(new ParamParser(apiInvokeInfo), apiInvokeInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventTrackerApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "EventTrackerApiHandler";
    }

    private final void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str = this.TAG;
        Object[] objArr = new Object[3];
        objArr[0] = "handleApi";
        objArr[1] = paramParser.getEvent();
        JSONObject attributes = paramParser.getAttributes();
        if (attributes != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(attributes);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        objArr[2] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        BdpLogger.i(str, objArr);
        ((EventTrackService) getContext().getService(EventTrackService.class)).reportEvent(paramParser.getEvent(), paramParser.getAttributes());
        callbackOk();
    }
}
