package com.ss.android.ugc.aweme.chapter;

import X.C1181120gjT;
import X.C870730Xz2;
import X.C870750Xz4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes15.dex */
public final class SearchChapterRepository {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(37));
    public Observer<C870730Xz2> LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final List<C870750Xz4> LIZIZ() {
        return LIZ().LIZ;
    }

    public final C870730Xz2 LIZ() {
        return (C870730Xz2) this.LIZ.getValue();
    }

    public final void LIZJ(long j) {
        int duration;
        if (LIZ().LIZ.isEmpty()) {
            return;
        }
        long j2 = 300 + j;
        if (j2 > this.LIZJ && j2 < this.LIZLLL) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pre: progress: ");
        sb.append(j);
        sb.append("; start: ");
        sb.append(this.LIZJ);
        sb.append("; end: ");
        sb.append(this.LIZLLL);
        sb.append("; preP: ");
        sb.append(LIZ().LJI);
        sb.append("; curP: ");
        sb.append(LIZ().LJFF);
        C1181120gjT.LIZLLL("SearchChapterRepository", StringBuilderCache.release(sb));
        LIZ().LJI = LIZ().LJFF;
        C870730Xz2 c870730Xz2LIZ = LIZ();
        Iterator<T> it = LIZIZ().iterator();
        int i = 0;
        int size = 0;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                int i2 = size + 1;
                if (size < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C870750Xz4 c870750Xz4 = (C870750Xz4) next;
                if (j2 < LIZIZ().get(i).LIZ.timestamp) {
                    size = -1;
                    break;
                }
                if (c870750Xz4.LIZ.timestamp < j2) {
                    if (i2 >= LIZIZ().size()) {
                        this.LIZJ = ((C870750Xz4) CollectionsKt___CollectionsKt.last((List) LIZIZ())).LIZ.timestamp;
                        IPlayerManager iPlayerManager = LIZ().LJ;
                        if (iPlayerManager != null) {
                            duration = (int) iPlayerManager.getDuration();
                        } else {
                            duration = UserPublishActiveness.INVALID_VALUE;
                        }
                        this.LIZLLL = duration;
                        size = LIZIZ().size() - 1;
                    } else if (LIZIZ().get(i2).LIZ.timestamp >= j2) {
                        this.LIZJ = c870750Xz4.LIZ.timestamp;
                        this.LIZLLL = LIZIZ().get(i2).LIZ.timestamp;
                        break;
                    }
                }
                size = i2;
                i = 0;
            } else {
                size = -1;
                break;
            }
        }
        c870730Xz2LIZ.LJFF = size;
        int i3 = LIZ().LJI;
        if (i3 >= 0 && i3 < LIZIZ().size()) {
            LIZIZ().get(i3).LIZIZ = false;
        }
        int i4 = LIZ().LJFF;
        if (i4 >= 0 && i4 < LIZIZ().size()) {
            LIZIZ().get(i4).LIZIZ = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Cur: progress: ");
        sb2.append(j);
        sb2.append("; start: ");
        sb2.append(this.LIZJ);
        sb2.append("; end: ");
        sb2.append(this.LIZLLL);
        sb2.append("; preP: ");
        sb2.append(LIZ().LJI);
        sb2.append("; curP: ");
        sb2.append(LIZ().LJFF);
        C1181120gjT.LIZLLL("SearchChapterRepository", StringBuilderCache.release(sb2));
        Observer<C870730Xz2> observer = this.LIZIZ;
        if (observer != null) {
            observer.onChanged(LIZ());
        }
    }
}
