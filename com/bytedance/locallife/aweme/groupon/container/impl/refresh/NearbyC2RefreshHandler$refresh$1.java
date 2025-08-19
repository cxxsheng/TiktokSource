package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.C972280bId;
import X.C972310bIg;
import X.C972350bIk;
import X.C973600bKl;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ttm.player.MediaPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler$refresh$1", f = "NearbyC2RefreshHandler.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 5, 6, 6}, l = {114, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 152, 154, 155, 158, 161, 162, 166, 174}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "monitorConfig", "destination$iv$iv", "startTime", "$this$launch", "monitorConfig", "destination$iv$iv", "monitorHandlerDeferredList", "startTime", "$this$launch", "monitorConfig", "notMonitorHandlerDeferredList", "startTime", "$this$launch", "notMonitorHandlerDeferredList", "$this$launch", "$this$launch", "destination$iv$iv"}, s = {"L$0", "L$0", "L$4", "L$5", "J$0", "L$0", "L$4", "L$5", "L$8", "J$0", "L$0", "L$4", "L$5", "J$0", "L$0", "L$4", "L$0", "L$0", "L$3"})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshHandler$refresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C973600bKl $event;
    public final /* synthetic */ C972280bId $monitorConfig;
    public final /* synthetic */ Function1<Boolean, Unit> $result;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;
    public final /* synthetic */ NearbyC2RefreshHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NearbyC2RefreshHandler$refresh$1(C973600bKl c973600bKl, NearbyC2RefreshHandler nearbyC2RefreshHandler, C972280bId c972280bId, Function1<? super Boolean, Unit> function1, Continuation<? super NearbyC2RefreshHandler$refresh$1> continuation) {
        super(2, continuation);
        this.$event = c973600bKl;
        this.this$0 = nearbyC2RefreshHandler;
        this.$monitorConfig = c972280bId;
        this.$result = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NearbyC2RefreshHandler$refresh$1 nearbyC2RefreshHandler$refresh$1 = new NearbyC2RefreshHandler$refresh$1(this.$event, this.this$0, this.$monitorConfig, this.$result, continuation);
        nearbyC2RefreshHandler$refresh$1.L$0 = obj;
        return nearbyC2RefreshHandler$refresh$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler$refresh$1$2", f = "NearbyC2RefreshHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler$refresh$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C973600bKl $event;
        public final /* synthetic */ C972280bId $monitorConfig;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C972280bId c972280bId, C973600bKl c973600bKl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$monitorConfig = c972280bId;
            this.$event = c973600bKl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$monitorConfig, this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function1<C973600bKl, Unit> function1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C972280bId c972280bId = this.$monitorConfig;
                if (c972280bId != null && (function1 = c972280bId.LIZIZ) != null) {
                    function1.invoke(this.$event);
                    return Unit.INSTANCE;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x02a9, code lost:
    
        if (((java.util.List) r13) != null) goto L105;
     */
    /* JADX WARN: Path cross not found for [B:40:0x0164, B:42:0x016a], limit reached: 142 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02e9 A[Catch: all -> 0x032f, TryCatch #4 {all -> 0x032f, blocks: (B:104:0x0303, B:106:0x0307, B:111:0x0329, B:112:0x032b, B:99:0x02e1, B:93:0x02be, B:95:0x02c4, B:101:0x02e9, B:90:0x02a7, B:92:0x02ab, B:85:0x028f, B:77:0x0241, B:71:0x0216, B:73:0x021c, B:79:0x0249, B:54:0x01a7, B:56:0x01ad, B:64:0x01db, B:65:0x01ea, B:67:0x01f0, B:69:0x0203, B:70:0x0207), top: B:135:0x01a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0307 A[Catch: all -> 0x032f, TryCatch #4 {all -> 0x032f, blocks: (B:104:0x0303, B:106:0x0307, B:111:0x0329, B:112:0x032b, B:99:0x02e1, B:93:0x02be, B:95:0x02c4, B:101:0x02e9, B:90:0x02a7, B:92:0x02ab, B:85:0x028f, B:77:0x0241, B:71:0x0216, B:73:0x021c, B:79:0x0249, B:54:0x01a7, B:56:0x01ad, B:64:0x01db, B:65:0x01ea, B:67:0x01f0, B:69:0x0203, B:70:0x0207), top: B:135:0x01a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x034e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0376 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015e A[Catch: all -> 0x0331, TRY_ENTER, TryCatch #0 {all -> 0x0331, blocks: (B:7:0x001d, B:9:0x003a, B:11:0x004f, B:13:0x0068, B:15:0x0087, B:17:0x00b2, B:19:0x00d9, B:40:0x0164, B:43:0x016b, B:50:0x0185, B:52:0x0196, B:37:0x015e, B:110:0x0326), top: B:128:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ad A[Catch: all -> 0x032f, TryCatch #4 {all -> 0x032f, blocks: (B:104:0x0303, B:106:0x0307, B:111:0x0329, B:112:0x032b, B:99:0x02e1, B:93:0x02be, B:95:0x02c4, B:101:0x02e9, B:90:0x02a7, B:92:0x02ab, B:85:0x028f, B:77:0x0241, B:71:0x0216, B:73:0x021c, B:79:0x0249, B:54:0x01a7, B:56:0x01ad, B:64:0x01db, B:65:0x01ea, B:67:0x01f0, B:69:0x0203, B:70:0x0207), top: B:135:0x01a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01db A[Catch: all -> 0x032f, TRY_ENTER, TryCatch #4 {all -> 0x032f, blocks: (B:104:0x0303, B:106:0x0307, B:111:0x0329, B:112:0x032b, B:99:0x02e1, B:93:0x02be, B:95:0x02c4, B:101:0x02e9, B:90:0x02a7, B:92:0x02ab, B:85:0x028f, B:77:0x0241, B:71:0x0216, B:73:0x021c, B:79:0x0249, B:54:0x01a7, B:56:0x01ad, B:64:0x01db, B:65:0x01ea, B:67:0x01f0, B:69:0x0203, B:70:0x0207), top: B:135:0x01a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x021c A[Catch: all -> 0x032f, TryCatch #4 {all -> 0x032f, blocks: (B:104:0x0303, B:106:0x0307, B:111:0x0329, B:112:0x032b, B:99:0x02e1, B:93:0x02be, B:95:0x02c4, B:101:0x02e9, B:90:0x02a7, B:92:0x02ab, B:85:0x028f, B:77:0x0241, B:71:0x0216, B:73:0x021c, B:79:0x0249, B:54:0x01a7, B:56:0x01ad, B:64:0x01db, B:65:0x01ea, B:67:0x01f0, B:69:0x0203, B:70:0x0207), top: B:135:0x01a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0249 A[Catch: all -> 0x032f, TryCatch #4 {all -> 0x032f, blocks: (B:104:0x0303, B:106:0x0307, B:111:0x0329, B:112:0x032b, B:99:0x02e1, B:93:0x02be, B:95:0x02c4, B:101:0x02e9, B:90:0x02a7, B:92:0x02ab, B:85:0x028f, B:77:0x0241, B:71:0x0216, B:73:0x021c, B:79:0x0249, B:54:0x01a7, B:56:0x01ad, B:64:0x01db, B:65:0x01ea, B:67:0x01f0, B:69:0x0203, B:70:0x0207), top: B:135:0x01a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x028e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02c4 A[Catch: all -> 0x032f, TryCatch #4 {all -> 0x032f, blocks: (B:104:0x0303, B:106:0x0307, B:111:0x0329, B:112:0x032b, B:99:0x02e1, B:93:0x02be, B:95:0x02c4, B:101:0x02e9, B:90:0x02a7, B:92:0x02ab, B:85:0x028f, B:77:0x0241, B:71:0x0216, B:73:0x021c, B:79:0x0249, B:54:0x01a7, B:56:0x01ad, B:64:0x01db, B:65:0x01ea, B:67:0x01f0, B:69:0x0203, B:70:0x0207), top: B:135:0x01a7 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01cf -> B:133:0x01d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0240 -> B:77:0x0241). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x02e0 -> B:99:0x02e1). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler$refresh$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final Object invokeSuspend$doRefreshAsync(NearbyC2RefreshHandler.RefreshHandler<?, ?> refreshHandler, C973600bKl event, CoroutineScope coroutineScope, Continuation<? super Deferred<C972310bIg>> continuation) {
        boolean z;
        refreshHandler.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        C972350bIk<Data, ?> c972350bIk = refreshHandler.LIZ;
        c972350bIk.getClass();
        if (c972350bIk.LIZLLL.contains(event.LIZ) && c972350bIk.LJ.contains(event.LIZIZ)) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = refreshHandler.LJI.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2 ; NearbyC2RefreshHandler ;  - ");
        sb.append(refreshHandler.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canRefresh ; isSupportEvent : ");
        sb2.append(z);
        sb2.append(" ; isRefreshing : ");
        sb2.append(z2);
        CrashlyticsWrapper.log(strRelease, StringBuilderCache.release(sb2));
        if (!z || (z2 && !refreshHandler.LIZ(event))) {
            return CompletableDeferredKt.CompletableDeferred(new C972310bIg(refreshHandler.LIZIZ, Boxing.boxBoolean(true)));
        }
        return BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new NearbyC2RefreshHandler$refresh$1$doRefreshAsync$2(event, refreshHandler, null), 3, null);
    }
}
