package com.ss.android.ugc.aweme.album.als.recommend;

import X.C1868270ybm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent$searchMediaJob$2", f = "AlbumRecommendLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AlbumRecommendLogicComponent$searchMediaJob$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $fromType;
    public int label;
    public final /* synthetic */ AlbumRecommendLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumRecommendLogicComponent$searchMediaJob$2(AlbumRecommendLogicComponent albumRecommendLogicComponent, int i, Continuation<? super AlbumRecommendLogicComponent$searchMediaJob$2> continuation) {
        super(2, continuation);
        this.this$0 = albumRecommendLogicComponent;
        this.$fromType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumRecommendLogicComponent$searchMediaJob$2(this.this$0, this.$fromType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        CopyOnWriteArrayList<MyMediaModel> copyOnWriteArrayList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate start search : ");
            AlbumRecommendModel albumRecommendModel = this.this$0.s0().f5;
            Integer numBoxInt = null;
            if (albumRecommendModel != null) {
                string = albumRecommendModel.toString();
            } else {
                string = null;
            }
            sb.append(string);
            c1868270ybm.LJIIJJI("AlbumRecommendApi", StringBuilderCache.release(sb));
            AlbumRecommendModel albumRecommendModel2 = this.this$0.s0().f5;
            if (albumRecommendModel2 != null) {
                this.this$0.x0(albumRecommendModel2);
            }
            this.this$0.f = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCreate start search end: ");
            CopyOnWriteArrayList<Long> copyOnWriteArrayList2 = this.this$0.e;
            if (copyOnWriteArrayList2 != null) {
                numBoxInt = Boxing.boxInt(copyOnWriteArrayList2.size());
            }
            sb2.append(numBoxInt);
            c1868270ybm.LJIIJJI("AlbumRecommendApi", StringBuilderCache.release(sb2));
            if (this.$fromType == 2 && this.this$0.h && (copyOnWriteArrayList = this.this$0.i) != null && !copyOnWriteArrayList.isEmpty()) {
                AlbumRecommendLogicComponent albumRecommendLogicComponent = this.this$0;
                CopyOnWriteArrayList<MyMediaModel> copyOnWriteArrayList3 = albumRecommendLogicComponent.i;
                Intrinsics.checkNotNull(copyOnWriteArrayList3);
                AlbumRecommendLogicComponent albumRecommendLogicComponent2 = this.this$0;
                albumRecommendLogicComponent.A0(albumRecommendLogicComponent2.k, copyOnWriteArrayList3, albumRecommendLogicComponent2.j);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
