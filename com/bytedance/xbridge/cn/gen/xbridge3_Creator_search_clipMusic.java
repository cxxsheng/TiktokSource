package com.bytedance.xbridge.cn.gen;

import X.AbstractC516740K8f;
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
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_clipMusic {
    public static IDLXBridgeMethod create() {
        return new AbstractC516740K8f() { // from class: X.0K8h
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "search.clipMusic";
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC516770K8i params = (InterfaceC516770K8i) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                Intrinsics.checkNotNull(validTopActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ((LiveData) C21420018lP.LIZ((FragmentActivity) validTopActivity).I.getValue()).setValue(new Pair(GsonUtil.fromJson(GsonUtil.toJson(params.getMusicInfo()), Music.class), params.getLogParams()));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC516730K8e.class);
                ((InterfaceC516730K8e) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
