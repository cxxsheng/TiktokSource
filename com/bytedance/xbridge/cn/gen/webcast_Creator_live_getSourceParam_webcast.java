package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import X.C0Q0D;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetSourceParamResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class webcast_Creator_live_getSourceParam_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        return JSB2ConvertUtilsKt.getStatefulMethodV2(new C0Q0D<JsonObject, LiveGetSourceParamResultModel>() { // from class: X.0PEx
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [X.0PEw] */
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(Object params, CallContext context) {
                String string;
                InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epVl1;
                PreviewSourceParam value;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                LiveGetSourceParamResultModel liveGetSourceParamResultModel = new LiveGetSourceParamResultModel();
                ?? r5 = new Object() { // from class: X.0PEw

                    @SerializedName("sourceParamStr")
                    public String LIZ;

                    public final void LIZ(String str) {
                        this.LIZ = str;
                    }
                };
                try {
                    PreviewDataContext.c.getClass();
                    StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                    if (startLiveViewModel == null || (interfaceC1702406epVl1 = startLiveViewModel.Vl1()) == null || (value = interfaceC1702406epVl1.getValue()) == null || (string = value.toString()) == null) {
                        string = "";
                    }
                    JSONObject jSONObject = SchemaInfo.LJIILL;
                    r5.LIZ(C1469740oEz.LIZJ(new JSONObject(string)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.js.LiveGetSourceParamMethod", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invoke error: ");
                    sb.append(e.getMessage());
                    ALogger.e("LiveGetSourceParamMethod", StringBuilderCache.release(sb));
                    liveGetSourceParamResultModel.LIZ(LiveGetSourceParamResultModel.Code.Failed);
                }
                liveGetSourceParamResultModel.LIZIZ(r5);
                finishWithResult(liveGetSourceParamResultModel);
            }
        }, "live.getSourceParam", contextProviderFactory);
    }
}
