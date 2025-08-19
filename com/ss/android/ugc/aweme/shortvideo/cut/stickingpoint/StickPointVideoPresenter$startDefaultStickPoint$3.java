package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.InterfaceC546680LPj;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$startDefaultStickPoint$3", f = "StickPointVideoPresenter.kt", i = {}, l = {477, 491, 494}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StickPointVideoPresenter$startDefaultStickPoint$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isFromMusicCut;
    public final /* synthetic */ InterfaceC546680LPj $listener;
    public final /* synthetic */ AVMusic $musicModel;
    public final /* synthetic */ int $musicStart;
    public final /* synthetic */ int $updateType;
    public final /* synthetic */ VEAlgorithmPath $veAlgorithmPath;
    public int label;
    public final /* synthetic */ StickPointVideoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickPointVideoPresenter$startDefaultStickPoint$3(StickPointVideoPresenter stickPointVideoPresenter, AVMusic aVMusic, int i, VEAlgorithmPath vEAlgorithmPath, int i2, boolean z, InterfaceC546680LPj interfaceC546680LPj, Continuation<? super StickPointVideoPresenter$startDefaultStickPoint$3> continuation) {
        super(2, continuation);
        this.this$0 = stickPointVideoPresenter;
        this.$musicModel = aVMusic;
        this.$updateType = i;
        this.$veAlgorithmPath = vEAlgorithmPath;
        this.$musicStart = i2;
        this.$isFromMusicCut = z;
        this.$listener = interfaceC546680LPj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickPointVideoPresenter$startDefaultStickPoint$3(this.this$0, this.$musicModel, this.$updateType, this.$veAlgorithmPath, this.$musicStart, this.$isFromMusicCut, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$startDefaultStickPoint$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
