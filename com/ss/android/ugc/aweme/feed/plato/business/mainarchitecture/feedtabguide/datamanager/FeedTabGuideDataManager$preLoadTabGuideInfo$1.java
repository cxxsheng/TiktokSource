package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager.FeedTabGuideDataManager$preLoadTabGuideInfo$1", f = "FeedTabGuideDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class FeedTabGuideDataManager$preLoadTabGuideInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $awemeList;
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ FeedTabGuideManager.GuideType $guideType;
    public final /* synthetic */ int $position;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FeedTabGuideDataManager$preLoadTabGuideInfo$1(List<? extends Aweme> list, int i, String str, FeedTabGuideManager.GuideType guideType, Continuation<? super FeedTabGuideDataManager$preLoadTabGuideInfo$1> continuation) {
        super(2, continuation);
        this.$awemeList = list;
        this.$position = i;
        this.$eventType = str;
        this.$guideType = guideType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedTabGuideDataManager$preLoadTabGuideInfo$1(this.$awemeList, this.$position, this.$eventType, this.$guideType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x09d6 A[LOOP:23: B:482:0x09d0->B:484:0x09d6, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 2682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager.FeedTabGuideDataManager$preLoadTabGuideInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
