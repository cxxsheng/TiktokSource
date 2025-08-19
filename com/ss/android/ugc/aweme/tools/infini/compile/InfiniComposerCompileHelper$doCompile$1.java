package com.ss.android.ugc.aweme.tools.infini.compile;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.compile.InfiniComposerCompileHelper", f = "InfiniComposerCompileHelper.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {93, 253}, m = "doCompile", n = {"this", "outputPath", "fileName", "compileProgress", "pack", "startTime", "this", "compileProgress", "pack", "filePath", "compiler", "startTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
/* loaded from: classes11.dex */
public final class InfiniComposerCompileHelper$doCompile$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniComposerCompileHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniComposerCompileHelper$doCompile$1(InfiniComposerCompileHelper infiniComposerCompileHelper, Continuation<? super InfiniComposerCompileHelper$doCompile$1> continuation) {
        super(continuation);
        this.this$0 = infiniComposerCompileHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, this);
    }
}
