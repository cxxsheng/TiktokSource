package com.ss.android.ugc.closefriends.editor;

import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.editor.MomentEdit", f = "MomentEdit.kt", i = {0, 0}, l = {264}, m = "saveTextToPngSticker", n = {"this", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH}, s = {"L$0", "L$1"})
/* loaded from: classes19.dex */
public final class MomentEdit$saveTextToPngSticker$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MomentEdit this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentEdit$saveTextToPngSticker$1(MomentEdit momentEdit, Continuation<? super MomentEdit$saveTextToPngSticker$1> continuation) {
        super(continuation);
        this.this$0 = momentEdit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, this);
    }
}
