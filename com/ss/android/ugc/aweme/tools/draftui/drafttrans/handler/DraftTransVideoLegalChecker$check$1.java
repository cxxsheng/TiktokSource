package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransVideoLegalChecker", f = "DraftTransVideoLegalChecker.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "check", n = {}, s = {})
/* loaded from: classes11.dex */
public final class DraftTransVideoLegalChecker$check$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftTransVideoLegalChecker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransVideoLegalChecker$check$1(DraftTransVideoLegalChecker draftTransVideoLegalChecker, Continuation<? super DraftTransVideoLegalChecker$check$1> continuation) {
        super(continuation);
        this.this$0 = draftTransVideoLegalChecker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
