package com.ss.android.ugc.aweme.pad_impl.channel.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$loadData$1", f = "ChannelDataViewModel.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class ChannelDataViewModel$loadData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $action;
    public final /* synthetic */ long $beginTime;
    public final /* synthetic */ String $filterMap;
    public final /* synthetic */ boolean $fromRefresh;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ChannelDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelDataViewModel$loadData$1(ChannelDataViewModel channelDataViewModel, boolean z, String str, long j, String str2, Continuation<? super ChannelDataViewModel$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = channelDataViewModel;
        this.$fromRefresh = z;
        this.$action = str;
        this.$beginTime = j;
        this.$filterMap = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChannelDataViewModel$loadData$1 channelDataViewModel$loadData$1 = new ChannelDataViewModel$loadData$1(this.this$0, this.$fromRefresh, this.$action, this.$beginTime, this.$filterMap, continuation);
        channelDataViewModel$loadData$1.L$0 = obj;
        return channelDataViewModel$loadData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0289 A[Catch: all -> 0x030f, TryCatch #2 {all -> 0x030f, blocks: (B:53:0x0198, B:54:0x019b, B:56:0x01b1, B:57:0x01b5, B:59:0x01c1, B:60:0x01c5, B:62:0x01d9, B:64:0x01df, B:65:0x01e5, B:67:0x01eb, B:69:0x01fc, B:71:0x0208, B:72:0x020c, B:76:0x021b, B:78:0x0221, B:79:0x023e, B:9:0x002a, B:11:0x005f, B:13:0x0077, B:15:0x00a2, B:17:0x00a8, B:18:0x00ac, B:20:0x00b2, B:22:0x00be, B:24:0x00ca, B:25:0x00ce, B:27:0x00d8, B:29:0x00e6, B:30:0x00ea, B:32:0x00f3, B:33:0x010e, B:37:0x0119, B:39:0x011d, B:41:0x0123, B:43:0x013e, B:45:0x016c, B:46:0x0170, B:50:0x017e, B:49:0x017b, B:81:0x024d, B:83:0x025d, B:85:0x0269, B:88:0x026f, B:90:0x0291, B:92:0x02b1, B:94:0x02b5, B:96:0x02bb, B:99:0x02c3, B:101:0x02eb, B:103:0x02ef, B:105:0x02f5, B:106:0x02f9, B:89:0x0289), top: B:112:0x0019, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02c1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$loadData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
