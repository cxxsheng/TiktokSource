package com.bytedance.xbridge.cn.gen;

import X.AbstractC1194100h4P;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge3_Creator_insertPublishedTopicCommentCard {
    public static IDLXBridgeMethod create() {
        return new AbstractC1194100h4P() { // from class: X.0h4O
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object objFromJson;
                InterfaceC1194110h4Q params = (InterfaceC1194110h4Q) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String searchId = params.getSearchId();
                try {
                    objFromJson = GsonUtil.fromJson(GsonUtil.toJson(params.getCommentModel()), (Class<Object>) Comment.class);
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.XInsertPublishedTopicCommentCardMethod", "fmatmod", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    objFromJson = null;
                }
                EventBusWrapper.post(new C1071150ds6((Comment) objFromJson, searchId));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1194120h4R.class)), null, 2, null);
            }
        };
    }
}
