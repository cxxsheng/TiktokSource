package com.ss.android.ugc.aweme.localize.core.sync.network;

import androidx.core.view.MotionEventCompat;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo", f = "LocalizeNetRepo.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = SyncSampleEntry.TYPE, n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeNetRepo$sync$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LocalizeNetRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeNetRepo$sync$1(LocalizeNetRepo localizeNetRepo, Continuation<? super LocalizeNetRepo$sync$1> continuation) {
        super(continuation);
        this.this$0 = localizeNetRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, this);
    }
}
