package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid;

import androidx.core.view.MotionEventCompat;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter", f = "MermaidImagePresenter.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_BRAKE}, m = "fetchImage", n = {"this", MiPushMessage.KEY_CONTENT}, s = {"L$0", "L$1"})
/* loaded from: classes14.dex */
public final class MermaidImagePresenter$fetchImage$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MermaidImagePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MermaidImagePresenter$fetchImage$1(MermaidImagePresenter mermaidImagePresenter, Continuation<? super MermaidImagePresenter$fetchImage$1> continuation) {
        super(continuation);
        this.this$0 = mermaidImagePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
