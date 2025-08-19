package com.bytedance.xbridge.cn.gen;

import X.C1GRV;
import android.app.Activity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.component.gallery.SearchGalleryUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes48.dex */
public class xbridge3_Creator_search_gallery {
    public static IDLXBridgeMethod create() {
        return new C1GRV() { // from class: X.1GRT
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zBooleanValue;
                int iIntValue;
                boolean zBooleanValue2;
                C1GRU params = (C1GRU) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
                    return;
                }
                List<String> images = params.getImages();
                if (images.isEmpty()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "images is empty", null, 4, null);
                    return;
                }
                List<String> descriptionList = params.getDescriptionList();
                List<String> linkList = params.getLinkList();
                Boolean loop = params.getLoop();
                if (loop != null) {
                    zBooleanValue = loop.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                Number index = params.getIndex();
                if (index != null) {
                    iIntValue = index.intValue();
                } else {
                    iIntValue = 0;
                }
                Boolean showBackButton = params.getShowBackButton();
                if (showBackButton != null) {
                    zBooleanValue2 = showBackButton.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                SearchGalleryUtil.LIZ(ownerActivity, new C784450UjA(images, descriptionList, linkList, zBooleanValue, iIntValue, zBooleanValue2, params.getBtmId(), params.getBtmPageId(), params.getLogData(), params.getAndroidUseHighQuality(), params.getEnableShield(), 58880));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C1GRR.class)), null, 2, null);
            }
        };
    }
}
