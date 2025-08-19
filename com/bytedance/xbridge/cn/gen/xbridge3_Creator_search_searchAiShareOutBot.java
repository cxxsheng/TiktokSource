package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.SearchAiShareService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import defpackage.k1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS121S1000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_searchAiShareOutBot {
    public static IDLXBridgeMethod create() {
        return new k1() { // from class: X.0hUH
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                ViewGroup viewGroup;
                InterfaceC1202680hIF interfaceC1202680hIFYk1;
                String str;
                String str2;
                InterfaceC1210150hUI params = (InterfaceC1210150hUI) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    String searchId = params.getSearchId();
                    String scene = params.getScene();
                    Map<String, Object> logExtra = params.getLogExtra();
                    if (logExtra == null) {
                        logExtra = new LinkedHashMap<>();
                    }
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                        Window window = fragmentActivity.getWindow();
                        if (window != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                            ALambdaS121S1000000_26 aLambdaS121S1000000_26 = new ALambdaS121S1000000_26(searchId, 0);
                            SearchAiViewModel searchAiViewModelLIZ = C517580KBl.LIZ(fragmentActivity);
                            if (searchAiViewModelLIZ != null) {
                                interfaceC1202680hIFYk1 = searchAiViewModelLIZ.Yk1();
                            } else {
                                interfaceC1202680hIFYk1 = null;
                            }
                            Object obj = logExtra.get("enter_from");
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            Object obj2 = logExtra.get("enter_from_second");
                            if (obj2 instanceof String) {
                                str2 = (String) obj2;
                            } else {
                                str2 = null;
                            }
                            SearchAiShareService.Companion.LIZJ(fragmentActivity, viewGroup, aLambdaS121S1000000_26, interfaceC1202680hIFYk1, new C1210220hUP(str, str2, (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, scene)), (Map<String, ? extends Object>) logExtra, PageFinder.via(fragmentActivity)));
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1210160hUJ.class)), null, 2, null);
                            return;
                        }
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.br.id.SearchAiShareOutBotMethodIDL", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CachalotALog.LIZJ("XSearchPredictSearchMethod", "", e);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "exception occur";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
