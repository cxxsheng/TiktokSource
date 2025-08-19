package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C1793080weV;
import X.C2382131I6u;
import X.C415120G9j;
import X.C501180JeL;
import X.C694510R5y;
import X.InterfaceC524430Kak;
import cn.ever.cloud.sdk.EverCloudSdk;
import cn.ever.cloud.sdk.api.UploadApi;
import cn.ever.cloud.sdk.entity.EcMedia;
import cn.ever.cloud.sdk.entity.EcTask;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import cn.ever.cloud.sdk.entity.EcTaskProgress;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes49.dex */
public final class CloudAlbumInnerService {
    public static final CloudAlbumInnerService LJII;
    public static final String LJIIIIZZ;
    public EverCloudSdk LIZ;
    public final ConcurrentHashMap<String, InterfaceC524430Kak> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Long, Job> LIZJ = new ConcurrentHashMap<>();
    public final HashMap<String, Integer> LIZLLL = new HashMap<>();
    public final ConcurrentHashSet<Integer> LJ = new ConcurrentHashSet<>();
    public final C1793080weV LJFF = new C1793080weV(-1);
    public final Map<Long, C694510R5y<Unit>> LJI = new LinkedHashMap();

    static {
        C2382131I6u.LIZ.getClass();
        LJII = C2382131I6u.LIZIZ;
        LJIIIIZZ = Reflection.getOrCreateKotlinClass(C2382131I6u.class).getSimpleName();
    }

    public final Flow<EcTaskItem> LJ() {
        UploadApi uploadApi;
        EverCloudSdk everCloudSdk = this.LIZ;
        if (everCloudSdk != null && (uploadApi = everCloudSdk.getUploadApi()) != null) {
            return uploadApi.getItemState();
        }
        return null;
    }

    public final boolean LJJI(int i) {
        return this.LJ.remove(Integer.valueOf(i));
    }

    public final Flow<EcTask> LJFF(long j) {
        UploadApi uploadApi;
        EverCloudSdk everCloudSdk = this.LIZ;
        if (everCloudSdk != null && (uploadApi = everCloudSdk.getUploadApi()) != null) {
            return uploadApi.getTaskState(String.valueOf(j));
        }
        return null;
    }

    public final void LJIIZILJ(long j) {
        Map<Long, C694510R5y<Unit>> map = this.LJI;
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object c694510R5y = linkedHashMap.get(lValueOf);
        if (c694510R5y == null) {
            c694510R5y = new C694510R5y();
            linkedHashMap.put(lValueOf, c694510R5y);
        }
        ((C694510R5y) c694510R5y).LJFF(Unit.INSTANCE);
    }

    public final void LJJIFFI(EverCloudSdk everCloudSdk) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ);
        sb.append(" init: sdk = ");
        sb.append(everCloudSdk);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        this.LIZ = everCloudSdk;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new CloudAlbumInnerService$addItemStateListenerForMob$1(this, null), 3, null);
    }

    public final Object LJJII(ContinuationImpl continuationImpl) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        if (this.LIZ != null) {
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            safeContinuation.resumeWith(unit);
        } else {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 225));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAlbumChangeObserver$1
            if (r0 == 0) goto L4b
            r4 = r6
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAlbumChangeObserver$1 r4 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAlbumChangeObserver$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L38
            if (r1 != r0) goto L51
            java.lang.Object r1 = r4.L$1
            java.lang.Long r1 = (java.lang.Long) r1
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService r0 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService) r0
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            cn.ever.cloud.sdk.EverCloudSdk r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            cn.ever.cloud.sdk.api.AlbumApi r0 = r0.getAlbumApi()
            kotlinx.coroutines.flow.Flow r0 = r0.albumChanges(r1)
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r1 = 0
            r4.L$1 = r1
            r4.label = r0
            java.lang.Object r0 = r5.LJJII(r4)
            if (r0 != r2) goto L49
            return r2
        L49:
            r0 = r5
            goto L2a
        L4b:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAlbumChangeObserver$1 r4 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$addAlbumChangeObserver$1
            r4.<init>(r5, r6)
            goto L12
        L51:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIZI(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$pauseDownload$1
            if (r0 == 0) goto L7a
            r4 = r6
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$pauseDownload$1 r4 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$pauseDownload$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7a
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L64
            if (r0 != r1) goto L80
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            cn.ever.cloud.sdk.entity.Result r3 = (cn.ever.cloud.sdk.entity.Result) r3
            if (r3 == 0) goto L61
            java.lang.Throwable r2 = r3.exceptionOrNull()
            if (r2 == 0) goto L61
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIIIIZZ
            r1.append(r0)
            java.lang.String r0 = " [pauseDownload:] failed msg : "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = " code : "
            r1.append(r0)
            java.lang.Integer r0 = X.C527740Kg5.LIZ(r2)
            r1.append(r0)
            java.lang.String r0 = "  trace : "
            r1.append(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C501180JeL.LIZIZ(r0)
        L61:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L64:
            kotlin.ResultKt.throwOnFailure(r3)
            cn.ever.cloud.sdk.EverCloudSdk r0 = r5.LIZ
            if (r0 == 0) goto L61
            cn.ever.cloud.sdk.api.DownloadApi r0 = r0.getDownloadApi()
            if (r0 == 0) goto L61
            r4.label = r1
            java.lang.Object r3 = r0.pauseAll(r1, r4)
            if (r3 != r2) goto L22
            return r2
        L7a:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$pauseDownload$1 r4 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$pauseDownload$1
            r4.<init>(r5, r6)
            goto L12
        L80:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIIZI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIJL(kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Long, java.lang.Long>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$storage$1
            if (r0 == 0) goto L97
            r5 = r9
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$storage$1 r5 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$storage$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L97
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r7 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 3
            r2 = 2
            r1 = 1
            r3 = 0
            if (r0 == 0) goto L53
            if (r0 == r1) goto L4b
            if (r0 == r2) goto L7a
            if (r0 != r4) goto L9e
            kotlin.ResultKt.throwOnFailure(r7)
        L29:
            cn.ever.cloud.sdk.entity.Result r7 = (cn.ever.cloud.sdk.entity.Result) r7
            if (r7 == 0) goto L4a
            java.lang.Object r4 = r7.getOrNull()
            cn.ever.cloud.sdk.entity.EcStorage r4 = (cn.ever.cloud.sdk.entity.EcStorage) r4
            if (r4 == 0) goto L4a
            kotlin.Pair r3 = new kotlin.Pair
            long r0 = r4.getUsage()
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            long r0 = r4.getQuota()
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r3.<init>(r2, r0)
        L4a:
            return r3
        L4b:
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService r0 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L81
        L53:
            kotlin.ResultKt.throwOnFailure(r7)
            cn.ever.cloud.sdk.EverCloudSdk r0 = r8.LIZ
            if (r0 != 0) goto L65
            r5.L$0 = r8
            r5.label = r1
            java.lang.Object r0 = r8.LJJII(r5)
            if (r0 != r6) goto L78
            return r6
        L65:
            cn.ever.cloud.sdk.api.SyncApi r0 = r0.getSyncApi()
            if (r0 == 0) goto L78
            r5.L$0 = r8
            r5.label = r2
            java.lang.Object r0 = r0.triggerSync(r5)
            if (r0 != r6) goto L76
            return r6
        L76:
            r0 = r8
            goto L81
        L78:
            r0 = r8
            goto L81
        L7a:
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService r0 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService) r0
            kotlin.ResultKt.throwOnFailure(r7)
        L81:
            cn.ever.cloud.sdk.EverCloudSdk r0 = r0.LIZ
            if (r0 == 0) goto L4a
            cn.ever.cloud.sdk.api.UserApi r1 = r0.getUserApi()
            if (r1 == 0) goto L4a
            r5.L$0 = r3
            r5.label = r4
            r0 = 0
            java.lang.Object r7 = r1.storage(r0, r5)
            if (r7 != r6) goto L29
            return r6
        L97:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$storage$1 r5 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$storage$1
            r5.<init>(r8, r9)
            goto L12
        L9e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIJL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object LJJIJLIJ(List list, Function function) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(list, function));
            Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
            return arrayListNewArrayList;
        }
        return new ArrayList();
    }

    public final void LJIJI(long j, Job job) {
        Job job2;
        Intrinsics.checkNotNullParameter(job, "job");
        if (this.LIZJ.contains(Long.valueOf(j)) && (job2 = this.LIZJ.get(Long.valueOf(j))) != null && job2.isActive()) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.LIZJ.put(Long.valueOf(j), job);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(long r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$cancelDownload$1
            if (r0 == 0) goto L7e
            r4 = r8
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$cancelDownload$1 r4 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$cancelDownload$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L64
            if (r0 != r2) goto L84
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            cn.ever.cloud.sdk.entity.Result r1 = (cn.ever.cloud.sdk.entity.Result) r1
            if (r1 == 0) goto L61
            java.lang.Throwable r2 = r1.exceptionOrNull()
            if (r2 == 0) goto L61
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIIIIZZ
            r1.append(r0)
            java.lang.String r0 = " [cancelDownload:] failed msg : "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = " code : "
            r1.append(r0)
            java.lang.Integer r0 = X.C527740Kg5.LIZ(r2)
            r1.append(r0)
            java.lang.String r0 = "  trace : "
            r1.append(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C501180JeL.LIZIZ(r0)
        L61:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L64:
            kotlin.ResultKt.throwOnFailure(r1)
            cn.ever.cloud.sdk.EverCloudSdk r0 = r5.LIZ
            if (r0 == 0) goto L61
            cn.ever.cloud.sdk.api.DownloadApi r1 = r0.getDownloadApi()
            if (r1 == 0) goto L61
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r4.label = r2
            java.lang.Object r1 = r1.cancel(r0, r4)
            if (r1 != r3) goto L22
            return r3
        L7e:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$cancelDownload$1 r4 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$cancelDownload$1
            r4.<init>(r5, r8)
            goto L12
        L84:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIIJJI(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIL(java.util.List<java.lang.String> r6, kotlin.coroutines.Continuation<? super java.util.List<cn.ever.cloud.sdk.entity.EcAsset>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getAssetsById$1
            if (r0 == 0) goto L20
            r4 = r7
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getAssetsById$1 r4 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getAssetsById$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 != r1) goto L26
            goto L44
        L20:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getAssetsById$1 r4 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getAssetsById$1
            r4.<init>(r5, r7)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            cn.ever.cloud.sdk.EverCloudSdk r0 = r5.LIZ     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L86
            cn.ever.cloud.sdk.api.AssetApi r0 = r0.getAssetApi()     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L86
            r4.label = r1     // Catch: java.lang.Throwable -> L52
            java.lang.Object r3 = r0.getAssetInfo(r6, r4)     // Catch: java.lang.Throwable -> L52
            if (r3 != r2) goto L47
            return r2
        L44:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L52
        L47:
            cn.ever.cloud.sdk.entity.Result r3 = (cn.ever.cloud.sdk.entity.Result) r3     // Catch: java.lang.Throwable -> L52
            if (r3 == 0) goto L86
            java.lang.Object r0 = cn.ever.cloud.sdk.entity.ResultKt.getOrThrow(r3)     // Catch: java.lang.Throwable -> L52
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L52
            return r0
        L52:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.mem1.clo2.fou.clo11"
            java.lang.String r2 = "gassbid"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIIIIZZ
            r1.append(r0)
            java.lang.String r0 = " [getAssetsById:] failed msg: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = " code: "
            r1.append(r0)
            java.lang.Integer r0 = X.C527740Kg5.LIZ(r4)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C501180JeL.LIZIZ(r0)
        L86:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIL(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(java.lang.String r7, kotlin.jvm.functions.Function2<? super java.lang.Throwable, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumIdInValid$1
            if (r0 == 0) goto L49
            r5 = r9
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumIdInValid$1 r5 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumIdInValid$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L49
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L27
            if (r0 != r3) goto L4f
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L27:
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = 0
            if (r7 == 0) goto L38
            int r0 = r7.length()
            if (r0 == 0) goto L38
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r0
        L38:
            kotlinx.coroutines.android.HandlerDispatcher r2 = X.C0MDU.LIZ
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumIdInValid$2 r1 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumIdInValid$2
            r0 = 0
            r1.<init>(r8, r0)
            r5.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r0 != r4) goto L22
            return r4
        L49:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumIdInValid$1 r5 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumIdInValid$1
            r5.<init>(r6, r9)
            goto L12
        L4f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJII(java.lang.String, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIL(java.lang.String r9, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r10, kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadApiNotIntOrAlbumIdInvalid$1
            if (r0 == 0) goto L7b
            r5 = r11
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadApiNotIntOrAlbumIdInvalid$1 r5 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadApiNotIntOrAlbumIdInvalid$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7b
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 3
            r6 = 2
            r3 = 1
            if (r0 == 0) goto L45
            if (r0 == r3) goto L35
            if (r0 == r6) goto La5
            if (r0 != r7) goto L87
            kotlin.ResultKt.throwOnFailure(r2)
        L28:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L81
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L35:
            java.lang.Object r10 = r5.L$2
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Object r9 = r5.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService r1 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService) r1
            kotlin.ResultKt.throwOnFailure(r2)
            goto L5c
        L45:
            kotlin.ResultKt.throwOnFailure(r2)
            cn.ever.cloud.sdk.EverCloudSdk r0 = r8.LIZ
            if (r0 != 0) goto L5b
            r5.L$0 = r8
            r5.L$1 = r9
            r5.L$2 = r10
            r5.label = r3
            java.lang.Object r0 = r8.LJJII(r5)
            if (r0 != r4) goto L5b
            return r4
        L5b:
            r1 = r8
        L5c:
            cn.ever.cloud.sdk.EverCloudSdk r0 = r1.LIZ
            r2 = 0
            if (r0 == 0) goto L8f
            cn.ever.cloud.sdk.api.UploadApi r0 = r0.getUploadApi()
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadApiNotIntOrAlbumIdInvalid$3 r0 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadApiNotIntOrAlbumIdInvalid$3
            r0.<init>(r10, r2)
            r5.L$0 = r2
            r5.L$1 = r2
            r5.L$2 = r2
            r5.label = r7
            java.lang.Object r2 = r1.LJII(r9, r0, r5)
            if (r2 != r4) goto L28
            return r4
        L7b:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadApiNotIntOrAlbumIdInvalid$1 r5 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadApiNotIntOrAlbumIdInvalid$1
            r5.<init>(r8, r11)
            goto L12
        L81:
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8f:
            kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDU.LIZ
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadApiNotIntOrAlbumIdInvalid$2 r0 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadApiNotIntOrAlbumIdInvalid$2
            r0.<init>(r10, r2)
            r5.L$0 = r2
            r5.L$1 = r2
            r5.L$2 = r2
            r5.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto La8
            return r4
        La5:
            kotlin.ResultKt.throwOnFailure(r2)
        La8:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIL(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIZ(kotlin.jvm.functions.Function0<kotlin.Unit> r11, final kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIIZ(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIJIIJIL(kotlin.jvm.functions.Function0<kotlin.Unit> r11, final kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIJIIJIL(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LIZLLL(long j, List<EcMedia> ecMedias, Function2<? super List<String>, ? super Continuation<? super Unit>, ? extends Object> onSuccess, Function2<? super Pair<? extends InnerUploadErr, ? extends Throwable>, ? super Continuation<? super Unit>, ? extends Object> onFailure) {
        Intrinsics.checkNotNullParameter(ecMedias, "ecMedias");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, CoroutineStart.LAZY, new CloudAlbumInnerService$addAssetsToAlbum$uploadJob$1(this, j, ecMedias, onSuccess, onFailure, null), 1, null);
        LJIJI(j, jobLaunch$default);
        jobLaunch$default.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(boolean r9, kotlin.jvm.functions.Function2 r10, java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$1
            if (r0 == 0) goto L81
            r5 = r12
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$1 r5 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L81
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 3
            r6 = 2
            r3 = 1
            if (r0 == 0) goto L47
            if (r0 == r3) goto L35
            if (r0 == r6) goto Lab
            if (r0 != r7) goto L87
            kotlin.ResultKt.throwOnFailure(r2)
        L28:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L8f
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L35:
            boolean r9 = r5.Z$0
            java.lang.Object r10 = r5.L$2
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            java.lang.Object r11 = r5.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService r1 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService) r1
            kotlin.ResultKt.throwOnFailure(r2)
            goto L60
        L47:
            kotlin.ResultKt.throwOnFailure(r2)
            cn.ever.cloud.sdk.EverCloudSdk r0 = r8.LIZ
            if (r0 != 0) goto L5f
            r5.L$0 = r8
            r5.L$1 = r11
            r5.L$2 = r10
            r5.Z$0 = r9
            r5.label = r3
            java.lang.Object r0 = r8.LJJII(r5)
            if (r0 != r4) goto L5f
            return r4
        L5f:
            r1 = r8
        L60:
            cn.ever.cloud.sdk.EverCloudSdk r0 = r1.LIZ
            r2 = 0
            if (r0 == 0) goto L95
            cn.ever.cloud.sdk.api.AlbumApi r0 = r0.getAlbumApi()
            if (r0 == 0) goto L95
            if (r9 == 0) goto L8f
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3 r0 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$3
            r0.<init>(r10, r2)
            r5.L$0 = r2
            r5.L$1 = r2
            r5.L$2 = r2
            r5.label = r7
            java.lang.Object r2 = r1.LJII(r11, r0, r5)
            if (r2 != r4) goto L28
            return r4
        L81:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$1 r5 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$1
            r5.<init>(r8, r12)
            goto L12
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8f:
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L95:
            kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDU.LIZ
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$2 r0 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$albumApiNotInitOrAlbumIdInvalid$2
            r0.<init>(r10, r2)
            r5.L$0 = r2
            r5.L$1 = r2
            r5.L$2 = r2
            r5.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto Lae
            return r4
        Lab:
            kotlin.ResultKt.throwOnFailure(r2)
        Lae:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJI(boolean, kotlin.jvm.functions.Function2, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(boolean r9, kotlin.jvm.functions.Function2 r10, java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$assetApiNotInitOrAlbumIdInvalid$1
            if (r0 == 0) goto L81
            r5 = r12
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$assetApiNotInitOrAlbumIdInvalid$1 r5 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$assetApiNotInitOrAlbumIdInvalid$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L81
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 3
            r6 = 2
            r3 = 1
            if (r0 == 0) goto L47
            if (r0 == r3) goto L35
            if (r0 == r6) goto Lab
            if (r0 != r7) goto L87
            kotlin.ResultKt.throwOnFailure(r2)
        L28:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L8f
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L35:
            boolean r9 = r5.Z$0
            java.lang.Object r10 = r5.L$2
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            java.lang.Object r11 = r5.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService r1 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService) r1
            kotlin.ResultKt.throwOnFailure(r2)
            goto L60
        L47:
            kotlin.ResultKt.throwOnFailure(r2)
            cn.ever.cloud.sdk.EverCloudSdk r0 = r8.LIZ
            if (r0 != 0) goto L5f
            r5.L$0 = r8
            r5.L$1 = r11
            r5.L$2 = r10
            r5.Z$0 = r9
            r5.label = r3
            java.lang.Object r0 = r8.LJJII(r5)
            if (r0 != r4) goto L5f
            return r4
        L5f:
            r1 = r8
        L60:
            cn.ever.cloud.sdk.EverCloudSdk r0 = r1.LIZ
            r2 = 0
            if (r0 == 0) goto L95
            cn.ever.cloud.sdk.api.AssetApi r0 = r0.getAssetApi()
            if (r0 == 0) goto L95
            if (r9 == 0) goto L8f
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$assetApiNotInitOrAlbumIdInvalid$3 r0 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$assetApiNotInitOrAlbumIdInvalid$3
            r0.<init>(r10, r2)
            r5.L$0 = r2
            r5.L$1 = r2
            r5.L$2 = r2
            r5.label = r7
            java.lang.Object r2 = r1.LJII(r11, r0, r5)
            if (r2 != r4) goto L28
            return r4
        L81:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$assetApiNotInitOrAlbumIdInvalid$1 r5 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$assetApiNotInitOrAlbumIdInvalid$1
            r5.<init>(r8, r12)
            goto L12
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8f:
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L95:
            kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDU.LIZ
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$assetApiNotInitOrAlbumIdInvalid$2 r0 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$assetApiNotInitOrAlbumIdInvalid$2
            r0.<init>(r10, r2)
            r5.L$0 = r2
            r5.L$1 = r2
            r5.L$2 = r2
            r5.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto Lae
            return r4
        Lab:
            kotlin.ResultKt.throwOnFailure(r2)
        Lae:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIIIIZZ(boolean, kotlin.jvm.functions.Function2, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILIIL(com.ss.android.ugc.aweme.services.social.memories.cloudalbum.AlbumFlag r10, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r11, kotlin.jvm.functions.Function2<? super kotlin.Pair<? extends com.ss.android.ugc.aweme.memories.cloudalbum.foundation.InnerUploadErr, ? extends java.lang.Throwable>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIILIIL(com.ss.android.ugc.aweme.services.social.memories.cloudalbum.AlbumFlag, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJ(java.util.List<java.lang.String> r6, kotlin.jvm.functions.Function1<? super java.util.List<cn.ever.cloud.sdk.entity.EcVideoInfo>, kotlin.Unit> r7, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getVideoInfo$1
            if (r0 == 0) goto La8
            r4 = r9
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getVideoInfo$1 r4 = (com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getVideoInfo$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La8
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L81
            if (r0 != r1) goto Laf
            java.lang.Object r8 = r4.L$2
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r7 = r4.L$1
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            cn.ever.cloud.sdk.entity.Result r3 = (cn.ever.cloud.sdk.entity.Result) r3
            boolean r0 = r3.isSuccess()
            if (r0 == 0) goto L40
            java.lang.Object r1 = r3.getValue()
            java.util.List r1 = (java.util.List) r1
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
            r7.invoke(r0)
        L40:
            java.lang.Throwable r2 = r3.exceptionOrNull()
            if (r2 == 0) goto L7e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIIIIZZ
            r1.append(r0)
            java.lang.String r0 = "  getVideoInfo failed msg : "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = " code : "
            r1.append(r0)
            java.lang.Integer r0 = X.C527740Kg5.LIZ(r2)
            r1.append(r0)
            java.lang.String r0 = "  trace : "
            r1.append(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C501180JeL.LIZIZ(r0)
            r8.invoke(r2)
        L7e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L81:
            kotlin.ResultKt.throwOnFailure(r3)
            cn.ever.cloud.sdk.EverCloudSdk r0 = r5.LIZ
            if (r0 == 0) goto L9d
            cn.ever.cloud.sdk.api.AssetApi r0 = r0.getAssetApi()
            if (r0 == 0) goto L9d
            r4.L$0 = r5
            r4.L$1 = r7
            r4.L$2 = r8
            r4.label = r1
            java.lang.Object r3 = r0.getVideoInfo(r6, r4)
            if (r3 != r2) goto L2a
            return r2
        L9d:
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "AssetApi is null"
            r1.<init>(r0)
            r8.invoke(r1)
            goto L7e
        La8:
            com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getVideoInfo$1 r4 = new com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getVideoInfo$1
            r4.<init>(r5, r9)
            goto L12
        Laf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJ(java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(java.lang.String r10, final kotlin.jvm.functions.Function1 r11, kotlin.jvm.functions.Function0 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIIIZ(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(long r11, kotlin.jvm.functions.Function0<kotlin.Unit> r13, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIIJ(long, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIL(java.lang.String r10, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r11, kotlin.jvm.functions.Function2<? super kotlin.Pair<? extends com.ss.android.ugc.aweme.memories.cloudalbum.foundation.InnerUploadErr, ? extends java.lang.Throwable>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIIL(java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILL(java.lang.Long r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIILL(java.lang.Long, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJ(long r11, kotlin.jvm.functions.Function1<? super cn.ever.cloud.sdk.entity.EcAlbum, kotlin.Unit> r13, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIJJ(long, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIJ(java.lang.String r10, final kotlin.jvm.functions.Function1 r11, kotlin.jvm.functions.Function0 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIJ(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(long r11, java.util.List<cn.ever.cloud.sdk.entity.EcMedia> r13, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r14, kotlin.jvm.functions.Function2<? super kotlin.Pair<? extends com.ss.android.ugc.aweme.memories.cloudalbum.foundation.InnerUploadErr, ? extends java.lang.Throwable>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LIZ(long, java.util.List, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(long r11, java.util.List<cn.ever.cloud.sdk.entity.EcMedia> r13, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r14, kotlin.jvm.functions.Function2<? super kotlin.Pair<? extends com.ss.android.ugc.aweme.memories.cloudalbum.foundation.InnerUploadErr, ? extends java.lang.Throwable>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LIZIZ(long, java.util.List, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILLIIL(java.lang.Long r12, java.util.List<java.lang.String> r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIILLIIL(java.lang.Long, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIJZLJL(long r10, java.lang.String r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIIJZLJL(long, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIJIIJI(java.lang.Long r11, java.lang.String r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIJIIJI(java.lang.Long, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIJIL(java.lang.String r11, java.util.List<java.lang.String> r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, final kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIJIL(java.lang.String, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0198 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(java.lang.String r15, java.lang.String r16, byte[] r17, kotlin.jvm.functions.Function1<? super java.io.File, kotlin.Unit> r18, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIILJJIL(java.lang.String, java.lang.String, byte[], kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJLI(long r10, java.lang.String r12, int r13, kotlin.jvm.functions.Function1<? super X.C540900L3d, kotlin.Unit> r14, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIJJLI(long, java.lang.String, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIJ(java.util.List<kotlin.Pair<X.C528780Khl, java.lang.Long>> r26, java.lang.String r27, int r28, long r29, int r31, kotlin.jvm.functions.Function3<? super cn.ever.cloud.sdk.entity.EcTask, ? super cn.ever.cloud.sdk.entity.EcTaskItem, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r32, kotlin.coroutines.Continuation<? super kotlin.Unit> r33) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIIJ(java.util.List, java.lang.String, int, long, int, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIZ(kotlin.Pair r22, java.util.List r23, X.C0MCX r24, com.ss.android.ugc.aweme.memories.cloudalbum.foundation.AlbumType r25, java.lang.String r26, kotlin.jvm.functions.Function1 r27, kotlin.jvm.functions.Function1 r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJJIZ(kotlin.Pair, java.util.List, X.0MCX, com.ss.android.ugc.aweme.memories.cloudalbum.foundation.AlbumType, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x037a A[LOOP:0: B:79:0x0374->B:81:0x037a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0455 A[LOOP:2: B:94:0x044f->B:96:0x0455, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04aa A[RETURN] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJ(kotlinx.coroutines.CoroutineScope r53, java.io.File r54, kotlinx.coroutines.sync.Mutex r55, X.C527570Kfo r56, long r57, java.util.List<X.C528780Khl> r59, kotlin.jvm.functions.Function3<? super cn.ever.cloud.sdk.entity.EcTask, ? super cn.ever.cloud.sdk.entity.EcTaskItem, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r60, kotlin.coroutines.Continuation<? super kotlin.Unit> r61) {
        /*
            Method dump skipped, instructions count: 1212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService.LJIJ(kotlinx.coroutines.CoroutineScope, java.io.File, kotlinx.coroutines.sync.Mutex, X.0Kfo, long, java.util.List, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object LJJIII(List list, String str, int i, int i2, long j, long j2, int i3, Function3 function3, Continuation continuation) {
        Object objInvoke = function3.invoke(new EcTask(str, 2, i3, new EcTaskProgress(CollectionsKt__CollectionsKt.emptyList(), list.size(), i, i2, Boxing.boxLong(j), Boxing.boxLong(j2)), list, null, null), null, continuation);
        if (objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objInvoke;
        }
        return Unit.INSTANCE;
    }
}
