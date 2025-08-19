package com.bytedance.xbridge.cn.gen;

import X.AbstractC507901re;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.feedback.settings.FeedbackHprofExpr;
import com.ss.android.ugc.aweme.feedback.settings.IMFeedbackEnterExpr;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.services.HomeLaunchServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_im_enterCsIm {
    public static IDLXBridgeMethod create() {
        return new AbstractC507901re() { // from class: X.01sP
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final InterfaceC512401sN params = (InterfaceC512401sN) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (((Boolean) IMFeedbackEnterExpr.LIZ.getValue()).booleanValue() && C1261570ipE.LIZIZ()) {
                    LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.01sO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            boolean z;
                            try {
                                JSONObject jSONObject = new JSONObject();
                                String intelligentTaskId = params.getIntelligentTaskId();
                                String str = "";
                                if (intelligentTaskId == null) {
                                    intelligentTaskId = "";
                                }
                                jSONObject.put("intelligent_task_id", intelligentTaskId);
                                String taskId = params.getTaskId();
                                if (taskId == null) {
                                    taskId = "";
                                }
                                jSONObject.put("task_id", taskId);
                                Number sessionId = params.getSessionId();
                                if (sessionId == null) {
                                    sessionId = 0;
                                }
                                jSONObject.put("session_id", sessionId);
                                String channel = params.getChannel();
                                if (channel == null) {
                                    channel = "";
                                }
                                jSONObject.put("channel", channel);
                                String entrance = params.getEntrance();
                                if (entrance == null) {
                                    entrance = "";
                                }
                                jSONObject.put("entrance", entrance);
                                String bizType = params.getBizType();
                                if (bizType == null) {
                                    bizType = "";
                                }
                                jSONObject.put("biz_type", bizType);
                                String subBizType = params.getSubBizType();
                                if (subBizType != null) {
                                    str = subBizType;
                                }
                                jSONObject.put("sub_biz_type", str);
                                jSONObject.put("feedback_channel", "enter_im");
                                C1261570ipE.LIZLLL(C1282220jMX.LJJJJLI, System.currentTimeMillis(), jSONObject, null);
                                C1258750ikg.h.LJIILLIIL();
                                Lazy lazy = FeedbackHprofExpr.LIZ;
                                if (((Number) lazy.getValue()).floatValue() <= 0.0f) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    HomeLaunchServiceImpl.createHomeLaunchServicebyMonsterPlugin(false).dumpAndUploadHprof("feedback", 2, ((Number) lazy.getValue()).floatValue());
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505301rE() { // from class: X.01Z2
                                    @Override // X.InterfaceC505301rE
                                    public final void setCode(Number number) {
                                    }

                                    @Override // X.InterfaceC505301rE
                                    public final Number getCode() {
                                        return 1;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final JSONObject toJSON() throws JSONException {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (Object) 1);
                                        return jSONObject2;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final Map<String, Object> convert() {
                                        int i = 1;
                                        if (1 == null) {
                                            i = 0;
                                        }
                                        return MapsKt__MapsJVMKt.mapOf(new Pair("code", i));
                                    }
                                }, null, 2, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee2.mon.IMFeedbackMonitor$handle$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
        };
    }
}
