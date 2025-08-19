package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371810lh2;
import X.C1371740lgv;
import X.C717730Ryq;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.SubtitlesTemplateInfo;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.subtitle.SelectAudioTrackSubtitles;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$cancelRecognize$1", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class NewInfiniSubtitleViewComponent$cancelRecognize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC1371810lh2 $backToState;
    public int label;
    public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewInfiniSubtitleViewComponent$cancelRecognize$1(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, AbstractC1371810lh2 abstractC1371810lh2, Continuation<? super NewInfiniSubtitleViewComponent$cancelRecognize$1> continuation) {
        super(2, continuation);
        this.this$0 = newInfiniSubtitleViewComponent;
        this.$backToState = abstractC1371810lh2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewInfiniSubtitleViewComponent$cancelRecognize$1(this.this$0, this.$backToState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InfiniSubtitlesTemplateData infiniSubtitlesTemplateDataCopy;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.Q0().qN(false, true);
            PackEditor.LIZ(C717730Ryq.LIZ(this.this$0.O0(), this.this$0.O0().r5().getData().getUuid()));
            if (!this.this$0.Q0().B61().isEmpty()) {
                NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = this.this$0;
                SubtitlesTemplateInfo subtitlesTemplateInfo = newInfiniSubtitleViewComponent.G;
                if (subtitlesTemplateInfo != null) {
                    AbstractC1371810lh2 abstractC1371810lh2 = this.$backToState;
                    InfiniSubtitlesTemplateData subtitlesTemplate = newInfiniSubtitleViewComponent.O0().r5().getData().getSubtitlesTemplate();
                    if (subtitlesTemplate != null) {
                        infiniSubtitlesTemplateDataCopy = subtitlesTemplate.copy(subtitlesTemplateInfo, subtitlesTemplate.currentLanguageOld, subtitlesTemplate.originalLanguageOld, subtitlesTemplate.currentSlotsType, subtitlesTemplate.slotToLanguage, subtitlesTemplate.subtitleResult, subtitlesTemplate.subtitleLists, subtitlesTemplate.faceInfo, subtitlesTemplate.miniDraftModelMap);
                    } else {
                        infiniSubtitlesTemplateDataCopy = null;
                    }
                    newInfiniSubtitleViewComponent.I0().F0();
                    if (!(abstractC1371810lh2 instanceof C1371740lgv) || !SelectAudioTrackSubtitles.LJ()) {
                        newInfiniSubtitleViewComponent.I0().t0(subtitlesTemplateInfo, newInfiniSubtitleViewComponent.Q0().B61(), newInfiniSubtitleViewComponent.T0());
                    }
                    newInfiniSubtitleViewComponent.O0().r5().getData().setSubtitlesTemplate(infiniSubtitlesTemplateDataCopy);
                }
            } else {
                this.this$0.I0().F0();
            }
            this.this$0.LLIL();
            C717730Ryq.LIZ(this.this$0.O0(), this.this$0.O0().r5().getData().getUuid()).LIZIZ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
