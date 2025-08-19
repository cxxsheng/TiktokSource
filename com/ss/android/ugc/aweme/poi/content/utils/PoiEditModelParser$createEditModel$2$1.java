package com.ss.android.ugc.aweme.poi.content.utils;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.utils.PoiEditModelParser$createEditModel$2$1", f = "PoiEditModelParser.kt", i = {0, 1, 1}, l = {68, 79}, m = "invokeSuspend", n = {"creationId", "creationId", "model"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes9.dex */
public final class PoiEditModelParser$createEditModel$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<VideoPublishEditModel> $continuation;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ PoiEditModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PoiEditModelParser$createEditModel$2$1(PoiEditModelParser poiEditModelParser, Continuation<? super VideoPublishEditModel> continuation, Continuation<? super PoiEditModelParser$createEditModel$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = poiEditModelParser;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiEditModelParser$createEditModel$2$1(this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r44) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.content.utils.PoiEditModelParser$createEditModel$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
