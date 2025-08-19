package com.ss.android.ugc.aweme.flowfeed.utils;

import X.C0Y1C;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.video.IPlayerManager;

/* loaded from: classes15.dex */
public final class p {
    public final Aweme LIZ;
    public int LIZIZ;
    public final C0Y1C LIZJ;
    public boolean LJ;
    public IPlayerManager LJI;
    public final String LJII;
    public long LIZLLL = -1;
    public long LJFF = -1;

    public final void LJI() {
        this.LJI = null;
    }

    public final Aweme LIZIZ() {
        return this.LIZ;
    }

    public final IPlayerManager LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final int hashCode() {
        return this.LJII.hashCode();
    }

    public final void LJII() {
        if (this.LIZLLL == -1) {
            this.LIZLLL = System.currentTimeMillis();
        }
    }

    public final void LJ() {
        Object objValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInf{");
        sb.append(hashCode());
        sb.append("}\nmStartPlayTime = ");
        sb.append(this.LIZLLL);
        sb.append("\nmReportAutoVideoPlayEvent = ");
        sb.append(this.LJ);
        sb.append("\nmPlayer = ");
        IPlayerManager iPlayerManager = this.LJI;
        if (iPlayerManager == null) {
            objValueOf = "NULL";
        } else {
            objValueOf = Integer.valueOf(iPlayerManager.hashCode());
        }
        sb.append(objValueOf);
        StringBuilderCache.release(sb);
    }

    public final void LJIIIIZZ(String str) {
        if (this.LJFF == -1) {
            this.LJFF = System.currentTimeMillis();
            FollowStatisticsServiceImpl.LJJI().LIZIZ(this.LIZ, str);
        }
    }

    public final void LJIIJ(String str) {
        if (this.LJFF != -1) {
            FollowStatisticsServiceImpl.LJJI().LJIL(this.LIZ, System.currentTimeMillis() - this.LJFF, str);
            this.LJFF = -1L;
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof p) && TextUtils.equals(this.LJII, ((p) obj).LJII)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public p(Aweme aweme, C0Y1C c0y1c, String str) {
        this.LIZJ = new C0Y1C(1);
        this.LIZ = aweme;
        this.LIZJ = c0y1c;
        this.LJII = str;
    }

    public final void LJIIIZ(String str, String str2, String str3) {
        if (this.LIZLLL != -1) {
            FollowStatisticsServiceImpl.LJJI().LIZJ(System.currentTimeMillis() - this.LIZLLL, this.LIZ, str, str2, str3);
            this.LIZLLL = -1L;
        }
    }

    public final void LJFF(String str, String str2, String str3, String str4) {
        if (!this.LJ) {
            this.LJ = true;
            FollowStatisticsServiceImpl.LJJI().LJIILJJIL(this.LIZ, str, str2, str3, str4);
        }
    }
}
