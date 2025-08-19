package com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit;

import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion", f = "SmartChapterApi.kt", i = {0}, l = {134}, m = "uploadAudioTosUri", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes6.dex */
public final class SmartChapterApi$Companion$uploadAudioTosUri$1 extends ContinuationImpl {
    public long J$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SmartChapterApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartChapterApi$Companion$uploadAudioTosUri$1(SmartChapterApi.Companion companion, Continuation<? super SmartChapterApi$Companion$uploadAudioTosUri$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, 0L, null, this);
    }
}
