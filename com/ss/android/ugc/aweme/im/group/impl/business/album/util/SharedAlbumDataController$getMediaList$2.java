package com.ss.android.ugc.aweme.im.group.impl.business.album.util;

import X.C0LTB;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController$getMediaList$2", f = "SharedAlbumDataController.kt", i = {0}, l = {188}, m = "invokeSuspend", n = {"t"}, s = {"J$0"})
/* loaded from: classes6.dex */
public final class SharedAlbumDataController$getMediaList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0LTB>, Object> {
    public final /* synthetic */ long $convShortId;
    public final /* synthetic */ long $cursor;
    public final /* synthetic */ int $limit;
    public long J$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumDataController$getMediaList$2(long j, long j2, int i, Continuation<? super SharedAlbumDataController$getMediaList$2> continuation) {
        super(2, continuation);
        this.$convShortId = j;
        this.$cursor = j2;
        this.$limit = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedAlbumDataController$getMediaList$2(this.$convShortId, this.$cursor, this.$limit, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0LTB> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0109  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController$getMediaList$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
