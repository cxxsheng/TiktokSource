package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.C0S6S;
import X.C1900810zSG;
import X.C1G59;
import X.C2268221DjV;
import X.C694460R5t;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointAlgorithmHandler$startStickPointStrategy$2$1", f = "StickPointAlgorithmHandler.kt", i = {0, 0, 0}, l = {115}, m = "invokeSuspend", n = {"musicPath", "defaultPath", "trimOut"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class StickPointAlgorithmHandler$startStickPointStrategy$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isFromMusicCut;
    public final /* synthetic */ Continuation<Integer> $it;
    public final /* synthetic */ AVMusic $musicModel;
    public final /* synthetic */ int $musicStart;
    public final /* synthetic */ VEAlgorithmPath $veAlgorithmPath;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ StickPointAlgorithmHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StickPointAlgorithmHandler$startStickPointStrategy$2$1(AVMusic aVMusic, StickPointAlgorithmHandler stickPointAlgorithmHandler, boolean z, int i, VEAlgorithmPath vEAlgorithmPath, Continuation<? super Integer> continuation, Continuation<? super StickPointAlgorithmHandler$startStickPointStrategy$2$1> continuation2) {
        super(2, continuation2);
        this.$musicModel = aVMusic;
        this.this$0 = stickPointAlgorithmHandler;
        this.$isFromMusicCut = z;
        this.$musicStart = i;
        this.$veAlgorithmPath = vEAlgorithmPath;
        this.$it = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickPointAlgorithmHandler$startStickPointStrategy$2$1(this.$musicModel, this.this$0, this.$isFromMusicCut, this.$musicStart, this.$veAlgorithmPath, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLJFF;
        long jLIZIZ;
        int iMin;
        VEAlgorithmPath vEAlgorithmPathLIZ;
        boolean z;
        String musicId;
        boolean z2;
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z3 = false;
        if (i != 0) {
            if (i == 1) {
                iMin = this.I$0;
                vEAlgorithmPathLIZ = (VEAlgorithmPath) this.L$1;
                strLJFF = (String) this.L$0;
                ResultKt.throwOnFailure(orThrow);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(orThrow);
            String str = C1900810zSG.LIZ;
            strLJFF = C1900810zSG.LJFF(this.$musicModel);
            int iLJJJJZI = C2268221DjV.LIZ().LJLJLLL().LJJJJZI(this.$musicModel, strLJFF);
            this.this$0.getClass();
            if (SettingsManager.getInstance().getBooleanValue("long_video_permitted", false)) {
                jLIZIZ = C694460R5t.LIZIZ();
            } else {
                jLIZIZ = 15000;
            }
            int i2 = (int) jLIZIZ;
            if (iLJJJJZI <= 0 && (iLJJJJZI = i2) <= 0) {
                Continuation<Integer> continuation = this.$it;
                Integer numBoxInt = Boxing.boxInt(-1);
                Result.m1866constructorimpl(numBoxInt);
                continuation.resumeWith(numBoxInt);
                return Unit.INSTANCE;
            }
            int iMin2 = Math.min(i2, iLJJJJZI);
            int iLJI = this.this$0.LIZJ;
            if (iLJI <= 0) {
                iLJI = C1900810zSG.LJI();
            }
            iMin = Math.min(iMin2, iLJI);
            if (this.$isFromMusicCut) {
                int i3 = this.$musicStart;
                int iLJI2 = this.this$0.LIZJ;
                if (iLJI2 <= 0) {
                    iLJI2 = C1900810zSG.LJI();
                }
                iMin = Math.min(i3 + iLJI2, iMin2);
            }
            StickPointAlgorithmHandler stickPointAlgorithmHandler = this.this$0;
            VEAlgorithmPath vEAlgorithmPath = this.$veAlgorithmPath;
            stickPointAlgorithmHandler.getClass();
            VEAlgorithmPath vEAlgorithmPathLIZ2 = StickPointAlgorithmHandler.LIZ(vEAlgorithmPath);
            StickPointAlgorithmHandler stickPointAlgorithmHandler2 = this.this$0;
            VEAlgorithmPath vEAlgorithmPath2 = this.$veAlgorithmPath;
            stickPointAlgorithmHandler2.getClass();
            vEAlgorithmPathLIZ = StickPointAlgorithmHandler.LIZ(vEAlgorithmPath2);
            int iLJ = this.this$0.LJ(strLJFF, this.$musicStart, iMin, this.$veAlgorithmPath);
            C0S6S c0s6s = C0S6S.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startSuccessivelyStickPointMode ");
            sb.append(iLJ);
            C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
            if (iLJ != -10006) {
                if (iLJ >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                StickPointMonitorHelper.LJI(iLJ, C1900810zSG.LIZJ(this.this$0.LIZIZ), z);
                if (iLJ >= 0) {
                    Integer numBoxInt2 = Boxing.boxInt(iLJ);
                    Continuation<Integer> continuation2 = this.$it;
                    Result.m1866constructorimpl(numBoxInt2);
                    continuation2.resumeWith(numBoxInt2);
                    return Unit.INSTANCE;
                }
            }
            StickPointAlgorithmHandler stickPointAlgorithmHandler3 = this.this$0;
            int i4 = this.$musicStart;
            this.L$0 = strLJFF;
            this.L$1 = vEAlgorithmPathLIZ;
            this.I$0 = iMin;
            this.label = 1;
            stickPointAlgorithmHandler3.getClass();
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StickPointAlgorithmHandler$startBeatsStickPointModeSuspend$2$1(strLJFF, safeContinuation, vEAlgorithmPathLIZ2, stickPointAlgorithmHandler3, i4, iMin, null), 3, null);
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) orThrow).intValue();
        if (iIntValue != -10007) {
            if (iIntValue >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str2 = C1900810zSG.LIZ;
            StickPointMonitorHelper.LIZIZ(iIntValue, C1900810zSG.LIZJ(this.this$0.LIZIZ), z2);
        }
        C0S6S c0s6s2 = C0S6S.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startBeatsStickPointMode ");
        sb2.append(iIntValue);
        C1G59.LJIILIIL(c0s6s2, StringBuilderCache.release(sb2));
        if (iIntValue >= 0) {
            Integer numBoxInt3 = Boxing.boxInt(iIntValue);
            Continuation<Integer> continuation3 = this.$it;
            Result.m1866constructorimpl(numBoxInt3);
            continuation3.resumeWith(numBoxInt3);
            return Unit.INSTANCE;
        }
        StickPointAlgorithmHandler stickPointAlgorithmHandler4 = this.this$0;
        int i5 = this.$musicStart;
        AVMusic aVMusic = this.$musicModel;
        if (aVMusic != null) {
            musicId = aVMusic.getMusicId();
        } else {
            musicId = null;
        }
        int iLIZJ = stickPointAlgorithmHandler4.LIZJ(strLJFF, i5, iMin, vEAlgorithmPathLIZ, musicId);
        if (iLIZJ >= 0) {
            z3 = true;
        }
        StickPointMonitorHelper.LIZJ(iLIZJ, z3);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startDefaultStickPointMode ");
        sb3.append(iLIZJ);
        C1G59.LJIILIIL(c0s6s2, StringBuilderCache.release(sb3));
        Integer numBoxInt4 = Boxing.boxInt(iLIZJ);
        Continuation<Integer> continuation4 = this.$it;
        Result.m1866constructorimpl(numBoxInt4);
        continuation4.resumeWith(numBoxInt4);
        return Unit.INSTANCE;
    }
}
