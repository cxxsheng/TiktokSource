package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateServerFormatInfoHandler", f = "CKTemplateServerFormatInfoHandler.kt", i = {0, 0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "format", n = {"this", "customSlotInfo", "formatInput", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes5.dex */
public final class CKTemplateServerFormatInfoHandler$format$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CKTemplateServerFormatInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateServerFormatInfoHandler$format$1(CKTemplateServerFormatInfoHandler cKTemplateServerFormatInfoHandler, Continuation<? super CKTemplateServerFormatInfoHandler$format$1> continuation) {
        super(continuation);
        this.this$0 = cKTemplateServerFormatInfoHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
