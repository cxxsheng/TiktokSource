package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.SubtitlesTemplateInfo;
import com.ss.android.ugc.aweme.tools.infini.subtitle.SelectAudioTrackSubtitles;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$show$1", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class NewInfiniSubtitleViewComponent$show$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $stickerUUID;
    public final /* synthetic */ String $subPanel;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewInfiniSubtitleViewComponent$show$1(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, String str, String str2, Continuation<? super NewInfiniSubtitleViewComponent$show$1> continuation) {
        super(2, continuation);
        this.this$0 = newInfiniSubtitleViewComponent;
        this.$subPanel = str;
        this.$stickerUUID = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewInfiniSubtitleViewComponent$show$1 newInfiniSubtitleViewComponent$show$1 = new NewInfiniSubtitleViewComponent$show$1(this.this$0, this.$subPanel, this.$stickerUUID, continuation);
        newInfiniSubtitleViewComponent$show$1.L$0 = obj;
        return newInfiniSubtitleViewComponent$show$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SubtitlesTemplateInfo templateInfo;
        SubtitlesTemplateInfo templateInfo2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            InfiniSubtitlesTemplateData subtitlesTemplate = this.this$0.O0().r5().getData().getSubtitlesTemplate();
            if (subtitlesTemplate != null) {
                this.this$0.Q0().uY0(subtitlesTemplate);
            }
            if (this.this$0.O0().r5().getData().getSubtitlesTemplate() == null && SelectAudioTrackSubtitles.LIZIZ()) {
                this.this$0.Q0().lF(null);
            }
            NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = this.this$0;
            InfiniSubtitlesTemplateData subtitlesTemplate2 = newInfiniSubtitleViewComponent.O0().r5().getData().getSubtitlesTemplate();
            if (subtitlesTemplate2 != null) {
                templateInfo = subtitlesTemplate2.getTemplateInfo();
            } else {
                templateInfo = null;
            }
            newInfiniSubtitleViewComponent.F = templateInfo;
            NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent2 = this.this$0;
            InfiniSubtitlesTemplateData subtitlesTemplate3 = newInfiniSubtitleViewComponent2.O0().r5().getData().getSubtitlesTemplate();
            if (subtitlesTemplate3 != null) {
                templateInfo2 = subtitlesTemplate3.getTemplateInfo();
            } else {
                templateInfo2 = null;
            }
            newInfiniSubtitleViewComponent2.G = templateInfo2;
            this.this$0.Q0().bJ(true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.this$0, this.$subPanel, this.$stickerUUID, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$show$1$2", f = "NewInfiniSubtitleViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$show$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $stickerUUID;
        public final /* synthetic */ String $subPanel;
        public int label;
        public final /* synthetic */ NewInfiniSubtitleViewComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = newInfiniSubtitleViewComponent;
            this.$subPanel = str;
            this.$stickerUUID = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$subPanel, this.$stickerUUID, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00f0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 811
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$show$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
