package com.ss.android.ugc.aweme.aigc;

import X.C0GF6;
import X.C0GFB;
import X.C0GFD;
import X.C0GFI;
import X.C0GGK;
import X.C0GGL;
import X.C0GGO;
import X.C0GGP;
import X.C0GGR;
import X.C0GGY;
import X.C0GHQ;
import X.C0GPW;
import X.C1G59;
import X.C2268221DjV;
import X.C416680GFj;
import X.C416740GFp;
import X.C416750GFq;
import X.C540660L2f;
import Y.AComparatorS63S0000000_9;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions;
import com.ss.android.ugc.aweme.property.ToolsAigcLoraP2PTimeOutTime;
import com.ss.android.ugc.aweme.services.external.draft.model.DeleteRequestKt;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftDeleteService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class AigcTaskServiceImpl implements C0GFI {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(74));

    @Override // X.C0GFI
    public final List<AigcResource> LJI(List<LocalAigcResource> list) {
        if (list != null && !list.isEmpty()) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS63S0000000_9(0));
            ArrayList arrayList = new ArrayList();
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                AigcResource uploadedResource = ((LocalAigcResource) it.next()).getUploadedResource();
                if (uploadedResource != null) {
                    arrayList.add(uploadedResource);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C0GFI
    public final Object LJFF(List list, DraftDeleteFrom draftDeleteFrom) {
        if (list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<AwemeDraft> aICreationTaskDrafts = C2268221DjV.LIZ().LJJLIL().getAICreationTaskDrafts(list);
        for (AwemeDraft awemeDraft : aICreationTaskDrafts) {
            C0GGY c0ggy = C0GGY.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanDraftAssociatedWithDeletionAITask taskIdList ");
            sb.append(list);
            sb.append(", draftPrimaryKey ");
            sb.append(awemeDraft.LJJIJIIJI());
            C1G59.LJIILJJIL(c0ggy, "aigc_unify", StringBuilderCache.release(sb));
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftDeleteService draftDeleteService = C0GGK.LIZLLL;
            String strLJJIJIIJI = awemeDraft.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            draftDeleteService.clean(strLJJIJIIJI, DeleteRequestKt.delete(new ALambdaS893S0100000_9(draftDeleteFrom, 58)));
        }
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld.LIZ.getDataWatcher().notifyDraftDelete(aICreationTaskDrafts, false);
        return aICreationTaskDrafts;
    }

    @Override // X.C0GFI
    public final List<LocalAigcResource> LIZLLL(List<String> uris, List<LocalAigcResource> list) {
        String extra;
        Integer numValueOf;
        String extra2;
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (!uris.isEmpty() && list != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            Iterator<T> it2 = uris.iterator();
            ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10), CollectionsKt__IterablesKt.collectionSizeOrDefault(uris, 10)));
            while (it.hasNext() && it2.hasNext()) {
                Object next = it.next();
                String str = (String) it2.next();
                LocalAigcResource localAigcResource = (LocalAigcResource) next;
                if (!C0GHQ.LIZIZ(localAigcResource) && ((extra2 = localAigcResource.getExtra()) == null || extra2.length() == 0)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ResourceType", AigcResourceExtraType.OriginalImage.getValue());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("face_count", 1);
                    int[] iArrLIZLLL = C540660L2f.LIZLLL(localAigcResource.getPath());
                    if (iArrLIZLLL != null) {
                        jSONObject2.put("width", iArrLIZLLL[0]);
                        jSONObject2.put("height", iArrLIZLLL[1]);
                    }
                    jSONObject.put("ReferenceImageInfo", jSONObject2);
                    extra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } else {
                    extra = localAigcResource.getExtra();
                }
                AigcMediaEnum mediaType = localAigcResource.getMediaType();
                if (mediaType != null) {
                    numValueOf = Integer.valueOf(mediaType.getValue());
                } else {
                    numValueOf = null;
                }
                localAigcResource.setUploadedResource(new AigcResource(numValueOf, Integer.valueOf(AigcMediaMaterialEnum.AigcMediaMaterialUrl.getValue()), str, (UrlStruct) null, (UrlStruct) null, (String) null, extra, (String) null));
                arrayList.add(localAigcResource);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<String> LJIIIIZZ(C0GFB c0gfb, DownloadFileType downloadFileType, List<String> list) {
        String str = c0gfb.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (downloadFileType == DownloadFileType.IMAGE) {
                i = i2;
            }
            if (c0gfb.LIZIZ && StringExtKt.isNotNullOrEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(downloadFileType.getPrefix());
                sb.append(str);
                sb.append('_');
                sb.append(i);
                sb.append(downloadFileType.getSuffix());
                arrayList.add(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(downloadFileType.getPrefix());
                sb2.append(i);
                sb2.append(downloadFileType.getSuffix());
                arrayList.add(StringBuilderCache.release(sb2));
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    @Override // X.C0GFI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.List<java.lang.String> r12, com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$deleteAITask$1
            if (r0 == 0) goto Ldd
            r9 = r14
            com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$deleteAITask$1 r9 = (com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$deleteAITask$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Ldd
            int r2 = r2 - r1
            r9.label = r2
        L12:
            java.lang.Object r5 = r9.result
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r8 = 2
            r7 = 1
            if (r0 == 0) goto L51
            if (r0 == r7) goto L96
            if (r0 != r8) goto Le4
            long r1 = r9.J$0
            java.lang.Object r12 = r9.L$0
            java.util.List r12 = (java.util.List) r12
            kotlin.ResultKt.throwOnFailure(r5)
        L2b:
            X.01OQ r5 = (X.C01OQ) r5
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r1
            int r1 = r12.size()
            if (r5 == 0) goto L4f
            int r0 = r5.LIZ()
            if (r0 != 0) goto L4f
            r0 = 1
        L3f:
            com.ss.android.ugc.aweme.aigc.utils.AIProfilePortraitMonitorUtils.LJ(r1, r3, r0)
            if (r5 == 0) goto La4
            int r0 = r5.LIZ()
            if (r0 != 0) goto La4
        L4a:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r0
        L4f:
            r0 = 0
            goto L3f
        L51:
            kotlin.ResultKt.throwOnFailure(r5)
            long r1 = java.lang.System.currentTimeMillis()
            boolean r3 = com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask.LIZIZ()
            r0 = 10
            if (r3 == 0) goto La6
            r9.label = r7
            com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi r4 = com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZ
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r12, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r12.iterator()
        L71:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteTaskInfo r0 = new com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteTaskInfo
            r0.<init>(r1)
            r3.add(r0)
            goto L71
        L86:
            int r1 = r13.getValue()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteRequest r0 = new com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteRequest
            r0.<init>(r3, r1)
            java.lang.Object r5 = r4.LIZIZ(r0, r9)
            if (r5 != r10) goto L99
            return r10
        L96:
            kotlin.ResultKt.throwOnFailure(r5)
        L99:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteResponse r5 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteResponse) r5
            if (r5 == 0) goto La4
            int r0 = r5.getStatusCodeImpl()
            if (r0 != 0) goto La4
            goto L4a
        La4:
            r7 = 0
            goto L4a
        La6:
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r12, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r12.iterator()
        Lb3:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r4 = r5.next()
            java.lang.String r4 = (java.lang.String) r4
            X.0GGJ r3 = new X.0GGJ
            com.ss.android.ugc.aweme.aicreation.lora.AigcRecordStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AigcRecordStatusEnum.AigcRecordStatusDeleted
            int r0 = r0.getValue()
            r3.<init>(r4, r0)
            r6.add(r3)
            goto Lb3
        Lce:
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.LIZ
            r9.L$0 = r12
            r9.J$0 = r1
            r9.label = r8
            java.lang.Object r5 = r0.LIZLLL(r6, r9)
            if (r5 != r10) goto L2b
            return r10
        Ldd:
            com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$deleteAITask$1 r9 = new com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$deleteAITask$1
            r9.<init>(r11, r14)
            goto L12
        Le4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl.LIZJ(java.util.List, com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJIIJ(LinkedHashMap linkedHashMap, Map map, AIGCResourceMapKey aIGCResourceMapKey, List list) {
        List list2 = (List) map.get(aIGCResourceMapKey.getValue());
        if (list2 != null) {
            Iterator it = list2.iterator();
            Iterator it2 = list.iterator();
            ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10), CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList.add(C416680GFj.LIZ((AigcResource) it.next(), (String) it2.next(), null));
            }
            linkedHashMap.put(aIGCResourceMapKey, arrayList);
        }
    }

    @Override // X.C0GFI
    public final Object LJII(CoroutineScope coroutineScope, C0GFD c0gfd, C0GFB c0gfb, Map<String, ? extends List<AigcResource>> map, Continuation<? super Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>>> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AigcTaskServiceImpl$downloadResources$2$1(map, safeContinuation, c0gfb, c0gfd, this, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // X.C0GFI
    public final Object LIZIZ(CoroutineScope coroutineScope, C0GFD c0gfd, List<LocalAigcResource> list, AigcRequestOptions aigcRequestOptions, Continuation<? super List<String>> continuation) {
        int size;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start upload media size = ");
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        sb.append(size);
        ToolsLogUtil.i(aigcCore, "aigc_unify", StringBuilderCache.release(sb));
        if (list == null || list.isEmpty()) {
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            Result.m1866constructorimpl(listEmptyList);
            safeContinuation.resumeWith(listEmptyList);
        } else {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AigcTaskServiceImpl$uploadPathsTaskIfNeed$2$1(aigcRequestOptions, this, list, coroutineScope, c0gfd, safeContinuation, null), 3, null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(kotlinx.coroutines.Job r4, java.lang.Throwable r5, X.C0GF6 r6, X.C0GFD r7, long r8) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl.LJIIIZ(kotlinx.coroutines.Job, java.lang.Throwable, X.0GF6, X.0GFD, long):void");
    }

    @Override // X.C0GFI
    public final Job LJ(String taskId, String downloadDir, String str, Boolean bool, Boolean bool2, AigcProcessResponse aigcProcessResponse, String str2, Boolean bool3, Boolean bool4, Map<String, ? extends Object> map, C0GF6 listener) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(downloadDir, "downloadDir");
        Intrinsics.checkNotNullParameter(listener, "listener");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C416750GFq c416750GFq = C416750GFq.LIZIZ;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("aigc_media_enum", "image");
        Boolean bool5 = Boolean.TRUE;
        linkedHashMap.put("is_async", Integer.valueOf(Intrinsics.areEqual(bool3, bool5) ? 1 : 0));
        linkedHashMap.put("need_generate_sticker", Integer.valueOf(Intrinsics.areEqual(bool4, bool5) ? 1 : 0));
        if (str2 != null) {
            str4 = str2;
        }
        linkedHashMap.put("aigc_type", str4);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        C0GFD c0gfd = new C0GFD(c416750GFq, 30000L, 60000L, str3, null, "", linkedHashMap);
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))), CoroutineContext.Element.DefaultImpls.plus(new C0GGR(listener), new C0GGP(CoroutineExceptionHandler.Key, this, c0gfd, jCurrentTimeMillis, new LinkedHashMap())), null, new AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1(aigcProcessResponse, bool2, this, c0gfd, downloadDir, bool, str2, taskId, listener, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [T, kotlinx.coroutines.Job] */
    @Override // X.C0GFI
    public final Job LIZ(String downloadDir, String str, String aigcType, String str2, String str3, Boolean bool, Boolean bool2, String str4, List<LocalAigcResource> list, List<AigcResource> list2, Boolean bool3, Long l, Long l2, SceneParam sceneParam, boolean z, AigcRequestMeta aigcRequestMeta, boolean z2, Function2<? super String, ? super List<AigcResource>, String> function2, C0GF6 listener, List<String> list3, AigcRequestOptions aigcRequestOptions) {
        C0GPW c0gpw;
        String str5;
        int i;
        long jLIZ;
        ?? Launch$default;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(downloadDir, "downloadDir");
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (EditReportModelKt.LJIIIIZZ(aigcType)) {
            c0gpw = C416740GFp.LIZIZ;
        } else {
            c0gpw = C416750GFq.LIZIZ;
        }
        if (str == null) {
            str5 = "";
        } else {
            str5 = str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str6 == null) {
            str6 = "image";
        }
        linkedHashMap.put("aigc_media_enum", str6);
        Boolean bool4 = Boolean.TRUE;
        linkedHashMap.put("is_async", Integer.valueOf(Intrinsics.areEqual(bool, bool4) ? 1 : 0));
        linkedHashMap.put("need_generate_sticker", Integer.valueOf(Intrinsics.areEqual(bool2, bool4) ? 1 : 0));
        linkedHashMap.put("aigc_type", aigcType);
        int i2 = 0;
        if (list == null || ((list instanceof Collection) && list.isEmpty())) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (C0GHQ.LIZIZ((LocalAigcResource) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (list2 != null && (!(list2 instanceof Collection) || !list2.isEmpty())) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (C0GGL.LIZ((AigcResource) it2.next()) && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        linkedHashMap.put("ref_image_cnt", Integer.valueOf(i + i2));
        if (list3 != null) {
            linkedHashMap.put("is_multi_lora", Boolean.valueOf(!list3.isEmpty()));
            linkedHashMap.put("multi_lora_joined_num", Integer.valueOf(list3.size()));
        }
        if (l != null) {
            jLIZ = l.longValue();
        } else {
            jLIZ = ToolsAigcLoraP2PTimeOutTime.LIZ() * 1000;
        }
        C0GFD c0gfd = new C0GFD(c0gpw, 30000L, jLIZ, str5, null, "", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C0GGO c0ggo = new C0GGO(CoroutineExceptionHandler.Key, this, c0gfd, jCurrentTimeMillis, linkedHashMap2);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            try {
                Launch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), CoroutineContext.Element.DefaultImpls.plus(new C0GGR(listener), c0ggo), null, new AigcTaskServiceImpl$aigcGenerate$1(l2, this, objectRef, listener, c0gfd, jCurrentTimeMillis, linkedHashMap2, bool, str4, sceneParam, aigcType, str2, list, aigcRequestOptions, list2, function2, aigcRequestMeta, str, z, bool3, downloadDir, z2, null), 2, null);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            objectRef.element = Launch$default;
            if (Launch$default == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("taskJob");
                return null;
            }
            return Launch$default;
        } catch (Throwable th3) {
            th = th3;
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.aig14", "aigge", "java/lang/Throwable", ProfileManager.VERSION);
                ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aigc_unify: try catch e:");
                sb.append(th);
                C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
                AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "request", null, new ALambdaS893S0100000_9(th, 57));
                T t2 = objectRef.element;
                if (t2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("taskJob");
                    return null;
                }
                return (Job) t2;
            } catch (Throwable unused) {
                T t3 = objectRef.element;
                if (t3 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("taskJob");
                    return null;
                }
                return (Job) t3;
            }
        }
    }
}
