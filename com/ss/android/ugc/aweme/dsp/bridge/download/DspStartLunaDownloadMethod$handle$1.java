package com.ss.android.ugc.aweme.dsp.bridge.download;

import X.C12P2;
import X.C12PZ;
import X.InterfaceC19791912Pa;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.dsp.bridge.download.DspStartLunaDownloadMethod$handle$1", f = "DspStartLunaDownloadMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes35.dex */
public final class DspStartLunaDownloadMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<InterfaceC19791912Pa> $callback;
    public final /* synthetic */ LunaApkInfo $finalInfo;
    public final /* synthetic */ C12PZ $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DspStartLunaDownloadMethod$handle$1(C12PZ c12pz, CompletionBlock<InterfaceC19791912Pa> completionBlock, LunaApkInfo lunaApkInfo, Continuation<? super DspStartLunaDownloadMethod$handle$1> continuation) {
        super(2, continuation);
        this.$params = c12pz;
        this.$callback = completionBlock;
        this.$finalInfo = lunaApkInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DspStartLunaDownloadMethod$handle$1(this.$params, this.$callback, this.$finalInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String strValueOf;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = C12P2.LIZ;
            if (C12P2.LIZJ(this.$params.getMonitorScene(), this.$params.getOpenUrl(), this.$params.getUseFakeProgress(), this.$params.getLogExtra(), null, 48)) {
                CompletionBlock<InterfaceC19791912Pa> completionBlock = this.$callback;
                XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC19791912Pa.class);
                LunaApkInfo lunaApkInfo = this.$finalInfo;
                InterfaceC19791912Pa interfaceC19791912Pa = (InterfaceC19791912Pa) xBaseModelCreateModel;
                DownloadInfo downloadInfoLIZLLL = C12P2.LIZLLL();
                if (downloadInfoLIZLLL == null || (strValueOf = Boxing.boxInt(downloadInfoLIZLLL.getId()).toString()) == null) {
                    LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                    Downloader downloader = Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext());
                    if (lunaApkInfo == null || (str = lunaApkInfo.b) == null) {
                        str = "";
                    }
                    strValueOf = String.valueOf(downloader.getDownloadId(str, C12P2.LIZ));
                }
                interfaceC19791912Pa.setId(strValueOf);
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            } else {
                CompletionBlock.DefaultImpls.onFailure$default(this.$callback, -4, "invalid params", null, 4, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
