package com.ss.android.ugc.aweme.poi.content.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.utils.PoiEditModelParser", f = "PoiEditModelParser.kt", i = {0}, l = {139}, m = "createNewModel", n = {"$this$createNewModel_u24lambda_u241"}, s = {"L$1"})
/* loaded from: classes9.dex */
public final class PoiEditModelParser$createNewModel$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PoiEditModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiEditModelParser$createNewModel$1(PoiEditModelParser poiEditModelParser, Continuation<? super PoiEditModelParser$createNewModel$1> continuation) {
        super(continuation);
        this.this$0 = poiEditModelParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
