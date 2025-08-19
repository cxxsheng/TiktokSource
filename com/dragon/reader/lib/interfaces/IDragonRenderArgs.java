package com.dragon.reader.lib.interfaces;

import android.graphics.Canvas;
import android.text.TextPaint;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageView;

/* loaded from: classes43.dex */
public interface IDragonRenderArgs {
    Canvas getCanvas();

    TextPaint getPaint();

    PageView getParent();

    ReaderClient getReaderClient();
}
