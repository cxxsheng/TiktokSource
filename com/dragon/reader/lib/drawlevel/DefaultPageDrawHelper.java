package com.dragon.reader.lib.drawlevel;

import X.C2214001BeF;
import X.C2216321Bhz;
import X.InterfaceC2216411Bi8;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.interfaces.IPageDrawHelper;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.marking.MarkingHelper;
import com.dragon.reader.lib.marking.MarkingPointer;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.parserlevel.model.page.ContentPage;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.parserlevel.model.page.InterceptPageData;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Locale;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class DefaultPageDrawHelper implements IPageDrawHelper {
    public C2216321Bhz b;
    public int currentTheme;
    public InterfaceC2216411Bi8 d;
    public ReaderClient readerClient;
    public final Rect a = new Rect();
    public final Rect mBottomRect = new Rect();
    public int c = -1;

    public void LJFF(PageView pageView) {
    }

    public void LJI(IDragonPage iDragonPage, Canvas canvas, Rect rect, FrameLayout frameLayout, Paint paint) {
    }

    public void beforeCalculateRect(PageView pageView, Rect rect) {
    }

    @Override // com.dragon.reader.lib.interfaces.IPageDrawHelper
    public final boolean disableDraw() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IPageDrawHelper
    public final void onAttached(PageView pageView) {
    }

    public void onClientAttached() {
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        this.readerClient = null;
    }

    @Override // com.dragon.reader.lib.interfaces.IPageDrawHelper
    public final void onDetached(PageView pageView) {
    }

    @Override // com.dragon.reader.lib.interfaces.IPageDrawHelper
    public final ReaderClient getReaderClient() {
        return this.readerClient;
    }

    public IReaderConfig getReaderConfig() {
        return this.readerClient.getReaderConfig();
    }

    @Override // com.dragon.reader.lib.interfaces.IPageDrawHelper
    public final void setMarkingDrawHelper(InterfaceC2216411Bi8 interfaceC2216411Bi8) {
        this.d = interfaceC2216411Bi8;
    }

    public void setMaxTitleWidth(int i) {
        this.c = i;
    }

    public float getExtraInfoTextSize(Context context) {
        return ReaderUtils.LJI(context, 14.0f);
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        this.readerClient = readerClient;
        onClientAttached();
    }

    public boolean isTopBottomUnavailable(IDragonPage iDragonPage) {
        if (iDragonPage != null && !iDragonPage.getLineList().isEmpty() && !getReaderConfig().isUpDownPageMode()) {
            return iDragonPage instanceof InterceptPageData;
        }
        return true;
    }

    public String getPagePercent(Context context, IDragonPage iDragonPage) {
        int size = this.readerClient.getCatalogProvider().getSize();
        if ((iDragonPage instanceof ContentPage) && size != 0) {
            float f = size;
            float index = (this.readerClient.getCatalogProvider().getIndex(((ContentPage) iDragonPage).getChapterId()) * 1.0f) / f;
            float index2 = (((((r0 + 1) * 1.0f) / f) - index) * (r8.getIndex() + 1)) / r8.getContentCount();
            if (index >= 0.0f && index2 >= 0.0f) {
                return String.format(Locale.getDefault(), "%.2f%%", Float.valueOf((index + index2) * 100.0f));
            }
            return "";
        }
        return "";
    }

    @Override // com.dragon.reader.lib.interfaces.IPageDrawHelper
    public final void onCalculateRect(PageView pageView, Rect rect) {
        beforeCalculateRect(pageView, rect);
        Context context = pageView.getContext();
        int marginTop = getReaderConfig().getMarginTop();
        int marginBottom = getReaderConfig().getMarginBottom();
        int marginLeft = getReaderConfig().getMarginLeft();
        int marginRight = getReaderConfig().getMarginRight();
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        Rect rect2 = new Rect();
        rect2.set(rect);
        if (getReaderConfig().isUpDownPageMode()) {
            rect2.set(rect2.left + marginLeft, rect2.top, rect2.right - marginRight, rect2.bottom);
        } else {
            rect2.set(rect2.left + marginLeft, rect2.top + marginTop, rect2.right - marginRight, rect2.bottom - marginBottom);
            rect2.top += getReaderConfig().getConcaveHeight();
            this.a.set(i, i2, i3, marginTop + i2);
            Rect rect3 = this.a;
            rect3.set(rect3.left + marginLeft, rect3.top, rect3.right - marginRight, rect3.bottom);
            this.a.top += ReaderUtils.dp2px(context, 15) + getReaderConfig().getConcaveHeight();
            this.a.bottom += getReaderConfig().getConcaveHeight();
            this.mBottomRect.set(i, i4 - marginBottom, i3, i4);
            Rect rect4 = this.mBottomRect;
            rect4.set(rect4.left + marginLeft, rect4.top, rect4.right - marginRight, rect4.bottom);
        }
        ReaderLog.LIZ(3, "PageDrawHelper-before-dispatch", "pageView: %s, height:%d, content rect: %s", pageView.getViewTag(), Integer.valueOf(pageView.getMeasuredHeight()), rect2.toString());
        LJFF(pageView);
        this.readerClient.getRectProvider().dispatch(rect2);
        ReaderLog.LIZ(3, "PageDrawHelper-dispatch", "pageView: %s, height:%d, content rect: %s", pageView.getViewTag(), Integer.valueOf(pageView.getMeasuredHeight()), rect2.toString());
    }

    @Override // com.dragon.reader.lib.interfaces.IPageDrawHelper
    public final void onDispatchDraw(IDragonPage iDragonPage, PageView pageView, Canvas canvas, TextPaint textPaint) throws JSONException {
        MarkingPointer markingPointer;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (iDragonPage != null) {
            textPaint.reset();
            textPaint.setAntiAlias(true);
            textPaint.setTypeface(null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iDragonPage.getChapterId());
            sb.append(iDragonPage.getIndex());
            StringBuilderCache.release(sb);
            C2216321Bhz c2216321Bhz = this.b;
            if (c2216321Bhz == null) {
                this.b = new C2216321Bhz(this.readerClient, pageView, canvas, textPaint);
            } else {
                c2216321Bhz.LIZIZ = pageView;
                c2216321Bhz.LIZJ = canvas;
                c2216321Bhz.LIZLLL = textPaint;
            }
            iDragonPage.dispatchRender(this.b);
        }
        drawTopContent(iDragonPage, pageView.getContext(), canvas, this.a, textPaint);
        LJI(iDragonPage, canvas, this.mBottomRect, pageView, textPaint);
        if (this.d != null && !this.readerClient.getReaderConfig().isUpDownPageMode()) {
            MarkingHelper markingHelper = (MarkingHelper) this.d;
            if (!markingHelper.LJIIL() && (markingPointer = markingHelper.LJIIL) != null && markingHelper.LJIILIIL != null) {
                markingPointer.LIZ(iDragonPage, canvas, textPaint, true);
                markingHelper.LJIILIIL.LIZ(iDragonPage, canvas, textPaint, false);
            }
        }
        int chineseEnglishLayoutLine = this.readerClient.getOptimizeConfig().getChineseEnglishLayoutLine();
        IReaderMonitor readerMonitor = this.readerClient.getReaderMonitor();
        int iFastSpannable = this.readerClient.getOptimizeConfig().fastSpannable();
        long j = C2214001BeF.LIZ;
        if (j > 0) {
            C2214001BeF.LIZ(readerMonitor, "bdreader_first_enter_duration", j, iFastSpannable, chineseEnglishLayoutLine);
            C2214001BeF.LIZ = 0L;
        }
        C2214001BeF.LIZ(this.readerClient.getReaderMonitor(), "bdreader_text_page_render_duration", jElapsedRealtime, this.readerClient.getOptimizeConfig().fastSpannable(), chineseEnglishLayoutLine);
        if (ReaderUtils.isEpub(this.readerClient)) {
            C2214001BeF.LIZ(this.readerClient.getReaderMonitor(), "bdreader_text_page_render_duration_epub", jElapsedRealtime, this.readerClient.getOptimizeConfig().fastSpannable(), chineseEnglishLayoutLine);
        }
    }

    public void drawTopContent(IDragonPage iDragonPage, Context context, Canvas canvas, Rect rect, Paint paint) {
        if (isTopBottomUnavailable(iDragonPage) || TextUtils.isEmpty(iDragonPage.getName())) {
            return;
        }
        String name = iDragonPage.getName();
        paint.reset();
        paint.setAntiAlias(true);
        paint.setTypeface(null);
        paint.setColor(getReaderConfig().getLightTextColor());
        paint.setTextSize(getExtraInfoTextSize(context));
        if (this.c <= 0) {
            this.c = ReaderUtils.dp2px(this.readerClient.getContext(), CameraPositionSearchWaitTime.DEFAULT);
        }
        if (paint.measureText(name) > this.c) {
            int iBreakText = paint.breakText(name, true, this.c - paint.measureText("..."), null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name.substring(0, iBreakText));
            sb.append("...");
            name = StringBuilderCache.release(sb);
        }
        canvas.drawText(name, rect.left, rect.top + ReaderUtils.dp2px(context, 16), paint);
    }
}
