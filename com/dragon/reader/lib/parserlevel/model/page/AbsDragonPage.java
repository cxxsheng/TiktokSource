package com.dragon.reader.lib.parserlevel.model.page;

import X.C2215931BhM;
import X.InterfaceC2215941BhN;
import X.InterfaceC2215971BhQ;
import X.InterfaceC2216041BhX;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.interfaces.IAbsEpubLine;
import com.dragon.reader.lib.interfaces.IAbsNormalLine;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.ImmutableRectF;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.monitor.TimeAccumulator;
import com.dragon.reader.lib.pager.Direction;
import com.dragon.reader.lib.parserlevel.model.Margin;
import com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.vertical.VerticalConfig;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.TimeAccumulatorExKt;
import com.dragon.reader.lib.utils.ListProxy;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes43.dex */
public abstract class AbsDragonPage implements IDragonPage {
    public View attachedView;
    public Bitmap backgroundBitmap;
    public int count;
    public int spaceHeight;
    public String chapterId = "";
    public String name = "";
    public int index = -1;
    public ListProxy<IDragonLine> lineList = new ListProxy<>();
    public int position = -1;
    public InterfaceC2216041BhX parentChapter = new C2215931BhM();
    public final List<String> fragmentIdList = CollectionsKt__CollectionsKt.emptyList();
    public final RectF canvasRect = new RectF();
    public RectF backgroundRect = new RectF();
    public int originalIndex = -1;
    public int originalPageCount = -1;
    public final Map<String, Object> tagMap = new LinkedHashMap();
    public final boolean[] blockArray = new boolean[2];
    public Pair<ImmutableRectF, Integer> dirtyRectPair = new Pair<>(new ImmutableRectF(), 0);
    public int currentTheme = -1;

    public static /* synthetic */ void chapterId$annotations() {
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean isInfinite() {
        return false;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean isOriginalPage() {
        return false;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean isReady() {
        return true;
    }

    public void onAttachToPageView(PageView pageView) {
    }

    public void onDetachToPageView(PageView pageView) {
    }

    public void onPageScrollVertically(RectF rectF) {
    }

    public void onRender(IDragonRenderArgs iDragonRenderArgs) {
    }

    public void onThemeChanged(IDragonRenderArgs iDragonRenderArgs, int i) {
    }

    public boolean onTouchEvent(MotionEvent motionEvent, ReaderClient readerClient, boolean z) {
        return false;
    }

    public void onVisibilityChanged(IDragonPage.VisibleState visibleState) {
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean shouldBeKeepInProgress() {
        return true;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final View getAttachedView() {
        return this.attachedView;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final Bitmap getBackgroundBitmap() {
        return this.backgroundBitmap;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final RectF getBackgroundRect() {
        return this.backgroundRect;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final RectF getCanvasRect() {
        return this.canvasRect;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final String getChapterId() {
        return this.chapterId;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final int getCount() {
        return this.count;
    }

    public RectF getDangerousRect() {
        return this.canvasRect;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public List<String> getFragmentIdList() {
        return this.fragmentIdList;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final int getIndex() {
        return this.index;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final ListProxy<IDragonLine> getLineList() {
        return this.lineList;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final String getName() {
        return this.name;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final int getOriginalIndex() {
        return this.originalIndex;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final int getOriginalPageCount() {
        return this.originalPageCount;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final InterfaceC2216041BhX getParentChapter() {
        return this.parentChapter;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final int getPosition() {
        return this.position;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public int getSpaceHeight() {
        return this.spaceHeight;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean hasSpaceHeight() {
        if (this.spaceHeight > 0) {
            return true;
        }
        return false;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final ImmutableRectF getDirtyRect() {
        Pair<ImmutableRectF, Integer> pairComputerDirtyRectF = computerDirtyRectF(this.dirtyRectPair);
        this.dirtyRectPair = pairComputerDirtyRectF;
        return pairComputerDirtyRectF.getFirst();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public IDragonLine getFinalLine() {
        return (IDragonLine) CollectionsKt___CollectionsKt.lastOrNull((List) this.lineList);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean isOriginalLastPage() {
        if (this.originalIndex == this.originalPageCount - 1) {
            return true;
        }
        return false;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void clearDirtyRect() {
        this.dirtyRectPair = TuplesKt.to(new ImmutableRectF(), this.dirtyRectPair.getSecond());
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean isLoadingOrErrorPage() {
        if (!(getTag("key_reader_error_throwable") instanceof Throwable) && !this.lineList.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void recomputeDirtyRect() {
        this.dirtyRectPair = computerDirtyRectF(TuplesKt.to(new ImmutableRectF(), 0));
    }

    public final String toShortString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{name:");
        sb.append(this.name);
        sb.append(", index:");
        sb.append(this.index);
        sb.append("}, lineCount:");
        sb.append(this.lineList.size());
        sb.append(", dirtyRect:");
        sb.append(this.dirtyRectPair);
        return StringBuilderCache.release(sb);
    }

    public AbsDragonPage() {
        this.lineList.setInsertObserver(new InterfaceC2215971BhQ<IDragonLine>() { // from class: X.1BgF
            @Override // X.InterfaceC2215971BhQ
            public final void LIZ(IDragonLine iDragonLine) {
                IDragonLine iDragonLine2 = iDragonLine;
                if (iDragonLine2 instanceof AbsDragonLine) {
                    ((AbsDragonLine) iDragonLine2).setParentPage(this.LIZ);
                }
            }

            @Override // X.InterfaceC2215971BhQ
            public final void LIZIZ(Collection<? extends IDragonLine> collection) {
                for (IDragonLine iDragonLine : collection) {
                    if (iDragonLine instanceof AbsDragonLine) {
                        ((AbsDragonLine) iDragonLine).setParentPage(this.LIZ);
                    }
                }
            }
        });
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AbsDragonPage(chapterId='");
        sb.append(this.chapterId);
        sb.append("', pageName='");
        sb.append(this.name);
        sb.append("', pageTotalCount=");
        sb.append(this.count);
        sb.append(", pageIndex=");
        sb.append(this.index);
        sb.append(", lineList=");
        sb.append(this.lineList);
        sb.append(", backgroundBitmap=");
        sb.append(this.backgroundBitmap);
        sb.append(", backgroundRectF=");
        sb.append(this.backgroundRect);
        sb.append(", attachedView=");
        sb.append(this.attachedView);
        sb.append(", tagMap=");
        sb.append(this.tagMap);
        sb.append(", blockArray=");
        String string = Arrays.toString(this.blockArray);
        Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
        sb.append(string);
        sb.append(')');
        return sb.toString();
    }

    public final void setBackgroundRect(RectF rectF) {
        this.backgroundRect = rectF;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setChapterId(String str) {
        this.chapterId = str;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setCount(int i) {
        this.count = i;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setIndex(int i) {
        this.index = i;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setName(String str) {
        this.name = str;
    }

    public final void setOriginalIndex(int i) {
        this.originalIndex = i;
    }

    public final void setOriginalPageCount(int i) {
        this.originalPageCount = i;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setParentChapter(InterfaceC2216041BhX interfaceC2216041BhX) {
        this.parentChapter = interfaceC2216041BhX;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setPosition(int i) {
        this.position = i;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public void setSpaceHeight(int i) {
        this.spaceHeight = i;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final ImmutableRectF getDirtyRect(Function1<? super IDragonLine, Boolean> function1) {
        return computeDirtyRect(function1);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final Object getTag(String str) {
        if (str != null) {
            return this.tagMap.get(str);
        }
        return null;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void dispatchAttachToPageView(PageView pageView) {
        this.attachedView = pageView;
        onAttachToPageView(pageView);
        Iterator<IDragonLine> it = this.lineList.iterator();
        while (it.hasNext()) {
            it.next().dispatchAttachToPageView(pageView);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void dispatchDetachToPageView(PageView pageView) {
        this.attachedView = null;
        onDetachToPageView(pageView);
        Iterator<IDragonLine> it = this.lineList.iterator();
        while (it.hasNext()) {
            it.next().dispatchDetachToPageView(pageView);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void dispatchPageScrollVertically(RectF rectF) {
        onPageScrollVertically(rectF);
        Iterator<IDragonLine> it = this.lineList.iterator();
        while (it.hasNext()) {
            it.next().dispatchPageScrollVertically(rectF);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final boolean isOperationBlocked(Direction direction) {
        if (direction == Direction.PREVIOUS) {
            return this.blockArray[1];
        }
        if (direction != Direction.NEXT) {
            return false;
        }
        return this.blockArray[0];
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setDirtyRectBottom(float f) {
        ImmutableRectF first = this.dirtyRectPair.getFirst();
        this.dirtyRectPair = TuplesKt.to(new ImmutableRectF(first.left, first.LIZIZ, first.LIZJ, f), this.dirtyRectPair.getSecond());
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean isSamePage(IDragonPage iDragonPage) {
        if (this == iDragonPage) {
            return true;
        }
        if (iDragonPage != null && TextUtils.equals(this.chapterId, iDragonPage.getChapterId()) && this.index == iDragonPage.getIndex() && this.lineList.size() == iDragonPage.getLineList().size() && getFinalLine() == iDragonPage.getFinalLine()) {
            return true;
        }
        return false;
    }

    public final void setLineList(ListProxy<IDragonLine> listProxy) {
        Iterator<IDragonLine> it = listProxy.iterator();
        while (it.hasNext()) {
            IDragonLine next = it.next();
            if (next instanceof AbsDragonLine) {
                ((AbsDragonLine) next).setParentPage(this);
            }
        }
        this.lineList.clear();
        this.lineList.addAll(listProxy);
    }

    public final ImmutableRectF computeDirtyRect(Function1<? super IDragonLine, Boolean> function1) {
        if (this.canvasRect.isEmpty()) {
            ReaderLog.e("PageData must set default content rect, see IRectProvider#getRect()", new Object[0]);
        }
        float fCoerceAtLeast = 0.0f;
        if (!this.canvasRect.isEmpty() && !this.lineList.isEmpty()) {
            float fCoerceAtMost = this.canvasRect.top;
            Iterator<IDragonLine> it = this.lineList.iterator();
            while (it.hasNext()) {
                IDragonLine line = it.next();
                Intrinsics.checkExpressionValueIsNotNull(line, "line");
                if (function1.invoke(line).booleanValue()) {
                    fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(line.getRectF().top - line.getMargin(Margin.TOP), fCoerceAtMost);
                    fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(line.getRectF().bottom + line.getMargin(Margin.BOTTOM), fCoerceAtLeast);
                }
            }
            RectF rectF = this.canvasRect;
            return new ImmutableRectF(rectF.left, fCoerceAtMost, rectF.right, fCoerceAtLeast);
        }
        return new ImmutableRectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final Pair<ImmutableRectF, Integer> computerDirtyRectF(Pair<ImmutableRectF, Integer> pair) {
        if (pair.getFirst().LIZ || pair.getSecond().intValue() != this.lineList.size()) {
            if (!this.canvasRect.isEmpty()) {
                if (this.lineList.isEmpty()) {
                    return TuplesKt.to(new ImmutableRectF(), Integer.valueOf(this.lineList.size()));
                }
                float fCoerceAtMost = this.canvasRect.top;
                Iterator<IDragonLine> it = this.lineList.iterator();
                float fCoerceAtLeast = 0.0f;
                while (it.hasNext()) {
                    IDragonLine next = it.next();
                    fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(next.getMinTop() - next.getMargin(Margin.TOP), fCoerceAtMost);
                    fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(next.getMaxBottom() + next.getMargin(Margin.BOTTOM), fCoerceAtLeast);
                }
                RectF rectF = this.canvasRect;
                return TuplesKt.to(new ImmutableRectF(rectF.left, fCoerceAtMost, rectF.right, fCoerceAtLeast), Integer.valueOf(this.lineList.size()));
            }
            ReaderLog.e("PageData must set default content rect, see IRectProvider#getRect()", new Object[0]);
        }
        return pair;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void dispatchRender(IDragonRenderArgs iDragonRenderArgs) throws JSONException {
        int i;
        TimeAccumulator.KEY key;
        TimeAccumulator timeAccumulator = new TimeAccumulator();
        onRender(iDragonRenderArgs);
        Iterator<IDragonLine> it = this.lineList.iterator();
        while (it.hasNext()) {
            IDragonLine next = it.next();
            long jNanoTime = System.nanoTime();
            next.dispatchRender(iDragonRenderArgs);
            if (next instanceof IAbsNormalLine) {
                key = TimeAccumulator.KEY.DRAW_NORMAL_LINE;
            } else if (next instanceof IAbsEpubLine) {
                key = TimeAccumulator.KEY.DRAW_EPUB_LINE;
            } else if (next instanceof InterfaceC2215941BhN) {
                key = TimeAccumulator.KEY.DRAW_ENGLISH_LINE;
            } else {
                key = TimeAccumulator.KEY.DRAW_UNKNOWN_LINE;
            }
            timeAccumulator.LIZ(key, jNanoTime);
        }
        IReaderConfig readerConfig = iDragonRenderArgs.getReaderClient().getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "args.readerClient.readerConfig");
        if (readerConfig.isDebug()) {
            Paint.Style style = iDragonRenderArgs.getPaint().getStyle();
            Intrinsics.checkExpressionValueIsNotNull(style, "args.paint.style");
            iDragonRenderArgs.getPaint().setStyle(Paint.Style.STROKE);
            Iterator<IDragonLine> it2 = this.lineList.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                IDragonLine next2 = it2.next();
                iDragonRenderArgs.getPaint().setColor(-16711936);
                iDragonRenderArgs.getCanvas().drawRect(next2.getRenderRectF(), iDragonRenderArgs.getPaint());
                RectF rectF = next2.getRectF();
                float margin = rectF.top - next2.getMargin(Margin.TOP);
                float margin2 = rectF.bottom + next2.getMargin(Margin.BOTTOM);
                float margin3 = rectF.left - next2.getMargin(Margin.LEFT);
                float margin4 = rectF.right + next2.getMargin(Margin.RIGHT);
                TextPaint paint = iDragonRenderArgs.getPaint();
                if (i2 % 2 == 0) {
                    i = -1;
                } else {
                    i = -3355444;
                }
                paint.setColor(i);
                iDragonRenderArgs.getCanvas().drawRect(margin3, margin, margin4, margin2, iDragonRenderArgs.getPaint());
                i2++;
            }
            iDragonRenderArgs.getPaint().setStyle(style);
        }
        IReaderConfig readerConfig2 = iDragonRenderArgs.getReaderClient().getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig2, "args.readerClient.readerConfig");
        int theme = readerConfig2.getTheme();
        if (this.currentTheme != theme) {
            this.currentTheme = theme;
            dispatchThemeChanged(iDragonRenderArgs, theme);
        }
        IReaderMonitor readerMonitor = iDragonRenderArgs.getReaderClient().getReaderMonitor();
        Intrinsics.checkExpressionValueIsNotNull(readerMonitor, "args.readerClient.readerMonitor");
        TimeAccumulatorExKt.recordAll(timeAccumulator, readerMonitor, true, iDragonRenderArgs.getReaderClient().getOptimizeConfig().fastSpannable());
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public void dispatchThemeChanged(IDragonRenderArgs iDragonRenderArgs, int i) {
        onThemeChanged(iDragonRenderArgs, i);
        Iterator<IDragonLine> it = this.lineList.iterator();
        while (it.hasNext()) {
            it.next().dispatchThemeChanged(iDragonRenderArgs, i);
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setBlock(Direction direction, boolean z) {
        if (direction == Direction.PREVIOUS) {
            this.blockArray[1] = z;
        } else {
            if (direction != Direction.NEXT) {
                return;
            }
            this.blockArray[0] = z;
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setTag(String str, Object obj) {
        if (str != null && str.length() != 0) {
            if (obj == null) {
                this.tagMap.remove(str);
            } else {
                this.tagMap.put(str, obj);
            }
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public final void setBackgroundBitmap(RectF rectF, Bitmap bitmap) {
        float f = 0;
        if (rectF.width() > f && rectF.height() > f && bitmap != null && !bitmap.isRecycled()) {
            this.backgroundRect.set(rectF);
            this.backgroundBitmap = bitmap;
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public int getDesireHeight(ReaderClient readerClient, int i) {
        int iHeight;
        IReaderConfig readerConfig = readerClient.getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        VerticalConfig verticalConfig = readerConfig.getVerticalConfig();
        Intrinsics.checkExpressionValueIsNotNull(verticalConfig, "client.readerConfig.verticalConfig");
        if (verticalConfig.compressLayout) {
            IReaderConfig readerConfig2 = readerClient.getReaderConfig();
            Intrinsics.checkExpressionValueIsNotNull(readerConfig2, "client.readerConfig");
            int pageTurnMode = readerConfig2.getPageTurnMode();
            if ((pageTurnMode == 4 || pageTurnMode == 5) && (iHeight = (int) getDirtyRect().height()) != 0) {
                Object tag = getTag("flag_force_screen");
                if ((tag instanceof Boolean) && ((Boolean) tag).booleanValue() && iHeight < i) {
                    return -1;
                }
                return iHeight;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchVisibilityChanged(com.dragon.reader.lib.parserlevel.model.page.IDragonPage.VisibleState r10, android.graphics.RectF r11) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.parserlevel.model.page.AbsDragonPage.dispatchVisibilityChanged(com.dragon.reader.lib.parserlevel.model.page.IDragonPage$VisibleState, android.graphics.RectF):void");
    }

    @Override // com.dragon.reader.lib.parserlevel.model.page.IDragonPage
    public boolean dispatchTouchEvent(MotionEvent motionEvent, ReaderClient readerClient, boolean z) {
        Iterator<IDragonLine> it = this.lineList.iterator();
        boolean zDispatchTouchEvent = false;
        while (it.hasNext()) {
            IDragonLine next = it.next();
            if (next.containsPointF(motionEvent.getX(), motionEvent.getY()) && ((zDispatchTouchEvent = zDispatchTouchEvent | next.dispatchTouchEvent(motionEvent, readerClient, z)))) {
                return zDispatchTouchEvent;
            }
        }
        return zDispatchTouchEvent | onTouchEvent(motionEvent, readerClient, z);
    }
}
