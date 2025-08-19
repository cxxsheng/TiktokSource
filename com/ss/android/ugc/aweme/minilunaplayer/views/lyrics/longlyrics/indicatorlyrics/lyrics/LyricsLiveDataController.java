package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics;

import X.AbstractC2194381Anh;
import X.AbstractC2198651Aua;
import X.AbstractC2198771Aum;
import X.C1900440zRf;
import X.C2193521AmJ;
import X.C2194581Ao1;
import X.C2194621Ao5;
import X.C2198381Au9;
import X.C2198601AuV;
import X.C2198611AuW;
import X.C2198641AuZ;
import X.InterfaceC2199061AvF;
import X.InterfaceC2255908lu;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.lyric.LyricsEmptyError;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricExtKt;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.SentenceType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.LyricsLiveDataController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.data.UpdateLyricsMethod;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LyricViewType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LyricsLiveDataController extends AbstractC2198651Aua<C2198611AuW> implements InterfaceC2255908lu {
    public static final /* synthetic */ int q = 0;
    public final MutableLiveData<Boolean> c;
    public AbstractC2194381Anh d;
    public final C2198601AuV e;
    public CopyOnWriteArrayList<AbstractC2198771Aum> f;
    public Integer g;
    public Integer h;
    public volatile boolean i;
    public volatile boolean j;
    public Disposable k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public LongLyricsTheme f11284m;
    public boolean n;
    public boolean o;
    public TrackPlayable p;

    @Override // X.InterfaceC2255908lu
    public void onReceiveFirstMoveEvent() {
        if (this.f == null) {
            return;
        }
        this.j = false;
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1AuV] */
    public LyricsLiveDataController() {
        super(null);
        this.c = new MutableLiveData<>();
        this.e = new InterfaceC2199061AvF() { // from class: X.1AuV
            @Override // X.InterfaceC2199061AvF
            public final void onBufferingUpdate(float f) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onCompletion() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackTimeChanged(long j) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPrepare() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPrepared() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onVideoSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC2199061AvF
            public final void onError(C2195581Apd errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onLoadStateChanged(LoadingState loadingState) {
                Intrinsics.checkNotNullParameter(loadingState, "loadingState");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlayableChanged(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackStateChanged(PlaybackState currentState) {
                Intrinsics.checkNotNullParameter(currentState, "currentState");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlayerInfoSet(IPlayable playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
            }

            @Override // X.InterfaceC2199061AvF
            public final void onPlaybackTimeChangedFast(long j) {
                LyricsLiveDataController lyricsLiveDataController = this.a;
                long jLJI = j + lyricsLiveDataController.LJI();
                if (!lyricsLiveDataController.o) {
                    if (lyricsLiveDataController.n) {
                        lyricsLiveDataController.n = false;
                    } else {
                        if (lyricsLiveDataController.i) {
                            return;
                        }
                        lyricsLiveDataController.LJII((int) jLJI, UpdateLyricsMethod.PLAYER);
                    }
                }
            }

            @Override // X.InterfaceC2199061AvF
            public final void onSeekStateChanged(SeekState seekState) {
                long jLongValue;
                Long lLJIIIIZZ;
                Intrinsics.checkNotNullParameter(seekState, "seekState");
                int i = C1364570lVM.LIZ[seekState.ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LyricsLiveDataController lyricsLiveDataController = this.a;
                    Disposable disposable = lyricsLiveDataController.k;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    lyricsLiveDataController.j = true;
                    lyricsLiveDataController.n = true;
                    AbstractC2194381Anh abstractC2194381Anh = lyricsLiveDataController.d;
                    if (abstractC2194381Anh != null && (lLJIIIIZZ = abstractC2194381Anh.LJIIIIZZ()) != null) {
                        jLongValue = lLJIIIIZZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    lyricsLiveDataController.LJII((int) (jLongValue + lyricsLiveDataController.LJI()), UpdateLyricsMethod.SEEK_COMPLETE);
                    lyricsLiveDataController.i = false;
                    return;
                }
                this.a.i = true;
            }
        };
        this.j = true;
        this.f11284m = LongLyricsTheme.f11286J;
    }

    @Override // X.AbstractC2198651Aua
    public final void LIZ() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        AbstractC2194381Anh abstractC2194381Anh = this.d;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJII(this.e);
        }
        super.LIZ();
    }

    public final long LJI() {
        MDLunaDataSource mDLunaDataSource;
        AbstractC2194381Anh abstractC2194381Anh = this.d;
        C2194581Ao1 current = null;
        if (abstractC2194381Anh != null) {
            current = abstractC2194381Anh.getCurrent();
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            return C2193521AmJ.LIZIZ(mDLunaDataSource);
        }
        return 0L;
    }

    public final List<AbstractC2198771Aum> LIZLLL() {
        CopyOnWriteArrayList<AbstractC2198771Aum> copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        CopyOnWriteArrayList<AbstractC2198771Aum> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
        Iterator<AbstractC2198771Aum> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            copyOnWriteArrayList2.add(it.next().LIZLLL());
        }
        this.f = copyOnWriteArrayList2;
        return copyOnWriteArrayList2;
    }

    @Override // X.InterfaceC2255908lu
    public void onReceiveUpEvent() {
        if (this.f11284m.I < 0) {
            return;
        }
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = Observable.timer(this.f11284m.I, TimeUnit.SECONDS).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 569), 101), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 570), 101));
    }

    public final void LJII(int i, UpdateLyricsMethod updateLyricsMethod) {
        Integer numLJFF = LJFF(Integer.valueOf(i), this.f);
        if (!Intrinsics.areEqual(numLJFF, this.g)) {
            this.g = numLJFF;
            if (updateLyricsMethod == UpdateLyricsMethod.PLAYER) {
                updateLyricsMethod = UpdateLyricsMethod.PLAYING_LYRIC_VIEW_INDEX_CHANGED;
            }
        }
        List<AbstractC2198771Aum> listLIZLLL = LIZLLL();
        if (listLIZLLL == null) {
            return;
        }
        LJIIIIZZ(i, listLIZLLL);
        C2198611AuW c2198611AuW = new C2198611AuW(listLIZLLL, numLJFF, this.j, updateLyricsMethod);
        if (updateLyricsMethod == UpdateLyricsMethod.PLAYING_LYRIC_VIEW_INDEX_CHANGED) {
            RxJavaExtensionKt.LIZLLL(new ALambdaS571S0200000_46(this, c2198611AuW, 76));
        } else {
            LIZIZ(c2198611AuW);
        }
    }

    public final void LJIIIIZZ(long j, List list) {
        boolean z;
        Integer num = this.g;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractC2198771Aum abstractC2198771Aum = (AbstractC2198771Aum) obj;
            if (abstractC2198771Aum instanceof C2198641AuZ) {
                C2198641AuZ c2198641AuZ = (C2198641AuZ) abstractC2198771Aum;
                if (num != null && i == num.intValue()) {
                    z = true;
                } else {
                    z = false;
                }
                c2198641AuZ.LJIIIIZZ = z;
                c2198641AuZ.LJIIJJI = j;
            }
            i = i2;
        }
    }

    public final TextView LIZJ(Sentence sentence, boolean z) {
        TextView textView = new TextView(AppContextManager.INSTANCE.getApplicationContext(), null, R.style.__res_0x7f1209e5);
        textView.setText(sentence.a);
        if (z) {
            textView.setTextAppearance(textView.getContext(), R.style.__res_0x7f1209e4);
            textView.setTextSize(0, this.f11284m.f);
            LongLyricsTheme longLyricsTheme = this.f11284m;
            textView.setPadding(longLyricsTheme.o + longLyricsTheme.q, 0, longLyricsTheme.p + longLyricsTheme.s, longLyricsTheme.f11287m + longLyricsTheme.r);
            return textView;
        }
        textView.setTextAppearance(textView.getContext(), R.style.__res_0x7f1209e5);
        textView.setTextSize(0, this.f11284m.d);
        LongLyricsTheme longLyricsTheme2 = this.f11284m;
        textView.setPadding(longLyricsTheme2.o + longLyricsTheme2.q, longLyricsTheme2.f11287m + longLyricsTheme2.r, longLyricsTheme2.p + longLyricsTheme2.s, longLyricsTheme2.n + longLyricsTheme2.f11288t);
        return textView;
    }

    public final Integer LJFF(Integer num, List list) {
        C2198641AuZ c2198641AuZ;
        Integer numLIZLLL;
        AbstractC2194381Anh abstractC2194381Anh;
        Long lLJIIIIZZ;
        if (this.o) {
            return null;
        }
        if (num == null && ((abstractC2194381Anh = this.d) == null || (lLJIIIIZZ = abstractC2194381Anh.LJIIIIZZ()) == null || (num = Integer.valueOf(((int) lLJIIIIZZ.longValue()) + ((int) LJI()))) == null)) {
            return null;
        }
        int iIntValue = num.intValue();
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        int playDuration = 0;
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next() instanceof C2198641AuZ) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (!(orNull instanceof C2198641AuZ) || (c2198641AuZ = (C2198641AuZ) orNull) == null) {
            return null;
        }
        long j = iIntValue;
        if (j < c2198641AuZ.LJ.b) {
            return Integer.valueOf(i);
        }
        Iterator it2 = list.iterator();
        int i2 = 0;
        while (true) {
            if (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AbstractC2198771Aum abstractC2198771Aum = (AbstractC2198771Aum) next;
                if ((abstractC2198771Aum instanceof C2198641AuZ) && (numLIZLLL = LyricExtKt.LIZLLL(((C2198641AuZ) abstractC2198771Aum).LJ, i2, j)) != null) {
                    break;
                }
                i2 = i3;
            } else {
                numLIZLLL = null;
                break;
            }
        }
        if ((!list.isEmpty()) && numLIZLLL == null) {
            TrackPlayable trackPlayable = this.p;
            if (trackPlayable != null) {
                playDuration = trackPlayable.getPlayDuration();
            }
            if (playDuration >= iIntValue) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof C2198641AuZ) {
                        arrayList.add(obj);
                    }
                }
                int iIndexOf = list.indexOf(CollectionsKt___CollectionsKt.last((List) arrayList));
                if (iIndexOf <= 0) {
                    return null;
                }
                return Integer.valueOf(iIndexOf);
            }
        }
        return numLIZLLL;
    }

    @Override // X.InterfaceC2255908lu
    public final void y70(final Integer num, Integer num2) {
        AbstractC2194381Anh abstractC2194381Anh;
        C2194581Ao1 current;
        final TrackPlayable trackPlayableLIZIZ;
        if (num != null && num.intValue() != 0 && num2 != null && num2.intValue() != 0 && this.d != null && num.intValue() != 0 && num2.intValue() != 0 && (abstractC2194381Anh = this.d) != null && (current = abstractC2194381Anh.getCurrent()) != null && (trackPlayableLIZIZ = C2194621Ao5.LIZIZ(current)) != null) {
            this.p = trackPlayableLIZIZ;
            Disposable disposableSubscribe = C2198381Au9.LIZ(trackPlayableLIZIZ).observeOn(Schedulers.computation()).map(new AFunctionS477S0100000_46(new ALambdaS268S0300000_46(this, num, num2, 28), 29)).onErrorResumeNext(new Function() { // from class: X.1AuR
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    Throwable it = (Throwable) obj;
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.a.o = true;
                    if (it instanceof LyricsEmptyError) {
                        ArrayList arrayList = null;
                        List<Sentence> listLIZ = LyricExtKt.LIZ(trackPlayableLIZIZ, null);
                        if (listLIZ != null) {
                            LyricsLiveDataController lyricsLiveDataController = this.a;
                            Integer num3 = num;
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                            int i = 0;
                            for (T t2 : listLIZ) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                arrayList.add(lyricsLiveDataController.LJ(num3.intValue(), (Sentence) t2, SentenceType.LYRIC_SONG_MAKER, null, i));
                                i = i2;
                            }
                        }
                        Observable observableJust = Observable.just(arrayList);
                        Intrinsics.checkNotNull(observableJust);
                        return observableJust;
                    }
                    Observable observableError = Observable.error(it);
                    Intrinsics.checkNotNull(observableError);
                    return observableError;
                }
            }).observeOn(Schedulers.io()).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(this, 567), 29)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 568), 101), new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(206), 101));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            CompositeDisposable compositeDisposable = this.b;
            Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
            compositeDisposable.add(disposableSubscribe);
        }
    }

    public final C2198641AuZ LJ(int i, Sentence sentence, SentenceType sentenceType, Sentence sentence2, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
        int iLIZLLL = 0;
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        TextView textViewLIZJ = LIZJ(sentence, false);
        textViewLIZJ.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        if (sentence2 != null && !Intrinsics.areEqual(sentence2.a, sentence.a)) {
            TextView textViewLIZJ2 = LIZJ(sentence2, true);
            textViewLIZJ2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070902) + textViewLIZJ2.getMeasuredHeight();
        }
        return new C2198641AuZ(LyricViewType.LYRIC_VIEW, textViewLIZJ.getMeasuredHeight() + iLIZLLL, -1, sentence, sentenceType, sentence2, null, false, i2, null, 0L);
    }
}
