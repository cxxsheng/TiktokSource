package com.lynx.tasm.behavior.ui;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.shapes.BasicShape;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes46.dex */
public abstract class UIGroup<T extends ViewGroup> extends LynxUI<T> implements IDrawChildHook {
    public int mCurrentDrawIndex;
    public LynxBaseUI mCurrentDrawUI;
    public ViewGroupDrawingOrderHelper mDrawingOrderHelper;
    public boolean mIsInsertViewCalled;
    public Rect mOverflowClipRect;
    public static WeakHashMap<View, Integer> mZIndexHash = new WeakHashMap<>();
    public static final float[] mEventCoords = new float[2];
    public static final PointF mTempPoint = new PointF();
    public static final float[] mMatrixTransformCoords = new float[2];
    public static final Matrix mInverseMatrix = new Matrix();

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public void afterDraw(Canvas canvas) {
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public void afterDrawChild(Canvas canvas, View view, long j) {
    }

    public boolean enableAutoClipRadius() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return false;
    }

    public View getAccessibilityHostView() {
        return this.mView;
    }

    public View getRealParentView() {
        return this.mView;
    }

    public boolean isInsertViewCalled() {
        return this.mIsInsertViewCalled;
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public void performLayoutChildrenUI() {
        layoutChildren();
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public void performMeasureChildrenUI() {
        measureChildren();
    }

    public int getChildCount() {
        return this.mChildren.size();
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public boolean hasOverlappingRendering() {
        return hasOverlappingRenderingEnabled();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
        dispatchOnAttach();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        dispatchOnDetach();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        if (!this.mView.isLayoutRequested()) {
            return;
        }
        super.layout();
        layoutChildren();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        if (!this.mView.isLayoutRequested()) {
            return;
        }
        measureChildren();
        super.measure();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
    }

    public void dispatchOnAttach() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().onAttach();
        }
    }

    public void dispatchOnDetach() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().onDetach();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        super.initialize();
        this.mDrawingOrderHelper = new ViewGroupDrawingOrderHelper(getView());
        T t2 = this.mView;
        if (t2 instanceof IDrawChildHook.IDrawChildHookBinding) {
            ((IDrawChildHook.IDrawChildHookBinding) t2).bindDrawChildHook(this);
        }
    }

    public void measureChildren() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().measure();
        }
    }

    public void updateDrawingOrder() {
        this.mDrawingOrderHelper.update();
        setChildrenDrawingOrderEnabledHelper(this.mDrawingOrderHelper.shouldEnableCustomDrawingOrder());
        invalidate();
    }

    public void layoutChildren() {
        for (int i = 0; i < this.mChildren.size(); i++) {
            LynxBaseUI lynxBaseUI = this.mChildren.get(i);
            if (!needCustomLayout()) {
                if (!lynxBaseUI.isFlatten()) {
                    lynxBaseUI.layout();
                } else {
                    ((LynxFlattenUI) lynxBaseUI).layout(lynxBaseUI.getOriginLeft(), lynxBaseUI.getOriginTop(), null);
                }
            } else if (lynxBaseUI instanceof UIGroup) {
                ((UIGroup) lynxBaseUI).layoutChildren();
            }
        }
    }

    public void removeAll() {
        for (LynxBaseUI lynxBaseUI = this.mDrawHead; lynxBaseUI != null; lynxBaseUI = lynxBaseUI.mNextDrawUI) {
            lynxBaseUI.setDrawParent(null);
        }
        this.mDrawHead = null;
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().setParent(null);
        }
        this.mChildren.clear();
        T t2 = this.mView;
        if (t2 != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) t2);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
    }

    public UIGroup(LynxContext lynxContext) {
        this(lynxContext, null);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getIndex(LynxBaseUI lynxBaseUI) {
        return this.mChildren.indexOf(lynxBaseUI);
    }

    public static Integer getViewZIndex(View view) {
        return mZIndexHash.get(view);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public LynxBaseUI getChildAt(int i) {
        return this.mChildren.get(i);
    }

    public boolean onRemoveChild(LynxBaseUI lynxBaseUI) {
        if (!this.mChildren.remove(lynxBaseUI)) {
            return false;
        }
        lynxBaseUI.setParent(null);
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI lynxBaseUI) {
        if (onRemoveChild(lynxBaseUI)) {
            removeView(lynxBaseUI);
        }
    }

    private void onRemoveChildUI(LynxUI lynxUI) {
        if (!LynxUI.ENABLE_ZINDEX) {
            return;
        }
        this.mDrawingOrderHelper.handleRemoveView(lynxUI.getView());
        setChildrenDrawingOrderEnabledHelper(this.mDrawingOrderHelper.shouldEnableCustomDrawingOrder());
    }

    private void setChildrenDrawingOrderEnabledHelper(boolean z) {
        T t2 = this.mView;
        if (t2 instanceof AndroidView) {
            ((AndroidView) t2).setChildrenDrawingOrderEnabled(z);
        } else {
            if (!(t2 instanceof UIBody.UIBodyView)) {
                return;
            }
            ((UIBody.UIBodyView) t2).setChildrenDrawingOrderEnabled(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public void afterDispatchDraw(Canvas canvas) {
        for (LynxBaseUI lynxBaseUI = this.mCurrentDrawUI; lynxBaseUI != null; lynxBaseUI = lynxBaseUI.mNextDrawUI) {
            if (lynxBaseUI.isFlatten() && !(lynxBaseUI instanceof UIShadowProxy)) {
                drawChild((LynxFlattenUI) lynxBaseUI, canvas);
            }
        }
    }

    public void insertView(LynxUI lynxUI) {
        int i = -1;
        for (LynxBaseUI lynxBaseUI = this.mDrawHead; lynxBaseUI != null; lynxBaseUI = lynxBaseUI.mNextDrawUI) {
            if (lynxBaseUI instanceof LynxUI) {
                i++;
            }
            if (lynxBaseUI == lynxUI) {
                break;
            }
        }
        if (lynxUI.mView.getParent() != null && (lynxUI.mView.getParent() instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) lynxUI.mView.getParent(), lynxUI.mView);
            onRemoveChildUI(lynxUI);
        }
        ((ViewGroup) this.mView).addView(lynxUI.mView, i);
        onAddChildUI(lynxUI, i);
    }

    public void removeView(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI instanceof LynxUI) {
            LynxUI lynxUI = (LynxUI) lynxBaseUI;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.mView, lynxUI.mView);
            if (lynxBaseUI instanceof UIList) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.mView, ((UIList) lynxBaseUI).getContainer());
            }
            onRemoveChildUI(lynxUI);
            return;
        }
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public void beforeDispatchDraw(Canvas canvas) {
        BackgroundDrawable drawable;
        this.mCurrentDrawUI = this.mDrawHead;
        boolean z = false;
        this.mCurrentDrawIndex = 0;
        if (getSkewX() != 0.0f || getSkewY() != 0.0f) {
            z = true;
        }
        if ((getClipToRadius() || (this.mContext.getDefaultOverflowVisible() && this.mOverflow == 0 && enableAutoClipRadius())) && getLynxBackground() != null && (drawable = getLynxBackground().getDrawable()) != null) {
            Path innerClipPathForBorderRadius = drawable.getInnerClipPathForBorderRadius();
            if (innerClipPathForBorderRadius != null) {
                canvas.clipPath(innerClipPathForBorderRadius);
            } else {
                if (!z) {
                    return;
                }
                canvas.clipRect(getClipBounds());
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public void beforeDraw(Canvas canvas) {
        Path path;
        if (getSkewX() != 0.0f || getSkewY() != 0.0f) {
            canvas.skew(getSkewX(), getSkewY());
            canvas.translate((-this.mView.getPivotY()) * getSkewX(), (-this.mView.getPivotX()) * getSkewY());
        }
        BasicShape basicShape = this.mClipPath;
        if (basicShape != null && (path = basicShape.getPath(getWidth(), getHeight())) != null) {
            canvas.clipPath(path);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        onInsertChild(lynxBaseUI, i);
        this.mIsInsertViewCalled = true;
    }

    public static void setViewZIndex(View view, int i) {
        mZIndexHash.put(view, Integer.valueOf(i));
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public int getChildDrawingOrder(int i, int i2) {
        ViewGroupDrawingOrderHelper viewGroupDrawingOrderHelper = this.mDrawingOrderHelper;
        if (viewGroupDrawingOrderHelper != null) {
            return viewGroupDrawingOrderHelper.getChildDrawingOrder(i, i2);
        }
        return i2;
    }

    public void onInsertChild(LynxBaseUI lynxBaseUI, int i) {
        lynxBaseUI.setOffsetDescendantRectToLynxView(getOffsetDescendantRectToLynxView());
        this.mChildren.add(i, lynxBaseUI);
        lynxBaseUI.setParent(this);
    }

    public UIGroup(LynxContext lynxContext, Object obj) {
        super(lynxContext, obj);
        this.mCurrentDrawUI = this.mDrawHead;
        this.mOverflowClipRect = new Rect();
        this.mIsInsertViewCalled = false;
    }

    private void onAddChildUI(LynxUI lynxUI, int i) {
        if (!LynxUI.ENABLE_ZINDEX) {
            return;
        }
        this.mDrawingOrderHelper.handleAddView(lynxUI.getView());
        setChildrenDrawingOrderEnabledHelper(this.mDrawingOrderHelper.shouldEnableCustomDrawingOrder());
    }

    public void drawChild(LynxFlattenUI lynxFlattenUI, Canvas canvas) {
        Rect bound = lynxFlattenUI.getBound();
        canvas.save();
        if (bound != null) {
            canvas.clipRect(bound);
        }
        lynxFlattenUI.innerDraw(canvas);
        canvas.restore();
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook
    public Rect beforeDrawChild(Canvas canvas, View view, long j) {
        return drawFlattenUIBefore(canvas, view, j);
    }

    private Rect drawFlattenUIBefore(Canvas canvas, View view, long j) {
        for (LynxBaseUI lynxBaseUI = this.mCurrentDrawUI; lynxBaseUI != null; lynxBaseUI = lynxBaseUI.mNextDrawUI) {
            if (!lynxBaseUI.isFlatten()) {
                if (((LynxUI) lynxBaseUI).getView() == view) {
                    Rect bound = lynxBaseUI.getBound();
                    this.mCurrentDrawUI = lynxBaseUI.mNextDrawUI;
                    return bound;
                }
            } else if (lynxBaseUI.isFlatten()) {
                drawChild((LynxFlattenUI) lynxBaseUI, canvas);
            }
        }
        return null;
    }

    public EventTarget findUIWithCustomLayout(float f, float f2, UIGroup uIGroup) {
        HashMap map = new HashMap();
        for (int childCount = uIGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            LynxBaseUI childAt = uIGroup.getChildAt(childCount);
            if (childAt instanceof UIShadowProxy) {
                childAt = ((UIShadowProxy) childAt).getChild();
            }
            if (childAt instanceof LynxUI) {
                LynxUI lynxUI = (LynxUI) childAt;
                map.put(lynxUI.getView(), lynxUI);
            } else {
                LLog.DTHROW(new RuntimeException("ui that need custom layout should not have flatten child!"));
            }
        }
        return findUIWithCustomLayoutByChildren(f, f2, uIGroup, map);
    }

    private LynxUI findTouchTargetOnViewChian(float[] fArr, ViewGroup viewGroup, Map<View, LynxUI> map) {
        LynxUI lynxUIFindTouchTargetOnViewChian = null;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
            if (this.mContext.getEnableEventRefactor()) {
                float[] fArr2 = new float[2];
                if (!isTransformedTouchPointInView(fArr, viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, fArr2)) {
                    continue;
                } else if (map.containsKey(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                    lynxUIFindTouchTargetOnViewChian = map.get(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    fArr[0] = fArr2[0];
                    fArr[1] = fArr2[1];
                    if (lynxUIFindTouchTargetOnViewChian != null) {
                        return lynxUIFindTouchTargetOnViewChian;
                    }
                } else if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (lynxUIFindTouchTargetOnViewChian = findTouchTargetOnViewChian(fArr2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, map)) != null) {
                    fArr[0] = fArr2[0];
                    fArr[1] = fArr2[1];
                    return lynxUIFindTouchTargetOnViewChian;
                }
            } else {
                PointF pointF = mTempPoint;
                if (isTransformedTouchPointInView(fArr[0], fArr[1], viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, pointF)) {
                    float f = fArr[0];
                    float f2 = fArr[1];
                    fArr[0] = pointF.x;
                    fArr[1] = pointF.y;
                    if (map.containsKey(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                        lynxUIFindTouchTargetOnViewChian = map.get(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    } else {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                            lynxUIFindTouchTargetOnViewChian = findTouchTargetOnViewChian(fArr, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, map);
                        }
                        fArr[0] = f;
                        fArr[1] = f2;
                    }
                    if (lynxUIFindTouchTargetOnViewChian != null) {
                        return lynxUIFindTouchTargetOnViewChian;
                    }
                    fArr[0] = f;
                    fArr[1] = f2;
                } else {
                    continue;
                }
            }
        }
        return lynxUIFindTouchTargetOnViewChian;
    }

    private boolean isTransformedTouchPointInView(float[] fArr, View view, View view2, float[] fArr2) {
        float[] targetPoint = getTargetPoint(fArr[0], fArr[1], view.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view), view2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view2));
        float f = targetPoint[0];
        fArr2[0] = f;
        fArr2[1] = targetPoint[1];
        if (f >= 0.0f && f < view2.getRight() - view2.getLeft()) {
            float f2 = fArr2[1];
            if (f2 >= 0.0f && f2 < view2.getBottom() - view2.getTop()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EventTarget findUIWithCustomLayoutByChildren(float f, float f2, UIGroup uIGroup, Map<View, LynxUI> map) {
        float[] fArr = {f, f2};
        LynxUI lynxUIFindTouchTargetOnViewChian = findTouchTargetOnViewChian(fArr, (ViewGroup) uIGroup.getView(), map);
        if (lynxUIFindTouchTargetOnViewChian == null) {
            return uIGroup;
        }
        if (lynxUIFindTouchTargetOnViewChian.needCustomLayout() && (lynxUIFindTouchTargetOnViewChian instanceof UIGroup)) {
            UIGroup uIGroup2 = (UIGroup) lynxUIFindTouchTargetOnViewChian;
            return uIGroup2.findUIWithCustomLayout(fArr[0], fArr[1], uIGroup2);
        }
        if (this.mContext.getEnableEventRefactor()) {
            return lynxUIFindTouchTargetOnViewChian.hitTest(fArr[0], fArr[1]);
        }
        return lynxUIFindTouchTargetOnViewChian.hitTest(fArr[0] + lynxUIFindTouchTargetOnViewChian.getScrollX(), fArr[1] + lynxUIFindTouchTargetOnViewChian.getScrollY());
    }

    private boolean isTransformedTouchPointInView(float f, float f2, ViewGroup viewGroup, View view, PointF pointF) {
        float scrollX = (f + viewGroup.getScrollX()) - view.getLeft();
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = (f2 + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewGroup)) - view.getTop();
        Matrix matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view);
        if (!matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix.isIdentity()) {
            float[] fArr = mMatrixTransformCoords;
            fArr[0] = scrollX;
            fArr[1] = fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            Matrix matrix = mInverseMatrix;
            matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix.invert(matrix);
            matrix.mapPoints(fArr);
            scrollX = fArr[0];
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = fArr[1];
        }
        if (scrollX < 0.0f || scrollX >= view.getRight() - view.getLeft() || fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < 0.0f || fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= view.getBottom() - view.getTop()) {
            return false;
        }
        pointF.set(scrollX, fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        return true;
    }
}
