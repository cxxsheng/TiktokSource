package com.relax.relaxframework;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TextEventLayoutDetail {
    public int lineCount;
    public ArrayList<TextLineLayout> lines;

    public final int getLineCount() {
        return this.lineCount;
    }

    public final ArrayList<TextLineLayout> getLines() {
        return this.lines;
    }

    public final void setLineCount(int i) {
        this.lineCount = i;
    }

    public final void setLines(ArrayList<TextLineLayout> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.lines = arrayList;
    }

    public TextEventLayoutDetail(int i, ArrayList<TextLineLayout> lines) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        this.lineCount = i;
        this.lines = lines;
    }
}
