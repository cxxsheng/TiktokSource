package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc;

import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionRequestLogicComponent$preUploadOrigin$1", f = "VoiceConversionRequestLogicComponent.kt", i = {0, 1}, l = {BuildConfig.VERSION_CODE, 122, 125}, m = "invokeSuspend", n = {"extract", "config"}, s = {"L$0", "L$0"})
/* loaded from: classes54.dex */
public final class VoiceConversionRequestLogicComponent$preUploadOrigin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $beginTime;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ VoiceConversionRequestLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceConversionRequestLogicComponent$preUploadOrigin$1(VoiceConversionRequestLogicComponent voiceConversionRequestLogicComponent, long j, Continuation<? super VoiceConversionRequestLogicComponent$preUploadOrigin$1> continuation) {
        super(2, continuation);
        this.this$0 = voiceConversionRequestLogicComponent;
        this.$beginTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoiceConversionRequestLogicComponent$preUploadOrigin$1 voiceConversionRequestLogicComponent$preUploadOrigin$1 = new VoiceConversionRequestLogicComponent$preUploadOrigin$1(this.this$0, this.$beginTime, continuation);
        voiceConversionRequestLogicComponent$preUploadOrigin$1.L$0 = obj;
        return voiceConversionRequestLogicComponent$preUploadOrigin$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0083 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionRequestLogicComponent$preUploadOrigin$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
