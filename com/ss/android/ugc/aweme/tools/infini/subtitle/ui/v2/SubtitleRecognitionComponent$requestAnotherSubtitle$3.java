package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371870lh8;
import X.C1371880lh9;
import X.C1371890lhA;
import X.InterfaceC1374030lkc;
import bolts.Task;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleApi;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$requestAnotherSubtitle$3", f = "SubtitleRecognitionComponent.kt", i = {1, 1}, l = {1026, 1035}, m = "invokeSuspend", n = {"this_$iv", "subtitles"}, s = {"L$0", "L$2"})
/* loaded from: classes24.dex */
public final class SubtitleRecognitionComponent$requestAnotherSubtitle$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $language;
    public final /* synthetic */ InterfaceC1374030lkc $listener;
    public final /* synthetic */ SlotsType $recognizeType;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ SubtitleRecognitionComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleRecognitionComponent$requestAnotherSubtitle$3(SubtitleRecognitionComponent subtitleRecognitionComponent, String str, InterfaceC1374030lkc interfaceC1374030lkc, SlotsType slotsType, Continuation<? super SubtitleRecognitionComponent$requestAnotherSubtitle$3> continuation) {
        super(2, continuation);
        this.this$0 = subtitleRecognitionComponent;
        this.$language = str;
        this.$listener = interfaceC1374030lkc;
        this.$recognizeType = slotsType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubtitleRecognitionComponent$requestAnotherSubtitle$3(this.this$0, this.$language, this.$listener, this.$recognizeType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC1374030lkc interfaceC1374030lkc;
        ArrayList<UtteranceWithWords> arrayListS0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    arrayListS0 = (ArrayList) this.L$2;
                    interfaceC1374030lkc = (InterfaceC1374030lkc) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    interfaceC1374030lkc.LIZ(arrayListS0);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            SubtitleRecognitionComponent subtitleRecognitionComponent = this.this$0;
            SubtitleApi.LIZ.getClass();
            Task<SubmitAudioBody> taskQuery = SubtitleApi.Companion.LIZ().query(this.this$0.B, Boxing.boxBoolean(Intrinsics.areEqual(this.$language, "mandarin")));
            this.label = 1;
            subtitleRecognitionComponent.getClass();
            obj = SubtitleRecognitionComponent.t0(taskQuery, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AbstractC1371870lh8 abstractC1371870lh8 = (AbstractC1371870lh8) obj;
        InterfaceC1374030lkc interfaceC1374030lkc2 = this.$listener;
        if (abstractC1371870lh8 instanceof C1371880lh9) {
            String message = ((C1371880lh9) abstractC1371870lh8).LIZ.getMessage();
            if (message == null) {
                message = "task.onFailure";
            }
            interfaceC1374030lkc2.onError(message);
        }
        SubtitleRecognitionComponent subtitleRecognitionComponent2 = this.this$0;
        SlotsType slotsType = this.$recognizeType;
        String str = this.$language;
        interfaceC1374030lkc = this.$listener;
        if (abstractC1371870lh8 instanceof C1371890lhA) {
            SubmitAudioBody submitAudioBody = (SubmitAudioBody) ((C1371890lhA) abstractC1371870lh8).LIZ;
            subtitleRecognitionComponent2.f = slotsType;
            LanguageData languageData = subtitleRecognitionComponent2.g.get(slotsType);
            if (languageData != null) {
                languageData.setCurrentLanguage(str);
            }
            subtitleRecognitionComponent2.h.put(subtitleRecognitionComponent2.u0(), submitAudioBody);
            arrayListS0 = subtitleRecognitionComponent2.s0(new ArrayList<>(submitAudioBody.getVideoCaption().getUtterances()));
            this.L$0 = abstractC1371870lh8;
            this.L$1 = interfaceC1374030lkc;
            this.L$2 = arrayListS0;
            this.label = 2;
            if (subtitleRecognitionComponent2.E0(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            interfaceC1374030lkc.LIZ(arrayListS0);
        }
        return Unit.INSTANCE;
    }
}
