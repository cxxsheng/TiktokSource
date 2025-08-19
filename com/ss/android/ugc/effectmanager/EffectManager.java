package com.ss.android.ugc.effectmanager;

import X.C028C;
import X.C0G3E;
import X.C0G8Z;
import X.C1020003s3;
import X.C2207331BKm;
import X.C2314141FbN;
import X.C2314821FcT;
import X.C2314931Fce;
import X.C2314991Fck;
import X.C2315551Fde;
import X.C2315771Fe0;
import X.C2316141Feb;
import X.C2316531FfE;
import X.C2316561FfH;
import X.C2316661FfR;
import X.C2316671FfS;
import X.C2316711FfW;
import X.C2316781Ffd;
import X.C2316791Ffe;
import X.C2316811Ffg;
import X.C2316831Ffi;
import X.C2316851Ffk;
import X.C2316971Ffw;
import X.C2317171FgG;
import X.C2317231FgM;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.C2318111Fhm;
import X.C2318121Fhn;
import X.C2318131Fho;
import X.C2318141Fhp;
import X.C2318151Fhq;
import X.C2318161Fhr;
import X.C613702Ku;
import X.C708990Rkk;
import X.InterfaceC2315181Fd3;
import X.InterfaceC2315761Fdz;
import X.InterfaceC2316841Ffj;
import X.InterfaceC2317111FgA;
import android.content.Context;
import bytekn.foundation.io.file.FileManager;
import bytekn.foundation.io.file.IOException;
import bytekn.foundation.task.TaskStrategyType;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IDownloadProviderEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectListResponseListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchHotEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchProviderEffect;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IRewardEffectsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IScanQRCodeListener;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.DownloadEffectExtra;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.android.ugc.effectmanager.effect.model.EffectQRCode;
import com.ss.android.ugc.effectmanager.effect.model.FetchHotEffectResponse;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.QueryRewardEffectsResponse;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt;
import com.ss.ugc.android.ckresource.cache.CKCacheManager;
import com.ss.ugc.android.ckresource.cache.ModelCleanStrategy;
import com.ss.ugc.android.davinciresource.jni.CKCacheInfo;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import com.ss.ugc.android.davinciresource.jni.CacheSource;
import com.ss.ugc.android.davinciresource.jni.CacheType;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.EpABConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.LocalPreloadResource;
import com.ss.ugc.effectplatform.model.QueryTopChecklistEffectsModel;
import com.ss.ugc.effectplatform.model.RankingCategoryListModel;
import com.ss.ugc.effectplatform.model.RankingDesignerInfoConvertModel;
import com.ss.ugc.effectplatform.model.RankingEffectInfoModel;
import com.ss.ugc.effectplatform.model.net.AddCustomizedEffectResponse;
import com.ss.ugc.effectplatform.model.net.CustomizedEffectDeleteResponse;
import com.ss.ugc.effectplatform.model.net.CustomizedEffectUpdateResponse;
import com.ss.ugc.effectplatform.model.net.CustomizedStickerCreateResponse;
import com.ss.ugc.effectplatform.model.net.GetCustomizedEffectIDData;
import com.ss.ugc.effectplatform.model.net.GetCustomizedEffectIDResponse;
import com.ss.ugc.effectplatform.model.net.GifProviderEffectListResponse;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import com.ss.ugc.effectplatform.model.net.InspirationFeedEffectsResponse;
import com.ss.ugc.effectplatform.model.net.PanelInfoCheckedResponse;
import com.ss.ugc.effectplatform.model.net.PreloadResponse;
import com.ss.ugc.effectplatform.model.net.ProviderEffectListResponse;
import com.ss.ugc.effectplatform.model.net.QueryCustomizedEffectsData;
import com.ss.ugc.effectplatform.model.net.QueryTopChecklistEffectsResponse;
import com.ss.ugc.effectplatform.model.net.RankingCategoryResponse;
import com.ss.ugc.effectplatform.model.net.RankingDesignerResponse;
import com.ss.ugc.effectplatform.model.net.RankingEffectResponse;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import com.ss.ugc.effectplatform.model.net.ResourceListResponse;
import com.ss.ugc.effectplatform.model.net.SearchEffectResponseV2;
import com.ss.ugc.effectplatform.model.net.StickerCategoryListResponse;
import com.ss.ugc.effectplatform.model.net.StickerUploadAuthKeyResponse;
import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import com.ss.ugc.effectplatform.repository.EffectDownloadManager;
import com.ss.ugc.effectplatform.repository.EffectRepository;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.task.DownloadProviderEffectTask;
import com.ss.ugc.effectplatform.task.FetchEffectListByIdsTask;
import com.ss.ugc.effectplatform.task.FetchPanelEffectListCacheTask;
import com.ss.ugc.effectplatform.task.FetchPanelInfoCheckedCacheTask;
import com.ss.ugc.effectplatform.task.ReadUpdateTagTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class EffectManager {
    public EffectPlatform effectPlatform;

    public final EffectPlatform getEffectPlatform() {
        return this.effectPlatform;
    }

    public final void removeListener() {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            effectPlatform.LIZ.LJJJ.destroy();
        }
    }

    public final void clearEffects() {
        final EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            final String strLIZ = C2316971Ffw.LIZ();
            BaseTask baseTask = new BaseTask(strLIZ) { // from class: X.1Fcx
                @Override // com.ss.ugc.effectplatform.task.BaseTask
                public final void LJFF() {
                }

                @Override // com.ss.ugc.effectplatform.task.BaseTask
                public final void LIZLLL() {
                    InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
                    if (interfaceC2315181Fd3 != null) {
                        interfaceC2315181Fd3.clear();
                    }
                    C2315081Fct.LIZ();
                    try {
                        FileManager fileManager = FileManager.LIZ;
                        String str = effectPlatform.LIZ.LJIIJ;
                        fileManager.getClass();
                        FileManager.LJIILJJIL(str);
                        C2314971Fci c2314971FciLIZ = C2315971FeK.LIZ(effectPlatform.LIZ.LJJIJIIJI);
                        if (c2314971FciLIZ != null) {
                            c2314971FciLIZ.LIZJ();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.EffectPlatform$clearEffects$clearTask$1", "exe", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            };
            C2316561FfH c2316561FfH = effectPlatform.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseTask);
            }
        }
    }

    public final EffectChannelResponse getCurrentEffectChannel() {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform == null) {
            return null;
        }
        return ((C2316141Feb) effectPlatform.LJI.getValue()).LIZ.LIZ;
    }

    public final void removeNotInLRU() {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            InterfaceC2315181Fd3 interfaceC2315181Fd3 = effectPlatform.LIZ.LJJIII.LIZ;
            if (interfaceC2315181Fd3 != null) {
                interfaceC2315181Fd3.LIZJ();
            }
        }
    }

    public final void destroy() {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            C2316561FfH c2316561FfH = effectPlatform.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                if (C2316561FfH.LJIIJ) {
                    c2316561FfH.LIZIZ.LIZ.LIZ();
                } else {
                    if (!c2316561FfH.LIZLLL.isEmpty()) {
                        for (Map.Entry<String, InterfaceC2316841Ffj> entry : c2316561FfH.LIZLLL.entrySet()) {
                            entry.getKey();
                            entry.getValue().cancel();
                        }
                    }
                    c2316561FfH.LIZLLL.clear();
                }
            }
            effectPlatform.LIZ.LJJIZ.getClass();
            EffectDownloadManager.LIZJ.clear();
            effectPlatform.LIZ.LJJJ.destroy();
        }
    }

    public final void init(EffectConfig effectConfig) {
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.effectPlatform = new EffectPlatform(effectConfig);
    }

    public final boolean isEffectReady(Effect effect) {
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(effect);
        return effectPlatform.LJIILL(effect);
    }

    public final boolean isEffectReadyLite(Effect effect) {
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(effect);
        return effectPlatform.LJIIZILJ(effect);
    }

    public final void markEffectUsed(Effect effect) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(effect);
            effectPlatform.LJIJI(effect);
        }
    }

    public final void onEnterScene(String str) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(str);
            effectPlatform.LJJ(str);
        }
    }

    public final void recommendSearchWords(IEffectPlatformBaseListener<RecommendSearchWordsResponse> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            effectPlatform.LJIILIIL().LJ(null, null, iEffectPlatformBaseListener);
        }
    }

    public final void removeUnusedEffect(long j) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            effectPlatform.LJIILIIL().LJFF(j);
        }
    }

    @Deprecated(message = "This function is deprecated, use newFunction instead", replaceWith = @ReplaceWith(expression = "effectManager.init(effectConfig: EffectConfig)", imports = {}))
    public final boolean init(EffectConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        EffectConfig effectConfig = configuration.getEffectConfig();
        Intrinsics.checkNotNullExpressionValue(effectConfig, "configuration.effectConfig");
        this.effectPlatform = new EffectPlatform(effectConfig);
        return true;
    }

    public final boolean isEffectDownloaded(Effect effect) {
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(effect);
        effectPlatform.getClass();
        Intrinsics.checkNotNullParameter(effect, "effect");
        EpABConfig.INSTANCE.getClass();
        return effectPlatform.LJIILJJIL(effect, EpABConfig.LJ, false);
    }

    public final boolean isEffectReadyFull(Effect effect) {
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(effect);
        effectPlatform.getClass();
        Intrinsics.checkNotNullParameter(effect, "effect");
        return effectPlatform.LJIILLIIL(effect, false, true);
    }

    public final void removeUnused(long j) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            effectPlatform.LJIILIIL().LJFF(j);
            ((AlgorithmRepository) effectPlatform.LJ.getValue()).LJFF(j);
        }
    }

    public final void removeUnusedModel(long j) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            ((AlgorithmRepository) effectPlatform.LJ.getValue()).LJFF(j);
        }
    }

    public final void clearVersion(String panel) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            Intrinsics.checkNotNullParameter(panel, "panel");
            InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
            if (interfaceC2315181Fd3 != null) {
                interfaceC2315181Fd3.remove(Intrinsics.stringPlus("effect_version", panel));
            }
        }
    }

    public final void deleteEffect(Effect effect) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (effect == null) {
                effectPlatform.getClass();
                return;
            }
            InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
            if (interfaceC2315181Fd3 != null) {
                interfaceC2315181Fd3.remove(effect.getId());
            }
            InterfaceC2315181Fd3 interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
            if (interfaceC2315181Fd32 == null) {
                return;
            }
            interfaceC2315181Fd32.remove(Intrinsics.stringPlus(effect.getId(), ".zip"));
        }
    }

    public final void fetchRankingDesignerList(IEffectPlatformBaseListener<RankingDesignerInfoConvertModel> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<RankingDesignerInfoConvertModel, RankingDesignerResponse> baseNetworkTask = new BaseNetworkTask<RankingDesignerInfoConvertModel, RankingDesignerResponse>(effectConfig, strLIZ) { // from class: X.1FfQ
                public final EffectConfig LJIILLIIL;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) this.LJIILLIIL.LJJIIZI);
                    sb.append((Object) this.LJIILLIIL.LIZ);
                    sb.append("/rankinglist/designerranking/list");
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, StringBuilderCache.release(sb)), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, RankingDesignerResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                    super.LJIILL(str, str2, exceptionResult);
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
        }
    }

    public final boolean isEffectDownloading(Effect effect) {
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(effect);
        effectPlatform.getClass();
        Intrinsics.checkNotNullParameter(effect, "effect");
        C2314821FcT.LIZ.getClass();
        if (!(!C2314821FcT.LIZJ(effect.getFile_url()))) {
            return false;
        }
        EffectDownloadManager effectDownloadManager = effectPlatform.LIZ.LJJIZ;
        String effect_id = effect.getEffect_id();
        effectDownloadManager.getClass();
        if (!EffectDownloadManager.LJ(effect_id)) {
            return false;
        }
        return true;
    }

    public final void pausePreload(String businessKey) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(businessKey);
            effectPlatform.getClass();
            Intrinsics.checkNotNullParameter(businessKey, "businessKey");
            effectPlatform.LJIIL().getClass();
            C2207331BKm<C2314931Fce> c2207331BKm = C2315551Fde.LIZ;
            C2315551Fde.LIZLLL = false;
            Iterator<C2314931Fce> it = C2315551Fde.LIZ.iterator();
            while (it.hasNext()) {
                C2314931Fce next = it.next();
                if (Intrinsics.areEqual(next.LJIIJJI, businessKey)) {
                    next.pause();
                }
            }
        }
    }

    public final boolean isEffectListCacheFileExist(String panel) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            Intrinsics.checkNotNullParameter(panel, "panel");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            FetchPanelEffectListCacheTask fetchPanelEffectListCacheTask = new FetchPanelEffectListCacheTask(c2316661FfRLJIIL.LIZ, panel, C2316971Ffw.LIZ(), null);
            FileManager fileManager = FileManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fetchPanelEffectListCacheTask.LJIIIZ.LJIIIZ);
            fileManager.getClass();
            sb.append(FileManager.LJFF);
            sb.append(C2317171FgG.LJIIJ(fetchPanelEffectListCacheTask.LJIIIZ.LJFF, fetchPanelEffectListCacheTask.LJIIJ));
            return FileManager.LIZLLL(StringBuilderCache.release(sb));
        }
        return false;
    }

    public final void updateTaskManagerConfig(C708990Rkk taskManagerConfig) {
        Intrinsics.checkNotNullParameter(taskManagerConfig, "taskManagerConfig");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform == null) {
            return;
        }
        Intrinsics.checkNotNull(effectPlatform);
        C2316561FfH c2316561FfH = effectPlatform.LIZ.LJJIIZ;
        c2316561FfH.getClass();
        C2316791Ffe c2316791Ffe = c2316561FfH.LIZIZ;
        c2316791Ffe.getClass();
        C2316531FfE c2316531FfE = c2316791Ffe.LIZ;
        c2316531FfE.getClass();
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        String strStringPlus = Intrinsics.stringPlus("[TaskStrategy][更新配置]", taskManagerConfig);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZJ("JKL", strStringPlus);
        c2316531FfE.LIZIZ.LIZJ(TaskStrategyType.DOWNLOAD, taskManagerConfig.LIZ);
        c2316531FfE.LIZIZ.LIZJ(TaskStrategyType.PRELOAD, taskManagerConfig.LIZIZ);
        C2316781Ffd c2316781Ffd = c2316531FfE.LIZIZ;
        float f = taskManagerConfig.LIZJ;
        if (f >= 0.0f) {
            c2316781Ffd.LIZJ = f;
        } else {
            c2316781Ffd.getClass();
        }
    }

    public final void cancelEffectTask(Effect effect) {
        String str;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(effect);
            Intrinsics.checkNotNullParameter(effect, "effect");
            EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
            effectRepositoryLJIILIIL.getClass();
            String strExpectedMd5 = EffectKt.expectedMd5(effect);
            if (!C1020003s3.LIZIZ(strExpectedMd5) && (str = effectRepositoryLJIILIIL.LIZIZ.get(strExpectedMd5)) != null) {
                C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
                if (c2316561FfH != null) {
                    if (C2316561FfH.LJIIJ) {
                        C2316791Ffe c2316791Ffe = c2316561FfH.LIZIZ;
                        c2316791Ffe.getClass();
                        C2316531FfE c2316531FfE = c2316791Ffe.LIZ;
                        c2316531FfE.getClass();
                        InterfaceC2316841Ffj interfaceC2316841Ffj = c2316531FfE.LIZJ.get(str);
                        if (interfaceC2316841Ffj == null) {
                            InterfaceC2316841Ffj interfaceC2316841Ffj2 = c2316531FfE.LJII.get(str);
                            if (interfaceC2316841Ffj2 == null) {
                                Iterator<InterfaceC2316841Ffj> it = c2316531FfE.LIZLLL.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    InterfaceC2316841Ffj next = it.next();
                                    if (Intrinsics.areEqual(next.getId(), str)) {
                                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("[取消][TaskStrategy][等待队列][");
                                        sb.append(str);
                                        sb.append(']');
                                        String strRelease = StringBuilderCache.release(sb);
                                        c2318031Fhe.getClass();
                                        C2318031Fhe.LIZJ("JKL", strRelease);
                                        next.cancel();
                                        c2316531FfE.LIZLLL.remove(next);
                                        break;
                                    }
                                }
                            } else {
                                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[取消][TaskStrategy][等待队列][");
                                sb2.append(str);
                                sb2.append(']');
                                String strRelease2 = StringBuilderCache.release(sb2);
                                c2318031Fhe2.getClass();
                                C2318031Fhe.LIZLLL("JKL", strRelease2);
                                interfaceC2316841Ffj2.cancel();
                                c2316531FfE.LJII.remove(str);
                            }
                        } else {
                            C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[取消][TaskStrategy][执行队列][");
                            sb3.append(str);
                            sb3.append(']');
                            String strRelease3 = StringBuilderCache.release(sb3);
                            c2318031Fhe3.getClass();
                            C2318031Fhe.LIZLLL("JKL", strRelease3);
                            interfaceC2316841Ffj.cancel();
                        }
                    } else {
                        InterfaceC2316841Ffj interfaceC2316841Ffj3 = c2316561FfH.LIZLLL.get(str);
                        if (interfaceC2316841Ffj3 == null) {
                            InterfaceC2316841Ffj interfaceC2316841Ffj4 = c2316561FfH.LJIIIIZZ.get(str);
                            if (interfaceC2316841Ffj4 == null) {
                                Iterator<InterfaceC2316841Ffj> it2 = c2316561FfH.LJ.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    InterfaceC2316841Ffj next2 = it2.next();
                                    if (Intrinsics.areEqual(next2.getId(), str)) {
                                        C2318031Fhe c2318031Fhe4 = C2318031Fhe.LIZ;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("[取消][TaskManager][等待队列][");
                                        sb4.append(str);
                                        sb4.append(']');
                                        String strRelease4 = StringBuilderCache.release(sb4);
                                        c2318031Fhe4.getClass();
                                        C2318031Fhe.LIZ("JKL", strRelease4);
                                        next2.cancel();
                                        c2316561FfH.LJ.remove(next2);
                                        break;
                                    }
                                }
                            } else {
                                C2318031Fhe c2318031Fhe5 = C2318031Fhe.LIZ;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("[取消][TaskManager][等待队列][");
                                sb5.append(str);
                                sb5.append(']');
                                String strRelease5 = StringBuilderCache.release(sb5);
                                c2318031Fhe5.getClass();
                                C2318031Fhe.LIZLLL("JKL", strRelease5);
                                interfaceC2316841Ffj4.cancel();
                                c2316561FfH.LJIIIIZZ.remove(str);
                            }
                        } else {
                            C2318031Fhe c2318031Fhe6 = C2318031Fhe.LIZ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("[取消][TaskManager][执行队列][");
                            sb6.append(str);
                            sb6.append(']');
                            String strRelease6 = StringBuilderCache.release(sb6);
                            c2318031Fhe6.getClass();
                            C2318031Fhe.LIZLLL("JKL", strRelease6);
                            interfaceC2316841Ffj3.cancel();
                        }
                    }
                }
                effectRepositoryLJIILIIL.LIZIZ.remove(strExpectedMd5);
            }
        }
    }

    public final void clearCache(String str) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (str != null) {
                InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
                if (interfaceC2315181Fd3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("effectchannel");
                    sb.append((Object) str);
                    sb.append("(.*)");
                    interfaceC2315181Fd3.removePattern(StringBuilderCache.release(sb));
                }
                InterfaceC2315181Fd3 interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
                if (interfaceC2315181Fd32 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    FileManager.LIZ.getClass();
                    sb2.append(FileManager.LJFF);
                    sb2.append("effect_version(.*)");
                    interfaceC2315181Fd32.removePattern(StringBuilderCache.release(sb2));
                }
                InterfaceC2315181Fd3 interfaceC2315181Fd33 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
                if (interfaceC2315181Fd33 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    FileManager.LIZ.getClass();
                    sb3.append(FileManager.LJFF);
                    sb3.append("effectchannel(.*)");
                    interfaceC2315181Fd33.removePattern(StringBuilderCache.release(sb3));
                }
                InterfaceC2315181Fd3 interfaceC2315181Fd34 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
                if (interfaceC2315181Fd34 != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    FileManager.LIZ.getClass();
                    sb4.append(FileManager.LJFF);
                    sb4.append("category_version(.*)");
                    interfaceC2315181Fd34.removePattern(StringBuilderCache.release(sb4));
                }
                InterfaceC2315181Fd3 interfaceC2315181Fd35 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
                if (interfaceC2315181Fd35 != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("effectchannelinfosticker");
                    sb5.append((Object) str);
                    sb5.append("(.*)");
                    interfaceC2315181Fd35.removePattern(StringBuilderCache.release(sb5));
                }
                InterfaceC2315181Fd3 interfaceC2315181Fd36 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
                if (interfaceC2315181Fd36 != null) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(str);
                    FileManager.LIZ.getClass();
                    sb6.append(FileManager.LJFF);
                    sb6.append("info_sticker_version(.*)");
                    interfaceC2315181Fd36.removePattern(StringBuilderCache.release(sb6));
                }
                InterfaceC2315181Fd3 interfaceC2315181Fd37 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform.LIZ.LJJIII);
                if (interfaceC2315181Fd37 != null) {
                    interfaceC2315181Fd37.remove(Intrinsics.stringPlus("effect_version", str));
                }
            }
        }
    }

    public final void pauseEffectTask(Effect effect) {
        String str;
        C2316561FfH c2316561FfH;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(effect);
            Intrinsics.checkNotNullParameter(effect, "effect");
            EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
            effectRepositoryLJIILIIL.getClass();
            String strExpectedMd5 = EffectKt.expectedMd5(effect);
            if (!C1020003s3.LIZIZ(strExpectedMd5) && (str = effectRepositoryLJIILIIL.LIZIZ.get(strExpectedMd5)) != null && (c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ) != null) {
                if (C2316561FfH.LJIIJ) {
                    C2316791Ffe c2316791Ffe = c2316561FfH.LIZIZ;
                    c2316791Ffe.getClass();
                    C2316531FfE c2316531FfE = c2316791Ffe.LIZ;
                    c2316531FfE.getClass();
                    InterfaceC2316841Ffj interfaceC2316841Ffj = c2316531FfE.LIZJ.get(str);
                    if (interfaceC2316841Ffj == null) {
                        Iterator<InterfaceC2316841Ffj> it = c2316531FfE.LIZLLL.iterator();
                        while (it.hasNext()) {
                            InterfaceC2316841Ffj next = it.next();
                            if (Intrinsics.areEqual(next.getId(), str)) {
                                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[暂停][TaskStrategy][等待队列][");
                                sb.append(str);
                                sb.append(']');
                                String strRelease = StringBuilderCache.release(sb);
                                c2318031Fhe.getClass();
                                C2318031Fhe.LIZJ("JKL", strRelease);
                                next.pause();
                                c2316531FfE.LIZLLL.remove(next);
                                return;
                            }
                        }
                        return;
                    }
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[暂停][TaskStrategy][执行队列][");
                    sb2.append(str);
                    sb2.append(']');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZLLL("JKL", strRelease2);
                    interfaceC2316841Ffj.pause();
                    c2316531FfE.LJII.put(str, interfaceC2316841Ffj);
                    return;
                }
                InterfaceC2316841Ffj interfaceC2316841Ffj2 = c2316561FfH.LIZLLL.get(str);
                if (interfaceC2316841Ffj2 == null) {
                    Iterator<InterfaceC2316841Ffj> it2 = c2316561FfH.LJ.iterator();
                    while (it2.hasNext()) {
                        InterfaceC2316841Ffj next2 = it2.next();
                        if (Intrinsics.areEqual(next2.getId(), str)) {
                            C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[暂停][TaskManager][等待队列][");
                            sb3.append(str);
                            sb3.append(']');
                            String strRelease3 = StringBuilderCache.release(sb3);
                            c2318031Fhe3.getClass();
                            C2318031Fhe.LIZ("JKL", strRelease3);
                            next2.pause();
                            c2316561FfH.LJ.remove(next2);
                            return;
                        }
                    }
                    return;
                }
                C2318031Fhe c2318031Fhe4 = C2318031Fhe.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[暂停][TaskManager][执行队列][");
                sb4.append(str);
                sb4.append(']');
                String strRelease4 = StringBuilderCache.release(sb4);
                c2318031Fhe4.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease4);
                interfaceC2316841Ffj2.pause();
                c2316561FfH.LJIIIIZZ.put(str, interfaceC2316841Ffj2);
            }
        }
    }

    public final void sortTask(final Function2<? super C2316851Ffk, ? super C2316831Ffi, Long> lambda) {
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform == null) {
            return;
        }
        Intrinsics.checkNotNull(effectPlatform);
        C2316561FfH c2316561FfH = effectPlatform.LIZ.LJJIIZ;
        c2316561FfH.getClass();
        C2316791Ffe c2316791Ffe = c2316561FfH.LIZIZ;
        c2316791Ffe.getClass();
        final C2316531FfE c2316531FfE = c2316791Ffe.LIZ;
        c2316531FfE.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c2316531FfE.LIZLLL);
        C2316781Ffd c2316781Ffd = c2316531FfE.LIZIZ;
        c2316781Ffd.getClass();
        final C2316851Ffk c2316851Ffk = new C2316851Ffk();
        c2316851Ffk.LIZ = c2316781Ffd.LIZIZ(TaskStrategyType.PRELOAD).LIZIZ();
        c2316851Ffk.LIZIZ = c2316781Ffd.LIZ.LIZ.LIZIZ();
        c2316851Ffk.LIZJ = c2316781Ffd.LIZIZ.LIZ.LIZIZ();
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TaskStrategy][sortTask][Before][List: ");
        sb.append((Object) C2316531FfE.LIZLLL(arrayList));
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZJ("JKL", strRelease);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.1Ffb
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                InterfaceC2316841Ffj interfaceC2316841Ffj = (InterfaceC2316841Ffj) t2;
                C2316831Ffi c2316831Ffi = c2316531FfE.LJIIIIZZ.get(interfaceC2316841Ffj.getId());
                if (c2316831Ffi == null) {
                    c2316831Ffi = new C2316831Ffi();
                    c2316831Ffi.LIZIZ = interfaceC2316841Ffj.getLevel();
                }
                interfaceC2316841Ffj.setLevel(((Number) lambda.invoke(c2316851Ffk, c2316831Ffi)).longValue());
                Long lValueOf = Long.valueOf(interfaceC2316841Ffj.getLevel());
                InterfaceC2316841Ffj interfaceC2316841Ffj2 = (InterfaceC2316841Ffj) t3;
                C2316831Ffi c2316831Ffi2 = c2316531FfE.LJIIIIZZ.get(interfaceC2316841Ffj2.getId());
                if (c2316831Ffi2 == null) {
                    c2316831Ffi2 = new C2316831Ffi();
                    c2316831Ffi2.LIZIZ = interfaceC2316841Ffj2.getLevel();
                }
                interfaceC2316841Ffj2.setLevel(((Number) lambda.invoke(c2316851Ffk, c2316831Ffi2)).longValue());
                return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(interfaceC2316841Ffj2.getLevel()));
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[TaskStrategy][sortTask][After][List: ");
        sb2.append((Object) C2316531FfE.LIZLLL(arrayList));
        sb2.append(']');
        C2318031Fhe.LIZJ("JKL", StringBuilderCache.release(sb2));
        c2316531FfE.LIZLLL.clear();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC2316841Ffj interfaceC2316841Ffj = (InterfaceC2316841Ffj) next;
            if (interfaceC2316841Ffj.getLevel() < 0 && interfaceC2316841Ffj.getTaskType() == TaskStrategyType.PRELOAD) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC2316841Ffj interfaceC2316841Ffj2 = (InterfaceC2316841Ffj) it2.next();
            if ((interfaceC2316841Ffj2 instanceof BaseTask) && ((BaseTask) interfaceC2316841Ffj2).LIZJ()) {
                arrayList3.add(interfaceC2316841Ffj2);
            } else {
                arrayList4.add(interfaceC2316841Ffj2);
            }
        }
        arrayList.removeAll(arrayList3);
        if (!arrayList3.isEmpty()) {
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList5.add(((InterfaceC2316841Ffj) it3.next()).getId());
            }
            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[TaskStrategy][sortTask][移除优先级为负的预加载任务][成功][IDs: ");
            sb3.append(arrayList5);
            sb3.append(']');
            String strRelease2 = StringBuilderCache.release(sb3);
            c2318031Fhe2.getClass();
            C2318031Fhe.LIZJ("JKL", strRelease2);
        }
        if (!arrayList4.isEmpty()) {
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList6.add(((InterfaceC2316841Ffj) it4.next()).getId());
            }
            C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[TaskStrategy][sortTask][移除优先级为负的预加载任务][失败][IDs: ");
            sb4.append(arrayList6);
            sb4.append(']');
            String strRelease3 = StringBuilderCache.release(sb4);
            c2318031Fhe3.getClass();
            C2318031Fhe.LIZJ("JKL", strRelease3);
        }
        c2316531FfE.LIZLLL.addAll(arrayList);
    }

    public final void fetchEffect(String str, IFetchEffectListener iFetchEffectListener) {
        fetchEffectWithDownload(str, null, iFetchEffectListener);
    }

    public final void checkPanelIsUpdate(String panel, ICheckChannelListener iCheckChannelListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        checkUpdate(panel, null, 2, null, iCheckChannelListener);
    }

    public final void downloadEffectList(List<? extends Effect> effectList, IFetchEffectListListener listListener) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(listListener, "listListener");
        downloadEffectList(effectList, listListener, null);
    }

    public final void checkedEffectListUpdate(String panel, ICheckChannelListener iCheckChannelListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        checkUpdate(panel, null, 0, null, iCheckChannelListener);
    }

    public final void fetchEffect(Effect effect, IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            effectPlatform.LJII(effect, ListenerAdaptExtKt.toKNListener(iFetchEffectListener));
        }
    }

    public final void fetchEffectList(List<String> effectIds, IFetchEffectListListener iFetchEffectListListener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        fetchEffectList(effectIds, true, (Map<String, String>) null, iFetchEffectListListener);
    }

    public final void fetchFavoriteList(String str, IFetchFavoriteList listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            effectPlatform.LJIIJ(str, null, ListenerAdaptExtKt.toKNListener(listener));
        }
    }

    public final boolean isEffectReady(Effect effect, boolean z) {
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(effect);
        return effectPlatform.LJIILLIIL(effect, z, false);
    }

    public final void recommendSearchWords(Map<String, String> map, IEffectPlatformBaseListener<RecommendSearchWordsResponse> iEffectPlatformBaseListener) {
        Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            effectPlatform.LJIILIIL().LJ(null, mapLIZ, iEffectPlatformBaseListener);
        }
    }

    public final void createCustomizedStickerCS(C2318111Fhm config, IEffectPlatformBaseListener<CustomizedStickerCreateResponse> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(config);
            Intrinsics.checkNotNullParameter(config, "config");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<CustomizedStickerCreateResponse, CustomizedStickerCreateResponse> baseNetworkTask = new BaseNetworkTask<CustomizedStickerCreateResponse, CustomizedStickerCreateResponse>(effectConfig, strLIZ) { // from class: X.1Ffa
                public final EffectConfig LJIILLIIL;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    EffectRequestUtil.LIZ(effectConfig2, true, true);
                    throw null;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, CustomizedStickerCreateResponse.class);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(null, "config");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                    this.LJIILLIIL = effectConfig;
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
            throw null;
        }
    }

    public final void downloadProviderEffect(ProviderEffect effect, IDownloadProviderEffectListener iDownloadProviderEffectListener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            C0G3E kNListener = ListenerAdaptExtKt.toKNListener(iDownloadProviderEffectListener);
            EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
            effectRepositoryLJIILIIL.getClass();
            String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            DownloadProviderEffectTask downloadProviderEffectTask = new DownloadProviderEffectTask(effectRepositoryLJIILIIL.LIZ, effect, strLIZ);
            C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(downloadProviderEffectTask);
            }
        }
    }

    public final void fetchEffect(EffectQRCode effect, IScanQRCodeListener iScanQRCodeListener) {
        final EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(effect);
            final IEffectPlatformBaseListener<Effect> kNListener = ListenerAdaptExtKt.toKNListener(iScanQRCodeListener);
            Intrinsics.checkNotNullParameter(effect, "effect");
            IEffectPlatformBaseListener<Effect> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<Effect>() { // from class: X.0G3P
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect response = effect2;
                    Intrinsics.checkNotNullParameter(response, "response");
                    EffectPlatform effectPlatform2 = effectPlatform;
                    final IEffectPlatformBaseListener<Effect> iEffectPlatformBaseListener2 = kNListener;
                    effectPlatform2.LJII(response, new InterfaceC2315761Fdz() { // from class: X.0G3G
                        @Override // X.InterfaceC2315761Fdz
                        public final void onProgress(Effect effect3, int i, long j) {
                        }

                        @Override // X.InterfaceC2315761Fdz
                        public final void onStart(Effect effect3) {
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect3) {
                            IEffectPlatformBaseListener<Effect> iEffectPlatformBaseListener3;
                            if (effect3 != null && (iEffectPlatformBaseListener3 = iEffectPlatformBaseListener2) != null) {
                                iEffectPlatformBaseListener3.onSuccess(effect3);
                            }
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(Effect effect3, ExceptionResult exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            IEffectPlatformBaseListener<Effect> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener2;
                            if (iEffectPlatformBaseListener3 != null) {
                                iEffectPlatformBaseListener3.onFail(effect3, exception);
                            }
                        }
                    });
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(Effect effect2, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    IEffectPlatformBaseListener<Effect> iEffectPlatformBaseListener2 = kNListener;
                    if (iEffectPlatformBaseListener2 != null) {
                        iEffectPlatformBaseListener2.onFail(effect2, exception);
                    }
                }
            };
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            String strLIZ = C2316971Ffw.LIZ();
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            C2316811Ffg c2316811Ffg = new C2316811Ffg(c2316661FfRLJIIL.LIZ, effect, strLIZ);
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(c2316811Ffg);
            }
        }
    }

    public final void fetchExistEffectList(String str, IFetchEffectChannelListener iFetchEffectChannelListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            IEffectPlatformBaseListener<EffectChannelResponse> kNListener = ListenerAdaptExtKt.toKNListener(iFetchEffectChannelListener, effectPlatform2.LIZ.LJJIIZ);
            if (!C1020003s3.LIZIZ(str)) {
                effectPlatform.LJIIL().LJ(str, kNListener);
            } else {
                effectPlatform.LJIIL().LJ("default", kNListener);
            }
        }
    }

    public final void fetchRankingEffectList(final String rankingCategory, IEffectPlatformBaseListener<List<RankingEffectInfoModel>> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(rankingCategory);
            Intrinsics.checkNotNullParameter(rankingCategory, "rankingCategory");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<List<? extends RankingEffectInfoModel>, RankingEffectResponse> baseNetworkTask = new BaseNetworkTask<List<? extends RankingEffectInfoModel>, RankingEffectResponse>(effectConfig, strLIZ, rankingCategory) { // from class: X.1FfO
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ.put("ranking_category", this.LJIIZILJ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) this.LJIILLIIL.LJJIIZI);
                    sb.append((Object) this.LJIILLIIL.LIZ);
                    sb.append("/rankinglist/effectranking/list");
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, StringBuilderCache.release(sb)), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, RankingEffectResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                    super.LJIILL(str, str2, exceptionResult);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    Intrinsics.checkNotNullParameter(rankingCategory, "rankingCategory");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = rankingCategory;
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
        }
    }

    public final void fetchResourceList(Map<String, String> map, com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener iFetchResourceListener) {
        final Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            IEffectPlatformBaseListener<ResourceListModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchResourceListener);
            EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
            effectRepositoryLJIILIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                final EffectConfig effectConfig = effectRepositoryLJIILIIL.LIZ;
                c2316561FfH.LIZ(new BaseNetworkTask<ResourceListModel, ResourceListResponse>(effectConfig, strLIZ, mapLIZ) { // from class: X.1Ff3
                    public final EffectConfig LJIILLIIL;
                    public final Map<String, String> LJIIZILJ;

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final NetRequest LJIIIZ() {
                        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        effectRequestUtil.getClass();
                        HashMap mapLIZ2 = EffectRequestUtil.LIZ(effectConfig2, true, true);
                        Map<String, String> map2 = this.LJIIZILJ;
                        if (map2 != null) {
                            mapLIZ2.putAll(map2);
                        }
                        return new NetRequest(C423000GbX.LIZ(mapLIZ2, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/moji/resource"), null, HTTPMethod.GET, null, null, null, null, 250);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(responseString, "responseString");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, ResourceListResponse.class);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                        Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                        this.LJIILLIIL = effectConfig;
                        this.LJIIZILJ = mapLIZ;
                    }
                });
            }
        }
    }

    public final boolean isEffectDownloaded(Effect effect, boolean z) {
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(effect);
        effectPlatform.getClass();
        Intrinsics.checkNotNullParameter(effect, "effect");
        EpABConfig.INSTANCE.getClass();
        return effectPlatform.LJIILJJIL(effect, EpABConfig.LJ, z);
    }

    public final void queryCustomizedStickerListCS(C2318121Fhn config, IEffectPlatformBaseListener<InfoStickerListResponse> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(config);
            Intrinsics.checkNotNullParameter(config, "config");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse> baseNetworkTask = new BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse>(effectConfig, strLIZ) { // from class: X.1FgR
                public final EffectConfig LJIILLIIL;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    EffectRequestUtil.LIZ(effectConfig2, true, true);
                    throw null;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, InfoStickerListResponse.class);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(null, "config");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                    this.LJIILLIIL = effectConfig;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    List<InfoStickerEffect> sticker_list;
                    InfoStickerListResponse result = (InfoStickerListResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                    String str = this.LJIILLIIL.LJIIIZ;
                    InfoStickerListModel data = result.getData();
                    if (data == null) {
                        sticker_list = null;
                    } else {
                        sticker_list = data.getSticker_list();
                    }
                    c2314821FcT.getClass();
                    C2314821FcT.LJI(str, sticker_list);
                    super.LJIIZILJ(j, j2, j3, result);
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
            throw null;
        }
    }

    public final void queryRecommendStickerListCS(C2318131Fho config, IEffectPlatformBaseListener<InfoStickerListResponse> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(config);
            Intrinsics.checkNotNullParameter(config, "config");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse> baseNetworkTask = new BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse>(effectConfig, strLIZ) { // from class: X.1FgS
                public final EffectConfig LJIILLIIL;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    EffectRequestUtil.LIZ(effectConfig2, true, true);
                    throw null;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, InfoStickerListResponse.class);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(null, "config");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                    this.LJIILLIIL = effectConfig;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    List<InfoStickerEffect> sticker_list;
                    InfoStickerListResponse result = (InfoStickerListResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                    String str = this.LJIILLIIL.LJIIIZ;
                    InfoStickerListModel data = result.getData();
                    if (data == null) {
                        sticker_list = null;
                    } else {
                        sticker_list = data.getSticker_list();
                    }
                    c2314821FcT.getClass();
                    C2314821FcT.LJI(str, sticker_list);
                    super.LJIIZILJ(j, j2, j3, result);
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
            throw null;
        }
    }

    public final void queryStickerCategoryListCS(C2318151Fhq config, IEffectPlatformBaseListener<StickerCategoryListResponse> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(config);
            Intrinsics.checkNotNullParameter(config, "config");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<StickerCategoryListResponse, StickerCategoryListResponse> baseNetworkTask = new BaseNetworkTask<StickerCategoryListResponse, StickerCategoryListResponse>(effectConfig, strLIZ) { // from class: X.1FfX
                public final EffectConfig LJIILLIIL;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    EffectRequestUtil.LIZ(effectConfig2, true, true);
                    throw null;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, StickerCategoryListResponse.class);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(null, "config");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                    this.LJIILLIIL = effectConfig;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                    super.LJIILL(str, str2, exceptionResult);
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
            throw null;
        }
    }

    public final void queryVideoUsedStickers(Map<String, String> map, IEffectListResponseListener iEffectListResponseListener) {
        Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            IEffectPlatformBaseListener<EffectListResponse> kNListener = ListenerAdaptExtKt.toKNListener(iEffectListResponseListener);
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            C2317231FgM c2317231FgM = new C2317231FgM(c2316661FfRLJIIL.LIZ, strLIZ, mapLIZ);
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(c2317231FgM);
            }
        }
    }

    public final void searchStickerListCS(C2318141Fhp config, IEffectPlatformBaseListener<InfoStickerListResponse> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(config);
            Intrinsics.checkNotNullParameter(config, "config");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse> baseNetworkTask = new BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse>(effectConfig, strLIZ) { // from class: X.1FgT
                public final EffectConfig LJIILLIIL;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    EffectRequestUtil.LIZ(effectConfig2, true, true);
                    throw null;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, InfoStickerListResponse.class);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(null, "config");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                    this.LJIILLIIL = effectConfig;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    List<InfoStickerEffect> sticker_list;
                    InfoStickerListResponse result = (InfoStickerListResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                    String str = this.LJIILLIIL.LJIIIZ;
                    InfoStickerListModel data = result.getData();
                    if (data == null) {
                        sticker_list = null;
                    } else {
                        sticker_list = data.getSticker_list();
                    }
                    c2314821FcT.getClass();
                    C2314821FcT.LJI(str, sticker_list);
                    super.LJIIZILJ(j, j2, j3, result);
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
            throw null;
        }
    }

    public final void uploadStickerAuthKeyCS(C2318161Fhr config, IEffectPlatformBaseListener<StickerUploadAuthKeyResponse> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(config);
            Intrinsics.checkNotNullParameter(config, "config");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<StickerUploadAuthKeyResponse, StickerUploadAuthKeyResponse> baseNetworkTask = new BaseNetworkTask<StickerUploadAuthKeyResponse, StickerUploadAuthKeyResponse>(effectConfig, strLIZ) { // from class: X.1FfY
                public final EffectConfig LJIILLIIL;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    EffectRequestUtil.LIZ(effectConfig2, true, true);
                    throw null;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, StickerUploadAuthKeyResponse.class);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(null, "config");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                    this.LJIILLIIL = effectConfig;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                    super.LJIILL(str, str2, exceptionResult);
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
            throw null;
        }
    }

    public final void fetchEffectListFromCache(String panel, IFetchEffectChannelListener iFetchEffectChannelListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            IEffectPlatformBaseListener<EffectChannelResponse> kNListener = ListenerAdaptExtKt.toKNListener(iFetchEffectChannelListener, effectPlatform2.LIZ.LJJIIZ);
            effectPlatform.getClass();
            Intrinsics.checkNotNullParameter(panel, "panel");
            effectPlatform.LJIIIZ(panel, null, kNListener);
        }
    }

    public final void recommendSearchWords(String str, IEffectPlatformBaseListener<RecommendSearchWordsResponse> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            effectPlatform.LJIILIIL().LJ(str, null, iEffectPlatformBaseListener);
        }
    }

    public final void deleteUnusedModel(CacheSource source, List<? extends ModelCleanStrategy> strategyList) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(strategyList, "strategyList");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            C2314141FbN c2314141FbN = CKCacheManager.LJII;
            Object obj = effectPlatform.LIZ.LJJIJIIJI;
            if (obj != null) {
                CKCacheManager cKCacheManagerLIZ = c2314141FbN.LIZ((Context) obj);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(strategyList, 10));
                for (ModelCleanStrategy modelCleanStrategy : strategyList) {
                    List<String> matchModelNameList = modelCleanStrategy.getMatchModelNameList();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(matchModelNameList, 10));
                    Iterator<T> it = matchModelNameList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(C028C.LIZ((String) it.next()));
                    }
                    modelCleanStrategy.setParams(arrayList2, modelCleanStrategy.getExpDuration());
                    arrayList.add(modelCleanStrategy);
                }
                if (cKCacheManagerLIZ != null) {
                    boolean zContains = arrayList.contains(ModelCleanStrategy.DEFAULT_MODE);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (next != ModelCleanStrategy.DEFAULT_MODE) {
                            arrayList3.add(next);
                        }
                    }
                    try {
                        Iterator it3 = ((ArrayList) cKCacheManagerLIZ.LIZIZ().LJJ(CacheType.Algorithm, null)).iterator();
                        while (it3.hasNext()) {
                            CKCacheInfo cKCacheInfo = (CKCacheInfo) it3.next();
                            if (source != CacheSource.Unknown && cKCacheInfo.getSource() != source) {
                                CKLogger cKLoggerObtain = CKLogger.obtain();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[CKDB][数据源不匹配][当前来源: ");
                                sb.append(cKCacheInfo.getSource());
                                sb.append("][目标来源: ");
                                sb.append(source);
                                sb.append(']');
                                sb.append("[Path: ");
                                sb.append(cKCacheInfo.getUri());
                                sb.append(']');
                                cKLoggerObtain.d(StringBuilderCache.release(sb));
                            } else {
                                Iterator it4 = arrayList3.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        ModelCleanStrategy modelCleanStrategy2 = (ModelCleanStrategy) it4.next();
                                        if (modelCleanStrategy2.getMatchModelNameList().contains(cKCacheInfo.getModelName())) {
                                            cKCacheManagerLIZ.LIZ(cKCacheInfo, modelCleanStrategy2);
                                            break;
                                        }
                                    } else if (zContains) {
                                        cKCacheManagerLIZ.LIZ(cKCacheInfo, ModelCleanStrategy.DEFAULT_MODE);
                                    }
                                }
                            }
                        }
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.ca.CKCacheManager", "deleteUnusedModel", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
        }
    }

    public final void checkedEffectListUpdate(String panel, Map<String, String> map, ICheckChannelListener iCheckChannelListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        checkUpdate(panel, null, 0, map, iCheckChannelListener);
    }

    public final void fetchEffectList(List<String> effectIds, boolean z, IFetchEffectListListener iFetchEffectListListener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        fetchEffectList(effectIds, z, (Map<String, String>) null, iFetchEffectListListener);
    }

    public final void checkPanelIsUpdate(String panel, Map<String, String> map, ICheckChannelListener iCheckChannelListener) {
        Map<String, String> mapLIZ;
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (map == null) {
            mapLIZ = null;
        } else {
            mapLIZ = C613702Ku.LIZ(map);
        }
        checkUpdate(panel, null, 2, mapLIZ, iCheckChannelListener);
    }

    public final void downloadEffectList(List<? extends Effect> effectList, IFetchEffectListListener listListener, DownloadEffectExtra downloadEffectExtra) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(listListener, "listListener");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            effectPlatform.LIZJ(downloadEffectExtra, ListenerAdaptExtKt.toKNListener(listListener), effectList);
        }
    }

    public final void onEffectUsed(boolean z, Effect effect, String scene) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(scene, "scene");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            effectPlatform.LJIL(z, effect, scene);
        }
    }

    public final void queryCustomizedEffects(String panel, Map<String, String> map, IEffectPlatformBaseListener<QueryCustomizedEffectsData> iEffectPlatformBaseListener) {
        Map<String, String> mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            Intrinsics.checkNotNullParameter(panel, "panel");
            effectPlatform.LJIIL().LJIIIIZZ(panel, mapLIZ, iEffectPlatformBaseListener);
        }
    }

    public final void checkCategoryIsUpdate(String panel, String category, ICheckChannelListener iCheckChannelListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        checkUpdate(panel, category, 1, null, iCheckChannelListener);
    }

    public final void fetchEffectFirst(Effect effect, boolean z, IFetchEffectListener iFetchEffectListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(effect);
            InterfaceC2315761Fdz kNListener = ListenerAdaptExtKt.toKNListener(iFetchEffectListener);
            Intrinsics.checkNotNullParameter(effect, "effect");
            if (ArraysKt___ArraysKt.contains(effectPlatform.LIZ.LJJJJIZL, effect.getPanel()) && effectPlatform.LIZ.LJJJJI) {
                C2315771Fe0 c2315771Fe0 = new C2315771Fe0();
                c2315771Fe0.LIZ = false;
                c2315771Fe0.LIZIZ = true;
                c2315771Fe0.LIZJ = z;
                effectPlatform.LJIILIIL().LIZJ(effect, c2315771Fe0, kNListener);
                return;
            }
            effectPlatform.LJII(effect, kNListener);
        }
    }

    public final void fetchEffectList(String str, boolean z, IFetchEffectChannelListener iFetchEffectChannelListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(str);
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            effectPlatform.LJIIIIZZ(str, z, null, ListenerAdaptExtKt.toKNListener(iFetchEffectChannelListener, effectPlatform2.LIZ.LJJIIZ));
        }
    }

    public final void fetchEffectListFromCache(String str, Map<String, String> map, IFetchEffectChannelListener iFetchEffectChannelListener) {
        Map<String, String> mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(str);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            effectPlatform.LJIIIZ(str, mapLIZ, ListenerAdaptExtKt.toKNListener(iFetchEffectChannelListener, effectPlatform2.LIZ.LJJIIZ));
        }
    }

    public final void fetchEffectWithDownload(String effectId, Map<String, String> map, IFetchEffectListener iFetchEffectListener) {
        Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(effectId);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            final InterfaceC2315761Fdz kNListener = ListenerAdaptExtKt.toKNListener(iFetchEffectListener);
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            ArrayList arrayList = new ArrayList();
            arrayList.add(effectId);
            effectPlatform.LJIILIIL().LIZLLL(arrayList, mapLIZ, new C0G8Z(effectPlatform, new IEffectPlatformBaseListener<List<? extends Effect>>() { // from class: X.0G3O
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(List<? extends Effect> list) {
                    List<? extends Effect> response = list;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (!response.isEmpty()) {
                        InterfaceC2315761Fdz interfaceC2315761Fdz = kNListener;
                        if (interfaceC2315761Fdz != null) {
                            interfaceC2315761Fdz.onSuccess(response.get(0));
                            return;
                        }
                        return;
                    }
                    InterfaceC2315761Fdz interfaceC2315761Fdz2 = kNListener;
                    if (interfaceC2315761Fdz2 == null) {
                        return;
                    }
                    interfaceC2315761Fdz2.onFail(null, new ExceptionResult(1));
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(List<? extends Effect> list, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    InterfaceC2315761Fdz interfaceC2315761Fdz = kNListener;
                    if (interfaceC2315761Fdz != null) {
                        interfaceC2315761Fdz.onFail(null, exception);
                    }
                }
            }));
        }
    }

    public final void fetchFavoriteList(String str, Map<String, String> map, IFetchFavoriteList listener) {
        Map<String, String> mapLIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        if (map == null) {
            mapLIZ = null;
        } else {
            mapLIZ = C613702Ku.LIZ(map);
        }
        effectPlatform.LJIIJ(str, mapLIZ, ListenerAdaptExtKt.toKNListener(listener));
    }

    public final void getCustomizedEffectId(final long j, Map<String, String> map, IEffectPlatformBaseListener<GetCustomizedEffectIDData> iEffectPlatformBaseListener) {
        final Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
                c2316561FfH.LIZ(new BaseNetworkTask<GetCustomizedEffectIDData, GetCustomizedEffectIDResponse>(effectConfig, j, strLIZ, mapLIZ) { // from class: X.1FfM
                    public final EffectConfig LJIILLIIL;
                    public final long LJIIZILJ;
                    public final Map<String, String> LJIJ;

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIJJI() {
                        return BuildConfig.VERSION_CODE;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIL() {
                        return this.LJIILLIIL.LJIJ;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final NetRequest LJIIIZ() {
                        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        effectRequestUtil.getClass();
                        HashMap mapLIZ2 = EffectRequestUtil.LIZ(effectConfig2, true, true);
                        mapLIZ2.put("aid", String.valueOf(this.LJIIZILJ));
                        Map<String, String> map2 = this.LJIJ;
                        if (map2 != null) {
                            mapLIZ2.putAll(map2);
                        }
                        return new NetRequest(C423000GbX.LIZ(mapLIZ2, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/customized/id"), null, HTTPMethod.GET, null, null, null, null, 250);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(responseString, "responseString");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, GetCustomizedEffectIDResponse.class);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                        exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                        super.LJIILL(str, str2, exceptionResult);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                        Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                        this.LJIILLIIL = effectConfig;
                        this.LJIIZILJ = j;
                        this.LJIJ = mapLIZ;
                    }
                });
            }
        }
    }

    public final void preloadEffect(Effect effect, C2316831Ffi taskRequestConfig, IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(taskRequestConfig, "taskRequestConfig");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform == null) {
            return;
        }
        Intrinsics.checkNotNull(effectPlatform);
        InterfaceC2315761Fdz kNListener = ListenerAdaptExtKt.toKNListener(iFetchEffectListener);
        C2315771Fe0 c2315771Fe0 = new C2315771Fe0();
        c2315771Fe0.LIZ = false;
        c2315771Fe0.LIZIZ = false;
        c2315771Fe0.LIZJ = false;
        c2315771Fe0.LIZLLL = true;
        c2315771Fe0.LJ = taskRequestConfig;
        taskRequestConfig.LJFF = true;
        effectPlatform.LJIILIIL().LIZJ(effect, c2315771Fe0, kNListener);
    }

    public final void recommendSearchWords(String str, Map<String, String> map, IEffectPlatformBaseListener<RecommendSearchWordsResponse> iEffectPlatformBaseListener) {
        Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            effectPlatform.LJIILIIL().LJ(str, mapLIZ, iEffectPlatformBaseListener);
        }
    }

    public final void fetchEffectList2(List<String> list, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener) {
        Map mapLIZ;
        if (this.effectPlatform != null) {
            ArrayList arrayList = new ArrayList(list);
            EffectPlatform effectPlatform = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            IEffectPlatformBaseListener<EffectListResponse> kNListener = ListenerAdaptExtKt.toKNListener(iFetchEffectListByIdsListener);
            EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
            effectRepositoryLJIILIIL.getClass();
            String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(new FetchEffectListByIdsTask(effectRepositoryLJIILIIL.LIZ, arrayList, strLIZ, mapLIZ, true, effectRepositoryLJIILIIL.LIZLLL));
            }
        }
    }

    public final void isTagUpdated(final String effectId, final String updateTime, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(effectId);
            Intrinsics.checkNotNull(updateTime);
            final IEffectPlatformBaseListener<Boolean> kNListener = ListenerAdaptExtKt.toKNListener(iIsTagNeedUpdatedListener);
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(updateTime, "updateTime");
            final C2316711FfW c2316711FfW = (C2316711FfW) effectPlatform.LIZLLL.getValue();
            c2316711FfW.getClass();
            String strLIZ = C2316971Ffw.LIZ();
            if (c2316711FfW.LIZIZ.LIZ == null) {
                c2316711FfW.LIZ.LJJJ.LIZIZ(strLIZ, new IEffectPlatformBaseListener<HashMap<String, String>>() { // from class: X.1Ffc
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(HashMap<String, String> map) {
                        HashMap<String, String> response = map;
                        Intrinsics.checkNotNullParameter(response, "response");
                        C2317631Fh0<C2316701FfV<String, String>> c2317631Fh0 = c2316711FfW.LIZIZ;
                        if (c2317631Fh0.LIZ == null) {
                            C2317341FgX.LIZIZ(c2317631Fh0, new C2316701FfV(true));
                        }
                        C2316701FfV<String, String> c2316701FfV = c2316711FfW.LIZIZ.LIZ;
                        if (c2316701FfV != null) {
                            c2316701FfV.putAll(response);
                        }
                        c2316711FfW.LIZ(effectId, updateTime, kNListener);
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(HashMap<String, String> map, ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        C2317631Fh0<C2316701FfV<String, String>> c2317631Fh0 = c2316711FfW.LIZIZ;
                        if (c2317631Fh0.LIZ == null) {
                            C2317341FgX.LIZIZ(c2317631Fh0, new C2316701FfV(true));
                        }
                        IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener = kNListener;
                        if (iEffectPlatformBaseListener != null) {
                            iEffectPlatformBaseListener.onSuccess(Boolean.TRUE);
                        }
                    }
                });
                ReadUpdateTagTask readUpdateTagTask = new ReadUpdateTagTask(c2316711FfW.LIZ, strLIZ);
                C2316561FfH c2316561FfH = c2316711FfW.LIZ.LJJIIZ;
                if (c2316561FfH != null) {
                    c2316561FfH.LIZ(readUpdateTagTask);
                    return;
                }
                return;
            }
            c2316711FfW.LIZ(effectId, updateTime, kNListener);
        }
    }

    public final void resumeEffectTask(Effect effect, boolean z, boolean z2) {
        String str;
        InterfaceC2315761Fdz interfaceC2315761Fdz;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(effect);
            Intrinsics.checkNotNullParameter(effect, "effect");
            EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
            effectRepositoryLJIILIIL.getClass();
            String strExpectedMd5 = EffectKt.expectedMd5(effect);
            if (!C1020003s3.LIZIZ(strExpectedMd5) && (str = effectRepositoryLJIILIIL.LIZIZ.get(strExpectedMd5)) != null) {
                IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = effectRepositoryLJIILIIL.LIZ.LJJJ.LIZ(str);
                if (iEffectPlatformBaseListenerLIZ instanceof InterfaceC2315761Fdz) {
                    interfaceC2315761Fdz = (InterfaceC2315761Fdz) iEffectPlatformBaseListenerLIZ;
                } else {
                    interfaceC2315761Fdz = null;
                }
                C2315771Fe0 c2315771Fe0 = new C2315771Fe0();
                c2315771Fe0.LIZ = false;
                c2315771Fe0.LIZIZ = z;
                c2315771Fe0.LIZJ = z2;
                effectRepositoryLJIILIIL.LIZJ(effect, c2315771Fe0, interfaceC2315761Fdz);
            }
        }
    }

    public final void updateTag(final String effectId, final String updateTime, IUpdateTagListener iUpdateTagListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(effectId);
            Intrinsics.checkNotNull(updateTime);
            final InterfaceC2317111FgA kNListener = ListenerAdaptExtKt.toKNListener(iUpdateTagListener);
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(updateTime, "updateTime");
            final C2316711FfW c2316711FfW = (C2316711FfW) effectPlatform.LIZLLL.getValue();
            c2316711FfW.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (c2316711FfW.LIZIZ.LIZ == null) {
                c2316711FfW.LIZ.LJJJ.LIZIZ(strLIZ, new IEffectPlatformBaseListener<HashMap<String, String>>() { // from class: X.1Ffh
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(HashMap<String, String> map) {
                        HashMap<String, String> response = map;
                        Intrinsics.checkNotNullParameter(response, "response");
                        C2317631Fh0<C2316701FfV<String, String>> c2317631Fh0 = c2316711FfW.LIZIZ;
                        if (c2317631Fh0.LIZ == null) {
                            C2317341FgX.LIZIZ(c2317631Fh0, new C2316701FfV(true));
                        }
                        C2316701FfV<String, String> c2316701FfV = c2316711FfW.LIZIZ.LIZ;
                        if (c2316701FfV != null) {
                            c2316701FfV.putAll(response);
                        }
                        c2316711FfW.LIZIZ(strLIZ, effectId, updateTime, kNListener);
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(HashMap<String, String> map, ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        C2317631Fh0<C2316701FfV<String, String>> c2317631Fh0 = c2316711FfW.LIZIZ;
                        if (c2317631Fh0.LIZ == null) {
                            C2317341FgX.LIZIZ(c2317631Fh0, new C2316701FfV(true));
                        }
                    }
                });
                ReadUpdateTagTask readUpdateTagTask = new ReadUpdateTagTask(c2316711FfW.LIZ, strLIZ);
                C2316561FfH c2316561FfH = c2316711FfW.LIZ.LJJIIZ;
                if (c2316561FfH != null) {
                    c2316561FfH.LIZ(readUpdateTagTask);
                    return;
                }
                return;
            }
            c2316711FfW.LIZIZ(strLIZ, effectId, updateTime, kNListener);
        }
    }

    public final void preloadResource(final int i, final String businessKey, Map<String, ? extends Object> map) {
        final Map mapLIZ;
        long jLongValue;
        C2316561FfH c2316561FfH;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(businessKey);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            Intrinsics.checkNotNullParameter(businessKey, "businessKey");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            C2207331BKm<C2314931Fce> c2207331BKm = C2315551Fde.LIZ;
            EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
            C2314991Fck c2314991Fck = new C2314991Fck(effectConfig, businessKey);
            final String strLIZ = C2316971Ffw.LIZ();
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, c2314991Fck);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = C2315551Fde.LIZIZ.get(businessKey);
            if (l == null) {
                jLongValue = 0;
            } else {
                jLongValue = l.longValue();
            }
            if (jCurrentTimeMillis - jLongValue > C2315551Fde.LIZJ && (c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ) != null) {
                final EffectConfig effectConfig2 = c2316661FfRLJIIL.LIZ;
                c2316561FfH.LIZ(new BaseNetworkTask<PreloadResponse, PreloadResponse>(effectConfig2, i, businessKey, mapLIZ, strLIZ) { // from class: X.1Fe5
                    public final EffectConfig LJIILLIIL;
                    public final int LJIIZILJ;
                    public final String LJIJ;
                    public final Map<String, Object> LJIJI;

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIJJI() {
                        return BuildConfig.VERSION_CODE;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIL() {
                        return this.LJIILLIIL.LJIJ;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final NetRequest LJIIIZ() {
                        List<C2315061Fcr> listLJFF;
                        String str;
                        HashMap map2 = new HashMap();
                        map2.put("busi_id", Integer.valueOf(this.LJIIZILJ));
                        map2.put("busi_key", this.LJIJ);
                        map2.put("ck_resource_sdk_version", "1.2.0");
                        Map<String, Object> map3 = this.LJIJI;
                        if (map3 != null) {
                            for (Map.Entry<String, Object> entry : map3.entrySet()) {
                                Object value = entry.getValue();
                                if (value != null) {
                                    map2.put(entry.getKey(), value);
                                }
                            }
                        }
                        C2314971Fci c2314971FciLIZ = C2315971FeK.LIZ(this.LJIILLIIL.LJJIJIIJI);
                        if (c2314971FciLIZ == null) {
                            listLJFF = null;
                        } else {
                            listLJFF = c2314971FciLIZ.LJFF();
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        if (listLJFF != null) {
                            for (C2315061Fcr c2315061Fcr : listLJFF) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(this.LJIILLIIL.LJIIJ);
                                FileManager.LIZ.getClass();
                                sb.append(FileManager.LJFF);
                                sb.append(c2315061Fcr.LIZ);
                                if (FileManager.LIZLLL(sb.toString())) {
                                    String[] strArrLIZ = C631002Rl.LIZ(c2315061Fcr.LJFF);
                                    int length = strArrLIZ.length;
                                    int i2 = 0;
                                    while (i2 < length) {
                                        String str2 = strArrLIZ[i2];
                                        i2++;
                                        linkedHashSet.add(str2);
                                    }
                                    arrayList.add(new LocalPreloadResource(c2315061Fcr.LIZIZ, c2315061Fcr.LIZJ));
                                } else {
                                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                    String str3 = "[预加载][配置请求][文件丢失][" + c2315061Fcr.LIZ + ']';
                                    c2318031Fhe.getClass();
                                    C2318031Fhe.LIZLLL("JKL", str3);
                                    arrayList2.add(c2315061Fcr.LIZ);
                                }
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            String str4 = (String) it.next();
                            C2314971Fci c2314971FciLIZ2 = C2315971FeK.LIZ(this.LJIILLIIL.LJJIJIIJI);
                            if (c2314971FciLIZ2 != null) {
                                c2314971FciLIZ2.LIZLLL(str4);
                            }
                        }
                        Object[] array = linkedHashSet.toArray(new String[0]);
                        if (array != null) {
                            String[] strArr = (String[]) array;
                            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[预加载][配置请求][本地BusinessKey][");
                            sb2.append(C2315421FdR.LIZIZ(strArr));
                            sb2.append(']');
                            String strRelease = StringBuilderCache.release(sb2);
                            c2318031Fhe2.getClass();
                            C2318031Fhe.LIZ("JKL", strRelease);
                            map2.put("local_busi_key_list", strArr);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[预加载][配置请求][本地ResourceList][");
                            sb3.append(arrayList);
                            sb3.append(']');
                            C2318031Fhe.LIZ("JKL", StringBuilderCache.release(sb3));
                            Object[] array2 = arrayList.toArray(new LocalPreloadResource[0]);
                            if (array2 != null) {
                                map2.put("local_preload_resource_list", array2);
                                EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                                EffectConfig effectConfig3 = this.LJIILLIIL;
                                effectRequestUtil.getClass();
                                HashMap mapLIZ2 = EffectRequestUtil.LIZ(effectConfig3, true, true);
                                if (this.LJIILLIIL.LJJJJZ) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                mapLIZ2.put("model_mapping", str);
                                map2.put("base_info", mapLIZ2);
                                HashMap map4 = new HashMap();
                                map4.put("Content-Type", "application/json");
                                return new NetRequest(Intrinsics.stringPlus(this.LJIILLIIL.LJJIIZI, "/model/api/resource/preload"), null, HTTPMethod.POST, map4, map2, "application/json", null, 194);
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final String LJIIJ(String response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("[预加载][配置请求][数据返回]: ", response);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZ("JKL", strStringPlus);
                        return response;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(responseString, "responseString");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, PreloadResponse.class);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("EffectPreloadTask", strStringPlus, null);
                        exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                        super.LJIILL(str, str2, exceptionResult);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[预加载][配置请求][失败][");
                        sb.append(exceptionResult);
                        sb.append(']');
                        C2318031Fhe.LIZIZ("JKL", StringBuilderCache.release(sb), null);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        super.LJIIZILJ(j, j2, j3, result);
                        C2318031Fhe.LIZ.getClass();
                        C2318031Fhe.LIZ("JKL", "[预加载][配置请求][成功]");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(effectConfig2.LJIL.LIZ, effectConfig2.LJIJJLI, effectConfig2.LJJJ, strLIZ, effectConfig2.LJJJIL);
                        Intrinsics.checkNotNullParameter(effectConfig2, "effectConfig");
                        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
                        Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                        this.LJIILLIIL = effectConfig2;
                        this.LJIIZILJ = i;
                        this.LJIJ = businessKey;
                        this.LJIJI = mapLIZ;
                    }
                });
            }
            EffectConfig effectConfig3 = c2316661FfRLJIIL.LIZ;
            Intrinsics.checkNotNullParameter(effectConfig3, "effectConfig");
            C2315551Fde.LIZLLL = true;
            C2207331BKm<C2314931Fce> c2207331BKm2 = C2315551Fde.LIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<C2314931Fce> it = c2207331BKm2.iterator();
            while (it.hasNext()) {
                C2314931Fce next = it.next();
                if (Intrinsics.areEqual(next.LJIIJJI, businessKey)) {
                    arrayList.add(next);
                }
            }
            C2315551Fde.LIZ.removeAll(arrayList);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                BaseTask baseTask = (BaseTask) it2.next();
                baseTask.LIZLLL = false;
                C2207331BKm<C2314931Fce> c2207331BKm3 = C2315551Fde.LIZ;
                C2315551Fde.LIZ.add(baseTask);
                C2316561FfH c2316561FfH2 = effectConfig3.LJJIIZ;
                if (c2316561FfH2 != null) {
                    c2316561FfH2.LIZ(baseTask);
                }
            }
        }
    }

    public final void fetchEffectList(List<String> resourceIds, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener) {
        Map mapLIZ;
        Intrinsics.checkNotNullParameter(resourceIds, "resourceIds");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            IEffectPlatformBaseListener<EffectListResponse> kNListener = ListenerAdaptExtKt.toKNListener(iFetchEffectListByIdsListener);
            EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
            effectRepositoryLJIILIIL.getClass();
            String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(new FetchEffectListByIdsTask(effectRepositoryLJIILIIL.LIZ, resourceIds, strLIZ, mapLIZ, false, effectRepositoryLJIILIIL.LIZLLL));
            }
        }
    }

    public final void checkCategoryIsUpdate(String panel, String category, Map<String, String> map, ICheckChannelListener iCheckChannelListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        checkUpdate(panel, category, 1, map, iCheckChannelListener);
    }

    public final void modifyFavoriteList(String str, List<String> effectIds, Boolean bool, IModFavoriteList listener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(listener, "listener");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(bool);
            effectPlatform.LJIJJLI(str, effectIds, bool.booleanValue(), ListenerAdaptExtKt.toKNListener(listener));
        }
    }

    public final void fetchCategoryInfo(String panel, List<Integer> categoryIds, Map<String, String> map, IFetchCategoryInfoListener iFetchCategoryInfoListener) {
        Map mapLIZ;
        Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(panel);
        if (map == null) {
            mapLIZ = null;
        } else {
            mapLIZ = C613702Ku.LIZ(map);
        }
        EffectPlatform effectPlatform2 = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform2);
        IEffectPlatformBaseListener<CategoryInfoModelList> kNListener = ListenerAdaptExtKt.toKNListener(iFetchCategoryInfoListener, effectPlatform2.LIZ.LJJIIZ);
        effectPlatform.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        effectPlatform.LJIIL().LIZJ(panel, categoryIds, false, mapLIZ, kNListener);
    }

    public final void fetchCategoryInfoFromCache(String panel, List<Integer> categoryIds, Map<String, String> map, IFetchCategoryInfoListener iFetchCategoryInfoListener) {
        Map mapLIZ;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        if (map == null) {
            mapLIZ = null;
        } else {
            mapLIZ = C613702Ku.LIZ(map);
        }
        EffectPlatform effectPlatform2 = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform2);
        IEffectPlatformBaseListener<CategoryInfoModelList> kNListener = ListenerAdaptExtKt.toKNListener(iFetchCategoryInfoListener, effectPlatform2.LIZ.LJJIIZ);
        effectPlatform.getClass();
        effectPlatform.LJIIL().LIZJ(panel, categoryIds, true, mapLIZ, kNListener);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0G8M] */
    public final void fetchCustomizedEffects(final String panel, final String category, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        final Map mapLIZ;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        final EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            final IEffectPlatformBaseListener<CategoryPageModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchCategoryEffectListener, effectPlatform2.LIZ.LJJIIZ);
            final C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            final ?? r0 = new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: X.0G8M
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    final CategoryPageModel response = categoryPageModel;
                    Intrinsics.checkNotNullParameter(response, "response");
                    C2316661FfR c2316661FfRLJIIL2 = effectPlatform.LJIIL();
                    String str = panel;
                    Map<String, String> map2 = mapLIZ;
                    final IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener = kNListener;
                    c2316661FfRLJIIL2.LJIIIIZZ(str, map2, new IEffectPlatformBaseListener<QueryCustomizedEffectsData>() { // from class: X.0G8L
                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(QueryCustomizedEffectsData queryCustomizedEffectsData) {
                            List<Effect> category_effects;
                            QueryCustomizedEffectsData queryCustomizedEffectsData2 = queryCustomizedEffectsData;
                            Intrinsics.checkNotNullParameter(queryCustomizedEffectsData2, "queryCustomizedEffectsData");
                            ArrayList arrayList = new ArrayList();
                            CategoryEffectModel category_effects2 = response.getCategory_effects();
                            if (category_effects2 != null && (category_effects = category_effects2.getCategory_effects()) != null) {
                                arrayList.addAll(category_effects);
                            }
                            List<Effect> effects = queryCustomizedEffectsData2.getEffects();
                            if (effects != null) {
                                arrayList.addAll(effects);
                            }
                            CategoryEffectModel category_effects3 = response.getCategory_effects();
                            if (category_effects3 != null) {
                                category_effects3.setCategory_effects(arrayList);
                            }
                            IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                            if (iEffectPlatformBaseListener2 != null) {
                                iEffectPlatformBaseListener2.onSuccess(response);
                            }
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(QueryCustomizedEffectsData queryCustomizedEffectsData, ExceptionResult exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                            if (iEffectPlatformBaseListener2 != null) {
                                iEffectPlatformBaseListener2.onSuccess(response);
                            }
                        }
                    });
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CategoryPageModel categoryPageModel, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener = kNListener;
                    if (iEffectPlatformBaseListener != null) {
                        iEffectPlatformBaseListener.onFail(categoryPageModel, exception);
                    }
                }
            };
            c2316661FfRLJIIL.getClass();
            c2316661FfRLJIIL.LIZ(panel, category, 1, null, new IEffectPlatformBaseListener<Boolean>() { // from class: X.0G8Y
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(Boolean bool) {
                    if (bool.booleanValue()) {
                        c2316661FfRLJIIL.LIZIZ(panel, category, 0, 0, 0, "0", false, null, r0);
                        return;
                    }
                    final C2316661FfR c2316661FfR = c2316661FfRLJIIL;
                    final String str = panel;
                    final String str2 = category;
                    final IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener = r0;
                    c2316661FfR.LIZIZ(str, str2, 0, 0, 0, "0", true, null, new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: X.0G8X
                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(CategoryPageModel response) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                            if (iEffectPlatformBaseListener2 != null) {
                                iEffectPlatformBaseListener2.onSuccess(response);
                            }
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(CategoryPageModel categoryPageModel, ExceptionResult exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            c2316661FfR.LIZIZ(str, str2, 0, 0, 0, "0", false, null, iEffectPlatformBaseListener);
                        }
                    });
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(Boolean bool, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    c2316661FfRLJIIL.LIZIZ(panel, category, 0, 0, 0, "0", false, null, r0);
                }
            });
        }
    }

    public final void fetchRankingCategoryList(final int i, final int i2, final int i3, IEffectPlatformBaseListener<RankingCategoryListModel> iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<RankingCategoryListModel, RankingCategoryResponse> baseNetworkTask = new BaseNetworkTask<RankingCategoryListModel, RankingCategoryResponse>(effectConfig, i, i2, i3, strLIZ) { // from class: X.1FfN
                public final EffectConfig LJIILLIIL;
                public final int LJIIZILJ;
                public final int LJIJ;
                public final int LJIJI;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ.put("ranking_category", String.valueOf(this.LJIIZILJ));
                    mapLIZ.put("cursor", String.valueOf(this.LJIJ));
                    mapLIZ.put("count", String.valueOf(this.LJIJI));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) this.LJIILLIIL.LJJIIZI);
                    sb.append((Object) this.LJIILLIIL.LIZ);
                    sb.append("/rankinglist/category");
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, StringBuilderCache.release(sb)), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, RankingCategoryResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                    super.LJIILL(str, str2, exceptionResult);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = i;
                    this.LJIJ = i2;
                    this.LJIJI = i3;
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
        }
    }

    public final void modifyFavoriteList(String str, String effectId, Boolean bool, IModFavoriteList listener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.effectPlatform != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(effectId);
            EffectPlatform effectPlatform = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(bool);
            effectPlatform.LJIJJLI(str, arrayList, bool.booleanValue(), ListenerAdaptExtKt.toKNListener(listener));
        }
    }

    public final void queryTopChecklistEffects(final String panel, final Boolean bool, Map<String, String> map, IEffectPlatformBaseListener<QueryTopChecklistEffectsModel> iEffectPlatformBaseListener) {
        final Map mapLIZ;
        Intrinsics.checkNotNullParameter(panel, "panel");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
                c2316561FfH.LIZ(new BaseNetworkTask<QueryTopChecklistEffectsModel, QueryTopChecklistEffectsResponse>(effectConfig, panel, bool, mapLIZ, strLIZ) { // from class: X.1Ff8
                    public final EffectConfig LJIILLIIL;
                    public final String LJIIZILJ;
                    public final Boolean LJIJ;
                    public final Map<String, String> LJIJI;

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final NetRequest LJIIIZ() {
                        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        effectRequestUtil.getClass();
                        HashMap mapLIZ2 = EffectRequestUtil.LIZ(effectConfig2, true, true);
                        mapLIZ2.put("panel", this.LJIIZILJ);
                        Boolean bool2 = this.LJIJ;
                        if (bool2 != null) {
                            mapLIZ2.put("show_filtered_effects", String.valueOf(bool2.booleanValue()));
                        }
                        Map<String, String> map2 = this.LJIJI;
                        if (map2 != null) {
                            mapLIZ2.putAll(map2);
                        }
                        return new NetRequest(C423000GbX.LIZ(mapLIZ2, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/topchecklist/effects"), null, HTTPMethod.GET, null, null, null, null, 250);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(responseString, "responseString");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, QueryTopChecklistEffectsResponse.class);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("url fetch error, ", str);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("QueryTopChecklistEffectsTask", strStringPlus, null);
                        super.LJIILL(str, str2, exceptionResult);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                        List<Effect> bind_effects;
                        List<Effect> effects;
                        List<Effect> collection;
                        List<Effect> effects2;
                        List<Effect> bind_effects2;
                        QueryTopChecklistEffectsResponse result = (QueryTopChecklistEffectsResponse) abstractC2317351FgY;
                        Intrinsics.checkNotNullParameter(result, "result");
                        QueryTopChecklistEffectsModel data = result.getData();
                        if (data != null && (bind_effects2 = data.getBind_effects()) != null) {
                            for (Effect effect : bind_effects2) {
                                effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                            }
                        }
                        QueryTopChecklistEffectsModel data2 = result.getData();
                        if (data2 != null && (effects2 = data2.getEffects()) != null) {
                            for (Effect effect2 : effects2) {
                                effect2.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect2.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                            }
                        }
                        QueryTopChecklistEffectsModel data3 = result.getData();
                        if (data3 != null && (collection = data3.getCollection()) != null) {
                            for (Effect effect3 : collection) {
                                effect3.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect3.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                            }
                        }
                        C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                        String str = this.LJIILLIIL.LJIIIZ;
                        QueryTopChecklistEffectsModel data4 = result.getData();
                        List<Effect> collection2 = null;
                        if (data4 == null) {
                            bind_effects = null;
                        } else {
                            bind_effects = data4.getBind_effects();
                        }
                        c2314821FcT.getClass();
                        C2314821FcT.LJ(str, bind_effects);
                        String str2 = this.LJIILLIIL.LJIIIZ;
                        QueryTopChecklistEffectsModel data5 = result.getData();
                        if (data5 == null) {
                            effects = null;
                        } else {
                            effects = data5.getEffects();
                        }
                        C2314821FcT.LJ(str2, effects);
                        String str3 = this.LJIILLIIL.LJIIIZ;
                        QueryTopChecklistEffectsModel data6 = result.getData();
                        if (data6 != null) {
                            collection2 = data6.getCollection();
                        }
                        C2314821FcT.LJ(str3, collection2);
                        super.LJIIZILJ(j, j2, j3, result);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                        Intrinsics.checkNotNullParameter(panel, "panel");
                        Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                        this.LJIILLIIL = effectConfig;
                        this.LJIIZILJ = panel;
                        this.LJIJ = bool;
                        this.LJIJI = mapLIZ;
                    }
                });
            }
        }
    }

    public final void fetchEffectList(String panel, boolean z, Map<String, String> map, IFetchEffectChannelListener iFetchEffectChannelListener) {
        Map<String, String> mapLIZ;
        Intrinsics.checkNotNullParameter(panel, "panel");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            effectPlatform.LJIIIIZZ(panel, z, mapLIZ, ListenerAdaptExtKt.toKNListener(iFetchEffectChannelListener, effectPlatform2.LIZ.LJJIIZ));
        }
    }

    public final void fetchEffectList(List<String> effectIds, boolean z, Map<String, String> map, IFetchEffectListListener iFetchEffectListListener) {
        Map mapLIZ;
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            IEffectPlatformBaseListener<List<Effect>> kNListener = ListenerAdaptExtKt.toKNListener(iFetchEffectListListener);
            if (z) {
                effectPlatform.LJIILIIL().LIZLLL(effectIds, mapLIZ, new C0G8Z(effectPlatform, kNListener));
            } else {
                effectPlatform.LJIILIIL().LIZLLL(effectIds, mapLIZ, kNListener);
            }
        }
    }

    public final void fetchProviderEffect(String str, boolean z, int i, int i2, IFetchProviderEffect iFetchProviderEffect) {
        fetchProviderEffect(str, z, i, i2, null, iFetchProviderEffect);
    }

    private final void checkUpdate(String str, String str2, int i, Map<String, String> map, ICheckChannelListener iCheckChannelListener) {
        Map<String, String> mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            effectPlatform.LIZIZ(str, str2, i, mapLIZ, ListenerAdaptExtKt.toKNListener(iCheckChannelListener));
        }
    }

    public final void deleteCustomizedEffect(final long j, final List<String> effectIds, final int i, final Map<String, ? extends Object> map, IEffectPlatformBaseListener<CustomizedEffectDeleteResponse> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform == null) {
            return;
        }
        Intrinsics.checkNotNull(effectPlatform);
        C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
        c2316661FfRLJIIL.getClass();
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            c2316561FfH.LIZ(new BaseNetworkTask<CustomizedEffectDeleteResponse, CustomizedEffectDeleteResponse>(effectConfig, j, effectIds, i, strLIZ, map) { // from class: X.1Ff0
                public final EffectConfig LJIILLIIL;
                public final long LJIIZILJ;
                public final List<String> LJIJ;
                public final int LJIJI;
                public final Map<String, Object> LJIJJ;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return BuildConfig.VERSION_CODE;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIL() {
                    return this.LJIILLIIL.LJIJ;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    HashMap map2 = new HashMap();
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    map2.putAll(EffectRequestUtil.LIZ(effectConfig2, true, true));
                    map2.remove("aid");
                    map2.put("effect_ids", this.LJIJ);
                    map2.put("aid", Long.valueOf(this.LJIIZILJ));
                    map2.put("cus_type", Integer.valueOf(this.LJIJI));
                    Map<String, Object> map3 = this.LJIJJ;
                    if (map3 != null) {
                        map2.putAll(map3);
                    }
                    return new NetRequest(((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/customized/del", null, HTTPMethod.POST, null, map2, "application/json", null, 202);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, CustomizedEffectDeleteResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                    super.LJIILL(str, str2, exceptionResult);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(effectIds, "effectIds");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = j;
                    this.LJIJ = effectIds;
                    this.LJIJI = i;
                    this.LJIJJ = map;
                }
            });
        }
    }

    public final void fetchHotEffect(final int i, final int i2, Map<String, String> map, boolean z, IFetchHotEffectListener iFetchHotEffectListener) {
        final Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            IEffectPlatformBaseListener<FetchHotEffectResponse> kNListener = ListenerAdaptExtKt.toKNListener(iFetchHotEffectListener);
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<FetchHotEffectResponse, FetchHotEffectResponse> baseNetworkTask = new BaseNetworkTask<FetchHotEffectResponse, FetchHotEffectResponse>(effectConfig, i, i2, strLIZ, mapLIZ) { // from class: X.1FgC
                public final EffectConfig LJIILLIIL;
                public final int LJIIZILJ;
                public final int LJIJ;
                public final Map<String, String> LJIJI;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ2 = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ2.put("cursor", String.valueOf(this.LJIJ));
                    mapLIZ2.put("count", String.valueOf(this.LJIIZILJ));
                    mapLIZ2.put("panel", "default");
                    Map<String, String> map2 = this.LJIJI;
                    if (map2 != null) {
                        mapLIZ2.putAll(map2);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ2, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/hoteffects"), null, null, null, null, null, null, 254);
                }

                /* JADX WARN: Removed duplicated region for block: B:88:0x016c  */
                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask, com.ss.ugc.effectplatform.task.BaseTask
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL() throws com.ss.ugc.effectplatform.exception.NetException, com.ss.ugc.effectplatform.exception.JsonException, com.ss.ugc.effectplatform.exception.StatusCodeException {
                    /*
                        Method dump skipped, instructions count: 417
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2317131FgC.LIZLLL():void");
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(stream, "stream");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, FetchHotEffectResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, FetchHotEffectResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
                public final void LJIIZILJ(long j, long j2, long j3, FetchHotEffectResponse result) {
                    String strConvertObjToJson;
                    InterfaceC2315181Fd3 interfaceC2315181Fd3;
                    Intrinsics.checkNotNullParameter(result, "result");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    List<Effect> effect_list = result.getEffect_list();
                    if (effect_list != null) {
                        for (Effect effect : effect_list) {
                            effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                        }
                    }
                    List<Effect> collection_list = result.getCollection_list();
                    if (collection_list != null) {
                        for (Effect effect2 : collection_list) {
                            effect2.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect2.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                        }
                    }
                    C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                    String str = this.LJIILLIIL.LJIIIZ;
                    List<Effect> effect_list2 = result.getEffect_list();
                    c2314821FcT.getClass();
                    C2314821FcT.LJ(str, effect_list2);
                    C2314821FcT.LJ(this.LJIILLIIL.LJIIIZ, result.getCollection_list());
                    C2314821FcT.LJIIIIZZ(result.getUrlPrefix(), result.getEffect_list());
                    C2314821FcT.LJIIIIZZ(result.getUrlPrefix(), result.getCollection_list());
                    C2314821FcT.LJFF(result.getRecId(), result.getEffect_list());
                    C2314821FcT.LJFF(result.getRecId(), result.getCollection_list());
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                    if (interfaceC965670b7y != null) {
                        C2314631FcA.LJIIIIZZ(interfaceC965670b7y, true, effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j)), TuplesKt.to("network_time", Long.valueOf(j2 - j)), TuplesKt.to("json_time", Long.valueOf(j3 - j2))), "");
                    }
                    super.LJIIZILJ(j, j2, j3, result);
                    try {
                        IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                        if (iJsonConverter != null && (strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(result)) != null && (interfaceC2315181Fd3 = this.LJIILLIIL.LJJIII.LIZ) != null) {
                            interfaceC2315181Fd3.save("effectgalleryhot", strConvertObjToJson);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchHotEffectListTask", "saveHotEffectList", "java/lang/Exception", ProfileManager.VERSION);
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("saveHotEffectList: ", e);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("FetchHotEffectListTask", strStringPlus, null);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL, effectConfig.LJJJJZI);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = i;
                    this.LJIJ = i2;
                    this.LJIJI = mapLIZ;
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
        }
    }

    public final void fetchProviderEffectsByGiphyIds(String giphyIds, String str, Map<String, String> map, boolean z, IEffectPlatformBaseListener<GifProviderEffectListResponse> iEffectPlatformBaseListener) {
        Map mapLIZ;
        Intrinsics.checkNotNullParameter(giphyIds, "giphyIds");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
            effectRepositoryLJIILIIL.getClass();
            String strLIZ = C2316971Ffw.LIZ();
            if (iEffectPlatformBaseListener != null) {
                effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            }
            C2316671FfS c2316671FfS = new C2316671FfS(effectRepositoryLJIILIIL.LIZ, strLIZ, giphyIds, str, mapLIZ, z);
            C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(c2316671FfS);
            }
        }
    }

    public final void fetchRewardEffects(final String panel, final int i, final int i2, Map<String, String> map, IRewardEffectsListener iRewardEffectsListener) {
        final Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform == null) {
            if (iRewardEffectsListener != null) {
                iRewardEffectsListener.onFailed(new com.ss.android.ugc.effectmanager.common.task.ExceptionResult(new IllegalAccessException("mEffectPlatform is null")));
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(panel);
        if (map == null) {
            mapLIZ = null;
        } else {
            mapLIZ = C613702Ku.LIZ(map);
        }
        IEffectPlatformBaseListener<QueryRewardEffectsResponse> kNListener = ListenerAdaptExtKt.toKNListener(iRewardEffectsListener);
        Intrinsics.checkNotNullParameter(panel, "panel");
        C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
        c2316661FfRLJIIL.getClass();
        final String strLIZ = C2316971Ffw.LIZ();
        if (kNListener != null) {
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
        }
        C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            c2316561FfH.LIZ(new BaseNetworkTask<QueryRewardEffectsResponse, QueryRewardEffectsResponse>(effectConfig, panel, strLIZ, i, i2, mapLIZ) { // from class: X.1FfI
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final int LJIJ;
                public final int LJIJI;
                public final Map<String, String> LJIJJ;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return BuildConfig.VERSION_CODE;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIL() {
                    return this.LJIILLIIL.LJIJ;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ2 = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ2.put("panel", this.LJIIZILJ);
                    mapLIZ2.put("cursor", String.valueOf(this.LJIJI));
                    mapLIZ2.put("count", String.valueOf(this.LJIJ));
                    Map<String, String> map2 = this.LJIJJ;
                    if (map2 != null) {
                        mapLIZ2.putAll(map2);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ2, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/v3/effect/reward"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, QueryRewardEffectsResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                    super.LJIILL(str, str2, exceptionResult);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    QueryRewardEffectsResponse result = (QueryRewardEffectsResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                    String str = this.LJIILLIIL.LJIIIZ;
                    String str2 = this.LJIIZILJ;
                    List<Effect> reward_effects = result.getReward_effects();
                    c2314821FcT.getClass();
                    C2314821FcT.LIZLLL(str, str2, reward_effects);
                    if (this.LJIILLIIL.LJIJJ == 2) {
                        C2314821FcT.LJIIIIZZ(result.getUrl_prefix(), result.getReward_effects());
                    }
                    super.LJIIZILJ(j, j2, j3, result);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(panel, "panel");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = panel;
                    this.LJIJ = i;
                    this.LJIJI = i2;
                    this.LJIJJ = mapLIZ;
                }
            });
        }
    }

    public final void searchProviderEffect(String keyWord, String str, int i, int i2, boolean z, IFetchProviderEffect iFetchProviderEffect) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        searchProviderEffect(keyWord, str, i, i2, z, null, iFetchProviderEffect);
    }

    public final void fetchPanelInfoFromCache(String panel, boolean z, String str, int i, int i2, IFetchPanelInfoListener iFetchPanelInfoListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            IEffectPlatformBaseListener<PanelInfoModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchPanelInfoListener, effectPlatform2.LIZ.LJJIIZ);
            Intrinsics.checkNotNullParameter(panel, "panel");
            effectPlatform.LJIIL().LJI(panel, z, str, i, i2, true, false, null, kNListener);
        }
    }

    public final void fetchProviderEffect(final String str, boolean z, final int i, final int i2, final String str2, IFetchProviderEffect iFetchProviderEffect) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            IEffectPlatformBaseListener<ProviderEffectModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchProviderEffect);
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<ProviderEffectModel, ProviderEffectListResponse> baseNetworkTask = new BaseNetworkTask<ProviderEffectModel, ProviderEffectListResponse>(i, i2, effectConfig, strLIZ, str, str2) { // from class: X.1FfT
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final int LJIJ;
                public final int LJIJI;
                public final String LJIJJ;
                public final Map<String, String> LJIJJLI;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    String str3 = this.LJIIZILJ;
                    if (str3 != null) {
                        mapLIZ.put("library", str3);
                    }
                    mapLIZ.put("cursor", String.valueOf(this.LJIJ));
                    mapLIZ.put("count", String.valueOf(this.LJIJI));
                    String str4 = this.LJIJJ;
                    if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                        mapLIZ.put("giphy_type", this.LJIJJ);
                    }
                    Map<String, String> map = this.LJIJJLI;
                    if (map != null) {
                        mapLIZ.putAll(map);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/stickers/recommend"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, ProviderEffectListResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str3, String str4, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(null, null, null);
                    super.LJIILL(str3, str4, exceptionResult);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    String strConvertObjToJson;
                    InterfaceC2315181Fd3 interfaceC2315181Fd3;
                    List<ProviderEffect> sticker_list;
                    ProviderEffectListResponse result = (ProviderEffectListResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    ProviderEffectModel data = result.getData();
                    if (data != null) {
                        if (data.getSticker_list() != null && (sticker_list = data.getSticker_list()) != null) {
                            for (ProviderEffect providerEffect : sticker_list) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(this.LJIILLIIL.LJIIIZ);
                                FileManager.LIZ.getClass();
                                sb.append(FileManager.LJFF);
                                sb.append(providerEffect.getId());
                                sb.append(".gif");
                                providerEffect.setPath(StringBuilderCache.release(sb));
                            }
                        }
                        try {
                            String strLJIIJ = C2317171FgG.LJIIJ(this.LJIILLIIL.LJFF, this.LJIIZILJ);
                            IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                            if (iJsonConverter != null && (strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(data)) != null && (interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII)) != null) {
                                interfaceC2315181Fd3.save(strLJIIJ, strConvertObjToJson);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchProviderEffectTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                            String strValueOf = String.valueOf(e);
                            c2318031Fhe.getClass();
                            C2318031Fhe.LIZIZ("FetchProviderEffectTask", strValueOf, null);
                        }
                        super.LJIIZILJ(j, j2, j3, result);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = str;
                    this.LJIJ = i;
                    this.LJIJI = i2;
                    this.LJIJJ = str2;
                    this.LJIJJLI = null;
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
        }
    }

    public final void updateCustomizedEffect(final long j, final String effectId, final int i, final String str, final Map<String, ? extends Object> map, IEffectPlatformBaseListener<CustomizedEffectUpdateResponse> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform == null) {
            return;
        }
        Intrinsics.checkNotNull(effectPlatform);
        C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
        c2316661FfRLJIIL.getClass();
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            c2316561FfH.LIZ(new BaseNetworkTask<CustomizedEffectUpdateResponse, CustomizedEffectUpdateResponse>(effectConfig, j, effectId, i, str, strLIZ, map) { // from class: X.1Fez
                public final EffectConfig LJIILLIIL;
                public final long LJIIZILJ;
                public final String LJIJ;
                public final int LJIJI;
                public final String LJIJJ;
                public final Map<String, Object> LJIJJLI;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return BuildConfig.VERSION_CODE;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIL() {
                    return this.LJIILLIIL.LJIJ;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    HashMap map2 = new HashMap();
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    map2.putAll(EffectRequestUtil.LIZ(effectConfig2, true, true));
                    map2.remove("aid");
                    map2.put("aid", Long.valueOf(this.LJIIZILJ));
                    map2.put("effect_id", this.LJIJ);
                    map2.put("cus_type", Integer.valueOf(this.LJIJI));
                    String str2 = this.LJIJJ;
                    if (str2 != null) {
                        map2.put("effect_name", str2);
                    }
                    Map<String, Object> map3 = this.LJIJJLI;
                    if (map3 != null) {
                        map2.putAll(map3);
                    }
                    return new NetRequest(((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/customized/update", null, HTTPMethod.POST, null, map2, "application/json", null, 202);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, CustomizedEffectUpdateResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str2, String str3, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str2, this.LJIILLIIL.LJJIIZI, str3);
                    super.LJIILL(str2, str3, exceptionResult);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(effectId, "effectId");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = j;
                    this.LJIJ = effectId;
                    this.LJIJI = i;
                    this.LJIJJ = str;
                    this.LJIJJLI = map;
                }
            });
        }
    }

    public final void fetchPanelInfo(String panel, boolean z, String str, int i, int i2, IFetchPanelInfoListener iFetchPanelInfoListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            IEffectPlatformBaseListener<PanelInfoModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchPanelInfoListener, effectPlatform2.LIZ.LJJIIZ);
            Intrinsics.checkNotNullParameter(panel, "panel");
            effectPlatform.LJIIL().LJI(panel, z, str, i, i2, false, false, null, kNListener);
        }
    }

    @Deprecated(message = "")
    public final void searchEffect(final String panel, final String keyWord, final int i, final int i2, Map<String, String> map, ISearchEffectListener iSearchEffectListener) {
        final Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            Intrinsics.checkNotNull(keyWord);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            IEffectPlatformBaseListener<SearchEffectResponse> kNListener = ListenerAdaptExtKt.toKNListener(iSearchEffectListener);
            Intrinsics.checkNotNullParameter(panel, "panel");
            Intrinsics.checkNotNullParameter(keyWord, "keyWord");
            EffectRepository effectRepositoryLJIILIIL = effectPlatform.LJIILIIL();
            effectRepositoryLJIILIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                final EffectConfig effectConfig = effectRepositoryLJIILIIL.LIZ;
                c2316561FfH.LIZ(new BaseNetworkTask<SearchEffectResponse, SearchEffectResponse>(i, i2, effectConfig, panel, keyWord, strLIZ, mapLIZ) { // from class: X.1FfL
                    public final EffectConfig LJIILLIIL;
                    public final String LJIIZILJ;
                    public final String LJIJ;
                    public final int LJIJI;
                    public final int LJIJJ;
                    public final Map<String, String> LJIJJLI;

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIJJI() {
                        return 10014;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final NetRequest LJIIIZ() {
                        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        effectRequestUtil.getClass();
                        HashMap mapLIZ2 = EffectRequestUtil.LIZ(effectConfig2, true, true);
                        mapLIZ2.put("panel", this.LJIIZILJ);
                        mapLIZ2.put("keyword", this.LJIJ);
                        mapLIZ2.put("cursor", String.valueOf(this.LJIJJ));
                        mapLIZ2.put("count", String.valueOf(this.LJIJI));
                        Map<String, String> map2 = this.LJIJJLI;
                        if (map2 != null) {
                            mapLIZ2.putAll(map2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) this.LJIILLIIL.LJJIIZI);
                        sb.append((Object) this.LJIILLIIL.LIZ);
                        sb.append("/search");
                        return new NetRequest(C423000GbX.LIZ(mapLIZ2, StringBuilderCache.release(sb)), null, HTTPMethod.GET, null, null, null, null, 250);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(responseString, "responseString");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, SearchEffectResponse.class);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                        SearchEffectResponse result = (SearchEffectResponse) abstractC2317351FgY;
                        Intrinsics.checkNotNullParameter(result, "result");
                        C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                        String str = this.LJIILLIIL.LJIIIZ;
                        String str2 = this.LJIIZILJ;
                        List<Effect> effect_list = result.getEffect_list();
                        c2314821FcT.getClass();
                        C2314821FcT.LIZLLL(str, str2, effect_list);
                        C2314821FcT.LIZLLL(this.LJIILLIIL.LJIIIZ, this.LJIIZILJ, result.getCollection_list());
                        C2314821FcT.LIZLLL(this.LJIILLIIL.LJIIIZ, this.LJIIZILJ, result.getBind_effects());
                        super.LJIIZILJ(j, j2, j3, result);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                        Intrinsics.checkNotNullParameter(panel, "panel");
                        Intrinsics.checkNotNullParameter(keyWord, "keyword");
                        Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                        this.LJIILLIIL = effectConfig;
                        this.LJIIZILJ = panel;
                        this.LJIJ = keyWord;
                        this.LJIJI = i;
                        this.LJIJJ = i2;
                        this.LJIJJLI = mapLIZ;
                    }
                });
            }
        }
    }

    public final void searchEffects(String searchId, String keyword, int i, int i2, Map<String, String> map, ISearchEffectListenerV2 listener) {
        Map mapLIZ;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(listener, "listener");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            effectPlatform.LJIILIIL().LJI(i, i2, ListenerAdaptExtKt.toKNListener(listener), searchId, keyword, null, mapLIZ);
        }
    }

    public final void fetchCategoryEffectFromCache(String str, String str2, int i, int i2, int i3, String str3, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(str);
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            effectPlatform.LJFF(str, str2, i, i2, i3, str3, ListenerAdaptExtKt.toKNListener(iFetchCategoryEffectListener, effectPlatform2.LIZ.LJJIIZ));
        }
    }

    public final void fetchPanelInfoPagingFromCache(String panel, String str, int i, int i2, int i3, String str2, IFetchPanelInfoListener iFetchPanelInfoListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            IEffectPlatformBaseListener<PanelInfoModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchPanelInfoListener, effectPlatform2.LIZ.LJJIIZ);
            Intrinsics.checkNotNullParameter(panel, "panel");
            effectPlatform.LJIIL().LJII(panel, str, i, i2, i3, str2, true, null, kNListener);
        }
    }

    public final void searchEffects(String searchId, String keyword, int i, int i2, String str, Map<String, String> map, ISearchEffectListenerV2 listener) {
        Map mapLIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(searchId);
            Intrinsics.checkNotNull(keyword);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            IEffectPlatformBaseListener<SearchEffectResponseV2> kNListener = ListenerAdaptExtKt.toKNListener(listener);
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            effectPlatform.LJIILIIL().LJI(i, i2, kNListener, searchId, keyword, str, mapLIZ);
        }
    }

    public final void searchProviderEffect(final String keyWord, final String str, final int i, final int i2, boolean z, final String str2, IFetchProviderEffect iFetchProviderEffect) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            IEffectPlatformBaseListener<ProviderEffectModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchProviderEffect);
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<ProviderEffectModel, ProviderEffectListResponse> baseNetworkTask = new BaseNetworkTask<ProviderEffectModel, ProviderEffectListResponse>(effectConfig, strLIZ, keyWord, str, i, i2, str2) { // from class: X.1FfU
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final String LJIJ;
                public final int LJIJI;
                public final int LJIJJ;
                public final String LJIJJLI;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    String str3 = this.LJIJ;
                    if (str3 != null) {
                        mapLIZ.put("library", str3);
                    }
                    String str4 = this.LJIIZILJ;
                    if (str4 != null) {
                        mapLIZ.put("word", str4);
                    }
                    mapLIZ.put("cursor", String.valueOf(this.LJIJI));
                    mapLIZ.put("count", String.valueOf(this.LJIJJ));
                    String str5 = this.LJIJJLI;
                    if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
                        mapLIZ.put("giphy_type", this.LJIJJLI);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/stickers/search"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, ProviderEffectListResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str3, String str4, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str3, this.LJIILLIIL.LJJIIZI, str4);
                    super.LJIILL(str3, str4, exceptionResult);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    List<ProviderEffect> sticker_list;
                    ProviderEffectListResponse result = (ProviderEffectListResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    ProviderEffectModel data = result.getData();
                    if (data != null && (sticker_list = data.getSticker_list()) != null) {
                        for (ProviderEffect providerEffect : sticker_list) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(this.LJIILLIIL.LJIIIZ);
                            FileManager.LIZ.getClass();
                            sb.append(FileManager.LJFF);
                            sb.append(providerEffect.getId());
                            sb.append(".gif");
                            providerEffect.setPath(StringBuilderCache.release(sb));
                        }
                        super.LJIIZILJ(j, j2, j3, result);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = keyWord;
                    this.LJIJ = str;
                    this.LJIJI = i;
                    this.LJIJJ = i2;
                    this.LJIJJLI = str2;
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
        }
    }

    public final void fetchCategoryEffect(String str, String str2, int i, int i2, int i3, String str3, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(str);
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            effectPlatform.LJ(str, str2, i, i2, i3, str3, null, ListenerAdaptExtKt.toKNListener(iFetchCategoryEffectListener, effectPlatform2.LIZ.LJJIIZ));
        }
    }

    public final void fetchInspirationFeedEffects(final String host, final int i, final int i2, final String str, final String str2, Map<String, String> map, IFetchEffectListListener iFetchEffectListListener) {
        final Map mapLIZ;
        Intrinsics.checkNotNullParameter(host, "host");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            IEffectPlatformBaseListener<List<Effect>> kNListener = ListenerAdaptExtKt.toKNListener(iFetchEffectListListener);
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            BaseNetworkTask<List<? extends Effect>, InspirationFeedEffectsResponse> baseNetworkTask = new BaseNetworkTask<List<? extends Effect>, InspirationFeedEffectsResponse>(i, i2, effectConfig, host, str, str2, strLIZ, mapLIZ) { // from class: X.1Ff6
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final int LJIJ;
                public final int LJIJI;
                public final String LJIJJ;
                public final String LJIJJLI;
                public final Map<String, String> LJIL;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ2 = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ2.put("inspiration_category", String.valueOf(this.LJIJ));
                    mapLIZ2.put("count", String.valueOf(this.LJIJI));
                    String str3 = this.LJIJJ;
                    if (str3 != null) {
                        mapLIZ2.put("insert_aweme_ids", str3);
                    }
                    String str4 = this.LJIJJLI;
                    if (str4 != null) {
                        mapLIZ2.put("enter_from", str4);
                    }
                    Map<String, String> map2 = this.LJIL;
                    if (map2 != null) {
                        mapLIZ2.putAll(map2);
                    }
                    return new NetRequest(C423000GbX.LIZ(mapLIZ2, Intrinsics.stringPlus(this.LJIIZILJ, "/aweme/v1/inspiration/feed/")), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, InspirationFeedEffectsResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str3, String str4, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    String strStringPlus = Intrinsics.stringPlus("url fetch error, ", str3);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZIZ("FetchInspirationFeedEffectsTask", strStringPlus, null);
                    super.LJIILL(str3, str4, exceptionResult);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    InspirationFeedEffectsResponse result = (InspirationFeedEffectsResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    List<? extends Effect> responseData = result.getResponseData();
                    if (responseData != null) {
                        for (Effect effect : responseData) {
                            effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                        }
                    }
                    C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                    String str3 = this.LJIILLIIL.LJIIIZ;
                    List<? extends Effect> responseData2 = result.getResponseData();
                    c2314821FcT.getClass();
                    C2314821FcT.LJ(str3, responseData2);
                    super.LJIIZILJ(j, j2, j3, result);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = host;
                    this.LJIJ = i;
                    this.LJIJI = i2;
                    this.LJIJJ = str;
                    this.LJIJJLI = str2;
                    this.LJIL = mapLIZ;
                }
            };
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(baseNetworkTask);
            }
        }
    }

    public final void fetchCategoryEffect(String str, String str2, int i, int i2, int i3, String str3, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        Map<String, String> mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(str);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            effectPlatform.LJ(str, str2, i, i2, i3, str3, mapLIZ, ListenerAdaptExtKt.toKNListener(iFetchCategoryEffectListener, effectPlatform2.LIZ.LJJIIZ));
        }
    }

    public final void fetchCategoryPagingEffect(String str, String str2, int i, int i2, int i3, String str3, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        Map<String, String> mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(str);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            effectPlatform.LJI(str, str2, i, i2, i3, str3, mapLIZ, ListenerAdaptExtKt.toKNListener(iFetchCategoryEffectListener, effectPlatform2.LIZ.LJJIIZ));
        }
    }

    public final void fetchCategoryPagingEffectFromCache(String panel, String str, int i, int i2, int i3, String str2, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            IEffectPlatformBaseListener<CategoryPageModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchCategoryEffectListener, effectPlatform2.LIZ.LJJIIZ);
            Intrinsics.checkNotNullParameter(panel, "panel");
            effectPlatform.LJIIL().LIZLLL(panel, str, i, i2, i3, str2, true, mapLIZ, kNListener);
        }
    }

    public final void fetchPanelInfo(String panel, boolean z, String str, int i, int i2, boolean z2, Map<String, String> map, IFetchPanelInfoListener iFetchPanelInfoListener) {
        Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform);
        Intrinsics.checkNotNull(panel);
        if (map == null) {
            mapLIZ = null;
        } else {
            mapLIZ = C613702Ku.LIZ(map);
        }
        EffectPlatform effectPlatform2 = this.effectPlatform;
        Intrinsics.checkNotNull(effectPlatform2);
        IEffectPlatformBaseListener<PanelInfoModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchPanelInfoListener, effectPlatform2.LIZ.LJJIIZ);
        effectPlatform.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        effectPlatform.LJIIL().LJI(panel, z, str, i, i2, false, z2, mapLIZ, kNListener);
    }

    public final void fetchPanelInfoPaging(String panel, String str, int i, int i2, int i3, String str2, Map<String, String> map, IFetchPanelInfoListener iFetchPanelInfoListener) {
        Map mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            IEffectPlatformBaseListener<PanelInfoModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchPanelInfoListener, effectPlatform2.LIZ.LJJIIZ);
            Intrinsics.checkNotNullParameter(panel, "panel");
            effectPlatform.LJIIL().LJII(panel, str, i, i2, i3, str2, false, mapLIZ, kNListener);
        }
    }

    public final void fetchPanelInfoChecked(final String panel, final boolean z, final String str, final int i, final int i2, boolean z2, Map<String, String> map, IFetchPanelInfoListener iFetchPanelInfoListener) {
        final Map mapLIZ;
        InterfaceC2316841Ffj fetchPanelInfoCheckedCacheTask;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(panel);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            IEffectPlatformBaseListener<PanelInfoModel> kNListener = ListenerAdaptExtKt.toKNListener(iFetchPanelInfoListener, effectPlatform2.LIZ.LJJIIZ);
            Intrinsics.checkNotNullParameter(panel, "panel");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            if (kNListener != null) {
                c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, kNListener);
            }
            if (z2) {
                fetchPanelInfoCheckedCacheTask = new FetchPanelInfoCheckedCacheTask(c2316661FfRLJIIL.LIZ, panel, strLIZ, z, str, i, i2);
            } else {
                final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
                fetchPanelInfoCheckedCacheTask = new BaseNetworkTask<PanelInfoModel, PanelInfoCheckedResponse>(effectConfig, panel, strLIZ, z, str, i, i2, mapLIZ) { // from class: X.1FgJ
                    public final EffectConfig LJIILLIIL;
                    public final String LJIIZILJ;
                    public final boolean LJIJ;
                    public final String LJIJI;
                    public final int LJIJJ;
                    public final int LJIJJLI;
                    public final Map<String, String> LJIL;
                    public PanelInfoCheckedResponse LJJ;
                    public final C2317631Fh0<Long> LJJI;

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIJJI() {
                        return BuildConfig.VERSION_CODE;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIL() {
                        return this.LJIILLIIL.LJIJ;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final NetRequest LJIIIZ() {
                        PanelInfoModel data;
                        String version;
                        PanelInfoCheckedResponse panelInfoCheckedResponse;
                        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        effectRequestUtil.getClass();
                        HashMap mapLIZ2 = EffectRequestUtil.LIZ(effectConfig2, true, true);
                        mapLIZ2.put("panel", this.LJIIZILJ);
                        InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII);
                        PanelInfoCheckedResponse panelInfoCheckedResponse2 = null;
                        if (interfaceC2315181Fd3 != null) {
                            C2315491FdY c2315491FdYQueryToStream = interfaceC2315181Fd3.queryToStream(C2317171FgG.LJFF(this.LJIJJLI, this.LJIJJ, this.LJIILLIIL.LJFF, this.LJIIZILJ, this.LJIJI, this.LJIJ));
                            if (c2315491FdYQueryToStream != null) {
                                try {
                                    String strLJII = FileManager.LJII(FileManager.LIZ, c2315491FdYQueryToStream);
                                    IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                                    if (iJsonConverter != null) {
                                        panelInfoCheckedResponse = (PanelInfoCheckedResponse) iJsonConverter.LIZ.convertJsonToObj(strLJII, PanelInfoCheckedResponse.class);
                                    } else {
                                        panelInfoCheckedResponse = null;
                                    }
                                    FileManager.LIZIZ(c2315491FdYQueryToStream);
                                    if (panelInfoCheckedResponse != null && panelInfoCheckedResponse.checkValue() && (!this.LJIILLIIL.LJJJIL || panelInfoCheckedResponse.verifySign())) {
                                        panelInfoCheckedResponse2 = panelInfoCheckedResponse;
                                    }
                                } catch (Throwable th) {
                                    try {
                                        CatcherTrace.reportThrowable(th, "c.s.u.eff1.ta.FetchPanelInfoCheckedTask", "loadEffectList", "java/lang/Throwable", ProfileManager.VERSION);
                                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                        String strStringPlus = Intrinsics.stringPlus("Json Parse Exception: ", th);
                                        c2318031Fhe.getClass();
                                        C2318031Fhe.LIZIZ("FetchPanelInfoCheckedTask", strStringPlus, null);
                                    } finally {
                                        FileManager.LIZ.getClass();
                                        FileManager.LIZIZ(c2315491FdYQueryToStream);
                                    }
                                }
                            }
                        }
                        this.LJJ = panelInfoCheckedResponse2;
                        if (panelInfoCheckedResponse2 != null && (data = panelInfoCheckedResponse2.getData()) != null && (version = data.getVersion()) != null) {
                            mapLIZ2.put("version", version);
                        }
                        if (this.LJIJ) {
                            mapLIZ2.put("has_category_effects", "true");
                            String str2 = this.LJIJI;
                            if (str2 == null) {
                                str2 = "default";
                            }
                            mapLIZ2.put("category", str2);
                            mapLIZ2.put("cursor", String.valueOf(this.LJIJJLI));
                            mapLIZ2.put("count", String.valueOf(this.LJIJJ));
                        }
                        String str3 = this.LJIILLIIL.LJJIIJZLJL;
                        if (str3 != null) {
                            mapLIZ2.put("test_status", str3);
                        }
                        C2314561Fc3.LIZ(mapLIZ2);
                        Map<String, String> map2 = this.LJIL;
                        if (map2 != null) {
                            mapLIZ2.putAll(map2);
                        }
                        return new NetRequest(C423000GbX.LIZ(mapLIZ2, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/panel/tryGetInfo"), null, HTTPMethod.GET, null, null, null, null, 250);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(stream, "stream");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, PanelInfoCheckedResponse.class);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(responseString, "responseString");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, PanelInfoCheckedResponse.class);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIILL(String str2, String str3, ExceptionResult exceptionResult) {
                        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("FetchPanelInfoCheckedTask", strStringPlus, null);
                        exceptionResult.LIZ(str2, this.LJIILLIIL.LJJIIZI, str3);
                        super.LJIILL(str2, str3, exceptionResult);
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                        if (interfaceC965670b7y != null) {
                            C2314631FcA.LIZIZ(interfaceC965670b7y, false, "panel_checked", effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ))), exceptionResult.LIZIZ);
                        }
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                        String strConvertObjToJson;
                        long jSave;
                        String rec_id;
                        PanelInfoCheckedResponse result = (PanelInfoCheckedResponse) abstractC2317351FgY;
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (Intrinsics.areEqual(result.getUpdated(), Boolean.FALSE)) {
                            if (this.LJJ != null) {
                                C2318031Fhe.LIZ.getClass();
                                C2318031Fhe.LIZ("FetchPanelInfoCheckedTask", "Suc: load data from cache");
                                PanelInfoCheckedResponse panelInfoCheckedResponse = this.LJJ;
                                Intrinsics.checkNotNull(panelInfoCheckedResponse);
                                super.LJIIZILJ(j, j2, j3, panelInfoCheckedResponse);
                            } else {
                                C2318031Fhe.LIZ.getClass();
                                C2318031Fhe.LIZIZ("FetchPanelInfoCheckedTask", "Failed: Local Data dismiss", null);
                                super.LJIILL(null, null, new ExceptionResult(10012, new IOException("Local Data dismiss")));
                            }
                        } else {
                            C2318031Fhe.LIZ.getClass();
                            C2318031Fhe.LIZ("FetchPanelInfoCheckedTask", "Suc: load data from server");
                            PanelInfoModel data = result.getData();
                            if (data == null) {
                                return;
                            }
                            CategoryEffectModel category_effects = data.getCategory_effects();
                            if (category_effects != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.addAll(category_effects.getCategory_effects());
                                arrayList.addAll(category_effects.getCollection());
                                arrayList.addAll(category_effects.getCategory_effects());
                                C2314561Fc3.LIZIZ(this.LJIILLIIL, arrayList, data.getUrl_prefix());
                                C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                                String str2 = this.LJIILLIIL.LJIIIZ;
                                String str3 = this.LJIIZILJ;
                                List<Effect> category_effects2 = category_effects.getCategory_effects();
                                c2314821FcT.getClass();
                                C2314821FcT.LIZLLL(str2, str3, category_effects2);
                                C2314821FcT.LIZLLL(this.LJIILLIIL.LJIIIZ, this.LJIIZILJ, category_effects.getCollection());
                                C2314821FcT.LIZLLL(this.LJIILLIIL.LJIIIZ, this.LJIIZILJ, category_effects.getBind_effects());
                                if (this.LJIILLIIL.LJIJJ == 2) {
                                    C2314821FcT.LJIIIIZZ(data.getUrl_prefix(), category_effects.getCategory_effects());
                                    C2314821FcT.LJIIIIZZ(data.getUrl_prefix(), category_effects.getCollection());
                                    C2314821FcT.LJIIIIZZ(data.getUrl_prefix(), category_effects.getBind_effects());
                                    PanelInfoModel.Extra extra = data.getExtra();
                                    if (extra != null && (rec_id = extra.getRec_id()) != null) {
                                        C2314821FcT.LJFF(rec_id, category_effects.getCategory_effects());
                                        C2314821FcT.LJFF(rec_id, category_effects.getCollection());
                                        C2314821FcT.LJFF(rec_id, category_effects.getBind_effects());
                                    }
                                }
                            }
                            String strLJFF = C2317171FgG.LJFF(this.LJIJJLI, this.LJIJJ, this.LJIILLIIL.LJFF, this.LJIIZILJ, this.LJIJI, this.LJIJ);
                            try {
                                IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                                if (iJsonConverter != null && (strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(result)) != null) {
                                    C2317631Fh0<Long> c2317631Fh0 = this.LJJI;
                                    InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII);
                                    if (interfaceC2315181Fd3 == null) {
                                        jSave = 0;
                                    } else {
                                        jSave = interfaceC2315181Fd3.save(strLJFF, strConvertObjToJson);
                                    }
                                    C2317341FgX.LIZIZ(c2317631Fh0, Long.valueOf(jSave / 1024));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchPanelInfoCheckedTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                String strStringPlus = Intrinsics.stringPlus("Exception: ", e);
                                c2318031Fhe.getClass();
                                C2318031Fhe.LIZIZ("NewFetchPanelInfoTask", strStringPlus, null);
                            }
                            super.LJIIZILJ(j, j2, j3, result);
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                        if (interfaceC965670b7y != null) {
                            C2314631FcA.LIZIZ(interfaceC965670b7y, true, "panel_checked", effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j)), TuplesKt.to("network_time", Long.valueOf(j2 - j)), TuplesKt.to("json_time", Long.valueOf(j3 - j2)), TuplesKt.to("io_time", Long.valueOf(jCurrentTimeMillis - j3)), TuplesKt.to("size", this.LJJI.LIZ)), "");
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL, effectConfig.LJJJJZI);
                        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                        Intrinsics.checkNotNullParameter(panel, "panel");
                        Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                        this.LJIILLIIL = effectConfig;
                        this.LJIIZILJ = panel;
                        this.LJIJ = z;
                        this.LJIJI = str;
                        this.LJIJJ = i;
                        this.LJIJJLI = i2;
                        this.LJIL = mapLIZ;
                        this.LJJI = new C2317631Fh0<>(0L);
                    }
                };
            }
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZ(fetchPanelInfoCheckedCacheTask);
            }
        }
    }

    public final void fetchPanelInfoPagingChecked(String str, String str2, int i, int i2, int i3, String str3, boolean z, Map<String, String> map, IFetchPanelInfoListener iFetchPanelInfoListener) {
        Map<String, String> mapLIZ;
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform != null) {
            Intrinsics.checkNotNull(effectPlatform);
            Intrinsics.checkNotNull(str);
            if (map == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C613702Ku.LIZ(map);
            }
            EffectPlatform effectPlatform2 = this.effectPlatform;
            Intrinsics.checkNotNull(effectPlatform2);
            effectPlatform.LJIIJJI(str, str2, i, i2, i3, str3, z, mapLIZ, ListenerAdaptExtKt.toKNListener(iFetchPanelInfoListener, effectPlatform2.LIZ.LJJIIZ));
        }
    }

    public final void addCustomizedEffect(long j, String effectId, String effectSourceId, int i, String effectFile, String fileMd5, int i2, String str, String str2, Map<String, ? extends Object> extraParams, IEffectPlatformBaseListener<AddCustomizedEffectResponse> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectSourceId, "effectSourceId");
        Intrinsics.checkNotNullParameter(effectFile, "effectFile");
        Intrinsics.checkNotNullParameter(fileMd5, "fileMd5");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        EffectPlatform effectPlatform = this.effectPlatform;
        if (effectPlatform == null) {
            return;
        }
        Intrinsics.checkNotNull(effectPlatform);
        effectPlatform.LIZ(j, effectId, effectSourceId, i, effectFile, fileMd5, i2, str, str2, extraParams, iEffectPlatformBaseListener);
    }
}
