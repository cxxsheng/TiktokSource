package com.ss.android.ugc.aweme.album.livephoto;

import X.C1868270ybm;
import X.C535720Ksx;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo$clearMemoryCache$1", f = "AlbumLivePhotoRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AlbumLivePhotoRepo$clearMemoryCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ConcurrentHashMap<String, AlbumLivePhotoEntity> $snapshot;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumLivePhotoRepo$clearMemoryCache$1(ConcurrentHashMap<String, AlbumLivePhotoEntity> concurrentHashMap, Continuation<? super AlbumLivePhotoRepo$clearMemoryCache$1> continuation) {
        super(2, continuation);
        this.$snapshot = concurrentHashMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumLivePhotoRepo$clearMemoryCache$1(this.$snapshot, continuation);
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap<String, AlbumLivePhotoEntity> concurrentHashMap = this.$snapshot;
            ArrayList arrayList = new ArrayList(concurrentHashMap.size());
            Iterator<Map.Entry<String, AlbumLivePhotoEntity>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis2 - AlbumLivePhotoRepo.LJ().getLong("last_clear_time", jCurrentTimeMillis2) > 1296000000) {
                Lazy<AlbumLivePhotoDatabase> lazy = AlbumLivePhotoDatabase.LIZ;
                C535720Ksx.LIZ().LIZJ().deleteAll();
                AlbumLivePhotoRepo.LJ().storeLong("last_clear_time", System.currentTimeMillis());
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[deleteAll] all memory size:");
                sb.append(arrayList.size());
                sb.append(" cost:");
                sb.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
                sb.append("ms. ");
                c1868270ybm.LJIIJJI("album_live_photo_repo", StringBuilderCache.release(sb));
            } else {
                Lazy<AlbumLivePhotoDatabase> lazy2 = AlbumLivePhotoDatabase.LIZ;
                C535720Ksx.LIZ().LIZJ().LIZ(arrayList);
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[updateAllInfo] all memory size:");
                sb2.append(arrayList.size());
                sb2.append(" cost:");
                sb2.append(jCurrentTimeMillis4 - jCurrentTimeMillis);
                sb2.append("ms. ");
                c1868270ybm2.LJIIJJI("album_live_photo_repo", StringBuilderCache.release(sb2));
            }
            this.$snapshot.clear();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
