package com.bytedance.common.ultra.danmaku.empty;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.common.ultra.danmaku.empty.ESTrackCenter$onVideoBind$1$1", f = "ESTrackCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ESTrackCenter$onVideoBind$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $authorId;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ boolean $hasDanmaku;
    public final /* synthetic */ boolean $isLandscapeStatus;
    public final /* synthetic */ ESHolderKey $key;
    public final /* synthetic */ boolean $supportDanmaku;
    public final /* synthetic */ String $videoId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ESTrackCenter$onVideoBind$1$1(ESHolderKey eSHolderKey, String str, boolean z, boolean z2, String str2, String str3, boolean z3, Continuation<? super ESTrackCenter$onVideoBind$1$1> continuation) {
        super(2, continuation);
        this.$key = eSHolderKey;
        this.$videoId = str;
        this.$supportDanmaku = z;
        this.$hasDanmaku = z2;
        this.$enterFrom = str2;
        this.$authorId = str3;
        this.$isLandscapeStatus = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ESTrackCenter$onVideoBind$1$1(this.$key, this.$videoId, this.$supportDanmaku, this.$hasDanmaku, this.$enterFrom, this.$authorId, this.$isLandscapeStatus, continuation);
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
            HashMap<ESHolderKey, ESHolderInfo> map = ESTrackCenter.esHolderMap;
            ESHolderInfo eSHolderInfo = map.get(this.$key);
            if (eSHolderInfo != null) {
                ESTrackCenter.INSTANCE.tryReportAbuse(this.$key, eSHolderInfo);
            } else {
                eSHolderInfo = new ESHolderInfo();
            }
            map.put(this.$key, eSHolderInfo);
            eSHolderInfo.reset();
            eSHolderInfo.setCurrentVideoId(this.$videoId);
            eSHolderInfo.setEnterFrom(this.$enterFrom);
            eSHolderInfo.setAuthorId(this.$authorId);
            eSHolderInfo.setLandscapeStatus(Boxing.boxBoolean(this.$isLandscapeStatus));
            ESSceneContainer currentSceneSet = eSHolderInfo.getCurrentSceneSet();
            if (this.$supportDanmaku) {
                currentSceneSet.removeScene(EScene.NOT_SUPPORT);
            } else {
                currentSceneSet.addScene(EScene.NOT_SUPPORT);
            }
            if (this.$hasDanmaku) {
                currentSceneSet.removeScene(EScene.NO_DANMAKU);
            } else {
                currentSceneSet.addScene(EScene.NO_DANMAKU);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
