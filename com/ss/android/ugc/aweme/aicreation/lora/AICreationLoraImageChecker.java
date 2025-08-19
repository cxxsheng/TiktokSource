package com.ss.android.ugc.aweme.aicreation.lora;

import X.C0GOV;
import X.C0GOW;
import X.C0GOX;
import X.C1883160yzn;
import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.C549030LYk;
import X.C567970M9g;
import X.InterfaceC549040LYl;
import X.InterfaceC679930Qey;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import com.bytedance.byted_bach_sdk.buffer.AlgorithmResultUnion;
import com.bytedance.byted_bach_sdk.buffer.BachObject;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.vealgorithm.VECommonAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VECommonParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageChecker;
import com.ss.android.ugc.aweme.detect.DetectScene;
import com.ss.android.ugc.aweme.detector.EnableMaterialSDKMigrateAigcDetect;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessOpt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS15S0202000_9;
import kotlin.jvm.internal.ALambdaS1S1510000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class AICreationLoraImageChecker {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static final AICreationLoraImageCheckResult LIZ(String str, String str2) {
        String str3 = str2;
        if (str3 == null || StringsKt__StringsKt.isBlank(str3)) {
            str3 = "图不可用";
        }
        return new AICreationLoraImageCheckResult(true, str3, -1, str, -1, -1, -1.0d, null);
    }

    public static final AICreationLoraImageCheckResult LIZLLL(String str, String str2) {
        String str3 = str2;
        if (str3 == null || StringsKt__StringsKt.isBlank(str3)) {
            str3 = "图不可用";
        }
        return new AICreationLoraImageCheckResult(true, str3, -1, str, -1, -1, -1.0d, null);
    }

    public static void LIZJ(Effect effect, final List list, final AICreationLoraImageChecker$checkImages$realCheckListener$1 aICreationLoraImageChecker$checkImages$realCheckListener$1) {
        aICreationLoraImageChecker$checkImages$realCheckListener$1.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(effect.getUnzipPath());
        sb.append("/algorithmConfig.json");
        String strRelease = StringBuilderCache.release(sb);
        final ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            aICreationLoraImageChecker$checkImages$realCheckListener$1.onError(new IllegalArgumentException("No images provided."), null);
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
        vECommonParam.imagePaths = C567970M9g.LIZ(list);
        VECommonAlgorithm vECommonAlgorithm = new VECommonAlgorithm();
        vECommonAlgorithm.init(vECommonParam);
        final Ref.IntRef intRef = new Ref.IntRef();
        vECommonAlgorithm.setCommAlgInfoListener(new VEListener.VECommAlgInfoListener() { // from class: X.0GMY
            @Override // com.ss.android.vesdk.VEListener.VECommAlgInfoListener
            public final void LIZ(int i, HashMap<String, VECommAlgoInfo> map) {
                AICreationLoraImageCheckResult aICreationLoraImageCheckResult;
                String str;
                AICreationLoraImageCheckResult aICreationLoraImageCheckResultLIZ;
                Double d;
                Integer numValueOf;
                String str2;
                Integer numValueOf2;
                String str3;
                VEAlgoCommUnion vEAlgoCommUnion;
                Pair pair;
                Set<Map.Entry<String, VECommAlgoInfo>> setEntrySet = map.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = setEntrySet.iterator();
                while (true) {
                    aICreationLoraImageCheckResult = null;
                    str3 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    Object objLIZ = C0GJ7.LIZ((VECommAlgoInfo) value);
                    if (objLIZ != null && (pair = TuplesKt.to(key, objLIZ)) != null) {
                        arrayList2.add(pair);
                    }
                }
                Map map2 = MapsKt__MapsKt.toMap(arrayList2);
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("realCheck: callbackType = ");
                sb2.append(i);
                sb2.append(", infoMap = ");
                sb2.append(map);
                sb2.append(", mapped = ");
                sb2.append(map2);
                C1G59.LJIILJJIL(c1dwt, "AILoraImageChecker", StringBuilderCache.release(sb2));
                if (i == VECommCallbackType.CALLBACK_TYPE_ERROR.ordinal()) {
                    VECommAlgoInfo vECommAlgoInfo = map.get("error");
                    if (vECommAlgoInfo != null && (vEAlgoCommUnion = vECommAlgoInfo.unionValue1) != null) {
                        numValueOf2 = Integer.valueOf(vEAlgoCommUnion.intValue);
                    } else {
                        numValueOf2 = null;
                    }
                    VECommAlgoInfo vECommAlgoInfo2 = map.get("error");
                    if (vECommAlgoInfo2 != null) {
                        str3 = vECommAlgoInfo2.jsonString;
                    }
                    aICreationLoraImageChecker$checkImages$realCheckListener$1.onError(new IllegalStateException(str3), numValueOf2);
                    return;
                }
                if (i != VECommCallbackType.CALLBACK_TYPE_RESULT_PER_FRAME.ordinal()) {
                    return;
                }
                List<String> list2 = list;
                Ref.IntRef intRef2 = intRef;
                int i2 = intRef2.element;
                intRef2.element = i2 + 1;
                String str4 = list2.get(i2);
                Object obj = map2.get("invalid");
                if ((obj instanceof Double) && (d = (Double) obj) != null && (numValueOf = Integer.valueOf((int) d.doubleValue())) != null && numValueOf.intValue() == 0) {
                    Object obj2 = map2.get("algResult");
                    if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            int iOptInt = jSONObject.optInt("trackid");
                            double dAbs = Math.abs(jSONObject.optDouble("pitch")) + Math.abs(jSONObject.optDouble("yaw"));
                            int iOptInt2 = jSONObject.optInt("gender");
                            int iOptDouble = (int) jSONObject.optDouble("age");
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bbox");
                            if (jSONObjectOptJSONObject == null) {
                                aICreationLoraImageCheckResultLIZ = AICreationLoraImageChecker.LIZ(str4, null);
                            } else {
                                aICreationLoraImageCheckResultLIZ = new AICreationLoraImageCheckResult(false, "", iOptInt, str4, iOptInt2, iOptDouble, dAbs, new AICreationLoraImageCheckResult.BBox(jSONObjectOptJSONObject.optInt("rect_width"), jSONObjectOptJSONObject.optInt("rect_height"), jSONObjectOptJSONObject.optInt("rect_left"), jSONObjectOptJSONObject.optInt("rect_top")));
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.lor.aic13", "chim", "org/json/JSONException", ProfileManager.VERSION);
                            aICreationLoraImageCheckResultLIZ = AICreationLoraImageChecker.LIZ(str4, null);
                        }
                    } else {
                        aICreationLoraImageCheckResultLIZ = AICreationLoraImageChecker.LIZ(str4, null);
                    }
                } else {
                    Object obj3 = map2.get("errorInfo");
                    if (obj3 instanceof String) {
                        str = (String) obj3;
                    } else {
                        str = null;
                    }
                    aICreationLoraImageCheckResultLIZ = AICreationLoraImageChecker.LIZ(str4, str);
                }
                arrayList.add(aICreationLoraImageCheckResultLIZ);
                aICreationLoraImageChecker$checkImages$realCheckListener$1.onProgress(intRef.element, list.size());
                if (arrayList.size() < list.size()) {
                    return;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    AICreationLoraImageCheckResult aICreationLoraImageCheckResult2 = arrayList.get(i3);
                    if (aICreationLoraImageCheckResult2.a) {
                        arrayList4.add(aICreationLoraImageCheckResult2);
                        arrayList6.add(Integer.valueOf(i3));
                    } else if (aICreationLoraImageCheckResult == null) {
                        arrayList3.add(aICreationLoraImageCheckResult2);
                        arrayList5.add(Integer.valueOf(i3));
                        aICreationLoraImageCheckResult = aICreationLoraImageCheckResult2;
                    } else if (aICreationLoraImageCheckResult2.c == aICreationLoraImageCheckResult.c && aICreationLoraImageCheckResult2.e == aICreationLoraImageCheckResult.e) {
                        arrayList3.add(aICreationLoraImageCheckResult2);
                        arrayList5.add(Integer.valueOf(i3));
                    } else {
                        arrayList4.add(AICreationLoraImageCheckResult.LIZ(aICreationLoraImageCheckResult2));
                        arrayList6.add(Integer.valueOf(i3));
                    }
                }
                aICreationLoraImageChecker$checkImages$realCheckListener$1.LIZ(arrayList5, arrayList6, arrayList3, arrayList4, null);
            }
        });
        vECommonAlgorithm.start();
    }

    public static void LIZIZ(Context context, final List imagePaths, final IFetchEffectListener iFetchEffectListener, final String str, final C0GOW checkListener, final boolean z) {
        String string;
        Effect effectLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(checkListener, "checkListener");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (AICreationCreateProcessOpt.LIZ()) {
            string = context.getString(R.string.__res_0x7f110423);
        } else {
            string = context.getString(R.string.__res_0x7f110438);
        }
        Intrinsics.checkNotNull(string);
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZJ = string;
        c1883160yzn.LIZIZ = true;
        c1883160yzn.LIZLLL = true;
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS40S0100000_2(booleanRef, 1411);
        final InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1805, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        interfaceC679930QeyLIZ.T1(0);
        LIZ = System.currentTimeMillis();
        if (((Boolean) EnableMaterialSDKMigrateAigcDetect.LIZ.getValue()).booleanValue()) {
            DetectScene detectScene = DetectScene.AIGC_LORA;
            AICreationLoraPreDownloader.LIZ.getClass();
            C549030LYk c549030LYk = new C549030LYk(detectScene, imagePaths, false, AICreationLoraPreDownloader.LIZJ, null, null, LivePhotoEditExperiments.DEFAULT);
            final ArrayList arrayList = new ArrayList();
            final int size = imagePaths.size();
            C2268221DjV.LIZ().LJJJJZI().LIZ(c549030LYk, new InterfaceC549040LYl() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageChecker$checkImages$1
                @Override // X.InterfaceC549040LYl
                public final void LJ() {
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZJ() {
                    if (booleanRef.element) {
                        return;
                    }
                    C1G59.LJIILJJIL(C418110GKw.LIZIZ, "AILoraImageChecker", "startLocalCheck: real check start");
                    checkListener.onStart();
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZLLL(Effect effect) {
                    if (booleanRef.element) {
                        return;
                    }
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onSuccess(effect);
                    }
                    if (effect == null) {
                        return;
                    }
                    C2268221DjV.LIZ().LJJLIIIJJIZ().LJII(0, 0);
                }

                @Override // X.InterfaceC549040LYl
                public final void onProgress(int i) {
                    if (booleanRef.element) {
                        return;
                    }
                    C418110GKw c418110GKw = C418110GKw.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startLocalCheck: current = ");
                    sb.append(i);
                    sb.append(", total = ");
                    sb.append(size);
                    C1G59.LJIILJJIL(c418110GKw, "AILoraImageChecker", StringBuilderCache.release(sb));
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS15S0202000_9(interfaceC679930QeyLIZ, (InterfaceC679930Qey) i, size, (int) checkListener, (C0GOW<List<AICreationLoraImageCheckResult>>) 0));
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZIZ(C0GOX result) {
                    List<Map<String, Object>> list;
                    Map<String, Object> map;
                    String str2;
                    AICreationLoraImageCheckResult aICreationLoraImageCheckResultLIZLLL;
                    BachObject bachObject;
                    AlgorithmResultUnion algorithmResultUnion;
                    BachObject bachObject2;
                    AlgorithmResultUnion algorithmResultUnion2;
                    Integer numValueOf;
                    BachObject bachObject3;
                    AlgorithmResultUnion algorithmResultUnion3;
                    String str3;
                    Intrinsics.checkNotNullParameter(result, "result");
                    AICreationLoraImageCheckResult aICreationLoraImageCheckResult = null;
                    if (result instanceof C0GOV) {
                        C0GOV c0gov = (C0GOV) result;
                        if (c0gov != null && (list = c0gov.LIZIZ) != null && (map = list.get(0)) != null) {
                            String str4 = ((C0GOV) result).LIZ;
                            Object obj = map.get("invalid");
                            if ((obj instanceof BachObject) && (bachObject2 = (BachObject) obj) != null && (algorithmResultUnion2 = bachObject2.valueResult) != null && (numValueOf = Integer.valueOf((int) algorithmResultUnion2.doubleVal)) != null && numValueOf.intValue() == 0) {
                                Object obj2 = map.get("algResult");
                                if ((obj2 instanceof BachObject) && (bachObject3 = (BachObject) obj2) != null && (algorithmResultUnion3 = bachObject3.valueResult) != null && (str3 = algorithmResultUnion3.stringVal) != null) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(str3);
                                        int iOptInt = jSONObject.optInt("trackid");
                                        double dAbs = Math.abs(jSONObject.optDouble("pitch")) + Math.abs(jSONObject.optDouble("yaw"));
                                        int iOptInt2 = jSONObject.optInt("gender");
                                        int iOptDouble = (int) jSONObject.optDouble("age");
                                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bbox");
                                        if (jSONObjectOptJSONObject == null) {
                                            aICreationLoraImageCheckResultLIZLLL = AICreationLoraImageChecker.LIZLLL(str4, null);
                                        } else {
                                            aICreationLoraImageCheckResultLIZLLL = new AICreationLoraImageCheckResult(false, "", iOptInt, str4, iOptInt2, iOptDouble, dAbs, new AICreationLoraImageCheckResult.BBox(jSONObjectOptJSONObject.optInt("rect_width"), jSONObjectOptJSONObject.optInt("rect_height"), jSONObjectOptJSONObject.optInt("rect_left"), jSONObjectOptJSONObject.optInt("rect_top")));
                                        }
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.lor.aic13", "parseBachResult", "org/json/JSONException", ProfileManager.VERSION);
                                        aICreationLoraImageCheckResultLIZLLL = AICreationLoraImageChecker.LIZLLL(str4, null);
                                    }
                                } else {
                                    aICreationLoraImageCheckResultLIZLLL = AICreationLoraImageChecker.LIZLLL(str4, null);
                                }
                            } else {
                                Object obj3 = map.get("errorInfo");
                                if ((obj3 instanceof BachObject) && (bachObject = (BachObject) obj3) != null && (algorithmResultUnion = bachObject.valueResult) != null) {
                                    str2 = algorithmResultUnion.stringVal;
                                } else {
                                    str2 = null;
                                }
                                aICreationLoraImageCheckResultLIZLLL = AICreationLoraImageChecker.LIZLLL(str4, str2);
                            }
                            arrayList.add(aICreationLoraImageCheckResultLIZLLL);
                            if (arrayList.size() >= imagePaths.size()) {
                                final ArrayList arrayList2 = new ArrayList();
                                final ArrayList arrayList3 = new ArrayList();
                                final ArrayList arrayList4 = new ArrayList();
                                final ArrayList arrayList5 = new ArrayList();
                                int size2 = arrayList.size();
                                for (int i = 0; i < size2; i++) {
                                    AICreationLoraImageCheckResult aICreationLoraImageCheckResult2 = arrayList.get(i);
                                    if (aICreationLoraImageCheckResult2.a) {
                                        arrayList3.add(aICreationLoraImageCheckResult2);
                                        arrayList5.add(Integer.valueOf(i));
                                    } else if (aICreationLoraImageCheckResult == null) {
                                        arrayList2.add(aICreationLoraImageCheckResult2);
                                        arrayList4.add(Integer.valueOf(i));
                                        aICreationLoraImageCheckResult = aICreationLoraImageCheckResult2;
                                    } else if (aICreationLoraImageCheckResult2.c == aICreationLoraImageCheckResult.c && aICreationLoraImageCheckResult2.e == aICreationLoraImageCheckResult.e) {
                                        arrayList2.add(aICreationLoraImageCheckResult2);
                                        arrayList4.add(Integer.valueOf(i));
                                    } else {
                                        arrayList3.add(AICreationLoraImageCheckResult.LIZ(aICreationLoraImageCheckResult2));
                                        arrayList5.add(Integer.valueOf(i));
                                    }
                                }
                                if (booleanRef.element) {
                                    return;
                                }
                                final String str5 = str;
                                final boolean z2 = z;
                                final InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                                final C0GOW<List<AICreationLoraImageCheckResult>> c0gow = checkListener;
                                ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageChecker$checkImages$1$onResult$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        C2268221DjV.LIZ().LJJLIIIJJIZ().LJIIIIZZ(true, System.currentTimeMillis() - AICreationLoraImageChecker.LIZ, null, arrayList4.size() + arrayList5.size(), arrayList2.size(), arrayList5.size(), str5, z2, "original_image", null);
                                        C418110GKw c418110GKw = C418110GKw.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("startGoNext: 合格图片下标: ");
                                        sb.append(arrayList4);
                                        sb.append("\n不合格图片下标: ");
                                        sb.append(arrayList5);
                                        sb.append("\n合格图片信息：");
                                        sb.append(arrayList2);
                                        C1G59.LJIILJJIL(c418110GKw, "AILoraImageChecker", StringBuilderCache.release(sb));
                                        interfaceC679930Qey.dismiss();
                                        c0gow.LIZ(arrayList4, arrayList5, arrayList2, arrayList3, null);
                                        return Unit.INSTANCE;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                    }
                    checkListener.onError(new IllegalStateException("value is null"), -1);
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZ(Exception exception, DetectError error) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (booleanRef.element) {
                        return;
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS1S1510000_9(exception, (Exception) error, (DetectError) interfaceC679930QeyLIZ, (InterfaceC679930Qey) imagePaths, (List<String>) str, (String) z, (boolean) checkListener, (C0GOW<List<AICreationLoraImageCheckResult>>) 0));
                }
            });
            return;
        }
        final AICreationLoraImageChecker$checkImages$realCheckListener$1 aICreationLoraImageChecker$checkImages$realCheckListener$1 = new AICreationLoraImageChecker$checkImages$realCheckListener$1(booleanRef, checkListener, interfaceC679930QeyLIZ, str, z, imagePaths);
        AICreationLoraPreDownloader.LIZ.getClass();
        String str2 = AICreationLoraPreDownloader.LIZJ;
        if (AICreationLoraPreDownloader.LJFF(str2) == null) {
            AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
            IEffectDownloadProgressListener iEffectDownloadProgressListener = new IEffectDownloadProgressListener() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageChecker$checkImages$2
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
                    if (!booleanRef.element) {
                        IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                        if (iFetchEffectListener2 != null) {
                            iFetchEffectListener2.onSuccess(effect2);
                        }
                        if (effect2 != null) {
                            C2268221DjV.LIZ().LJJLIIIJJIZ().LJII(0, 0);
                            AICreationLoraPreDownloader.LIZ.getClass();
                            String effectId = AICreationLoraPreDownloader.LIZJ;
                            Intrinsics.checkNotNullParameter(effectId, "effectId");
                            AICreationLoraPreDownloader.LJ.put(effectId, effect2);
                            AICreationLoraImageChecker.LIZJ(effect2, imagePaths, aICreationLoraImageChecker$checkImages$realCheckListener$1);
                        }
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (booleanRef.element) {
                        return;
                    }
                    C2268221DjV.LIZ().LJJLIIIJJIZ().LJII(0, e.getErrorCode());
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onFail(effect, e);
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(interfaceC679930QeyLIZ, 22));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                    IEffectDownloadProgressListener iEffectDownloadProgressListener2;
                    if (booleanRef.element) {
                        return;
                    }
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if ((iFetchEffectListener2 instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener2 = (IEffectDownloadProgressListener) iFetchEffectListener2) != null) {
                        iEffectDownloadProgressListener2.onProgress(effect, i, j);
                    }
                }
            };
            aICreationEffectDownloader.getClass();
            AICreationEffectDownloader.LIZ(str2, iEffectDownloadProgressListener);
            return;
        }
        AICreationEffectDownloader.LIZ.getClass();
        if (!AICreationEffectDownloader.LJFF().LJIJI(AICreationLoraPreDownloader.LJFF(str2))) {
            Effect effectLJFF2 = AICreationLoraPreDownloader.LJFF(str2);
            if (effectLJFF2 == null) {
                return;
            }
            AICreationEffectDownloader.LIZIZ(effectLJFF2, new IEffectDownloadProgressListener() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageChecker$checkImages$3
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
                    if (!booleanRef.element) {
                        IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                        if (iFetchEffectListener2 != null) {
                            iFetchEffectListener2.onSuccess(effect2);
                        }
                        if (effect2 != null) {
                            C2268221DjV.LIZ().LJJLIIIJJIZ().LJII(1, 0);
                            AICreationLoraImageChecker.LIZJ(effect2, imagePaths, aICreationLoraImageChecker$checkImages$realCheckListener$1);
                        }
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (booleanRef.element) {
                        return;
                    }
                    C2268221DjV.LIZ().LJJLIIIJJIZ().LJII(1, e.getErrorCode());
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        iFetchEffectListener2.onFail(effect, e);
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(interfaceC679930QeyLIZ, 23));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                    IEffectDownloadProgressListener iEffectDownloadProgressListener2;
                    if (booleanRef.element) {
                        return;
                    }
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if ((iFetchEffectListener2 instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener2 = (IEffectDownloadProgressListener) iFetchEffectListener2) != null) {
                        iEffectDownloadProgressListener2.onProgress(effect, i, j);
                    }
                }
            });
            return;
        }
        if (booleanRef.element || (effectLJFF = AICreationLoraPreDownloader.LJFF(str2)) == null) {
            return;
        }
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onSuccess(effectLJFF);
        }
        LIZJ(effectLJFF, imagePaths, aICreationLoraImageChecker$checkImages$realCheckListener$1);
    }
}
