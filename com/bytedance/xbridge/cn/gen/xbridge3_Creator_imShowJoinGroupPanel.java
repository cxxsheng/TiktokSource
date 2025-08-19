package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.b0;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes31.dex */
public class xbridge3_Creator_imShowJoinGroupPanel {
    public static IDLXBridgeMethod create() {
        return new b0() { // from class: X.0xnP
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC1496780owb params = (InterfaceC1496780owb) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    try {
                        String conversationId = params.getConversationId();
                        String secUid = params.getSecUid();
                        String source = params.getSource();
                        Boolean closeWhenJoinFail = params.getCloseWhenJoinFail();
                        Boolean bool = Boolean.TRUE;
                        boolean zAreEqual = Intrinsics.areEqual(closeWhenJoinFail, bool);
                        boolean zEquals$default = StringsKt__StringsJVMKt.equals$default(params.getNeedTransferToGroup(), ProfileManager.VERSION, false, 2, null);
                        boolean zAreEqual2 = Intrinsics.areEqual(params.getDontShowToast(), bool);
                        String customizedButtonTitle = params.getCustomizedButtonTitle();
                        Map<String, ? extends Object> extraMobs = params.getExtraMobs();
                        C1837060xnR c1837060xnR = new C1837060xnR();
                        C1837050xnQ c1837050xnQ = c1837060xnR.LIZ;
                        c1837050xnQ.LIZ = conversationId;
                        c1837050xnQ.LJJJJIZL = source;
                        c1837050xnQ.LJJIL = "jsb";
                        c1837060xnR.LIZ.LIZJ = 34;
                        c1837060xnR.LIZ(secUid);
                        C1837050xnQ c1837050xnQ2 = c1837060xnR.LIZ;
                        c1837050xnQ2.LJJI = 39;
                        c1837050xnQ2.LJJIJ = zAreEqual;
                        c1837050xnQ2.LJJIIZI = zEquals$default;
                        c1837050xnQ2.LJJIIZ = zAreEqual2;
                        c1837050xnQ2.LJJIJIL = true;
                        c1837050xnQ2.LJJIJIIJI = customizedButtonTitle;
                        c1837050xnQ2.LJJIJLIJ = extraMobs;
                        c1837060xnR.LIZ.LJJIJIIJIL = new ALambdaS862S0100000_31(callback, (CompletionBlock<InterfaceC1496760owZ>) 378);
                        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(callback, (CompletionBlock<InterfaceC1496760owZ>) 102);
                        C1837050xnQ c1837050xnQ3 = c1837060xnR.LIZ;
                        c1837050xnQ3.LJIJJLI = aLambdaS920S0100000_36;
                        C1838840xqJ.LIZIZ.join().LJII(fragmentActivity.getSupportFragmentManager(), c1837050xnQ3);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.br.ims39", "h", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog.LIZJ(e.toString());
                    }
                }
            }
        };
    }
}
