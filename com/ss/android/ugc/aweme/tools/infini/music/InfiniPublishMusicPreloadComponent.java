package com.ss.android.ugc.aweme.tools.infini.music;

import X.AbstractC720850S9g;
import X.AbstractC722690SGi;
import X.C0RPY;
import X.C0RQS;
import X.C0SG1;
import X.C0SG2;
import X.C0SG5;
import X.C0SH7;
import X.C1AOH;
import X.C1DR4;
import X.C1G59;
import X.C2259911DQs;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C423120Gbj;
import X.C432510Gqs;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C689040Qtf;
import X.C720860S9h;
import X.C720890S9k;
import X.C722500SFp;
import X.C722540SFt;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import Y.ACallableS2S1100000_6;
import Y.AConsumerS104S0100000_17;
import Y.AFunctionS450S0100000_17;
import Y.AObjectS282S0100000_9;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectLegacyKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPublishMusicPreloadComponent extends LogicComponent<InfiniMusicPreloadApi> implements InfiniMusicPreloadApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer a;
    public final Function1<C0RPY, Unit> b;
    public final InfiniPublishMusicPreloadComponent c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final Lazy g;
    public final C0RPY h;
    public final String i;
    public final C680150QfK j;
    public InterfaceC756950Tfu k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public long f13421m;
    public final Function3<AVMusic, Boolean, AbstractC722690SGi, Unit> n;
    public final MutableLiveData<C722540SFt> o;
    public final MutableLiveData<C722540SFt> p;
    public AbstractC720850S9g q;

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void KM0() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void eC0(AVMusic aVMusic) {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final AbstractC720850S9g Ve1() {
        return this.q;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final MutableLiveData kX() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final MutableLiveData tF() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void EU() {
        this.k = InfiniProjectLegacyKt.LIZ(getCreationData(), null);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.j.getValue(this, r[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.l.clear();
    }

    public final InfiniAudioModel s0() {
        return getCreationData().getEditorData().getAudioData();
    }

    public final C0SH7 t0() {
        return (C0SH7) this.d.getValue(this, r[0]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void m0() {
        C722540SFt value = this.o.getValue();
        if (value != null && value.LIZ == InfiniMusicPreloadApi.LoadState.LOADING) {
            this.o.setValue(new C722540SFt(InfiniMusicPreloadApi.LoadState.CANCEL, null, null, 6));
        }
        this.l.clear();
    }

    public final Observable<List<AVMusic>> u0() {
        HashMap<String, String> map = new HashMap<>();
        map.put("content_type", CreationReviewerExtKt.LJJIL(getCreationData()));
        map.put("channel_id", "101");
        map.put("creation_id", getCreationData().getEditContextModel().getCreationId());
        return C2268221DjV.LIZ().LJLJLLL().LJIILL(map, true, null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPublishMusicPreloadComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPublishMusicPreloadComponent.class, "infiniDealerApi", "getInfiniDealerApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPublishMusicPreloadComponent.class, "infiniSaveDraftApi", "getInfiniSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPublishMusicPreloadComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void lM0() {
        CompositeDisposable compositeDisposable = this.l;
        IAIChooseMusicManager iAIChooseMusicManagerLJJIII = MusicServiceV2Impl.LIZJ().LJJIII();
        long playDuration = t0().getPlayDuration();
        String strLJJIL = CreationReviewerExtKt.LJJIL(getCreationData());
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        compositeDisposable.add(IAIChooseMusicManager.DefaultImpls.getMusicListWithCurState$default(iAIChooseMusicManagerLJJIII, playDuration, true, strLJJIL, creationId, null, false, null, 112, null).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 531), 19)));
        lu(this.q.LIZ(C720860S9h.LIZIZ));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Observable map;
        AbstractC722690SGi abstractC722690SGi;
        super.onCreate();
        this.k = InfiniProjectLegacyKt.LIZ(getCreationData(), null);
        final Function3<AVMusic, Boolean, AbstractC722690SGi, Unit> function3 = this.n;
        final AVMusic music = s0().getMusic();
        final boolean zFromDraft = getCreationData().fromDraft();
        if (music != null) {
            if (getCreationData().getEditContextModel().getRecordMode() != 0 && !zFromDraft) {
                if (getCreationData().getEditContextModel().getRecordMode() == 1) {
                    InterfaceC756950Tfu interfaceC756950Tfu = this.k;
                    if (interfaceC756950Tfu != null) {
                        interfaceC756950Tfu.LJIIJ(null, C0SG2.LIZ);
                    }
                    this.o.setValue(C722500SFp.LIZ(new Exception("game mode")));
                }
            } else if (s0().getMusicFilePath().length() != 0 && FileUtils.LIZJ(s0().getMusicFilePath())) {
                Boolean bool = Boolean.TRUE;
                if (zFromDraft) {
                    abstractC722690SGi = C0SG1.LIZ;
                } else {
                    abstractC722690SGi = C0SG5.LIZ;
                }
                function3.invoke(music, bool, abstractC722690SGi);
            } else {
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download when init : [name]:");
                sb.append(music.getName());
                C1G59.LIZJ(c432510Gqs, StringBuilderCache.release(sb));
                this.o.setValue(C722500SFp.LIZIZ());
                ((C0RQS) this.g.getValue()).LJJJLIIL(C2274291DtI.LJFF(this), music, 6, true, new C1DR4() { // from class: X.0SFo
                    @Override // X.C1DR4
                    public final void onProgress(int i) {
                    }

                    @Override // X.C1DR4
                    public final void onStart() {
                    }

                    @Override // X.C1DR4
                    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                        AbstractC722690SGi abstractC722690SGi2;
                        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                        Function3<AVMusic, Boolean, AbstractC722690SGi, Unit> function32 = function3;
                        AVMusic aVMusic = music;
                        aVMusic.path = musicFile;
                        aVMusic.duration = C721060SAb.LIZ(aVMusic, musicFile);
                        Boolean bool2 = Boolean.TRUE;
                        if (zFromDraft) {
                            abstractC722690SGi2 = C0SG1.LIZ;
                        } else {
                            abstractC722690SGi2 = C0SG5.LIZ;
                        }
                        function32.invoke(aVMusic, bool2, abstractC722690SGi2);
                    }

                    @Override // X.C1DR4
                    public final void LIZIZ(Integer num, String str) {
                        InterfaceC756950Tfu interfaceC756950Tfu2 = this.k;
                        if (interfaceC756950Tfu2 != null) {
                            interfaceC756950Tfu2.LJIIJ(null, C0SG2.LIZ);
                        }
                        this.o.setValue(C722500SFp.LIZ(new Exception(str)));
                    }
                });
            }
        } else {
            String autoLoadMusicId = s0().getAutoLoadMusicId();
            if (autoLoadMusicId != null && autoLoadMusicId.length() != 0 && !zFromDraft) {
                String autoLoadMusicId2 = s0().getAutoLoadMusicId();
                if (autoLoadMusicId2 == null) {
                    autoLoadMusicId2 = "";
                }
                CompositeDisposable compositeDisposable = this.l;
                if (Intrinsics.areEqual(autoLoadMusicId2, "AUTO_LOAD_FIRST")) {
                    getCreationData().getEditorData().getAudioData().getMusicModel().setMusicRecTypeAutoLoad(0);
                    map = u0().take(1L).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(555), 5));
                } else {
                    map = ((C1AOH) this.g.getValue()).LJJI(autoLoadMusicId2).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(556), 5));
                }
                compositeDisposable.add(map.flatMap(new AFunctionS450S0100000_17(new ALambdaS901S0100000_17(this, 528), 5)).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(557), 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 529), 19)).doOnError(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 530), 19)).subscribe(new AConsumerS104S0100000_17(new ALambdaS490S0200000_17(this, (InfiniPublishMusicPreloadComponent) function3, (Function3<? super AVMusic, ? super Boolean, ? super AbstractC722690SGi, Unit>) 326), 19), new AConsumerS104S0100000_17(new ALambdaS893S0100000_9(this, 972), 19)));
            } else {
                this.o.setValue(C722500SFp.LIZ(new Exception()));
            }
        }
        C689040Qtf<Boolean> c689040Qtf = this.h.LIZIZ;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS282S0100000_9(this, 51));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void JT(String targetId) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final void lu(AbstractC720850S9g abstractC720850S9g) {
        Intrinsics.checkNotNullParameter(abstractC720850S9g, "<set-?>");
        this.q = abstractC720850S9g;
    }

    public final Observable<Pair<AVMusic, String>> x0(final AVMusic aVMusic) {
        UrlModel playUrl = aVMusic.playUrl;
        Intrinsics.checkNotNullExpressionValue(playUrl, "playUrl");
        C2259911DQs.LIZJ(playUrl);
        String strLJIJJLI = C2268221DjV.LIZ().LJLJLLL().LJIJJLI(aVMusic);
        if (FileUtils.LIZJ(strLJIJJLI) && new File(strLJIJJLI).length() > 0) {
            Observable<Pair<AVMusic, String>> observableFromCallable = Observable.fromCallable(new ACallableS2S1100000_6(aVMusic, strLJIJJLI, 1));
            Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
            return observableFromCallable;
        }
        Observable<Pair<AVMusic, String>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniPublishMusicPreloadComponent$prepareFile$2
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Pair<AVMusic, String>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InfiniPublishMusicPreloadComponent infiniPublishMusicPreloadComponent = this.LIZ;
                AVMusic aVMusic2 = aVMusic;
                final ALambdaS479S0200000_6 aLambdaS479S0200000_6 = new ALambdaS479S0200000_6((ObservableEmitter) it, (ObservableEmitter<Pair<AVMusic, String>>) aVMusic2, (AVMusic) 91);
                final ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(it, (ObservableEmitter<C423120Gbj>) 973);
                infiniPublishMusicPreloadComponent.getClass();
                C2268221DjV.LIZ().LJLJLLL().LJJJLIIL(C2274291DtI.LJFF(infiniPublishMusicPreloadComponent), aVMusic2, 6, false, new C1DR4() { // from class: X.0GbA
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
                    }

                    @Override // X.C1DR4
                    public final void LIZIZ(Integer num, String str) {
                        Function1<String, Unit> function1 = aLambdaS893S0100000_9;
                        if (str == null) {
                            str = "";
                        }
                        function1.invoke(str);
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public InfiniPublishMusicPreloadComponent(Function1 function1, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = function1;
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(786));
        C0RPY c0rpy = new C0RPY(null);
        this.h = c0rpy;
        this.i = "InfiniPublishMusicPreloadComponent";
        function1.invoke(c0rpy);
        this.j = C680170QfM.LIZ(diContainer, CreationData.class);
        this.l = new CompositeDisposable();
        this.n = new ALambdaS1004S0100000_17(this, 4);
        InfiniMusicPreloadApi.LoadState loadState = InfiniMusicPreloadApi.LoadState.IDLE;
        this.o = new MutableLiveData<>(new C722540SFt(loadState, null, null, 6));
        this.p = new MutableLiveData<>(new C722540SFt(loadState, null, null, 6));
        this.q = C720890S9k.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi
    public final Observable<AVMusic> Qp0(String targetId, String str) {
        Observable map;
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        if (Intrinsics.areEqual(targetId, "AUTO_LOAD_FIRST")) {
            getCreationData().getEditorData().getAudioData().getMusicModel().setMusicRecTypeAutoLoad(0);
            map = u0().take(1L).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(552), 5));
        } else {
            map = ((C1AOH) this.g.getValue()).LJJI(targetId).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(553), 5));
        }
        Observable<AVMusic> observableObserveOn = map.flatMap(new AFunctionS450S0100000_17(new ALambdaS901S0100000_17(this, 526), 5)).map(new AFunctionS450S0100000_17(AFLambdaS362S0000000_9.get$arr$(554), 5)).timeout(20L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load music time out"))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
