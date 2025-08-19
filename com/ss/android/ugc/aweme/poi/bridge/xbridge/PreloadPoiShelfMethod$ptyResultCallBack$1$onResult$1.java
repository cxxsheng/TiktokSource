package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import com.bytedance.pitaya.api.bean.PTYTaskData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.PreloadPoiShelfMethod$ptyResultCallBack$1$onResult$1", f = "PreloadPoiShelfMethod.kt", i = {0, 0}, l = {104}, m = "invokeSuspend", n = {"poiShelfPitayaResult", "preloadInfo"}, s = {"L$0", "L$3"})
/* loaded from: classes36.dex */
public final class PreloadPoiShelfMethod$ptyResultCallBack$1$onResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PTYTaskData $outputDataPTY;
    public final /* synthetic */ PitayaPoiShelfViewModel $pitayaVM;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ PreloadPoiShelfMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadPoiShelfMethod$ptyResultCallBack$1$onResult$1(PTYTaskData pTYTaskData, PitayaPoiShelfViewModel pitayaPoiShelfViewModel, PreloadPoiShelfMethod preloadPoiShelfMethod, Continuation<? super PreloadPoiShelfMethod$ptyResultCallBack$1$onResult$1> continuation) {
        super(2, continuation);
        this.$outputDataPTY = pTYTaskData;
        this.$pitayaVM = pitayaPoiShelfViewModel;
        this.this$0 = preloadPoiShelfMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreloadPoiShelfMethod$ptyResultCallBack$1$onResult$1(this.$outputDataPTY, this.$pitayaVM, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01c8 -> B:67:0x01b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x01ee -> B:6:0x001e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0202 -> B:6:0x001e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.PreloadPoiShelfMethod$ptyResultCallBack$1$onResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
