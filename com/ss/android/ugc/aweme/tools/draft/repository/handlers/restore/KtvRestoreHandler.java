package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GU1;
import X.C1AOH;
import X.C2259961DQx;
import X.C2317371Fga;
import X.C426490GhA;
import X.C429090GlM;
import X.C752470TWw;
import X.InterfaceC2260221DRx;
import X.InterfaceC426510GhC;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.ktv.FontExtra;
import com.ss.android.ugc.aweme.ktv.KtvAudioParam;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.ktv.ReverberationData;
import com.ss.android.ugc.aweme.ktv.SimpleEffect;
import com.ss.android.ugc.aweme.music.model.KtvMusic;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.KtvRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.KtvRestoreHandler$Companion$monitorResDownloadFailed$1;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS18S0000100_13;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class KtvRestoreHandler implements InterfaceC426510GhC {
    public static long LIZJ;
    public static final /* synthetic */ int LIZLLL = 0;
    public Disposable LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(669));

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
        LJ();
    }

    public final C0GU1 LJIIIZ() {
        return (C0GU1) this.LIZIZ.getValue();
    }

    public final void LJ() {
        Disposable disposable;
        Disposable disposable2 = this.LIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static boolean LJIIJ(UrlModel urlModel) {
        if (urlModel != null && !TextUtils.isEmpty(urlModel.getUri()) && !CollectionUtils.isEmpty(urlModel.getUrlList())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        String path;
        String path2;
        String path3;
        String path4;
        String path5;
        Intrinsics.checkNotNullParameter(params, "params");
        KtvRecordParam ktvRecordParamLJJLIIIJLJLI = params.LIZ.LJJLIIIJLJLI();
        if (ktvRecordParamLJJLIIIJLJLI == null) {
            return C429090GlM.LJI;
        }
        String id = ktvRecordParamLJJLIIIJLJLI.getId();
        if (id != null && id.length() != 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ktvRecordParamLJJLIIIJLJLI.getOriginTrackPath());
            arrayList.add(ktvRecordParamLJJLIIIJLJLI.getSubTrackPath());
            arrayList.add(ktvRecordParamLJJLIIIJLJLI.getLyricPath());
            String path6 = null;
            if (ktvRecordParamLJJLIIIJLJLI.getLyricEffect() != null) {
                SimpleEffect lyricEffect = ktvRecordParamLJJLIIIJLJLI.getLyricEffect();
                if (lyricEffect != null) {
                    path5 = lyricEffect.getPath();
                } else {
                    path5 = null;
                }
                arrayList.add(path5);
            }
            if (ktvRecordParamLJJLIIIJLJLI.getFontEffect() != null) {
                SimpleEffect fontEffect = ktvRecordParamLJJLIIIJLJLI.getFontEffect();
                if (fontEffect != null) {
                    path4 = fontEffect.getPath();
                } else {
                    path4 = null;
                }
                arrayList.add(path4);
            }
            if (ktvRecordParamLJJLIIIJLJLI.getAuthorEffect() != null) {
                SimpleEffect authorEffect = ktvRecordParamLJJLIIIJLJLI.getAuthorEffect();
                if (authorEffect != null) {
                    path3 = authorEffect.getPath();
                } else {
                    path3 = null;
                }
                arrayList.add(path3);
            }
            if (ktvRecordParamLJJLIIIJLJLI.getReverberation() != null) {
                ReverberationData reverberation = ktvRecordParamLJJLIIIJLJLI.getReverberation();
                if (reverberation != null) {
                    path2 = reverberation.getPath();
                } else {
                    path2 = null;
                }
                arrayList.add(path2);
            }
            String tuningMidiPath = ktvRecordParamLJJLIIIJLJLI.getTuningMidiPath();
            if (tuningMidiPath != null && tuningMidiPath.length() > 0) {
                arrayList.add(ktvRecordParamLJJLIIIJLJLI.getTuningMidiPath());
            }
            if (ktvRecordParamLJJLIIIJLJLI.getTuningReverberation() != null) {
                ReverberationData tuningReverberation = ktvRecordParamLJJLIIIJLJLI.getTuningReverberation();
                if (tuningReverberation != null) {
                    path = tuningReverberation.getPath();
                } else {
                    path = null;
                }
                arrayList.add(path);
            }
            if (ktvRecordParamLJJLIIIJLJLI.getRecordMode() == 1 && ktvRecordParamLJJLIIIJLJLI.getMvMode() == 0) {
                SimpleEffect mvVideoResEffect = ktvRecordParamLJJLIIIJLJLI.getMvVideoResEffect();
                if (mvVideoResEffect != null) {
                    path6 = mvVideoResEffect.getPath();
                }
                arrayList.add(path6);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!FileHelper.LIZ((String) it.next())) {
                    return C429090GlM.LJII;
                }
            }
            return C429090GlM.LJI;
        }
        return C429090GlM.LJI;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) {
        final UrlModel playUrl;
        final UrlModel playUrl2;
        final UrlModel playUrl3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        final KtvRecordParam ktvRecordParamLJJLIIIJLJLI = params.LIZ.LJJLIIIJLJLI();
        if (ktvRecordParamLJJLIIIJLJLI == null) {
            return new C429090GlM(-900, "ktvModel is null", null, false, 5, null, 32);
        }
        final String id = ktvRecordParamLJJLIIIJLJLI.getId();
        final Context context = params.LIZJ.get();
        if (context == null) {
            return C752470TWw.LIZIZ(id, params.LIZJ);
        }
        KtvAudioParam originTrack = ktvRecordParamLJJLIIIJLJLI.getOriginTrack();
        if (originTrack != null) {
            playUrl = originTrack.getPlayUrl();
        } else {
            playUrl = null;
        }
        KtvAudioParam subTrack = ktvRecordParamLJJLIIIJLJLI.getSubTrack();
        if (subTrack != null) {
            playUrl2 = subTrack.getPlayUrl();
        } else {
            playUrl2 = null;
        }
        final UrlModel lyricUrl = ktvRecordParamLJJLIIIJLJLI.getLyricUrl();
        KtvAudioParam tuningAudioTrack = ktvRecordParamLJJLIIIJLJLI.getTuningAudioTrack();
        if (tuningAudioTrack != null) {
            playUrl3 = tuningAudioTrack.getPlayUrl();
        } else {
            playUrl3 = null;
        }
        LIZJ = System.currentTimeMillis();
        LJ();
        DraftMobUtils.LJIILIIL(params.LIZ, false, "Ktv", null);
        C429090GlM c429090GlM = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.KtvRestoreHandler$downloadResource$result$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v1, types: [X.0TWr] */
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C429090GlM> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                this.LIZ.LIZ = DraftRepositoryUtilsKt.LJ(progressCallback, 180L, 1.5d, new ALambdaS840S0100000_9(emitter, (SingleEmitter<C429090GlM>) 283));
                KtvRestoreHandler ktvRestoreHandler = this.LIZ;
                UrlModel urlModel = playUrl;
                ktvRestoreHandler.getClass();
                if (KtvRestoreHandler.LJIIJ(urlModel)) {
                    KtvRestoreHandler ktvRestoreHandler2 = this.LIZ;
                    UrlModel urlModel2 = playUrl2;
                    ktvRestoreHandler2.getClass();
                    if (KtvRestoreHandler.LJIIJ(urlModel2)) {
                        KtvRestoreHandler ktvRestoreHandler3 = this.LIZ;
                        UrlModel urlModel3 = lyricUrl;
                        ktvRestoreHandler3.getClass();
                        if (KtvRestoreHandler.LJIIJ(urlModel3)) {
                            C2259961DQx c2259961DQx = new C2259961DQx(ktvRecordParamLJJLIIIJLJLI.getId(), ktvRecordParamLJJLIIIJLJLI.getMusicId(), playUrl, playUrl2, lyricUrl, playUrl3, 128);
                            C1AOH c1aoh = C2317371Fga.LJII;
                            Context context2 = context;
                            final KtvRestoreHandler ktvRestoreHandler4 = this.LIZ;
                            final C426490GhA c426490GhA = params;
                            final KtvRecordParam ktvRecordParam = ktvRecordParamLJJLIIIJLJLI;
                            final String str = id;
                            c1aoh.LJIILJJIL(context2, c2259961DQx, new InterfaceC2260221DRx() { // from class: X.0TWr
                                @Override // X.InterfaceC2260221DRx
                                public final void LIZIZ(C752480TWx ktvDownloadParams, KtvMusic ktvMusic) {
                                    Intrinsics.checkNotNullParameter(ktvDownloadParams, "ktvDownloadParams");
                                    Intrinsics.checkNotNullParameter(ktvMusic, "ktvMusic");
                                }

                                @Override // X.InterfaceC2260221DRx
                                public final void LIZJ() {
                                }

                                @Override // X.InterfaceC2260221DRx
                                public final void onFailed() {
                                    CreativeMonitorExperiment.LJII("karaoke_draft_restore", new KtvRestoreHandler$Companion$monitorResDownloadFailed$1("download ktv music res failed", "music", System.currentTimeMillis() - KtvRestoreHandler.LIZJ));
                                    ktvRestoreHandler4.LJ();
                                    emitter.onSuccess(C423290Gc0.LIZIZ(-411, false));
                                }

                                @Override // X.InterfaceC2260221DRx
                                public final void LIZ(C752480TWx ktvDownloadParams) {
                                    Intrinsics.checkNotNullParameter(ktvDownloadParams, "ktvDownloadParams");
                                    KtvRecordParam ktvRecordParam2 = ktvRecordParam;
                                    String str2 = ktvDownloadParams.LIZJ;
                                    if (str2 != null) {
                                        ktvRecordParam2.setOriginTrackPath(str2);
                                    }
                                    String str3 = ktvDownloadParams.LIZLLL;
                                    if (str3 != null) {
                                        ktvRecordParam2.setSubTrackPath(str3);
                                    }
                                    String str4 = ktvDownloadParams.LJ;
                                    if (str4 != null) {
                                        ktvRecordParam2.setLyricPath(str4);
                                    }
                                    String str5 = ktvDownloadParams.LJFF;
                                    if (str5 != null) {
                                        ktvRecordParam2.setTuningMidiPath(str5);
                                    }
                                    final KtvRestoreHandler ktvRestoreHandler5 = ktvRestoreHandler4;
                                    final C426490GhA c426490GhA2 = c426490GhA;
                                    final KtvRecordParam ktvRecordParam3 = ktvRecordParam;
                                    final SingleEmitter<C429090GlM> singleEmitter = emitter;
                                    Intrinsics.checkNotNull(singleEmitter);
                                    final WeakReference<Context> weakReference = c426490GhA.LIZJ;
                                    final String str6 = str;
                                    ktvRestoreHandler5.getClass();
                                    if (ktvRecordParam3.getLyricEffect() != null) {
                                        SimpleEffect lyricEffect = ktvRecordParam3.getLyricEffect();
                                        if (lyricEffect != null) {
                                            ktvRestoreHandler5.LJIIIZ().LJIIJJI(lyricEffect.getId(), null, new IFetchEffectListener() { // from class: X.0TWt
                                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                                public final void onStart(Effect effect) {
                                                }

                                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                                public final void onSuccess(Effect effect) {
                                                    Effect effect2 = effect;
                                                    if (effect2 != null) {
                                                        ktvRecordParam3.setLyricEffect(new SimpleEffect(effect2.getEffectId(), effect2.getResourceId(), effect2.getName(), effect2.getUnzipPath(), false, null));
                                                    }
                                                    ktvRestoreHandler5.LJFF(c426490GhA2, ktvRecordParam3, singleEmitter, weakReference, str6);
                                                }

                                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                                public final void onFail(Effect effect, ExceptionResult e) {
                                                    Intrinsics.checkNotNullParameter(e, "e");
                                                    ktvRestoreHandler5.LJ();
                                                    singleEmitter.onSuccess(C752470TWw.LIZ(str6, "lyric style 1", weakReference));
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    ktvRestoreHandler5.LJFF(c426490GhA2, ktvRecordParam3, singleEmitter, weakReference, str6);
                                }
                            });
                            return;
                        }
                    }
                }
                this.LIZ.LJ();
                emitter.onSuccess(C752470TWw.LIZIZ(id, params.LIZJ));
            }
        }).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "Ktv", null);
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }

    public final void LJFF(final C426490GhA c426490GhA, final KtvRecordParam ktvRecordParam, final SingleEmitter<C429090GlM> singleEmitter, final WeakReference<Context> weakReference, final String str) {
        if (ktvRecordParam.getFontEffect() != null) {
            SimpleEffect fontEffect = ktvRecordParam.getFontEffect();
            if (fontEffect != null) {
                LJIIIZ().LJIIJJI(fontEffect.getId(), null, new IFetchEffectListener() { // from class: X.0TWs
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        Effect effect2 = effect;
                        if (effect2 != null) {
                            ktvRecordParam.setFontEffect(new SimpleEffect(effect2.getEffectId(), effect2.getResourceId(), effect2.getName(), effect2.getUnzipPath(), false, null));
                        }
                        this.LJIIIIZZ(c426490GhA, ktvRecordParam, singleEmitter, weakReference, str);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.LJ();
                        singleEmitter.onSuccess(C752470TWw.LIZ(str, "font 1", weakReference));
                    }
                });
                return;
            }
            return;
        }
        LJIIIIZZ(c426490GhA, ktvRecordParam, singleEmitter, weakReference, str);
    }

    public final void LJIIIIZZ(final C426490GhA c426490GhA, final KtvRecordParam ktvRecordParam, final SingleEmitter<C429090GlM> singleEmitter, final WeakReference<Context> weakReference, final String str) {
        if (ktvRecordParam.getAuthorEffect() != null) {
            SimpleEffect authorEffect = ktvRecordParam.getAuthorEffect();
            if (authorEffect != null) {
                LJIIIZ().LJIIJJI(authorEffect.getId(), null, new IFetchEffectListener() { // from class: X.0TWq
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        boolean zIsItalic;
                        Effect effect2 = effect;
                        if (effect2 != null) {
                            KtvRecordParam ktvRecordParam2 = ktvRecordParam;
                            Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
                            String extra = effect2.getExtra();
                            if (extra == null) {
                                extra = "";
                            }
                            FontExtra fontExtra = (FontExtra) GsonProtectorUtils.fromJson(gson, extra, FontExtra.class);
                            SimpleEffect fontEffect = ktvRecordParam2.getFontEffect();
                            if (fontEffect != null) {
                                if (fontExtra != null) {
                                    zIsItalic = fontExtra.isItalic();
                                } else {
                                    zIsItalic = false;
                                }
                                fontEffect.setItalic(zIsItalic);
                            }
                            ktvRecordParam2.setAuthorEffect(new SimpleEffect(effect2.getEffectId(), effect2.getResourceId(), effect2.getName(), effect2.getUnzipPath(), false, null));
                        }
                        this.LJII(c426490GhA, ktvRecordParam, singleEmitter, weakReference, str);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.LJ();
                        singleEmitter.onSuccess(C752470TWw.LIZ(str, "title 1", weakReference));
                    }
                });
                return;
            }
            return;
        }
        LJII(c426490GhA, ktvRecordParam, singleEmitter, weakReference, str);
    }

    public final void LJI(final C426490GhA c426490GhA, final KtvRecordParam ktvRecordParam, final SingleEmitter<C429090GlM> singleEmitter, final WeakReference<Context> weakReference, final String str) {
        if (ktvRecordParam.getRecordMode() == 1 && ktvRecordParam.getMvMode() == 0) {
            SimpleEffect mvVideoResEffect = ktvRecordParam.getMvVideoResEffect();
            if (mvVideoResEffect != null) {
                LJIIIZ().LJIIJJI(mvVideoResEffect.getId(), null, new IFetchEffectListener() { // from class: X.0TWp
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        int i;
                        Effect effect2 = effect;
                        if (effect2 != null) {
                            KtvRecordParam ktvRecordParam2 = ktvRecordParam;
                            ktvRecordParam2.setMvVideoResEffect(new SimpleEffect(effect2.getEffectId(), effect2.getResourceId(), effect2.getName(), effect2.getUnzipPath(), false, null));
                            ktvRecordParam2.getMvFilePaths().clear();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(effect2.getUnzipPath());
                            sb.append("/video.mp4");
                            String strRelease = StringBuilderCache.release(sb);
                            ktvRecordParam2.getMvFilePaths().add(strRelease);
                            ktvRecordParam2.setMvFileTypes(CollectionsKt__CollectionsKt.arrayListOf(UGCMonitor.TYPE_VIDEO));
                            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(strRelease);
                            ktvRecordParam2.getMvFileDurations().clear();
                            ArrayList<Integer> mvFileDurations = ktvRecordParam2.getMvFileDurations();
                            if (videoFileInfo != null) {
                                i = videoFileInfo.duration;
                            } else {
                                i = 0;
                            }
                            mvFileDurations.add(Integer.valueOf(i));
                        }
                        MvCreateVideoData mvCreateVideoDataLJLI = c426490GhA.LIZ.LJLI();
                        if (mvCreateVideoDataLJLI != null) {
                            KtvRecordParam ktvRecordParam3 = ktvRecordParam;
                            if (ktvRecordParam3.getMvMode() == 0) {
                                mvCreateVideoDataLJLI.mvResUnzipPath = ktvRecordParam3.getMvVideoEffectPath();
                                mvCreateVideoDataLJLI.srcSelectMediaListTypes = ktvRecordParam3.getMvFileTypes();
                                mvCreateVideoDataLJLI.selectMediaList = ktvRecordParam3.getMvFilePaths();
                                mvCreateVideoDataLJLI.srcSelectMediaList = ktvRecordParam3.getMvFilePaths();
                                mvCreateVideoDataLJLI.mvDurations = ktvRecordParam3.getMvFileDurations();
                            } else {
                                mvCreateVideoDataLJLI.mvResUnzipPath = ktvRecordParam3.getMvImageEffectPath();
                            }
                        }
                        CreativeMonitorExperiment.LJII("karaoke_draft_restore", new ALambdaS18S0000100_13(System.currentTimeMillis() - KtvRestoreHandler.LIZJ, 2));
                        this.LJ();
                        singleEmitter.onSuccess(C429090GlM.LJI);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.LJ();
                        singleEmitter.onSuccess(C752470TWw.LIZ(str, "mv res 1", weakReference));
                    }
                });
                return;
            }
            return;
        }
        CreativeMonitorExperiment.LJII("karaoke_draft_restore", new ALambdaS18S0000100_13(System.currentTimeMillis() - LIZJ, 2));
        LJ();
        singleEmitter.onSuccess(C429090GlM.LJI);
    }

    public final void LJII(final C426490GhA c426490GhA, final KtvRecordParam ktvRecordParam, final SingleEmitter<C429090GlM> singleEmitter, final WeakReference<Context> weakReference, final String str) {
        ReverberationData reverberation;
        String resId;
        ReverberationData tuningReverberation;
        String resId2;
        ReverberationData tuningReverberation2;
        if (ktvRecordParam.getReverberation() != null && (reverberation = ktvRecordParam.getReverberation()) != null && (resId = reverberation.getResId()) != null && resId.length() > 0) {
            ReverberationData reverberation2 = ktvRecordParam.getReverberation();
            String str2 = "";
            if (reverberation2 != null) {
                C0GU1 c0gu1LJIIIZ = LJIIIZ();
                String id = reverberation2.getId();
                if (id == null) {
                    id = "";
                }
                c0gu1LJIIIZ.LJIIJJI(id, null, new IFetchEffectListener() { // from class: X.0TWv
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        Effect effect2 = effect;
                        if (effect2 != null) {
                            KtvRecordParam ktvRecordParam2 = ktvRecordParam;
                            ReverberationData reverberationData = new ReverberationData();
                            reverberationData.setId(effect2.getEffectId());
                            reverberationData.setResId(effect2.getResourceId());
                            reverberationData.setPath(effect2.getUnzipPath());
                            reverberationData.setIndex(-1);
                            ktvRecordParam2.setReverberation(reverberationData);
                        }
                        this.LJI(c426490GhA, ktvRecordParam, singleEmitter, weakReference, str);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.LJ();
                        singleEmitter.onSuccess(C752470TWw.LIZ(str, "reverberation 1", weakReference));
                    }
                });
            }
            if (ktvRecordParam.getTuningReverberation() != null && (tuningReverberation = ktvRecordParam.getTuningReverberation()) != null && (resId2 = tuningReverberation.getResId()) != null && resId2.length() > 0 && (tuningReverberation2 = ktvRecordParam.getTuningReverberation()) != null) {
                C0GU1 c0gu1LJIIIZ2 = LJIIIZ();
                String id2 = tuningReverberation2.getId();
                if (id2 != null) {
                    str2 = id2;
                }
                c0gu1LJIIIZ2.LJIIJJI(str2, null, new IFetchEffectListener() { // from class: X.0TWu
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        Effect effect2 = effect;
                        if (effect2 != null) {
                            KtvRecordParam ktvRecordParam2 = ktvRecordParam;
                            ReverberationData reverberationData = new ReverberationData();
                            reverberationData.setId(effect2.getEffectId());
                            reverberationData.setResId(effect2.getResourceId());
                            reverberationData.setPath(effect2.getUnzipPath());
                            reverberationData.setIndex(-1);
                            ktvRecordParam2.setTuningReverberation(reverberationData);
                        }
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.LJ();
                        singleEmitter.onSuccess(C752470TWw.LIZ(str, "reverberation 1", weakReference));
                    }
                });
                return;
            }
            return;
        }
        LJI(c426490GhA, ktvRecordParam, singleEmitter, weakReference, str);
    }
}
