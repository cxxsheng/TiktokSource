package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C02XT;
import android.graphics.Bitmap;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.subjects.ReplaySubject;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class VideoCoverDataSource {
    public final C02XT LIZ;
    public ReplaySubject<Pair<Integer, Bitmap>> LIZIZ;
    public boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Lazy LJFF;

    public Observable<Pair<Integer, Bitmap>> LIZIZ() {
        Object value = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Observable) value;
    }

    public final ReplaySubject LIZ() {
        if (!this.LIZJ) {
            LIZIZ().subscribe(this.LIZIZ);
            this.LIZJ = true;
        }
        return this.LIZIZ;
    }

    public VideoCoverDataSource(C02XT generator, final int i, final int i2, final int i3) {
        Intrinsics.checkNotNullParameter(generator, "generator");
        this.LIZ = generator;
        ReplaySubject<Pair<Integer, Bitmap>> replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        this.LIZIZ = replaySubjectCreate;
        this.LIZLLL = i3;
        this.LJ = i;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<Observable<Pair<? extends Integer, ? extends Bitmap>>>() { // from class: com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource$sourceObservable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Observable<Pair<? extends Integer, ? extends Bitmap>> invoke() {
                final VideoCoverDataSource videoCoverDataSource = this.this$0;
                final int i4 = i;
                final int i5 = i2;
                final int i6 = i3;
                return Observable.create(new ObservableOnSubscribe() { // from class: X.02XS
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<Pair<Integer, Bitmap>> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        final AtomicInteger atomicInteger = new AtomicInteger();
                        C02XT c02xt = videoCoverDataSource.LIZ;
                        int i7 = i4;
                        int i8 = i5;
                        final int i9 = i6;
                        c02xt.LIZ(i7, i8, new C02XW() { // from class: X.02XP
                            @Override // X.C02XW
                            public final void LIZ(int i10, Bitmap bitmap) {
                                emitter.onNext(new Pair<>(Integer.valueOf(i10), bitmap));
                                if (atomicInteger.incrementAndGet() == i9) {
                                    emitter.onComplete();
                                }
                            }
                        });
                    }
                });
            }
        });
    }
}
