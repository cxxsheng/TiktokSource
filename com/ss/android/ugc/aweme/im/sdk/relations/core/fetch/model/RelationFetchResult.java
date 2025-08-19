package com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RelationFetchResult {
    public final RelationFetchScene LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final String toString() {
        int size = ((List) this.LJIIIZ.getValue()).size();
        String strRelease = "[";
        for (int i = 0; i < size; i = 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append((String) ((List) this.LJIIIZ.getValue()).get(i));
            sb.append(',');
            strRelease = StringBuilderCache.release(sb);
            if (i == 1) {
                break;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(']');
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("RelationFetchResult{fetchScene=");
        sb3.append(this.LIZ);
        sb3.append(", initMaxTime=");
        sb3.append(this.LIZIZ);
        sb3.append(", initMinTime=");
        sb3.append(this.LIZJ);
        sb3.append(", fullSuccess=");
        sb3.append(this.LIZLLL);
        sb3.append(", fetchedMaxTime=");
        sb3.append(this.LJ);
        sb3.append(", fetchedMinTime=");
        sb3.append(this.LJFF);
        sb3.append(", fetchedSize=");
        sb3.append(this.LJI);
        sb3.append(", updatedSize=");
        sb3.append(this.LJII);
        sb3.append(", fetchTimes=");
        sb3.append(this.LJIIIIZZ);
        sb3.append(", logIdList=");
        sb3.append(strRelease2);
        sb3.append('}');
        return StringBuilderCache.release(sb3);
    }

    public RelationFetchResult(RelationFetchScene fetchScene, long j, long j2) {
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        this.LIZ = fetchScene;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(611));
    }
}
