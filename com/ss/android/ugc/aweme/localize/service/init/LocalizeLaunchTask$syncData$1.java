package com.ss.android.ugc.aweme.localize.service.init;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask", f = "LocalizeLaunchTask.kt", i = {0}, l = {86}, m = "syncData", n = {"needClearTask"}, s = {"Z$0"})
/* loaded from: classes54.dex */
public final class LocalizeLaunchTask$syncData$1 extends ContinuationImpl {
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LocalizeLaunchTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeLaunchTask$syncData$1(LocalizeLaunchTask localizeLaunchTask, Continuation<? super LocalizeLaunchTask$syncData$1> continuation) {
        super(continuation);
        this.this$0 = localizeLaunchTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, false, this);
    }
}
