package com.ss.android.ugc.aweme.social;

import X.C2268221DjV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.draft.database.ext.InfiniDataFileExtKt;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$silentPublish$job$3$creationDataAsync$1", f = "ComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ComposerServiceImpl$silentPublish$job$3$creationDataAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends CreationData, ? extends AwemeDraft>>, Object> {
    public final /* synthetic */ String $draftPrimaryKey;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$silentPublish$job$3$creationDataAsync$1(String str, Continuation<? super ComposerServiceImpl$silentPublish$job$3$creationDataAsync$1> continuation) {
        super(2, continuation);
        this.$draftPrimaryKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerServiceImpl$silentPublish$job$3$creationDataAsync$1(this.$draftPrimaryKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends CreationData, ? extends AwemeDraft>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJIIZ();
            AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(this.$draftPrimaryKey);
            if (awemeDraftQueryDraft != null) {
                if (awemeDraftQueryDraft.LLJILLL() && awemeDraftQueryDraft.LJJLIIIIJ() == null) {
                    String strLJJIJIIJI = awemeDraftQueryDraft.LJJIJIIJI();
                    Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
                    awemeDraftQueryDraft.LLLLII(InfiniDataFileExtKt.LIZIZ(awemeDraftQueryDraft, strLJJIJIIJI));
                }
                CreationData creationDataLJII = C2268221DjV.LIZ().LJIJI().LJII(awemeDraftQueryDraft, new DraftLoadFrom(25, false));
                if (creationDataLJII == null) {
                    ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("silentPublish draftPrimaryKey:");
                    sb.append(this.$draftPrimaryKey);
                    sb.append(", recover creationData failed");
                    ToolsLogUtil.i(composerScheme, StringBuilderCache.release(sb));
                }
                return TuplesKt.to(creationDataLJII, awemeDraftQueryDraft);
            }
            ToolsLogBusiness.ComposerScheme composerScheme2 = ToolsLogBusiness.ComposerScheme.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("silentPublish draftPrimaryKey:");
            sb2.append(this.$draftPrimaryKey);
            sb2.append(", draft not found");
            ToolsLogUtil.i(composerScheme2, StringBuilderCache.release(sb2));
            return TuplesKt.to(null, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
