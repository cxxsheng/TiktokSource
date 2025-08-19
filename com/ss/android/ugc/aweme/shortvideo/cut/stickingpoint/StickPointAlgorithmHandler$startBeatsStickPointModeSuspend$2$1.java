package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.InterfaceC720200S6t;
import android.text.TextUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointAlgorithmHandler$startBeatsStickPointModeSuspend$2$1", f = "StickPointAlgorithmHandler.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StickPointAlgorithmHandler$startBeatsStickPointModeSuspend$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Integer> $it;
    public final /* synthetic */ String $musicPath;
    public final /* synthetic */ int $trimIn;
    public final /* synthetic */ int $trimOut;
    public final /* synthetic */ VEAlgorithmPath $veAlgorithmPath;
    public Object L$0;
    public int label;
    public final /* synthetic */ StickPointAlgorithmHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StickPointAlgorithmHandler$startBeatsStickPointModeSuspend$2$1(String str, Continuation<? super Integer> continuation, VEAlgorithmPath vEAlgorithmPath, StickPointAlgorithmHandler stickPointAlgorithmHandler, int i, int i2, Continuation<? super StickPointAlgorithmHandler$startBeatsStickPointModeSuspend$2$1> continuation2) {
        super(2, continuation2);
        this.$musicPath = str;
        this.$it = continuation;
        this.$veAlgorithmPath = vEAlgorithmPath;
        this.this$0 = stickPointAlgorithmHandler;
        this.$trimIn = i;
        this.$trimOut = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickPointAlgorithmHandler$startBeatsStickPointModeSuspend$2$1(this.$musicPath, this.$it, this.$veAlgorithmPath, this.this$0, this.$trimIn, this.$trimOut, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Continuation<Integer> continuation;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                continuation = (Continuation) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (TextUtils.isEmpty(this.$musicPath)) {
                Continuation<Integer> continuation2 = this.$it;
                Integer numBoxInt = Boxing.boxInt(-10001);
                Result.m1866constructorimpl(numBoxInt);
                continuation2.resumeWith(numBoxInt);
                return Unit.INSTANCE;
            }
            VEAlgorithmPath vEAlgorithmPath = this.$veAlgorithmPath;
            if (vEAlgorithmPath == null) {
                Continuation<Integer> continuation3 = this.$it;
                Integer numBoxInt2 = Boxing.boxInt(-10002);
                Result.m1866constructorimpl(numBoxInt2);
                continuation3.resumeWith(numBoxInt2);
                return Unit.INSTANCE;
            }
            if (TextUtils.isEmpty(vEAlgorithmPath.getVeBeatsPath())) {
                Continuation<Integer> continuation4 = this.$it;
                Integer numBoxInt3 = Boxing.boxInt(-10007);
                Result.m1866constructorimpl(numBoxInt3);
                continuation4.resumeWith(numBoxInt3);
                return Unit.INSTANCE;
            }
            if (!FileUtils.LIZJ(this.$veAlgorithmPath.getVeBeatsPath())) {
                Continuation<Integer> continuation5 = this.$it;
                Integer numBoxInt4 = Boxing.boxInt(-10003);
                Result.m1866constructorimpl(numBoxInt4);
                continuation5.resumeWith(numBoxInt4);
                return Unit.INSTANCE;
            }
            this.$veAlgorithmPath.setType(VEAlgorithmPath.BEATES_FILE_DEFAULT);
            this.$veAlgorithmPath.setMode(VEAlgorithmPath.INTMODE_ONSET);
            this.$veAlgorithmPath.setManMadePath(null);
            this.$veAlgorithmPath.setOnlineBeatsPath(null);
            continuation = this.$it;
            InterfaceC720200S6t interfaceC720200S6t = this.this$0.LIZ;
            Intrinsics.checkNotNull(interfaceC720200S6t);
            String str = this.$musicPath;
            Intrinsics.checkNotNull(str);
            int i2 = this.$trimIn;
            int i3 = this.$trimOut;
            VEAlgorithmPath vEAlgorithmPath2 = this.$veAlgorithmPath;
            this.L$0 = continuation;
            this.label = 1;
            obj = interfaceC720200S6t.LIZ(str, i2, i3, vEAlgorithmPath2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(obj);
        continuation.resumeWith(obj);
        return Unit.INSTANCE;
    }
}
