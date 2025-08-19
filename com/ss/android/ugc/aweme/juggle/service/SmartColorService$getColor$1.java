package com.ss.android.ugc.aweme.juggle.service;

import X.C1678470tfe;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.juggle.service.SmartColorService", f = "SmartColorService.kt", i = {0, 0, 0, 1, 1}, l = {MotionEventCompat.AXIS_LTRIGGER, MotionEventCompat.AXIS_GAS}, m = "getColor", n = {"key", "interceptFillBitmap", "decider", "key", "interceptFillBitmap"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes28.dex */
public final class SmartColorService$getColor$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1678470tfe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartColorService$getColor$1(C1678470tfe c1678470tfe, Continuation<? super SmartColorService$getColor$1> continuation) {
        super(continuation);
        this.this$0 = c1678470tfe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
