package com.bytedance.im.core.internal.link.handler;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class RequestVersion {
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;
    public final Long LJIIIIZZ;
    public final Long LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestVersion{leftSideVer=");
        sb.append(this.LIZ);
        sb.append(", rightSideVer=");
        sb.append(this.LIZIZ);
        sb.append(", recentVer=");
        sb.append(this.LIZJ);
        sb.append(", strangeVersion=");
        sb.append(this.LIZLLL);
        sb.append(", markReadVer=");
        sb.append(this.LJ);
        sb.append(", cmdVer=");
        sb.append(this.LJFF);
        sb.append(", consultVer=");
        sb.append(this.LJI);
        sb.append(", threadVer=");
        sb.append(this.LJII);
        sb.append(", threadReadVer=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RequestVersion(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8) {
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = l4;
        this.LJI = l5;
        this.LJII = l6;
        this.LJIIIIZZ = l7;
        this.LJIIIZ = l8;
    }

    public RequestVersion(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZLLL = l3;
        this.LJ = l4;
        this.LJFF = l5;
        this.LJI = l6;
        this.LJII = l7;
        this.LJIIIIZZ = l8;
        this.LJIIIZ = l9;
    }
}
