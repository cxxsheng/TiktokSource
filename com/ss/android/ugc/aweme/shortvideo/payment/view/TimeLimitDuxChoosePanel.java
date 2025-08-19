package com.ss.android.ugc.aweme.shortvideo.payment.view;

import androidx.fragment.app.Fragment;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.LongIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.ranges.LongRange;
import kotlin.text.Regex;

/* loaded from: classes22.dex */
public final class TimeLimitDuxChoosePanel {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public Fragment LIZ;
    public long LIZIZ;
    public long LIZJ;
    public DuxBasicPanel LJIIL;
    public long LIZLLL = 100;
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public List<String> LJII = new ArrayList();
    public List<String> LJIIIIZZ = new ArrayList();
    public List<String> LJIIIZ = new ArrayList();
    public List<Integer> LJIIJ = new ArrayList();
    public List<Integer> LJIIJJI = new ArrayList();
    public Function1<? super Long, Unit> LJIILIIL = AFLambdaS377S0000000_19.get$arr$(485);

    public final List<List<String>> LJ() {
        boolean z;
        long j = this.LIZLLL;
        if (0 <= j && j < 60000) {
            return CollectionsKt__CollectionsJVMKt.listOf(this.LJII);
        }
        if (60000 <= j && j < 3600000) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{this.LJIIIIZZ, this.LJII});
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{this.LJIIIZ, this.LJIIIIZZ, this.LJII});
    }

    public static int LJI(String str) {
        String strReplace;
        if (str == null || (strReplace = new Regex("[^0-9]").replace(str, "")) == null) {
            strReplace = "0";
        }
        return Integer.parseInt(strReplace);
    }

    public final List<Integer> LIZJ(int i) {
        long j;
        long j2;
        long j3;
        long j4;
        ArrayList arrayList = new ArrayList();
        if (i != 1) {
            long j5 = -1;
            if (i != 2) {
                if (i == 3) {
                    long j6 = 1000;
                    long j7 = 60;
                    long j8 = ((this.LIZJ / j6) / j7) / j7;
                    long j9 = ((this.LIZIZ / j6) / j7) / j7;
                    long j10 = this.LIZLLL;
                    long j11 = ((j10 / j6) / j7) / j7;
                    if (j9 <= -1) {
                        j9 = 0;
                    }
                    if (j11 <= -1) {
                        j11 = ((j10 / j6) / j7) / j7;
                    }
                    Pair pairLIZLLL = LIZLLL(j9, j11, j8, "小时");
                    this.LJIIIZ = (List) pairLIZLLL.getFirst();
                    int iIntValue = ((Number) pairLIZLLL.getSecond()).intValue();
                    if (iIntValue == 0) {
                        j2 = ((this.LIZIZ / j6) / j7) % j7;
                    } else {
                        j2 = -1;
                    }
                    if (iIntValue == this.LJIIIIZZ.size() - 1) {
                        j3 = ((this.LIZLLL / j6) / j7) % j7;
                    } else {
                        j3 = -1;
                    }
                    int iLIZ = LIZ(((this.LIZJ / j6) / j7) % j7, j2, j3);
                    if (iLIZ == 0) {
                        j4 = (this.LIZIZ / j6) % j7;
                    } else {
                        j4 = -1;
                    }
                    if (iLIZ == this.LJIIIIZZ.size() - 1) {
                        j5 = (this.LIZLLL / j6) % j7;
                    }
                    int iLIZIZ = LIZIZ((this.LIZJ / j6) % j7, j4, j5);
                    arrayList.add(Integer.valueOf(iIntValue));
                    arrayList.add(Integer.valueOf(iLIZ));
                    arrayList.add(Integer.valueOf(iLIZIZ));
                }
                return arrayList;
            }
            long j12 = 1000;
            long j13 = 60;
            int iLIZ2 = LIZ(((this.LIZJ / j12) / j13) % j13, ((this.LIZIZ / j12) / j13) % j13, ((this.LIZLLL / j12) / j13) % j13);
            if (iLIZ2 == 0) {
                j = (this.LIZIZ / j12) % j13;
            } else {
                j = -1;
            }
            if (iLIZ2 == this.LJIIIIZZ.size() - 1) {
                j5 = (this.LIZLLL / j12) % j13;
            }
            int iLIZIZ2 = LIZIZ((this.LIZJ / j12) % j13, j, j5);
            arrayList.add(Integer.valueOf(iLIZ2));
            arrayList.add(Integer.valueOf(iLIZIZ2));
            return arrayList;
        }
        long j14 = 1000;
        long j15 = 60;
        arrayList.add(Integer.valueOf(LIZIZ((this.LIZJ / j14) % j15, (this.LIZIZ / j14) % j15, (this.LIZLLL / j14) % j15)));
        return arrayList;
    }

    public final int LIZ(long j, long j2, long j3) {
        long j4 = j2;
        long j5 = j3;
        if (j4 <= -1) {
            j4 = 0;
        }
        if (j5 <= -1) {
            long j6 = this.LIZLLL;
            if (j6 > 3600000) {
                j5 = 59;
            } else {
                long j7 = 60;
                j5 = ((j6 / 1000) / j7) % j7;
            }
        }
        Pair pairLIZLLL = LIZLLL(j4, j5, j, "分钟");
        this.LJIIIIZZ = (List) pairLIZLLL.getFirst();
        return ((Number) pairLIZLLL.getSecond()).intValue();
    }

    public final int LIZIZ(long j, long j2, long j3) {
        long j4 = j2;
        long j5 = j3;
        if (j4 <= -1) {
            j4 = 0;
        }
        if (j5 <= -1) {
            long j6 = this.LIZLLL;
            if (j6 > 60000) {
                j5 = 59;
            } else {
                j5 = (j6 / 1000) % 60;
            }
        }
        Pair pairLIZLLL = LIZLLL(j4, j5, j, "秒");
        this.LJII = (List) pairLIZLLL.getFirst();
        return ((Number) pairLIZLLL.getSecond()).intValue();
    }

    public static Pair LIZLLL(long j, long j2, long j3, String str) {
        LongRange longRange = new LongRange(j, j2);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(longRange, 10));
        Iterator<Long> it = longRange.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            long jNextLong = ((LongIterator) it).nextLong();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (jNextLong == j3) {
                i = i2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jNextLong);
            sb.append(str);
            arrayList.add(StringBuilderCache.release(sb));
            i2 = i3;
        }
        return new Pair(arrayList, Integer.valueOf(i));
    }

    public final void LJFF(WheelView wheelView, int i, long j, long j2) {
        String currentItem = wheelView.getCurrentItem();
        int size = (LJ().size() - 1) - i;
        if (size != 0) {
            if (size == 1) {
                int size2 = this.LJIIIIZZ.size();
                long j3 = 60;
                LIZ(((this.LIZJ / 1000) / j3) % j3, j, j2);
                if (size2 == this.LJIIIIZZ.size()) {
                    return;
                }
                int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) this.LJIIIIZZ, currentItem);
                if (iIndexOf == -1) {
                    if (LJI(currentItem) > LJI((String) CollectionsKt___CollectionsKt.last((List) this.LJIIIIZZ))) {
                        iIndexOf = this.LJIIIIZZ.size() - 1;
                    } else {
                        iIndexOf = 0;
                    }
                }
                wheelView.setEntries(this.LJIIIIZZ);
                wheelView.setCurrentIndex(iIndexOf, false);
                return;
            }
            return;
        }
        int size3 = this.LJII.size();
        LIZIZ((this.LIZJ / 1000) % 60, j, j2);
        if (size3 == this.LJII.size()) {
            return;
        }
        int iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) this.LJII, currentItem);
        if (iIndexOf2 == -1) {
            if (LJI(currentItem) > LJI((String) CollectionsKt___CollectionsKt.last((List) this.LJII))) {
                iIndexOf2 = this.LJII.size() - 1;
            } else {
                iIndexOf2 = 0;
            }
        }
        wheelView.setEntries(this.LJII);
        wheelView.setCurrentIndex(iIndexOf2, false);
    }
}
