package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C528800Khn;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$copy2MediaStore$2", f = "EcAssetDownloadComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcAssetDownloadComponent$copy2MediaStore$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C528800Khn $itemMedia;
    public int label;
    public final /* synthetic */ EcAssetDownloadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAssetDownloadComponent$copy2MediaStore$2(C528800Khn c528800Khn, EcAssetDownloadComponent ecAssetDownloadComponent, Continuation<? super EcAssetDownloadComponent$copy2MediaStore$2> continuation) {
        super(2, continuation);
        this.$itemMedia = c528800Khn;
        this.this$0 = ecAssetDownloadComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcAssetDownloadComponent$copy2MediaStore$2(this.$itemMedia, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$copy2MediaStore$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
