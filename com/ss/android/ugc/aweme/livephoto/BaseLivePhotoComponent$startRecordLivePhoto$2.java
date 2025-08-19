package com.ss.android.ugc.aweme.livephoto;

import X.AbstractC692230Qyo;
import X.C08VT;
import X.C692010QyS;
import X.C694230R4w;
import X.C701330RWe;
import X.InterfaceC691210QxA;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.livephoto.LivePhotoState;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VERecordMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS192S1100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$startRecordLivePhoto$2", f = "BaseLivePhotoComponent.kt", i = {0}, l = {243}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class BaseLivePhotoComponent$startRecordLivePhoto$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $changeState;
    public final /* synthetic */ float $speed;
    public float F$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ BaseLivePhotoComponent<InterfaceC691210QxA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLivePhotoComponent$startRecordLivePhoto$2(BaseLivePhotoComponent<InterfaceC691210QxA> baseLivePhotoComponent, boolean z, float f, Continuation<? super BaseLivePhotoComponent$startRecordLivePhoto$2> continuation) {
        super(2, continuation);
        this.this$0 = baseLivePhotoComponent;
        this.$changeState = z;
        this.$speed = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseLivePhotoComponent$startRecordLivePhoto$2 baseLivePhotoComponent$startRecordLivePhoto$2 = new BaseLivePhotoComponent$startRecordLivePhoto$2(this.this$0, this.$changeState, this.$speed, continuation);
        baseLivePhotoComponent$startRecordLivePhoto$2.L$0 = obj;
        return baseLivePhotoComponent$startRecordLivePhoto$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            this.this$0.l0().getMediaController().clearAllFrags();
            this.this$0.l0().getMediaController().changeRecordMode(VERecordMode.MOTION_PHOTO);
            this.this$0.l0().getMediaController().LJJJJLI(new ALambdaS900S0100000_16(this.this$0, 301));
            final BaseLivePhotoComponent<InterfaceC691210QxA> baseLivePhotoComponent = this.this$0;
            final float f = this.$speed;
            this.L$0 = coroutineScope;
            this.L$1 = baseLivePhotoComponent;
            this.F$0 = f;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            if (((Boolean) RecordCameraFlowRefactor.LJ.getValue()).booleanValue()) {
                final String strLJ = C701330RWe.LJ(baseLivePhotoComponent.getShortVideoContext());
                ((RecordService) baseLivePhotoComponent.k.getValue()).LIZJ(C694230R4w.LIZ(new Function1<RecordService.RecordConfig.Builder, Unit>() { // from class: com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$startRecordLivePhoto$2$2$recordConfig$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RecordService.RecordConfig.Builder builder) {
                        RecordService.RecordConfig.Builder build = builder;
                        Intrinsics.checkNotNullParameter(build, "$this$build");
                        build.LIZIZ = RecordService.RecordConfig.RecordApiType.START_RECORD_MP4;
                        build.LIZJ = f;
                        String str = strLJ;
                        build.LIZLLL = str;
                        build.LJIILIIL = new ALambdaS192S1100000_16((BaseLivePhotoComponent) baseLivePhotoComponent, (BaseLivePhotoComponent<InterfaceC691210QxA>) str, (String) 1);
                        final Continuation<Unit> continuation = safeContinuation;
                        build.LJIILJJIL = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$startRecordLivePhoto$2$2$recordConfig$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                Continuation<Unit> continuation2 = continuation;
                                Unit unit = Unit.INSTANCE;
                                Result.m1866constructorimpl(unit);
                                continuation2.resumeWith(unit);
                                return Unit.INSTANCE;
                            }
                        };
                        build.LJIIL = new ALambdaS946S0100000_9(baseLivePhotoComponent, (BaseLivePhotoComponent<InterfaceC691210QxA>) 14);
                        return Unit.INSTANCE;
                    }
                }));
            } else if (baseLivePhotoComponent.getCameraApiComponent().l0().getMediaController().LJJJJZ()) {
                CukaieManifest.LJFF().i("livephoto startRecording but is pre playing wait for preplay stop");
                baseLivePhotoComponent.getCameraApiComponent().l0().getMediaController().LJJLIIIJJIZ().observe(baseLivePhotoComponent, new C08VT<Boolean>() { // from class: X.0Got
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("livephoto startRecording StopPrePlayState:");
                        sb.append(zBooleanValue);
                        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                        if (zBooleanValue) {
                            if (CoroutineScopeKt.isActive(coroutineScope)) {
                                baseLivePhotoComponent.D0(f);
                                Continuation<Unit> continuation = safeContinuation;
                                Unit unit = Unit.INSTANCE;
                                Result.m1866constructorimpl(unit);
                                continuation.resumeWith(unit);
                            }
                            baseLivePhotoComponent.getCameraApiComponent().l0().getMediaController().LJJLIIIJJIZ().removeObserver(this);
                        }
                    }
                });
            } else if (CoroutineScopeKt.isActive(coroutineScope)) {
                baseLivePhotoComponent.D0(f);
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                safeContinuation.resumeWith(unit);
            }
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.$changeState) {
            C692010QyS c692010QyS = this.this$0.e;
            T value = c692010QyS.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            final LivePhotoState livePhotoState = (LivePhotoState) value;
            c692010QyS.LIZ(new AbstractC692230Qyo(livePhotoState) { // from class: X.0Qyj
                @Override // X.AbstractC692230Qyo
                public final LivePhotoState LIZ() {
                    if (C692080QyZ.LIZ[this.LIZ.ordinal()] == 1) {
                        return LivePhotoState.PRE_RECORDING;
                    }
                    return this.LIZ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(livePhotoState);
                    Intrinsics.checkNotNullParameter(livePhotoState, "originState");
                }
            });
        }
        return Unit.INSTANCE;
    }
}
