package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1679640thX;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter$onFirstTimeShow$2", f = "QuestionnaireCardPresenter.kt", i = {}, l = {389}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class QuestionnaireCardPresenter$onFirstTimeShow$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1679640thX $questionnaire;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionnaireCardPresenter$onFirstTimeShow$2(C1679640thX c1679640thX, Continuation<? super QuestionnaireCardPresenter$onFirstTimeShow$2> continuation) {
        super(2, continuation);
        this.$questionnaire = c1679640thX;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuestionnaireCardPresenter$onFirstTimeShow$2(this.$questionnaire, continuation);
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
            FeedDislikeApi.LIZ.getClass();
            FeedDislikeApi feedDislikeApiLIZIZ = FeedDislikeApi.Companion.LIZIZ();
            Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_name", "question_show"), TuplesKt.to(Scene.SCENE_SERVICE, Boxing.boxInt(2)), TuplesKt.to("sub_scene", Boxing.boxInt(0)), TuplesKt.to("task_id", this.$questionnaire.LJIIJ), TuplesKt.to("feed_survey", Boxing.boxInt(this.$questionnaire.LJIILIIL)), TuplesKt.to("parent_id", Boxing.boxInt(this.$questionnaire.LJIIJJI)), TuplesKt.to("project_id", this.$questionnaire.LJIIL));
            this.label = 1;
            if (feedDislikeApiLIZIZ.questionnaireStatsUpdate(mapMutableMapOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
