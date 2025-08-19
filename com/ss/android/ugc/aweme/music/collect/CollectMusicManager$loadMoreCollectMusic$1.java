package com.ss.android.ugc.aweme.music.collect;

import X.C2259771DQe;
import X.InterfaceC538890Ky4;
import Y.AConsumerS99S0100000_12;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS17S1201000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.music.collect.CollectMusicManager$loadMoreCollectMusic$1", f = "CollectMusicManager.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CollectMusicManager$loadMoreCollectMusic$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CollectMusicManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectMusicManager$loadMoreCollectMusic$1(CollectMusicManager collectMusicManager, Continuation<? super CollectMusicManager$loadMoreCollectMusic$1> continuation) {
        super(2, continuation);
        this.this$0 = collectMusicManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectMusicManager$loadMoreCollectMusic$1(this.this$0, continuation);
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
            CollectMusicManager collectMusicManager = this.this$0;
            int i2 = collectMusicManager.LJFF;
            int i3 = collectMusicManager.LIZ;
            String str = collectMusicManager.LJI;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            Observable observableLIZJ = collectMusicManager.LIZJ(i2, i3, str);
            if (observableLIZJ != null) {
                observableLIZJ.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS17S1201000_12((Continuation) safeContinuation, (Continuation<? super CollectedMusicList>) collectMusicManager, (CollectMusicManager) str, (String) i2, 2), 71), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(collectMusicManager, (CollectMusicManager) safeContinuation, (Continuation<? super CollectedMusicList>) 187), 71));
            }
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CollectedMusicList collectedMusicList = (CollectedMusicList) obj;
        if (collectedMusicList != null) {
            this.this$0.LJFF = collectedMusicList.getCursor();
            this.this$0.LJI = collectedMusicList.LJJLIIIJLJLI();
            this.this$0.LJII = collectedMusicList.isHasMore();
            ArrayList arrayList = new ArrayList();
            if (collectedMusicList.getItems() != null) {
                List<Music> items = collectedMusicList.getItems();
                Intrinsics.checkNotNull(items);
                if (items.size() > 0) {
                    List<Music> items2 = collectedMusicList.getItems();
                    Intrinsics.checkNotNull(items2);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items2, 10));
                    for (Music music : items2) {
                        C2259771DQe c2259771DQe = MusicBuzModel.Companion;
                        Intrinsics.checkNotNull(music);
                        c2259771DQe.getClass();
                        arrayList2.add(C2259771DQe.LIZ(music));
                    }
                    arrayList.addAll(arrayList2);
                    this.this$0.LIZJ.addAll(arrayList);
                }
            }
            CollectMusicManager collectMusicManager2 = this.this$0;
            InterfaceC538890Ky4 interfaceC538890Ky4 = collectMusicManager2.LIZIZ;
            if (interfaceC538890Ky4 != null) {
                interfaceC538890Ky4.onRefreshResult(collectMusicManager2.LIZJ, collectMusicManager2.LJII);
            }
        } else {
            CollectMusicManager collectMusicManager3 = this.this$0;
            InterfaceC538890Ky4 interfaceC538890Ky42 = collectMusicManager3.LIZIZ;
            if (interfaceC538890Ky42 != null) {
                interfaceC538890Ky42.onRefreshResult(collectMusicManager3.LIZJ, false);
            }
        }
        this.this$0.getClass();
        return Unit.INSTANCE;
    }
}
