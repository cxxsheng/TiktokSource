package com.ss.android.ugc.aweme.social;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishJob;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniComposerPublishEntrance;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$silentPublish$job$3", f = "ComposerServiceImpl.kt", i = {}, l = {1167}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$silentPublish$job$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SilentPublishJob.ActionHandler $actionHandler;
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ String $draftPrimaryKey;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ SilentPublishCallback $spCallback;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$silentPublish$job$3(String str, SilentPublishCallback silentPublishCallback, SilentPublishJob.ActionHandler actionHandler, Activity activity, String str2, Continuation<? super ComposerServiceImpl$silentPublish$job$3> continuation) {
        super(2, continuation);
        this.$draftPrimaryKey = str;
        this.$spCallback = silentPublishCallback;
        this.$actionHandler = actionHandler;
        this.$activity = activity;
        this.$enterFrom = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComposerServiceImpl$silentPublish$job$3 composerServiceImpl$silentPublish$job$3 = new ComposerServiceImpl$silentPublish$job$3(this.$draftPrimaryKey, this.$spCallback, this.$actionHandler, this.$activity, this.$enterFrom, continuation);
        composerServiceImpl$silentPublish$job$3.L$0 = obj;
        return composerServiceImpl$silentPublish$job$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EditContextModel editContextModel;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Deferred[] deferredArr = {BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ComposerServiceImpl$silentPublish$job$3$creationDataAsync$1(this.$draftPrimaryKey, null), 3, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ComposerServiceImpl$silentPublish$job$3$userAsyncTask$1(this.$spCallback, this.$actionHandler, null), 3, null)};
            this.label = 1;
            obj = AwaitKt.awaitAll(deferredArr, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        for (Object obj2 : (List) obj) {
            if (obj2 instanceof Pair) {
                if (obj2 != null) {
                    Activity activity = this.$activity;
                    final String str = this.$enterFrom;
                    SilentPublishCallback silentPublishCallback = this.$spCallback;
                    Pair pair = (Pair) obj2;
                    final CreationData creationData = (CreationData) pair.getFirst();
                    final AwemeDraft awemeDraft = (AwemeDraft) pair.getSecond();
                    if (creationData != null && awemeDraft != null) {
                        FlowConfig flowConfig = creationData.getFlowConfig();
                        if (flowConfig != null) {
                            flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
                        }
                        creationData.getEditReportModel().setSilentPublish(true);
                        EditContextModel editContextModel2 = creationData.getEditContextModel();
                        if ((editContextModel2 == null || editContextModel2.getCreationId() == null) && (editContextModel = creationData.getEditContextModel()) != null) {
                            editContextModel.setCreationId(UUID.randomUUID().toString());
                        }
                        CreationReviewerExtKt.b0(creationData);
                        final FragmentActivity fragmentActivity = (FragmentActivity) activity;
                        final Bundle bundle = new Bundle();
                        final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(silentPublishCallback, 831);
                        new InfiniComposerPublishEntrance(fragmentActivity, bundle, creationData, awemeDraft, str, aLambdaS896S0100000_12) { // from class: X.0T9q
                            public final AwemeDraft LJIILLIIL;

                            @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniComposerPublishEntrance
                            public final void LJ() {
                                int iLLILZLL;
                                this.LJIIIIZZ = this.LJIILLIIL.LLJJI();
                                this.LJIIIZ = false;
                                C750150TNy c750150TNyLJJJJI = this.LJIILLIIL.LJJJJI();
                                if (c750150TNyLJJJJI != null) {
                                    iLLILZLL = c750150TNyLJJJJI.LLILZLL();
                                } else {
                                    iLLILZLL = 0;
                                }
                                this.LJIIJJI = iLLILZLL;
                                this.LIZIZ.getTodoData().setSyncToDaily(false);
                                this.LJIIL = true;
                                this.LIZLLL = false;
                                this.LJIILL = false;
                            }

                            @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance
                            public final void LIZJ(Runnable onFinish) {
                                Intrinsics.checkNotNullParameter(onFinish, "onFinish");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("InfiniComposerDraftPublishEntrance [saveDraftBeforePublish]: creation_id:");
                                sb.append(this.LIZIZ.getEditContextModel().getCreationId());
                                sb.append(", draftPrimaryKey:");
                                sb.append(this.LJIILLIIL.LJJIJIIJI());
                                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                                AwemeDraft awemeDraft2 = this.LJIILLIIL;
                                Intrinsics.checkNotNullParameter(awemeDraft2, "<set-?>");
                                this.LIZJ = awemeDraft2;
                                ((ArrayList) this.LJ).add(this.LJIILLIIL);
                                C749650TMa c749650TMa = C749650TMa.LIZ;
                                String strLJJIJIIJI = this.LJIILLIIL.LJJIJIIJI();
                                c749650TMa.getClass();
                                C749650TMa.LJIIJ(strLJJIJIIJI);
                                ((RunnableC746460T9t) onFinish).run();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(fragmentActivity, bundle, creationData, str, aLambdaS896S0100000_12);
                                Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                                Intrinsics.checkNotNullParameter(bundle, "inputBundle");
                                Intrinsics.checkNotNullParameter(creationData, "creationData");
                                Intrinsics.checkNotNullParameter(awemeDraft, "inputDraft");
                                this.LJIILLIIL = awemeDraft;
                            }
                        }.LJFF();
                    } else {
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
