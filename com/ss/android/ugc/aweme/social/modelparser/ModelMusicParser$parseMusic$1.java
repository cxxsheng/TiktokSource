package com.ss.android.ugc.aweme.social.modelparser;

import X.C1AOH;
import X.C1DWL;
import X.C2259771DQe;
import X.C2268221DjV;
import X.C414940G8r;
import X.C423120Gbj;
import X.C432050Gq8;
import X.C432100GqD;
import X.C432120GqF;
import X.C432150GqI;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.MusicType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class ModelMusicParser$parseMusic$1<T> implements ObservableOnSubscribe {
    public final /* synthetic */ C432120GqF LIZ;

    public ModelMusicParser$parseMusic$1(C432120GqF c432120GqF) {
        this.LIZ = c432120GqF;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C432100GqD> emitter) {
        String strLIZ;
        String musicId;
        MusicConfigStrategy strategy;
        int i;
        UrlModel playUrl;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Music music = this.LIZ.LIZIZ.LJIIJ;
        if (music != null && (playUrl = music.getPlayUrl()) != null) {
            strLIZ = C414940G8r.LIZ(playUrl);
        } else {
            strLIZ = null;
        }
        if (C432050Gq8.LIZJ(strLIZ)) {
            Music music2 = this.LIZ.LIZIZ.LJIIJ;
            if (music2 != null) {
                MusicBuzModel.Companion.getClass();
                this.LIZ.LIZ(C1DWL.LIZ(C2259771DQe.LIZ(music2))).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 622), 63), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 623), 63));
                return;
            }
            return;
        }
        com.ss.ugc.aweme.music.Music musicLIZ = this.LIZ.LIZIZ.LIZ();
        if (musicLIZ != null) {
            musicId = musicLIZ.getMusicId();
        } else {
            musicId = null;
        }
        if (C432050Gq8.LIZJ(musicId)) {
            final C432120GqF c432120GqF = this.LIZ;
            c432120GqF.LIZIZ.LJ = null;
            Observable<T> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.social.modelparser.ModelMusicParser$fetchMusic$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C432100GqD> emitter2) {
                    String musicId2;
                    Intrinsics.checkNotNullParameter(emitter2, "emitter");
                    com.ss.ugc.aweme.music.Music musicLIZ2 = c432120GqF.LIZIZ.LIZ();
                    String musicId3 = null;
                    if (musicLIZ2 != null && (musicId2 = musicLIZ2.getMusicId()) != null && !StringsKt__StringsKt.isBlank(musicId2)) {
                        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                        com.ss.ugc.aweme.music.Music musicLIZ3 = c432120GqF.LIZIZ.LIZ();
                        if (musicLIZ3 != null) {
                            musicId3 = musicLIZ3.getMusicId();
                        }
                        Intrinsics.checkNotNull(musicId3);
                        c1aohLJLJLLL.queryMusicById(musicId3).subscribeOn(Schedulers.io()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(c432120GqF, (C432120GqF) emitter2, (ObservableEmitter<C432100GqD>) 130), 63), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter2, (ObservableEmitter<C423120Gbj>) 620), 63));
                        return;
                    }
                    emitter2.onError(new Throwable("MusicParser.fetchMusic musicId is null or blank"));
                }
            }).subscribeOn(Schedulers.newThread());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            observableSubscribeOn.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 624), 63), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 625), 63));
            return;
        }
        com.ss.ugc.aweme.music.Music musicLIZ2 = this.LIZ.LIZIZ.LIZ();
        if (musicLIZ2 != null) {
            strategy = musicLIZ2.getStrategy();
        } else {
            strategy = null;
        }
        if (strategy == MusicConfigStrategy.Hot) {
            C432120GqF c432120GqF2 = this.LIZ;
            MusicType musicType = c432120GqF2.LIZIZ.LJ;
            if (musicType != null && C432150GqI.LIZ[musicType.ordinal()] == 1) {
                i = 2;
            } else {
                i = 0;
            }
            Observable<T> observableSubscribeOn2 = C2268221DjV.LIZ().LJLJLLL().LJJJJL(i, null, Integer.valueOf(c432120GqF2.LIZIZ.LJIIJJI)).take(1L).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(397), 8)).flatMap(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(c432120GqF2, 621), 8)).timeout(20L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load music time out"))).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn2, "subscribeOn(...)");
            observableSubscribeOn2.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 626), 63), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 627), 63));
            return;
        }
        emitter.onNext(new C432100GqD(null));
        emitter.onComplete();
    }
}
