package com.dragon.reader.lib.parserlevel.model.line;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.parserlevel.model.Margin;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes43.dex */
public interface IDragonLine {

    public interface IDragonBlock {
        void dispatchRender(IDragonRenderArgs iDragonRenderArgs);

        float getMeasuredHeight();

        float getMeasuredWidth();

        IDragonLine getParentLine();

        RectF getRectF();

        View getView();

        void onAttachToPageView(View view);

        void onDetachToPageView(View view);

        void onInvisible();

        void onThemeChanged(IDragonRenderArgs iDragonRenderArgs, int i);

        void onVisible();
    }

    void addBlock(IDragonBlock iDragonBlock);

    boolean containsPointF(float f, float f2);

    void dispatchAttachToPageView(PageView pageView);

    void dispatchDetachToPageView(PageView pageView);

    void dispatchPageScrollVertically(RectF rectF);

    void dispatchRender(IDragonRenderArgs iDragonRenderArgs);

    void dispatchThemeChanged(IDragonRenderArgs iDragonRenderArgs, int i);

    boolean dispatchTouchEvent(MotionEvent motionEvent, ReaderClient readerClient, boolean z);

    void dispatchVisibilityChanged(boolean z);

    List<IDragonBlock> getBlockList();

    int getIndex();

    @Deprecated(message = "remove later", replaceWith = @ReplaceWith(expression = "getMarginLeft()", imports = {}))
    float getMargin(Margin margin);

    float getMarginBottom();

    float getMarginLeft();

    float getMarginRight();

    float getMarginTop();

    float getMarkingHeight(ReaderClient readerClient);

    float getMaxBottom();

    float getMeasuredHeight();

    List<Integer> getMediaIdxList();

    float getMinTop();

    IDragonPage getParentPage();

    RectF getRectF();

    RectF getRenderRectF();

    Object getTag(String str);

    int getTheme();

    View getView();

    boolean hasImageSpan();

    @Deprecated(message = "")
    boolean isBlocked();

    boolean isBlockedToNext();

    boolean isBlockedToPrevious();

    void removeBlock(IDragonBlock iDragonBlock);

    boolean retainInRelayout();

    @Deprecated(message = "remove later", replaceWith = @ReplaceWith(expression = "setMarginLeft()", imports = {}))
    void setMargin(Margin margin, float f);

    void setMarginBottom(float f);

    void setMarginLeft(float f);

    void setMarginRight(float f);

    void setMarginTop(float f);

    void setRectF(float f, float f2, float f3);

    void setRectF(float f, float f2, float f3, float f4);

    void setTag(String str, Object obj);

    void updateRectByCompress();
}
