package com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$loadHistoryData$1", f = "CinemaMainDataViewModel.kt", i = {1}, l = {254, 263}, m = "invokeSuspend", n = {"sdHistoryData"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class CinemaMainDataViewModel$loadHistoryData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $fromRefresh;
    public final /* synthetic */ long $lastRequestTime;
    public Object L$0;
    public int label;
    public final /* synthetic */ CinemaMainDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaMainDataViewModel$loadHistoryData$1(boolean z, CinemaMainDataViewModel cinemaMainDataViewModel, long j, Continuation<? super CinemaMainDataViewModel$loadHistoryData$1> continuation) {
        super(2, continuation);
        this.$fromRefresh = z;
        this.this$0 = cinemaMainDataViewModel;
        this.$lastRequestTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CinemaMainDataViewModel$loadHistoryData$1(this.$fromRefresh, this.this$0, this.$lastRequestTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x010f A[Catch: Exception -> 0x0175, all -> 0x01f1, TryCatch #1 {Exception -> 0x0175, blocks: (B:37:0x00ee, B:38:0x00f1, B:40:0x010f, B:41:0x014f, B:43:0x015f, B:44:0x0163, B:33:0x00c7, B:34:0x00ca, B:10:0x002b, B:12:0x002f, B:14:0x0035, B:16:0x0052, B:17:0x005c, B:19:0x007b, B:23:0x008b, B:28:0x0096, B:29:0x009a, B:30:0x00a8), top: B:61:0x0014, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015f A[Catch: Exception -> 0x0175, all -> 0x01f1, TryCatch #1 {Exception -> 0x0175, blocks: (B:37:0x00ee, B:38:0x00f1, B:40:0x010f, B:41:0x014f, B:43:0x015f, B:44:0x0163, B:33:0x00c7, B:34:0x00ca, B:10:0x002b, B:12:0x002f, B:14:0x0035, B:16:0x0052, B:17:0x005c, B:19:0x007b, B:23:0x008b, B:28:0x0096, B:29:0x009a, B:30:0x00a8), top: B:61:0x0014, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b6 A[Catch: all -> 0x01f1, TryCatch #0 {all -> 0x01f1, blocks: (B:37:0x00ee, B:38:0x00f1, B:40:0x010f, B:41:0x014f, B:43:0x015f, B:44:0x0163, B:33:0x00c7, B:34:0x00ca, B:10:0x002b, B:12:0x002f, B:14:0x0035, B:16:0x0052, B:17:0x005c, B:19:0x007b, B:23:0x008b, B:28:0x0096, B:29:0x009a, B:30:0x00a8, B:47:0x0176, B:49:0x018e, B:51:0x019a, B:53:0x019e, B:55:0x01c7, B:54:0x01b6), top: B:61:0x0014, inners: #1 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$loadHistoryData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
