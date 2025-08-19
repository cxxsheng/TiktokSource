package com.ss.android.ugc.aweme.aggregation.repository;

import X.AbstractC1674450tZA;
import X.C1674460tZB;
import X.InterfaceC1658660t9h;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.mix.experiment.MultiSectionConfig;
import com.ss.android.ugc.aweme.aggregation.mix.experiment.PinchViewMultiSectionConfigSetting;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS3S1102100_33;
import kotlin.jvm.internal.ALambdaS7S1102000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class InfiniteMixFeedRepository extends AbstractC1674450tZA {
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
        String mixId;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        int i;
        MixStruct mixInfo2 = aweme.getMixInfo();
        if (mixInfo2 != null && (str = mixInfo2.mixId) != null) {
            Aweme aweme2 = this.LIZ;
            if (aweme2 != null) {
                mixId = aweme2.getMixId();
            } else {
                mixId = null;
            }
            if (str.equals(mixId) && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && (i = ((int) mixStatisStruct.currentEpisode) - 1) >= 0) {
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
            Observable<Aweme> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023I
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
        Observable observableFlatMap = this.LJIIIIZZ.filter(new C1674460tZB(new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.aggregation.repository.InfiniteMixFeedRepository$loadStory$2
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
        })).flatMap(new AFunctionS465S0100000_33(new ALambdaS133S0101000_33(this, i, 4), 5));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public InfiniteMixFeedRepository(Aweme aweme, int i) {
        super(aweme, i);
        Lazy lazy = PinchViewMultiSectionConfigSetting.LIZIZ;
        this.LJIILJJIL = ((MultiSectionConfig) lazy.getValue()).getTriggerPreloadCount();
        this.LJIILL = ((MultiSectionConfig) lazy.getValue()).getPreloadMaxCount();
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(168));
        this.LJIIZILJ = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7 A[PHI: r6
      0x00f7: PHI (r6v3 int) = (r6v2 int), (r6v1 int), (r6v1 int) binds: [B:44:0x00f5, B:21:0x004c, B:40:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(final int r15, int r16, int r17) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.repository.InfiniteMixFeedRepository.LJIILLIIL(int, int, int):void");
    }

    public final void LJIILL(final int i, int i2, long j, String str) {
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMixListAweme: position: ");
        sb.append(i);
        sb.append(", mixId: ");
        sb.append(str);
        sb.append(", cursor: ");
        sb.append(j);
        sb.append(", pullType ");
        sb.append(i2);
        interfaceC1658660t9hLJIJJLI.LIZ("StoryFeedRepository", StringBuilderCache.release(sb));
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
                    this.LJIIIIZZ.filter(new C1674460tZB(new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.aggregation.repository.InfiniteMixFeedRepository$getMixListAweme$1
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
                    })).take(1L).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS3S1102100_33(this, i, str, j, i2, 0), 22), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(167), 22));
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
            this.LJI.add(this.LJIIJJI.getMixListAweme(str, j, this.LJIILL, i2, false, "app").subscribeOn(Schedulers.io()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS7S1102000_33(this, i2, i, str, 0), 22), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 134), 22)));
        }
    }
}
