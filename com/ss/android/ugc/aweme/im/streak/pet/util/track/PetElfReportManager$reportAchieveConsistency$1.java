package com.ss.android.ugc.aweme.im.streak.pet.util.track;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager", f = "PetElfReportManager.kt", i = {0}, l = {168}, m = "reportAchieveConsistency", n = {"conversation"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class PetElfReportManager$reportAchieveConsistency$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PetElfReportManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetElfReportManager$reportAchieveConsistency$1(PetElfReportManager petElfReportManager, Continuation<? super PetElfReportManager$reportAchieveConsistency$1> continuation) {
        super(continuation);
        this.this$0 = petElfReportManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
