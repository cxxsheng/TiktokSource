package com.ss.android.ugc.aweme.music;

import X.C1234190i74;
import X.C1295070jhG;
import X.C1295270jha;
import X.C1340340ksH;
import X.C1DNM;
import X.C1DQ2;
import X.C1DQL;
import X.C1DQU;
import X.C1DR5;
import X.C1DRO;
import X.C1DRT;
import X.C2259781DQf;
import X.C2259981DQz;
import X.InterfaceC20148213ll;
import X.InterfaceC2199901Awb;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.choosemusic.ChooseMusicServiceImpl;
import com.ss.android.ugc.aweme.music.ab.MusicPlayerRefactor;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager;
import com.ss.android.ugc.aweme.music.api.MusicApi;
import com.ss.android.ugc.aweme.music.core.player.AsyncTTMusicPlayer;
import com.ss.android.ugc.aweme.music.core.player.UniMusicPlayerBizScene;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.ChooseMusicService;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.musicprovider.download.MusicBeatFileDownloadTask;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicServiceV2Impl implements IMusicServiceV2 {
    public static volatile MusicServiceV2Impl LIZIZ;
    public C1DRO LIZ;

    public static MusicServiceV2Impl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (MusicServiceV2Impl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MusicServiceV2Impl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final void LJJ() {
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final ICollectMusicManager LJIILL() {
        return C1234190i74.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final IRecentMusicManager LJIJJ() {
        return C1234190i74.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final C1DR5 LJIJJLI() {
        return C1234190i74.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final IAIChooseMusicManager LJJIII() {
        return C1234190i74.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final void LJII() {
        C1234190i74.LIZ.LJ().LJII();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final InterfaceC2199901Awb LJIILJJIL() {
        IAIChooseMusicManager iAIChooseMusicManagerLIZJ = C1234190i74.LIZ.LIZJ();
        Intrinsics.checkNotNull(iAIChooseMusicManagerLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.service.IUploadExtractFrameService");
        return (InterfaceC2199901Awb) iAIChooseMusicManagerLIZJ;
    }

    public static IMusicServiceV2 LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicServiceV2.class, false);
        if (serviceFromMap != null) {
            return (IMusicServiceV2) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final void LJFF() {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.Guide);
        if (c1dnmLIZLLL != null) {
            c1dnmLIZLLL.get("show_coupon_guide_dialog", false);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final String LJIIJJI() {
        String str;
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.ChooseMusic);
        if (c1dnmLIZLLL == null || (str = c1dnmLIZLLL.get()) == null) {
            return "null";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final ChooseMusicService LJJIFFI() {
        ChooseMusicService chooseMusicServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ChooseMusicService.class, false);
        if (serviceFromMap != null) {
            chooseMusicServiceLJ = (ChooseMusicService) serviceFromMap;
        } else {
            chooseMusicServiceLJ = ChooseMusicServiceImpl.LJ();
        }
        Intrinsics.checkNotNullExpressionValue(chooseMusicServiceLJ, "getService(...)");
        return chooseMusicServiceLJ;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final C1DQL LJIL(C1DQU c1dqu) {
        return new C1DQL(c1dqu);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final void LJIILIIL(String str) {
        C1DRO c1dro;
        if (str != null && (c1dro = this.LIZ) != null) {
            c1dro.LIZ(str);
        }
        this.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final Observable queryMusicById(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        return LJIJ(0, 0, musicId);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final C1DQ2 LJIIIIZZ(String str) {
        if (MusicPlayerRefactor.LIZ(str)) {
            if (str == null) {
                str = "";
            }
            return new UniMusicPlayerBizScene(str);
        }
        return new AsyncTTMusicPlayer(str);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final DoubleBallLoadingDialog LJIJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DoubleBallLoadingDialog.Companion.getClass();
        DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(context);
        C1340340ksH.LIZ(context, doubleBallLoadingDialog);
        return doubleBallLoadingDialog;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final void LJIIL(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            try {
                String string = C1295070jhG.LIZ.getString("ai_music_setting", "");
                if (!TextUtils.isEmpty(string)) {
                    C1295270jha.LJ = (C1295270jha) new Gson().fromJson(string, C1295270jha.class);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.per2.aim1", "inaimuset1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C1234190i74.LIZ.LIZJ().LJI();
            return;
        }
        try {
            C1295270jha.LJ = (C1295270jha) new Gson().fromJson(str, C1295270jha.class);
            SharedPreferences.Editor editorEdit = C1295070jhG.LIZ.edit();
            editorEdit.putString("ai_music_setting", str);
            editorEdit.apply();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.per2.aim1", "inaimuset1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        C1234190i74.LIZ.LIZJ().LJI();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final String LJJI(long j) {
        String str;
        if (j <= 0) {
            return "";
        }
        long j2 = j / 1000;
        long j3 = 60;
        long j4 = j2 % j3;
        long j5 = j2 / j3;
        long j6 = j5 / j3;
        long j7 = j5 % j3;
        if (0 == j6) {
            str = String.format(Locale.CHINA, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7), Long.valueOf(j4)}, 2));
        } else {
            str = String.format(Locale.CHINA, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6), Long.valueOf(j7), Long.valueOf(j4)}, 3));
        }
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final String LIZ(UrlModel urlModel, String str) {
        MusicProviderConfig.LIZ.getClass();
        return MusicProviderConfig.LIZJ(urlModel, str);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final Observable LJIJ(final int i, final int i2, final String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.1B0N
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<MusicBuzModel> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    Music music = MusicApi.LIZIZ(i, i2, musicId).getMusic();
                    if (music != null) {
                        MusicBuzModel.Companion.getClass();
                        it.onNext(C2259771DQe.LIZ(music));
                    } else {
                        it.tryOnError(new Throwable("music is null"));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.MusicServiceV2Impl$queryMusicById$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    it.tryOnError(e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final void LJJII(MusicBuzModel musicModel, boolean z, InterfaceC20148213ll listener) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DRO c1dro = new C1DRO(false, true, z, null, 8);
        this.LIZ = c1dro;
        c1dro.LIZIZ(musicModel, false, listener);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final void LJIILLIIL(String musicId, UrlModel url, C2259981DQz listener) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        boolean z = false;
        C1DRO c1dro = new C1DRO(z, z, z, null, 8);
        MusicProviderConfig.getInstance().getClass();
        MusicBeatFileDownloadTask musicBeatFileDownloadTask = new MusicBeatFileDownloadTask(url, MusicProviderConfig.LIZJ(url, musicId), musicId, new CountDownLatch(0));
        C1DRT pool = c1dro.LJFF;
        Intrinsics.checkNotNullParameter(pool, "pool");
        musicBeatFileDownloadTask.LJII = pool;
        musicBeatFileDownloadTask.LJI = listener;
        musicBeatFileDownloadTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public Observable<Pair<MusicBuzModel, String>> fetchMusicDetailWithDownload(final String musicId, int i, final boolean z, final Dialog dialog) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Observable<Pair<MusicBuzModel, String>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.1B0O
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Pair<MusicBuzModel, String>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    boolean z2 = false;
                    Music music = MusicApi.LIZIZ(0, 0, musicId).getMusic();
                    if (music != null) {
                        boolean z3 = z;
                        final Dialog dialog2 = dialog;
                        MusicBuzModel.Companion.getClass();
                        final MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(music);
                        if (!new C1DRO(z3, z2, z2, null, 14).LIZIZ(musicBuzModelLIZ, false, new InterfaceC20148213ll() { // from class: X.0LAa
                            @Override // X.InterfaceC20148213ll
                            public final void onProgress(int i2) {
                            }

                            @Override // X.InterfaceC20148213ll
                            public final void onStart() {
                                Dialog dialog3 = dialog2;
                                if (dialog3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog3);
                                }
                            }

                            @Override // X.InterfaceC20148213ll
                            public final void onCancel() {
                                Dialog dialog3 = dialog2;
                                if (dialog3 != null) {
                                    dialog3.dismiss();
                                }
                                emitter.tryOnError(new Throwable("onCancel"));
                            }

                            @Override // X.InterfaceC20148213ll
                            public final void LIZIZ(DownloadException error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                Dialog dialog3 = dialog2;
                                if (dialog3 != null) {
                                    dialog3.dismiss();
                                }
                                emitter.tryOnError(error);
                            }

                            @Override // X.InterfaceC20148213ll
                            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                                Dialog dialog3 = dialog2;
                                if (dialog3 != null) {
                                    dialog3.dismiss();
                                }
                                emitter.onNext(new Pair<>(musicBuzModelLIZ, musicFile));
                            }
                        })) {
                            emitter.onNext(new Pair<>(musicBuzModelLIZ, ""));
                            return;
                        }
                        return;
                    }
                    emitter.tryOnError(new Throwable("music is null"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.MusicServiceV2Impl$fetchMusicDetailWithDownload$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    emitter.tryOnError(e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final CollectedMusicList LJJIIJZLJL(int i, int i2, String str, String str2) throws ExecutionException, InterruptedException {
        CollectedMusicList collectedMusicList;
        if (IMusicExternalServiceKt.LIZ().LJII() != null && IMusicExternalServiceKt.LIZ().LJII().LIZ()) {
            collectedMusicList = MusicApi.LIZ().fetchUserCollectedMusicList(i, i2, "commerce", str, str2, 1).get();
        } else {
            collectedMusicList = MusicApi.LIZ().fetchUserCollectedMusicList(i, i2, "", str, str2, 1).get();
        }
        Intrinsics.checkNotNullExpressionValue(collectedMusicList, "fetchUserCollectedMusicList(...)");
        return collectedMusicList;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final Observable<C2259781DQf> LJIIZILJ(int i, int i2, boolean z, HashMap<String, String> map, Integer num) {
        return LIZIZ(i, i2, 0, num, map, z);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicServiceV2
    public final Observable LIZIZ(int i, int i2, int i3, Integer num, HashMap map, boolean z) {
        return C1234190i74.LIZ.LIZJ().LIZIZ(i, i2, i3, num, map, z);
    }
}
