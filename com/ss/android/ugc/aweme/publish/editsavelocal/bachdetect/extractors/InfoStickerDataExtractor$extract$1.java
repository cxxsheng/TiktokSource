package com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.extractors;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.extractors.InfoStickerDataExtractor", f = "InfoStickerDataExtractor.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_3}, m = "extract", n = {"targetDir", "results", "index$iv"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes11.dex */
public final class InfoStickerDataExtractor$extract$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfoStickerDataExtractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerDataExtractor$extract$1(InfoStickerDataExtractor infoStickerDataExtractor, Continuation<? super InfoStickerDataExtractor$extract$1> continuation) {
        super(continuation);
        this.this$0 = infoStickerDataExtractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
