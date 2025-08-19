package com.dragon.reader.lib.drawlevel.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.dragon.reader.lib.interfaces.IPageDrawHelper;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.vertical.VerticalConfig;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes43.dex */
public class PageViewLayout extends FrameLayout {
    public final RectF a;
    public final PageView b;
    public IPageDrawHelper c;
    public final int d;

    public PageView getSinglePageView() {
        return this.b;
    }

    public IDragonPage getPageData() {
        return this.b.getPageData();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    public int getLayoutIndex() {
        Object tag = getTag(R.id.syx);
        if (tag != null) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    public final void LIZ() {
        Object parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            this.a.setEmpty();
        } else {
            float bottom = ((View) parent).getBottom();
            if (getBottom() > 0 && getTop() < bottom) {
                if (getTop() < 0) {
                    int iAbs = Math.abs(getTop());
                    if (getBottom() <= bottom) {
                        this.a.set(0.0f, iAbs, getWidth(), getHeight());
                    } else {
                        this.a.set(0.0f, iAbs, getWidth(), iAbs + r4.getHeight());
                    }
                } else if (getTop() > 0) {
                    if (getBottom() <= bottom) {
                        this.a.set(0.0f, 0.0f, getWidth(), getHeight());
                    } else {
                        this.a.set(0.0f, 0.0f, getWidth(), (r4.getHeight() - getTop()) + 0.0f);
                    }
                } else if (getBottom() <= bottom) {
                    this.a.set(0.0f, 0.0f, getWidth(), getHeight());
                } else {
                    this.a.set(0.0f, 0.0f, getWidth(), r4.getHeight());
                }
            } else {
                this.a.setEmpty();
            }
        }
        PageView pageView = this.b;
        RectF rectF = this.a;
        if (pageView.d != null) {
            if (rectF.isEmpty()) {
                pageView.d.dispatchVisibilityChanged(IDragonPage.VisibleState.GONE, rectF);
            } else if (rectF.height() == pageView.getMeasuredHeight() && rectF.width() == pageView.getMeasuredWidth()) {
                pageView.d.dispatchVisibilityChanged(IDragonPage.VisibleState.VISIBLE, rectF);
            } else {
                pageView.d.dispatchVisibilityChanged(IDragonPage.VisibleState.PARTIAL_VISIBLE, rectF);
            }
        }
        PageView pageView2 = this.b;
        RectF rectF2 = this.a;
        IDragonPage iDragonPage = pageView2.d;
        if (iDragonPage != null && !iDragonPage.getLineList().isEmpty()) {
            pageView2.d.dispatchPageScrollVertically(rectF2);
        }
    }

    public void setPageData(IDragonPage iDragonPage) {
        this.b.setPageData(iDragonPage);
    }

    public void setLayoutIndex(int i) {
        setTag(R.id.syx, Integer.valueOf(i));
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
        this.c = iPageDrawHelper;
        this.b.setDrawHelper(iPageDrawHelper);
        if (iPageDrawHelper.getReaderClient().getReaderConfig().isDebug()) {
            int i = this.d;
            if (i == 0) {
                this.b.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF527EB0"));
                this.b.setViewTag("blue");
            } else if (i == 1) {
                this.b.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FBE1B1"));
                this.b.setViewTag("yellow");
            } else {
                this.b.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#98A394"));
                this.b.setViewTag("green");
            }
        }
    }

    public PageViewLayout(Context context, int i) {
        super(context);
        this.a = new RectF();
        this.d = i;
        PageView pageView = new PageView(context);
        this.b = pageView;
        pageView.setId(R.id.xmu);
        SceneContextHookUtil.setViewInvokePoint(pageView, "com.dragon.reader.lib.drawlevel.view.PageViewLayout.<init>()");
        addView(pageView);
    }

    public void dispatchPageVisibility(int i, boolean z) {
        if (!ReaderUtils.LIZLLL(i)) {
            LIZ();
            return;
        }
        IDragonPage iDragonPage = this.b.d;
        if (iDragonPage == null) {
            return;
        }
        if (z) {
            iDragonPage.dispatchVisibilityChanged(IDragonPage.VisibleState.VISIBLE, new RectF(0.0f, 0.0f, r1.getMeasuredWidth(), r1.getMeasuredHeight()));
        } else {
            iDragonPage.dispatchVisibilityChanged(IDragonPage.VisibleState.GONE, new RectF());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        IPageDrawHelper iPageDrawHelper = this.c;
        if (iPageDrawHelper != null && iPageDrawHelper.getReaderClient() != null) {
            VerticalConfig verticalConfig = this.c.getReaderClient().getReaderConfig().getVerticalConfig();
            if (verticalConfig != null && verticalConfig.compressLayout) {
                int pageTurnMode = this.c.getReaderClient().getReaderConfig().getPageTurnMode();
                if (pageTurnMode != 5 && pageTurnMode != 4) {
                    super.onMeasure(i, i2);
                    return;
                }
                int childCount = getChildCount();
                int measuredHeight = 0;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                    measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PageView) {
                        measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                    }
                }
                setMeasuredDimension(View.MeasureSpec.getSize(i), measuredHeight);
                return;
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b.getViewTag();
        IPageDrawHelper iPageDrawHelper = this.c;
        if (iPageDrawHelper != null && iPageDrawHelper.getReaderClient() != null) {
            this.c.getReaderClient().getReaderConfig().isDebug();
        }
    }
}
