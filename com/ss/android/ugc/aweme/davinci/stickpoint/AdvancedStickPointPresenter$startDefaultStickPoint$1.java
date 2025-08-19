package com.ss.android.ugc.aweme.davinci.stickpoint;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointPresenter$startDefaultStickPoint$1", f = "AdvancedStickPointPresenter.kt", i = {}, l = {231, 239}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AdvancedStickPointPresenter$startDefaultStickPoint$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC546680LPj $listener;
    public final /* synthetic */ String $musicId;
    public final /* synthetic */ AVMusic $musicModel;
    public final /* synthetic */ int $musicStart;
    public final /* synthetic */ int $updateType;
    public final /* synthetic */ VEAlgorithmPath $veAlgorithmPath;
    public Object L$0;
    public int label;
    public final /* synthetic */ AdvancedStickPointPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedStickPointPresenter$startDefaultStickPoint$1(AdvancedStickPointPresenter advancedStickPointPresenter, AVMusic aVMusic, VEAlgorithmPath vEAlgorithmPath, int i, int i2, String str, InterfaceC546680LPj interfaceC546680LPj, Continuation<? super AdvancedStickPointPresenter$startDefaultStickPoint$1> continuation) {
        super(2, continuation);
        this.this$0 = advancedStickPointPresenter;
        this.$musicModel = aVMusic;
        this.$veAlgorithmPath = vEAlgorithmPath;
        this.$musicStart = i;
        this.$updateType = i2;
        this.$musicId = str;
        this.$listener = interfaceC546680LPj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdvancedStickPointPresenter$startDefaultStickPoint$1(this.this$0, this.$musicModel, this.$veAlgorithmPath, this.$musicStart, this.$updateType, this.$musicId, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointPresenter$startDefaultStickPoint$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
