package com.dragon.reader.lib.drawlevel;

import android.graphics.Typeface;
import android.view.View;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.span.ImageSpan;
import com.dragon.reader.lib.parserlevel.model.line.LineType;

/* loaded from: classes43.dex */
public abstract class AbsDrawLineHandler {
    public ReaderClient client;

    public abstract int getColor(String str, int i);

    public abstract int[] getDisplaySize(String str, ImageSpan imageSpan, int i, int i2);

    public abstract int[] getOriginalSize(String str, ImageSpan imageSpan);

    public abstract Typeface getTypeFace(String str, LineType lineType);

    public abstract View getView(String str, ImageSpan imageSpan, int i, int i2);

    public AbsDrawLineHandler(ReaderClient readerClient) {
        this.client = readerClient;
    }
}
