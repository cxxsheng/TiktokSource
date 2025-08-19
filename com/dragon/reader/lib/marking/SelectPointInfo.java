package com.dragon.reader.lib.marking;

import X.C2215661Bgv;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class SelectPointInfo {
    public float LIZ;
    public float LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public C2215661Bgv LJFF;
    public String LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectPointInfo{x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", paraIndex=");
        sb.append(this.LIZJ);
        sb.append(", offsetInPara=");
        sb.append(this.LJ);
        sb.append(", endpoint=");
        sb.append(this.LJFF);
        sb.append(", word='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
