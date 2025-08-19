package com.ss.android.ugc.aweme.legoimpl.task;

import X.C0GU1;
import X.C1763960vtX;
import X.C1793080weV;
import X.C1G59;
import X.C2316561FfH;
import X.C2316971Ffw;
import X.C2317371Fga;
import X.C530450KkS;
import Y.ACallableS392S0100000_4;
import android.app.Application;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoimpl.task.TCPreFetchEffectTask;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.model.net.EffectListPreloadResponse;
import com.ss.ugc.effectplatform.model.net.PreloadDataModel;
import com.ss.ugc.effectplatform.model.net.PreloadedEffectsRecord;
import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import com.ss.ugc.effectplatform.repository.EffectRepository;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class TCPreFetchEffectTask extends AVLegoTask {
    public static final AtomicBoolean e = new AtomicBoolean();
    public C0GU1 a;
    public final C1793080weV b = new C1793080weV(0);
    public final C1793080weV c = new C1793080weV(0);
    public final CopyOnWriteArrayList<PreloadDataModel> d = new CopyOnWriteArrayList<>();

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        EffectPlatform effectPlatform;
        if (!e.compareAndSet(false, true)) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (context == null || !ABManager.getInstance().getBooleanValue(true, "enable_prefetch_effects", 31744, false) || FileCacheManagerServiceImpl.LJIIJ().isDeepCleanDowngrade()) {
            return;
        }
        try {
            Application application = C2317371Fga.LIZ;
            Intrinsics.checkNotNullExpressionValue(application, "application");
            final C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(application, false, null);
            C2317371Fga.LIZLLL(false);
            EffectManager effectManager = c0gu1LIZIZ.getEffectManager();
            if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
                IEffectPlatformBaseListener<EffectListPreloadResponse> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<EffectListPreloadResponse>() { // from class: X.1FId
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(EffectListPreloadResponse effectListPreloadResponse) {
                        final EffectListPreloadResponse response = effectListPreloadResponse;
                        Intrinsics.checkNotNullParameter(response, "response");
                        C1G59.LIZJ(C530450KkS.LIZIZ, "tc21 pre fetch effect list success");
                        this.LIZ.b.LIZLLL(response.getPreloadEffectList().size());
                        final TCPreFetchEffectTask tCPreFetchEffectTask = this.LIZ;
                        final C0GU1 c0gu1 = c0gu1LIZIZ;
                        Runnable runnable = new Runnable() { // from class: X.1FIb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String extra;
                                List<Effect> preloadEffectList = response.getPreloadEffectList();
                                final C0GU1 c0gu12 = c0gu1;
                                final TCPreFetchEffectTask tCPreFetchEffectTask2 = tCPreFetchEffectTask;
                                final EffectListPreloadResponse effectListPreloadResponse2 = response;
                                Iterator<T> it = preloadEffectList.iterator();
                                while (it.hasNext()) {
                                    final Effect effect = new Effect((Effect) it.next());
                                    final boolean z = true;
                                    if (!effect.getTypes().contains("MV")) {
                                        try {
                                            extra = effect.getExtra();
                                        } catch (JSONException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg2.ta.tcp1", "ismvef", "org/json/JSONException", ProfileManager.VERSION);
                                        }
                                        if (extra == null || new JSONObject(extra).optInt("template_min_material", -1) <= 0) {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()).getAbsolutePath());
                                        String str = File.separator;
                                        sb.append(str);
                                        sb.append("mvtheme");
                                        sb.append(str);
                                        sb.append("mvres");
                                        sb.append(str);
                                        sb.append(effect.getId());
                                        effect.setUnzipPath(StringBuilderCache.release(sb));
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(effect.getUnzipPath());
                                        sb2.append(".zip");
                                        effect.setZipPath(StringBuilderCache.release(sb2));
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (c0gu12.LJIJI(effect)) {
                                        tCPreFetchEffectTask2.LIZLLL(c0gu12.getEffectManager(), effectListPreloadResponse2, effect);
                                    } else {
                                        final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        final Ref.LongRef longRef = new Ref.LongRef();
                                        IFetchEffectListener iFetchEffectListener = new IFetchEffectListener() { // from class: X.1FIc
                                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                            public final void onStart(Effect effect2) {
                                            }

                                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                            public final void onSuccess(Effect effect2) {
                                                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("tc21 pre fetch effect success, id=");
                                                sb3.append(effect.getEffectId());
                                                C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb3));
                                                TCPreFetchEffectTask tCPreFetchEffectTask3 = tCPreFetchEffectTask2;
                                                String effectId = effect.getEffectId();
                                                long jCurrentTimeMillis3 = System.currentTimeMillis() - longRef.element;
                                                long j = jCurrentTimeMillis2;
                                                boolean z2 = z;
                                                tCPreFetchEffectTask3.getClass();
                                                TCPreFetchEffectTask.LIZ(true, effectId, jCurrentTimeMillis3, j, z2, null);
                                                tCPreFetchEffectTask2.LIZLLL(c0gu12.getEffectManager(), effectListPreloadResponse2, effect);
                                            }

                                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                            public final void onFail(Effect effect2, ExceptionResult e3) {
                                                Intrinsics.checkNotNullParameter(e3, "e");
                                                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("tc21 pre fetch effects failed, id=");
                                                sb3.append(effect.getEffectId());
                                                sb3.append(", error=");
                                                sb3.append(e3.getMsg());
                                                C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb3));
                                                TCPreFetchEffectTask tCPreFetchEffectTask3 = tCPreFetchEffectTask2;
                                                String effectId = effect.getEffectId();
                                                long jCurrentTimeMillis3 = System.currentTimeMillis() - longRef.element;
                                                long j = jCurrentTimeMillis2;
                                                boolean z2 = z;
                                                tCPreFetchEffectTask3.getClass();
                                                TCPreFetchEffectTask.LIZ(false, effectId, jCurrentTimeMillis3, j, z2, e3);
                                                tCPreFetchEffectTask2.LIZLLL(c0gu12.getEffectManager(), effectListPreloadResponse2, effect2);
                                            }
                                        };
                                        longRef.element = System.currentTimeMillis();
                                        if (z) {
                                            tCPreFetchEffectTask2.getClass();
                                            if (tCPreFetchEffectTask2.a == null) {
                                                tCPreFetchEffectTask2.a = EffectService.getInstance().createMvEffectPlatform(C2317371Fga.LIZ);
                                            }
                                            C0GU1 c0gu13 = tCPreFetchEffectTask2.a;
                                            if (c0gu13 != null) {
                                                c0gu13.fetchEffect(effect, iFetchEffectListener);
                                            }
                                        } else {
                                            c0gu12.fetchEffect(effect, iFetchEffectListener);
                                        }
                                    }
                                }
                            }
                        };
                        tCPreFetchEffectTask.getClass();
                        Task.call(new ACallableS392S0100000_4(runnable, 24), ThreadPoolHelper.getBackgroundExecutor());
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(EffectListPreloadResponse effectListPreloadResponse, com.ss.ugc.effectplatform.model.ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tc21 pre fetch effect list failed, e=");
                        sb.append(exception.LIZIZ);
                        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                    }
                };
                EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
                effectRepositoryLJIILIIL.getClass();
                final String strLIZ = C2316971Ffw.LIZ();
                effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
                C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
                if (c2316561FfH != null) {
                    final EffectConfig effectConfig = effectRepositoryLJIILIIL.LIZ;
                    c2316561FfH.LIZ(new BaseNetworkTask<EffectListPreloadResponse, EffectListPreloadResponse>(effectConfig, strLIZ) { // from class: X.1Fe6
                        public final EffectConfig LJIILLIIL;
                        public final boolean LJIIZILJ;

                        @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                        public final int LJIIJJI() {
                            return 10014;
                        }

                        @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                        public final NetRequest LJIIIZ() {
                            String json;
                            Object objCreateFailure;
                            IJsonConverter iJsonConverter;
                            String strConvertObjToJson;
                            IJsonConverter iJsonConverter2;
                            String strConvertObjToJson2;
                            EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                            EffectConfig effectConfig2 = this.LJIILLIIL;
                            boolean z = this.LJIIZILJ;
                            effectRequestUtil.getClass();
                            boolean z2 = false;
                            HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, false, z);
                            InterfaceC2315181Fd3 interfaceC2315181Fd3 = this.LJIILLIIL.LJJIII.LIZ;
                            Object obj = null;
                            if (interfaceC2315181Fd3 == null) {
                                json = null;
                            } else {
                                json = interfaceC2315181Fd3.queryToValue("preloaded_effects");
                            }
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            if (json == null || StringsKt__StringsKt.isBlank(json)) {
                                z2 = true;
                            }
                            String str = ProfileManager.VERSION;
                            if (!z2) {
                                try {
                                    IJsonConverter iJsonConverter3 = this.LJIILLIIL.LJIJJLI;
                                    if (iJsonConverter3 == null) {
                                        objCreateFailure = null;
                                    } else {
                                        KClass cls = Reflection.getOrCreateKotlinClass(PreloadedEffectsRecord.class);
                                        Intrinsics.checkNotNullParameter(json, "json");
                                        Intrinsics.checkNotNullParameter(cls, "cls");
                                        objCreateFailure = (PreloadedEffectsRecord) iJsonConverter3.LIZ.convertJsonToObj(json, JvmClassMappingKt.getJavaClass(cls));
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.u.eff1.ta.PreFetchEffectTask", "bure", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                    obj = objCreateFailure;
                                }
                                PreloadedEffectsRecord preloadedEffectsRecord = (PreloadedEffectsRecord) obj;
                                if (preloadedEffectsRecord != null) {
                                    List<PreloadDataModel> effect_list = preloadedEffectsRecord.getEffect_list();
                                    if (effect_list != null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj2 : effect_list) {
                                            if (!StringsKt__StringsKt.isBlank(((PreloadDataModel) obj2).getMd5())) {
                                                arrayList3.add(obj2);
                                            }
                                        }
                                        Iterator it = arrayList3.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(((PreloadDataModel) it.next()).getMd5());
                                        }
                                    }
                                    List<PreloadDataModel> model_list = preloadedEffectsRecord.getModel_list();
                                    if (model_list != null) {
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj3 : model_list) {
                                            if (!StringsKt__StringsKt.isBlank(((PreloadDataModel) obj3).getMd5())) {
                                                arrayList4.add(obj3);
                                            }
                                        }
                                        Iterator it2 = arrayList4.iterator();
                                        while (it2.hasNext()) {
                                            arrayList2.add(((PreloadDataModel) it2.next()).getMd5());
                                        }
                                    }
                                }
                            }
                            if ((!arrayList.isEmpty()) && (iJsonConverter2 = this.LJIILLIIL.LJIJJLI) != null && (strConvertObjToJson2 = iJsonConverter2.LIZ.convertObjToJson(arrayList)) != null) {
                                mapLIZ.put("preloaded_effects", strConvertObjToJson2);
                            }
                            if ((!arrayList2.isEmpty()) && (iJsonConverter = this.LJIILLIIL.LJIJJLI) != null && (strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(arrayList2)) != null) {
                                mapLIZ.put("preloaded_models", strConvertObjToJson);
                            }
                            if (!this.LJIILLIIL.LJJJJZ) {
                                str = "0";
                            }
                            mapLIZ.put("model_mapping", str);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((Object) this.LJIILLIIL.LJJIIZI);
                            sb.append((Object) this.LJIILLIIL.LIZ);
                            sb.append("/v3/effect/preload");
                            return new NetRequest(C423000GbX.LIZ(mapLIZ, StringBuilderCache.release(sb)), null, HTTPMethod.GET, null, null, null, null, 250);
                        }

                        @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                        public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                            Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                            Intrinsics.checkNotNullParameter(responseString, "responseString");
                            return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, EffectListPreloadResponse.class);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                            Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                            Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                            this.LJIILLIIL = effectConfig;
                            this.LJIIZILJ = false;
                        }

                        @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                        public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                            EffectListPreloadResponse result = (EffectListPreloadResponse) abstractC2317351FgY;
                            Intrinsics.checkNotNullParameter(result, "result");
                            List<Effect> data = result.getData();
                            if (data != null) {
                                for (Effect effect : data) {
                                    effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                                }
                            }
                            List<Effect> collection = result.getCollection();
                            if (collection != null) {
                                for (Effect effect2 : collection) {
                                    effect2.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect2.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                                }
                            }
                            List<Effect> bind_effects = result.getBind_effects();
                            if (bind_effects != null) {
                                for (Effect effect3 : bind_effects) {
                                    effect3.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect3.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                                }
                            }
                            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                            List<String> url_prefix = result.getUrl_prefix();
                            List<Effect> data2 = result.getData();
                            c2314821FcT.getClass();
                            C2314821FcT.LJIIIIZZ(url_prefix, data2);
                            C2314821FcT.LJIIIIZZ(result.getUrl_prefix(), result.getCollection());
                            C2314821FcT.LJIIIIZZ(result.getUrl_prefix(), result.getBind_effects());
                            C2314821FcT.LJ(this.LJIILLIIL.LJIIIZ, result.getData());
                            C2314821FcT.LJ(this.LJIILLIIL.LJIIIZ, result.getCollection());
                            C2314821FcT.LJ(this.LJIILLIIL.LJIIIZ, result.getBind_effects());
                            super.LJIIZILJ(j, j2, j3, result);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg2.ta.tcp", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LIZLLL(final EffectManager effectManager, final EffectListPreloadResponse effectListPreloadResponse, Effect effect) {
        String effectId;
        String uri;
        if (effect != null && (effectId = effect.getEffectId()) != null && !StringsKt__StringsKt.isBlank(effectId) && (uri = effect.getFileUrl().getUri()) != null && !StringsKt__StringsKt.isBlank(uri)) {
            CopyOnWriteArrayList<PreloadDataModel> copyOnWriteArrayList = this.d;
            String effect_id = effect.getEffect_id();
            String uri2 = effect.getFileUrl().getUri();
            Intrinsics.checkNotNull(uri2);
            copyOnWriteArrayList.add(new PreloadDataModel(effect_id, uri2));
        }
        if (this.c.LIZJ() != this.b.LIZIZ()) {
            return;
        }
        Task.call(new ACallableS392S0100000_4(new Runnable() { // from class: X.1FIg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                ExtendedUrlModel file_url;
                String uri3;
                String uri4;
                EffectPlatform effectPlatform;
                List<ModelInfo> arithmetics = effectListPreloadResponse.getArithmetics();
                if (arithmetics != null && !arithmetics.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    EffectManager effectManager2 = effectManager;
                    if (effectManager2 != null && (effectPlatform = effectManager2.getEffectPlatform()) != null) {
                        effectPlatform.LJJIFFI(new PreloadedEffectsRecord(this.d, null), effectListPreloadResponse.getPreloading_effect_id_list(), effectListPreloadResponse.getPreloading_model_list());
                        return;
                    }
                    return;
                }
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                List<ModelInfo> arithmetics2 = effectListPreloadResponse.getArithmetics();
                if (arithmetics2 != null) {
                    for (ModelInfo modelInfo : arithmetics2) {
                        String name = modelInfo.getName();
                        if (name != null && !StringsKt__StringsKt.isBlank(name) && (file_url = modelInfo.getFile_url()) != null && (uri3 = file_url.getUri()) != null && !StringsKt__StringsKt.isBlank(uri3)) {
                            arrayList.add(modelInfo.getName());
                            String name2 = modelInfo.getName();
                            ExtendedUrlModel file_url2 = modelInfo.getFile_url();
                            if (file_url2 != null) {
                                uri4 = file_url2.getUri();
                            } else {
                                uri4 = null;
                            }
                            Intrinsics.checkNotNull(uri4);
                            arrayList2.add(new PreloadDataModel(name2, uri4));
                        }
                    }
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                AlgorithmRepository algorithmRepositoryLIZ = C0SDT.LIZ();
                String[] modelNames = (String[]) arrayList.toArray(new String[0]);
                final TCPreFetchEffectTask tCPreFetchEffectTask = this;
                final EffectManager effectManager3 = effectManager;
                final EffectListPreloadResponse effectListPreloadResponse2 = effectListPreloadResponse;
                IEffectPlatformBaseListener<String[]> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<String[]>() { // from class: X.1FIf
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(String[] result) {
                        EffectPlatform effectPlatform2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tc21 pre fetch model success, id=");
                        sb.append(arrayList);
                        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                        TCPreFetchEffectTask tCPreFetchEffectTask2 = tCPreFetchEffectTask;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        tCPreFetchEffectTask2.getClass();
                        TCPreFetchEffectTask.LIZ(true, "models", jCurrentTimeMillis2, 0L, false, null);
                        EffectManager effectManager4 = effectManager3;
                        if (effectManager4 != null && (effectPlatform2 = effectManager4.getEffectPlatform()) != null) {
                            effectPlatform2.LJJIFFI(new PreloadedEffectsRecord(tCPreFetchEffectTask.d, arrayList2), effectListPreloadResponse2.getPreloading_effect_id_list(), effectListPreloadResponse2.getPreloading_model_list());
                        }
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(String[] strArr, com.ss.ugc.effectplatform.model.ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tc21 pre fetch effects failed, id=");
                        sb.append(arrayList);
                        sb.append(", error=");
                        sb.append(exception.LIZIZ);
                        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                        TCPreFetchEffectTask tCPreFetchEffectTask2 = tCPreFetchEffectTask;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        ExceptionResult oldExceptionResult = ListenerAdaptExtKt.toOldExceptionResult(exception);
                        tCPreFetchEffectTask2.getClass();
                        TCPreFetchEffectTask.LIZ(false, "models", jCurrentTimeMillis2, 0L, false, oldExceptionResult);
                    }
                };
                Intrinsics.checkNotNullParameter(modelNames, "modelNames");
                algorithmRepositoryLIZ.LIZJ(0, modelNames, iEffectPlatformBaseListener);
            }
        }, 24), ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LIZ(final boolean z, final String str, final long j, final long j2, final boolean z2, final ExceptionResult exceptionResult) {
        Task.call(new ACallableS392S0100000_4(new Runnable() { // from class: com.ss.android.ugc.aweme.legoimpl.task.TCPreFetchEffectTask$monitorFetchEffect$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                int i;
                try {
                    int i2 = 0;
                    if (z) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    JSONObject jSONObject = new JSONObject();
                    String str2 = str;
                    long j3 = j;
                    long j4 = j2;
                    boolean z3 = z2;
                    ExceptionResult exceptionResult2 = exceptionResult;
                    jSONObject.put("status", i);
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put("effect_id", str2);
                    jSONObject.put("duration", j3);
                    jSONObject.put("time", j4);
                    if (z3) {
                        i2 = 1;
                    }
                    jSONObject.put("mv", i2);
                    if (exceptionResult2 != null) {
                        jSONObject.put("error_code", exceptionResult2.getErrorCode());
                        jSONObject.put("error_msg", exceptionResult2.getMsg());
                    }
                    C1763960vtX.LIZLLL("effectplatform_prefetch_effects", i, jSONObject);
                    CreativeMonitorExperiment.LJII("effectplatform_prefetch_effects", new ALambdaS896S0100000_12(jSONObject, 506));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg2.ta.TCPreFetchEffectTask$monitorFetchEffect$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJIIIZ(C530450KkS.LIZIZ, e2);
                }
            }
        }, 24), ThreadPoolHelper.getBackgroundExecutor());
    }
}
