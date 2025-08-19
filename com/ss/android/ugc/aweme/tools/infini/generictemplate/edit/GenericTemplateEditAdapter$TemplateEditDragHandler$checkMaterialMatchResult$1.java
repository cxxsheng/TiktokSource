package com.ss.android.ugc.aweme.tools.infini.generictemplate.edit;

import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditAdapter;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditAdapter$TemplateEditDragHandler", f = "GenericTemplateEditAdapter.kt", i = {0, 0, 0}, l = {196}, m = "checkMaterialMatchResult", n = {"this", "end", "index"}, s = {"L$0", "I$0", "I$1"})
/* loaded from: classes9.dex */
public final class GenericTemplateEditAdapter$TemplateEditDragHandler$checkMaterialMatchResult$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GenericTemplateEditAdapter.TemplateEditDragHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTemplateEditAdapter$TemplateEditDragHandler$checkMaterialMatchResult$1(GenericTemplateEditAdapter.TemplateEditDragHandler templateEditDragHandler, Continuation<? super GenericTemplateEditAdapter$TemplateEditDragHandler$checkMaterialMatchResult$1> continuation) {
        super(continuation);
        this.this$0 = templateEditDragHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0, 0, this);
    }
}
