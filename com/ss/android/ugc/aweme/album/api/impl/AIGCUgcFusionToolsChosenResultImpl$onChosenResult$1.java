package com.ss.android.ugc.aweme.album.api.impl;

import X.C1879630yu6;
import X.C417920GKd;
import X.C418480GMh;
import X.C421990GZu;
import X.C760930TmK;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1", f = "AIGCUgcFusionToolsChosenResultImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aigcGenerateResourceType;
    public final /* synthetic */ Intent $data;
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ AIGCUgcFusionToolsData $fusionToolsData;
    public final /* synthetic */ AICreationRetryContext $loraRetryContext;
    public final /* synthetic */ MediaModel $mediaModel;
    public final /* synthetic */ AiPortraitModelListResponse $multiPortraitModel;
    public final /* synthetic */ ShortVideoContext $shortVideoContext;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C418480GMh this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1(MediaModel mediaModel, C418480GMh c418480GMh, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, ShortVideoContext shortVideoContext, Effect effect, String str, AiPortraitModelListResponse aiPortraitModelListResponse, AICreationRetryContext aICreationRetryContext, Intent intent, Continuation<? super AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1> continuation) {
        super(2, continuation);
        this.$mediaModel = mediaModel;
        this.this$0 = c418480GMh;
        this.$fusionToolsData = aIGCUgcFusionToolsData;
        this.$shortVideoContext = shortVideoContext;
        this.$effect = effect;
        this.$aigcGenerateResourceType = str;
        this.$multiPortraitModel = aiPortraitModelListResponse;
        this.$loraRetryContext = aICreationRetryContext;
        this.$data = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1 aIGCUgcFusionToolsChosenResultImpl$onChosenResult$1 = new AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1(this.$mediaModel, this.this$0, this.$fusionToolsData, this.$shortVideoContext, this.$effect, this.$aigcGenerateResourceType, this.$multiPortraitModel, this.$loraRetryContext, this.$data, continuation);
        aIGCUgcFusionToolsChosenResultImpl$onChosenResult$1.L$0 = obj;
        return aIGCUgcFusionToolsChosenResultImpl$onChosenResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        List<C1879630yu6> arrayList;
        C1879630yu6 next;
        C760930TmK c760930TmKLIZLLL;
        Uri uri;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C418480GMh c418480GMh = this.this$0;
            MediaModel mediaModel = this.$mediaModel;
            try {
                Tarot tarot = c418480GMh.h;
                if (tarot != null) {
                    Uri uri2 = Uri.parse(mediaModel.getFileLocalUriPath());
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                    tarot.LIZ(1, uri2);
                }
                TarotV2 tarotV2 = c418480GMh.i;
                if (tarotV2 != null) {
                    Uri uri3 = Uri.parse(mediaModel.getFileLocalUriPath());
                    Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                    tarotV2.LIZ(1, uri3);
                }
                Tarot tarot2 = c418480GMh.h;
                if (tarot2 != null) {
                    arrayList = tarot2.LJII();
                } else {
                    TarotV2 tarotV22 = c418480GMh.i;
                    if (tarotV22 != null) {
                        arrayList = tarotV22.LJIIIZ();
                    } else {
                        arrayList = new ArrayList<>();
                    }
                }
                Iterator<C1879630yu6> it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(mediaModel.getFileLocalUriPath(), C421990GZu.LIZ(next.LIZ.LIZ))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1879630yu6 c1879630yu6 = next;
                if (c1879630yu6 == null || (c760930TmKLIZLLL = c1879630yu6.LIZLLL()) == null || (uri = c760930TmKLIZLLL.LIZJ) == null || (objCreateFailure = C421990GZu.LIZ(uri)) == null) {
                    objCreateFailure = FileAdapterUtils.LJIIJ(mediaModel);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.api.im.AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String strLJIIJ = FileAdapterUtils.LJIIJ(this.$mediaModel);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = strLJIIJ;
            }
            String str = (String) objCreateFailure;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start checkImages, before ");
            sb.append(this.$mediaModel.getFileLocalUriPath());
            sb.append(" & ");
            sb.append(FileAdapterUtils.LJIIJ(this.$mediaModel));
            sb.append(", after ");
            sb.append(str);
            C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
            Activity activity = this.this$0.a;
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(str);
            final C418480GMh c418480GMh2 = this.this$0;
            final AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.$fusionToolsData;
            final ShortVideoContext shortVideoContext = this.$shortVideoContext;
            final Effect effect = this.$effect;
            final String str2 = this.$aigcGenerateResourceType;
            final AiPortraitModelListResponse aiPortraitModelListResponse = this.$multiPortraitModel;
            final AICreationRetryContext aICreationRetryContext = this.$loraRetryContext;
            final MediaModel mediaModel2 = this.$mediaModel;
            final Intent intent = this.$data;
            AIGCUgcFusionChecker.LIZIZ(activity, arrayListArrayListOf, new ALambdaS893S0100000_9(this.this$0, 93), new Function2<List<? extends AICreationCheckResult>, List<? extends AICreationCheckResult>, Unit>() { // from class: com.ss.android.ugc.aweme.album.api.impl.AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.util.List<? extends com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult> r45, java.util.List<? extends com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult> r46) {
                    /*
                        Method dump skipped, instructions count: 716
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.api.impl.AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
