package kotlin.jvm.internal;

import X.C03UK;
import X.C0RGI;
import X.C0RLW;
import X.C1DR4;
import X.C2259911DQs;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C423120Gbj;
import X.C432510Gqs;
import X.C697550RHq;
import X.C699970RQy;
import X.C700060RRh;
import X.C701020RUz;
import X.C739690StA;
import X.InterfaceC1392410mEG;
import X.InterfaceC2259851DQm;
import X.InterfaceC698430RLa;
import X.InterfaceC722480SFn;
import X.RunnableC678780Qd7;
import Y.AOSubscribeS82S1100000_9;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Vibrator;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.FirstFrameState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.preload.AddFeedRecommendScoreToShoot;
import com.ss.android.ugc.aweme.shortvideo.scan.history.ScanHistoryRepo;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanEffectMsgHandler;
import com.ss.android.ugc.aweme.shortvideo.shootmode.social.SocialCameraModeComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusic;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicStickerHandler;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class ALambdaS44S0100100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(long j, CKBeautyBusinessManagerImpl cKBeautyBusinessManagerImpl, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = cKBeautyBusinessManagerImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(long j, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(long j, SocialCameraModeComponent socialCameraModeComponent, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = socialCameraModeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(long j, EditTitlebarScene editTitlebarScene, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = editTitlebarScene;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        ((Number) obj).longValue();
        CreativeMonitorExperiment.LJII("prop_weak_bind_music_load", new ALambdaS44S0100100_16((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0, aLambdaS44S0100100_16.j1, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS44S0100100_16.j1);
        creativeMobEvent.appendParam("is_first_select", Boolean.valueOf(((SocialCameraModeComponent) aLambdaS44S0100100_16.l0).f12543m));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("context", "SingleCreation");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((SCreationPageTag) aLambdaS44S0100100_16.l0).getTagName());
        creativeMobEvent.appendParam("is_single_creation", Boolean.TRUE);
        creativeMobEvent.appendParam("duration", aLambdaS44S0100100_16.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        FirstFrameState firstFrameState = (FirstFrameState) obj;
        if (firstFrameState.getHasFirstFrameLoaded() && !firstFrameState.getAutoTrigger()) {
            MvChoosePhotoScene mvChoosePhotoScene = (MvChoosePhotoScene) aLambdaS44S0100100_16.l0;
            AvAlbumModel avAlbumModel = mvChoosePhotoScene.getAvAlbumModel();
            PixelPlasticModel pixelPlasticModel = ((MvChoosePhotoScene) aLambdaS44S0100100_16.l0).getAvAlbumModel().Z4;
            Intrinsics.checkNotNull(pixelPlasticModel);
            CKGenericTemplateModel cKGenericTemplateModel = ((MvChoosePhotoScene) aLambdaS44S0100100_16.l0).getAvAlbumModel().a5;
            Intrinsics.checkNotNull(cKGenericTemplateModel);
            mvChoosePhotoScene.mobPixelPlasticPerformance(avAlbumModel, pixelPlasticModel, cKGenericTemplateModel, true, aLambdaS44S0100100_16.j1, "success");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0).a.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS44S0100100_16.j1);
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("hint_cache", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        ((ScanEffectMsgHandler) aLambdaS44S0100100_16.l0).LIZLLL().LIZIZ();
        ScanMobHelper.LIZ.LJJII(1, 0, System.currentTimeMillis() - aLambdaS44S0100100_16.j1);
        ((ScanEffectMsgHandler) aLambdaS44S0100100_16.l0).j = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        C0RLW c0rlw = (C0RLW) aLambdaS44S0100100_16.l0;
        ((InterfaceC698430RLa) c0rlw.l.getValue(c0rlw, C0RLW.r[4])).LIZIZ();
        ScanMobHelper.LIZ.LJJII(1, 0, System.currentTimeMillis() - aLambdaS44S0100100_16.j1);
        ((C0RLW) aLambdaS44S0100100_16.l0).p = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        String aid;
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step("click_next", Long.valueOf(aLambdaS44S0100100_16.j1));
        if (AddFeedRecommendScoreToShoot.getValue()) {
            Aweme aweme = (Aweme) aLambdaS44S0100100_16.l0;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            pathStart.param("feed_recommend_score_to_shoot", String.valueOf(C03UK.LIZ((Aweme) aLambdaS44S0100100_16.l0, aid)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        List<C701020RUz> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long j = aLambdaS44S0100100_16.j1;
        CKBeautyBusinessManagerImpl cKBeautyBusinessManagerImpl = (CKBeautyBusinessManagerImpl) aLambdaS44S0100100_16.l0;
        for (C701020RUz c701020RUz : it) {
            InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CKBeautyBusinessManagerImpl check exclusion cost: ");
            sb.append(System.currentTimeMillis() - j);
            sb.append("ms");
            CKBeautyLog.LIZIZ(StringBuilderCache.release(sb));
            cKBeautyBusinessManagerImpl.LIZ.LIZLLL(c701020RUz.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        ((ScanHistoryRepo) aLambdaS44S0100100_16.l0).LIZ.log();
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add success, dir=");
        sb.append(aLambdaS44S0100100_16.j1);
        c697550RHq.d("scan-history", StringBuilderCache.release(sb));
        ((ScanHistoryRepo) aLambdaS44S0100100_16.l0).LIZ.LIZIZ();
        ScanMobHelper.LIZ.LJJII(0, 1, System.currentTimeMillis() - aLambdaS44S0100100_16.j1);
        ((ScanHistoryRepo) aLambdaS44S0100100_16.l0).LIZJ.remove(aLambdaS44S0100100_16.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        ((ScanHistoryRepo) aLambdaS44S0100100_16.l0).LIZ.log();
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add failed, dir=");
        sb.append(aLambdaS44S0100100_16.j1);
        sb.append(", e=");
        sb.append(((Throwable) obj).getMessage());
        c697550RHq.e("scan-history", StringBuilderCache.release(sb));
        ((ScanHistoryRepo) aLambdaS44S0100100_16.l0).LIZ.LIZIZ();
        ScanMobHelper.LIZ.LJJII(1, 1, System.currentTimeMillis() - aLambdaS44S0100100_16.j1);
        ((ScanHistoryRepo) aLambdaS44S0100100_16.l0).LIZJ.remove(aLambdaS44S0100100_16.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        String strLIZJ;
        final AVMusic it = (AVMusic) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final InfiniMusicPreloadComponent infiniMusicPreloadComponent = (InfiniMusicPreloadComponent) aLambdaS44S0100100_16.l0;
        final long j = aLambdaS44S0100100_16.j1;
        infiniMusicPreloadComponent.getClass();
        UrlModel urlModel = it.playUrl;
        String strLIZIZ = null;
        if (urlModel != null) {
            strLIZJ = C2259911DQs.LIZJ(urlModel);
        } else {
            strLIZJ = null;
        }
        final String strLJIJJLI = C2268221DjV.LIZ().LJLJLLL().LJIJJLI(it);
        if (MusicSupportStreamDownload.LIZ()) {
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
            if (interfaceC2259851DQmLJ != null) {
                UrlModel urlModel2 = it.playUrl;
                if (urlModel2 != null) {
                    strLIZIZ = urlModel2.getUrlKey();
                }
                strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(strLIZJ, strLIZIZ);
            }
            if (loaderUtil.isNotNullOrEmpty(strLIZIZ)) {
                Observable observableCreate = Observable.create(new AOSubscribeS82S1100000_9(it, strLIZJ, 4));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }
        }
        if (FileUtils.LIZJ(strLJIJJLI) && new File(strLJIJJLI).length() > 0) {
            Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0Riw
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Pair<AVMusic, String>> it2) {
                    String strLIZJ2;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    String musicId = it.getMusicId();
                    Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                    UrlModel urlModel3 = it.playUrl;
                    if (urlModel3 == null || (strLIZJ2 = C2259911DQs.LIZJ(urlModel3)) == null) {
                        strLIZJ2 = "";
                    }
                    StickPointMobUtilsKt.LIZ(musicId, strLIZJ2, true, System.currentTimeMillis() - j, true, true, infiniMusicPreloadComponent.A0());
                    it2.onNext(TuplesKt.to(it, strLJIJJLI));
                    it2.onComplete();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
            return observableCreate2;
        }
        Observable observableCreate3 = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$prepareFile$3
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Pair<AVMusic, String>> it2) {
                final boolean z;
                Intrinsics.checkNotNullParameter(it2, "it");
                final InfiniMusicPreloadComponent infiniMusicPreloadComponent2 = infiniMusicPreloadComponent;
                final AVMusic aVMusic = it;
                final long j2 = j;
                final ALambdaS479S0200000_6 aLambdaS479S0200000_6 = new ALambdaS479S0200000_6((ObservableEmitter) it2, (ObservableEmitter<Pair<AVMusic, String>>) aVMusic, (AVMusic) 90);
                final ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(it2, (ObservableEmitter<C423120Gbj>) 971);
                infiniMusicPreloadComponent2.getClass();
                if (MusicSupportStreamDownload.LIZ() && TTNetInit.getEffectiveConnectionType() >= C699970RQy.LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (z) {
                    C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                    ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.download : start stream download ===");
                    InterfaceC2259851DQm interfaceC2259851DQmLJ2 = IMusicExternalServiceKt.LIZ().LJ();
                    if (interfaceC2259851DQmLJ2 != null) {
                        UrlModel urlModel3 = aVMusic.playUrl;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(InfiniMusicPreloadComponent.class.getSimpleName());
                        sb.append(":download");
                        interfaceC2259851DQmLJ2.LIZJ(urlModel3, StringBuilderCache.release(sb), new InterfaceC722480SFn() { // from class: X.0Riy
                            @Override // X.InterfaceC722480SFn
                            public final void onStart() {
                            }

                            @Override // X.InterfaceC722480SFn
                            public final void LIZ(String str) {
                                if (str != null) {
                                    aLambdaS479S0200000_6.invoke(str);
                                    booleanRef.element = true;
                                    String musicId = aVMusic.getMusicId();
                                    Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                                    StickPointMobUtilsKt.LIZJ(musicId, str, z, System.currentTimeMillis() - j2, true, infiniMusicPreloadComponent2.A0());
                                }
                            }

                            @Override // X.InterfaceC722480SFn
                            public final void onFinish(String str) {
                                String musicId = aVMusic.getMusicId();
                                Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                                StickPointMobUtilsKt.LIZ(musicId, String.valueOf(str), z, System.currentTimeMillis() - j2, true, false, infiniMusicPreloadComponent2.A0());
                            }

                            @Override // X.InterfaceC722480SFn
                            public final void onError(String str, String str2) {
                                Function1<String, Unit> function1 = aLambdaS893S0100000_9;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                function1.invoke(str2);
                                boolean z2 = booleanRef.element;
                                StickPointMobUtilsKt.LIZIZ(aVMusic.getMusicId(), String.valueOf(str), z2, System.currentTimeMillis() - j2, z, infiniMusicPreloadComponent2.A0());
                            }
                        });
                    }
                    ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.download : end stream download ===");
                    return;
                }
                C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
                ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.download : start normal download ===");
                C2268221DjV.LIZ().LJLJLLL().LJJJLIIL(C2274291DtI.LJFF(infiniMusicPreloadComponent2), aVMusic, 6, false, new C1DR4() { // from class: X.0Rix
                    @Override // X.C1DR4
                    public final void onProgress(int i) {
                    }

                    @Override // X.C1DR4
                    public final void onStart() {
                    }

                    @Override // X.C1DR4
                    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                        String strLIZJ2;
                        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                        aLambdaS479S0200000_6.invoke(musicFile);
                        String musicId = aVMusic.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                        UrlModel urlModel4 = aVMusic.playUrl;
                        if (urlModel4 != null) {
                            strLIZJ2 = C2259911DQs.LIZJ(urlModel4);
                        } else {
                            strLIZJ2 = null;
                        }
                        StickPointMobUtilsKt.LIZ(musicId, String.valueOf(strLIZJ2), z, System.currentTimeMillis() - j2, true, false, infiniMusicPreloadComponent2.A0());
                    }

                    @Override // X.C1DR4
                    public final void LIZIZ(Integer num, String str) {
                        String strLIZJ2;
                        Function1<String, Unit> function1 = aLambdaS893S0100000_9;
                        if (str == null) {
                            str = "";
                        }
                        function1.invoke(str);
                        boolean z2 = booleanRef.element;
                        String musicId = aVMusic.getMusicId();
                        UrlModel urlModel4 = aVMusic.playUrl;
                        if (urlModel4 != null) {
                            strLIZJ2 = C2259911DQs.LIZJ(urlModel4);
                        } else {
                            strLIZJ2 = null;
                        }
                        StickPointMobUtilsKt.LIZIZ(musicId, String.valueOf(strLIZJ2), z2, System.currentTimeMillis() - j2, z, infiniMusicPreloadComponent2.A0());
                    }
                });
                ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === InfiniMusicPreloadComponent.download : end normal download ===");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate3, "create(...)");
        return observableCreate3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        int i;
        Integer num = (Integer) obj;
        EditTitlebarScene editTitlebarScene = (EditTitlebarScene) aLambdaS44S0100100_16.l0;
        ImageView imageView = editTitlebarScene.p;
        if (imageView != null) {
            ObjectAnimator objectAnimator = editTitlebarScene.r;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            imageView.animate().rotation(0.0f);
        }
        EditTitlebarScene editTitlebarScene2 = (EditTitlebarScene) aLambdaS44S0100100_16.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS44S0100100_16.j1;
        editTitlebarScene2.getClass();
        if (iIntValue == 0) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", iIntValue);
            jSONObject.put("duration", jCurrentTimeMillis);
            TerminalMonitor.monitorStatusRate("karaoke_audio_tuning", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.to.edi56", "moktautun", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (num.intValue() != 0) {
            Activity activityRequireActivity = ((EditTitlebarScene) aLambdaS44S0100100_16.l0).requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            String string = ((EditTitlebarScene) aLambdaS44S0100100_16.l0).getString(R.string.__res_0x7f114fa7);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            CreativeStyleToastFactory.LIZJ(activityRequireActivity, string);
            EditTitlebarScene editTitlebarScene3 = (EditTitlebarScene) aLambdaS44S0100100_16.l0;
            ImageView imageView2 = editTitlebarScene3.p;
            if (imageView2 != null) {
                TimonTransmit.android_view_View_postDelayed(imageView2, new RunnableC678780Qd7(editTitlebarScene3, false), 500L);
            }
        } else {
            Object systemService = ((EditTitlebarScene) aLambdaS44S0100100_16.l0).requireActivity().getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            ((Vibrator) systemService).vibrate(6L);
            final EditTitlebarScene editTitlebarScene4 = (EditTitlebarScene) aLambdaS44S0100100_16.l0;
            LottieAnimationView lottieAnimationView = editTitlebarScene4.s;
            if (lottieAnimationView != null) {
                lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0Qd6
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        int width;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LottieAnimationView lottieAnimationView2 = editTitlebarScene4.s;
                        if (lottieAnimationView2 != null) {
                            lottieAnimationView2.setVisibility(8);
                        }
                        ImageView imageView3 = editTitlebarScene4.p;
                        if (imageView3 != null) {
                            imageView3.setVisibility(4);
                        }
                        final EditTitlebarScene editTitlebarScene5 = editTitlebarScene4;
                        ViewGroup viewGroup = editTitlebarScene5.o;
                        if (viewGroup != null) {
                            int width2 = viewGroup.getWidth();
                            int width3 = viewGroup.getWidth();
                            TextView textView = editTitlebarScene5.q;
                            if (textView != null) {
                                width = textView.getWidth();
                            } else {
                                width = 0;
                            }
                            ValueAnimator duration = ValueAnimator.ofInt(width2, width3 - (width / 5)).setDuration(150L);
                            duration.addUpdateListener(new AUListenerS189S0100000_1((Object) viewGroup, 333));
                            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0Qd5
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                    ViewGroup viewGroup2 = editTitlebarScene5.o;
                                    if (viewGroup2 != null) {
                                        viewGroup2.setClickable(true);
                                    }
                                }
                            });
                            duration.start();
                        }
                        EditTitlebarScene.LLLII(editTitlebarScene4, true);
                        ImageView imageView4 = editTitlebarScene4.p;
                        if (imageView4 != null) {
                            imageView4.setVisibility(0);
                        }
                    }
                });
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.playAnimation();
            }
            ((EditTitlebarScene) aLambdaS44S0100100_16.l0).LLJJIJIIJIL(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((PublishPerfMobHelper) aLambdaS44S0100100_16.l0).a.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((PublishPerfMobHelper) aLambdaS44S0100100_16.l0).a.getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(((PublishPerfMobHelper) aLambdaS44S0100100_16.l0).a));
        creativeMobEvent.appendParam("publish_content_type", VideoPublishEditModelExtKt.LJJJJIZL(((PublishPerfMobHelper) aLambdaS44S0100100_16.l0).a));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(((PublishPerfMobHelper) aLambdaS44S0100100_16.l0).a));
        creativeMobEvent.appendParam("creation_id", ((PublishPerfMobHelper) aLambdaS44S0100100_16.l0).a.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("first_frame_duration", aLambdaS44S0100100_16.j1);
        creativeMobEvent.appendParam("pre_page", ((PublishPerfMobHelper) aLambdaS44S0100100_16.l0).d);
        C739690StA.LIZIZ(((PublishPerfMobHelper) aLambdaS44S0100100_16.l0).a, creativeMobEvent);
        MobUtilsKt.LJI(creativeMobEvent, new EditModelDataProvider(((PublishPerfMobHelper) aLambdaS44S0100100_16.l0).a));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS44S0100100_16 aLambdaS44S0100100_16, Object obj) {
        ArrayList<Music> musicList;
        boolean z;
        final String contentType;
        final String contentSource;
        final String shootWay;
        final String effectId;
        ArrayList<Music> musicList2;
        ArrayList<Music> musicList3;
        Music music;
        String shootWay2;
        String effectId2;
        String mid;
        ArrayList<Music> musicList4;
        ArrayList<Music> musicList5;
        Music music2;
        C0RGI data = (C0RGI) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS541S0200000_16((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0, data, 130));
        RecommendMusic recommendMusic = data.LIZ;
        String mid2 = null;
        if (recommendMusic != null) {
            musicList = recommendMusic.getMusicList();
        } else {
            musicList = null;
        }
        if (musicList != null && !musicList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        final String str = "";
        if (!z && data.LIZIZ == null) {
            EditReportModel editReportModel = ((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0).a.getEditReportModel();
            if (editReportModel != null) {
                shootWay2 = editReportModel.getShootWay();
            } else {
                shootWay2 = null;
            }
            Effect effectLIZLLL = C700060RRh.LIZLLL(((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0).b);
            if (effectLIZLLL != null) {
                effectId2 = effectLIZLLL.getEffectId();
            } else {
                effectId2 = null;
            }
            RecommendMusic recommendMusic2 = data.LIZ;
            if (recommendMusic2 == null || (musicList4 = recommendMusic2.getMusicList()) == null || musicList4.isEmpty()) {
                mid = "";
            } else {
                RecommendMusic recommendMusic3 = data.LIZ;
                if (recommendMusic3 != null && (musicList5 = recommendMusic3.getMusicList()) != null && (music2 = musicList5.get(0)) != null) {
                    mid = music2.getMid();
                } else {
                    mid = null;
                }
            }
            CreativeMonitorExperiment.LJII("prop_music_recommend", new ALambdaS2S3000000_9(effectId2, mid, shootWay2, 14));
        }
        final int i = !data.LJ ? 1 : 0;
        EditReportModel editReportModel2 = ((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0).a.getEditReportModel();
        if (editReportModel2 == null || (contentType = editReportModel2.getContentType()) == null) {
            contentType = "";
        }
        EditReportModel editReportModel3 = ((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0).a.getEditReportModel();
        if (editReportModel3 == null || (contentSource = editReportModel3.getContentSource()) == null) {
            contentSource = "";
        }
        final String str2 = ((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0).a.F;
        Intrinsics.checkNotNullExpressionValue(str2, "getCreationId(...)");
        EditReportModel editReportModel4 = ((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0).a.getEditReportModel();
        if (editReportModel4 != null) {
            shootWay = editReportModel4.getShootWay();
        } else {
            shootWay = null;
        }
        Effect effectLIZLLL2 = C700060RRh.LIZLLL(((RecommendMusicStickerHandler) aLambdaS44S0100100_16.l0).b);
        if (effectLIZLLL2 != null) {
            effectId = effectLIZLLL2.getEffectId();
        } else {
            effectId = null;
        }
        RecommendMusic recommendMusic4 = data.LIZ;
        if (recommendMusic4 != null && (musicList2 = recommendMusic4.getMusicList()) != null && !musicList2.isEmpty()) {
            RecommendMusic recommendMusic5 = data.LIZ;
            if (recommendMusic5 != null && (musicList3 = recommendMusic5.getMusicList()) != null && (music = musicList3.get(0)) != null) {
                mid2 = music.getMid();
            }
            str = mid2;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS44S0100100_16.j1;
        CreativeMonitorExperiment.LJII("prop_auto_load_music", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMobHelperKt$mobPropAutoLoadMusic$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("contentSource", contentType);
                creativeMobEvent.appendParam("contentType", contentSource);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("creationId", str2);
                String str3 = effectId;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("prop_id", str3);
                String str5 = str;
                if (str5 == null) {
                    str5 = "";
                }
                creativeMobEvent.appendParam("music_id", str5);
                String str6 = shootWay;
                if (str6 != null) {
                    str4 = str6;
                }
                creativeMobEvent.appendParam("shoot_way", str4);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(PublishPerfMobHelper publishPerfMobHelper, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishPerfMobHelper;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(MvChoosePhotoScene mvChoosePhotoScene, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = mvChoosePhotoScene;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(RecommendMusicStickerHandler recommendMusicStickerHandler, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = recommendMusicStickerHandler;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(ScanEffectMsgHandler scanEffectMsgHandler, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = scanEffectMsgHandler;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(ScanHistoryRepo scanHistoryRepo, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = scanHistoryRepo;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(SCreationPageTag sCreationPageTag, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = sCreationPageTag;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(C0RLW c0rlw, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0rlw;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0100100_16(InfiniMusicPreloadComponent infiniMusicPreloadComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniMusicPreloadComponent;
        this.j1 = j;
    }
}
