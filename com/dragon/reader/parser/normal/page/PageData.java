package com.dragon.reader.parser.normal.page;

import X.C2215891BhI;
import android.graphics.RectF;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.parserlevel.model.Margin;
import com.dragon.reader.lib.parserlevel.model.line.AbsBackgroundLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.ContentPage;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.utils.ListProxy;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public final class PageData extends ContentPage implements Serializable {
    public static final C2215891BhI Companion = new Object() { // from class: X.1BhI
    };
    public static final long serialVersionUID = -63;
    public float spaceCompressFactory = 1.0f;

    public final float getSpaceCompressFactory() {
        return this.spaceCompressFactory;
    }

    public final void setSpaceCompressFactory(float f) {
        this.spaceCompressFactory = f;
    }

    public final void updateOriginalIndex(int i) {
        setOriginalIndex(i);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.ContentPage, com.dragon.reader.lib.parserlevel.model.page.AbsDragonPage
    public void onDetachToPageView(PageView pageView) {
        super.onDetachToPageView(pageView);
        AbsBackgroundLine backgroundLine = getBackgroundLine();
        if (backgroundLine != null) {
            backgroundLine.dispatchDetachToPageView(pageView);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.AbsDragonPage
    public void onRender(IDragonRenderArgs iDragonRenderArgs) {
        AbsBackgroundLine backgroundLine = getBackgroundLine();
        if (backgroundLine != null) {
            backgroundLine.dispatchRender(iDragonRenderArgs);
        }
        super.onRender(iDragonRenderArgs);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean compressSpace(float f) {
        float fHeight = (int) getCanvasRect().height();
        float fHeight2 = fHeight - getDirtyRect().height();
        float f2 = (fHeight - f) + fHeight2;
        float f3 = 0.9f;
        float margin = fHeight2;
        boolean z = false;
        while (f3 > 0 && !z) {
            float f4 = 1 - f3;
            Iterator<IDragonLine> it = getLineList().iterator();
            margin = fHeight2;
            while (it.hasNext()) {
                IDragonLine next = it.next();
                margin += (next.getMargin(Margin.BOTTOM) + next.getMargin(Margin.TOP)) * f4;
            }
            if (margin >= f2) {
                z = true;
            } else {
                z = false;
                f3 -= 0.1f;
            }
        }
        ReaderLog.i("最后一页可以压缩出的空间为: %f, 当前Line需要空间为: %f, canCompress = %s, 压缩比例为: %f, pageName: %s", Float.valueOf(margin), Float.valueOf(f2), Boolean.valueOf(z), Float.valueOf(f3), getName());
        if (!z) {
            return false;
        }
        RectF canvasRect = getCanvasRect();
        float measuredHeight = canvasRect.top;
        Iterator<IDragonLine> it2 = getLineList().iterator();
        while (it2.hasNext()) {
            IDragonLine next2 = it2.next();
            Margin margin2 = Margin.TOP;
            next2.setMargin(margin2, next2.getMargin(margin2) * f3);
            Margin margin3 = Margin.BOTTOM;
            next2.setMargin(margin3, next2.getMargin(margin3) * f3);
            float margin4 = measuredHeight + next2.getMargin(margin2);
            next2.setRectF(canvasRect.left, margin4, canvasRect.width());
            measuredHeight = margin4 + next2.getMeasuredHeight() + next2.getMargin(margin3);
        }
        recomputeDirtyRect();
        return true;
    }

    public PageData(int i, List<? extends IDragonLine> list) {
        setIndex(i);
        setLineList(new ListProxy<>(list));
    }
}
