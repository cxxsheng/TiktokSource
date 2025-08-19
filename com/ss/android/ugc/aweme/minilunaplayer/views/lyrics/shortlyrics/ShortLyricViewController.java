package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.shortlyrics;

import X.C2193561AmN;
import X.C2193771Ami;
import X.C2193971An2;
import X.C2193981An3;
import X.C2193991An4;
import X.C2194531Anw;
import X.C2198221Att;
import X.C2198251Atw;
import X.C2198281Atz;
import X.C2198381Au9;
import X.InterfaceC2193811Amm;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import android.os.SystemClock;
import androidx.collection.RenamedLruCache;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCommercializationAB;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricExtKt;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricsStatus;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.UpdateLyricsMethod;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS156S0110000_46;
import kotlin.jvm.internal.ALambdaS50S0200100_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class ShortLyricViewController {
    public final InterfaceC2193811Amm LIZ;
    public TrackPlayable LIZIZ;
    public Integer LIZJ;
    public volatile List<C2193991An4> LIZLLL;
    public final MutableLiveData<C2193971An2> LJ;
    public final MutableLiveData LJFF;
    public final MutableLiveData<Boolean> LJI;
    public final MutableLiveData LJII;
    public volatile boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;

    public final long LJFF() {
        Long startMs;
        TrackPlayable trackPlayable = this.LIZIZ;
        if (trackPlayable == null) {
            return 0L;
        }
        if (C2194531Anw.LJIJJ(trackPlayable)) {
            startMs = trackPlayable.getLunaPreviewInfoStruct().getStartMs();
        } else {
            startMs = 0L;
        }
        if (startMs == null) {
            return 0L;
        }
        return startMs.longValue();
    }

    public final void LJII(C2193971An2 c2193971An2) {
        ToolsExtKt.runInUIThread(new ALambdaS571S0200000_46(this, c2193971An2, 77));
    }

    public final void LJIIIIZZ(int i) {
        List<C2193991An4> list = this.LIZLLL;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((C2193981An3) it.next()).LIZLLL = i;
        }
    }

    public ShortLyricViewController(InterfaceC2193811Amm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        MutableLiveData<C2193971An2> mutableLiveData = new MutableLiveData<>();
        this.LJ = mutableLiveData;
        this.LJFF = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.TRUE);
        this.LJI = mutableLiveData2;
        this.LJII = mutableLiveData2;
        LunaCommercializationAB.LIZ();
        C2193561AmN c2193561AmN = C2193561AmN.LJI;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(407));
        this.LJIIJJI = true;
    }

    public final C2198251Atw<C2193971An2> LIZIZ(List<C2193991An4> list) {
        int iLJIIJ;
        Integer numLJIIL;
        TrackPlayable trackPlayable = this.LIZIZ;
        if (trackPlayable == null) {
            return new C2198251Atw<>(null);
        }
        LyricsStatus lyricsStatusLIZIZ = LyricExtKt.LIZIZ(trackPlayable);
        Integer numLJIIJJI = this.LIZ.LJIIJJI();
        if (this.LIZ.LJFF() && numLJIIJJI != null) {
            iLJIIJ = numLJIIJJI.intValue() + ((int) LJFF());
        } else {
            iLJIIJ = C2194531Anw.LJIIJ(trackPlayable);
        }
        int iIntValue = 0;
        if ((!this.LIZ.LJFF() || this.LJIIJJI) && ((numLJIIJJI == null || numLJIIJJI.intValue() <= 0) && (numLJIIL = this.LIZ.LJIIL(trackPlayable)) != null)) {
            iLJIIJ = numLJIIL.intValue();
        }
        this.LIZLLL = list;
        this.LIZJ = LJ(iLJIIJ, trackPlayable);
        if (numLJIIJJI != null) {
            iIntValue = numLJIIJJI.intValue();
        }
        LJIIIIZZ(iIntValue);
        return new C2198251Atw<>(new C2193971An2(lyricsStatusLIZIZ, list, this.LIZJ, UpdateLyricsMethod.INIT));
    }

    public final void LIZ(TrackPlayable trackPlayable) throws JSONException {
        LyricsStatus lyricsStatusLIZIZ;
        if (trackPlayable == null) {
            ToolsExtKt.runInUIThread(new ALambdaS156S0110000_46(this, false, 3));
            return;
        }
        C2193771Ami c2193771Ami = C2193771Ami.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortLyricViewController#bindViewData, playable: ");
        sb.append(trackPlayable);
        sb.append(", isLyricsLoading: ");
        sb.append(LyricExtKt.LJ(trackPlayable.getTrack()));
        c2193771Ami.LIZJ(StringBuilderCache.release(sb), null);
        this.LIZIZ = trackPlayable;
        if (LyricExtKt.LJ(trackPlayable.getTrack())) {
            ToolsExtKt.runInUIThread(new ALambdaS156S0110000_46(this, false, 3));
            return;
        }
        this.LIZLLL = null;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ShortLyricViewController#initLyricsView, trackPlayable: ");
        sb2.append(trackPlayable);
        sb2.append(", trackPlayable: ");
        sb2.append(trackPlayable);
        sb2.append(",lyricsStatus: ");
        sb2.append(LyricExtKt.LIZIZ(trackPlayable));
        sb2.append(",lyricViewsData: ");
        sb2.append(this.LIZLLL);
        c2193771Ami.LIZJ(StringBuilderCache.release(sb2), null);
        if (Intrinsics.areEqual(this.LIZIZ, trackPlayable) && this.LIZLLL == null && (lyricsStatusLIZIZ = LyricExtKt.LIZIZ(trackPlayable)) != LyricsStatus.LOADING) {
            if (lyricsStatusLIZIZ != LyricsStatus.NO_LYRICS && lyricsStatusLIZIZ != LyricsStatus.INSTRUMENTAL) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                RenamedLruCache<String, C2198281Atz> renamedLruCache = C2198381Au9.LIZ;
                C2198281Atz c2198281Atz = C2198381Au9.LIZ.get(trackPlayable.getPlayableId());
                if (c2198281Atz != null) {
                    C2193971An2 c2193971An2 = LIZIZ(LIZJ(trackPlayable, c2198281Atz)).LIZ;
                    if (c2193971An2 == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ShortLyricViewController#initLyricsViewWhenHasLyrics, lyricsRepo == null, ");
                        sb3.append(trackPlayable);
                        c2193771Ami.LIZJ(StringBuilderCache.release(sb3), null);
                        return;
                    }
                    if (!Intrinsics.areEqual(this.LIZIZ, trackPlayable)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ShortLyricViewController#initLyricsViewWhenHasLyrics: trackPlayable changed, trackPlayable: ");
                        sb4.append(trackPlayable);
                        c2193771Ami.LIZJ(StringBuilderCache.release(sb4), null);
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("ShortLyricViewController#initLyricsViewWhenHasLyrics: success, trackPlayable: ");
                    sb5.append(trackPlayable);
                    sb5.append(",lyricStatus: ");
                    sb5.append(c2193971An2.LIZ);
                    sb5.append(", duration: ");
                    sb5.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    c2193771Ami.LIZJ(StringBuilderCache.release(sb5), null);
                    LJII(c2193971An2);
                    return;
                }
                ((CompositeDisposable) this.LJIIJ.getValue()).add(C2198381Au9.LIZ(trackPlayable).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(this, trackPlayable, 124), 30)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(this, 573), 30)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS50S0200100_46(this, trackPlayable, jElapsedRealtime, 4), 102), new AConsumerS133S0100000_46((Function1) new ALambdaS50S0200100_46(trackPlayable, jElapsedRealtime, this, 5), 102)));
                return;
            }
            LJI(trackPlayable, UpdateLyricsMethod.INIT);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("ShortLyricViewController#initLyricsView: needUpdateLyricEmpty ");
            sb6.append(trackPlayable);
            sb6.append(" lyricStatus ");
            sb6.append(lyricsStatusLIZIZ);
            c2193771Ami.LIZJ(StringBuilderCache.release(sb6), null);
        }
    }

    public final void LJI(TrackPlayable trackPlayable, UpdateLyricsMethod updateLyricsMethod) {
        List<Sentence> listLIZ = LyricExtKt.LIZ(trackPlayable, null);
        ArrayList arrayList = new ArrayList();
        if (listLIZ != null) {
            int i = 0;
            for (Object obj : listLIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.addAll(LIZLLL((Sentence) obj, i));
                i = i2;
            }
        }
        this.LIZLLL = arrayList;
        LJII(new C2193971An2(LyricExtKt.LIZIZ(trackPlayable), this.LIZLLL, 0, updateLyricsMethod));
    }

    public static List LIZJ(TrackPlayable trackPlayable, C2198281Atz c2198281Atz) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        C2198221Att c2198221Att = c2198281Atz.LIZ;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<Sentence> list = c2198221Att.LIZ;
        if (list != null) {
            arrayList2.addAll(list);
        }
        arrayList2.addAll(c2198221Att.LIZIZ);
        List<Sentence> list2 = c2198221Att.LIZJ;
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList3.add(Boolean.valueOf(arrayList.addAll(LIZLLL((Sentence) next, i))));
            i = i2;
        }
        C2193771Ami c2193771Ami = C2193771Ami.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortLyricViewController#convertMixedLyricsToLyricViewsDataList: id ");
        sb.append(trackPlayable.getTrack().getId());
        sb.append(" songMakerSentences size ");
        List<Sentence> list3 = c2198221Att.LIZ;
        if (list3 != null) {
            numValueOf = Integer.valueOf(list3.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",lyricStruct size ");
        sb.append(c2198221Att.LIZIZ.size());
        sb.append(",contributorSentences size ");
        List<Sentence> list4 = c2198221Att.LIZJ;
        if (list4 != null) {
            numValueOf2 = Integer.valueOf(list4.size());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        c2193771Ami.LIZJ(StringBuilderCache.release(sb), null);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d7  */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZLLL(com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence r21, final int r22) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.shortlyrics.ShortLyricViewController.LIZLLL(com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence, int):java.util.List");
    }

    public final Integer LJ(int i, TrackPlayable trackPlayable) {
        C2193981An3 c2193981An3;
        TrackPlayable trackPlayable2 = this.LIZIZ;
        int playDuration = 0;
        if (!Intrinsics.areEqual(trackPlayable2, trackPlayable)) {
            return 0;
        }
        List<C2193991An4> list = this.LIZLLL;
        Integer numValueOf = null;
        if (list == null || (c2193981An3 = (C2193981An3) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
            return null;
        }
        long j = i;
        if (j < c2193981An3.LIZ.b) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2193981An3) it.next()).LIZ);
        }
        Lazy lazy = LyricExtKt.LIZ;
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer numLIZLLL = LyricExtKt.LIZLLL((Sentence) next, i2, j);
            if (numLIZLLL != null) {
                numValueOf = Integer.valueOf(numLIZLLL.intValue());
                break;
            }
            i2 = i3;
        }
        if ((!arrayList.isEmpty()) && numValueOf == null) {
            if (trackPlayable2 != null) {
                playDuration = trackPlayable2.getPlayDuration();
            }
            if (playDuration >= j) {
                return Integer.valueOf(CollectionsKt__CollectionsKt.getLastIndex(arrayList));
            }
            return numValueOf;
        }
        return numValueOf;
    }

    public final void LJIIIZ(TrackPlayable trackPlayable, int i, UpdateLyricsMethod updateLyricsMethod) {
        TrackPlayable trackPlayable2 = this.LIZIZ;
        if (trackPlayable2 == null || !Intrinsics.areEqual(trackPlayable, trackPlayable2) || !this.LIZ.LJFF() || this.LIZLLL == null) {
            return;
        }
        LJIIIIZZ(((int) LJFF()) + i);
        Integer numLJ = LJ(i + ((int) LJFF()), trackPlayable);
        if (numLJ != null) {
            int iIntValue = numLJ.intValue();
            this.LIZJ = Integer.valueOf(iIntValue);
            LJII(new C2193971An2(LyricExtKt.LIZIZ(trackPlayable), this.LIZLLL, Integer.valueOf(iIntValue), updateLyricsMethod));
        }
    }
}
