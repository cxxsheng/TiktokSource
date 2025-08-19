package com.bytedance.xbridge.cn.gen;

import X.C0KDP;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.io.File;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_removeInternalFile {
    public static IDLXBridgeMethod create() {
        return new C0KDP() { // from class: X.0KDO
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String absolutePath;
                C0KDQ params = (C0KDQ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String absolutePath2 = params.getAbsolutePath();
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -10, "context is invalid", null, 4, null);
                    return;
                }
                if (absolutePath2.length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "absolutePath can not be empty", null, 4, null);
                    return;
                }
                String[] strArr = new String[2];
                String absolutePath3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(ownerActivity).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath3, "context.cacheDir.absolutePath");
                strArr[0] = absolutePath3;
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(ownerActivity);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) == null) {
                    absolutePath = "INVALID_PATH";
                }
                strArr[1] = absolutePath;
                Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) strArr).iterator();
                boolean z = false;
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.startsWith$default(absolutePath2, (String) it.next(), false, 2, null)) {
                        z = true;
                    }
                }
                if (!z) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 14, "non internal file is not support", null, 4, null);
                    return;
                }
                File file = new File(absolutePath2);
                if (!file.exists()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 11, "file not exist", null, 4, null);
                    return;
                }
                if (file.isDirectory()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 12, "directory is not support", null, 4, null);
                } else if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 13, "delete file fail", null, 4, null);
                } else {
                    callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KDR.class)), "success");
                }
            }
        };
    }
}
