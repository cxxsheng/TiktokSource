package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123330fEG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge2_Creator_openIncentiveShareDialog {
    public static IDLXBridgeMethod create() {
        return new AbstractC1123330fEG() { // from class: X.0fEI
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                PitayaTaskInfo pitayaTaskInfo;
                Integer numValueOf;
                InterfaceC1123340fEH params = (InterfaceC1123340fEH) xBaseParamModel;
                String str = "OpenIncentiveShareDialog";
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    if (params.getTaskToken() != null) {
                        IMLog.i("open Dialog with taskToken");
                        pitayaTaskInfo = new PitayaTaskInfo();
                        pitayaTaskInfo.setTaskId(params.getTaskId());
                        pitayaTaskInfo.setTaskToken(params.getTaskToken());
                        pitayaTaskInfo.setTaskGroupId(params.getTaskGroupId());
                    } else {
                        IMLog.i("open Dialog without taskToken");
                        pitayaTaskInfo = null;
                    }
                    Number height = params.getHeight();
                    if (height != null) {
                        numValueOf = Integer.valueOf(height.intValue());
                    } else {
                        numValueOf = null;
                    }
                    if (Intrinsics.areEqual(params.getDirectOpenRadarGroup(), Boolean.TRUE)) {
                        C1855070yGU.LIZIZ.LJ().LJ(pitayaTaskInfo, params.getInviteEnterFrom());
                    } else {
                        C1855070yGU.LIZIZ.LJFF().LJIILJJIL(params.isPrivate(), numValueOf, params.getInviteEnterFrom(), params.getEnterFromFirst(), params.getEnterFromSecond(), pitayaTaskInfo, params.getPitayaCellTailString());
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openIncentiveShareDialog success, isPrivate=");
                    sb.append(params.isPrivate());
                    sb.append(" initHeight = ");
                    sb.append(numValueOf);
                    C779860Ubl.LIZJ("OpenIncentiveShareDialog", StringBuilderCache.release(sb));
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1123310fEE.class));
                    ((InterfaceC1123310fEE) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.ope158", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("openIncentiveShareDialog fail, error = ");
                    sb2.append(e);
                    C779860Ubl.LIZIZ("OpenIncentiveShareDialog", StringBuilderCache.release(sb2));
                    String message = e.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, str, null, 4, null);
                }
            }
        };
    }
}
