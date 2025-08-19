package com.bytedance.xbridge.cn.gen;

import O.O;
import X.C0KBQ;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.helper.immersive.delegate.SearchAdImmersiveDelegate;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class xbridge3_Creator_transToBottom {
    public static IDLXBridgeMethod create() {
        return new C0KBQ() { // from class: X.0YQF
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                C0YYN c0yyn;
                SearchAdImmersiveDelegate searchAdImmersiveDelegate;
                C0KBR params = (C0KBR) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) ownerActivity;
                } else {
                    fragmentActivity = null;
                }
                SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(fragmentActivity);
                if (searchImmersiveHelperLIZ != null && (c0yyn = searchImmersiveHelperLIZ.f10360m) != null && (searchAdImmersiveDelegate = (SearchAdImmersiveDelegate) c0yyn.LIZ()) != null) {
                    String eventData = params.getData();
                    Intrinsics.checkNotNullParameter(eventData, "eventData");
                    C550610Lbs c550610Lbs = searchAdImmersiveDelegate.LJ;
                    if (c550610Lbs != null) {
                        Log.e("gxj", O.C("tansToBottom ", eventData, " then emit listenToTop "));
                        IKitViewService iKitViewService = c550610Lbs.b;
                        if (iKitViewService != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("data", eventData);
                                iKitViewService.sendEvent("listenToTop", jSONObject);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.h.imm4.v.sea240", "sen6eteg", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                }
            }
        };
    }
}
