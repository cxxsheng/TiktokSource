package com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel", f = "DraftBoxSaveLocalViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5}, l = {180, 199, 234, 259, 276, 291}, m = "singleSaveLocal", n = {"this", "activity", "creationId", "prefix", "draft", "this", "activity", "creationId", "prefix", "creationData", "saveLocalType", "needResetDuration", "this", "activity", "creationId", "prefix", "creationData", "saveLocalType", "needResetDuration", "this", "activity", "creationId", "prefix", "creationData", "saveLocalType", "newDraft", "newCreationData", "needResetDuration", "this", "activity", "prefix", "creationData", "saveLocalType", "newDraft", "newCreationData", "needResetDuration", "this", "prefix", "creationData", "newDraft", "saveLocalResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes2.dex */
public final class DraftBoxSaveLocalViewModel$singleSaveLocal$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftBoxSaveLocalViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftBoxSaveLocalViewModel$singleSaveLocal$1(DraftBoxSaveLocalViewModel draftBoxSaveLocalViewModel, Continuation<? super DraftBoxSaveLocalViewModel$singleSaveLocal$1> continuation) {
        super(continuation);
        this.this$0 = draftBoxSaveLocalViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.cl1(null, 0, null, this);
    }
}
