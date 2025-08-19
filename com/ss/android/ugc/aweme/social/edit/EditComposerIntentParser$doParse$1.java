package com.ss.android.ugc.aweme.social.edit;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerIntentParser", f = "EditComposerIntentParser.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4}, l = {119, 120, 123, 125, NitaOptAB.OPEN_ALL}, m = "doParse", n = {"this", "$this$doParse_u24lambda_u240", "this", "$this$doParse_u24lambda_u240", "this", "$this$doParse_u24lambda_u240", "this", "$this$doParse_u24lambda_u240", "this", "$this$doParse_u24lambda_u240"}, s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$0", "L$2"})
/* loaded from: classes5.dex */
public final class EditComposerIntentParser$doParse$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EditComposerIntentParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditComposerIntentParser$doParse$1(EditComposerIntentParser editComposerIntentParser, Continuation<? super EditComposerIntentParser$doParse$1> continuation) {
        super(continuation);
        this.this$0 = editComposerIntentParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
