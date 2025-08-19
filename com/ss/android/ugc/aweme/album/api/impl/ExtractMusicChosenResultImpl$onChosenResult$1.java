package com.ss.android.ugc.aweme.album.api.impl;

import android.content.Intent;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$onChosenResult$1", f = "ExtractMusicChosenResultImpl.kt", i = {0, 1}, l = {53, 54}, m = "invokeSuspend", n = {"dialog", "dialog"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class ExtractMusicChosenResultImpl$onChosenResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $data;
    public final /* synthetic */ MediaModel $mediaModel;
    public final /* synthetic */ int $resultCode;
    public Object L$0;
    public int label;
    public final /* synthetic */ ExtractMusicChosenResultImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractMusicChosenResultImpl$onChosenResult$1(MediaModel mediaModel, ExtractMusicChosenResultImpl extractMusicChosenResultImpl, Intent intent, int i, Continuation<? super ExtractMusicChosenResultImpl$onChosenResult$1> continuation) {
        super(2, continuation);
        this.$mediaModel = mediaModel;
        this.this$0 = extractMusicChosenResultImpl;
        this.$data = intent;
        this.$resultCode = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExtractMusicChosenResultImpl$onChosenResult$1(this.$mediaModel, this.this$0, this.$data, this.$resultCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$onChosenResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
