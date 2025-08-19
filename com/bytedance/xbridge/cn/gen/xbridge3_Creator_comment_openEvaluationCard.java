package com.bytedance.xbridge.cn.gen;

import X.AbstractC1062540deD;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.evaluationcard.JsbEvaluationInputControllerBravo;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.experiment.CommentEvaluationKeyboardExperiment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class xbridge3_Creator_comment_openEvaluationCard {
    public static IDLXBridgeMethod create() {
        return new AbstractC1062540deD() { // from class: X.0deB
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC1062530deC params = (InterfaceC1062530deC) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    JsbEvaluationInputControllerBravo jsbEvaluationInputControllerBravo = new JsbEvaluationInputControllerBravo(new C503060JhN(fragmentActivity, params, callback));
                    Map<String, ? extends Object> configInfo = jsbEvaluationInputControllerBravo.LIZ.LIZIZ.getConfigInfo();
                    jsbEvaluationInputControllerBravo.LIZ.LIZIZ.getOpenType();
                    Map<String, ? extends Object> data = jsbEvaluationInputControllerBravo.LIZ.LIZIZ.getData();
                    CommentService.LIZ.getClass();
                    BravoInputConfig bravoInputConfigLLIIZ = CommentServiceImpl.LLLL().LLIIZ(configInfo, data);
                    if (bravoInputConfigLLIIZ != null) {
                        BravoConfig bravoConfig = new BravoConfig("0", "0", "hunter", null, null, null, null, 120);
                        if (CommentEvaluationKeyboardExperiment.LIZ()) {
                            ((InterfaceC1051330dM8) jsbEvaluationInputControllerBravo.LIZIZ.getValue()).LIZJ(bravoConfig, bravoInputConfigLLIIZ, jsbEvaluationInputControllerBravo.LIZ.LIZ);
                        }
                    }
                }
            }
        };
    }
}
