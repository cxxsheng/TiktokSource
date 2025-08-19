package com.bytedance.xbridge.cn.gen;

import Y.AConsumerS126S0100000_39;
import android.text.TextUtils;
import com.bytedance.android.blender.base.core.hybrid.bridge.EcomShowInfoUploadApi;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import defpackage.i;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class xbridge3_Creator_ec_CPSTrackX {
    public static IDLXBridgeMethod create() {
        return new i() { // from class: X.12fO
            public final EcomShowInfoUploadApi c = (EcomShowInfoUploadApi) ECNetworkService.INSTANCE.create("https://report.snssdk.com/", EcomShowInfoUploadApi.class);
            public final String d = "ec.CPSTrackX";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0KEE params = (C0KEE) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String cpsTrack = params.getCpsTrack();
                if (TextUtils.isEmpty(cpsTrack)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "cps track empty", null, 4, null);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("cps_track", cpsTrack);
                String roomID = params.getRoomID();
                String str = "";
                if (roomID == null) {
                    roomID = "";
                }
                if (!TextUtils.isEmpty(roomID)) {
                    linkedHashMap.put("room_id", roomID);
                }
                String productID = params.getProductID();
                if (!TextUtils.isEmpty(productID)) {
                    if (productID != null) {
                        str = productID;
                    }
                    linkedHashMap.put("product_id", str);
                }
                linkedHashMap.put("source", ProfileManager.VERSION);
                linkedHashMap.put("client_ts", String.valueOf(System.currentTimeMillis()));
                linkedHashMap.put("sdk_version", "25.7.0.1");
                this.c.requestWithParams(linkedHashMap, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(callback, (CompletionBlock<Object>) 0), 0));
            }
        };
    }
}
