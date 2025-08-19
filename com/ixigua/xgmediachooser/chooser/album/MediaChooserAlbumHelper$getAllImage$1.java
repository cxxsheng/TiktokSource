package com.ixigua.xgmediachooser.chooser.album;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ixigua.xgmediachooser.chooser.album.MediaChooserAlbumHelper$getAllImage$1", f = "MediaChooserAlbumHelper.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class MediaChooserAlbumHelper$getAllImage$1 extends SuspendLambda implements Function2<FlowCollector<? super List<AlbumInfoSet$MediaInfo>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Ref.IntRef $imagePage;
    public final /* synthetic */ int $imageSize;
    public final /* synthetic */ Ref.BooleanRef $isRequest;
    public final /* synthetic */ Ref.ObjectRef<List<AlbumInfoSet$MediaInfo>> $mutableList;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChooserAlbumHelper$getAllImage$1(Ref.BooleanRef booleanRef, Context context, int i, Ref.IntRef intRef, Ref.ObjectRef<List<AlbumInfoSet$MediaInfo>> objectRef, Continuation<? super MediaChooserAlbumHelper$getAllImage$1> continuation) {
        super(2, continuation);
        this.$isRequest = booleanRef;
        this.$context = context;
        this.$imageSize = i;
        this.$imagePage = intRef;
        this.$mutableList = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MediaChooserAlbumHelper$getAllImage$1 mediaChooserAlbumHelper$getAllImage$1 = new MediaChooserAlbumHelper$getAllImage$1(this.$isRequest, this.$context, this.$imageSize, this.$imagePage, this.$mutableList, continuation);
        mediaChooserAlbumHelper$getAllImage$1.L$0 = obj;
        return mediaChooserAlbumHelper$getAllImage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super List<AlbumInfoSet$MediaInfo>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0074 -> B:6:0x0012). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r3 = 1
            if (r0 == 0) goto L77
            if (r0 != r3) goto L82
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r12)
        L12:
            kotlin.jvm.internal.Ref$ObjectRef<java.util.List<com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo>> r2 = r11.$mutableList
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.element = r1
        L1b:
            kotlin.jvm.internal.Ref$BooleanRef r1 = r11.$isRequest
            boolean r1 = r1.element
            if (r1 == 0) goto L7f
            X.0Qbe r1 = com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager.LIZIZ
            r1.getClass()
            com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager r5 = X.C677870Qbe.LIZ()
            android.content.Context r6 = r11.$context
            int r7 = r11.$imageSize
            kotlin.jvm.internal.Ref$IntRef r2 = r11.$imagePage
            int r8 = r2.element
            int r1 = r8 + 1
            r2.element = r1
            r9 = 0
            r10 = 7
            java.util.List r2 = r5.LIZ(r6, r7, r8, r9, r10)
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L48
            kotlin.jvm.internal.Ref$BooleanRef r2 = r11.$isRequest
            r1 = 0
            r2.element = r1
            goto L1b
        L48:
            kotlin.jvm.internal.Ref$ObjectRef<java.util.List<com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo>> r7 = r11.$mutableList
            android.content.Context r6 = r11.$context
            java.util.Iterator r5 = r2.iterator()
        L50:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L68
            java.lang.Object r1 = r5.next()
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r1 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r1
            T r2 = r7.element
            java.util.List r2 = (java.util.List) r2
            com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$ImageInfo r1 = X.C1775880wCl.LIZJ(r6, r1)
            r2.add(r1)
            goto L50
        L68:
            kotlin.jvm.internal.Ref$ObjectRef<java.util.List<com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo>> r1 = r11.$mutableList
            T r1 = r1.element
            r11.L$0 = r0
            r11.label = r3
            java.lang.Object r1 = r0.emit(r1, r11)
            if (r1 != r4) goto L12
            return r4
        L77:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            goto L1b
        L7f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.xgmediachooser.chooser.album.MediaChooserAlbumHelper$getAllImage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
