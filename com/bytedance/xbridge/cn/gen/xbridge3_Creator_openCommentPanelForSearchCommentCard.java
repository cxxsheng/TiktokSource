package com.bytedance.xbridge.cn.gen;

import X.AbstractC1193840h3z;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_openCommentPanelForSearchCommentCard {
    public static IDLXBridgeMethod create() {
        return new AbstractC1193840h3z() { // from class: X.0h3y
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object objFromJson;
                Fragment fragment;
                Integer numValueOf;
                DynamicCardContext dynamicCardContext;
                DynamicDocument dynamicDocument;
                C893390YuU c893390YuU;
                InterfaceC1193850h40 params = (InterfaceC1193850h40) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    objFromJson = GsonUtil.fromJson(GsonUtil.toJson(params.getCommentInfo()), (Class<Object>) Comment.class);
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.XOpenCommentPanelForSearchCommentCardMethod", "fmatmod", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    objFromJson = null;
                }
                Comment comment = (Comment) objFromJson;
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory != null && (dynamicCardContext = (DynamicCardContext) contextProviderFactory.provideInstance(DynamicCardContext.class)) != null && (dynamicDocument = dynamicCardContext.c) != null && (c893390YuU = dynamicDocument.c) != null) {
                    fragment = c893390YuU.LJIIIZ;
                } else {
                    fragment = null;
                }
                Map<String, Object> businessParams = params.getBusinessParams();
                Map<String, Object> logExtra = params.getLogExtra();
                if (fragment != null) {
                    numValueOf = Integer.valueOf(fragment.hashCode());
                } else {
                    numValueOf = null;
                }
                EventBusWrapper.post(new C1032060cr3(comment, businessParams, logExtra, numValueOf));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1193860h41.class)), null, 2, null);
            }
        };
    }
}
