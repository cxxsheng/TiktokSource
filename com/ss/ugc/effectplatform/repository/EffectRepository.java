package com.ss.ugc.effectplatform.repository;

import X.C0G8R;
import X.C0G8S;
import X.C2315771Fe0;
import X.C2316291Feq;
import X.C2316511FfC;
import X.C2316561FfH;
import X.C2316701FfV;
import X.C2316831Ffi;
import X.C2316971Ffw;
import X.C2317221FgL;
import X.C2318031Fhe;
import X.InterfaceC2315181Fd3;
import X.InterfaceC2315761Fdz;
import X.InterfaceC2316841Ffj;
import X.RunnableC2316581FfJ;
import bytekn.foundation.task.TaskStrategyType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.ConvertOidToUrlResponse;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import com.ss.ugc.effectplatform.model.net.ResourceUrl;
import com.ss.ugc.effectplatform.model.net.SearchEffectResponseV2;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.task.DownloadEffectTask;
import com.ss.ugc.effectplatform.task.FetchEffectFromCacheTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class EffectRepository {
    public final EffectConfig LIZ;
    public final C2316701FfV<String, String> LIZIZ;
    public final Lazy LIZJ;
    public final C0G8S LIZLLL;

    public final void LJFF(long j) {
        InterfaceC2315181Fd3 interfaceC2315181Fd3 = this.LIZ.LJJIII.LIZ;
        if (interfaceC2315181Fd3 != null) {
            interfaceC2315181Fd3.LIZLLL(j, new ALambdaS986S0100000_50(this, 21));
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0G8S] */
    public EffectRepository(EffectConfig effectConfig) {
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.LIZ = effectConfig;
        this.LIZIZ = new C2316701FfV<>(true);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 462));
        this.LIZLLL = new C0G8R() { // from class: X.0G8S
            @Override // X.C0G8R
            public final void LIZ(List<? extends Effect> effectList, final C0G8P listener) {
                String uri;
                Intrinsics.checkNotNullParameter(effectList, "effectList");
                Intrinsics.checkNotNullParameter(listener, "listener");
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Effect effect : effectList) {
                    Integer url_type = effect.getIcon_url().getUrl_type();
                    if (url_type != null && url_type.intValue() == 1 && (uri = effect.getIcon_url().getUri()) != null) {
                        linkedHashMap.put(uri, effect);
                    }
                }
                C2316291Feq c2316291Feq = this.LIZ.LIZ.LJJJJJL;
                if (c2316291Feq != null) {
                    String str = c2316291Feq.LIZ;
                    String str2 = c2316291Feq.LIZIZ;
                    if (str2 != null && str != null && (!linkedHashMap.isEmpty())) {
                        this.LIZ.LIZIZ(str, str2, CollectionsKt___CollectionsKt.toList(linkedHashMap.keySet()), new IEffectPlatformBaseListener<ConvertOidToUrlResponse>() { // from class: X.0G8O
                            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                            public final void onSuccess(ConvertOidToUrlResponse convertOidToUrlResponse) {
                                List<ResourceUrl> url_list;
                                ConvertOidToUrlResponse convertOidToUrlResponse2 = convertOidToUrlResponse;
                                if (convertOidToUrlResponse2 != null && (url_list = convertOidToUrlResponse2.getUrl_list()) != null) {
                                    Map<String, Effect> map = linkedHashMap;
                                    for (ResourceUrl resourceUrl : url_list) {
                                        Effect effect2 = map.get(resourceUrl.getOid());
                                        if (effect2 != null) {
                                            effect2.getIcon_url().setUrl_list(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new String[]{resourceUrl.getMain_url(), resourceUrl.getBackup_url()}));
                                        }
                                    }
                                }
                                listener.onSuccess();
                            }

                            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                            public final void onFail(ConvertOidToUrlResponse convertOidToUrlResponse, ExceptionResult exception) {
                                Intrinsics.checkNotNullParameter(exception, "exception");
                                listener.LIZ(exception);
                            }
                        });
                        return;
                    }
                }
                listener.onSuccess();
            }
        };
    }

    public final void LJ(final String str, final Map map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            final EffectConfig effectConfig = this.LIZ;
            c2316561FfH.LIZ(new BaseNetworkTask<RecommendSearchWordsResponse, RecommendSearchWordsResponse>(effectConfig, str, strLIZ, map) { // from class: X.1FfP
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final Map<String, String> LJIJ;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return 10003;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    String str2 = this.LJIIZILJ;
                    if (str2 != null) {
                        mapLIZ.put("panel", str2);
                    }
                    Map<String, String> map2 = this.LJIJ;
                    if (map2 != null) {
                        mapLIZ.putAll(map2);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/search/recommend"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, RecommendSearchWordsResponse.class);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = str;
                    this.LJIJ = map;
                }
            });
        }
    }

    public final void LIZLLL(List list, Map map, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(new C2317221FgL(this.LIZ, list, strLIZ, map, this.LIZLLL));
        }
    }

    public final void LIZJ(final Effect effect, final C2315771Fe0 fetchEffectConfig, final InterfaceC2315761Fdz interfaceC2315761Fdz) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(fetchEffectConfig, "fetchEffectConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2316971Ffw.LIZ());
        sb.append(" - ");
        sb.append(effect.getName());
        if (fetchEffectConfig.LIZ) {
            str = " - Ready";
        } else {
            str = "";
        }
        sb.append(str);
        final String strRelease = StringBuilderCache.release(sb);
        if (StringsKt__StringsKt.isBlank(effect.getId())) {
            if (interfaceC2315761Fdz != null) {
                interfaceC2315761Fdz.onFail(effect, new ExceptionResult(10014));
                return;
            }
            return;
        }
        if (interfaceC2315761Fdz != null) {
            this.LIZ.LJJJ.LIZIZ(strRelease, interfaceC2315761Fdz);
        }
        if (fetchEffectConfig.LIZ) {
            EffectConfig effectConfig = this.LIZ;
            C2316561FfH c2316561FfH = effectConfig.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(new FetchEffectFromCacheTask(effect, effectConfig, strRelease));
                return;
            }
            return;
        }
        C2316291Feq c2316291Feq = this.LIZ.LJJJJJL;
        String str3 = null;
        if (c2316291Feq == null) {
            str2 = null;
        } else {
            str2 = c2316291Feq.LIZIZ;
            str3 = c2316291Feq.LIZ;
        }
        final String uri = effect.getFile_url().getUri();
        Integer url_type = effect.getFile_url().getUrl_type();
        if (url_type != null && url_type.intValue() == 1 && uri != null && !StringsKt__StringsKt.isBlank(uri) && str2 != null && str3 != null) {
            LIZIZ(str3, str2, CollectionsKt__CollectionsJVMKt.listOf(uri), new IEffectPlatformBaseListener<ConvertOidToUrlResponse>() { // from class: X.0G8T
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(ConvertOidToUrlResponse convertOidToUrlResponse) {
                    List<ResourceUrl> url_list;
                    ConvertOidToUrlResponse convertOidToUrlResponse2 = convertOidToUrlResponse;
                    if (convertOidToUrlResponse2 != null && (url_list = convertOidToUrlResponse2.getUrl_list()) != null) {
                        String str4 = uri;
                        Effect effect2 = effect;
                        for (ResourceUrl resourceUrl : url_list) {
                            if (Intrinsics.areEqual(str4, resourceUrl.getOid())) {
                                effect2.getFile_url().setUrl_list(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new String[]{resourceUrl.getMain_url(), resourceUrl.getBackup_url()}));
                            }
                        }
                    }
                    this.LIZ(effect, strRelease, new DownloadEffectTask(effect, this.LIZ, strRelease, fetchEffectConfig.LJ), fetchEffectConfig);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(ConvertOidToUrlResponse convertOidToUrlResponse, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    InterfaceC2315761Fdz interfaceC2315761Fdz2 = interfaceC2315761Fdz;
                    if (interfaceC2315761Fdz2 != null) {
                        interfaceC2315761Fdz2.onFail(effect, exception);
                    }
                }
            });
        } else {
            LIZ(effect, strRelease, new DownloadEffectTask(effect, this.LIZ, strRelease, fetchEffectConfig.LJ), fetchEffectConfig);
        }
    }

    public final void LIZIZ(String requestUrl, String scene, List oidList, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(oidList, "oidList");
        String strLIZ = C2316971Ffw.LIZ();
        this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(new C2316511FfC(this.LIZ, requestUrl, scene, oidList, strLIZ));
        }
    }

    public final void LIZ(Effect effect, String str, DownloadEffectTask task, C2315771Fe0 c2315771Fe0) {
        if (c2315771Fe0.LIZLLL) {
            C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                C2316831Ffi c2316831Ffi = c2315771Fe0.LJ;
                Intrinsics.checkNotNullParameter(task, "task");
                c2316561FfH.LIZIZ.LIZ(TaskStrategyType.PRELOAD, task, c2316831Ffi);
                return;
            }
            return;
        }
        if (ArraysKt___ArraysKt.contains(this.LIZ.LJJJJIZL, effect.getPanel()) && this.LIZ.LJJJJI) {
            String strExpectedMd5 = EffectKt.expectedMd5(effect);
            if (strExpectedMd5 != null) {
                this.LIZIZ.put(strExpectedMd5, str);
            }
            C2316561FfH c2316561FfH2 = this.LIZ.LJJIIZ;
            if (c2316561FfH2 != null) {
                boolean z = c2315771Fe0.LIZIZ;
                boolean z2 = c2315771Fe0.LIZJ;
                Intrinsics.checkNotNullParameter(task, "task");
                if (C2316561FfH.LJIIJ) {
                    C2316831Ffi c2316831Ffi2 = new C2316831Ffi();
                    c2316831Ffi2.LIZJ = z;
                    c2316831Ffi2.LIZLLL = z2;
                    c2316561FfH2.LIZIZ.LIZ(TaskStrategyType.DOWNLOAD, task, c2316831Ffi2);
                    return;
                }
                c2316561FfH2.LJIIIZ.put(task.getId(), Long.valueOf(System.currentTimeMillis()));
                if (z) {
                    task.LJIJI = 1L;
                    task.LJIJJ = System.currentTimeMillis();
                    c2316561FfH2.LJ.add(0, task);
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[TaskManager][加入队头][");
                    sb.append(task.getId());
                    sb.append(']');
                    String strRelease = StringBuilderCache.release(sb);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZJ("JKL", strRelease);
                } else {
                    task.LJIJI = 0L;
                    task.LJIJJ = System.currentTimeMillis();
                    c2316561FfH2.LJ.add(task);
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[TaskManager][加入队尾][");
                    sb2.append(task.getId());
                    sb2.append(']');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZJ("JKL", strRelease2);
                }
                task.LJII();
                if (z2) {
                    if (task.LJI) {
                        C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[暂停][TaskManager][不停][插入任务:");
                        sb3.append(task.getId());
                        sb3.append(" 已运行]");
                        String strRelease3 = StringBuilderCache.release(sb3);
                        c2318031Fhe3.getClass();
                        C2318031Fhe.LIZ("JKL", strRelease3);
                    } else if (c2316561FfH2.LIZLLL.size() + c2316561FfH2.LJII.LIZIZ() < c2316561FfH2.LIZ) {
                        C2318031Fhe c2318031Fhe4 = C2318031Fhe.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[暂停][TaskManager][不停][");
                        sb4.append(c2316561FfH2.LIZLLL.keySet());
                        sb4.append("][插入任务:");
                        sb4.append(task.getId());
                        sb4.append(']');
                        String strRelease4 = StringBuilderCache.release(sb4);
                        c2318031Fhe4.getClass();
                        C2318031Fhe.LIZ("JKL", strRelease4);
                    } else {
                        C2318031Fhe c2318031Fhe5 = C2318031Fhe.LIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[暂停][TaskManager][停][");
                        sb5.append(c2316561FfH2.LIZLLL.keySet());
                        sb5.append("][插入任务:");
                        sb5.append(task.getId());
                        sb5.append(']');
                        String strRelease5 = StringBuilderCache.release(sb5);
                        c2318031Fhe5.getClass();
                        C2318031Fhe.LIZIZ("JKL", strRelease5, null);
                        c2316561FfH2.LJII.LIZJ();
                        InterfaceC2316841Ffj interfaceC2316841Ffj = null;
                        for (InterfaceC2316841Ffj interfaceC2316841Ffj2 : c2316561FfH2.LIZLLL.values()) {
                            if (interfaceC2316841Ffj2 instanceof BaseTask) {
                                interfaceC2316841Ffj2.getClass();
                                if ((interfaceC2316841Ffj2 instanceof DownloadEffectTask) && (interfaceC2316841Ffj == null || interfaceC2316841Ffj.getLevel() > interfaceC2316841Ffj2.getLevel() || interfaceC2316841Ffj.getModifyTime() > interfaceC2316841Ffj2.getModifyTime())) {
                                    interfaceC2316841Ffj = interfaceC2316841Ffj2;
                                }
                            }
                        }
                        if (interfaceC2316841Ffj != null) {
                            C2318031Fhe c2318031Fhe6 = C2318031Fhe.LIZ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("[暂停][TaskManager][执行-Start][任务 - ");
                            sb6.append(interfaceC2316841Ffj.getId());
                            sb6.append(']');
                            String strRelease6 = StringBuilderCache.release(sb6);
                            c2318031Fhe6.getClass();
                            C2318031Fhe.LIZIZ("JKL", strRelease6, null);
                            c2316561FfH2.LJFF.add(interfaceC2316841Ffj);
                            interfaceC2316841Ffj.pause();
                            c2316561FfH2.LIZLLL.remove(interfaceC2316841Ffj.getId());
                            interfaceC2316841Ffj.setModifyTime(System.currentTimeMillis());
                            if (interfaceC2316841Ffj instanceof BaseTask) {
                                ((BaseTask) interfaceC2316841Ffj).LIZLLL = false;
                            }
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("[暂停][TaskManager][执行-End][任务 - ");
                            sb7.append(interfaceC2316841Ffj.getId());
                            sb7.append(']');
                            C2318031Fhe.LIZIZ("JKL", StringBuilderCache.release(sb7), null);
                        }
                    }
                }
                c2316561FfH2.LIZJ.execute(new RunnableC2316581FfJ(c2316561FfH2));
                return;
            }
            return;
        }
        C2316561FfH c2316561FfH3 = this.LIZ.LJJIIZ;
        if (c2316561FfH3 == null) {
            return;
        }
        c2316561FfH3.LIZ(task);
    }

    public final void LJI(final int i, final int i2, IEffectPlatformBaseListener iEffectPlatformBaseListener, final String searchId, final String keyword, final String str, final Map map) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            this.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            final EffectConfig effectConfig = this.LIZ;
            c2316561FfH.LIZ(new BaseNetworkTask<SearchEffectResponseV2, SearchEffectResponseV2>(i, i2, effectConfig, searchId, keyword, str, strLIZ, map) { // from class: X.1FfK
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final String LJIJ;
                public final int LJIJI;
                public final int LJIJJ;
                public final String LJIJJLI;
                public final Map<String, String> LJIL;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return 10014;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    String str2 = this.LJIIZILJ;
                    if (str2 != null) {
                        mapLIZ.put("search_id", str2);
                    }
                    mapLIZ.put("keyword", this.LJIJ);
                    mapLIZ.put("cursor", String.valueOf(this.LJIJJ));
                    mapLIZ.put("count", String.valueOf(this.LJIJI));
                    String str3 = this.LJIJJLI;
                    if (str3 != null) {
                        mapLIZ.put("panel", str3);
                    }
                    Map<String, String> map2 = this.LJIL;
                    if (map2 != null) {
                        mapLIZ.putAll(map2);
                    }
                    C2314561Fc3.LIZ(mapLIZ);
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/search/effects"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, SearchEffectResponseV2.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIJ(long j, long j2, long j3, String json, AbstractC2317351FgY abstractC2317351FgY) {
                    SearchEffectResponseV2 result = (SearchEffectResponseV2) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(json, "json");
                    Intrinsics.checkNotNullParameter(result, "result");
                    super.LJIJ(j, j2, j3, json, result);
                    ArrayList arrayList = new ArrayList();
                    SearchEffectModel data = result.getData();
                    if (data != null) {
                        List<Effect> effects = data.getEffects();
                        if (effects != null) {
                            arrayList.addAll(effects);
                        }
                        List<Effect> bind_effects = data.getBind_effects();
                        if (bind_effects != null) {
                            arrayList.addAll(bind_effects);
                        }
                        List<Effect> collection = data.getCollection();
                        if (collection != null) {
                            arrayList.addAll(collection);
                        }
                    }
                    C2314561Fc3.LIZIZ(this.LJIILLIIL, arrayList, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(keyword, "keyword");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = searchId;
                    this.LJIJ = keyword;
                    this.LJIJI = i;
                    this.LJIJJ = i2;
                    this.LJIJJLI = str;
                    this.LJIL = map;
                }
            });
        }
    }
}
