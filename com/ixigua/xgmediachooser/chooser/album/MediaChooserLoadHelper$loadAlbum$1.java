package com.ixigua.xgmediachooser.chooser.album;

import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.xgmediachooser.other.GalleryRequest;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ixigua.xgmediachooser.chooser.album.MediaChooserLoadHelper$loadAlbum$1", f = "MediaChooserLoadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MediaChooserLoadHelper$loadAlbum$1 extends SuspendLambda implements Function2<List<AlbumInfoSet$MediaInfo>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GalleryRequest $mediaChooserRequest;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChooserLoadHelper$loadAlbum$1(GalleryRequest galleryRequest, Continuation<? super MediaChooserLoadHelper$loadAlbum$1> continuation) {
        super(2, continuation);
        this.$mediaChooserRequest = galleryRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MediaChooserLoadHelper$loadAlbum$1 mediaChooserLoadHelper$loadAlbum$1 = new MediaChooserLoadHelper$loadAlbum$1(this.$mediaChooserRequest, continuation);
        mediaChooserLoadHelper$loadAlbum$1.L$0 = obj;
        return mediaChooserLoadHelper$loadAlbum$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<AlbumInfoSet$MediaInfo> list, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            GalleryRequest galleryRequest = this.$mediaChooserRequest;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                it.next();
                galleryRequest.getClass();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
