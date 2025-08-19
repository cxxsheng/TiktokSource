package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEFilePostProcessorExtKt", f = "NLEFilePostProcessorExt.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {97}, m = "fillRecordAVData", n = {"$this$fillRecordAVData", "videoList", "dataTxtWrap", "workSpace", "destVideoPath", "musicStartTime", "index"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0"})
/* loaded from: classes11.dex */
public final class NLEFilePostProcessorExtKt$fillRecordAVData$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;

    public NLEFilePostProcessorExtKt$fillRecordAVData$1(Continuation<? super NLEFilePostProcessorExtKt$fillRecordAVData$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NLEFilePostProcessorExtKt.LIZ(null, this);
    }
}
