package com.ss.android.ugc.aweme.servicimpl;

import X.C0GC4;
import X.C0GU1;
import X.C1339120kqJ;
import X.C1385330m2q;
import X.C1DWT;
import X.C1G59;
import X.C2259771DQe;
import X.C413780G4f;
import X.InterfaceC20148213ll;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CkBeautyDataGlobalFetcherDelegate;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseResponseListener;
import com.ss.android.ugc.aweme.sticker.download.RecordResourceDownloader;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchHotEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.FetchHotEffectResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.tools.utils.FileUtils;
import dmt.av.video.task.ModelFetcherTask;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes44.dex */
public final class EffectFetchServiceImpl implements IEffectFetchService {
    public static final Lazy<EffectFetchServiceImpl> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(579));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(440));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(502));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 505));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(464));
    public EffectListResponse LJ;

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final EffectListResponse getChildrenEffectListResponse() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void clearListener() {
        LIZ().removeListener();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void preFetchBeauty() {
        CkBeautyDataGlobalFetcherDelegate ckBeautyDataGlobalFetcherDelegate = CkBeautyDataGlobalFetcherDelegate.LIZ;
        CkBeautyDataGlobalFetcherDelegate.LIZJ();
    }

    public final EffectManager LIZ() {
        return (EffectManager) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void setChildrenEffectListResponse(EffectListResponse effectListResponse) {
        this.LJ = effectListResponse;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void pausePreloadEffects(String businessKey) {
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        LIZ().pausePreload(businessKey);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchEffectModelTask(final ReuseMobParamModel reuseMobParamModel) {
        Intrinsics.checkNotNullParameter(reuseMobParamModel, "reuseMobParamModel");
        ModelFetcherTask modelFetcherTask = new ModelFetcherTask();
        modelFetcherTask.b = new ReuseResponseListener() { // from class: X.0RMC
            @Override // com.ss.android.ugc.aweme.shortvideo.model.ReuseResponseListener
            public final void onFail() {
                reuseMobParamModel.setFetchAlgorithmDuration(-1L);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.model.ReuseResponseListener
            public final void onSuccess() {
                reuseMobParamModel.setFetchAlgorithmDuration(System.currentTimeMillis() - reuseMobParamModel.getStartPreloadTime());
            }
        };
        modelFetcherTask.run();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final Music getMusic(String str) {
        RecordResourceDownloader recordResourceDownloader = (RecordResourceDownloader) this.LIZJ.getValue();
        if (str != null) {
            return (Music) ((ConcurrentHashMap) recordResourceDownloader.LIZJ.getValue()).get(str);
        }
        recordResourceDownloader.getClass();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final Effect getEffect(String str) {
        Effect effect;
        RecordResourceDownloader recordResourceDownloader = (RecordResourceDownloader) this.LIZJ.getValue();
        String name = null;
        if (str != null) {
            effect = (Effect) ((ConcurrentHashMap) recordResourceDownloader.LIZIZ.getValue()).get(str);
        } else {
            recordResourceDownloader.getClass();
            effect = null;
        }
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEffect=");
        if (effect != null) {
            name = effect.getName();
        }
        sb.append(name);
        C1G59.LJIILJJIL(c1dwt, "xmq#", StringBuilderCache.release(sb));
        return effect;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void preDownloadEffect(final String str) {
        final RecordResourceDownloader recordResourceDownloader = (RecordResourceDownloader) this.LIZJ.getValue();
        if (str == null) {
            recordResourceDownloader.getClass();
            return;
        }
        Effect effect = (Effect) ((ConcurrentHashMap) recordResourceDownloader.LIZIZ.getValue()).get(str);
        if (effect != null) {
            C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "RRDownloader", "xmq# effect is Fetched, direct download");
            recordResourceDownloader.LIZ(effect);
            return;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xmq# pre start fetchEffect=");
        sb.append(str);
        C1G59.LJIILJJIL(c1339120kqJ, "RRDownloader", StringBuilderCache.release(sb));
        recordResourceDownloader.LIZ.fetchEffectList2(CollectionsKt__CollectionsJVMKt.listOf(str), null, new IFetchEffectListByIdsListener() { // from class: X.0Ji2
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("xmq# fetchEffect onFail, e=");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                sb2.append(msg);
                StringBuilderCache.release(sb2);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) {
                Integer numValueOf;
                List<Effect> data;
                Effect effect2;
                List<Effect> data2;
                EffectListResponse effectListResponse2 = effectListResponse;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("xmq# fetchEffectById onSuccess, size=");
                if (effectListResponse2 != null && (data2 = effectListResponse2.getData()) != null) {
                    numValueOf = Integer.valueOf(data2.size());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                StringBuilderCache.release(sb2);
                if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null && (effect2 = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) data)) != null) {
                    RecordResourceDownloader recordResourceDownloader2 = recordResourceDownloader;
                    RecordResourceDownloader.LIZIZ((ConcurrentHashMap) recordResourceDownloader2.LIZIZ.getValue(), str, effect2);
                    recordResourceDownloader2.LIZ(effect2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void preDownloadMusic(final Music music) {
        String path;
        final RecordResourceDownloader recordResourceDownloader = (RecordResourceDownloader) this.LIZJ.getValue();
        if (music == null) {
            recordResourceDownloader.getClass();
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) recordResourceDownloader.LIZJ.getValue();
        String mid = music.getMid();
        if (mid == null) {
            mid = "";
        }
        Music music2 = (Music) concurrentHashMap.get(mid);
        if (music2 != null) {
            path = music2.getPath();
        } else {
            path = null;
        }
        if (FileUtils.LIZJ(path)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xmq# pre start intercept due to isReady=true, music=");
            sb.append(music.getMusicName());
            C1G59.LJIILJJIL(c1339120kqJ, "RRDownloader", StringBuilderCache.release(sb));
            return;
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("xmq# pre start download music=");
        sb2.append(music.getMusicName());
        C1G59.LJIILJJIL(c1339120kqJ2, "RRDownloader", StringBuilderCache.release(sb2));
        IMusicServiceV2 iMusicServiceV2 = (IMusicServiceV2) recordResourceDownloader.LIZLLL.getValue();
        if (iMusicServiceV2 == null) {
            return;
        }
        MusicBuzModel.Companion.getClass();
        iMusicServiceV2.LJJII(C2259771DQe.LIZ(music), false, new InterfaceC20148213ll() { // from class: X.1DSL
            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
            }

            @Override // X.InterfaceC20148213ll
            public final void onStart() {
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("xmq# download onFailed music=");
                sb3.append(music.getMusicName());
                sb3.append(", error=");
                sb3.append(error.getErrorMsg());
                C1G59.LJIILJJIL(c1339120kqJ3, "RRDownloader", StringBuilderCache.release(sb3));
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                music.setPath(musicFile);
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) recordResourceDownloader.LIZJ.getValue();
                String mid2 = music.getMid();
                if (mid2 == null) {
                    mid2 = "";
                }
                RecordResourceDownloader.LIZIZ(concurrentHashMap2, mid2, music);
                C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("xmq# pre start onSuccess music=");
                sb3.append(music.getMusicName());
                C1G59.LJIILJJIL(c1339120kqJ3, "RRDownloader", StringBuilderCache.release(sb3));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void downloadEffect(List<? extends Effect> effect, IFetchEffectListListener listener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ().downloadEffectList(effect, listener, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchAndDownloadEffectById(String effectId, IEffectDownloadProgressListener listener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ().fetchEffect(effectId, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchEffect(Effect effect, IFetchEffectListener listener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ().fetchEffect(effect, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchEffectById(List<String> effectId, IFetchEffectListByIdsListener listener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ().fetchEffectList2(effectId, null, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchHotEffect(Context context, final IEffectFetchService.FetchHotEffectListener fetchHotEffectListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ().fetchHotEffect(20, 0, null, false, new IFetchHotEffectListener() { // from class: X.1DWS
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchHotEffectListener
            public final void onFailed(ExceptionResult exceptionResult) {
                IEffectFetchService.FetchHotEffectListener fetchHotEffectListener2 = fetchHotEffectListener;
                if (fetchHotEffectListener2 != null) {
                    fetchHotEffectListener2.onFailed();
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(FetchHotEffectResponse fetchHotEffectResponse) {
                FetchHotEffectResponse fetchHotEffectResponse2 = fetchHotEffectResponse;
                IEffectFetchService.FetchHotEffectListener fetchHotEffectListener2 = fetchHotEffectListener;
                if (fetchHotEffectListener2 != null) {
                    fetchHotEffectListener2.onSuccess(fetchHotEffectResponse2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void preDownloadEffectUGC(String str, String str2) {
        EffectUGCDownloader effectUGCDownloader = (EffectUGCDownloader) this.LIZLLL.getValue();
        effectUGCDownloader.getClass();
        if (str != null && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            EffectUGCDownloader.LIZ(effectUGCDownloader, str2, str, CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GC4(CoroutineExceptionHandler.Key))), true, null, null, 48);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void preloadSticker(int i, String businessKey, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        LIZ().preloadResource(i, businessKey, map);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchAndDownloadEffects(List<String> effectIds, boolean z, IFetchEffectListListener listener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ().fetchEffectList(effectIds, z, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void downloadMvEffect(Context context, Effect effect, IEffectDownloadProgressListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1385330m2q c1385330m2q = (C1385330m2q) this.LIZIZ.getValue();
        c1385330m2q.getClass();
        c1385330m2q.LIZ(context).LJJJLZIJ(effect, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchMvById(Context context, String effectId, IFetchEffectListByIdsListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1385330m2q c1385330m2q = (C1385330m2q) this.LIZIZ.getValue();
        c1385330m2q.getClass();
        c1385330m2q.LIZ(context).LIZ(CollectionsKt__CollectionsJVMKt.listOf(effectId), null, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void checkCategoryIsUpdate(String panel, String category, Map<String, String> map, ICheckChannelListener iCheckChannelListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        LIZ().checkCategoryIsUpdate(panel, category, map, iCheckChannelListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchAndDownloadProfileEffect(Context context, String panel, final String leftCategory, final String rightCategory, final Function2<? super Effect, ? super Effect, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(leftCategory, "leftCategory");
        Intrinsics.checkNotNullParameter(rightCategory, "rightCategory");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(context, true, null);
        C413780G4f.LJFF(new IFetchEffectChannelListener() { // from class: X.0G1V
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                callback.invoke(null, null);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<EffectCategoryResponse> categoryResponseList;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                ArrayList arrayList = new ArrayList();
                Effect effect = null;
                if (effectChannelResponse2 != null && (categoryResponseList = effectChannelResponse2.getCategoryResponseList()) != null) {
                    String str = leftCategory;
                    String str2 = rightCategory;
                    Effect effect2 = null;
                    for (EffectCategoryResponse effectCategoryResponse : categoryResponseList) {
                        if (Intrinsics.areEqual(effectCategoryResponse.getKey(), str)) {
                            effect = effectCategoryResponse.getTotalEffects().get(Random.Default.nextInt(effectCategoryResponse.getTotalEffects().size()));
                        }
                        if (Intrinsics.areEqual(effectCategoryResponse.getKey(), str2)) {
                            effect2 = effectCategoryResponse.getTotalEffects().get(Random.Default.nextInt(effectCategoryResponse.getTotalEffects().size()));
                        }
                    }
                    if (effect != null) {
                        arrayList.add(effect);
                    }
                    if (effect2 != null) {
                        arrayList.add(effect2);
                    }
                }
                C0GU1 c0gu1 = c0gu1LIZIZ;
                final Function2<Effect, Effect, Unit> function2 = callback;
                c0gu1.LJJIIZI(arrayList, new IFetchEffectListListener() { // from class: X.0G1S
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        function2.invoke(null, null);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(List<Effect> list) {
                        List<Effect> response = list;
                        Intrinsics.checkNotNullParameter(response, "response");
                        int size = response.size();
                        if (size != 0) {
                            if (size != 1) {
                                if (size == 2) {
                                    function2.invoke(response.get(0), response.get(1));
                                    return;
                                }
                                return;
                            }
                            function2.invoke(response.get(0), null);
                            return;
                        }
                        function2.invoke(null, null);
                    }
                });
            }
        }, c0gu1LIZIZ, panel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchCategoryEffectFromCache(String panel, String str, int i, int i2, int i3, String str2, IFetchCategoryEffectListener listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ().fetchCategoryEffectFromCache(panel, str, i, i2, i3, str2, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchCategoryEffect(String panel, String str, int i, int i2, int i3, String str2, Map<String, String> map, IFetchCategoryEffectListener listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ().fetchCategoryEffect(panel, str, i, i2, i3, str2, map, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchCategoryPagingEffect(String str, String str2, int i, int i2, int i3, String str3, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        LIZ().fetchCategoryPagingEffect(str, str2, i, i2, i3, str3, map, iFetchCategoryEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public final void fetchCategoryPagingEffectFromCache(String str, String str2, int i, int i2, int i3, String str3, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        LIZ().fetchCategoryPagingEffectFromCache(str, str2, i, i2, i3, str3, map, iFetchCategoryEffectListener);
    }
}
