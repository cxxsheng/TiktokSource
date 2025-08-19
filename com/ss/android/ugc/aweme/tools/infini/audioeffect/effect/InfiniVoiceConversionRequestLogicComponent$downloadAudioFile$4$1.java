package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1", f = "InfiniVoiceConversionRequestLogicComponent.kt", i = {0, 0}, l = {598}, m = "invokeSuspend", n = {"downloadResults", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes54.dex */
public final class InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<List<Pair<String, String>>> $continuation;
    public final /* synthetic */ List<String> $speakIds;
    public final /* synthetic */ String $type;
    public final /* synthetic */ List<Pair<String, String>> $urlResults;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InfiniVoiceConversionRequestLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1(InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent, String str, List<String> list, List<Pair<String, String>> list2, Continuation<? super List<Pair<String, String>>> continuation, Continuation<? super InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1> continuation2) {
        super(2, continuation2);
        this.this$0 = infiniVoiceConversionRequestLogicComponent;
        this.$type = str;
        this.$speakIds = list;
        this.$urlResults = list2;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1 infiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1 = new InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1(this.this$0, this.$type, this.$speakIds, this.$urlResults, this.$continuation, continuation);
        infiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1.L$0 = obj;
        return infiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ca A[Catch: Exception -> 0x016b, TryCatch #0 {Exception -> 0x016b, blocks: (B:22:0x00e0, B:17:0x00c4, B:19:0x00ca, B:26:0x00e9, B:28:0x00ef, B:29:0x00ff, B:30:0x0103, B:32:0x0109, B:36:0x0120, B:37:0x0126, B:41:0x0131, B:42:0x0137, B:44:0x0160, B:43:0x014f, B:24:0x00e4), top: B:54:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e4 A[Catch: Exception -> 0x016b, TryCatch #0 {Exception -> 0x016b, blocks: (B:22:0x00e0, B:17:0x00c4, B:19:0x00ca, B:26:0x00e9, B:28:0x00ef, B:29:0x00ff, B:30:0x0103, B:32:0x0109, B:36:0x0120, B:37:0x0126, B:41:0x0131, B:42:0x0137, B:44:0x0160, B:43:0x014f, B:24:0x00e4), top: B:54:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e9 A[Catch: Exception -> 0x016b, TryCatch #0 {Exception -> 0x016b, blocks: (B:22:0x00e0, B:17:0x00c4, B:19:0x00ca, B:26:0x00e9, B:28:0x00ef, B:29:0x00ff, B:30:0x0103, B:32:0x0109, B:36:0x0120, B:37:0x0126, B:41:0x0131, B:42:0x0137, B:44:0x0160, B:43:0x014f, B:24:0x00e4), top: B:54:0x00e0 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00dd -> B:54:0x00e0). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent$downloadAudioFile$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
