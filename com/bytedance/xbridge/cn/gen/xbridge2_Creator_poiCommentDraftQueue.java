package com.bytedance.xbridge.cn.gen;

import X.C0KN3;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_poiCommentDraftQueue {
    public static IDLXBridgeMethod create() {
        return new C0KN3() { // from class: X.0KN4
            public static void LIZJ(int i, String str, boolean z) {
                C1002310c54.LIZJ("poi_comment_draft_queue_action", MapsKt__MapsKt.mapOf(TuplesKt.to("update_status", C427220GiL.LIZ(z)), TuplesKt.to("action_type", str), TuplesKt.to("queue_length", String.valueOf(i))));
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Object objCreateFailure;
                int length;
                C0KN2 params = (C0KN2) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strLIZ = C0KPX.LIZ(getContextProviderFactory());
                if (strLIZ == null) {
                    strLIZ = "";
                }
                C520400KMh.LJI(strLIZ, params, null, null, null, 28);
                try {
                    Keva repo = Keva.getRepo("poi_repo");
                    String action = params.getAction();
                    if (!Intrinsics.areEqual(action, "save")) {
                        if (Intrinsics.areEqual(action, FetchV3Method.METHOD_GET)) {
                            String string = repo.getString("poi_draft_queue", "");
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KN5.class);
                            ((C0KN5) xBaseModelCreateXModel).setPoiDrafts(string);
                            C0KN5 c0kn5 = (C0KN5) xBaseModelCreateXModel;
                            if (string != null) {
                                length = string.length();
                            } else {
                                length = 0;
                            }
                            C520400KMh.LJI(strLIZ, params, c0kn5, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("length", String.valueOf(length))), 8);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, c0kn5, null, 2, null);
                        } else {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "action is invalid", null, 4, null);
                            C520400KMh.LJI(strLIZ, params, null, "action is invalid", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("length", "0")), 4);
                            length = 0;
                        }
                    } else {
                        repo.storeString("poi_draft_queue", params.getPoiDrafts());
                        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KN5.class);
                        ((C0KN5) xBaseModelCreateXModel2).setPoiDrafts("");
                        C0KN5 c0kn52 = (C0KN5) xBaseModelCreateXModel2;
                        String poiDrafts = params.getPoiDrafts();
                        if (poiDrafts != null) {
                            length = poiDrafts.length();
                        } else {
                            length = 0;
                        }
                        C520400KMh.LJI(strLIZ, params, c0kn52, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("length", String.valueOf(length))), 8);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, c0kn52, null, 2, null);
                    }
                    objCreateFailure = Integer.valueOf(length);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.xpo8", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    LIZJ(0, params.getAction(), false);
                }
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    LIZJ(((Number) objCreateFailure).intValue(), params.getAction(), true);
                }
            }
        };
    }
}
