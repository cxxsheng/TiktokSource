package com.bytedance.xbridge.cn.gen;

import O.O;
import X.AbstractC592240N4p;
import com.bytedance.android.ec.opt.session.ECPerfSessionManager;
import com.bytedance.android.ec.opt.session.model.StageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public class xbridge3_Creator_ec_writePerfSession {
    public static IDLXBridgeMethod create() {
        return new AbstractC592240N4p() { // from class: X.0N4h
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object objCreateFailure;
                String sessionId;
                String stage;
                InterfaceC592180N4j params = (InterfaceC592180N4j) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    sessionId = params.getSessionId();
                    stage = params.getStage();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ECPerfSessionWriteXMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!StringsKt__StringsKt.isBlank(sessionId) && !StringsKt__StringsKt.isBlank(stage)) {
                    String timestamp = params.getTimestamp();
                    if (timestamp == null) {
                        timestamp = "0";
                    }
                    String stageType = params.getStageType();
                    Map<String, Object> stageData = params.getStageData();
                    C592120N4d c592120N4d = new C592120N4d(stage, timestamp);
                    C592130N4e c592130N4e = StageType.Companion;
                    StageType stageTypeLIZ = C592130N4e.LIZ(stageType);
                    if (stageTypeLIZ == null) {
                        stageTypeLIZ = StageType.NORMAL;
                    }
                    Intrinsics.checkNotNullParameter(stageTypeLIZ, "<set-?>");
                    c592120N4d.LIZJ = stageTypeLIZ;
                    c592120N4d.LIZJ(stageData);
                    ECPerfSessionManager.LIZ.LIZLLL(sessionId, stage, c592120N4d);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC592210N4m.class)), null, 2, null);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        callback.onFailure(0, O.C("write session fail: ", thM1869exceptionOrNullimpl.getMessage()), (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC592210N4m.class)));
                        return;
                    }
                    return;
                }
                callback.onFailure(0, "invalid id or stage", (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC592210N4m.class)));
            }
        };
    }
}
