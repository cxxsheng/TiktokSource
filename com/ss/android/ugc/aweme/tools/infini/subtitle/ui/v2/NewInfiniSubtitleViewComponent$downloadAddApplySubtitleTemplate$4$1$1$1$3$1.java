package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.subtitle.Material;
import com.ss.android.ugc.aweme.subtitle.MiniTextTemplate;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$downloadAddApplySubtitleTemplate$4$1$1$1$3$1", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class NewInfiniSubtitleViewComponent$downloadAddApplySubtitleTemplate$4$1$1$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $addSubtitlesEndTime;
    public final /* synthetic */ long $applyStartTime;
    public final /* synthetic */ AtomicInteger $count;
    public final /* synthetic */ Function0<Unit> $onError;
    public final /* synthetic */ Function0<Unit> $onSuccess;
    public final /* synthetic */ Ref.ObjectRef<Effect> $realEffect;
    public final /* synthetic */ Effect $selectEffect;
    public final /* synthetic */ long $subtitlesTemplateDownloadEndTimes;
    public final /* synthetic */ MiniTextTemplate $textTemplateInfo;
    public int label;
    public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewInfiniSubtitleViewComponent$downloadAddApplySubtitleTemplate$4$1$1$1$3$1(MiniTextTemplate miniTextTemplate, NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, AtomicInteger atomicInteger, Function0<Unit> function0, Ref.ObjectRef<Effect> objectRef, Effect effect, long j, long j2, long j3, Function0<Unit> function02, Continuation<? super NewInfiniSubtitleViewComponent$downloadAddApplySubtitleTemplate$4$1$1$1$3$1> continuation) {
        super(2, continuation);
        this.$textTemplateInfo = miniTextTemplate;
        this.this$0 = newInfiniSubtitleViewComponent;
        this.$count = atomicInteger;
        this.$onError = function0;
        this.$realEffect = objectRef;
        this.$selectEffect = effect;
        this.$applyStartTime = j;
        this.$subtitlesTemplateDownloadEndTimes = j2;
        this.$addSubtitlesEndTime = j3;
        this.$onSuccess = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewInfiniSubtitleViewComponent$downloadAddApplySubtitleTemplate$4$1$1$1$3$1(this.$textTemplateInfo, this.this$0, this.$count, this.$onError, this.$realEffect, this.$selectEffect, this.$applyStartTime, this.$subtitlesTemplateDownloadEndTimes, this.$addSubtitlesEndTime, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String effect_id;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Material material = this.$textTemplateInfo.getMaterial();
            if (material != null && (effect_id = material.getEffect_id()) != null) {
                final NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = this.this$0;
                final AtomicInteger atomicInteger = this.$count;
                Function0<Unit> function0 = this.$onError;
                final Ref.ObjectRef<Effect> objectRef = this.$realEffect;
                final MiniTextTemplate miniTextTemplate = this.$textTemplateInfo;
                final Effect effect = this.$selectEffect;
                final long j = this.$applyStartTime;
                final long j2 = this.$subtitlesTemplateDownloadEndTimes;
                final long j3 = this.$addSubtitlesEndTime;
                final Function0<Unit> function02 = this.$onSuccess;
                ((TextTemplateEffectHelper) newInfiniSubtitleViewComponent.D.getValue()).LIZLLL(effect_id, new ALambdaS252S0300000_29(atomicInteger, (AtomicInteger) newInfiniSubtitleViewComponent, (NewInfiniSubtitleViewComponent) function0, (Function0<Unit>) 62), AFLambdaS365S0000000_12.get$arr$(886), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$downloadAddApplySubtitleTemplate$4$1$1$1$3$1$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Effect effect2, String str, List<String> list, List<String> list2) {
                        final Effect effect3 = effect2;
                        final String dependString = str;
                        final List<String> resId = list;
                        final List<String> resPath = list2;
                        Intrinsics.checkNotNullParameter(effect3, "effect");
                        Intrinsics.checkNotNullParameter(dependString, "dependString");
                        Intrinsics.checkNotNullParameter(resId, "resId");
                        Intrinsics.checkNotNullParameter(resPath, "resPath");
                        final NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent2 = newInfiniSubtitleViewComponent;
                        final Ref.ObjectRef<Effect> objectRef2 = objectRef;
                        final MiniTextTemplate miniTextTemplate2 = miniTextTemplate;
                        final AtomicInteger atomicInteger2 = atomicInteger;
                        final Effect effect4 = effect;
                        final long j4 = j;
                        final long j5 = j2;
                        final long j6 = j3;
                        final Function0<Unit> function03 = function02;
                        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$downloadAddApplySubtitleTemplate$4$1$1$1$3$1$1$3.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:21:0x0147  */
                            @Override // kotlin.jvm.functions.Function0
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                /*
                                    Method dump skipped, instructions count: 543
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$downloadAddApplySubtitleTemplate$4$1$1$1$3$1$1$3.AnonymousClass1.invoke():java.lang.Object");
                            }
                        });
                        return Unit.INSTANCE;
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
