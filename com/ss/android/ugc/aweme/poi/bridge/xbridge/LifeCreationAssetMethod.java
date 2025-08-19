package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C0KL2;
import X.C0KL3;
import X.C0KL4;
import X.C0KL7;
import X.C0KL8;
import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS22S0600000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public final class LifeCreationAssetMethod extends C0KL3 implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public static C0KL4 LIZ() {
        C0KL4 c0kl4 = (C0KL4) XBridgeKTXKt.createXModel(C0KL4.class);
        c0kl4.setRespResource((C0KL8) XBridgeKTXKt.createXModel(C0KL8.class));
        return c0kl4;
    }

    public static boolean LIZIZ(C0KL2 c0kl2) {
        if (!Intrinsics.areEqual(c0kl2.getAssetType(), "image") && !Intrinsics.areEqual(c0kl2.getAssetType(), "all")) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(C0KL2 c0kl2) {
        boolean z;
        boolean z2;
        if (!Intrinsics.areEqual(c0kl2.getAssetType(), UGCMonitor.TYPE_VIDEO) && !Intrinsics.areEqual(c0kl2.getAssetType(), "all")) {
            z = false;
        } else {
            z = true;
        }
        if (c0kl2.getVideoConfig() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C0KL2 params = (C0KL2) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!LIZJ(params) && !LIZIZ(params)) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KL7.class));
            C0KL7 c0kl7 = (C0KL7) xBaseModelCreateXModel;
            c0kl7.setErrorCode(400);
            c0kl7.setErrorMsg("至少允许一种资源类型");
            CompletionBlock.DefaultImpls.onFailure$default(callback, 1, null, (XBaseResultModel) xBaseModelCreateXModel, 2, null);
            return;
        }
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (!(ownerActivity instanceof Context) || ownerActivity == null) {
            return;
        }
        Creation creation = CreationDslKt.creation(new ALambdaS485S0200000_12(params, this, 236));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(ownerActivity);
        asyncServiceAsyncSpi.execute(new ALambdaS22S0600000_12((Context) ownerActivity, (Context) this, (LifeCreationAssetMethod) bridgeContext, (IBDXBridgeContext) params, (C0KL2) callback, (CompletionBlock<C0KL7>) creation, (Creation) 6));
    }

    public static void LJFF(List list, String str, CompletionBlock completionBlock, String str2) {
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KL7.class);
        C0KL7 c0kl7 = (C0KL7) xBaseModelCreateXModel;
        c0kl7.setErrorCode(0);
        c0kl7.setErrorMsg("");
        c0kl7.setRespInstances(list);
        c0kl7.setSelectedTab(str);
        c0kl7.setAction(str2);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0226  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0086 -> B:16:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00db -> B:12:0x0055). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x015b -> B:49:0x01d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x017f -> B:41:0x01a7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult r19, android.content.Context r20, com.ss.android.ugc.aweme.services.IExternalService r21, X.C0KL2 r22, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.C0KL7> r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod.LIZLLL(com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult, android.content.Context, com.ss.android.ugc.aweme.services.IExternalService, X.0KL2, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x018d -> B:20:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x019c -> B:20:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01ca -> B:12:0x0053). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult r17, android.content.Context r18, com.ss.android.ugc.aweme.services.IExternalService r19, X.C0KL2 r20, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.C0KL7> r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod.LJ(com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult, android.content.Context, com.ss.android.ugc.aweme.services.IExternalService, X.0KL2, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
