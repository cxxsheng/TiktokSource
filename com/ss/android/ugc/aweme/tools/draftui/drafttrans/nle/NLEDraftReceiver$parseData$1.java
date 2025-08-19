package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEDraftReceiver", f = "NLEDraftReceiver.kt", i = {0, 0, 0, 0, 0, 0}, l = {74}, m = "parseData", n = {"this", MiPushMessage.KEY_CONTENT, "awemeDraft", "nEditor", "isSamePlatform", "isSameVersion"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1"})
/* loaded from: classes11.dex */
public final class NLEDraftReceiver$parseData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NLEDraftReceiver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEDraftReceiver$parseData$1(NLEDraftReceiver nLEDraftReceiver, Continuation<? super NLEDraftReceiver$parseData$1> continuation) {
        super(continuation);
        this.this$0 = nLEDraftReceiver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, false, false, this);
    }
}
