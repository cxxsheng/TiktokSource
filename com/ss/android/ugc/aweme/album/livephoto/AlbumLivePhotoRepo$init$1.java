package com.ss.android.ugc.aweme.album.livephoto;

import X.C1868270ybm;
import X.C535720Ksx;
import X.InterfaceC535710Ksw;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo$init$1", f = "AlbumLivePhotoRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AlbumLivePhotoRepo$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public AlbumLivePhotoRepo$init$1(Continuation<? super AlbumLivePhotoRepo$init$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumLivePhotoRepo$init$1(continuation);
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
            Lazy<AlbumLivePhotoDatabase> lazy = AlbumLivePhotoDatabase.LIZ;
            List<AlbumLivePhotoEntity> listLIZJ = C535720Ksx.LIZ().LIZJ().LIZJ();
            for (AlbumLivePhotoEntity albumLivePhotoEntity : listLIZJ) {
                AlbumLivePhotoRepo.LIZIZ.put(albumLivePhotoEntity.getPath(), albumLivePhotoEntity);
            }
            Lazy<AlbumLivePhotoDatabase> lazy2 = AlbumLivePhotoDatabase.LIZ;
            InterfaceC535710Ksw interfaceC535710KswLIZJ = C535720Ksx.LIZ().LIZJ();
            int i = 0;
            List<AlbumLivePhotoEntity> listLIZIZ = listLIZJ;
            while (!listLIZIZ.isEmpty()) {
                listLIZIZ = interfaceC535710KswLIZJ.LIZIZ(i * 1000);
                if (!listLIZIZ.isEmpty()) {
                    for (AlbumLivePhotoEntity albumLivePhotoEntity2 : listLIZIZ) {
                        AlbumLivePhotoRepo.LIZIZ.put(albumLivePhotoEntity2.getPath(), albumLivePhotoEntity2);
                    }
                }
                i++;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[init] all size:");
            sb.append(AlbumLivePhotoRepo.LIZIZ.size());
            sb.append(" livephoto size:");
            sb.append(listLIZJ.size());
            sb.append(" cost:");
            sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb.append("ms. ");
            c1868270ybm.LJIIJJI("album_live_photo_repo", StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
