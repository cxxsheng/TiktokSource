package com.bytedance.xbridge.cn.gen;

import X.AbstractC1200380hEX;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.lang.ref.SoftReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_sendAIImageQuery {
    public static IDLXBridgeMethod create() {
        return new AbstractC1200380hEX() { // from class: X.0hEW
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                NextLiveData<C1197360h9f> nextLiveData;
                String str;
                List<String> list;
                Integer num;
                Integer num2;
                String str2;
                List<String> list2;
                Integer num3;
                Integer num4;
                InterfaceC1200390hEY params = (InterfaceC1200390hEY) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    SoftReference softReference = null;
                    if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                        int i = 1;
                        if (C942103fU.LIZ) {
                            C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(fragmentActivity);
                            if (c1201570hGSLIZ != null) {
                                String searchKeyword = params.getSearchKeyword();
                                String source = params.getSource();
                                Type type = Type.Image;
                                UrlModel urlModel = new UrlModel();
                                Object obj = params.getImageUrl().get("uri");
                                if (obj instanceof String) {
                                    str2 = (String) obj;
                                } else {
                                    str2 = null;
                                }
                                urlModel.setUri(str2);
                                Object obj2 = params.getImageUrl().get("url_list");
                                if (obj2 instanceof List) {
                                    list2 = (List) obj2;
                                } else {
                                    list2 = null;
                                }
                                urlModel.setUrlList(list2);
                                Object obj3 = params.getImageUrl().get("width");
                                if ((obj3 instanceof Integer) && (num4 = (Integer) obj3) != null) {
                                    urlModel.setWidth(Integer.valueOf(num4.intValue()));
                                }
                                Object obj4 = params.getImageUrl().get("height");
                                if ((obj4 instanceof Integer) && (num3 = (Integer) obj4) != null) {
                                    urlModel.setHeight(Integer.valueOf(num3.intValue()));
                                }
                                c1201570hGSLIZ.Yk1(new C1197360h9f(searchKeyword, source, type, null, null, new C1200360hEV(softReference, urlModel, i), null, null, false, null, false, null, 4056), false, true);
                            }
                        } else {
                            SearchAiViewModel searchAiViewModel = (SearchAiViewModel) ViewModelProviders.of(fragmentActivity).get(SearchAiViewModel.class);
                            if (searchAiViewModel != null && (nextLiveData = searchAiViewModel.w) != null) {
                                String searchKeyword2 = params.getSearchKeyword();
                                String source2 = params.getSource();
                                Type type2 = Type.Image;
                                UrlModel urlModel2 = new UrlModel();
                                Object obj5 = params.getImageUrl().get("uri");
                                if (obj5 instanceof String) {
                                    str = (String) obj5;
                                } else {
                                    str = null;
                                }
                                urlModel2.setUri(str);
                                Object obj6 = params.getImageUrl().get("url_list");
                                if (obj6 instanceof List) {
                                    list = (List) obj6;
                                } else {
                                    list = null;
                                }
                                urlModel2.setUrlList(list);
                                Object obj7 = params.getImageUrl().get("width");
                                if ((obj7 instanceof Integer) && (num2 = (Integer) obj7) != null) {
                                    urlModel2.setWidth(Integer.valueOf(num2.intValue()));
                                }
                                Object obj8 = params.getImageUrl().get("height");
                                if ((obj8 instanceof Integer) && (num = (Integer) obj8) != null) {
                                    urlModel2.setHeight(Integer.valueOf(num.intValue()));
                                }
                                nextLiveData.setValue(new C1197360h9f(searchKeyword2, source2, type2, null, null, new C1200360hEV(softReference, urlModel2, i), null, null, false, null, false, null, 3800));
                            }
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1200400hEZ.class)), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.br.id.SendAIImageQueryMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CachalotALog.LIZJ("sendAIImageQuery", "", e);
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
