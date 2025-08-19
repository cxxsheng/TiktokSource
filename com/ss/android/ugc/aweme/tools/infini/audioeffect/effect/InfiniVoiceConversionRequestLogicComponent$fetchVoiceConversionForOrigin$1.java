package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1", f = "InfiniVoiceConversionRequestLogicComponent.kt", i = {0, 0, 1, 1, 2, 2, 3}, l = {146, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 150, 153, 159}, m = "invokeSuspend", n = {"$this$launch", "extract", "$this$launch", "config", "$this$launch", "config", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0"})
/* loaded from: classes54.dex */
public final class InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $beginTime;
    public final /* synthetic */ List<String> $speakIds;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InfiniVoiceConversionRequestLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1(InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent, List<String> list, long j, Continuation<? super InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniVoiceConversionRequestLogicComponent;
        this.$speakIds = list;
        this.$beginTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1 infiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1 = new InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1(this.this$0, this.$speakIds, this.$beginTime, continuation);
        infiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1.L$0 = obj;
        return infiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00eb A[Catch: Exception -> 0x01d3, TryCatch #0 {Exception -> 0x01d3, blocks: (B:50:0x01a9, B:51:0x01ac, B:53:0x01b6, B:44:0x014e, B:54:0x01c5, B:40:0x0137, B:41:0x013a, B:43:0x0142, B:45:0x0168, B:47:0x01a3, B:28:0x00d8, B:29:0x00db, B:31:0x00eb, B:33:0x00f1, B:34:0x00f3, B:36:0x012e, B:24:0x00b9, B:25:0x00bc, B:20:0x00a6, B:21:0x00a9, B:17:0x0057), top: B:62:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012e A[Catch: Exception -> 0x01d3, TryCatch #0 {Exception -> 0x01d3, blocks: (B:50:0x01a9, B:51:0x01ac, B:53:0x01b6, B:44:0x014e, B:54:0x01c5, B:40:0x0137, B:41:0x013a, B:43:0x0142, B:45:0x0168, B:47:0x01a3, B:28:0x00d8, B:29:0x00db, B:31:0x00eb, B:33:0x00f1, B:34:0x00f3, B:36:0x012e, B:24:0x00b9, B:25:0x00bc, B:20:0x00a6, B:21:0x00a9, B:17:0x0057), top: B:62:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0136 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0142 A[Catch: Exception -> 0x01d3, TryCatch #0 {Exception -> 0x01d3, blocks: (B:50:0x01a9, B:51:0x01ac, B:53:0x01b6, B:44:0x014e, B:54:0x01c5, B:40:0x0137, B:41:0x013a, B:43:0x0142, B:45:0x0168, B:47:0x01a3, B:28:0x00d8, B:29:0x00db, B:31:0x00eb, B:33:0x00f1, B:34:0x00f3, B:36:0x012e, B:24:0x00b9, B:25:0x00bc, B:20:0x00a6, B:21:0x00a9, B:17:0x0057), top: B:62:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0168 A[Catch: Exception -> 0x01d3, TryCatch #0 {Exception -> 0x01d3, blocks: (B:50:0x01a9, B:51:0x01ac, B:53:0x01b6, B:44:0x014e, B:54:0x01c5, B:40:0x0137, B:41:0x013a, B:43:0x0142, B:45:0x0168, B:47:0x01a3, B:28:0x00d8, B:29:0x00db, B:31:0x00eb, B:33:0x00f1, B:34:0x00f3, B:36:0x012e, B:24:0x00b9, B:25:0x00bc, B:20:0x00a6, B:21:0x00a9, B:17:0x0057), top: B:62:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b6 A[Catch: Exception -> 0x01d3, TryCatch #0 {Exception -> 0x01d3, blocks: (B:50:0x01a9, B:51:0x01ac, B:53:0x01b6, B:44:0x014e, B:54:0x01c5, B:40:0x0137, B:41:0x013a, B:43:0x0142, B:45:0x0168, B:47:0x01a3, B:28:0x00d8, B:29:0x00db, B:31:0x00eb, B:33:0x00f1, B:34:0x00f3, B:36:0x012e, B:24:0x00b9, B:25:0x00bc, B:20:0x00a6, B:21:0x00a9, B:17:0x0057), top: B:62:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c5 A[Catch: Exception -> 0x01d3, TRY_LEAVE, TryCatch #0 {Exception -> 0x01d3, blocks: (B:50:0x01a9, B:51:0x01ac, B:53:0x01b6, B:44:0x014e, B:54:0x01c5, B:40:0x0137, B:41:0x013a, B:43:0x0142, B:45:0x0168, B:47:0x01a3, B:28:0x00d8, B:29:0x00db, B:31:0x00eb, B:33:0x00f1, B:34:0x00f3, B:36:0x012e, B:24:0x00b9, B:25:0x00bc, B:20:0x00a6, B:21:0x00a9, B:17:0x0057), top: B:62:0x0018 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
