package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload;

import X.C20986083x;
import X.C20987083y;
import X.C594500NDh;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallPreloadResourceHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingAnimationModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingCommonModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingImageModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingPreloadResourceModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingResourceGroup;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingTemplateModel;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS6S1310000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes48.dex */
public final class ECMallColdStartResourcePreloadHelper {
    public static Long LJJIJIIJI;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public C594500NDh LJJIIZI;
    public Keva LJJIJ;
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public final AtomicInteger LIZJ = new AtomicInteger(0);
    public final AtomicInteger LIZLLL = new AtomicInteger(0);
    public final AtomicInteger LJ = new AtomicInteger(0);
    public final AtomicInteger LJFF = new AtomicInteger(0);
    public final AtomicInteger LJI = new AtomicInteger(0);
    public final Set<String> LJII = new LinkedHashSet();
    public final Map<String, Integer> LJIJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("high", 0), TuplesKt.to("medium", 0), TuplesKt.to("total", 0), TuplesKt.to("highSuccess", 0), TuplesKt.to("totalSuccess", 0));
    public final Map<String, Integer> LJIJI = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("high", 0), TuplesKt.to("medium", 0), TuplesKt.to("total", 0), TuplesKt.to("highSuccess", 0), TuplesKt.to("totalSuccess", 0));
    public final Map<String, Integer> LJIJJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("high", 0), TuplesKt.to("medium", 0), TuplesKt.to("total", 0), TuplesKt.to("highSuccess", 0), TuplesKt.to("totalSuccess", 0));
    public final Map<String, Integer> LJIJJLI = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("count", 0), TuplesKt.to("success", 0));
    public final List<String> LJIL = new ArrayList();
    public final List<String> LJJ = new ArrayList();
    public final List<String> LJJI = new ArrayList();
    public final List<String> LJJIFFI = new ArrayList();
    public final List<String> LJJII = new ArrayList();
    public final List<String> LJJIII = new ArrayList();
    public final Map<String, String> LJJIIJ = new LinkedHashMap();
    public final Map<String, String> LJJIIJZLJL = new LinkedHashMap();
    public final Map<String, String> LJJIIZ = new LinkedHashMap();

    public final void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ECMallColdStartResourcePreloadHelper$cleanExpiredImages$1(this, null), 3, null);
    }

    public final void LIZLLL(ECMarketingPreloadResourceModel eCMarketingPreloadResourceModel) {
        List<ECMarketingImageModel> imageList;
        List<ECMarketingImageModel> imageList2;
        List<ECMarketingAnimationModel> animationList;
        List<ECMarketingAnimationModel> animationList2;
        List<ECMarketingTemplateModel> templateList;
        ECMarketingResourceGroup priorityMediumResourceGroup;
        ECMarketingResourceGroup priorityHighResourceGroup;
        ECMarketingResourceGroup priorityMediumResourceGroup2;
        ECMarketingResourceGroup priorityHighResourceGroup2;
        ECMarketingResourceGroup priorityMediumResourceGroup3;
        ECMarketingResourceGroup priorityHighResourceGroup3;
        List<ECMarketingTemplateModel> templateList2 = null;
        if (eCMarketingPreloadResourceModel != null && (priorityHighResourceGroup3 = eCMarketingPreloadResourceModel.getPriorityHighResourceGroup()) != null) {
            imageList = priorityHighResourceGroup3.getImageList();
        } else {
            imageList = null;
        }
        LJ("images", imageList, true);
        if (eCMarketingPreloadResourceModel != null && (priorityMediumResourceGroup3 = eCMarketingPreloadResourceModel.getPriorityMediumResourceGroup()) != null) {
            imageList2 = priorityMediumResourceGroup3.getImageList();
        } else {
            imageList2 = null;
        }
        LJ("images", imageList2, false);
        if (eCMarketingPreloadResourceModel != null && (priorityHighResourceGroup2 = eCMarketingPreloadResourceModel.getPriorityHighResourceGroup()) != null) {
            animationList = priorityHighResourceGroup2.getAnimationList();
        } else {
            animationList = null;
        }
        LJ("animations", animationList, true);
        if (eCMarketingPreloadResourceModel != null && (priorityMediumResourceGroup2 = eCMarketingPreloadResourceModel.getPriorityMediumResourceGroup()) != null) {
            animationList2 = priorityMediumResourceGroup2.getAnimationList();
        } else {
            animationList2 = null;
        }
        LJ("animations", animationList2, false);
        if (eCMarketingPreloadResourceModel != null && (priorityHighResourceGroup = eCMarketingPreloadResourceModel.getPriorityHighResourceGroup()) != null) {
            templateList = priorityHighResourceGroup.getTemplateList();
        } else {
            templateList = null;
        }
        LJ("templates", templateList, true);
        if (eCMarketingPreloadResourceModel != null && (priorityMediumResourceGroup = eCMarketingPreloadResourceModel.getPriorityMediumResourceGroup()) != null) {
            templateList2 = priorityMediumResourceGroup.getTemplateList();
        }
        LJ("templates", templateList2, false);
    }

    public static List LJFF(List list, List list2) {
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        if (listFilterNotNull != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (((ArrayList) list2).contains(obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJI(ECMarketingPreloadResourceModel eCMarketingPreloadResourceModel, C594500NDh c594500NDh) {
        if (eCMarketingPreloadResourceModel == null) {
            LIZIZ();
            return;
        }
        this.LJJIIZI = c594500NDh;
        ECMallPreloadResourceHelper.LIZ = new Function6<String, String, String, Integer, Integer, Function1<? super ConcurrentHashMap<String, Object>, ? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper$invokeImageResource$1
            {
                super(6);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, Integer num, Integer num2, Function1<? super ConcurrentHashMap<String, Object>, ? extends Unit> function1) {
                String str4;
                String str5;
                final String str6 = str;
                final String str7 = str2;
                final String str8 = str3;
                final Integer num3 = num2;
                final Function1<? super ConcurrentHashMap<String, Object>, ? extends Unit> callBack = function1;
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                try {
                    this.this$0.getClass();
                    IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
                    if (iECImageXService != null) {
                        String str9 = "";
                        if (str6 == null) {
                            str4 = "";
                        } else {
                            str4 = str6;
                        }
                        Priority priority = Priority.MEDIUM;
                        if (str8 == null) {
                            str5 = "";
                        } else {
                            str5 = str8;
                        }
                        if (str7 != null) {
                            str9 = str7;
                        }
                        iECImageXService.preloadImage(str4, priority, str5, str9, new HashMap<>(), true, null, new BaseRequestListener() { // from class: X.0N4s
                            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                            public final void onRequestSuccess(ImageRequest imageRequest, String str10, boolean z) {
                                super.onRequestSuccess(imageRequest, str10, z);
                                ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>((Map<? extends String, ? extends Object>) MapsKt__MapsKt.mapOf(TuplesKt.to("uri", str6), TuplesKt.to("type", "image"), TuplesKt.to("bizTag", str8), TuplesKt.to("sceneTag", str7), TuplesKt.to("status", 1), TuplesKt.to(BgAudioManagerClient.API_CALLBACK_ERRMSG, "success: the uri preload success")));
                                ConcurrentLinkedQueue<ConcurrentHashMap<String, Object>> concurrentLinkedQueue = ECMallPreloadResourceHelper.LJI;
                                concurrentLinkedQueue.add(concurrentHashMap);
                                AtomicInteger atomicInteger = ECMallPreloadResourceHelper.LIZIZ;
                                atomicInteger.incrementAndGet();
                                int i = atomicInteger.get();
                                Integer num4 = num3;
                                if (num4 != null && i == num4.intValue()) {
                                    ConcurrentHashMap<String, Object> concurrentHashMap2 = ECMallPreloadResourceHelper.LJFF;
                                    concurrentHashMap2.put("details", CollectionsKt___CollectionsKt.toList(concurrentLinkedQueue));
                                    ConcurrentHashMap<String, Object> concurrentHashMap3 = ECMallPreloadResourceHelper.LJ;
                                    concurrentHashMap3.put("code", ECMallPreloadResourceHelper.LIZJ);
                                    concurrentHashMap3.put("msg", ECMallPreloadResourceHelper.LIZLLL);
                                    concurrentHashMap3.put("data", concurrentHashMap2);
                                    callBack.invoke(concurrentHashMap3);
                                }
                            }

                            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                            public final void onRequestFailure(ImageRequest imageRequest, String str10, Throwable th, boolean z) {
                                super.onRequestFailure(imageRequest, str10, th, z);
                                AtomicInteger atomicInteger = ECMallPreloadResourceHelper.LIZJ;
                                atomicInteger.set(0);
                                AtomicReference<String> atomicReference = ECMallPreloadResourceHelper.LIZLLL;
                                atomicReference.set("error: there are uri that preload failure");
                                ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>((Map<? extends String, ? extends Object>) MapsKt__MapsKt.mapOf(TuplesKt.to("uri", str6), TuplesKt.to("type", "image"), TuplesKt.to("bizTag", str8), TuplesKt.to("sceneTag", str7), TuplesKt.to("status", 0), TuplesKt.to(BgAudioManagerClient.API_CALLBACK_ERRMSG, "error: the uri preload failure")));
                                ConcurrentLinkedQueue<ConcurrentHashMap<String, Object>> concurrentLinkedQueue = ECMallPreloadResourceHelper.LJI;
                                concurrentLinkedQueue.add(concurrentHashMap);
                                AtomicInteger atomicInteger2 = ECMallPreloadResourceHelper.LIZIZ;
                                atomicInteger2.incrementAndGet();
                                int i = atomicInteger2.get();
                                Integer num4 = num3;
                                if (num4 != null && i == num4.intValue()) {
                                    ConcurrentHashMap<String, Object> concurrentHashMap2 = ECMallPreloadResourceHelper.LJFF;
                                    concurrentHashMap2.put("details", CollectionsKt___CollectionsKt.toList(concurrentLinkedQueue));
                                    ConcurrentHashMap<String, Object> concurrentHashMap3 = ECMallPreloadResourceHelper.LJ;
                                    concurrentHashMap3.put("code", atomicInteger);
                                    concurrentHashMap3.put("msg", atomicReference);
                                    concurrentHashMap3.put("data", concurrentHashMap2);
                                    callBack.invoke(concurrentHashMap3);
                                }
                            }
                        }, null, null);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.col6.pre1.ECMallColdStartResourcePreloadHelper$invokeImageResource$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        };
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ECMallColdStartResourcePreloadHelper$preload$1(this, eCMarketingPreloadResourceModel, null), 3, null);
    }

    public final void LIZJ(Priority priority, ECMarketingImageModel eCMarketingImageModel) {
        if (priority == Priority.HIGH) {
            int iIncrementAndGet = this.LIZ.incrementAndGet();
            Integer num = this.LJIJ.get("high");
            if (num != null && iIncrementAndGet == num.intValue()) {
                this.LJIIJJI = System.currentTimeMillis();
                Integer num2 = this.LJIJ.get("medium");
                if (num2 == null || num2.intValue() == 0) {
                    this.LJIIJ = this.LJIIJJI;
                    LJIIJ("images", eCMarketingImageModel);
                    LIZIZ();
                    return;
                }
                return;
            }
            return;
        }
        int iIncrementAndGet2 = this.LIZIZ.incrementAndGet();
        Integer num3 = this.LJIJ.get("medium");
        if (num3 == null || iIncrementAndGet2 != num3.intValue()) {
            return;
        }
        this.LJIIJ = System.currentTimeMillis();
        LJIIJ("images", eCMarketingImageModel);
        LIZIZ();
    }

    public static void LIZ(List list, List list2) {
        List<String> listLJFF;
        List<String> listLJFF2;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20986083x c20986083x = C20987083y.LIZ;
        C20986083x c20986083x2 = (C20986083x) settingsManager.getValueSafely("iesec_mall_cold_start_preload_config", C20986083x.class, c20986083x);
        if (c20986083x2 != null) {
            c20986083x = c20986083x2;
        }
        if (!c20986083x.LIZIZ()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayListLIZ = c20986083x.LIZ();
        if (arrayListLIZ != null) {
            arrayList.addAll(arrayListLIZ);
        }
        ArrayList<String> arrayListLIZJ = c20986083x.LIZJ();
        if (arrayListLIZJ != null) {
            arrayList.addAll(arrayListLIZJ);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ECMarketingCommonModel eCMarketingCommonModel = (ECMarketingCommonModel) it.next();
                if (eCMarketingCommonModel != null) {
                    List<String> urls = eCMarketingCommonModel.getUrls();
                    if (urls != null) {
                        listLJFF2 = LJFF(urls, arrayList);
                    } else {
                        listLJFF2 = null;
                    }
                    eCMarketingCommonModel.setUrls(listLJFF2);
                }
            }
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ECMarketingCommonModel eCMarketingCommonModel2 = (ECMarketingCommonModel) it2.next();
                if (eCMarketingCommonModel2 != null) {
                    List<String> urls2 = eCMarketingCommonModel2.getUrls();
                    if (urls2 != null) {
                        listLJFF = LJFF(urls2, arrayList);
                    } else {
                        listLJFF = null;
                    }
                    eCMarketingCommonModel2.setUrls(listLJFF);
                }
            }
        }
    }

    public final void LJIIIIZZ(List<ECMarketingImageModel> list, final Priority priority) {
        List<String> urls;
        boolean z;
        if (list != null) {
            for (final ECMarketingImageModel eCMarketingImageModel : list) {
                if (eCMarketingImageModel != null && (urls = eCMarketingImageModel.getUrls()) != null) {
                    for (final String str : urls) {
                        if (str != null) {
                            ((ArrayList) this.LJIL).add(str);
                            if (this.LJIIIZ == 0) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                this.LJIIIZ = jCurrentTimeMillis;
                                long j = this.LJIIIIZZ;
                                if (j == 0 || jCurrentTimeMillis < j) {
                                    this.LJIIIIZZ = jCurrentTimeMillis;
                                }
                            }
                            IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
                            if (iECImageXService != null) {
                                String bizTag = eCMarketingImageModel.getBizTag();
                                String str2 = "";
                                if (bizTag == null) {
                                    bizTag = "";
                                }
                                String sceneTag = eCMarketingImageModel.getSceneTag();
                                if (sceneTag != null) {
                                    str2 = sceneTag;
                                }
                                HashMap<String, Object> map = new HashMap<>();
                                Integer cacheStrategy = eCMarketingImageModel.getCacheStrategy();
                                if (cacheStrategy != null && cacheStrategy.intValue() == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                iECImageXService.preloadImage(str, priority, bizTag, str2, map, z, null, new BaseRequestListener() { // from class: X.0zHn
                                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                                    public final void onRequestSuccess(ImageRequest imageRequest, String str3, boolean z2) {
                                        int iIntValue;
                                        int iIntValue2;
                                        super.onRequestSuccess(imageRequest, str3, z2);
                                        int iIntValue3 = 0;
                                        if (priority == Priority.HIGH) {
                                            Map<String, Integer> map2 = this.LJIJ;
                                            Integer num = map2.get("highSuccess");
                                            if (num != null) {
                                                iIntValue2 = num.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                            map2.put("highSuccess", Integer.valueOf(iIntValue2 + 1));
                                        }
                                        Map<String, Integer> map3 = this.LJIJ;
                                        Integer num2 = map3.get("totalSuccess");
                                        if (num2 != null) {
                                            iIntValue = num2.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        map3.put("totalSuccess", Integer.valueOf(iIntValue + 1));
                                        Map<String, Integer> map4 = this.LJIJJLI;
                                        Integer num3 = map4.get("success");
                                        if (num3 != null) {
                                            iIntValue3 = num3.intValue();
                                        }
                                        map4.put("success", Integer.valueOf(iIntValue3 + 1));
                                        this.LIZJ(priority, eCMarketingImageModel);
                                    }

                                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                                    public final void onRequestFailure(ImageRequest imageRequest, String str3, Throwable th, boolean z2) {
                                        super.onRequestFailure(imageRequest, str3, th, z2);
                                        ((ArrayList) this.LJJ).add(str);
                                        this.LJJIIJ.put(str, Log.getStackTraceString(th));
                                        this.LIZJ(priority, eCMarketingImageModel);
                                    }
                                }, null, null);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x03e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.String r37, com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingCommonModel r38) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.preload.ECMallColdStartResourcePreloadHelper.LJIIJ(java.lang.String, com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api.ECMarketingCommonModel):void");
    }

    public final void LJII(List list, Function1 function1, boolean z) {
        List<String> urls;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ECMarketingAnimationModel eCMarketingAnimationModel = (ECMarketingAnimationModel) it.next();
                if (eCMarketingAnimationModel != null && (urls = eCMarketingAnimationModel.getUrls()) != null) {
                    for (String str : urls) {
                        if (str != null) {
                            ((ArrayList) this.LJJI).add(str);
                            if (this.LJIIL == 0) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                this.LJIIL = jCurrentTimeMillis;
                                long j = this.LJIIIIZZ;
                                if (j == 0 || jCurrentTimeMillis < j) {
                                    this.LJIIIIZZ = jCurrentTimeMillis;
                                }
                            }
                            Lazy lazy = ECMallColdStartResourceForestHelper.LIZ;
                            boolean z2 = true;
                            RequestParams requestParams = new RequestParams(null, 1, null);
                            Integer cacheStrategy = eCMarketingAnimationModel.getCacheStrategy();
                            int iIntValue = 0;
                            if (cacheStrategy == null || cacheStrategy.intValue() != 1) {
                                z2 = false;
                            }
                            requestParams.LIZLLL = z2;
                            Integer cdnExpiredTime = eCMarketingAnimationModel.getCdnExpiredTime();
                            if (cdnExpiredTime != null) {
                                iIntValue = cdnExpiredTime.intValue();
                            }
                            requestParams.LJIJ = iIntValue;
                            requestParams.setLoadRetryTimes(3);
                            Boolean bool = Boolean.TRUE;
                            requestParams.setEnableCDNCache(bool);
                            requestParams.setEnableMemoryCache(bool);
                            requestParams.LJIILLIIL = NetWorker.TTNet;
                            ECMallColdStartResourceForestHelper.LIZ(str, requestParams, new ALambdaS6S1310000_51(z, (boolean) this, (ECMallColdStartResourcePreloadHelper) str, (String) function1, (Function1<? super Boolean, Unit>) eCMarketingAnimationModel, (ECMarketingAnimationModel) 0));
                        }
                    }
                }
            }
        }
    }

    public final void LJIIIZ(List list, Function1 function1, boolean z) {
        List<String> urls;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ECMarketingTemplateModel eCMarketingTemplateModel = (ECMarketingTemplateModel) it.next();
                if (eCMarketingTemplateModel != null && (urls = eCMarketingTemplateModel.getUrls()) != null) {
                    for (String str : urls) {
                        if (str != null) {
                            ((ArrayList) this.LJJII).add(str);
                            if (this.LJIILL == 0) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                this.LJIILL = jCurrentTimeMillis;
                                long j = this.LJIIIIZZ;
                                if (j == 0 || jCurrentTimeMillis < j) {
                                    this.LJIIIIZZ = jCurrentTimeMillis;
                                }
                            }
                            Lazy lazy = ECMallColdStartResourceForestHelper.LIZ;
                            boolean z2 = true;
                            RequestParams requestParams = new RequestParams(null, 1, null);
                            Integer cacheStrategy = eCMarketingTemplateModel.getCacheStrategy();
                            int iIntValue = 0;
                            if (cacheStrategy == null || cacheStrategy.intValue() != 1) {
                                z2 = false;
                            }
                            requestParams.LIZLLL = z2;
                            Integer cdnExpiredTime = eCMarketingTemplateModel.getCdnExpiredTime();
                            if (cdnExpiredTime != null) {
                                iIntValue = cdnExpiredTime.intValue();
                            }
                            requestParams.LJIJ = iIntValue;
                            requestParams.setLoadRetryTimes(3);
                            Boolean bool = Boolean.TRUE;
                            requestParams.setEnableCDNCache(bool);
                            requestParams.setEnableMemoryCache(bool);
                            requestParams.LJIILLIIL = NetWorker.TTNet;
                            ECMallColdStartResourceForestHelper.LIZ(str, requestParams, new ALambdaS6S1310000_51(z, (boolean) this, (ECMallColdStartResourcePreloadHelper) str, (String) function1, (Function1<? super Boolean, Unit>) eCMarketingTemplateModel, (ECMarketingTemplateModel) 1));
                        }
                    }
                }
            }
        }
    }

    public final void LJ(String str, List list, boolean z) {
        int i;
        String str2;
        int iIntValue;
        int iIntValue2;
        String str3;
        int iIntValue3;
        int iIntValue4;
        String str4;
        int iIntValue5;
        int iIntValue6;
        List<String> urls;
        int iIntValue7 = 0;
        if (list != null) {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                ECMarketingCommonModel eCMarketingCommonModel = (ECMarketingCommonModel) it.next();
                if (eCMarketingCommonModel != null && (urls = eCMarketingCommonModel.getUrls()) != null) {
                    Iterator<T> it2 = urls.iterator();
                    while (it2.hasNext()) {
                        if (it2.next() != null) {
                            i++;
                        }
                    }
                }
            }
            if (i > 0) {
                this.LJII.add(str);
            }
        } else {
            i = 0;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1185250696) {
            if (iHashCode != 314070383) {
                if (iHashCode == 1981727545 && str.equals("templates")) {
                    Map<String, Integer> map = this.LJIJJ;
                    if (z) {
                        str4 = "high";
                    } else {
                        str4 = "medium";
                    }
                    map.put(str4, Integer.valueOf(i));
                    Map<String, Integer> map2 = this.LJIJJ;
                    Integer num = map2.get("high");
                    if (num != null) {
                        iIntValue5 = num.intValue();
                    } else {
                        iIntValue5 = 0;
                    }
                    Integer num2 = this.LJIJJ.get("medium");
                    if (num2 != null) {
                        iIntValue6 = num2.intValue();
                    } else {
                        iIntValue6 = 0;
                    }
                    map2.put("total", Integer.valueOf(iIntValue5 + iIntValue6));
                }
            } else if (str.equals("animations")) {
                Map<String, Integer> map3 = this.LJIJI;
                if (z) {
                    str3 = "high";
                } else {
                    str3 = "medium";
                }
                map3.put(str3, Integer.valueOf(i));
                Map<String, Integer> map4 = this.LJIJI;
                Integer num3 = map4.get("high");
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                Integer num4 = this.LJIJI.get("medium");
                if (num4 != null) {
                    iIntValue4 = num4.intValue();
                } else {
                    iIntValue4 = 0;
                }
                map4.put("total", Integer.valueOf(iIntValue3 + iIntValue4));
            }
        } else if (str.equals("images")) {
            Map<String, Integer> map5 = this.LJIJ;
            if (z) {
                str2 = "high";
            } else {
                str2 = "medium";
            }
            map5.put(str2, Integer.valueOf(i));
            Map<String, Integer> map6 = this.LJIJ;
            Integer num5 = map6.get("high");
            if (num5 != null) {
                iIntValue = num5.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num6 = this.LJIJ.get("medium");
            if (num6 != null) {
                iIntValue2 = num6.intValue();
            } else {
                iIntValue2 = 0;
            }
            map6.put("total", Integer.valueOf(iIntValue + iIntValue2));
        }
        Map<String, Integer> map7 = this.LJIJJLI;
        Integer num7 = map7.get("count");
        if (num7 != null) {
            iIntValue7 = num7.intValue();
        }
        map7.put("count", Integer.valueOf(iIntValue7 + i));
    }
}
