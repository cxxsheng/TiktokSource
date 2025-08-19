package com.bytedance.xbridge.cn.gen;

import X.AbstractC517110K9q;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_onIncentiveRelationBreak {
    public static final xbridge3_Creator_onIncentiveRelationBreak INSTANCE = new xbridge3_Creator_onIncentiveRelationBreak();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC517110K9q() { // from class: X.0K9u
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object objCreateFailure;
                InterfaceC517130K9s params = (InterfaceC517130K9s) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    objCreateFailure = new JSONObject(params.getResult()).optString("chat_relation");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.oni", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str = (String) objCreateFailure;
                if (str == null) {
                    str = "";
                }
                ChatRelation chatRelation = (ChatRelation) GsonUtil.LJII(ChatRelation.class, str);
                if (chatRelation == null) {
                    IMModuleTag iMModuleTag = IMModuleTag.MANGO_INCENTIVE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OnIncentiveRelationBreakMethod relation fail: ");
                    sb.append(params.getResult());
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                    return;
                }
                InterfaceC517120K9r interfaceC517120K9r = (InterfaceC517120K9r) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC517120K9r.class);
                C1855070yGU.LIZIZ.LJIIIIZZ().LJJ(Long.parseLong(params.getConvShortID()), chatRelation);
                interfaceC517120K9r.setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC517120K9r, null, 2, null);
            }
        };
    }
}
