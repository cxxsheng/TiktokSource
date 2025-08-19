package com.ss.android.ugc.aweme.tools.infini.applytemplate.async;

import X.C0GPW;
import X.C0GQE;
import X.C0U6Q;
import X.C428460GkL;
import X.C428480GkN;
import X.C428490GkO;
import X.C428500GkP;
import X.C545170LJo;
import X.InterfaceC1876150yoU;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.INPPreprocessAIGCCallback;
import com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate;
import com.bytedance.creationkit.jni.NPAIGCRequestInfo;
import com.bytedance.creationkit.jni.NPAIGCResource;
import com.bytedance.creationkit.jni.NPAIGCSlotInfo;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPRequestInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NELMappingAIType;
import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.detector.ImageDetectorProcessor;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateUpdatePackInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.template.ToolsAigcPortraitTemplateUpdateClip;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateAIProcessCache;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.AigcMonitor;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public final class AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1 extends INPPreprocessAIGCDelegate {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(721));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(722));
    public final AigcMonitor LIZJ;
    public final /* synthetic */ GenericTemplate LIZLLL;
    public final /* synthetic */ AigcTemplateAsyncComponent LJ;
    public final /* synthetic */ CreationData LJFF;
    public final /* synthetic */ InterfaceC1876150yoU LJI;
    public final /* synthetic */ C0GPW LJII;
    public final /* synthetic */ boolean LJIIIIZZ;
    public final /* synthetic */ Ref.BooleanRef LJIIIZ;
    public final /* synthetic */ LifecycleOwner LJIIJ;
    public final /* synthetic */ Function2<String, Boolean, Unit> LJIIJJI;

    public final C428480GkN LIZJ() {
        return (C428480GkN) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
    public final void cancel(NPAIGCRequestInfo nPAIGCRequestInfo) {
        String requestID;
        String requestID2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AigcTemplateAsyncComponent] delegate cancel ");
        String templateID = null;
        if (nPAIGCRequestInfo != null) {
            requestID = nPAIGCRequestInfo.getRequestID();
        } else {
            requestID = null;
        }
        sb.append(requestID);
        sb.append("  ");
        if (nPAIGCRequestInfo != null) {
            templateID = nPAIGCRequestInfo.getTemplateID();
        }
        sb.append(templateID);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        AigcMonitor aigcMonitor = this.LIZJ;
        if (aigcMonitor != null) {
            if (nPAIGCRequestInfo == null || (requestID2 = nPAIGCRequestInfo.getRequestID()) == null) {
                requestID2 = "";
            }
            aigcMonitor.LIZ(requestID2);
        }
    }

    @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
    public final void start(NPAIGCRequestInfo nPAIGCRequestInfo) {
        String requestID;
        String requestID2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AigcTemplateAsyncComponent] delegate start ");
        String templateID = null;
        if (nPAIGCRequestInfo != null) {
            requestID = nPAIGCRequestInfo.getRequestID();
        } else {
            requestID = null;
        }
        sb.append(requestID);
        sb.append("  ");
        if (nPAIGCRequestInfo != null) {
            templateID = nPAIGCRequestInfo.getTemplateID();
        }
        sb.append(templateID);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        AigcMonitor aigcMonitor = this.LIZJ;
        if (aigcMonitor != null) {
            if (nPAIGCRequestInfo == null || (requestID2 = nPAIGCRequestInfo.getRequestID()) == null) {
                requestID2 = "";
            }
            aigcMonitor.LIZLLL(requestID2);
        }
    }

    @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
    public final void preparedAIGCTaskIDList(ArrayList<NPAIGCRequestInfo> arrayList) {
        Integer numValueOf;
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AigcTemplateAsyncComponent] delegate preparedAIGCTaskIDList size=");
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        ((CopyOnWriteArrayList) this.LIZ.getValue()).clear();
        LIZJ().LIZ.clear();
        if (arrayList != null) {
            ((CopyOnWriteArrayList) this.LIZ.getValue()).addAll(arrayList);
        }
        AigcMonitor aigcMonitor = this.LIZJ;
        if (aigcMonitor != null) {
            if (arrayList != null) {
                size = arrayList.size();
            } else {
                size = 0;
            }
            aigcMonitor.LIZIZ = size;
        }
    }

    @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
    public final boolean checkContentWithAlg(String str, String str2) throws InterruptedException {
        ToolsUtilKt.LJI("AigcTemplateAsyncComponent AIGC checkContentWithAlg");
        LifecycleOwner lifecycleOwner = this.LJIIJ;
        if (lifecycleOwner == null) {
            ToolsUtilKt.LJI("AigcTemplateAsyncComponent AIGC checkContentWithAlg true1");
            return true;
        }
        if (str != null) {
            try {
                Function2<String, Boolean, Unit> function2 = this.LJIIJJI;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ImageDetectorProcessor.LIZ(lifecycleOwner, str, new ALambdaS232S0300000_9(booleanRef, (Ref.BooleanRef) countDownLatch, (CountDownLatch) function2, (Function2<? super String, ? super Boolean, Unit>) 67));
                countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AigcTemplateAsyncComponent AIGC checkContentWithAlg valid:");
                sb.append(booleanRef.element);
                ToolsUtilKt.LJI(StringBuilderCache.release(sb));
                return booleanRef.element;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.applytemplate.asy.AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1", "checkContentWithAlg", "java/lang/Exception", ProfileManager.VERSION);
                ToolsUtilKt.LJI("AigcTemplateAsyncComponent  AIGC checkContentWithAlg true2");
                return true;
            }
        }
        ToolsUtilKt.LJI("AigcTemplateAsyncComponent  AIGC checkContentWithAlg true3");
        return true;
    }

    @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
    public final void finish(NPAIGCRequestInfo nPAIGCRequestInfo, NPError nPError) {
        String requestID;
        String requestID2;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AigcTemplateAsyncComponent] delegate finish ");
        String templateID = null;
        if (nPAIGCRequestInfo != null) {
            requestID = nPAIGCRequestInfo.getRequestID();
        } else {
            requestID = null;
        }
        sb.append(requestID);
        sb.append("  ");
        if (nPAIGCRequestInfo != null) {
            templateID = nPAIGCRequestInfo.getTemplateID();
        }
        sb.append(templateID);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        AigcMonitor aigcMonitor = this.LIZJ;
        if (aigcMonitor != null) {
            if (nPAIGCRequestInfo == null || (requestID2 = nPAIGCRequestInfo.getRequestID()) == null) {
                requestID2 = "";
            }
            if (nPError == null) {
                z = true;
            } else {
                z = false;
            }
            aigcMonitor.LIZIZ(requestID2, z);
        }
    }

    public final boolean LIZIZ(NPAIGCRequestInfo nPAIGCRequestInfo, ArrayList<NPAIGCSlotInfo> arrayList, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback) {
        NPError error;
        String requestID;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.LIZ.getValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            NPRequestInfo nPRequestInfo = (NPRequestInfo) next;
            if (nPAIGCRequestInfo != null) {
                requestID = nPAIGCRequestInfo.getRequestID();
            } else {
                requestID = null;
            }
            if (Intrinsics.areEqual(requestID, nPRequestInfo.getRequestID())) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((CopyOnWriteArrayList) this.LIZ.getValue()).remove(it2.next());
        }
        if (nPAIGCRequestInfo == null || iNPPreprocessAIGCCallback == null || ((error = nPAIGCRequestInfo.getError()) != null && error.getCode() == 1000)) {
            ToolsUtilKt.LJI("[AigcTemplateAsyncComponent] delegate checkMergeOK " + nPAIGCRequestInfo + ' ' + arrayList + ' ' + iNPPreprocessAIGCCallback);
        } else {
            LIZJ().LIZ.add(new C428460GkL(nPAIGCRequestInfo, arrayList, iNPPreprocessAIGCCallback));
        }
        return ((CopyOnWriteArrayList) this.LIZ.getValue()).isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0109 A[Catch: Exception -> 0x0308, PHI: r3
      0x0109: PHI (r3v20 java.util.List) = (r3v17 java.util.List), (r3v17 java.util.List), (r3v25 java.util.List), (r3v25 java.util.List) binds: [B:66:0x01a1, B:150:0x0109, B:148:0x0109, B:47:0x0107] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0308, blocks: (B:3:0x0005, B:7:0x0015, B:8:0x0019, B:12:0x0024, B:13:0x0028, B:15:0x003e, B:17:0x0044, B:19:0x004b, B:20:0x0056, B:23:0x0069, B:26:0x0071, B:27:0x0091, B:29:0x0097, B:31:0x00a1, B:32:0x00b0, B:34:0x00b6, B:35:0x00d2, B:37:0x00d8, B:38:0x00e6, B:40:0x00ec, B:42:0x00f6, B:44:0x00fc, B:46:0x0100, B:48:0x0109, B:50:0x010f, B:75:0x01bd, B:77:0x01c3, B:79:0x01c9, B:81:0x01ef, B:88:0x01ff, B:90:0x020a, B:92:0x0210, B:98:0x021d, B:101:0x0225, B:52:0x0115, B:54:0x011b, B:57:0x017f, B:58:0x0183, B:60:0x0189, B:56:0x0121, B:63:0x0196, B:65:0x019d, B:67:0x01a3, B:68:0x01a7, B:70:0x01ad, B:72:0x01b5, B:104:0x0271, B:106:0x0277, B:107:0x027e, B:108:0x02a2, B:110:0x02a8, B:114:0x02bc, B:115:0x02c0, B:119:0x02cb, B:120:0x02cf, B:122:0x02e1, B:124:0x0302), top: B:129:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f A[Catch: Exception -> 0x0308, TryCatch #0 {Exception -> 0x0308, blocks: (B:3:0x0005, B:7:0x0015, B:8:0x0019, B:12:0x0024, B:13:0x0028, B:15:0x003e, B:17:0x0044, B:19:0x004b, B:20:0x0056, B:23:0x0069, B:26:0x0071, B:27:0x0091, B:29:0x0097, B:31:0x00a1, B:32:0x00b0, B:34:0x00b6, B:35:0x00d2, B:37:0x00d8, B:38:0x00e6, B:40:0x00ec, B:42:0x00f6, B:44:0x00fc, B:46:0x0100, B:48:0x0109, B:50:0x010f, B:75:0x01bd, B:77:0x01c3, B:79:0x01c9, B:81:0x01ef, B:88:0x01ff, B:90:0x020a, B:92:0x0210, B:98:0x021d, B:101:0x0225, B:52:0x0115, B:54:0x011b, B:57:0x017f, B:58:0x0183, B:60:0x0189, B:56:0x0121, B:63:0x0196, B:65:0x019d, B:67:0x01a3, B:68:0x01a7, B:70:0x01ad, B:72:0x01b5, B:104:0x0271, B:106:0x0277, B:107:0x027e, B:108:0x02a2, B:110:0x02a8, B:114:0x02bc, B:115:0x02c0, B:119:0x02cb, B:120:0x02cf, B:122:0x02e1, B:124:0x0302), top: B:129:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115 A[Catch: Exception -> 0x0308, TryCatch #0 {Exception -> 0x0308, blocks: (B:3:0x0005, B:7:0x0015, B:8:0x0019, B:12:0x0024, B:13:0x0028, B:15:0x003e, B:17:0x0044, B:19:0x004b, B:20:0x0056, B:23:0x0069, B:26:0x0071, B:27:0x0091, B:29:0x0097, B:31:0x00a1, B:32:0x00b0, B:34:0x00b6, B:35:0x00d2, B:37:0x00d8, B:38:0x00e6, B:40:0x00ec, B:42:0x00f6, B:44:0x00fc, B:46:0x0100, B:48:0x0109, B:50:0x010f, B:75:0x01bd, B:77:0x01c3, B:79:0x01c9, B:81:0x01ef, B:88:0x01ff, B:90:0x020a, B:92:0x0210, B:98:0x021d, B:101:0x0225, B:52:0x0115, B:54:0x011b, B:57:0x017f, B:58:0x0183, B:60:0x0189, B:56:0x0121, B:63:0x0196, B:65:0x019d, B:67:0x01a3, B:68:0x01a7, B:70:0x01ad, B:72:0x01b5, B:104:0x0271, B:106:0x0277, B:107:0x027e, B:108:0x02a2, B:110:0x02a8, B:114:0x02bc, B:115:0x02c0, B:119:0x02cb, B:120:0x02cf, B:122:0x02e1, B:124:0x0302), top: B:129:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f6  */
    @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requesetAIGCResults(final com.bytedance.creationkit.jni.NPAIGCRequestInfo r40, java.util.ArrayList<com.bytedance.creationkit.jni.NPAIGCSlotInfo> r41, com.bytedance.creationkit.jni.INPPreprocessAIGCCallback r42) {
        /*
            Method dump skipped, instructions count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1.requesetAIGCResults(com.bytedance.creationkit.jni.NPAIGCRequestInfo, java.util.ArrayList, com.bytedance.creationkit.jni.INPPreprocessAIGCCallback):void");
    }

    @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
    public final void materialAddedAigcResouceSuccess(String str, String str2, boolean z, NPAIGCResource nPAIGCResource) {
        String strLJ;
        NLEPreprocessResource aigcResource;
        NLEResourceNode resource;
        NLEPreprocessResource aigcResource2;
        NLEResourceNode resource2;
        if (z && ((Boolean) ToolsAigcPortraitTemplateUpdateClip.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("materialAddedAigcResourceSuccess ");
            sb.append(str);
            sb.append(' ');
            sb.append(str2);
            sb.append(' ');
            String strLJ2 = null;
            if (nPAIGCResource != null && (aigcResource2 = nPAIGCResource.getAigcResource()) != null && (resource2 = aigcResource2.getResource()) != null) {
                strLJ = resource2.LJ();
            } else {
                strLJ = null;
            }
            sb.append(strLJ);
            ToolsUtilKt.LJI(StringBuilderCache.release(sb));
            C428490GkO c428490GkO = (C428490GkO) this.LJ.j.getValue();
            if (nPAIGCResource != null && (aigcResource = nPAIGCResource.getAigcResource()) != null && (resource = aigcResource.getResource()) != null) {
                strLJ2 = resource.LJ();
            }
            if (!c428490GkO.d) {
                if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                    if (strLJ2 != null && strLJ2.length() != 0 && FileUtils.LIZ(strLJ2)) {
                        CopyOnWriteArrayList<AigcTemplateUpdatePackInfo> copyOnWriteArrayListLIZIZ = c428490GkO.LIZIZ();
                        if (!(copyOnWriteArrayListLIZIZ instanceof Collection) || !copyOnWriteArrayListLIZIZ.isEmpty()) {
                            Iterator<AigcTemplateUpdatePackInfo> it = copyOnWriteArrayListLIZIZ.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(it.next().getMaterialId(), str2)) {
                                    ToolsUtilKt.LJI("registerNeedUpdatePackInfo drop for repeat materialId  " + strLJ2 + ' ' + str + ' ' + str2);
                                    return;
                                }
                            }
                        }
                        c428490GkO.LIZIZ().add(new AigcTemplateUpdatePackInfo(str, str2, strLJ2));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("registerNeedUpdatePackInfo illegal 2 ");
                    sb2.append(strLJ2);
                    sb2.append(' ');
                    sb2.append(str);
                    sb2.append(' ');
                    sb2.append(str2);
                    ToolsUtilKt.LJI(StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("registerNeedUpdatePackInfo illegal 1 ");
                sb3.append(strLJ2);
                sb3.append(' ');
                sb3.append(str);
                sb3.append(' ');
                sb3.append(str2);
                ToolsUtilKt.LJI(StringBuilderCache.release(sb3));
            }
        }
    }

    public final void LIZ(NPAIGCRequestInfo nPAIGCRequestInfo, C0GQE c0gqe, boolean z, AigcProcessResponse aigcProcessResponse, boolean z2) {
        String templateID;
        String template_id;
        String title;
        AigcAsyncTemplateAIProcessCache aigcAsyncTemplateAIProcessCache;
        String templateID2;
        ToolsUtilKt.LJI("[AigcTemplateAsyncComponent] delegate requesetAIGCResults callbackAsyncSuccess");
        if (nPAIGCRequestInfo != null) {
            templateID = nPAIGCRequestInfo.getTemplateID();
        } else {
            templateID = null;
        }
        if (!Intrinsics.areEqual(templateID, this.LJ.f13175t)) {
            return;
        }
        AigcTemplateAsyncComponent aigcTemplateAsyncComponent = this.LJ;
        Iterator<T> it = aigcTemplateAsyncComponent.z0().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C0GQE) next).LJFF(), c0gqe.LJFF())) {
                if (next != null) {
                    aigcTemplateAsyncComponent.z0().remove(next);
                }
            }
        }
        aigcTemplateAsyncComponent.z0().add(0, c0gqe);
        String str = "";
        if (!this.LJIIIZ.element || z) {
            AigcTemplateAsyncComponent aigcTemplateAsyncComponent2 = this.LJ;
            CKGenericTemplateModel genericTemplateModel = this.LIZLLL.getGenericTemplateModel();
            if (genericTemplateModel == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
                template_id = "";
            }
            aigcTemplateAsyncComponent2.E0(template_id);
        }
        List<C428460GkL> list = LIZJ().LIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((C428460GkL) it2.next()).LIZ.getPreAIType() != NELMappingAIType.Image2text) {
                    StringBuilder sb = new StringBuilder("[AigcTemplateAsyncComponent] delegate requesetAIGCResults support async_to_draft type:");
                    List<C428460GkL> list2 = LIZJ().LIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((C428460GkL) it3.next()).LIZ.getPreAIType());
                    }
                    sb.append(arrayList);
                    C545170LJo.LIZ(sb.toString());
                    this.LJ.u = c0gqe;
                    if (c0gqe != null) {
                        String json = GsonUtil.toJson(this.LIZLLL.getGenericTemplateModel());
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        c0gqe.LJIIJ(json);
                    }
                    C0GQE c0gqe2 = this.LJ.u;
                    if (c0gqe2 != null) {
                        CKGenericTemplateModel genericTemplateModel2 = this.LIZLLL.getGenericTemplateModel();
                        if (genericTemplateModel2 == null || (title = genericTemplateModel2.getTitle()) == null) {
                            title = "模版";
                        }
                        c0gqe2.LJIIIZ(title);
                    }
                    C0GQE c0gqe3 = this.LJ.u;
                    if (c0gqe3 != null) {
                        c0gqe3.LJIIIIZZ(this.LJII.LIZ);
                    }
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1$aiProcessSuccess$3(this.LJ, aigcProcessResponse, null), 3, null);
        if (!z2 && (aigcAsyncTemplateAIProcessCache = (AigcAsyncTemplateAIProcessCache) this.LJ.q.getValue()) != null) {
            if (nPAIGCRequestInfo != null && (templateID2 = nPAIGCRequestInfo.getTemplateID()) != null) {
                str = templateID2;
            }
            C428500GkP c428500GkP = new C428500GkP(aigcProcessResponse, c0gqe);
            if (str.length() != 0) {
                ((ConcurrentHashMap) aigcAsyncTemplateAIProcessCache.LIZ.getValue()).put(str, c428500GkP);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1(C0U6Q c0u6q, GenericTemplate genericTemplate, AigcTemplateAsyncComponent aigcTemplateAsyncComponent, CreationData creationData, InterfaceC1876150yoU interfaceC1876150yoU, C0GPW c0gpw, boolean z, Ref.BooleanRef booleanRef, LifecycleOwner lifecycleOwner, Function2<? super String, ? super Boolean, Unit> function2) {
        AigcMonitor aigcMonitor;
        this.LIZLLL = genericTemplate;
        this.LJ = aigcTemplateAsyncComponent;
        this.LJFF = creationData;
        this.LJI = interfaceC1876150yoU;
        this.LJII = c0gpw;
        this.LJIIIIZZ = z;
        this.LJIIIZ = booleanRef;
        this.LJIIJ = lifecycleOwner;
        this.LJIIJJI = function2;
        if (c0u6q != null && ((Boolean) ToolAigcTemplatePerformanceMob.LIZ.getValue()).booleanValue()) {
            aigcMonitor = new AigcMonitor(c0u6q);
        } else {
            aigcMonitor = null;
        }
        this.LIZJ = aigcMonitor;
    }
}
