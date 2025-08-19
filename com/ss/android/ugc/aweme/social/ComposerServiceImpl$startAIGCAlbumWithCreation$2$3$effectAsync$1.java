package com.ss.android.ugc.aweme.social;

import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.social.log.ComposerLogUtils;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.BizData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$effectAsync$1", f = "ComposerServiceImpl.kt", i = {}, l = {2152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$effectAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Effect>, Object> {
    public final /* synthetic */ Creation $creation;
    public final /* synthetic */ String $effectId;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$effectAsync$1(String str, Creation creation, Continuation<? super ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$effectAsync$1> continuation) {
        super(2, continuation);
        this.$effectId = str;
        this.$creation = creation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerServiceImpl$startAIGCAlbumWithCreation$2$3$effectAsync$1(this.$effectId, this.$creation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Effect> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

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
            String str = this.$effectId;
            final Creation creation = this.$creation;
            this.L$0 = str;
            this.L$1 = creation;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            AICreationEffectDownloader.LIZ.getClass();
            Effect effectLJ = AICreationEffectDownloader.LJ(str);
            if (effectLJ != null) {
                if (cancellableContinuationImpl.isActive()) {
                    Result.m1866constructorimpl(effectLJ);
                    cancellableContinuationImpl.resumeWith(effectLJ);
                }
            } else {
                AICreationEffectDownloader.LIZ(str, new IFetchEffectListener() { // from class: X.0GaB
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        if (cancellableContinuationImpl.isActive()) {
                            CancellableContinuation<Effect> cancellableContinuation = cancellableContinuationImpl;
                            Result.m1866constructorimpl(effect);
                            cancellableContinuation.resumeWith(effect);
                        }
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        String rawSchema;
                        String creationId;
                        String shootWay;
                        BizDataSchemaCompat bizDataSchemaCompat;
                        Intrinsics.checkNotNullParameter(e, "e");
                        if (cancellableContinuationImpl.isActive()) {
                            String msg = e.getMsg();
                            BizData bizData = creation.getBizData();
                            if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null) {
                                rawSchema = bizDataSchemaCompat.getRawSchema();
                            } else {
                                rawSchema = null;
                            }
                            ComposerLogUtils.LogText logText = new ComposerLogUtils.LogText(false, msg, rawSchema);
                            ComposerLogUtils.ComposerStage composerStage = ComposerLogUtils.ComposerStage.AIGC_EFFECT;
                            BizData bizData2 = creation.getBizData();
                            if (bizData2 != null) {
                                creationId = bizData2.getCreationId();
                            } else {
                                creationId = null;
                            }
                            BizData bizData3 = creation.getBizData();
                            if (bizData3 != null) {
                                shootWay = bizData3.getShootWay();
                            } else {
                                shootWay = null;
                            }
                            C0LCE.LIZ(logText, composerStage, creationId, shootWay);
                            CancellableContinuation<Effect> cancellableContinuation = cancellableContinuationImpl;
                            Result.m1866constructorimpl(null);
                            cancellableContinuation.resumeWith(null);
                        }
                    }
                });
            }
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
