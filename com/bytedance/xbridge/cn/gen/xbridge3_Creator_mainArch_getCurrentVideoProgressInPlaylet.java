package com.bytedance.xbridge.cn.gen;

import X.AbstractC558901zs;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge3_Creator_mainArch_getCurrentVideoProgressInPlaylet {
    public static IDLXBridgeMethod create() {
        return new AbstractC558901zs() { // from class: X.0fC9
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                String simpleName;
                FragmentActivity fragmentActivity;
                String string;
                Aweme aweme;
                Bundle extras;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null) {
                    simpleName = ownerActivity.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                if (Intrinsics.areEqual(simpleName, "PlayletVideoPlayActivity")) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC559001zt.class));
                    InterfaceC559001zt interfaceC559001zt = (InterfaceC559001zt) xBaseModelCreateXModel;
                    Activity ownerActivity2 = bridgeContext.getOwnerActivity();
                    if ((ownerActivity2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity2) != null) {
                        Intent intent = fragmentActivity.getIntent();
                        String str = "";
                        if (intent != null && (extras = intent.getExtras()) != null) {
                            string = extras.getString("previous_page", "");
                        } else {
                            string = null;
                        }
                        boolean zEquals = TextUtils.equals(string, "playlet_detail");
                        C857520Xdj.LIZ.getClass();
                        SeriesViewModel seriesViewModel = (SeriesViewModel) C857520Xdj.LJ(fragmentActivity, null, zEquals).get(SeriesViewModel.class);
                        if (seriesViewModel != null) {
                            aweme = seriesViewModel.E;
                        } else {
                            aweme = null;
                        }
                        long currentPosition = -1;
                        if (aweme != null && !C1692520u2J.LIZIZ.LJFF(aweme)) {
                            currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                        }
                        String strValueOf = String.valueOf(currentPosition);
                        if (strValueOf != null) {
                            str = strValueOf;
                        }
                        interfaceC559001zt.setResult(str);
                    } else {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "call in error activity is null", null, 4, null);
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call in error activity: ");
                sb.append(bridgeContext.getOwnerActivity());
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, StringBuilderCache.release(sb), null, 4, null);
            }
        };
    }
}
