package com.ss.android.ugc.aweme.poi.anchor.poi.recommend;

import X.C488301oU;
import X.C729810SdE;
import X.C729820SdF;
import com.ss.android.ugc.aweme.poi.IFrameExtractTool;
import com.ss.android.ugc.aweme.poi.anchor.recommend.IPoiFrameAPI;
import com.ss.android.ugc.aweme.poi.anchor.recommend.model.PoiFrameMediaSourceInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes10.dex */
public final class PoiFrameService implements IPoiFrameAPI {
    public static volatile PoiFrameService LIZLLL;
    public Disposable LIZ;
    public IFrameExtractTool LIZIZ;
    public Job LIZJ;

    public static PoiFrameService LIZIZ() {
        if (LIZLLL == null) {
            synchronized (PoiFrameService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PoiFrameService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.recommend.IPoiFrameAPI
    public final void cancelFrameTask(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Job job = this.LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ((HashMap) C729820SdF.LIZ).remove(creationId);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.poi.IFrameExtractTool> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$getFrameToolApi$1
            if (r0 == 0) goto L73
            r3 = r6
            com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$getFrameToolApi$1 r3 = (com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$getFrameToolApi$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L73
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 1
            if (r0 == 0) goto L2d
            if (r0 != r1) goto L7b
            java.lang.Object r0 = r3.L$0
            com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService r0 = (com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService) r0
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            com.ss.android.ugc.aweme.poi.IFrameExtractTool r2 = (com.ss.android.ugc.aweme.poi.IFrameExtractTool) r2
            if (r2 == 0) goto L79
            r0.LIZIZ = r2
            return r2
        L2d:
            kotlin.ResultKt.throwOnFailure(r2)
            com.ss.android.ugc.aweme.poi.IFrameExtractTool r0 = r5.LIZIZ
            if (r0 == 0) goto L35
            return r0
        L35:
            r3.L$0 = r5
            r3.label = r1
            kotlin.coroutines.SafeContinuation r2 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r3)
            r2.<init>(r0)
            com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive r1 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive.INSTANCE
            java.lang.Class<com.ss.android.ugc.aweme.poi.IFrameExtractTool> r0 = com.ss.android.ugc.aweme.poi.IFrameExtractTool.class
            com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask r1 = r1.loadService(r0)
            X.0SdG r0 = new X.0SdG
            r0.<init>()
            com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask r1 = r1.addOnSuccess(r0)
            X.0SdH r0 = new X.0SdH
            r0.<init>()
            X.1FlW r1 = r1.addOnFail(r0)
            java.lang.String r0 = "life_poi"
            r1.requireByUser(r0)
            java.lang.Object r2 = r2.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L6e
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r3)
        L6e:
            if (r2 != r4) goto L71
            return r4
        L71:
            r0 = r5
            goto L26
        L73:
            com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$getFrameToolApi$1 r3 = new com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$getFrameToolApi$1
            r3.<init>(r5, r6)
            goto L12
        L79:
            r2 = 0
            return r2
        L7b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$submitFrameTask$1", f = "PoiFrameService.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {57, 81, 97}, m = "invokeSuspend", n = {"configEndTime", "flowStartTime", "configEndTime", "frameConfig", "mediaInfoList", "flowStartTime", "frameExtractStartTime", "frameConfig", "mediaInfoList", "extractResult"}, s = {"L$0", "J$0", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2"})
    /* renamed from: com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$submitFrameTask$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $creationId;
        public final /* synthetic */ Map<String, Object> $mediaSourceInfoMap;
        public final /* synthetic */ List<PoiFrameMediaSourceInfo> $sourceInfoList;
        public final /* synthetic */ boolean $switchStatus;
        public long J$0;
        public long J$1;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public final /* synthetic */ PoiFrameService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, PoiFrameService poiFrameService, String str, Map<String, ? extends Object> map, List<PoiFrameMediaSourceInfo> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$switchStatus = z;
            this.this$0 = poiFrameService;
            this.$creationId = str;
            this.$mediaSourceInfoMap = map;
            this.$sourceInfoList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$switchStatus, this.this$0, this.$creationId, this.$mediaSourceInfoMap, this.$sourceInfoList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x02c0  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:188:0x0401  */
        /* JADX WARN: Removed duplicated region for block: B:203:0x049b  */
        /* JADX WARN: Removed duplicated region for block: B:213:0x050b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:234:0x057d  */
        /* JADX WARN: Removed duplicated region for block: B:236:0x058a  */
        /* JADX WARN: Removed duplicated region for block: B:249:0x05bc  */
        /* JADX WARN: Removed duplicated region for block: B:251:0x05d8  */
        /* JADX WARN: Removed duplicated region for block: B:252:0x05db  */
        /* JADX WARN: Removed duplicated region for block: B:253:0x05de  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0134  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r49) {
            /*
                Method dump skipped, instructions count: 1513
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.recommend.IPoiFrameAPI
    public final void LIZ(String creationId, Map<String, ? extends Object> creationInfoMap) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(creationInfoMap, "creationInfoMap");
        C729810SdE c729810SdELIZ = C729820SdF.LIZ(creationId);
        c729810SdELIZ.LIZIZ = C488301oU.LIZJ(creationInfoMap, MiPushMessage.KEY_TITLE);
        c729810SdELIZ.LIZJ = C488301oU.LIZJ(creationInfoMap, "auto_asr");
        c729810SdELIZ.LJ = C488301oU.LIZJ(creationInfoMap, "default_video_uri");
        c729810SdELIZ.LJFF = C488301oU.LIZ("is_image_album_style", creationInfoMap);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.recommend.IPoiFrameAPI
    public final void submitFrameTask(String creationId, boolean z, Map<String, ? extends Object> mediaSourceInfoMap, List<PoiFrameMediaSourceInfo> sourceInfoList) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(mediaSourceInfoMap, "mediaSourceInfoMap");
        Intrinsics.checkNotNullParameter(sourceInfoList, "sourceInfoList");
        Job job = this.LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LIZJ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(z, this, creationId, mediaSourceInfoMap, sourceInfoList, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendExtractResult$1
            if (r0 == 0) goto L8b
            r6 = r12
            com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendExtractResult$1 r6 = (com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendExtractResult$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8b
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r7 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r1 = 1
            if (r0 == 0) goto L5e
            if (r0 != r1) goto L91
            long r2 = r6.J$0
            java.lang.Object r9 = r6.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r0 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r7)
        L2a:
            com.ss.android.ugc.aweme.base.api.BaseResponse r7 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r7
            long r4 = java.lang.System.currentTimeMillis()
            if (r7 == 0) goto L5c
            int r6 = r7.status_code
        L34:
            long r4 = r4 - r2
            r0.getClass()
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "creation_id"
            r1.appendParam(r0, r9)
            java.lang.String r0 = "success"
            r1.appendParam(r0, r6)
            java.lang.String r0 = "duration"
            r1.appendParam(r0, r4)
            java.util.Map r1 = r1.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "local_life_creation_send_server_request"
            X.C1002310c54.LIZJ(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5c:
            r6 = -1
            goto L34
        L5e:
            kotlin.ResultKt.throwOnFailure(r7)
            X.0SdE r0 = X.C729820SdF.LIZ(r9)
            r0.LIZLLL = r10
            java.lang.String r0 = "recognition_successful_frame_extraction"
            X.C1002310c54.LIZJ(r0, r11)
            long r2 = java.lang.System.currentTimeMillis()
            r6.L$0 = r8
            r6.L$1 = r9
            r6.J$0 = r2
            r6.label = r1
            kotlinx.coroutines.CoroutineDispatcher r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendPoiFrameResult$2 r1 = new com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendPoiFrameResult$2
            r0 = 0
            r1.<init>(r8, r9, r10, r0)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r4, r1, r6)
            if (r7 != r5) goto L89
            return r5
        L89:
            r0 = r8
            goto L2a
        L8b:
            com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendExtractResult$1 r6 = new com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendExtractResult$1
            r6.<init>(r8, r12)
            goto L12
        L91:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService.LIZLLL(java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
