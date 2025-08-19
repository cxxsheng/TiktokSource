package com.ss.android.ugc.aweme.album.als.recommend;

import X.C1868270ybm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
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
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent$updateRecommendMediaList$2", f = "AlbumRecommendLogicComponent.kt", i = {}, l = {CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AlbumRecommendLogicComponent$updateRecommendMediaList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<MyMediaModel> $allList;
    public final /* synthetic */ boolean $allRefresh;
    public final /* synthetic */ String $folderKey;
    public int label;
    public final /* synthetic */ AlbumRecommendLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumRecommendLogicComponent$updateRecommendMediaList$2(AlbumRecommendLogicComponent albumRecommendLogicComponent, List<MyMediaModel> list, boolean z, String str, Continuation<? super AlbumRecommendLogicComponent$updateRecommendMediaList$2> continuation) {
        super(2, continuation);
        this.this$0 = albumRecommendLogicComponent;
        this.$allList = list;
        this.$allRefresh = z;
        this.$folderKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumRecommendLogicComponent$updateRecommendMediaList$2(this.this$0, this.$allList, this.$allRefresh, this.$folderKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Integer numBoxInt = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateRecommendMediaList start search :  ");
            AlbumRecommendModel albumRecommendModel = this.this$0.s0().f5;
            if (albumRecommendModel != null) {
                string = albumRecommendModel.toString();
            } else {
                string = null;
            }
            sb.append(string);
            c1868270ybm.LJIIJJI("AlbumRecommendApi", StringBuilderCache.release(sb));
            AlbumRecommendLogicComponent albumRecommendLogicComponent = this.this$0;
            Job job = albumRecommendLogicComponent.g;
            if (job != null) {
                this.label = 1;
                if (job.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                AlbumRecommendModel albumRecommendModel2 = albumRecommendLogicComponent.s0().f5;
                if (albumRecommendModel2 != null) {
                    this.this$0.x0(albumRecommendModel2);
                }
                this.this$0.f = true;
            }
        }
        this.this$0.A0(this.$folderKey, this.$allList, this.$allRefresh);
        C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateRecommendMediaList start search end: : ");
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = this.this$0.e;
        if (copyOnWriteArrayList != null) {
            numBoxInt = Boxing.boxInt(copyOnWriteArrayList.size());
        }
        sb2.append(numBoxInt);
        c1868270ybm2.LJIIJJI("AlbumRecommendApi", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }
}
