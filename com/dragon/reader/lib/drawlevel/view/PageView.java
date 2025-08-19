package com.dragon.reader.lib.drawlevel.view;

import X.C0XNL;
import X.C2214001BeF;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextPaint;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.interfaces.IPageDrawHelper;
import com.dragon.reader.lib.model.RenderConfig$RenderType;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.monitor.duration.DurationMonitor;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.vertical.VerticalConfig;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.log.ReaderLogX;
import com.dragon.reader.lib.utils.ListProxy;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class PageView extends FrameLayout {
    public TextPaint a;
    public final Rect b;
    public boolean c;
    public IDragonPage d;
    public IPageDrawHelper e;
    public boolean f;

    public Rect getDrawPageRect() {
        return this.b;
    }

    public IDragonPage getPageData() {
        return this.d;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -2);
    }

    public String getViewTag() {
        Object tag = getTag(R.id.t3__res_0x7f0a83d5);
        if (tag != null) {
            return (String) tag;
        }
        return "";
    }

    public final void LIZ() {
        if (this.b.isEmpty()) {
            if (getMeasuredWidth() <= 0) {
                return;
            } else {
                LIZIZ();
            }
        }
        try {
            this.e.onCalculateRect(this, this.b);
        } catch (Exception e) {
            ReaderLog.i("计算绘制出现异常，error = %s", Log.getStackTraceString(e));
        }
    }

    public final void LIZIZ() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        this.b.set(paddingLeft, paddingTop, (getMeasuredWidth() + paddingLeft) - getPaddingRight(), (getMeasuredHeight() + paddingTop) - getPaddingBottom());
    }

    public void setViewTag(String str) {
        setTag(R.id.t3__res_0x7f0a83d5, str);
    }

    public PageView(Context context) {
        super(context);
        this.a = new TextPaint(1);
        this.b = new Rect();
        this.c = false;
        this.f = false;
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Biu
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                PageView pageView = this.a;
                pageView.c = true;
                pageView.e.onAttached(pageView);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                PageView pageView = this.a;
                pageView.c = false;
                pageView.e.onDetached(pageView);
                PageView pageView2 = this.a;
                IDragonPage iDragonPage = pageView2.d;
                if (iDragonPage != null) {
                    iDragonPage.dispatchDetachToPageView(pageView2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
            }
        });
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setDrawHelper(IPageDrawHelper iPageDrawHelper) {
        if (this.e == iPageDrawHelper) {
            return;
        }
        this.e = iPageDrawHelper;
        if (this.c) {
            iPageDrawHelper.onAttached(this);
        }
        ReaderClient readerClient = iPageDrawHelper.getReaderClient();
        if (readerClient != null && readerClient.getOptimizeConfig().useDragonTextPaint()) {
            this.a = new TextPaint() { // from class: X.0FJO
                @Override // android.graphics.Paint
                public final void reset() {
                    setColorFilter(null);
                    setMaskFilter(null);
                    setPathEffect(null);
                    setShader(null);
                    setTypeface(null);
                    setXfermode(null);
                    if (Build.VERSION.SDK_INT >= 24) {
                        setTextLocales(LocaleList.getAdjustedDefault());
                    }
                    setElegantTextHeight(false);
                    setFontFeatureSettings("");
                    clearShadowLayer();
                }
            };
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            try {
                IDragonPage iDragonPage = this.d;
                if (iDragonPage != null) {
                    Bitmap backgroundBitmap = iDragonPage.getBackgroundBitmap();
                    RectF backgroundRect = iDragonPage.getBackgroundRect();
                    if (!backgroundRect.isEmpty() && backgroundBitmap != null && !backgroundBitmap.isRecycled()) {
                        canvas.drawBitmap(backgroundBitmap, (Rect) null, backgroundRect, (Paint) null);
                    }
                }
                this.f = true;
                this.e.onDispatchDraw(this.d, this, canvas, this.a);
            } catch (Exception e) {
                ReaderLog.e("阅读器绘制有异常出现，error = %s", Log.getStackTraceString(e));
            }
        } finally {
            this.f = false;
        }
    }

    public void setPageData(IDragonPage iDragonPage) {
        IDragonPage iDragonPage2 = this.d;
        if (iDragonPage2 == iDragonPage) {
            return;
        }
        if (iDragonPage2 != null) {
            iDragonPage2.dispatchDetachToPageView(this);
        }
        this.d = iDragonPage;
        if (iDragonPage != null) {
            iDragonPage.dispatchAttachToPageView(this);
        }
        HashSet hashSet = new HashSet(4);
        IDragonPage iDragonPage3 = this.d;
        if (iDragonPage3 != null) {
            Iterator<IDragonLine> it = iDragonPage3.getLineList().iterator();
            while (it.hasNext()) {
                IDragonLine next = it.next();
                if (next.getView() != null) {
                    hashSet.add(next.getView());
                }
                List<IDragonLine.IDragonBlock> blockList = next.getBlockList();
                if (!blockList.isEmpty()) {
                    for (IDragonLine.IDragonBlock iDragonBlock : blockList) {
                        if (iDragonBlock != null && iDragonBlock.getView() != null) {
                            hashSet.add(iDragonBlock.getView());
                        }
                    }
                }
            }
        }
        if (hashSet.isEmpty()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        } else if (getChildCount() > 0) {
            int childCount = getChildCount();
            View[] viewArr = new View[childCount];
            for (int i = 0; i < getChildCount(); i++) {
                viewArr[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View view = viewArr[i2];
                if (!hashSet.contains(view)) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
                    } catch (Throwable th) {
                        ReaderLogX readerLogX = ReaderLogX.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[cleanPageLayout-removeViewInLayout], error:");
                        sb.append(th.toString());
                        readerLogX.error("PageView", StringBuilderCache.release(sb));
                    }
                }
            }
        }
        requestLayout();
        postInvalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) throws JSONException {
        ReaderClient readerClient;
        int size;
        String str;
        ListProxy<IDragonLine> lineList;
        IPageDrawHelper iPageDrawHelper = this.e;
        if (iPageDrawHelper != null && iPageDrawHelper.disableDraw()) {
            return;
        }
        long jRecordStart = DurationMonitor.recordStart();
        super.draw(canvas);
        IPageDrawHelper iPageDrawHelper2 = this.e;
        if (iPageDrawHelper2 != null && (readerClient = iPageDrawHelper2.getReaderClient()) != null) {
            int pageTurnMode = this.e.getReaderClient().getReaderConfig().getPageTurnMode();
            IDragonPage iDragonPage = this.d;
            if (iDragonPage != null && (lineList = iDragonPage.getLineList()) != null) {
                size = lineList.size();
            } else {
                size = 0;
            }
            int readerType = readerClient.getReaderConfig().getReaderType(readerClient.getBookProviderProxy().getBookId());
            IReaderMonitor readerMonitor = readerClient.getReaderMonitor();
            int value = RenderConfig$RenderType.SINGLE_PAGE.getValue();
            HashMap map = new HashMap();
            map.put("line_size", String.valueOf(size));
            HashMap map2 = new HashMap();
            map2.put("turn_mode", String.valueOf(pageTurnMode));
            map2.put("render_config", String.valueOf(value));
            map2.put("draw_line", String.valueOf(false));
            DurationMonitor durationMonitor = DurationMonitor.LIZ;
            if (readerType != 0 && readerType != 1) {
                if (readerType != 2 && readerType != 3) {
                    if (readerType != 4) {
                        str = "bdreader_draw_unknown";
                    } else {
                        str = "bdreader_draw_english";
                    }
                } else {
                    str = "bdreader_draw_epub";
                }
            } else {
                str = "bdreader_draw_normal";
            }
            long jNanoTime = System.nanoTime() - jRecordStart;
            durationMonitor.getClass();
            DurationMonitor.LIZ(readerMonitor, str, jNanoTime, map2, map);
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        HashMap map3 = new HashMap();
        map3.put("canvas_width", String.valueOf(width));
        map3.put("canvas_height", String.valueOf(height));
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map3.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            C2214001BeF.LIZIZ("bdreader_d_page_canvas", new JSONObject(), jSONObject, null);
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        VerticalConfig verticalConfig;
        int pageTurnMode;
        ReaderClient readerClient = this.e.getReaderClient();
        if (readerClient != null && (verticalConfig = readerClient.getReaderConfig().getVerticalConfig()) != null && verticalConfig.compressLayout && this.d != null && ((pageTurnMode = readerClient.getReaderConfig().getPageTurnMode()) == 4 || pageTurnMode == 5)) {
            Object tag = this.d.getTag("flag_force_screen");
            if (!(tag instanceof Boolean) || !((Boolean) tag).booleanValue()) {
                if (this.d.isInfinite() && getChildCount() > 0) {
                    i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
                } else {
                    int iHeight = (int) this.d.getDirtyRect().height();
                    if (iHeight > 0 && iHeight < View.MeasureSpec.getMode(i2)) {
                        i2 = View.MeasureSpec.makeMeasureSpec(iHeight, 1073741824);
                    }
                }
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        int i2;
        int i3;
        super.addView(view, i, layoutParams);
        if (this.e.getReaderClient().getOptimizeConfig().enableAddViewRenderOpt() && this.f && view != null && view.getVisibility() == 0) {
            measureChildWithMargins(view, View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), 0, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824), 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i4 = layoutParams2.gravity;
            if (i4 == -1) {
                i4 = 8388659;
            }
            int i5 = i4 & 112;
            int paddingLeft = getPaddingLeft();
            int right = (getRight() - getLeft()) - getPaddingRight();
            int paddingTop = getPaddingTop();
            int bottom = (getBottom() - getTop()) - getPaddingBottom();
            int i6 = i4 & 7;
            if (i6 != 1) {
                if (i6 != 5) {
                    i2 = paddingLeft + layoutParams2.leftMargin;
                } else {
                    i2 = (right - measuredWidth) - layoutParams2.rightMargin;
                }
            } else {
                i2 = ((paddingLeft + (((right - paddingLeft) - measuredWidth) / 2)) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
            }
            if (i5 != 16) {
                if (i5 == 48 || i5 != 80) {
                    int i7 = layoutParams2.topMargin;
                    i3 = paddingTop + i7;
                } else {
                    i3 = (bottom - measuredHeight) - layoutParams2.bottomMargin;
                }
            } else {
                i3 = ((paddingTop + (((bottom - paddingTop) - measuredHeight) / 2)) + layoutParams2.topMargin) - layoutParams2.bottomMargin;
            }
            view.layout(i2, i3, measuredWidth + i2, measuredHeight + i3);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZIZ();
        LIZ();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        getViewTag();
        IPageDrawHelper iPageDrawHelper = this.e;
        if (iPageDrawHelper != null && iPageDrawHelper.getReaderClient() != null) {
            this.e.getReaderClient().getReaderConfig().isDebug();
        }
    }
}
