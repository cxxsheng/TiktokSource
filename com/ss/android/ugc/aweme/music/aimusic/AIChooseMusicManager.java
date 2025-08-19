package com.ss.android.ugc.aweme.music.aimusic;

import X.AnonymousClass0199;
import X.C0SHE;
import X.C11HA;
import X.C1234190i74;
import X.C1295070jhG;
import X.C1295270jha;
import X.C1DRJ;
import X.C1DRK;
import X.C1DRM;
import X.C20306014Qt;
import X.C21074087h;
import X.C2259601DPn;
import X.C2259771DQe;
import X.C2259781DQf;
import X.C423120Gbj;
import X.C432510Gqs;
import X.C731250SfY;
import X.InterfaceC2199901Awb;
import X.InterfaceC497690JWy;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import Y.AOSubscribeS758S0100000_3;
import Y.AOSubscribeS782S0100000_46;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.network.model.PreviewStickerInfo;
import com.ss.android.ugc.aweme.music.network.model.UploadSettingConfig;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.model.MusicList;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS27S0300100_48;
import kotlin.jvm.internal.ALambdaS51S0200100_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS5S0210100_48;
import kotlin.jvm.internal.ALambdaS70S0210000_48;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class AIChooseMusicManager implements IAIChooseMusicManager, InterfaceC2199901Awb {
    public static final C1DRM LJIJI = new Object() { // from class: X.1DRM
    };
    public C2259781DQf LIZ;
    public C1DRJ LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJI;
    public final PublishSubject<C1DRJ> LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public final Lazy LJIILLIIL;
    public boolean LJIIZILJ;
    public final Object LJIJ;
    public long LJFF = -1;
    public final CompositeDisposable LJII = new CompositeDisposable();

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final void reset() {
        LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final C1DRK LJIILIIL() {
        return new C1DRK(this);
    }

    public static JSONObject LJIJ() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        C731250SfY c731250SfYLJIJJLI = LJIJJLI();
        if (c731250SfYLJIJJLI == null || (str = c731250SfYLJIJJLI.LIZIZ) == null) {
            str = "";
        }
        jSONObject.put("embedding_uri", str);
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C731250SfY LJIJJLI() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().getUploadFrameResult(new C0SHE(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 255));
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final boolean LJIIJ() {
        if (ABManager.getInstance().getBooleanValue(true, "tool_enable_edge_ai_preload_edit_page_music", 31744, false) && this.LIZIZ != null && this.LJIIJ == 0) {
            return true;
        }
        return false;
    }

    public final void LJIILLIIL() {
        this.LIZIZ = null;
        this.LIZJ = 0;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = -1L;
        this.LIZ = null;
        LJIILL(false);
        this.LJII.clear();
    }

    public AIChooseMusicManager() {
        PublishSubject<C1DRJ> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIIIZZ = publishSubjectCreate;
        new MusicEditMobParams.Builder().LIZ();
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(385));
        this.LJIJ = new Object();
    }

    @Override // X.InterfaceC2199901Awb
    public final String LJII() {
        String str;
        C731250SfY c731250SfYLJIJJLI = LJIJJLI();
        String str2 = null;
        if (c731250SfYLJIJJLI != null) {
            str = c731250SfYLJIJJLI.LIZ;
        } else {
            str = null;
        }
        C731250SfY c731250SfYLJIJJLI2 = LJIJJLI();
        if (c731250SfYLJIJJLI2 != null) {
            str2 = c731250SfYLJIJJLI2.LIZIZ;
        }
        if (str != null && str.length() != 0) {
            return str;
        }
        if (str2 != null && str2.length() != 0) {
            return str2;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final UploadSettingConfig getUploadSettingConfig() {
        boolean z;
        String str;
        com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig uploadSettingConfig = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().getUploadSettingConfig();
        if (uploadSettingConfig == null) {
            return null;
        }
        UploadSettingConfig uploadSettingConfig2 = new UploadSettingConfig();
        PreviewStickerInfo previewStickerInfo = new PreviewStickerInfo();
        com.ss.android.ugc.aweme.shortvideo.PreviewStickerInfo previewStickerInfo2 = uploadSettingConfig.o;
        if (previewStickerInfo2 != null) {
            z = previewStickerInfo2.stickerAvailable;
        } else {
            z = false;
        }
        previewStickerInfo.stickerAvailable = z;
        if (previewStickerInfo2 == null || (str = previewStickerInfo2.unavailableToast) == null) {
            str = "";
        }
        previewStickerInfo.unavailableToast = str;
        uploadSettingConfig2.o = previewStickerInfo;
        uploadSettingConfig2.f11377m = uploadSettingConfig.f12361m;
        uploadSettingConfig2.n = uploadSettingConfig.n;
        return uploadSettingConfig2;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final void LJFF() throws JSONException {
        String str;
        if (this.LIZ == null && this.LIZLLL != null) {
            JSONObject jSONObjectLJIJ = LJIJ();
            Lazy lazy = MusicApiService.LIZ;
            C731250SfY c731250SfYLJIJJLI = LJIJJLI();
            if (c731250SfYLJIJJLI == null || (str = c731250SfYLJIJJLI.LIZ) == null) {
                str = "";
            }
            MusicApiService.LJII(str, this.LIZLLL, this.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJ), LJIJJLI()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS930S0100000_46(this, 666), 56), new AConsumerS135S0100000_48((Function1) AFLambdaS360S0000000_8.get$arr$(282), 56));
        }
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final Observable<List<MusicBuzModel>> LJIIIZ() throws JSONException {
        String str;
        if (this.LIZ != null) {
            Observable<List<MusicBuzModel>> observableCreate = Observable.create(new AOSubscribeS782S0100000_46(this, 4));
            Intrinsics.checkNotNull(observableCreate);
            return observableCreate;
        }
        JSONObject jSONObjectLJIJ = LJIJ();
        Lazy lazy = MusicApiService.LIZ;
        C731250SfY c731250SfYLJIJJLI = LJIJJLI();
        if (c731250SfYLJIJJLI == null || (str = c731250SfYLJIJJLI.LIZ) == null) {
            str = "";
        }
        Observable<List<MusicBuzModel>> map = MusicApiService.LJII(str, this.LIZLLL, -1L, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJ), LJIJJLI()).map(new AFunctionS479S0100000_48((Function1) AFLambdaS405S0000000_46.get$arr$(ReportExperiment.MASK_REPORT), 20));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final void LJI() {
        List<String> listLIZ;
        List<String> listLIZ2;
        C1295270jha c1295270jha = C1295270jha.LJ;
        if (c1295270jha != null && (listLIZ = c1295270jha.LIZ()) != null && !listLIZ.isEmpty() && (listLIZ2 = c1295270jha.LIZ()) != null && !listLIZ2.isEmpty()) {
            if (Intrinsics.areEqual(listLIZ2.get(0), C1295070jhG.LIZ.getString("ai_music_url", ""))) {
                float f = 60;
                if (System.currentTimeMillis() - r4.getLong("ai_music_time", 0L) < c1295270jha.LIZIZ() * 24 * f * f * 1000) {
                    return;
                }
            }
            Observable.create(new AOSubscribeS758S0100000_3(listLIZ2, 1)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS911S0100000_27(listLIZ2, (List<String>) 67), 56), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(453), 56));
        }
    }

    public final List<MusicBuzModel> LJIJI() {
        boolean z;
        if (((InterfaceC497690JWy) this.LJIILLIIL.getValue()).isTeenModeOn()) {
            return null;
        }
        String string = C1295070jhG.LIZ.getString("ai_music_list", "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                MusicList musicList = (MusicList) new Gson().fromJson(string, MusicList.class);
                if (musicList != null && !CollectionUtils.isEmpty(musicList.getMusicList())) {
                    ArrayList arrayList = new ArrayList();
                    List<Music> musicList2 = musicList.getMusicList();
                    if (musicList2 != null) {
                        for (Music music : musicList2) {
                            C2259771DQe c2259771DQe = MusicBuzModel.Companion;
                            Intrinsics.checkNotNull(music);
                            c2259771DQe.getClass();
                            arrayList.add(C2259771DQe.LIZ(music));
                        }
                    }
                    return arrayList;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.aim.aic6", "gsetmu", "java/lang/Exception", ProfileManager.VERSION);
                SharedPreferences.Editor editorEdit = C1295070jhG.LIZ.edit();
                editorEdit.remove("ai_music_time");
                editorEdit.remove("ai_music_list");
                editorEdit.remove("ai_music_url");
                editorEdit.apply();
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final void LJIIIIZZ(boolean z) {
        this.LJIIIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final void LJIIJJI(int i) {
        this.LJIIJ = i;
    }

    public final void LJIILL(boolean z) {
        synchronized (this.LJIJ) {
            this.LJIIZILJ = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final Observable<C1DRJ> LIZJ(final String similarMusicId, final boolean z) {
        Intrinsics.checkNotNullParameter(similarMusicId, "similarMusicId");
        Observable<C1DRJ> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager$getSimilarMusicList$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C1DRJ> emitter) {
                int i;
                int i2;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (!z) {
                    C1DRJ c1drj = this.LIZIZ;
                    if (c1drj != null) {
                        Intrinsics.checkNotNull(c1drj);
                        emitter.onNext(c1drj);
                        return;
                    } else {
                        i = 0;
                        i2 = 20;
                    }
                } else {
                    i = this.LIZJ;
                    i2 = 10;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Lazy lazy = MusicApiService.LIZ;
                MusicApiService.LIZLLL(i, i2, similarMusicId).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS5S0210100_48(jCurrentTimeMillis, (long) z, (boolean) this, (AIChooseMusicManager) emitter, (ObservableEmitter<C1DRJ>) 1), 56), new AConsumerS135S0100000_48((Function1) new ALambdaS51S0200100_48(this, (AIChooseMusicManager) jCurrentTimeMillis, (long) emitter, (ObservableEmitter<C1DRJ>) 2), 56));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final void LJIJJ(long j, ObservableEmitter observableEmitter) {
        Integer numValueOf;
        List<MusicBuzModel> listLJIJI = LJIJI();
        C1DRJ c1drj = new C1DRJ(listLJIJI, false, System.currentTimeMillis() - j, 1);
        this.LIZIZ = c1drj;
        Intrinsics.checkNotNull(c1drj);
        observableEmitter.onNext(c1drj);
        PublishSubject<C1DRJ> publishSubject = this.LJIIIIZZ;
        C1DRJ c1drj2 = this.LIZIZ;
        Intrinsics.checkNotNull(c1drj2);
        publishSubject.onNext(c1drj2);
        LJIILL(false);
        if (listLJIJI != null) {
            C1DRJ c1drj3 = this.LIZIZ;
            if (c1drj3 != null) {
                numValueOf = Integer.valueOf((int) c1drj3.LIZJ);
            } else {
                numValueOf = null;
            }
            C2259601DPn.LIZ(numValueOf);
            return;
        }
        IMusicExternalServiceKt.LIZ().LJIIJ().monitorStatusRate("ies_ai_recommend_request_monitor", 2, new C20306014Qt().LIZ());
    }

    @Override // X.InterfaceC2199901Awb
    public final void LIZ(String str, C11HA c11ha, String str2) {
        LJIILLIIL();
        this.LIZLLL = str;
        this.LJI = str2;
        if (c11ha != null) {
            this.LJ = c11ha.LIZ;
            long j = c11ha.LIZLLL;
            if (j <= 0) {
                j = c11ha.LJFF - c11ha.LJ;
            }
            this.LJFF = j;
        }
    }

    public static String LJIILJJIL(String str, String str2, String str3) {
        JsonObject jsonObject;
        try {
            if (StringExtKt.isNotNullOrEmpty(str)) {
                jsonObject = new JsonParser().parse(str).getAsJsonObject();
            } else {
                jsonObject = new JsonObject();
            }
            if (StringExtKt.isNotNullOrEmpty(str2)) {
                C21074087h.LIZ.getClass();
                jsonObject.addProperty("bach_result", C21074087h.LIZIZ(str2));
            }
            if (StringExtKt.isNotNullOrEmpty(str3) && ABManager.getInstance().getBooleanValue(true, "music_panel_with_recommend_cloud_feature", 31744, false)) {
                jsonObject.addProperty("cloud_result", str3);
            }
            return FormatExtensionKtKt.toJSONString(jsonObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.aim.aic6", "addFeature2RecommendExtra", "java/lang/Exception", ProfileManager.VERSION);
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ToolsLogUtil.e(c432510Gqs, String.valueOf(Unit.INSTANCE));
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(boolean r6, java.lang.Integer r7, java.lang.String r8, X.C1DTF r9) {
        /*
            r5 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            if (r6 == 0) goto L52
            if (r7 == 0) goto L4f
            int r0 = r7.intValue()
            r1 = 100
            if (r1 != r0) goto L4f
        L11:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.music.network.MusicApiService.LIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.ss.android.ugc.aweme.music.network.api.MusicNetworkApi r0 = com.ss.android.ugc.aweme.music.network.MusicApiService.LIZJ()
            io.reactivex.Observable r1 = r0.dislikeMusic(r1, r8)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r4 = r1.subscribeOn(r0)
            kotlin.jvm.internal.ALambdaS932S0100000_48 r1 = new kotlin.jvm.internal.ALambdaS932S0100000_48
            r0 = 277(0x115, float:3.88E-43)
            r1.<init>(r9, r0)
            Y.AConsumerS135S0100000_48 r3 = new Y.AConsumerS135S0100000_48
            r0 = 56
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS932S0100000_48 r2 = new kotlin.jvm.internal.ALambdaS932S0100000_48
            r0 = 278(0x116, float:3.9E-43)
            r2.<init>(r9, r0)
            Y.AConsumerS135S0100000_48 r1 = new Y.AConsumerS135S0100000_48
            r0 = 56
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
            return
        L4f:
            r1 = 102(0x66, float:1.43E-43)
            goto L11
        L52:
            r1 = 200(0xc8, float:2.8E-43)
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager.LJIIL(boolean, java.lang.Integer, java.lang.String, X.1DTF):void");
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final Observable LJ(final boolean z, final String str, final String str2, final Integer num, final HashMap musicRequestMap) {
        Intrinsics.checkNotNullParameter(musicRequestMap, "musicRequestMap");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LJIILL(true);
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager$loadMoreAIRecommendMusic$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C1DRJ> emitter) {
                int i;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                AIChooseMusicManager aIChooseMusicManager = this.LIZ;
                if (!aIChooseMusicManager.LJIIIZ && !aIChooseMusicManager.LJIIJJI && z) {
                    String str3 = aIChooseMusicManager.LJIIL;
                    String str4 = aIChooseMusicManager.LJIILIIL;
                    HashMap<String, String> map = musicRequestMap;
                    String str5 = map.get("recommend_extra");
                    AIChooseMusicManager aIChooseMusicManager2 = this.LIZ;
                    map.put("recommend_extra", AIChooseMusicManager.LJIILJJIL(str5, aIChooseMusicManager2.LJIILJJIL, aIChooseMusicManager2.LJIILL));
                    AIChooseMusicManager aIChooseMusicManager3 = this.LIZ;
                    String str6 = aIChooseMusicManager3.LIZLLL;
                    String str7 = "";
                    if (str6 == null) {
                        str6 = "";
                    }
                    String str8 = aIChooseMusicManager3.LJI;
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str9 = aIChooseMusicManager3.LJ;
                    if (str9 != null) {
                        str7 = str9;
                    }
                    aIChooseMusicManager3.LJIIZILJ(str6, str8, str7, str3, str4, num, musicRequestMap).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS51S0200100_48(this.LIZ, (AIChooseMusicManager) jCurrentTimeMillis, (long) emitter, (ObservableEmitter<C1DRJ>) 3), 56), new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48((ObservableEmitter) emitter, (ObservableEmitter<C1DRJ>) this.LIZ, (AIChooseMusicManager) 80), 56));
                    return;
                }
                if (z) {
                    i = 102;
                } else {
                    i = CameraPositionSearchWaitTime.DEFAULT;
                }
                musicRequestMap.put("content_type", str);
                musicRequestMap.put("channel_id", String.valueOf(i));
                musicRequestMap.put("creation_id", str2);
                AIChooseMusicManager aIChooseMusicManager4 = this.LIZ;
                aIChooseMusicManager4.LIZIZ(aIChooseMusicManager4.LIZJ, 10, aIChooseMusicManager4.LJIIJ, num, musicRequestMap, false).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this.LIZ, (AIChooseMusicManager) emitter, (ObservableEmitter<C1DRJ>) 78), 56), new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48((ObservableEmitter) emitter, (ObservableEmitter<C1DRJ>) this.LIZ, (AIChooseMusicManager) 79), 56));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final Observable LIZIZ(int i, int i2, int i3, Integer num, HashMap map, boolean z) {
        Lazy lazy = MusicApiService.LIZ;
        return MusicApiService.LIZ(i, i2, i3, num, map, z);
    }

    @Override // com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager
    public final Observable<C1DRJ> LIZLLL(long j, final boolean z, final String str, final String str2, final Integer num, final boolean z2, final HashMap<String, String> musicRequestMap) {
        Intrinsics.checkNotNullParameter(musicRequestMap, "musicRequestMap");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJFF = j;
        Observable<C1DRJ> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.1DRI
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C1DRJ> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (emitter.isDisposed()) {
                    emitter.onError(new IllegalStateException("The job is disposed."));
                }
                AIChooseMusicManager aIChooseMusicManager = this.LIZ;
                C1DRJ c1drj = aIChooseMusicManager.LIZIZ;
                if (c1drj != null) {
                    if (aIChooseMusicManager.LJIIJ != 0) {
                        aIChooseMusicManager.LIZIZ = null;
                    } else {
                        Intrinsics.checkNotNull(c1drj);
                        emitter.onNext(c1drj);
                        return;
                    }
                }
                C1DRM c1drm = AIChooseMusicManager.LJIJI;
                long j2 = jCurrentTimeMillis;
                boolean z3 = z;
                String str3 = str;
                String str4 = str2;
                Integer num2 = num;
                boolean z4 = z2;
                HashMap<String, String> map = musicRequestMap;
                synchronized (c1drm) {
                    AIChooseMusicManager.LJIL(aIChooseMusicManager, emitter, j2, z3, str3, str4, num2, z4, map);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final Observable<C2259781DQf> LJIIZILJ(String str, String str2, String str3, String str4, String str5, Integer num, HashMap<String, String> map) {
        map.put("content_type", str2);
        map.put("creation_id", str);
        C1234190i74.LIZ.LJFF().LJJIJIIJI(StringExtKt.isNotNullOrEmpty(str4), LJIJJLI(), null);
        Lazy lazy = MusicApiService.LIZ;
        return MusicApiService.LJ(this.LIZJ, str4, str, map, str3, this.LJFF, str5, num);
    }

    public static void LJIL(AIChooseMusicManager aIChooseMusicManager, ObservableEmitter observableEmitter, long j, boolean z, String str, String str2, Integer num, boolean z2, HashMap map) {
        boolean z3;
        int i;
        String str3;
        String str4;
        String str5;
        C731250SfY c731250SfYLJIJJLI;
        synchronized (aIChooseMusicManager.LJIJ) {
            z3 = aIChooseMusicManager.LJIIZILJ;
        }
        if (z3) {
            aIChooseMusicManager.LJII.add(aIChooseMusicManager.LJIIIIZZ.take(1L).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(observableEmitter, (ObservableEmitter<FTDShowResult>) 279), 56), new AConsumerS135S0100000_48((Function1) new ALambdaS893S0100000_9(observableEmitter, (ObservableEmitter<C423120Gbj>) 241), 56)));
            return;
        }
        aIChooseMusicManager.LJIILL(true);
        aIChooseMusicManager.LJII();
        aIChooseMusicManager.LIZJ = 0;
        aIChooseMusicManager.LJIIJJI = false;
        if (!aIChooseMusicManager.LJIIIZ && z) {
            String str6 = aIChooseMusicManager.LIZLLL;
            if ((str6 == null || str6.length() == 0) && str2 != null && str2.length() != 0) {
                aIChooseMusicManager.LIZLLL = str2;
            }
            String str7 = aIChooseMusicManager.LJI;
            if ((str7 == null || str7.length() == 0) && str != null && str.length() != 0) {
                aIChooseMusicManager.LJI = str;
            }
            String str8 = "";
            if (!AnonymousClass0199.LIZ() || (c731250SfYLJIJJLI = LJIJJLI()) == null || (str3 = c731250SfYLJIJJLI.LIZ) == null) {
                str3 = "";
            }
            aIChooseMusicManager.LJIIL = str3;
            C731250SfY c731250SfYLJIJJLI2 = LJIJJLI();
            if (c731250SfYLJIJJLI2 == null || (str4 = c731250SfYLJIJJLI2.LIZJ) == null) {
                str4 = "";
            }
            aIChooseMusicManager.LJIILJJIL = str4;
            C731250SfY c731250SfYLJIJJLI3 = LJIJJLI();
            if (c731250SfYLJIJJLI3 == null || (str5 = c731250SfYLJIJJLI3.LJFF) == null) {
                str5 = "";
            }
            aIChooseMusicManager.LJIILL = str5;
            map.put("recommend_extra", LJIILJJIL((String) map.get("recommend_extra"), aIChooseMusicManager.LJIILJJIL, aIChooseMusicManager.LJIILL));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJIJ());
            aIChooseMusicManager.LJIILIIL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            String str9 = aIChooseMusicManager.LIZLLL;
            if (str9 == null) {
                str9 = "";
            }
            String str10 = aIChooseMusicManager.LJI;
            String str11 = aIChooseMusicManager.LJ;
            if (str11 != null) {
                str8 = str11;
            }
            aIChooseMusicManager.LJIIZILJ(str9, str10, str8, aIChooseMusicManager.LJIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, num, map).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS27S0300100_48(aIChooseMusicManager, (AIChooseMusicManager) j, (long) null, (List<String>) observableEmitter, (ObservableEmitter<C1DRJ>) 1), 56), new AConsumerS135S0100000_48((Function1) new ALambdaS5S0210100_48(z2, (boolean) aIChooseMusicManager, (AIChooseMusicManager) observableEmitter, (ObservableEmitter<C1DRJ>) j, 0L), 56));
            return;
        }
        aIChooseMusicManager.LJIIJJI = true;
        if (z) {
            i = 102;
        } else {
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        map.put("content_type", str);
        map.put("channel_id", String.valueOf(i));
        map.put("creation_id", str2);
        aIChooseMusicManager.LIZIZ(0, 10, aIChooseMusicManager.LJIIJ, num, map, false).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS70S0210000_48(aIChooseMusicManager, (AIChooseMusicManager) observableEmitter, (ObservableEmitter<C1DRJ>) false, true), 56), new AConsumerS135S0100000_48((Function1) new ALambdaS51S0200100_48(aIChooseMusicManager, (AIChooseMusicManager) observableEmitter, (ObservableEmitter<C1DRJ>) j, 1L), 56));
    }
}
