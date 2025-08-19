package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder;

import X.C425930GgG;
import X.C425940GgH;
import X.C739390Ssg;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.ugc.aweme.live.LiveModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder$editDraft$1", f = "BriefDraftPreviewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BriefDraftPreviewHolder$editDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BriefDraftPreviewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BriefDraftPreviewHolder$editDraft$1(BriefDraftPreviewHolder briefDraftPreviewHolder, Continuation<? super BriefDraftPreviewHolder$editDraft$1> continuation) {
        super(2, continuation);
        this.this$0 = briefDraftPreviewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BriefDraftPreviewHolder$editDraft$1 briefDraftPreviewHolder$editDraft$1 = new BriefDraftPreviewHolder$editDraft$1(this.this$0, continuation);
        briefDraftPreviewHolder$editDraft$1.L$0 = obj;
        return briefDraftPreviewHolder$editDraft$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder$editDraft$1$2", f = "BriefDraftPreviewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder$editDraft$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ BriefDraftPreviewHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BriefDraftPreviewHolder briefDraftPreviewHolder, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = briefDraftPreviewHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CreativeStyleToastFactory.LIZJ(this.this$0.itemView.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f11201b));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLJJIII;
        String strLJLZ;
        String strLJJI;
        LiveModel liveModelLJJLIIIJLLLLLLLZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BriefDraftPreviewHolder briefDraftPreviewHolder = this.this$0;
            BriefAwemeDraft briefAwemeDraft = briefDraftPreviewHolder.a;
            if (briefAwemeDraft != null) {
                if (!briefDraftPreviewHolder.f) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - briefDraftPreviewHolder.q < 1000) {
                        return Unit.INSTANCE;
                    }
                    briefDraftPreviewHolder.q = jCurrentTimeMillis;
                    AwemeDraft awemeDraftJ2 = briefDraftPreviewHolder.j2();
                    if (awemeDraftJ2 != null && (liveModelLJJLIIIJLLLLLLLZ = awemeDraftJ2.LJJLIIIJLLLLLLLZ()) != null && Intrinsics.areEqual(EnterInfiniBlockUtil.LIVE_HIGHLIGHT, liveModelLJJLIIIJLLLLLLLZ.getLiveType())) {
                        new C425940GgH(new C425930GgG(liveModelLJJLIIIJLLLLLLLZ.getTrackExtras()).LIZ).LIZIZ("draft_video_click").LIZ();
                    }
                    AwemeDraft awemeDraftJ22 = briefDraftPreviewHolder.j2();
                    if (awemeDraftJ22 != null) {
                        strLJJIII = awemeDraftJ22.LJJIII();
                    } else {
                        strLJJIII = null;
                    }
                    AwemeDraft awemeDraftJ23 = briefDraftPreviewHolder.j2();
                    if (awemeDraftJ23 != null) {
                        strLJLZ = awemeDraftJ23.LJLZ();
                    } else {
                        strLJLZ = null;
                    }
                    AwemeDraft awemeDraftJ24 = briefDraftPreviewHolder.j2();
                    if (awemeDraftJ24 != null) {
                        strLJJI = awemeDraftJ24.LJJI();
                    } else {
                        strLJJI = null;
                    }
                    EditorMobHelper.LIZJ(strLJJIII, strLJLZ, strLJJI, "draft_reedit");
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new BriefDraftPreviewHolder$editDraft$1$1$2(briefDraftPreviewHolder, null), 2, null);
                } else {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new BriefDraftPreviewHolder$editDraft$1$1$1(briefDraftPreviewHolder, briefAwemeDraft, null), 2, null);
                    briefDraftPreviewHolder.e.qp(briefDraftPreviewHolder.getAdapterPosition(), briefAwemeDraft, !briefAwemeDraft.LJFF());
                    return Unit.INSTANCE;
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.this$0, null), 2, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
