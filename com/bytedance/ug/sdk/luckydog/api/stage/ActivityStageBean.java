package com.bytedance.ug.sdk.luckydog.api.stage;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ActivityStageBean {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final String LJFF;
    public LuckyActivityBlockStage LJI;
    public String LJII;
    public final int LJIIIIZZ;
    public boolean LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityStageBean(entryId=");
        sb.append(this.LIZ);
        sb.append(", resourceId=");
        sb.append(this.LIZIZ);
        sb.append(", cycleId=");
        sb.append(this.LIZJ);
        sb.append(", startTime=");
        sb.append(this.LIZLLL);
        sb.append(", endTime=");
        sb.append(this.LJ);
        sb.append(", resourceDate=");
        sb.append(this.LJFF);
        sb.append(", bk=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(", version=");
        sb.append(this.LJIIIIZZ);
        sb.append(", timeFailed=");
        sb.append(this.LJIIIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return ((((70 + this.LIZ.hashCode()) * 5) + this.LIZIZ.hashCode()) * 5) + this.LIZJ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ActivityStageBean)) {
            return false;
        }
        String str = null;
        ActivityStageBean activityStageBean = (ActivityStageBean) obj;
        String str2 = this.LIZ;
        if (activityStageBean != null) {
            str = activityStageBean.LIZ;
        }
        if (!Intrinsics.areEqual(str2, str) || !Intrinsics.areEqual(this.LIZIZ, activityStageBean.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, activityStageBean.LIZJ)) {
            return false;
        }
        return true;
    }

    public ActivityStageBean(String str, String str2, String str3, long j, long j2, String str4, LuckyActivityBlockStage luckyActivityBlockStage, String str5, int i, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = str4;
        this.LJI = luckyActivityBlockStage;
        this.LJII = str5;
        this.LJIIIIZZ = i;
        this.LJIIIZ = z;
    }
}
