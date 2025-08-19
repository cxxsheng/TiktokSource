package com.ixigua.xgmediachooser.chooser.album;

import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ixigua.xgmediachooser.chooser.album.MediaChooserAlbumHelper$getAllVideo$2", f = "MediaChooserAlbumHelper.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MediaChooserAlbumHelper$getAllVideo$2 extends SuspendLambda implements Function2<FlowCollector<? super List<AlbumInfoSet$MediaInfo>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<AlbumInfoSet$MediaInfo> $mediaList;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChooserAlbumHelper$getAllVideo$2(ArrayList<AlbumInfoSet$MediaInfo> arrayList, Continuation<? super MediaChooserAlbumHelper$getAllVideo$2> continuation) {
        super(2, continuation);
        this.$mediaList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MediaChooserAlbumHelper$getAllVideo$2 mediaChooserAlbumHelper$getAllVideo$2 = new MediaChooserAlbumHelper$getAllVideo$2(this.$mediaList, continuation);
        mediaChooserAlbumHelper$getAllVideo$2.L$0 = obj;
        return mediaChooserAlbumHelper$getAllVideo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super List<AlbumInfoSet$MediaInfo>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            ArrayList<AlbumInfoSet$MediaInfo> arrayList = this.$mediaList;
            this.label = 1;
            if (flowCollector.emit(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
