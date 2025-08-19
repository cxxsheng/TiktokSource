package com.dragon.reader.lib.marking;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class MarkingInfo {
    public String LIZ;
    public String LIZIZ;
    public MarkingPointer LIZLLL;
    public MarkingPointer LJ;
    public SelectPointInfo LJI;
    public float LJII;
    public float LJIIIIZZ;
    public List<AbsMarkingLine> LIZJ = new ArrayList();
    public List<AbsMarkingLine> LJFF = new ArrayList();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkingInfo{chapterId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", selectedText='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", selectedLines=");
        sb.append(this.LIZJ);
        sb.append(",\nstartPointer=");
        sb.append(this.LIZLLL);
        sb.append(", endPointer=");
        sb.append(this.LJ);
        sb.append(", visibleLines=");
        sb.append(this.LJFF);
        sb.append(", pressInfo=");
        sb.append(this.LJI);
        sb.append(", startY=");
        sb.append(this.LJII);
        sb.append(", endY=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
