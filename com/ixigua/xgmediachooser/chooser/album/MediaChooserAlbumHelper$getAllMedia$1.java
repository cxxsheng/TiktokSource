package com.ixigua.xgmediachooser.chooser.album;

import android.content.Context;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ixigua.xgmediachooser.chooser.album.MediaChooserAlbumHelper$getAllMedia$1", f = "MediaChooserAlbumHelper.kt", i = {0, 0, 0, 0, 0}, l = {122, NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {"$this$flow", "mediaList", "tempList", "isRequestImage", "isRequestVideo"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes5.dex */
public final class MediaChooserAlbumHelper$getAllMedia$1 extends SuspendLambda implements Function2<FlowCollector<? super List<AlbumInfoSet$MediaInfo>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Ref.IntRef $imagePage;
    public final /* synthetic */ Ref.IntRef $imagePageSize;
    public final /* synthetic */ Ref.IntRef $videoPage;
    public final /* synthetic */ Ref.IntRef $videoPageSize;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChooserAlbumHelper$getAllMedia$1(Context context, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, Ref.IntRef intRef4, Continuation<? super MediaChooserAlbumHelper$getAllMedia$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$imagePageSize = intRef;
        this.$imagePage = intRef2;
        this.$videoPageSize = intRef3;
        this.$videoPage = intRef4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MediaChooserAlbumHelper$getAllMedia$1 mediaChooserAlbumHelper$getAllMedia$1 = new MediaChooserAlbumHelper$getAllMedia$1(this.$context, this.$imagePageSize, this.$imagePage, this.$videoPageSize, this.$videoPage, continuation);
        mediaChooserAlbumHelper$getAllMedia$1.L$0 = obj;
        return mediaChooserAlbumHelper$getAllMedia$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super List<AlbumInfoSet$MediaInfo>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0112 A[LOOP:2: B:35:0x00e9->B:39:0x0112, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0145 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0131 A[EDGE_INSN: B:59:0x0131->B:43:0x0131 BREAK  A[LOOP:2: B:35:0x00e9->B:39:0x0112], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0143 -> B:47:0x0159). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.xgmediachooser.chooser.album.MediaChooserAlbumHelper$getAllMedia$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
