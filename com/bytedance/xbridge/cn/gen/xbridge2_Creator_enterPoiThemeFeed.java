package com.bytedance.xbridge.cn.gen;

import X.C0YW9;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.detail.model.SearchPOIModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class xbridge2_Creator_enterPoiThemeFeed {
    public static IDLXBridgeMethod create() {
        return new C0YW9() { // from class: X.0YW8
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Context context;
                String string;
                String string2;
                String string3;
                C0YWA params = (C0YWA) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                    if (contextProviderFactory != null && ((Context) contextProviderFactory.provideInstance(Context.class)) != null) {
                        SearchPOIModel searchPOIModel = new SearchPOIModel();
                        searchPOIModel.LJJ().LIZIZ = params.getKeyword();
                        searchPOIModel.LJJ().LIZ = params.getAlasrc();
                        searchPOIModel.LJJ().LIZJ = params.getGroup_id();
                        searchPOIModel.LJJ().LJ = 0L;
                        C562600LvD.LIZ = searchPOIModel;
                        Map<String, Object> log = params.getLog();
                        Bundle bundle = new Bundle();
                        bundle.putString("refer", "general_search");
                        bundle.putString("video_from", "from_search_poi");
                        bundle.putString("previous_page", "general_search");
                        bundle.putInt("page_type", 9);
                        bundle.putString("search_keyword", searchPOIModel.LJJ().LIZIZ);
                        if (log != null) {
                            Object objLIZ = C600602Ft.LIZ(log, "search_result_id");
                            if (objLIZ != null) {
                                string = objLIZ.toString();
                            } else {
                                string = null;
                            }
                            bundle.putString("search_result_id", string);
                            Object objLIZ2 = C600602Ft.LIZ(log, "list_item_id");
                            if (objLIZ2 != null) {
                                string2 = objLIZ2.toString();
                            } else {
                                string2 = null;
                            }
                            bundle.putString("list_item_id", string2);
                            Object objLIZ3 = C600602Ft.LIZ(log, "impr_id");
                            if (objLIZ3 != null) {
                                string3 = objLIZ3.toString();
                            } else {
                                string3 = null;
                            }
                            bundle.putString("impr_id", string3);
                        }
                        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                        if (contextProviderFactory2 != null) {
                            context = (Context) contextProviderFactory2.provideInstance(Context.class);
                        } else {
                            context = null;
                        }
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/detail");
                        smartRouteBuildRoute.withParam(bundle);
                        smartRouteBuildRoute.open();
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C0YWC.class), null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xen2", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "EnterPOIThemeFeedMethod");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
