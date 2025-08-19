package com.dragon.reader.lib.parserlevel.model.line;

import android.graphics.RectF;
import com.dragon.reader.lib.ReaderClient;

/* loaded from: classes43.dex */
public abstract class AbsBusinessLine extends AbsDragonLine {
    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine
    public RectF computerRenderRectF() {
        return getRectF();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonLine
    public float getMarkingHeight(ReaderClient readerClient) {
        return getRenderRectF().height();
    }
}
