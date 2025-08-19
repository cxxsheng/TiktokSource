package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent", f = "SubtitleRecognitionComponent.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {839, 863, 878}, m = "getIntelligentPack", n = {"this", "style", "list", "this", "style", "list", "this", "style", "intelligentPackStartTime"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "J$0"})
/* loaded from: classes24.dex */
public final class SubtitleRecognitionComponent$getIntelligentPack$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SubtitleRecognitionComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleRecognitionComponent$getIntelligentPack$1(SubtitleRecognitionComponent subtitleRecognitionComponent, Continuation<? super SubtitleRecognitionComponent$getIntelligentPack$1> continuation) {
        super(continuation);
        this.this$0 = subtitleRecognitionComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mv(null, this);
    }
}
