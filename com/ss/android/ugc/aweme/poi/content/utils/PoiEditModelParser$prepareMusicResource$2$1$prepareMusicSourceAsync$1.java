package com.ss.android.ugc.aweme.poi.content.utils;

import X.C432120GqF;
import X.C432170GqK;
import Y.AConsumerS97S0100000_9;
import com.bytedance.apm.util.LogUtils;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.social.modelparser.ModelMusicParser$parseMusic$1;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.music.MusicApplyType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.music.MusicType;
import io.reactivex.Observable;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.utils.PoiEditModelParser$prepareMusicResource$2$1$prepareMusicSourceAsync$1", f = "PoiEditModelParser.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PoiEditModelParser$prepareMusicResource$2$1$prepareMusicSourceAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MusicConfigStrategy $strategyType;
    public int label;
    public final /* synthetic */ PoiEditModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiEditModelParser$prepareMusicResource$2$1$prepareMusicSourceAsync$1(PoiEditModelParser poiEditModelParser, MusicConfigStrategy musicConfigStrategy, Continuation<? super PoiEditModelParser$prepareMusicResource$2$1$prepareMusicSourceAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = poiEditModelParser;
        this.$strategyType = musicConfigStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiEditModelParser$prepareMusicResource$2$1$prepareMusicSourceAsync$1(this.this$0, this.$strategyType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            PoiEditModelParser poiEditModelParser = this.this$0;
            MusicConfigStrategy musicConfigStrategy = this.$strategyType;
            this.label = 1;
            poiEditModelParser.getClass();
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            C432170GqK c432170GqK = new C432170GqK();
            c432170GqK.LIZIZ(new Music(musicConfigStrategy, poiEditModelParser.LIZIZ.getMusicId(), null, null, null, null, MusicType.DEFAULT, null, null, null, null, null, null, null, MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT));
            c432170GqK.LIZJ = true;
            c432170GqK.LIZLLL = true;
            c432170GqK.LJ = com.ss.android.ugc.aweme.services.social.composer.slabs.MusicType.Default;
            c432170GqK.LJFF = null;
            if (Intrinsics.areEqual(poiEditModelParser.LIZIZ.getBusinessScene(), "poi_comment")) {
                c432170GqK.LJIIJJI = poiEditModelParser.LIZIZ.getMusicPanelSource();
            }
            LogUtils.d("PoiEditModelParser", "PoiCommentMediaChosenProcess -> prepareMusicSource: start");
            if (c432170GqK.LIZ() != null && c432170GqK.LIZLLL) {
                Observable observableCreate = Observable.create(new ModelMusicParser$parseMusic$1(new C432120GqF(poiEditModelParser.LIZ, c432170GqK)));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                observableCreate.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super NearbySettingResponse>) 267), 39), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super NearbySettingResponse>) 268), 39));
            } else {
                LogUtils.d("PoiEditModelParser", "PoiCommentMediaChosenProcess -> prepareMusicSource: resume without music");
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuationImpl.resumeWith(unit);
            }
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                result = Unit.INSTANCE;
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
