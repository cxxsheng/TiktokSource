package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import X.C0IZ5;
import X.C0IZ8;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportGameTimelineApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ReportGameTimelineApiHandler extends AbsReportGameTimelineApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportGameTimelineApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportGameTimelineApiHandler
    public void handleApi(AbsReportGameTimelineApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(paramParser.eventName);
        sb.append(": ");
        sb.append(paramParser.params);
        BdpLogger.i("GameTimelineApiHandler", "handleApi", StringBuilderCache.release(sb));
        String str = paramParser.eventName;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.eventName");
        doAct(str, paramParser.params);
        callbackOk();
    }

    private final void doAct(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        long jOptLong;
        int iOptInt;
        int iOptInt2;
        String strOptString;
        try {
            JSONObject jSONObjectOptJSONObject6 = null;
            if (StringsKt__StringsJVMKt.equals("GameLCP", str, true)) {
                C0IZ5 c0iz5 = new C0IZ5();
                long jOptLong2 = 0;
                if (jSONObject == null) {
                    jOptLong = 0;
                } else {
                    jOptLong = jSONObject.optLong("trigger_timeStamp", 0L);
                }
                c0iz5.LJ = jOptLong;
                if (jSONObject == null) {
                    iOptInt = 0;
                } else {
                    iOptInt = jSONObject.optInt("touch_count", 0);
                }
                c0iz5.LIZJ = iOptInt;
                if (jSONObject == null) {
                    iOptInt2 = 0;
                } else {
                    iOptInt2 = jSONObject.optInt("task_count", 0);
                }
                c0iz5.LIZLLL = iOptInt2;
                if (jSONObject != null) {
                    jOptLong2 = jSONObject.optLong("last_task_timeStamp", 0L);
                }
                c0iz5.LJFF = jOptLong2;
                String str2 = "";
                if (jSONObject != null && (strOptString = jSONObject.optString("trigger_scene", "")) != null) {
                    str2 = strOptString;
                }
                c0iz5.LIZIZ = str2;
                if (jSONObject != null) {
                    jSONObjectOptJSONObject6 = jSONObject.optJSONObject("exec_leisure_params");
                }
                c0iz5.LJI = jSONObjectOptJSONObject6;
                ((GameTimeline) getContext().getService(GameTimeline.class)).onFeInteractive(c0iz5);
                return;
            }
            if (StringsKt__StringsJVMKt.equals("GameFP", str, true)) {
                C0IZ8 c0iz8 = new C0IZ8();
                if (jSONObject == null) {
                    jSONObjectOptJSONObject = null;
                } else {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("fe_js_load");
                }
                c0iz8.LIZ = jSONObjectOptJSONObject;
                if (jSONObject == null) {
                    jSONObjectOptJSONObject2 = null;
                } else {
                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fe_api_invoke");
                }
                c0iz8.LIZIZ = jSONObjectOptJSONObject2;
                if (jSONObject == null) {
                    jSONObjectOptJSONObject3 = null;
                } else {
                    jSONObjectOptJSONObject3 = jSONObject.optJSONObject("fe_canvas_draw");
                }
                c0iz8.LIZJ = jSONObjectOptJSONObject3;
                if (jSONObject == null) {
                    jSONObjectOptJSONObject4 = null;
                } else {
                    jSONObjectOptJSONObject4 = jSONObject.optJSONObject("fe_first_image_load");
                }
                c0iz8.LIZLLL = jSONObjectOptJSONObject4;
                if (jSONObject == null) {
                    jSONObjectOptJSONObject5 = null;
                } else {
                    jSONObjectOptJSONObject5 = jSONObject.optJSONObject("fe_first_video_load");
                }
                c0iz8.LJ = jSONObjectOptJSONObject5;
                if (jSONObject != null) {
                    jSONObjectOptJSONObject6 = jSONObject.optJSONObject("fe_first_audio_load");
                }
                c0iz8.LJFF = jSONObjectOptJSONObject6;
                ((GameTimeline) getContext().getService(GameTimeline.class)).onFeFirstPaintData(c0iz8);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ana1.rep96", "doact1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GameTimelineApiHandler", "doAct fail: ", e);
        }
    }
}
