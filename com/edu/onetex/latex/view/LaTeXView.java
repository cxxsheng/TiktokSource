package com.edu.onetex.latex.view;

import X.C0XNL;
import X.C2220051Bo0;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.edu.onetex.latex.LaTeXParam;
import com.edu.onetex.latex.graphic.Graphics2D;
import com.edu.onetex.latex.icon.LaTeXIcon;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class LaTeXView extends FrameLayout {
    public HashMap _$_findViewCache;
    public final Paint bgPaint;
    public final Graphics2D g2;
    public LaTeXIcon teXIcon;

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public boolean com_edu_onetex_latex_view_LaTeXView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_edu_onetex_latex_view_LaTeXView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final Paint getBgPaint() {
        return this.bgPaint;
    }

    public final Graphics2D getG2() {
        return this.g2;
    }

    public final LaTeXIcon getTeXIcon() {
        return this.teXIcon;
    }

    private final void enableOnDraw() {
        setWillNotDraw(false);
    }

    private final int measureHeight() {
        int height;
        LaTeXIcon laTeXIcon = this.teXIcon;
        if (laTeXIcon != null) {
            height = laTeXIcon.getHeight();
        } else {
            height = 0;
        }
        return height + getPaddingTop() + getPaddingBottom();
    }

    private final int measureWidth() {
        LaTeXParam latexParam;
        C2220051Bo0 texWidthSize;
        float f;
        LaTeXIcon laTeXIcon = this.teXIcon;
        if (laTeXIcon != null && (latexParam = laTeXIcon.getLatexParam()) != null && (texWidthSize = latexParam.getTexWidthSize()) != null) {
            int i = texWidthSize.LIZJ;
            if (i != 0) {
                if (i != 1 && i != 2) {
                    f = texWidthSize.LIZIZ;
                } else {
                    float f2 = texWidthSize.LIZIZ;
                    float f3 = texWidthSize.LIZ;
                    f = 0.5f + (f2 * f3);
                }
            } else {
                f = texWidthSize.LIZIZ;
            }
            return (int) f;
        }
        return 0;
    }

    public final void setTeXIcon(LaTeXIcon laTeXIcon) {
        this.teXIcon = laTeXIcon;
    }

    public LaTeXView(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LaTeXIcon laTeXIcon = this.teXIcon;
        if (laTeXIcon != null) {
            canvas.save();
            if (laTeXIcon.getLatexParam().getBackgroundColor() != 0) {
                this.bgPaint.setColor(laTeXIcon.getLatexParam().getBackgroundColor());
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.bgPaint);
            }
            this.g2.setCanvas(canvas);
            laTeXIcon.setForeground(laTeXIcon.getLatexParam().getForegroundColor());
            laTeXIcon.paintIcon(this.g2, 0, 0);
            canvas.restore();
        }
    }

    public final void bindTexIcon(LaTeXIcon teXIcon) {
        Intrinsics.checkNotNullParameter(teXIcon, "teXIcon");
        this.teXIcon = teXIcon;
        List<ILaTeXView> iTeXViewList = teXIcon.getITeXViewList();
        this.g2.setCustomViewList(iTeXViewList);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (teXIcon.getCustomViewList().isEmpty() && (!iTeXViewList.isEmpty())) {
            LinkedList linkedList = new LinkedList();
            for (ILaTeXView iLaTeXView : iTeXViewList) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                linkedList.add(iLaTeXView.getAndroidView(context));
            }
            teXIcon.setCustomViewList(linkedList);
        }
        List<View> customViewList = teXIcon.getCustomViewList();
        if ((!customViewList.isEmpty()) && customViewList.size() == iTeXViewList.size()) {
            int size = customViewList.size();
            for (int i = 0; i < size; i++) {
                View view = customViewList.get(i);
                ILaTeXView iLaTeXView2 = iTeXViewList.get(i);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams((int) iLaTeXView2.getViewWidth(), (int) iLaTeXView2.getViewHeight());
                ViewParent parent = view.getParent();
                if (!(parent instanceof ViewGroup)) {
                    parent = null;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                addView(view, layoutParams);
                view.setVisibility(8);
            }
        }
        requestLayout();
    }

    public LaTeXView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(measureWidth(), measureHeight());
    }

    public static boolean com_edu_onetex_latex_view_LaTeXView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LaTeXView laTeXView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(laTeXView.com_edu_onetex_latex_view_LaTeXView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, laTeXView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaTeXView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g2 = new Graphics2D(context, null);
        this.bgPaint = new Paint(1);
        enableOnDraw();
    }
}
