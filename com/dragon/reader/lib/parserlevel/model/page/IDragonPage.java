package com.dragon.reader.lib.parserlevel.model.page;

import X.InterfaceC2216041BhX;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.model.ImmutableRectF;
import com.dragon.reader.lib.pager.Direction;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.utils.ListProxy;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes43.dex */
public interface IDragonPage {

    /* loaded from: classes42.dex */
    public enum VisibleState {
        VISIBLE,
        GONE,
        PARTIAL_VISIBLE
    }

    void clearDirtyRect();

    boolean compressSpace(float f);

    void dispatchAttachToPageView(PageView pageView);

    void dispatchDetachToPageView(PageView pageView);

    void dispatchPageScrollVertically(RectF rectF);

    void dispatchRender(IDragonRenderArgs iDragonRenderArgs);

    void dispatchThemeChanged(IDragonRenderArgs iDragonRenderArgs, int i);

    boolean dispatchTouchEvent(MotionEvent motionEvent, ReaderClient readerClient, boolean z);

    void dispatchVisibilityChanged(VisibleState visibleState, RectF rectF);

    View getAttachedView();

    Bitmap getBackgroundBitmap();

    RectF getBackgroundRect();

    RectF getCanvasRect();

    String getChapterId();

    int getCount();

    int getDesireHeight(ReaderClient readerClient, int i);

    ImmutableRectF getDirtyRect();

    ImmutableRectF getDirtyRect(Function1<? super IDragonLine, Boolean> function1);

    IDragonLine getFinalLine();

    List<String> getFragmentIdList();

    int getIndex();

    ListProxy<IDragonLine> getLineList();

    String getName();

    int getOriginalIndex();

    int getOriginalPageCount();

    InterfaceC2216041BhX getParentChapter();

    int getPosition();

    int getSpaceHeight();

    Object getTag(String str);

    boolean hasSpaceHeight();

    boolean isInfinite();

    boolean isLoadingOrErrorPage();

    boolean isOperationBlocked(Direction direction);

    boolean isOriginalLastPage();

    boolean isOriginalPage();

    boolean isReady();

    boolean isSamePage(IDragonPage iDragonPage);

    void setBackgroundBitmap(RectF rectF, Bitmap bitmap);

    void setBlock(Direction direction, boolean z);

    void setChapterId(String str);

    void setCount(int i);

    void setDirtyRectBottom(float f);

    void setIndex(int i);

    void setName(String str);

    void setParentChapter(InterfaceC2216041BhX interfaceC2216041BhX);

    void setPosition(int i);

    void setSpaceHeight(int i);

    void setTag(String str, Object obj);

    boolean shouldBeKeepInProgress();
}
