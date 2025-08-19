package com.ss.android.ugc.aweme.photo.jump.tasks;

import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.photo.jump.tasks.Jump2EditActivityTask$Companion$goInfiniEditActivity$2", f = "Jump2EditActivityTask.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class Jump2EditActivityTask$Companion$goInfiniEditActivity$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Function1<InfiniComposerShootPhotoBuilder, Unit> $buildMedia;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ Intent $postIntent;
    public final /* synthetic */ ShortVideoContext $shortVideoContext;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Jump2EditActivityTask$Companion$goInfiniEditActivity$2(long j, Activity activity, LifecycleOwner lifecycleOwner, Function1<? super InfiniComposerShootPhotoBuilder, Unit> function1, ShortVideoContext shortVideoContext, Intent intent, Continuation<? super Jump2EditActivityTask$Companion$goInfiniEditActivity$2> continuation) {
        super(2, continuation);
        this.$startTime = j;
        this.$activity = activity;
        this.$lifecycleOwner = lifecycleOwner;
        this.$buildMedia = function1;
        this.$shortVideoContext = shortVideoContext;
        this.$postIntent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Jump2EditActivityTask$Companion$goInfiniEditActivity$2(this.$startTime, this.$activity, this.$lifecycleOwner, this.$buildMedia, this.$shortVideoContext, this.$postIntent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e5 A[PHI: r2
      0x00e5: PHI (r2v2 java.lang.String) = 
      (r2v1 java.lang.String)
      (r2v4 java.lang.String)
      (r2v6 java.lang.String)
      (r2v7 java.lang.String)
      (r2v8 java.lang.String)
     binds: [B:30:0x0098, B:52:0x00e3, B:46:0x00c6, B:40:0x00b2, B:34:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.photo.jump.tasks.Jump2EditActivityTask$Companion$goInfiniEditActivity$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
