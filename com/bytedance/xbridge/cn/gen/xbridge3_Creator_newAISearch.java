package com.bytedance.xbridge.cn.gen;

import X.C0KIH;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_newAISearch {
    public static IDLXBridgeMethod create() {
        return new C0KIH() { // from class: X.0KIL
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                NextLiveData<Unit> nextLiveData;
                C0KIK params = (C0KIK) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!C0KOO.LIZ()) {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                        C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(fragmentActivity);
                        C1205480hMl c1205480hMlLIZ = C0KIN.LIZ(fragmentActivity);
                        if (c1201570hGSLIZ == null) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "aiViewModel is null", null, 4, null);
                            return;
                        }
                        String query = params.getQuery();
                        if (query.length() == 0) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "query is empty", null, 4, null);
                            return;
                        }
                        try {
                            C519620KJh.LIZ(fragmentActivity);
                            if (c1205480hMlLIZ != null && (nextLiveData = c1205480hMlLIZ.d) != null) {
                                nextLiveData.setValue(Unit.INSTANCE);
                            }
                            c1201570hGSLIZ.Yk1(new C1197360h9f(query, params.getSource(), null, params.getClientServerExtra(), null, null, null, null, false, null, false, null, 4084), false, true);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KII.class)), null, 2, null);
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.j.xb.id.new78", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            Ensure.ensureNotReachHere(th);
                            String message = th.getMessage();
                            if (message == null) {
                                message = "send query failed";
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                            return;
                        }
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
                }
            }
        };
    }
}
