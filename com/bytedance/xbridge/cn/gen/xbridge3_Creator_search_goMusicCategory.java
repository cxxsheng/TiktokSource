package com.bytedance.xbridge.cn.gen;

import X.C0KGB;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_goMusicCategory {
    public static IDLXBridgeMethod create() {
        return new C0KGB() { // from class: X.0KGC
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "search.goMusicCategory";
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0KGE params = (C0KGE) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                Intrinsics.checkNotNull(validTopActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ((LiveData) C21420018lP.LIZ((FragmentActivity) validTopActivity).H.getValue()).setValue(new Pair(params.getCategory().getCategoryId(), params.getCategory().getName()));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KGA.class);
                ((C0KGA) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
