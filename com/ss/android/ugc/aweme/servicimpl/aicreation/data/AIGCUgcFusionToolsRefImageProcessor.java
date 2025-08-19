package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import X.C418430GMc;
import X.C418440GMd;
import X.C540660L2f;
import android.app.Activity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsRefImageProcessor {
    public final Activity LIZ;
    public final CoroutineScope LIZIZ;
    public final AIGCUgcFusionToolsImageUploader LIZJ;
    public final ConcurrentHashMap<String, C418440GMd> LIZLLL;
    public final ConcurrentHashMap<String, Deferred<Pair<String, String>>> LJ;
    public final ConcurrentHashMap<String, Deferred<Pair<String, String>>> LJFF;
    public final ConcurrentHashMap<String, Deferred<Triple<String, String, String>>> LJI;
    public final ConcurrentHashMap<String, Deferred<C418430GMc>> LJII;

    public static String LIZ(AigcRemoteRefImageResource aigcRemoteRefImageResource) {
        List<String> urlListImpl;
        String str;
        if (aigcRemoteRefImageResource == null) {
            return null;
        }
        UrlStruct url = aigcRemoteRefImageResource.getUrl();
        if (url != null && (urlListImpl = url.getUrlListImpl()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlListImpl)) != null && !StringsKt__StringsKt.isBlank(str)) {
            return str;
        }
        List<String> effectCoverUrlList = aigcRemoteRefImageResource.getEffectCoverUrlList();
        if (effectCoverUrlList == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) effectCoverUrlList);
    }

    public static int[] LIZIZ(String str) {
        if (str == null) {
            return new int[]{0, 0};
        }
        int[] iArrLIZLLL = C540660L2f.LIZLLL(str);
        if (iArrLIZLLL == null) {
            return new int[]{0, 0};
        }
        return iArrLIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[PHI: r1
      0x0026: PHI (r1v9 java.lang.Object) = (r1v6 java.lang.Object), (r1v0 java.lang.Object) binds: [B:32:0x0088, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r9, kotlin.coroutines.Continuation<? super kotlin.Triple<java.lang.String, java.lang.String, java.lang.String>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$1
            if (r0 == 0) goto L8b
            r7 = r10
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$1 r7 = (com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8b
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 2
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L31
            if (r0 == r4) goto L27
            if (r0 != r5) goto L91
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            return r1
        L27:
            java.lang.Object r2 = r7.L$1
            java.lang.Object r0 = r7.L$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor r0 = (com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L77
        L31:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r0 = r9.getUri()
            if (r0 == 0) goto L4e
            int r0 = r0.length()
            if (r0 == 0) goto L4e
            kotlin.Triple r2 = new kotlin.Triple
            java.lang.String r1 = r9.getUri()
            java.lang.String r0 = r9.getUri()
            r2.<init>(r1, r0, r3)
            return r2
        L4e:
            java.lang.String r2 = LIZ(r9)
            if (r2 != 0) goto L5a
            kotlin.Triple r0 = new kotlin.Triple
            r0.<init>(r3, r3, r3)
            return r0
        L5a:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Deferred<kotlin.Triple<java.lang.String, java.lang.String, java.lang.String>>> r0 = r8.LJI
            java.lang.Object r1 = r0.get(r2)
            kotlinx.coroutines.Deferred r1 = (kotlinx.coroutines.Deferred) r1
            if (r1 != 0) goto L7e
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1 r0 = new com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$fixRemoteRefImageUri1080PJob$1
            r0.<init>(r2, r8, r3)
            r7.L$0 = r8
            r7.L$1 = r2
            r7.label = r4
            java.lang.Object r1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r7)
            if (r1 != r6) goto L76
            return r6
        L76:
            r0 = r8
        L77:
            kotlinx.coroutines.Deferred r1 = (kotlinx.coroutines.Deferred) r1
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Deferred<kotlin.Triple<java.lang.String, java.lang.String, java.lang.String>>> r0 = r0.LJI
            r0.put(r2, r1)
        L7e:
            r7.L$0 = r3
            r7.L$1 = r3
            r7.label = r5
            java.lang.Object r1 = r1.await(r7)
            if (r1 != r6) goto L26
            return r6
        L8b:
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$1 r7 = new com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUri1080P$1
            r7.<init>(r8, r10)
            goto L12
        L91:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor.LJI(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public AIGCUgcFusionToolsRefImageProcessor(Activity activity, LifecycleCoroutineScope lifecycleScope, AIGCUgcFusionToolsImageUploader uploader) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        this.LIZ = activity;
        this.LIZIZ = lifecycleScope;
        this.LIZJ = uploader;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = new ConcurrentHashMap<>();
        this.LJII = new ConcurrentHashMap<>();
    }

    public final Object LJII(AigcRefImageResource aigcRefImageResource, boolean z, Continuation<? super C418440GMd> continuation) {
        Object objLJFF = null;
        if (aigcRefImageResource == null) {
            return null;
        }
        if (aigcRefImageResource.getType() == AigcRefImageResource.Type.Local && aigcRefImageResource.getLocalResource() != null) {
            return LIZLLL(aigcRefImageResource.getLocalResource(), z, continuation);
        }
        if (aigcRefImageResource.getType() == AigcRefImageResource.Type.Remote && aigcRefImageResource.getRemoteResource() != null && (objLJFF = LJFF(aigcRefImageResource.getRemoteResource(), z, continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJFF;
        }
        return objLJFF;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource r15, boolean r16, kotlin.coroutines.Continuation<? super X.C418440GMd> r17) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor.LIZLLL(com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[PHI: r1
      0x0029: PHI (r1v12 java.lang.Object) = (r1v9 java.lang.Object), (r1v0 java.lang.Object) binds: [B:60:0x00f9, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r15, java.lang.String r16, kotlin.coroutines.Continuation<? super X.C418430GMc> r17) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor.LJIIIIZZ(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r21, boolean r22, kotlin.coroutines.Continuation<? super X.C418440GMd> r23) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor.LJFF(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0211 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[PHI: r4
      0x0060: PHI (r4v7 java.lang.Integer) = (r4v4 java.lang.Integer), (r4v9 java.lang.Integer) binds: [B:68:0x00f4, B:23:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r25, java.lang.String r26, kotlin.coroutines.Continuation<? super X.C418430GMc> r27) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor.LJIIIZ(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r6, com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r7, java.lang.String r8, kotlin.coroutines.Continuation<? super X.C418440GMd> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getDefaultRefImageUploadInfo$1
            if (r0 == 0) goto L48
            r4 = r9
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getDefaultRefImageUploadInfo$1 r4 = (com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getDefaultRefImageUploadInfo$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L48
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L3a
            if (r1 != r0) goto L4e
            java.lang.Object r6 = r4.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            org.json.JSONObject r0 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(r3)
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.0GMd r1 = new X.0GMd
            r0 = 2
            r1.<init>(r6, r2, r0)
            return r1
        L3a:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r6
            r4.label = r0
            java.lang.Object r3 = r5.LJIIIZ(r7, r8, r4)
            if (r3 != r2) goto L26
            return r2
        L48:
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getDefaultRefImageUploadInfo$1 r4 = new com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getDefaultRefImageUploadInfo$1
            r4.<init>(r5, r9)
            goto L12
        L4e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor.LIZJ(java.lang.String, com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r12, java.lang.String r13, X.C418430GMc r14, kotlin.coroutines.Continuation<? super int[]> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRefImageWidthAndHeight$1
            if (r0 == 0) goto Lb3
            r10 = r15
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRefImageWidthAndHeight$1 r10 = (com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRefImageWidthAndHeight$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb3
            int r2 = r2 - r1
            r10.label = r2
        L12:
            java.lang.Object r3 = r10.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r2 = 1
            if (r0 == 0) goto L30
            if (r0 != r2) goto Lba
            java.lang.Object r1 = r10.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            X.0GLw r3 = (X.C418370GLw) r3
            java.lang.String r0 = r3.LIZ
            r1.getClass()
            int[] r3 = LIZIZ(r0)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r3)
            if (r14 == 0) goto L8e
            X.0GMb r0 = r14.LIZIZ()
            if (r0 == 0) goto L8e
            java.lang.Integer r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L8e
            X.0GMb r0 = r14.LIZIZ()
            java.lang.Integer r0 = r0.LJFF()
            if (r0 == 0) goto L8e
            X.0GMb r0 = r14.LIZIZ()
            java.lang.Integer r0 = r0.LJIIIIZZ()
            r3 = 1079(0x437, float:1.512E-42)
            if (r0 == 0) goto L5d
            int r0 = r0.intValue()
            if (r0 == r3) goto L8e
        L5d:
            X.0GMb r0 = r14.LIZIZ()
            java.lang.Integer r0 = r0.LJFF()
            if (r0 == 0) goto L6d
            int r0 = r0.intValue()
            if (r0 == r3) goto L8e
        L6d:
            r0 = 2
            int[] r3 = new int[r0]
            X.0GMb r0 = r14.LIZIZ()
            java.lang.Integer r0 = r0.LJIIIIZZ()
            int r1 = r0.intValue()
            r0 = 0
            r3[r0] = r1
            X.0GMb r0 = r14.LIZIZ()
            java.lang.Integer r0 = r0.LJFF()
            int r0 = r0.intValue()
            r3[r2] = r0
            return r3
        L8e:
            if (r13 == 0) goto L95
            int[] r3 = LIZIZ(r13)
            return r3
        L95:
            java.lang.String r4 = LIZ(r12)
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r3 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZ
            r5 = 1
            r10.L$0 = r11
            r10.label = r2
            r6 = 1
            java.lang.String r7 = "/effect"
            r8 = 1
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2 r9 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2
            r9.<init>(r3)
            java.lang.Object r3 = r3.LJII(r4, r5, r6, r7, r8, r9, r10)
            if (r3 != r1) goto Lb0
            return r1
        Lb0:
            r1 = r11
            goto L24
        Lb3:
            com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRefImageWidthAndHeight$1 r10 = new com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getRefImageWidthAndHeight$1
            r10.<init>(r11, r15)
            goto L12
        Lba:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor.LJ(com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource, java.lang.String, X.0GMc, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
