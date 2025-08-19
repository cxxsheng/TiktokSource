package com.ss.android.ugc.aweme.profile.tab2.item_show;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver", f = "OtherEventObserver.kt", i = {0, 0}, l = {32}, m = "innerHandle", n = {"this", MiPushCommandMessage.KEY_REASON}, s = {"L$0", "L$1"})
/* loaded from: classes17.dex */
public final class OtherEventObserver$innerHandle$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ OtherEventObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherEventObserver$innerHandle$1(OtherEventObserver otherEventObserver, Continuation<? super OtherEventObserver$innerHandle$1> continuation) {
        super(continuation);
        this.this$0 = otherEventObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
