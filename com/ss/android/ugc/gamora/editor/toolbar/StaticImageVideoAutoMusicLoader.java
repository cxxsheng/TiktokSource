package com.ss.android.ugc.gamora.editor.toolbar;

import X.C1AO0;
import X.C1AOH;
import X.C1DR4;
import X.C1G59;
import X.C2259911DQs;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C411830Fyc;
import X.C423120Gbj;
import X.C432510Gqs;
import X.C530450KkS;
import X.C701690RXo;
import X.C703480Rbr;
import X.C708640RkB;
import X.C709450RlU;
import X.C722400SFf;
import X.C730780Sen;
import X.InterfaceC1347030l34;
import Y.AActionS581S0100000_17;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS450S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveDataReactiveStreams;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.abtest.EditAutoLoadMusicUseRecomConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.musicStream.MusicDownloadUseUrlKey;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.edit.AiMusicUriFrameViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.social.SocialData;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS45S0100100_17;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class StaticImageVideoAutoMusicLoader {
    public boolean LIZ;
    public VideoPublishEditModel LIZIZ;
    public Context LIZJ;
    public Function1<? super AVMusic, Unit> LIZLLL;
    public AVMusic LJ;
    public AVMusic LJFF;
    public final PublishSubject<C722400SFf<C411830Fyc>> LJI;
    public Disposable LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public long LJIIL;
    public C709450RlU LJIILIIL;

    public StaticImageVideoAutoMusicLoader() {
        PublishSubject<C722400SFf<C411830Fyc>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJI = publishSubjectCreate;
    }

    public final C708640RkB LIZ() {
        String strLJIL;
        String strLJIJJ;
        String shootWay;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        VideoPublishEditModel videoPublishEditModel = this.LIZIZ;
        String enterFrom = null;
        if (videoPublishEditModel != null) {
            strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
        } else {
            strLJIL = null;
        }
        VideoPublishEditModel videoPublishEditModel2 = this.LIZIZ;
        if (videoPublishEditModel2 != null) {
            strLJIJJ = VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel2);
        } else {
            strLJIJJ = null;
        }
        VideoPublishEditModel videoPublishEditModel3 = this.LIZIZ;
        if (videoPublishEditModel3 != null && (editReportModel2 = videoPublishEditModel3.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        VideoPublishEditModel videoPublishEditModel4 = this.LIZIZ;
        if (videoPublishEditModel4 != null && (editReportModel = videoPublishEditModel4.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        }
        return new C708640RkB(strLJIL, strLJIJJ, shootWay, enterFrom);
    }

    public final Observable<List<AVMusic>> LIZIZ() {
        String creationId;
        EditContextModel editContextModel;
        if (this.LJIIIIZZ) {
            AVMusic aVMusic = this.LJFF;
            if (aVMusic == null) {
                Observable<List<AVMusic>> observableJust = Observable.just(new ArrayList());
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
            Intrinsics.checkNotNull(aVMusic);
            Observable<List<AVMusic>> observableJust2 = Observable.just(CollectionsKt__CollectionsKt.mutableListOf(aVMusic));
            Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
            return observableJust2;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("content_type", VideoPublishEditModelExtKt.LJIL(this.LIZIZ));
        map.put("channel_id", "101");
        VideoPublishEditModel videoPublishEditModel = this.LIZIZ;
        Integer numValueOf = null;
        if (videoPublishEditModel != null && (editContextModel = videoPublishEditModel.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        map.put("creation_id", creationId);
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        C709450RlU c709450RlU = this.LJIILIIL;
        if (c709450RlU != null) {
            numValueOf = Integer.valueOf(c709450RlU.LJFF);
        }
        return c1aohLJLJLLL.LJIILL(map, true, numValueOf);
    }

    public final Observable<AVMusic> LIZLLL() {
        Observable<List<AVMusic>> observableLIZIZ;
        VideoPublishEditModel videoPublishEditModel;
        Observable<List<AVMusic>> observableLIZIZ2;
        Observable observableError;
        FragmentActivity fragmentActivity;
        AiMusicUriFrameViewModel aiMusicUriFrameViewModel;
        MutableLiveData<String> mutableLiveData;
        EditMusicModel editMusicModel;
        long jCurrentTimeMillis = System.currentTimeMillis();
        VideoPublishEditModel videoPublishEditModel2 = this.LIZIZ;
        if (videoPublishEditModel2 != null && (editMusicModel = videoPublishEditModel2.getEditMusicModel()) != null) {
            editMusicModel.setMusicRecTypeAutoLoad(0);
        }
        EditAutoLoadMusicUseRecomConfig.Config value = EditAutoLoadMusicUseRecomConfig.getValue();
        if (value.getEnable() && value.getEnableSingleImage() && (videoPublishEditModel = this.LIZIZ) != null && VideoPublishEditModelExt.LJJJJLI(videoPublishEditModel)) {
            if (value.getShouldPreloadMusicWithoutRecom()) {
                ConnectableObservable<List<AVMusic>> connectableObservableReplay = LIZIZ().replay(1);
                ThreadExtensionKt.LIZLLL((long) (value.getMaxWaitingTimeForPreloadMusic() * 1000), new ALambdaS848S0100000_17(connectableObservableReplay, (ConnectableObservable<List<AVMusic>>) 1042));
                observableLIZIZ2 = connectableObservableReplay;
            } else {
                observableLIZIZ2 = LIZIZ();
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if (!(topActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) topActivity) == null || (aiMusicUriFrameViewModel = (AiMusicUriFrameViewModel) C1AO0.LIZ(fragmentActivity).LIZ(AiMusicUriFrameViewModel.class)) == null || (mutableLiveData = aiMusicUriFrameViewModel.a) == null || (observableError = Observable.fromPublisher(LiveDataReactiveStreams.toPublisher(fragmentActivity, mutableLiveData))) == null) {
                observableError = Observable.error(new IllegalStateException("Can not get AiMusicUriFrameViewModel"));
                Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            }
            if (value.getShouldSetMaxWaitingTimeForFrameExtract()) {
                observableError = observableError.timeout((long) (value.getMaxWaitingTimeForFrameExtract() * 1000), TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNullExpressionValue(observableError, "timeout(...)");
            }
            observableLIZIZ = observableError.onErrorReturn(new AFunctionS450S0100000_17(AFLambdaS356S0000000_4.get$arr$(655), 9)).flatMap(new AFunctionS450S0100000_17(new ALambdaS490S0200000_17((Observable) observableLIZIZ2, (Observable<List<AVMusic>>) this, (StaticImageVideoAutoMusicLoader) 430), 9));
            Intrinsics.checkNotNull(observableLIZIZ);
        } else {
            observableLIZIZ = LIZIZ();
        }
        Observable<AVMusic> observableDoOnError = observableLIZIZ.take(1L).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(591), 9)).flatMap(new AFunctionS450S0100000_17(new ALambdaS45S0100100_17(this, jCurrentTimeMillis, 7), 9)).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(592), 9)).timeout(20L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load music time out"))).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS901S0100000_17(this, 879), 102)).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS581S0100000_17(this, 0)).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS901S0100000_17(this, 880), 102)).doOnError(new AConsumerS97S0100000_9((Function1) new ALambdaS901S0100000_17(this, 881), 102));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public final boolean LJI(VideoPublishEditModel videoPublishEditModel) {
        String deliveredMusicId;
        if (this.LJIIIZ) {
            return true;
        }
        if (C703480Rbr.LIZ()) {
            return false;
        }
        if ((videoPublishEditModel != null && videoPublishEditModel.isFromPastMemory() && (VideoPublishEditModelExt.LJJJJLI(videoPublishEditModel) || videoPublishEditModel.isImageEditMode())) || C701690RXo.LJ().LIZ != null || videoPublishEditModel == null || VideoPublishEditModelExt.LJJIZ(videoPublishEditModel) || videoPublishEditModel.fromDraft()) {
            return false;
        }
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        if (!c1aohLJLJLLL.LJJJLL() && !c1aohLJLJLLL.LJIL()) {
            SocialData socialData = videoPublishEditModel.getSocialData();
            if (socialData != null) {
                deliveredMusicId = socialData.getDeliveredMusicId();
            } else {
                deliveredMusicId = null;
            }
            if (!TextUtils.isEmpty(deliveredMusicId)) {
                return false;
            }
            boolean zLJFF = VideoPublishEditModelExt.LJFF(videoPublishEditModel);
            if (videoPublishEditModel.isTextMode || (VideoPublishEditModelExt.LJJJJLI(videoPublishEditModel) && zLJFF)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Observable<AVMusic> LJ(final String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader$getTargetMusic$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<List<AVMusic>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = this.LIZ;
                final Context context = staticImageVideoAutoMusicLoader.LIZJ;
                if (context == null) {
                    emitter.onError(new IllegalStateException("context == null"));
                } else {
                    C2317371Fga.LJII.LJIIIIZZ(musicId, new InterfaceC1347030l34() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader$getTargetMusic$1.1
                        @Override // X.InterfaceC1347030l34
                        public final void LIZ(Exception exc) {
                            String message;
                            String message2;
                            C530450KkS c530450KkS = C530450KkS.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("StaticImageVideoAutoMusicLoader : download music failed ");
                            if (exc != null) {
                                message = exc.getMessage();
                            } else {
                                message = null;
                            }
                            sb.append(message);
                            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                            ObservableEmitter<List<AVMusic>> observableEmitter = emitter;
                            if (exc == null || (message2 = exc.getMessage()) == null) {
                                message2 = "";
                            }
                            observableEmitter.onError(new Throwable(message2));
                        }

                        /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
                        @Override // X.InterfaceC1347030l34
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic r8) {
                            /*
                                r7 = this;
                                X.0Tsv r0 = X.C2268221DjV.LIZ()
                                X.0JWz r0 = r0.getCommerceService()
                                boolean r0 = r0.shouldUseCommerceMusic()
                                if (r0 == 0) goto L17
                                r1 = 0
                                if (r8 == 0) goto L93
                                boolean r0 = r8.isCommerceMusic()
                                if (r0 != 0) goto L18
                            L17:
                                r1 = 1
                            L18:
                                if (r8 == 0) goto L93
                                if (r1 == 0) goto L93
                                X.1AOH r1 = X.C2317371Fga.LJII
                                android.content.Context r0 = r1
                                boolean r0 = r1.LJJJJJ(r8, r0)
                                if (r0 == 0) goto L93
                                com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader r6 = r2
                                r6.getClass()
                                X.0Tsv r0 = X.C2268221DjV.LIZ()
                                X.1AOH r0 = r0.LJLJLLL()
                                java.lang.String r5 = r0.LJIJJLI(r8)
                                boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r5)
                                if (r0 == 0) goto L82
                                java.io.File r0 = new java.io.File
                                r0.<init>(r5)
                                long r3 = r0.length()
                                r1 = 0
                                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                                if (r0 <= 0) goto L82
                                r8.path = r5
                                Y.ACallableS393S0100000_6 r1 = new Y.ACallableS393S0100000_6
                                r0 = 13
                                r1.<init>(r8, r0)
                                io.reactivex.Observable r4 = io.reactivex.Observable.fromCallable(r1)
                                java.lang.String r0 = "fromCallable(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
                            L5e:
                                kotlin.jvm.internal.ALambdaS890S0100000_6 r2 = new kotlin.jvm.internal.ALambdaS890S0100000_6
                                io.reactivex.ObservableEmitter<java.util.List<com.ss.android.ugc.aweme.shortvideo.AVMusic>> r1 = r3
                                r0 = 724(0x2d4, float:1.015E-42)
                                r2.<init>(r1, r0)
                                Y.AConsumerS97S0100000_9 r3 = new Y.AConsumerS97S0100000_9
                                r0 = 102(0x66, float:1.43E-43)
                                r3.<init>(r2, r0)
                                kotlin.jvm.internal.ALambdaS893S0100000_9 r2 = new kotlin.jvm.internal.ALambdaS893S0100000_9
                                io.reactivex.ObservableEmitter<java.util.List<com.ss.android.ugc.aweme.shortvideo.AVMusic>> r1 = r3
                                r0 = 1074(0x432, float:1.505E-42)
                                r2.<init>(r1, r0)
                                Y.AConsumerS97S0100000_9 r1 = new Y.AConsumerS97S0100000_9
                                r0 = 102(0x66, float:1.43E-43)
                                r1.<init>(r2, r0)
                                r4.subscribe(r3, r1)
                                return
                            L82:
                                Y.AOSubscribeS49S1200000_9 r1 = new Y.AOSubscribeS49S1200000_9
                                r0 = 8
                                r1.<init>(r6, r5, r8, r0)
                                io.reactivex.Observable r4 = io.reactivex.Observable.create(r1)
                                java.lang.String r0 = "create(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
                                goto L5e
                            L93:
                                io.reactivex.ObservableEmitter<java.util.List<com.ss.android.ugc.aweme.shortvideo.AVMusic>> r2 = r3
                                java.lang.Throwable r1 = new java.lang.Throwable
                                java.lang.String r0 = "no enable music"
                                r1.<init>(r0)
                                r2.onError(r1)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader$getTargetMusic$1.AnonymousClass1.LIZIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic):void");
                        }
                    }, null);
                }
            }
        }).subscribeOn(Schedulers.newThread());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        Observable<AVMusic> observableDoOnError = observableSubscribeOn.take(1L).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(593), 9)).flatMap(new AFunctionS450S0100000_17(new ALambdaS45S0100100_17(this, jCurrentTimeMillis, 8), 9)).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(594), 9)).timeout(20L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load music time out"))).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS901S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE), 102)).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS581S0100000_17(this, 1)).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS901S0100000_17(this, 883), 102)).doOnError(new AConsumerS97S0100000_9((Function1) new ALambdaS901S0100000_17(this, 884), 102));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public final void LIZJ(Context context, VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = videoPublishEditModel;
        this.LIZJ = context;
        this.LJIIIIZZ = false;
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            if (videoPublishEditModel != null && VideoPublishEditModelExt.LJJJJ(videoPublishEditModel)) {
                aVMusic = null;
            }
            this.LJFF = aVMusic;
        }
    }

    public final Observable LJFF(final long j, final AVMusic aVMusic) {
        String urlKey;
        UrlModel playUrl = aVMusic.playUrl;
        Intrinsics.checkNotNullExpressionValue(playUrl, "playUrl");
        final String strLIZJ = C2259911DQs.LIZJ(playUrl);
        if (this.LJIIJ && strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            ToolsLogUtil.d(C432510Gqs.LIZIZ, "EditMusicStream", "static image use music stream");
            C730780Sen c730780Sen = C730780Sen.LIZ;
            UrlModel urlModel = aVMusic.playUrl;
            if (urlModel != null) {
                urlKey = urlModel.getUrlKey();
            } else {
                urlKey = null;
            }
            String strLJFF = c730780Sen.LJFF(strLIZJ, urlKey);
            if (strLJFF != null && !StringsKt__StringsKt.isBlank(strLJFF)) {
                Observable observableFromCallable = Observable.fromCallable(new Callable() { // from class: X.0SFi
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String urlKey2;
                        String musicId = aVMusic.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                        String str = strLIZJ;
                        str.toString();
                        StickPointMobUtilsKt.LIZ(musicId, str, true, System.currentTimeMillis() - j, true, true, this.LIZ());
                        AVMusic aVMusic2 = aVMusic;
                        C730780Sen c730780Sen2 = C730780Sen.LIZ;
                        String str2 = strLIZJ;
                        UrlModel urlModel2 = aVMusic2.playUrl;
                        if (urlModel2 != null) {
                            urlKey2 = urlModel2.getUrlKey();
                        } else {
                            urlKey2 = null;
                        }
                        return TuplesKt.to(aVMusic2, String.valueOf(c730780Sen2.LJFF(str2, urlKey2)));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
                return observableFromCallable;
            }
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0SAc
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<Pair<AVMusic, String>> it) {
                    UrlModel urlModel2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    C730780Sen c730780Sen2 = C730780Sen.LIZ;
                    String str = strLIZJ;
                    String urlKey2 = null;
                    if (MusicDownloadUseUrlKey.LIZ() && (urlModel2 = aVMusic.playUrl) != null) {
                        urlKey2 = urlModel2.getUrlKey();
                    }
                    final AVMusic aVMusic2 = aVMusic;
                    final long j2 = j;
                    final StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = this;
                    c730780Sen2.LJI(new InterfaceC730810Seq() { // from class: X.0Rj0
                        @Override // X.InterfaceC730810Seq
                        public final void onConnected(String str2) {
                        }

                        @Override // X.InterfaceC730810Seq
                        public final void onProgress(String str2, float f) {
                        }

                        @Override // X.InterfaceC730810Seq
                        public final void onFinished(String str2) {
                            String musicId = aVMusic2.getMusicId();
                            Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                            StickPointMobUtilsKt.LIZ(musicId, String.valueOf(str2), true, System.currentTimeMillis() - j2, true, false, staticImageVideoAutoMusicLoader.LIZ());
                        }

                        @Override // X.InterfaceC730810Seq
                        public final void onOpenResult(String str2, boolean z) {
                            if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && z) {
                                it.onNext(TuplesKt.to(aVMusic2, str2));
                                it.onComplete();
                                booleanRef.element = true;
                                String musicId = aVMusic2.getMusicId();
                                Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                                StickPointMobUtilsKt.LIZJ(musicId, str2, true, System.currentTimeMillis() - j2, true, staticImageVideoAutoMusicLoader.LIZ());
                                return;
                            }
                            it.tryOnError(new Exception("onOpenResult failed"));
                            StickPointMobUtilsKt.LIZIZ(aVMusic2.getMusicId(), String.valueOf(str2), booleanRef.element, System.currentTimeMillis() - j2, true, staticImageVideoAutoMusicLoader.LIZ());
                        }

                        @Override // X.InterfaceC730810Seq
                        public final void onError(String str2, int i, int i2, String str3) {
                            it.tryOnError(new Exception(str3));
                            StickPointMobUtilsKt.LIZIZ(aVMusic2.getMusicId(), String.valueOf(str2), booleanRef.element, System.currentTimeMillis() - j2, true, staticImageVideoAutoMusicLoader.LIZ());
                        }
                    }, str, urlKey2);
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        final String strLJIJJLI = C2268221DjV.LIZ().LJLJLLL().LJIJJLI(aVMusic);
        if (FileUtils.LIZJ(strLJIJJLI) && new File(strLJIJJLI).length() > 0) {
            Observable observableFromCallable2 = Observable.fromCallable(new Callable() { // from class: X.0Rj2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String musicId = aVMusic.getMusicId();
                    Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                    UrlModel playUrl2 = aVMusic.playUrl;
                    Intrinsics.checkNotNullExpressionValue(playUrl2, "playUrl");
                    StickPointMobUtilsKt.LIZ(musicId, String.valueOf(C2259911DQs.LIZJ(playUrl2)), false, System.currentTimeMillis() - j, true, true, this.LIZ());
                    return TuplesKt.to(aVMusic, strLJIJJLI);
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableFromCallable2, "fromCallable(...)");
            return observableFromCallable2;
        }
        Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader$prepareFile$2
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Pair<AVMusic, String>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                final StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = this.LIZ;
                final AVMusic aVMusic2 = aVMusic;
                final long j2 = j;
                final ALambdaS479S0200000_6 aLambdaS479S0200000_6 = new ALambdaS479S0200000_6((ObservableEmitter) it, (ObservableEmitter<Pair<AVMusic, String>>) aVMusic2, (AVMusic) 92);
                final ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(it, (ObservableEmitter<C423120Gbj>) 1075);
                if (staticImageVideoAutoMusicLoader.LIZJ == null) {
                    aLambdaS893S0100000_9.invoke("not init");
                    return;
                }
                C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                Context context = staticImageVideoAutoMusicLoader.LIZJ;
                Intrinsics.checkNotNull(context);
                c1aohLJLJLLL.LJJJLIIL(context, aVMusic2, 6, false, new C1DR4() { // from class: X.0Rj1
                    @Override // X.C1DR4
                    public final void onProgress(int i) {
                    }

                    @Override // X.C1DR4
                    public final void onStart() {
                    }

                    @Override // X.C1DR4
                    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                        aLambdaS479S0200000_6.invoke(musicFile);
                        String musicId = aVMusic2.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                        UrlModel playUrl2 = aVMusic2.playUrl;
                        Intrinsics.checkNotNullExpressionValue(playUrl2, "playUrl");
                        StickPointMobUtilsKt.LIZ(musicId, String.valueOf(C2259911DQs.LIZJ(playUrl2)), false, System.currentTimeMillis() - j2, true, false, staticImageVideoAutoMusicLoader.LIZ());
                    }

                    @Override // X.C1DR4
                    public final void LIZIZ(Integer num, String str) {
                        Function1<String, Unit> function1 = aLambdaS893S0100000_9;
                        if (str == null) {
                            str = "";
                        }
                        function1.invoke(str);
                        String musicId = aVMusic2.getMusicId();
                        UrlModel playUrl2 = aVMusic2.playUrl;
                        Intrinsics.checkNotNullExpressionValue(playUrl2, "playUrl");
                        StickPointMobUtilsKt.LIZIZ(musicId, String.valueOf(C2259911DQs.LIZJ(playUrl2)), false, System.currentTimeMillis() - j2, false, staticImageVideoAutoMusicLoader.LIZ());
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        return observableCreate2;
    }
}
