package com.ss.android.ugc.aweme.social.edit;

import X.C1AOH;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C423120Gbj;
import X.C432030Gq6;
import X.C432040Gq7;
import X.C432050Gq8;
import X.C530450KkS;
import X.InterfaceC1347030l34;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.music.MusicType;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class EditComposerMusicParser$parseMusic$1<T> implements ObservableOnSubscribe {
    public final /* synthetic */ EditComposerMusicParser LIZ;

    public EditComposerMusicParser$parseMusic$1(EditComposerMusicParser editComposerMusicParser) {
        this.LIZ = editComposerMusicParser;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C432040Gq7> emitter) {
        int i;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (C432050Gq8.LIZJ(this.LIZ.LIZIZ.getMusicId())) {
            final EditComposerMusicParser editComposerMusicParser = this.LIZ;
            editComposerMusicParser.LIZIZ.setMusicType(null);
            Observable<T> observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusic$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<C432040Gq7> emitter2) {
                    Intrinsics.checkNotNullParameter(emitter2, "emitter");
                    String musicId = editComposerMusicParser.LIZIZ.getMusicId();
                    if (musicId != null && !StringsKt__StringsKt.isBlank(musicId)) {
                        C1AOH c1aoh = C2317371Fga.LJII;
                        String musicId2 = editComposerMusicParser.LIZIZ.getMusicId();
                        if (musicId2 == null) {
                            musicId2 = new String();
                        }
                        final EditComposerMusicParser editComposerMusicParser2 = editComposerMusicParser;
                        c1aoh.LJIIIIZZ(musicId2, new InterfaceC1347030l34() { // from class: com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusic$1.1
                            @Override // X.InterfaceC1347030l34
                            public final void LIZ(Exception exc) {
                                String message;
                                String message2;
                                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(EditComposerMusicParser.class.getSimpleName());
                                sb.append(" : download music failed ");
                                if (exc != null) {
                                    message = exc.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
                                ObservableEmitter<C432040Gq7> observableEmitter = emitter2;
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
                            public final void LIZIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic r6) {
                                /*
                                    r5 = this;
                                    X.0Tsv r0 = X.C2268221DjV.LIZ()
                                    X.0JWz r0 = r0.getCommerceService()
                                    boolean r0 = r0.shouldUseCommerceMusic()
                                    if (r0 == 0) goto L17
                                    r1 = 0
                                    if (r6 == 0) goto L58
                                    boolean r0 = r6.isCommerceMusic()
                                    if (r0 != 0) goto L18
                                L17:
                                    r1 = 1
                                L18:
                                    if (r6 == 0) goto L58
                                    if (r1 == 0) goto L58
                                    X.1AOH r1 = X.C2317371Fga.LJII
                                    com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser r0 = r1
                                    android.content.Context r0 = r0.LIZ
                                    boolean r0 = r1.LJJJJJ(r6, r0)
                                    if (r0 == 0) goto L58
                                    com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser r0 = r1
                                    io.reactivex.Observable r4 = r0.LIZIZ(r6)
                                    kotlin.jvm.internal.ALambdaS893S0100000_9 r2 = new kotlin.jvm.internal.ALambdaS893S0100000_9
                                    io.reactivex.ObservableEmitter<X.0Gq7> r1 = r2
                                    r0 = 587(0x24b, float:8.23E-43)
                                    r2.<init>(r1, r0)
                                    Y.AConsumerS97S0100000_9 r3 = new Y.AConsumerS97S0100000_9
                                    r0 = 59
                                    r3.<init>(r2, r0)
                                    com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusic$1$1$onLoadMusicSuccess$2 r2 = new com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusic$1$1$onLoadMusicSuccess$2
                                    io.reactivex.ObservableEmitter<X.0Gq7> r0 = r2
                                    r2.<init>()
                                    Y.AConsumerS97S0100000_9 r1 = new Y.AConsumerS97S0100000_9
                                    r0 = 59
                                    r1.<init>(r2, r0)
                                    io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
                                    com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser r0 = r1
                                    io.reactivex.disposables.CompositeDisposable r0 = r0.LIZJ
                                    r0.add(r1)
                                    return
                                L58:
                                    io.reactivex.ObservableEmitter<X.0Gq7> r2 = r2
                                    java.lang.Throwable r1 = new java.lang.Throwable
                                    java.lang.String r0 = "music is null"
                                    r1.<init>(r0)
                                    r2.onError(r1)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.edit.EditComposerMusicParser$fetchMusic$1.AnonymousClass1.LIZIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic):void");
                            }
                        }, null);
                        return;
                    }
                    emitter2.onError(new Throwable("MusicParser.fetchMusic musicId is null or blank"));
                }
            }).subscribeOn(Schedulers.newThread());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            this.LIZ.LIZJ.add(observableSubscribeOn.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 591), 59), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 592), 59)));
            return;
        }
        if (this.LIZ.LIZIZ.getStrategy() == MusicConfigStrategy.Hot) {
            EditComposerMusicParser editComposerMusicParser2 = this.LIZ;
            MusicType musicType = editComposerMusicParser2.LIZIZ.getMusicType();
            if (musicType != null && C432030Gq6.LIZ[musicType.ordinal()] == 1) {
                i = 2;
            } else {
                i = 0;
            }
            Observable<T> observableSubscribeOn2 = C2268221DjV.LIZ().LJLJLLL().LJJJJL(i, null, null).take(1L).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(387), 7)).flatMap(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(editComposerMusicParser2, 588), 7)).timeout(20L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load music time out"))).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn2, "subscribeOn(...)");
            this.LIZ.LIZJ.add(observableSubscribeOn2.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 593), 59), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 594), 59)));
            return;
        }
        emitter.onNext(new C432040Gq7(null));
        emitter.onComplete();
    }
}
