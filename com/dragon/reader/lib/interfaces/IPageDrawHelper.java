package com.dragon.reader.lib.interfaces;

import X.InterfaceC2216411Bi8;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.TextPaint;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;

/* loaded from: classes43.dex */
public interface IPageDrawHelper extends IClient {
    boolean disableDraw();

    ReaderClient getReaderClient();

    void onAttached(PageView pageView);

    void onCalculateRect(PageView pageView, Rect rect);

    void onDetached(PageView pageView);

    void onDispatchDraw(IDragonPage iDragonPage, PageView pageView, Canvas canvas, TextPaint textPaint);

    void setMarkingDrawHelper(InterfaceC2216411Bi8 interfaceC2216411Bi8);
}
