package com.ss.android.ugc.aweme.aggregation.repository;

import X.AbstractC1674450tZA;
import X.C1674500tZF;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import com.ss.android.ugc.aweme.aggregation.mix.experiment.MultiSectionConfig;
import com.ss.android.ugc.aweme.aggregation.mix.experiment.PinchViewMultiSectionConfigSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS34S0102000_33;
import kotlin.jvm.internal.ALambdaS3S1102100_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletFeedRepository extends AbstractC1674450tZA {
    public final int LJIILJJIL;
    public final int LJIILL;
    public final Lazy LJIILLIIL;
    public final AtomicBoolean LJIIZILJ;
    public int LJIJ;
    public long LJIJI;

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LJIIL(int i) {
        if (ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i) == null) {
            return;
        }
        super.LJIIL(i);
    }

    @Override // X.AbstractC1674450tZA, com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LJII(Aweme aweme) {
        String str;
        String str2;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        int i;
        SeriesStructV2 seriesStructV22;
        SeriesStructV2 seriesStructV23 = aweme.seriesInfo;
        if (seriesStructV23 != null && (str = seriesStructV23.seriesId) != null) {
            Aweme aweme2 = this.LIZ;
            if (aweme2 != null && (seriesStructV22 = aweme2.seriesInfo) != null) {
                str2 = seriesStructV22.seriesId;
            } else {
                str2 = null;
            }
            if (str.equals(str2) && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null && (i = ((int) seriesStatsStruct.currentEpisode) - 1) >= 0) {
                Aweme[] awemeArr = this.LJIIJ;
                if (i < awemeArr.length) {
                    awemeArr[i] = aweme;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Aweme> LJIIIZ(final int i) {
        int iMax = Math.max(0, i - this.LJIILJJIL);
        int iMin = Math.min(this.LJIILJJIL + i + 1, this.LJIIIZ);
        if (i != this.LJIILIIL) {
            if (((Boolean) this.LJIILLIIL.getValue()).booleanValue() && ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i) == null) {
                LJIILLIIL(i, i, 3);
            } else {
                int iMax2 = Math.max(i - 1, 0);
                if (iMax <= iMax2) {
                    while (true) {
                        if (ArraysKt___ArraysKt.getOrNull(this.LJIIJ, iMax2) == null) {
                            int i2 = iMax2 + 1;
                            int i3 = this.LJIIIZ;
                            while (true) {
                                if (i2 >= i3) {
                                    break;
                                }
                                if (ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i2) != null) {
                                    LJIILLIIL(iMax2, i2, 1);
                                    break;
                                }
                                i2++;
                            }
                        } else {
                            if (iMax2 == iMax) {
                                break;
                            }
                            iMax2--;
                        }
                    }
                }
                int i4 = i;
                while (true) {
                    if (i4 >= iMin) {
                        break;
                    }
                    if (ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i4) == null) {
                        int i5 = i4;
                        while (true) {
                            if (-1 >= i5) {
                                break;
                            }
                            if (ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i5) != null) {
                                LJIILLIIL(i4, i5, 2);
                                break;
                            }
                            i5--;
                        }
                    } else {
                        if (i4 == this.LJIIIZ - 1 && ArraysKt___ArraysKt.getOrNull(this.LJIIJ, 0) == null) {
                            LJIILLIIL(0, 0, 2);
                        }
                        i4++;
                    }
                }
            }
        } else {
            while (true) {
                if (iMax >= iMin) {
                    break;
                }
                if (ArraysKt___ArraysKt.getOrNull(this.LJIIJ, iMax) == null) {
                    LJIILLIIL(iMax, i, 0);
                    break;
                }
                iMax++;
            }
            if (i == this.LJIIIZ - 1 && ArraysKt___ArraysKt.getOrNull(this.LJIIJ, 0) == null) {
                LJIILLIIL(0, 0, 2);
            }
        }
        final Aweme aweme = (Aweme) ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i);
        if (aweme != null) {
            this.LJIJ = 0;
            Observable<Aweme> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023K
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Aweme> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.onNext(aweme);
                }
            });
            if (observableCreate != null) {
                return observableCreate;
            }
        }
        Observable observableFlatMap = this.LJIIIIZZ.filter(new C1674500tZF(new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository$loadStory$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                boolean z;
                Integer it = num;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.intValue() == i) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        })).flatMap(new AFunctionS465S0100000_33(new ALambdaS133S0101000_33(this, i, 6), 7));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public PlayletFeedRepository(Aweme aweme, int i) {
        super(aweme, i);
        Lazy lazy = PinchViewMultiSectionConfigSetting.LIZIZ;
        this.LJIILJJIL = ((MultiSectionConfig) lazy.getValue()).getTriggerPreloadCount();
        this.LJIILL = ((MultiSectionConfig) lazy.getValue()).getPreloadMaxCount();
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(169));
        this.LJIIZILJ = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7 A[PHI: r4
      0x00a7: PHI (r4v3 int) = (r4v2 int), (r4v1 int), (r4v1 int) binds: [B:38:0x00a5, B:18:0x0043, B:34:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(final int r13, int r14, int r15) {
        /*
            r12 = this;
            r6 = r12
            com.ss.android.ugc.aweme.feed.model.Aweme[] r0 = r6.LJIIJ
            java.util.List r0 = kotlin.collections.ArraysKt.filterNotNull(r0)
            int r1 = r0.size()
            int r0 = r6.LJIIIZ
            if (r1 == r0) goto L92
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZ
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r0.getStoryGroup()
        L17:
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.model.Aweme[] r0 = r6.LJIIJ
            r5 = r14
            java.lang.Object r0 = kotlin.collections.ArraysKt.getOrNull(r0, r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r9 = 0
            if (r0 == 0) goto Laa
            com.ss.ugc.aweme.SeriesStructV2 r0 = r0.seriesInfo
            if (r0 == 0) goto Laa
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r0.stats
            if (r0 == 0) goto Laa
            long r0 = r0.currentEpisode
            int r4 = (int) r0
        L32:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.LIZ
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.String r8 = r1.getSeriesId()
            r3 = 2
            r2 = 1
            r10 = r15
            r7 = r13
            if (r10 == 0) goto L9f
            if (r10 == r2) goto La7
            if (r10 == r3) goto L9c
            r0 = 3
            if (r10 == r0) goto L93
            r9 = -1
        L4b:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L92
            if (r9 < 0) goto L92
            if (r8 == 0) goto L92
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.LJIIZILJ
            boolean r0 = r0.get()
            if (r0 == 0) goto Laf
            io.reactivex.subjects.PublishSubject<java.lang.Integer> r2 = r6.LJIIIIZZ
            com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository$loadPlayletListInner$1$1 r1 = new com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository$loadPlayletListInner$1$1
            r1.<init>()
            X.0tZF r0 = new X.0tZF
            r0.<init>(r1)
            io.reactivex.Observable r2 = r2.filter(r0)
            r0 = 1
            io.reactivex.Observable r4 = r2.take(r0)
            kotlin.jvm.internal.ALambdaS3S1103000_33 r5 = new kotlin.jvm.internal.ALambdaS3S1103000_33
            r11 = 1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            Y.AConsumerS120S0100000_33 r3 = new Y.AConsumerS120S0100000_33
            r0 = 24
            r3.<init>(r5, r0)
            r0 = 170(0xaa, float:2.38E-43)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r2 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r2 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r2
            Y.AConsumerS120S0100000_33 r1 = new Y.AConsumerS120S0100000_33
            r0 = 24
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
        L92:
            return
        L93:
            int r0 = r6.LJIILL
            int r0 = r0 / r3
            int r0 = r7 - r0
            if (r0 < 0) goto L4b
            r9 = r0
            goto L4b
        L9c:
            if (r5 != 0) goto La7
            goto L4b
        L9f:
            int r1 = r6.LJIILL
            int r0 = r1 / 2
            if (r4 <= r0) goto L4b
            int r1 = r1 / r3
            int r4 = r4 - r1
        La7:
            int r9 = r4 + (-1)
            goto L4b
        Laa:
            r4 = 0
            goto L32
        Lac:
            r0 = 0
            goto L17
        Laf:
            long r3 = (long) r9
            if (r10 != r2) goto Lba
            r2 = 1
        Lb3:
            r0 = r6
            r1 = r7
            r5 = r8
            r0.LJIILL(r1, r2, r3, r5)
            return
        Lba:
            r2 = 2
            goto Lb3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository.LJIILLIIL(int, int, int):void");
    }

    public final void LJIILL(final int i, int i2, long j, String str) {
        if (ArraysKt___ArraysKt.getOrNull(this.LJIIJ, i) != null) {
            if (((Boolean) this.LJIILLIIL.getValue()).booleanValue()) {
                this.LJIIIIZZ.onNext(Integer.valueOf(i));
            }
        } else {
            if (this.LJIJ >= 2) {
                return;
            }
            if (this.LJIIZILJ.get()) {
                if (((Boolean) this.LJIILLIIL.getValue()).booleanValue()) {
                    this.LJIIIIZZ.filter(new C1674500tZF(new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository$getPlayletListAweme$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                            boolean z;
                            Integer it = num;
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (it.intValue() != i) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                    })).take(1L).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS3S1102100_33(this, i, str, j, i2, 1), 24), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(169), 24));
                    return;
                }
                return;
            }
            if (this.LJIJI != j) {
                this.LJIJ = 0;
            }
            this.LJIJI = j;
            this.LJIJ++;
            this.LJIIZILJ.set(true);
            this.LJI.add(PlayletDetailApi.Companion.LIZ(PlayletDetailApi.LIZ).getPlayletListAweme(str, j, this.LJIILL, i2, "default", "", 0, 0L, 0, null, 0, null, 0L, 0, 0, null, null, null, null, null, null, null, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS34S0102000_33(this, i2, i, 0), 24), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 136), 24)));
        }
    }
}
