package com.ss.android.ugc.aweme.comment.ui.viewmodels;

import X.C1041130d5g;
import X.C1044770dBY;
import X.C1046860dEv;
import X.C1047690dGG;
import X.C1052020dNF;
import X.C1056400dUJ;
import X.InterfaceC1038860d21;
import X.InterfaceC1044830dBe;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentRVModule;
import com.ss.android.ugc.aweme.comment.model.CommentFeedbackStruct;
import com.ss.android.ugc.aweme.comment.model.SurveyInfo;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.ui.viewmodels.SurveyViewModel$showSurveyDelay$1", f = "SurveyViewModel.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class SurveyViewModel$showSurveyDelay$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CommentRoot<?> $commentRoot;
    public final /* synthetic */ long $delayTime;
    public int label;
    public final /* synthetic */ SurveyViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyViewModel$showSurveyDelay$1(long j, SurveyViewModel surveyViewModel, CommentRoot<?> commentRoot, Continuation<? super SurveyViewModel$showSurveyDelay$1> continuation) {
        super(2, continuation);
        this.$delayTime = j;
        this.this$0 = surveyViewModel;
        this.$commentRoot = commentRoot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SurveyViewModel$showSurveyDelay$1(this.$delayTime, this.this$0, this.$commentRoot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommentRVModule commentRVModule;
        String eventType;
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
            long j = this.$delayTime;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        SurveyViewModel surveyViewModel = this.this$0;
        surveyViewModel.LJIIIIZZ = false;
        SurveyInfo surveyInfoLIZIZ = surveyViewModel.LIZJ.LIZIZ();
        if (surveyInfoLIZIZ == null) {
            return Unit.INSTANCE;
        }
        Aweme awemeLIZIZ = null;
        if (surveyInfoLIZIZ.getSurveyType() == 1) {
            Fragment fragment = this.this$0.LIZ;
            Intrinsics.checkNotNull(fragment);
            InterfaceC1038860d21 interfaceC1038860d21 = (InterfaceC1038860d21) C1056400dUJ.LIZ(InterfaceC1038860d21.class, fragment);
            if (interfaceC1038860d21 != null) {
                C1047690dGG c1047690dGG = (C1047690dGG) this.this$0.LJ.getValue();
                Intrinsics.checkNotNull(c1047690dGG);
                VideoCommentPageParam value = this.this$0.LJII.b.getValue();
                if (value != null) {
                    eventType = value.getEventType();
                } else {
                    eventType = null;
                }
                CommentRoot<?> commentRoot = this.$commentRoot;
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                }
                interfaceC1038860d21.SQ0(new C1046860dEv(c1047690dGG, surveyInfoLIZIZ, eventType, awemeLIZIZ));
            }
        } else if (surveyInfoLIZIZ.getSurveyType() == 2) {
            CommentRoot<?> commentRoot2 = this.$commentRoot;
            if (commentRoot2 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2);
            }
            CommentFeedbackStruct commentFeedbackStruct = new CommentFeedbackStruct(awemeLIZIZ, surveyInfoLIZIZ, true);
            if (C1044770dBY.LIZ) {
                C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
                SurveyViewModel surveyViewModel2 = this.this$0;
                LifecycleOwner lifecycleOwner = surveyViewModel2.LIZ;
                if (lifecycleOwner == null) {
                    lifecycleOwner = surveyViewModel2.LIZIZ;
                }
                c1041130d5g.getClass();
                InterfaceC1044830dBe interfaceC1044830dBe = (InterfaceC1044830dBe) C1056400dUJ.LIZ(InterfaceC1044830dBe.class, lifecycleOwner);
                if (interfaceC1044830dBe != null) {
                    interfaceC1044830dBe.n91(commentFeedbackStruct);
                }
            } else {
                CommentViewDelegate commentViewDelegate = this.this$0.LJII.F;
                if (commentViewDelegate != null && (commentRVModule = commentViewDelegate.l) != null) {
                    commentRVModule.LJFF(commentFeedbackStruct);
                }
            }
        }
        this.this$0.LIZJ.LIZ();
        return Unit.INSTANCE;
    }
}
