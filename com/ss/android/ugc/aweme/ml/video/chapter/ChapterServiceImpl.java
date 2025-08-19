package com.ss.android.ugc.aweme.ml.video.chapter;

import X.C0YSU;
import X.C1399440mPb;
import X.C1FE9;
import X.C2039407s5;
import X.C2299408sv;
import X.C2337208z1;
import X.InterfaceC1684230tow;
import android.net.Uri;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.ml.video.chapter.drawer.ChapterRepeatSeekBarDrawer;
import com.ss.android.ugc.aweme.ml.video.chapter.drawer.ChapterSeekBarDrawer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ChapterInfo;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ChapterServiceImpl implements ChapterService {
    public static volatile ChapterServiceImpl LJII;
    public WeakReference<VideoItemParams> LIZ;
    public boolean LIZJ;
    public HashMap<String, Object> LJ;
    public C1399440mPb LJFF;
    public int LIZIZ = -1;
    public long LIZLLL = -1;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(391));

    public static ChapterServiceImpl LJIILLIIL() {
        if (LJII == null) {
            synchronized (ChapterServiceImpl.class) {
                if (LJII == null) {
                    LJII = new ChapterServiceImpl();
                }
            }
        }
        return LJII;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final ChapterSeekBarDrawer LJIILIIL() {
        return new ChapterSeekBarDrawer();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final long LJIIIZ() {
        C1399440mPb c1399440mPb = this.LJFF;
        if (c1399440mPb != null) {
            return c1399440mPb.LIZLLL;
        }
        return -1L;
    }

    public final C0YSU LJIIZILJ() {
        return (C0YSU) this.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final Triple<Aweme, Integer, Integer> LIZ() {
        C1399440mPb c1399440mPb = this.LJFF;
        if (c1399440mPb == null) {
            return LJIIZILJ().LIZIZ();
        }
        return c1399440mPb.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final void LJIIIIZZ(String str) {
        C2039407s5.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final int LJIILL(String str) {
        return C2039407s5.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final ChapterRepeatSeekBarDrawer LJIIJJI(C2337208z1 c2337208z1) {
        if (c2337208z1 instanceof C2337208z1) {
            return new ChapterRepeatSeekBarDrawer(c2337208z1);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final void LIZIZ(Aweme aweme) {
        String aid;
        HashMap<String, Pair<Aweme, InterfaceC1684230tow>> map = LJIIZILJ().LIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        map.remove(aid);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final boolean LJIIL(int i) {
        Triple<Aweme, Integer, Integer> tripleLIZ;
        if (i < 0 || (tripleLIZ = LIZ()) == null || tripleLIZ.getSecond().intValue() < 0 || tripleLIZ.getSecond().intValue() >= i || (tripleLIZ.getThird().intValue() >= 0 && tripleLIZ.getThird().intValue() <= i)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final boolean LJIIJ(float f) {
        Triple<Aweme, Integer, Integer> tripleLIZ;
        Integer num;
        if (f >= 0.0f && (tripleLIZ = LIZ()) != null && (num = tripleLIZ.getFirst().duration) != null) {
            int iIntValue = num.intValue();
            if (tripleLIZ.getSecond().intValue() < 0) {
                return false;
            }
            float f2 = iIntValue;
            if (tripleLIZ.getSecond().intValue() / f2 < f && (tripleLIZ.getThird().intValue() < 0 || tripleLIZ.getThird().intValue() / f2 > f)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final void LIZJ(String quitType) {
        Intrinsics.checkNotNullParameter(quitType, "quitType");
        C1399440mPb c1399440mPb = this.LJFF;
        if (c1399440mPb != null) {
            c1399440mPb.LIZ();
        }
        LJIIZILJ().LIZ();
        if (this.LIZLLL > 0) {
            EventBusWrapper.post(new C2299408sv(false));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            HashMap<String, Object> map = this.LJ;
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            eventMapBuilderNewBuilder.appendParam("close_type", quitType);
            eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - this.LIZLLL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_repeat_play_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.chapter.ChapterServiceImpl", "com.ss.android.ugc.aweme.ml.video.chapter.ChapterServiceImpl", "quitRepeating", "(Ljava/lang/String;)V", "0");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_repeat_play_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.chapter.ChapterServiceImpl", "com.ss.android.ugc.aweme.ml.video.chapter.ChapterServiceImpl", "quitRepeating", "(Ljava/lang/String;)V", "0");
        }
        this.LJ = null;
        this.LIZLLL = -1L;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final void LJII(int i, boolean z) {
        this.LIZJ = z;
        if (!z) {
            this.LIZIZ = i;
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final void loadChapterGuidePic(Function0<String> resProvider, Function1<? super Uri, Unit> loader) {
        Intrinsics.checkNotNullParameter(resProvider, "resProvider");
        Intrinsics.checkNotNullParameter(loader, "loader");
        C1FE9.LIZ(resProvider.invoke(), loader);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final void LIZLLL(Aweme aweme, InterfaceC1684230tow interfaceC1684230tow) {
        Triple<Aweme, Integer, Integer> tripleLIZIZ;
        if (aweme == null || interfaceC1684230tow == null) {
            return;
        }
        HashMap<String, Pair<Aweme, InterfaceC1684230tow>> map = LJIIZILJ().LIZ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        map.put(aid, new Pair<>(aweme, interfaceC1684230tow));
        C1399440mPb c1399440mPb = this.LJFF;
        if (c1399440mPb != null && (tripleLIZIZ = c1399440mPb.LIZIZ()) != null) {
            LJIIZILJ().LIZ();
            LJIIZILJ().LIZJ(tripleLIZIZ.getSecond().intValue(), tripleLIZIZ.getThird().intValue(), tripleLIZIZ.getFirst().getAid());
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final boolean LJFF(int i, String str) {
        Triple<Aweme, Integer, Integer> tripleLIZIZ;
        Aweme first;
        Aweme first2;
        C1399440mPb c1399440mPb = this.LJFF;
        String aid = null;
        if (c1399440mPb == null) {
            Triple<Aweme, Integer, Integer> tripleLIZIZ2 = LJIIZILJ().LIZIZ();
            if (tripleLIZIZ2 != null && tripleLIZIZ2.getSecond().intValue() == i) {
                Triple<Aweme, Integer, Integer> tripleLIZIZ3 = LJIIZILJ().LIZIZ();
                if (tripleLIZIZ3 != null && (first2 = tripleLIZIZ3.getFirst()) != null) {
                    aid = first2.getAid();
                }
                if (Intrinsics.areEqual(aid, str)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        Triple<Aweme, Integer, Integer> tripleLIZIZ4 = c1399440mPb.LIZIZ();
        if (tripleLIZIZ4 != null && tripleLIZIZ4.getSecond().intValue() == i) {
            C1399440mPb c1399440mPb2 = this.LJFF;
            if (c1399440mPb2 != null && (tripleLIZIZ = c1399440mPb2.LIZIZ()) != null && (first = tripleLIZIZ.getFirst()) != null) {
                aid = first.getAid();
            }
            if (Intrinsics.areEqual(aid, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.lang.Integer r5, com.ss.android.ugc.aweme.feed.model.VideoItemParams r6) {
        /*
            r4 = this;
            boolean r3 = r6 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r2 = 0
            if (r3 == 0) goto L4d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto L4b
            java.lang.String r1 = r0.getAid()
        Lf:
            X.0mPb r0 = r4.LJFF
            if (r0 == 0) goto L49
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r0.LJ
            if (r0 == 0) goto L49
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r0
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.getAid()
        L29:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4d
            X.0mPb r0 = r4.LJFF
            if (r0 == 0) goto L47
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r0.LJ
            if (r0 == 0) goto L47
            java.lang.Object r0 = r0.get()
        L3b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L4d
            java.lang.String r0 = "same_video"
            r4.LIZJ(r0)
            return
        L47:
            r0 = r2
            goto L3b
        L49:
            r0 = r2
            goto L29
        L4b:
            r1 = r2
            goto Lf
        L4d:
            if (r5 == 0) goto L63
            int r1 = r4.LIZIZ
            int r0 = r5.intValue()
            if (r0 == r1) goto L63
            int r0 = r5.intValue()
            r1 = -1
            if (r0 == r1) goto L63
            int r0 = r4.LIZIZ
            if (r0 == r1) goto L63
            return
        L63:
            boolean r0 = r4.LIZJ
            if (r0 == 0) goto L71
            if (r3 == 0) goto L70
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r6)
            r4.LIZ = r0
        L70:
            return
        L71:
            if (r3 == 0) goto La0
            if (r6 == 0) goto La1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto La1
            java.lang.String r1 = r0.getAid()
        L7f:
            X.0mPb r0 = r4.LJFF
            if (r0 == 0) goto L99
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r0.LJ
            if (r0 == 0) goto L99
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r0
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L99
            java.lang.String r2 = r0.getAid()
        L99:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto La3
            return
        La0:
            r6 = r2
        La1:
            r1 = r2
            goto L7f
        La3:
            java.lang.String r0 = "other"
            r4.LIZJ(r0)
            if (r6 == 0) goto Lb1
            X.0mPb r0 = new X.0mPb
            r0.<init>(r6)
            r4.LJFF = r0
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.chapter.ChapterServiceImpl.LJI(java.lang.Integer, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final void LJIILJJIL(int i, int i2, String str, HashMap mobExtra) {
        String aid;
        WeakReference<VideoItemParams> weakReference;
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2;
        Aweme aweme;
        VideoItemParams videoItemParams3;
        C1399440mPb c1399440mPb;
        WeakReference<VideoItemParams> weakReference2;
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        if ((this.LIZJ || (c1399440mPb = this.LJFF) == null || (weakReference2 = c1399440mPb.LJ) == null || weakReference2.get() == null) && str != null && str.length() > 0) {
            this.LIZJ = false;
            WeakReference<VideoItemParams> weakReference3 = this.LIZ;
            if (weakReference3 != null && (videoItemParams2 = weakReference3.get()) != null && (aweme = videoItemParams2.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, str) && (weakReference = this.LIZ) != null && (videoItemParams = weakReference.get()) != null) {
                LJI(null, videoItemParams);
            }
        }
        this.LIZLLL = SystemClock.elapsedRealtime();
        C1399440mPb c1399440mPb2 = this.LJFF;
        if (c1399440mPb2 != null) {
            c1399440mPb2.LIZ();
        }
        C1399440mPb c1399440mPb3 = this.LJFF;
        if (c1399440mPb3 != null && (videoItemParams3 = c1399440mPb3.LJ.get()) != null) {
            c1399440mPb3.LIZ = true;
            c1399440mPb3.LIZIZ = i;
            c1399440mPb3.LIZJ = i2;
            videoItemParams3.mFeedContext.feedPlayerContext().observerForever(c1399440mPb3.LJFF);
        }
        LJIIZILJ().LIZ();
        LJIIZILJ().LIZJ(i, i2, str);
        LIZ();
        EventBusWrapper.post(new C2299408sv(true));
        this.LJ = mobExtra;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.chapter.ChapterService
    public final void LJ(String str, List<? extends ChapterInfo> chapterInfos, String chapterAbstract, Integer num, String localChapterBarColorList, Function2<? super Boolean, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(chapterInfos, "chapterInfos");
        Intrinsics.checkNotNullParameter(chapterAbstract, "chapterAbstract");
        Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
        Disposable disposable = ChapterUtil.LIZ;
        ChapterUtil.LJIIIIZZ(str, chapterInfos, chapterAbstract, num, localChapterBarColorList, function2);
    }
}
