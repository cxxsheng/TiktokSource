package com.ss.android.ugc.aweme.aicreation;

import X.C0GOW;
import X.C1883160yzn;
import X.C2268221DjV;
import X.C417920GKd;
import X.C418680GNb;
import X.C549030LYk;
import X.InterfaceC549040LYl;
import X.InterfaceC679930Qey;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.vealgorithm.VECommonAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VECommonParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.detect.DetectScene;
import com.ss.android.ugc.aweme.detector.EnableMaterialSDKMigrateAigcDetect;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.algorithm.VEAlgoCommUnion;
import com.ss.android.vesdk.algorithm.VECommAlgoInfo;
import com.ss.android.vesdk.algorithm.VECommCallbackType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.ALambdaS21S0401000_9;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.ALambdaS48S0500000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionChecker {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static Object LIZJ(Context context, ArrayList arrayList, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!StringsKt__StringsKt.isBlank((String) next)) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.isEmpty()) {
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            Result.m1866constructorimpl(listEmptyList);
            cancellableContinuationImpl.resumeWith(listEmptyList);
        } else {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS283S0300000_9(context, (Context) arrayList, (ArrayList<String>) cancellableContinuationImpl, (CancellableContinuation<? super List<AICreationCheckResult>>) 2));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static void LIZIZ(Context context, List imagePaths, Function1 onFail, Function2 onSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS130S0400000_9(context, (Context) imagePaths, (List<String>) onFail, (Function1<? super Integer, Unit>) onSuccess, (Function2<? super List<AICreationCheckResult>, ? super List<AICreationCheckResult>, Unit>) 0));
    }

    public static void LIZLLL(Effect effect, final List list, final AIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1 aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1, boolean z) {
        ArrayList<String> arrayList;
        if (z) {
            return;
        }
        aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(effect.getUnzipPath());
        sb.append("/algorithmConfig.json");
        String strRelease = StringBuilderCache.release(sb);
        final ArrayList arrayList2 = new ArrayList();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("realCheck: imagePaths = ");
        sb2.append(list);
        C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb2));
        if (list.isEmpty()) {
            aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1.onError(new IllegalArgumentException("No images provided."), null);
            return;
        }
        VECommonParam vECommonParam = new VECommonParam();
        vECommonParam.configPath = strRelease;
        vECommonParam.applicationName = "aweme-aigc-creat-digital-lora-model";
        VECommonParam.TimeRange timeRange = new VECommonParam.TimeRange();
        timeRange.startTime = 0L;
        timeRange.endTime = -1L;
        vECommonParam.timeRange = timeRange;
        vECommonParam.frameType = VECommonParam.VECommAlgoExtractFrameType.IMAGE_MULTIPLE.ordinal();
        if (list instanceof ArrayList) {
            arrayList = (ArrayList) list;
        } else {
            ArrayList<String> arrayList3 = new ArrayList<>();
            arrayList3.addAll(arrayList3);
            arrayList = arrayList3;
        }
        vECommonParam.imagePaths = arrayList;
        VECommonAlgorithm vECommonAlgorithm = new VECommonAlgorithm();
        vECommonAlgorithm.init(vECommonParam);
        final Ref.IntRef intRef = new Ref.IntRef();
        vECommonAlgorithm.setCommAlgInfoListener(new VEListener.VECommAlgInfoListener() { // from class: X.0GMX
            @Override // com.ss.android.vesdk.VEListener.VECommAlgInfoListener
            public final void LIZ(int i, HashMap<String, VECommAlgoInfo> map) {
                String message;
                Integer numValueOf;
                String str;
                AICreationCheckResult aICreationCheckResult;
                int iDoubleValue;
                int iDoubleValue2;
                String str2;
                Double d;
                Double d2;
                Double d3;
                Integer numValueOf2;
                VEAlgoCommUnion vEAlgoCommUnion;
                Pair pair;
                Set<Map.Entry<String, VECommAlgoInfo>> setEntrySet = map.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                ArrayList arrayList4 = new ArrayList();
                Iterator<T> it = setEntrySet.iterator();
                while (true) {
                    message = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    Object objLIZ = C0GJ7.LIZ((VECommAlgoInfo) value);
                    if (objLIZ != null && (pair = TuplesKt.to(key, objLIZ)) != null) {
                        arrayList4.add(pair);
                    }
                }
                Map map2 = MapsKt__MapsKt.toMap(arrayList4);
                if (i == VECommCallbackType.CALLBACK_TYPE_ERROR.ordinal()) {
                    VECommAlgoInfo vECommAlgoInfo = map.get("error");
                    if (vECommAlgoInfo != null && (vEAlgoCommUnion = vECommAlgoInfo.unionValue1) != null) {
                        numValueOf2 = Integer.valueOf(vEAlgoCommUnion.intValue);
                    } else {
                        numValueOf2 = null;
                    }
                    VECommAlgoInfo vECommAlgoInfo2 = map.get("error");
                    if (vECommAlgoInfo2 != null) {
                        message = vECommAlgoInfo2.jsonString;
                    }
                    aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1.onError(new IllegalStateException(message), numValueOf2);
                    return;
                }
                if (i != VECommCallbackType.CALLBACK_TYPE_RESULT_PER_FRAME.ordinal()) {
                    return;
                }
                List<String> list2 = list;
                Ref.IntRef intRef2 = intRef;
                int i2 = intRef2.element;
                intRef2.element = i2 + 1;
                String str3 = list2.get(i2);
                Object obj = map2.get("invalid");
                if ((obj instanceof Double) && (d3 = (Double) obj) != null) {
                    numValueOf = Integer.valueOf((int) d3.doubleValue());
                } else {
                    numValueOf = null;
                }
                Object obj2 = map2.get("message");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    Object obj3 = map2.get("pet_count");
                    if ((obj3 instanceof Double) && (d2 = (Double) obj3) != null) {
                        iDoubleValue = (int) d2.doubleValue();
                    } else {
                        iDoubleValue = 0;
                    }
                    Object obj4 = map2.get("face_count");
                    if ((obj4 instanceof Double) && (d = (Double) obj4) != null) {
                        iDoubleValue2 = (int) d.doubleValue();
                    } else {
                        iDoubleValue2 = 0;
                    }
                    Object obj5 = map2.get("algResult");
                    if ((obj5 instanceof String) && (str2 = (String) obj5) != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            aICreationCheckResult = new AICreationCheckResult(true, "", iDoubleValue2, str3, Integer.valueOf(iDoubleValue), Integer.valueOf((int) jSONObject.optDouble("age")), Integer.valueOf(jSONObject.optInt("gender")), null, null, null);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.AIGCUgcFusionChecker", "chim", "org/json/JSONException", ProfileManager.VERSION);
                            aICreationCheckResult = new AICreationCheckResult(true, "", iDoubleValue2, str3, Integer.valueOf(iDoubleValue), null, null, null, null, null);
                        }
                    } else {
                        aICreationCheckResult = new AICreationCheckResult(true, "", iDoubleValue2, str3, Integer.valueOf(iDoubleValue), null, null, null, null, null);
                    }
                } else {
                    aICreationCheckResult = new AICreationCheckResult(false, str, -1, str3, null, null, null, null, null, null);
                }
                arrayList2.add(aICreationCheckResult);
                aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1.onProgress(intRef.element, list.size());
                if (arrayList2.size() < list.size()) {
                    return;
                }
                List<AICreationCheckResult> list3 = arrayList2;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj6 : list3) {
                    if (((AICreationCheckResult) obj6).getValid()) {
                        arrayList5.add(obj6);
                    }
                }
                List<AICreationCheckResult> list4 = arrayList2;
                ArrayList arrayList6 = new ArrayList();
                for (Object obj7 : list4) {
                    if (!((AICreationCheckResult) obj7).getValid()) {
                        arrayList6.add(obj7);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (arrayList2.get(i3).getValid()) {
                        arrayList7.add(Integer.valueOf(i3));
                    } else {
                        arrayList8.add(Integer.valueOf(i3));
                    }
                }
                C0GOW<List<AICreationCheckResult>> c0gow = aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1;
                AICreationCheckResult aICreationCheckResult2 = (AICreationCheckResult) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList6);
                if (aICreationCheckResult2 != null) {
                    message = aICreationCheckResult2.getMessage();
                }
                c0gow.LIZ(arrayList7, arrayList8, arrayList5, arrayList6, message);
            }
        });
        vECommonAlgorithm.start();
    }

    public static void LIZ(Context context, final List list, final IFetchEffectListener iFetchEffectListener, final C0GOW c0gow, boolean z) {
        if (!NetworkUtils.isNetworkAvailable(context)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, context);
            return;
        }
        LIZ = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        String string = context.getString(R.string.__res_0x7f110423);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZJ = string;
        c1883160yzn.LIZIZ = true;
        c1883160yzn.LIZLLL = true;
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS40S0100000_2(booleanRef, 1410);
        final InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1805, creativeStyleProgressBuilder);
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AIGCUgcFusionChecker$checkImagesOnUIThread$dialogJob$1(z, interfaceC679930QeyLIZ, null), 3, null);
        if (((Boolean) EnableMaterialSDKMigrateAigcDetect.LIZ.getValue()).booleanValue()) {
            DetectScene detectScene = DetectScene.AIGC_UGC_FUSION;
            AICreationLoraPreDownloader.LIZ.getClass();
            C549030LYk c549030LYk = new C549030LYk(detectScene, list, false, AICreationLoraPreDownloader.LIZIZ, null, null, LivePhotoEditExperiments.DEFAULT);
            final ArrayList arrayList = new ArrayList();
            C2268221DjV.LIZ().LJJJJZI().LIZ(c549030LYk, new InterfaceC549040LYl() { // from class: com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker$checkImagesOnUIThread$1
                @Override // X.InterfaceC549040LYl
                public final void LJ() {
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZJ() {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS283S0300000_9(booleanRef, (Ref.BooleanRef) interfaceC679930QeyLIZ, (InterfaceC679930Qey) c0gow, (C0GOW<List<AICreationCheckResult>>) 0));
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZLLL(Effect effect) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSuccess: ");
                    sb.append(effect);
                    C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb));
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onSuccess(effect);
                    }
                }

                @Override // X.InterfaceC549040LYl
                public final void onProgress(int i) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS21S0401000_9(booleanRef, (Ref.BooleanRef) list, (List<String>) interfaceC679930QeyLIZ, (InterfaceC679930Qey) i, (int) c0gow, (C0GOW<List<AICreationCheckResult>>) 0));
                }

                /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:65:0x0137  */
                @Override // X.InterfaceC549040LYl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(X.C0GOX r30) {
                    /*
                        Method dump skipped, instructions count: 468
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker$checkImagesOnUIThread$1.LIZIZ(X.0GOX):void");
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZ(Exception exception, DetectError error) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    Intrinsics.checkNotNullParameter(error, "error");
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS48S0500000_9(booleanRef, (Ref.BooleanRef) interfaceC679930QeyLIZ, (InterfaceC679930Qey) error, (DetectError) c0gow, (C0GOW<List<AICreationCheckResult>>) exception, (Exception) 0));
                }
            });
            return;
        }
        final AIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1 aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1 = new AIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1(booleanRef, interfaceC679930QeyLIZ, c0gow, jobLaunch$default);
        AICreationLoraPreDownloader.LIZ.getClass();
        String str = AICreationLoraPreDownloader.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "<get-AI_CHECK_EFFECT_ID>(...)");
        if (AICreationLoraPreDownloader.LJFF(str) == null) {
            AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
            IEffectDownloadProgressListener iEffectDownloadProgressListener = new IEffectDownloadProgressListener() { // from class: com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker$checkImagesOnUIThread$2
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                    IFetchEffectListener iFetchEffectListener2;
                    if (!booleanRef.element && (iFetchEffectListener2 = iFetchEffectListener) != null) {
                        iFetchEffectListener2.onStart(effect);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSuccess: ");
                    sb.append(effect2);
                    C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb));
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onSuccess(effect2);
                    }
                    if (effect2 != null) {
                        AICreationLoraPreDownloader.LIZ.getClass();
                        String str2 = AICreationLoraPreDownloader.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(str2, "<get-AI_CHECK_EFFECT_ID>(...)");
                        AICreationLoraPreDownloader.LJ.put(str2, effect2);
                        AIGCUgcFusionChecker.LIZLLL(effect2, list, aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1, booleanRef.element);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                    if (booleanRef.element) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFail: e = ");
                    sb.append(e);
                    C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb));
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onFail(effect, e);
                    }
                    C418680GNb.LIZ("bach_detect", System.currentTimeMillis() - AIGCUgcFusionChecker.LIZ, false, Integer.valueOf(e.getErrorCode()), e.getMsg());
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(interfaceC679930QeyLIZ, 17));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                    IEffectDownloadProgressListener iEffectDownloadProgressListener2;
                    if (booleanRef.element) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onProgress: ");
                    sb.append(i);
                    C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb));
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if ((iFetchEffectListener2 instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener2 = (IEffectDownloadProgressListener) iFetchEffectListener2) != null) {
                        iEffectDownloadProgressListener2.onProgress(effect, i, j);
                    }
                }
            };
            aICreationEffectDownloader.getClass();
            AICreationEffectDownloader.LIZ(str, iEffectDownloadProgressListener);
            return;
        }
        AICreationEffectDownloader.LIZ.getClass();
        if (!AICreationEffectDownloader.LJFF().LJIJI(AICreationLoraPreDownloader.LJFF(str))) {
            Effect effectLJFF = AICreationLoraPreDownloader.LJFF(str);
            if (effectLJFF == null) {
                return;
            }
            AICreationEffectDownloader.LIZIZ(effectLJFF, new IEffectDownloadProgressListener() { // from class: com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker$checkImagesOnUIThread$3
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                    if (booleanRef.element) {
                        return;
                    }
                    C417920GKd.LJI("AIGCUgcFusionChecker", "onStart: ");
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onStart(effect);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    C417920GKd.LJI("AIGCUgcFusionChecker", "start checkImages");
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onSuccess(effect2);
                    }
                    if (effect2 != null) {
                        AIGCUgcFusionChecker.LIZLLL(effect2, list, aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1, booleanRef.element);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                    if (booleanRef.element) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFail: e = ");
                    sb.append(e);
                    C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb));
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onFail(effect, e);
                    }
                    C418680GNb.LIZ("bach_detect", System.currentTimeMillis() - AIGCUgcFusionChecker.LIZ, false, Integer.valueOf(e.getErrorCode()), e.getMsg());
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(interfaceC679930QeyLIZ, 18));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                    IEffectDownloadProgressListener iEffectDownloadProgressListener2;
                    if (booleanRef.element) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onProgress: ");
                    sb.append(i);
                    C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb));
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if ((iFetchEffectListener2 instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener2 = (IEffectDownloadProgressListener) iFetchEffectListener2) != null) {
                        iEffectDownloadProgressListener2.onProgress(effect, i, j);
                    }
                }
            });
            return;
        }
        Effect effectLJFF2 = AICreationLoraPreDownloader.LJFF(str);
        if (effectLJFF2 == null) {
            return;
        }
        iFetchEffectListener.onSuccess(effectLJFF2);
        LIZLLL(effectLJFF2, list, aIGCUgcFusionChecker$checkImagesOnUIThread$realCheckListener$1, booleanRef.element);
    }
}
