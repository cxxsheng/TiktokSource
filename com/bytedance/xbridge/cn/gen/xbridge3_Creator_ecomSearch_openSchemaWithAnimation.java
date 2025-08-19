package com.bytedance.xbridge.cn.gen;

import X.AbstractC1185440gqR;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.commercialize.utils.UriUtilKt;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class xbridge3_Creator_ecomSearch_openSchemaWithAnimation {
    public static IDLXBridgeMethod create() {
        return new AbstractC1185440gqR() { // from class: X.0gqQ
            public final Activity LIZ(Context context) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                if (context instanceof ContextWrapper) {
                    return LIZ(((ContextWrapper) context).getBaseContext());
                }
                return null;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                DynamicCardContext dynamicCardContext;
                AnnieXLynxView annieXLynxViewLIZLLL;
                Context context;
                String strCreateJumpSourceBtmToken;
                ISearchCommodityAdapter iSearchCommodityAdapter;
                InterfaceC889010YnQ interfaceC889010YnQ;
                InterfaceC1185450gqS params = (InterfaceC1185450gqS) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory != null) {
                    dynamicCardContext = (DynamicCardContext) contextProviderFactory.provideInstance(DynamicCardContext.class);
                    if (dynamicCardContext != null && (interfaceC889010YnQ = dynamicCardContext.o) != null) {
                        annieXLynxViewLIZLLL = interfaceC889010YnQ.LIZLLL();
                    }
                    context = dynamicCardContext.a;
                    Activity activityLIZ = LIZ(context);
                    if (annieXLynxViewLIZLLL == null && activityLIZ != null) {
                        Uri.Builder builderBuildUpon = Uri.parse(params.getSchema()).buildUpon();
                        int iGenerateViewId = View.generateViewId();
                        annieXLynxViewLIZLLL.setId(iGenerateViewId);
                        SceneContextHookUtil.setViewInvokePoint(annieXLynxViewLIZLLL, "com.ss.android.ugc.aweme.xbridge.idl_bridges.EcomSearchOpenSchemaWithAnimationMethod.handle()");
                        builderBuildUpon.appendQueryParameter("share_element_view_id", String.valueOf(iGenerateViewId));
                        String btm = params.getBtm();
                        Map<String, ? extends Object> bcm = params.getBcm();
                        PageFinder pageFinderVia = PageFinder.via((View) annieXLynxViewLIZLLL);
                        BcmParams bcmParamsFromMap = BcmParams.Companion.fromMap(bcm);
                        if (btm != null && pageFinderVia != null) {
                            strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken(btm, pageFinderVia, bcmParamsFromMap);
                        } else {
                            strCreateJumpSourceBtmToken = null;
                        }
                        if (strCreateJumpSourceBtmToken != null && strCreateJumpSourceBtmToken.length() != 0) {
                            builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                        }
                        Uri element = builderBuildUpon.build();
                        String queryParameter = element.getQueryParameter("client_params");
                        if (StringExtKt.isNotNullOrEmpty(queryParameter) && !Intrinsics.areEqual(queryParameter, "null")) {
                            try {
                                element = UriUtilKt.LIZ(element, "client_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(queryParameter).put("scene_transition_data", new JSONObject().put("share_element_view_id", iGenerateViewId))));
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.id.EcomSearchOpenSchemaWithAnimationMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        ContextProviderFactory contextProviderFactory2 = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                        if (contextProviderFactory2 != null && (iSearchCommodityAdapter = (ISearchCommodityAdapter) contextProviderFactory2.provideInstance(ISearchCommodityAdapter.class)) != null) {
                            Intrinsics.checkNotNullExpressionValue(element, "element");
                            iSearchCommodityAdapter.LJJIIZ(element, annieXLynxViewLIZLLL);
                        }
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1185460gqT.class));
                        ((InterfaceC1185460gqT) xBaseModelCreateXModel).setSuccess(true);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1185460gqT.class));
                    ((InterfaceC1185460gqT) xBaseModelCreateXModel2).setSuccess(Boolean.FALSE);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                }
                dynamicCardContext = null;
                annieXLynxViewLIZLLL = null;
                if (dynamicCardContext != null) {
                    context = dynamicCardContext.a;
                } else {
                    context = null;
                }
                Activity activityLIZ2 = LIZ(context);
                if (annieXLynxViewLIZLLL == null) {
                }
                XBaseModel xBaseModelCreateXModel22 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1185460gqT.class));
                ((InterfaceC1185460gqT) xBaseModelCreateXModel22).setSuccess(Boolean.FALSE);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel22, null, 2, null);
            }
        };
    }
}
