package com.lynx.tasm.behavior.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.animation.layout.LayoutAnimationManager;
import com.lynx.tasm.animation.transition.TransitionAnimationManager;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.behavior.ui.utils.BorderStyle;
import com.lynx.tasm.behavior.ui.utils.TransformProps;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.utils.FloatUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes46.dex */
public class UIShadowProxy extends UIGroup<ShadowView> {
    public List<ShadowData> mBoxShadowList;
    public LynxBaseUI mChild;
    public Matrix mMatrix;
    public boolean mNeedUpdateShadow;
    public Outline mOutline;
    public TransformProps mTransform;
    public Boolean mTransformToUpdate;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBoundRectForOverflow() {
        return null;
    }

    /* loaded from: classes43.dex */
    public static class ShadowView extends AndroidView {
        public boolean mHasInset;
        public Outline mOutlineDrawer;
        public ArrayList<ShadowDrawer> mShadowDrawerList;
        public WeakReference<UIShadowProxy> mShadowProxy;

        public void clearOutlineDrawer() {
            this.mOutlineDrawer = null;
        }

        public boolean com_lynx_tasm_behavior_ui_UIShadowProxy$ShadowView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_lynx_tasm_behavior_ui_UIShadowProxy$ShadowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public boolean hasInset() {
            return this.mHasInset;
        }

        public void clearShadowDrawerList() {
            ArrayList<ShadowDrawer> arrayList = this.mShadowDrawerList;
            if (arrayList != null) {
                arrayList.clear();
            }
            invalidate();
        }

        public void updateOutlineDrawer(Outline outline) {
            this.mOutlineDrawer = outline;
        }

        private void drawOutline(Canvas canvas) {
            Outline outline = this.mOutlineDrawer;
            if (outline != null) {
                outline.onDraw(canvas);
            }
        }

        @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            UIShadowProxy uIShadowProxy = this.mShadowProxy.get();
            if (uIShadowProxy != null && uIShadowProxy.isNeedUpdateShadow()) {
                uIShadowProxy.updateShadowAndOutline();
                uIShadowProxy.setNeedUpdateShadow(false);
            }
            drawOutset(canvas);
            super.dispatchDraw(canvas);
            drawOutline(canvas);
        }

        public void drawInset(Canvas canvas) {
            ArrayList<ShadowDrawer> arrayList = this.mShadowDrawerList;
            if ((arrayList == null || arrayList.isEmpty()) && this.mOutlineDrawer == null) {
                return;
            }
            ArrayList<ShadowDrawer> arrayList2 = this.mShadowDrawerList;
            if (arrayList2 != null) {
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    ShadowDrawer shadowDrawer = this.mShadowDrawerList.get(size);
                    if (shadowDrawer != null && shadowDrawer.mBoxShadow.isInset()) {
                        shadowDrawer.onDraw(canvas);
                    }
                }
            }
            Outline outline = this.mOutlineDrawer;
            if (outline != null) {
                outline.onDraw(canvas);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void drawOutset(android.graphics.Canvas r12) {
            /*
                r11 = this;
                java.util.ArrayList<com.lynx.tasm.behavior.ui.UIShadowProxy$ShadowDrawer> r0 = r11.mShadowDrawerList
                if (r0 == 0) goto La
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lf
            La:
                com.lynx.tasm.behavior.ui.UIShadowProxy$Outline r0 = r11.mOutlineDrawer
                if (r0 != 0) goto Lf
                return
            Lf:
                java.lang.ref.WeakReference<com.lynx.tasm.behavior.ui.UIShadowProxy> r0 = r11.mShadowProxy
                java.lang.Object r3 = r0.get()
                com.lynx.tasm.behavior.ui.UIShadowProxy r3 = (com.lynx.tasm.behavior.ui.UIShadowProxy) r3
                r2 = 1065353216(0x3f800000, float:1.0)
                r4 = r12
                if (r3 == 0) goto L42
                float r1 = r3.getAlpha()
                r0 = 981668463(0x3a83126f, float:0.001)
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 > 0) goto L28
                return
            L28:
                int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r0 >= 0) goto L42
                r5 = 0
                int r0 = r11.getWidth()
                float r7 = (float) r0
                int r0 = r11.getHeight()
                float r8 = (float) r0
                r0 = 1132396544(0x437f0000, float:255.0)
                float r1 = r1 * r0
                int r9 = (int) r1
                r10 = 31
                r6 = r5
                r4.saveLayerAlpha(r5, r6, r7, r8, r9, r10)
                goto L45
            L42:
                r4.save()
            L45:
                if (r3 == 0) goto L6b
                java.lang.ref.WeakReference<com.lynx.tasm.behavior.ui.UIShadowProxy> r0 = r11.mShadowProxy
                java.lang.Object r0 = r0.get()
                com.lynx.tasm.behavior.ui.UIShadowProxy r0 = (com.lynx.tasm.behavior.ui.UIShadowProxy) r0
                android.graphics.Matrix r1 = r0.getMatrix()
                boolean r0 = r1.isIdentity()
                if (r0 != 0) goto L5c
                r4.concat(r1)
            L5c:
                java.lang.ref.WeakReference<com.lynx.tasm.behavior.ui.UIShadowProxy> r0 = r11.mShadowProxy
                java.lang.Object r0 = r0.get()
                com.lynx.tasm.behavior.ui.LynxBaseUI r0 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r0
                float r0 = r0.getTranslationZ()
                r11.setTranslationZ(r0)
            L6b:
                java.util.ArrayList<com.lynx.tasm.behavior.ui.UIShadowProxy$ShadowDrawer> r0 = r11.mShadowDrawerList
                if (r0 == 0) goto L8f
                int r0 = r0.size()
                int r2 = r0 + (-1)
            L75:
                if (r2 < 0) goto L8f
                java.util.ArrayList<com.lynx.tasm.behavior.ui.UIShadowProxy$ShadowDrawer> r0 = r11.mShadowDrawerList
                java.lang.Object r1 = r0.get(r2)
                com.lynx.tasm.behavior.ui.UIShadowProxy$ShadowDrawer r1 = (com.lynx.tasm.behavior.ui.UIShadowProxy.ShadowDrawer) r1
                if (r1 == 0) goto L8c
                com.lynx.tasm.behavior.ui.ShadowData r0 = r1.mBoxShadow
                boolean r0 = r0.isInset()
                if (r0 != 0) goto L8c
                r1.onDraw(r4)
            L8c:
                int r2 = r2 + (-1)
                goto L75
            L8f:
                r4.restore()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.UIShadowProxy.ShadowView.drawOutset(android.graphics.Canvas):void");
        }

        public ShadowView(UIShadowProxy uIShadowProxy, Context context) {
            super(context);
            this.mShadowProxy = new WeakReference<>(uIShadowProxy);
            setWillNotDraw(false);
        }

        public static boolean com_lynx_tasm_behavior_ui_UIShadowProxy$ShadowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ShadowView shadowView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(shadowView.com_lynx_tasm_behavior_ui_UIShadowProxy$ShadowView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, shadowView);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public void updateShadow(List<ShadowData> list, Rect rect, float[] fArr) {
            this.mShadowDrawerList = null;
            if (list != null && !list.isEmpty()) {
                this.mShadowDrawerList = new ArrayList<>();
                for (ShadowData shadowData : list) {
                    ShadowDrawer shadowDrawer = new ShadowDrawer();
                    shadowDrawer.updateShadow(shadowData, rect, fArr);
                    ShadowData shadowData2 = shadowDrawer.mBoxShadow;
                    if (shadowData2 != null && shadowData2.isInset()) {
                        this.mHasInset = true;
                    }
                    this.mShadowDrawerList.add(shadowDrawer);
                }
                invalidate();
            }
        }
    }

    public LynxBaseUI getChild() {
        return this.mChild;
    }

    public boolean isNeedUpdateShadow() {
        return this.mNeedUpdateShadow;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean enableLayoutAnimation() {
        return this.mChild.enableLayoutAnimation();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBound() {
        return this.mChild.getBound();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public List<LynxBaseUI> getChildren() {
        return this.mChild.getChildren();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getHeight() {
        return this.mChild.getHeight();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public LayoutAnimationManager getLayoutAnimator() {
        return this.mChild.getLayoutAnimator();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getLeft() {
        return this.mChild.getLeft();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getOriginLeft() {
        return this.mChild.getOriginLeft();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getOriginTop() {
        return this.mChild.getOriginTop();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public JavaOnlyMap getProps() {
        return this.mChild.getProps();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getTop() {
        return this.mChild.getTop();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public TransitionAnimationManager getTransitionAnimator() {
        return this.mChild.getTransitionAnimator();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getWidth() {
        return this.mChild.getWidth();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isFirstAnimatedReady() {
        return this.mChild.isFirstAnimatedReady();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isFlatten() {
        return this.mChild.isFlatten();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        this.mChild.measure();
    }

    public void notifyAnimating() {
        invalidate();
        setNeedUpdateShadow(true);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDrawingPositionChanged() {
        super.onDrawingPositionChanged();
        setNeedUpdateShadow(true);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        setNeedUpdateShadow(true);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public int getChildCount() {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI instanceof UIGroup) {
            return ((UIGroup) lynxBaseUI).getChildCount();
        }
        return 0;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public String getIdSelector() {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI != null) {
            return lynxBaseUI.getIdSelector();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getRealTimeTranslationZ() {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI instanceof LynxUI) {
            return lynxBaseUI.getRealTimeTranslationZ();
        }
        return 0.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public String getRefIdSelector() {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI != null) {
            return lynxBaseUI.getRefIdSelector();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public String getTagName() {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI != null) {
            return lynxBaseUI.getTagName();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationZ() {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI instanceof LynxUI) {
            return lynxBaseUI.getTranslationZ();
        }
        return 0.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public void initAccessibilityDelegate() {
        super.initAccessibilityDelegate();
        ViewCompat.setImportantForAccessibility(this.mView, 1);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI != null) {
            lynxBaseUI.onPropsUpdated();
        }
        super.onPropsUpdated();
        setNeedUpdateShadow(true);
    }

    private Outline getOrCreateOutline() {
        if (this.mOutline == null) {
            Outline outline = new Outline();
            this.mOutline = outline;
            T t2 = this.mView;
            if (t2 != 0) {
                ((ShadowView) t2).updateOutlineDrawer(outline);
            }
        }
        return this.mOutline;
    }

    public float getAlpha() {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI instanceof LynxUI) {
            return ((LynxUI) lynxBaseUI).getView().getAlpha();
        }
        return 1.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public boolean isInsertViewCalled() {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI instanceof UIGroup) {
            return ((UIGroup) lynxBaseUI).isInsertViewCalled();
        }
        return super.isInsertViewCalled();
    }

    public void updateTransform() {
        boolean z;
        this.mTransform = null;
        if (this.mChild.getTransformRaws() != null) {
            z = true;
        } else {
            z = false;
        }
        this.mTransformToUpdate = Boolean.valueOf(z);
    }

    private Rect getChildFrameRect() {
        return new Rect(this.mChild.getLeft(), this.mChild.getTop(), this.mChild.getLeft() + this.mChild.getWidth(), this.mChild.getTop() + this.mChild.getHeight());
    }

    private void autoUpdateTransformMatrix() {
        if (this.mTransform == null && this.mTransformToUpdate.booleanValue()) {
            this.mTransformToUpdate = Boolean.FALSE;
            if (this.mChild.mTransformRaw == null) {
                this.mTransform = null;
            } else {
                Rect childFrameRect = getChildFrameRect();
                this.mTransform = TransformProps.processTransform(this.mChild.mTransformRaw, this.mContext.getUIBody().getFontSize(), getFontSize(), this.mContext.getUIBody().getWidth(), this.mContext.getUIBody().getHeight(), childFrameRect.width(), childFrameRect.height());
            }
        }
    }

    public Matrix getMatrix() {
        this.mMatrix.reset();
        LynxBaseUI lynxBaseUI = this.mChild;
        if (!(lynxBaseUI instanceof LynxUI)) {
            return this.mMatrix;
        }
        View view = ((LynxUI) lynxBaseUI).getView();
        if (view != null) {
            float pivotX = view.getPivotX() + getLeft();
            float pivotY = view.getPivotY() + getTop();
            this.mMatrix.preTranslate(view.getTranslationX(), view.getTranslationY());
            this.mMatrix.preScale(view.getScaleX(), view.getScaleY(), pivotX, pivotY);
            this.mMatrix.preRotate(view.getRotation(), pivotX, pivotY);
        }
        return this.mMatrix;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        View view = (View) this.mView.getParent();
        if (view == null) {
            return;
        }
        ((ViewGroup) this.mView).layout(0, 0, view.getWidth(), view.getHeight());
        if (this.mView.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.mView.getParent()).setClipChildren(false);
            ViewCompat.setClipBounds(this.mView, getBoundRectForOverflow());
        }
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI instanceof LynxUI) {
            lynxBaseUI.layout();
        }
    }

    /* loaded from: classes43.dex */
    public static class ShadowDrawer {
        public static double[] multiplier = {1.0d, 0.8027415617602307d, 0.6443940149772542d, 0.5172818579717866d, 0.41524364653850576d, 0.3333333333333333d, 0.2075805205867436d, 0.1147980049924181d, 0.0424272859905955d, 0.0d};
        public ShadowData mBoxShadow;
        public final RectF mChildBounds;
        public final RectF mChildOrigBounds;
        public float[] mCornerOrigRadiusArray;
        public float[] mCornerRadiusArray;
        public Paint mCornerShadowPaintLB;
        public Paint mCornerShadowPaintLT;
        public Paint mCornerShadowPaintRB;
        public Paint mCornerShadowPaintRT;
        public Paint mEdgeShadowPaint;
        public final Path boxPath = new Path();
        public final Path origBoxPath = new Path();
        public final Path cornerPathLT = new Path();
        public final Path cornerPathRB = new Path();
        public final Path cornerPathLB = new Path();
        public final Path cornerPathRT = new Path();
        public final Path edgePathTop = new Path();
        public final Path edgePathBottom = new Path();
        public final Path edgePathLeft = new Path();
        public final Path edgePathRight = new Path();
        public boolean mClipShadowPath = false;
        public Paint mPaint = new Paint(5);

        public ShadowDrawer() {
            Paint paint = new Paint(5);
            this.mCornerShadowPaintLT = paint;
            paint.setStyle(Paint.Style.FILL);
            this.mCornerShadowPaintLT.setDither(true);
            this.mCornerShadowPaintRT = new Paint(this.mCornerShadowPaintLT);
            this.mCornerShadowPaintLB = new Paint(this.mCornerShadowPaintLT);
            this.mCornerShadowPaintRB = new Paint(this.mCornerShadowPaintLT);
            this.mChildBounds = new RectF();
            this.mChildOrigBounds = new RectF();
            this.mEdgeShadowPaint = new Paint(this.mCornerShadowPaintLT);
            this.mCornerRadiusArray = new float[8];
            this.mCornerOrigRadiusArray = new float[8];
        }

        private void buildShadowPaint() {
            ShadowData shadowData = this.mBoxShadow;
            float f = shadowData.blurRenderRadiusExtent;
            int[] iArr = {Color.alpha(shadowData.color), Color.red(this.mBoxShadow.color), Color.green(this.mBoxShadow.color), Color.blue(this.mBoxShadow.color)};
            this.mPaint.setColor(this.mBoxShadow.color);
            int[] iArr2 = new int[multiplier.length];
            int i = 0;
            while (true) {
                double[] dArr = multiplier;
                if (i >= dArr.length) {
                    break;
                }
                iArr2[i] = Color.argb((int) (iArr[0] * dArr[i]), iArr[1], iArr[2], iArr[3]);
                i++;
            }
            Paint paint = this.mEdgeShadowPaint;
            if (!this.mBoxShadow.isInset()) {
                f = -f;
            }
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, iArr2, (float[]) null, Shader.TileMode.CLAMP));
            float[] fArr = this.mCornerRadiusArray;
            buildCornerShadowPaint(this.mCornerShadowPaintLT, iArr, fArr[0], fArr[1]);
            buildCornerShadowPaint(this.mCornerShadowPaintRT, iArr, fArr[2], fArr[3]);
            buildCornerShadowPaint(this.mCornerShadowPaintRB, iArr, fArr[4], fArr[5]);
            buildCornerShadowPaint(this.mCornerShadowPaintLB, iArr, fArr[6], fArr[7]);
        }

        private void buildShadowPath() {
            Path.Op op;
            float f;
            Path.Op op2;
            Path.Op op3;
            Path path = new Path();
            Path path2 = new Path();
            Path path3 = new Path();
            Path path4 = new Path();
            this.boxPath.reset();
            this.origBoxPath.reset();
            this.boxPath.addRoundRect(this.mChildBounds, this.mCornerRadiusArray, Path.Direction.CW);
            this.origBoxPath.addRoundRect(this.mChildOrigBounds, this.mCornerOrigRadiusArray, Path.Direction.CW);
            if (Build.VERSION.SDK_INT >= 26) {
                if (this.mBoxShadow.isInset()) {
                    op3 = Path.Op.REVERSE_DIFFERENCE;
                } else {
                    op3 = Path.Op.DIFFERENCE;
                }
                this.boxPath.op(this.origBoxPath, op3);
            } else {
                this.mClipShadowPath = true;
                this.boxPath.addRoundRect(this.mChildOrigBounds, this.mCornerOrigRadiusArray, Path.Direction.CCW);
            }
            this.mPaint.setColor(this.mBoxShadow.color);
            path.reset();
            path.set(this.origBoxPath);
            RectF rectF = this.mChildBounds;
            path.offset(-rectF.left, -rectF.top);
            Matrix matrix = new Matrix();
            path2.reset();
            path2.set(this.origBoxPath);
            matrix.reset();
            matrix.preRotate(-180.0f);
            RectF rectF2 = this.mChildBounds;
            matrix.preTranslate(-rectF2.right, -rectF2.bottom);
            path2.transform(matrix);
            path3.reset();
            path3.set(this.origBoxPath);
            matrix.reset();
            matrix.preRotate(-270.0f);
            RectF rectF3 = this.mChildBounds;
            matrix.preTranslate(-rectF3.left, -rectF3.bottom);
            path3.transform(matrix);
            path4.reset();
            path4.set(this.origBoxPath);
            matrix.reset();
            matrix.preRotate(-90.0f);
            RectF rectF4 = this.mChildBounds;
            matrix.preTranslate(-rectF4.right, -rectF4.top);
            path4.transform(matrix);
            if (this.mBoxShadow.isInset()) {
                op = Path.Op.INTERSECT;
            } else {
                op = Path.Op.DIFFERENCE;
            }
            if (!this.cornerPathLT.isEmpty()) {
                this.cornerPathLT.op(path, op);
            }
            if (!this.cornerPathRB.isEmpty()) {
                this.cornerPathRB.op(path2, op);
            }
            if (!this.cornerPathLB.isEmpty()) {
                this.cornerPathLB.op(path3, op);
            }
            if (!this.cornerPathRT.isEmpty()) {
                this.cornerPathRT.op(path4, op);
            }
            this.edgePathTop.reset();
            this.edgePathBottom.reset();
            this.edgePathLeft.reset();
            this.edgePathRight.reset();
            float[] fArr = this.mCornerRadiusArray;
            float f2 = 0.0f;
            if (this.mBoxShadow.isInset()) {
                f = 0.0f;
            } else {
                f = -this.mBoxShadow.blurRenderRadiusExtent;
            }
            if (this.mBoxShadow.isInset()) {
                f2 = this.mBoxShadow.blurRenderRadiusExtent;
            }
            this.edgePathTop.addRect(fArr[0], f, this.mChildBounds.width() - fArr[2], f2, Path.Direction.CW);
            this.edgePathBottom.addRect(fArr[4], f, this.mChildBounds.width() - fArr[6], f2, Path.Direction.CW);
            this.edgePathLeft.addRect(fArr[7], f, this.mChildBounds.height() - fArr[1], f2, Path.Direction.CW);
            this.edgePathRight.addRect(fArr[3], f, this.mChildBounds.height() - fArr[5], f2, Path.Direction.CW);
            if (this.mBoxShadow.isInset()) {
                op2 = Path.Op.INTERSECT;
            } else {
                op2 = Path.Op.DIFFERENCE;
            }
            if (!this.edgePathTop.isEmpty()) {
                this.edgePathTop.op(path, op2);
            }
            if (!this.edgePathBottom.isEmpty()) {
                this.edgePathBottom.op(path2, op2);
            }
            if (!this.edgePathLeft.isEmpty()) {
                this.edgePathLeft.op(path3, op2);
            }
            if (!this.edgePathRight.isEmpty()) {
                this.edgePathRight.op(path4, op2);
            }
        }

        public void onDraw(Canvas canvas) {
            Region.Op op;
            if (this.mBoxShadow == null) {
                return;
            }
            int iSave = canvas.save();
            if (this.mClipShadowPath) {
                Path path = this.origBoxPath;
                if (this.mBoxShadow.isInset()) {
                    op = Region.Op.INTERSECT;
                } else {
                    op = Region.Op.DIFFERENCE;
                }
                canvas.clipPath(path, op);
            }
            canvas.drawPath(this.boxPath, this.mPaint);
            try {
                drawShadow(canvas);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Exception occurred while drawing shadow: ");
                sb.append(e.getStackTrace().toString());
                LLog.e("UIShadowProxy", StringBuilderCache.release(sb));
            }
            canvas.restoreToCount(iSave);
        }

        private void drawShadow(Canvas canvas) {
            if (this.mBoxShadow == null) {
                return;
            }
            int iSave = canvas.save();
            RectF rectF = this.mChildBounds;
            canvas.translate(rectF.left, rectF.top);
            canvas.drawPath(this.cornerPathLT, this.mCornerShadowPaintLT);
            canvas.drawPath(this.edgePathTop, this.mEdgeShadowPaint);
            canvas.restoreToCount(iSave);
            int iSave2 = canvas.save();
            RectF rectF2 = this.mChildBounds;
            canvas.translate(rectF2.right, rectF2.bottom);
            canvas.rotate(180.0f);
            canvas.drawPath(this.cornerPathRB, this.mCornerShadowPaintRB);
            canvas.drawPath(this.edgePathBottom, this.mEdgeShadowPaint);
            canvas.restoreToCount(iSave2);
            int iSave3 = canvas.save();
            RectF rectF3 = this.mChildBounds;
            canvas.translate(rectF3.left, rectF3.bottom);
            canvas.rotate(270.0f);
            canvas.drawPath(this.cornerPathLB, this.mCornerShadowPaintLB);
            canvas.drawPath(this.edgePathLeft, this.mEdgeShadowPaint);
            canvas.restoreToCount(iSave3);
            int iSave4 = canvas.save();
            RectF rectF4 = this.mChildBounds;
            canvas.translate(rectF4.right, rectF4.top);
            canvas.rotate(90.0f);
            canvas.drawPath(this.cornerPathRT, this.mCornerShadowPaintRT);
            canvas.drawPath(this.edgePathRight, this.mEdgeShadowPaint);
            canvas.restoreToCount(iSave4);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void adjustBorderRadiusForBound(android.graphics.RectF r9, float[] r10) {
            /*
                r8 = this;
                float r0 = r9.width()
                r1 = 0
                boolean r0 = com.lynx.tasm.utils.FloatUtils.floatsEqual(r0, r1)
                if (r0 != 0) goto La1
                float r0 = r9.height()
                boolean r0 = com.lynx.tasm.utils.FloatUtils.floatsEqual(r0, r1)
                if (r0 != 0) goto La1
                r5 = 0
                r1 = r10[r5]
                r2 = 2
                r0 = r10[r2]
                float r1 = r1 + r0
                float r0 = r9.width()
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                r7 = 1065353216(0x3f800000, float:1.0)
                if (r0 <= 0) goto L9e
                float r6 = r9.width()
                r1 = r10[r5]
                r0 = r10[r2]
                float r1 = r1 + r0
                float r6 = r6 / r1
                int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r0 >= 0) goto L9e
            L34:
                r4 = 4
                r1 = r10[r4]
                r3 = 6
                r0 = r10[r3]
                float r1 = r1 + r0
                float r0 = r9.width()
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 <= 0) goto L52
                float r2 = r9.width()
                r1 = r10[r4]
                r0 = r10[r3]
                float r1 = r1 + r0
                float r2 = r2 / r1
                int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r0 >= 0) goto L52
                r6 = r2
            L52:
                r4 = 1
                r1 = r10[r4]
                r3 = 7
                r0 = r10[r3]
                float r1 = r1 + r0
                float r0 = r9.height()
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 <= 0) goto L70
                float r2 = r9.height()
                r1 = r10[r4]
                r0 = r10[r3]
                float r1 = r1 + r0
                float r2 = r2 / r1
                int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r0 >= 0) goto L70
                r6 = r2
            L70:
                r4 = 3
                r1 = r10[r4]
                r3 = 5
                r0 = r10[r3]
                float r1 = r1 + r0
                float r0 = r9.height()
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 <= 0) goto L8e
                float r2 = r9.height()
                r1 = r10[r4]
                r0 = r10[r3]
                float r1 = r1 + r0
                float r2 = r2 / r1
                int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r0 >= 0) goto L8e
                r6 = r2
            L8e:
                int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r0 >= 0) goto La1
            L92:
                r0 = r10[r5]
                float r0 = r0 * r6
                r10[r5] = r0
                int r5 = r5 + 1
                r0 = 8
                if (r5 >= r0) goto La1
                goto L92
            L9e:
                r6 = 1065353216(0x3f800000, float:1.0)
                goto L34
            La1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.UIShadowProxy.ShadowDrawer.adjustBorderRadiusForBound(android.graphics.RectF, float[]):void");
        }

        private float calBorderRadiusAdjustForBound(RectF rectF, float[] fArr) {
            float f = 0.0f;
            if (!FloatUtils.floatsEqual(rectF.width(), 0.0f) && !FloatUtils.floatsEqual(rectF.height(), 0.0f)) {
                if (fArr[0] + fArr[2] > rectF.width()) {
                    float fWidth = (fArr[0] + fArr[2]) - rectF.width();
                    if (fWidth > 0.0f) {
                        f = fWidth;
                    }
                }
                if (fArr[4] + fArr[6] > rectF.width()) {
                    float fWidth2 = (fArr[4] + fArr[6]) - rectF.width();
                    if (fWidth2 > f) {
                        f = fWidth2;
                    }
                }
                if (fArr[1] + fArr[7] > rectF.height()) {
                    float fHeight = (fArr[1] + fArr[7]) - rectF.height();
                    if (fHeight > f) {
                        f = fHeight;
                    }
                }
                if (fArr[3] + fArr[5] > rectF.height()) {
                    float fHeight2 = (fArr[3] + fArr[5]) - rectF.height();
                    if (fHeight2 > f) {
                        return fHeight2;
                    }
                }
            }
            return f;
        }

        private void buildShadowCorner(Path path, float f, float f2) {
            float f3;
            path.reset();
            if (this.mBoxShadow.isInset()) {
                f3 = this.mBoxShadow.blurRenderRadiusExtent;
            } else {
                f3 = -this.mBoxShadow.blurRenderRadiusExtent;
            }
            RectF rectF = new RectF(0.0f, 0.0f, f * 2.0f, f2 * 2.0f);
            RectF rectF2 = new RectF(rectF);
            if (f3 > 0.0f) {
                float fMin = Math.min(rectF2.width(), rectF2.height()) / 2.0f;
                if (f3 > fMin) {
                    f3 = fMin;
                }
            }
            if (f3 > -0.1f && f3 < 0.1f) {
                return;
            }
            rectF2.inset(f3, f3);
            path.setFillType(Path.FillType.EVEN_ODD);
            path.moveTo(0.0f, f2);
            path.rLineTo(f3, 0.0f);
            path.arcTo(rectF2, 180.0f, 90.0f, false);
            path.arcTo(rectF, 270.0f, -90.0f, false);
            path.close();
        }

        public void updateShadow(ShadowData shadowData, Rect rect, float[] fArr) {
            int i;
            this.mBoxShadow = shadowData;
            if (fArr != null && fArr.length == 8) {
                System.arraycopy(fArr, 0, this.mCornerOrigRadiusArray, 0, 8);
            } else {
                Arrays.fill(this.mCornerOrigRadiusArray, 0.0f);
            }
            System.arraycopy(this.mCornerOrigRadiusArray, 0, this.mCornerRadiusArray, 0, 8);
            this.mChildBounds.set(rect);
            this.mChildOrigBounds.set(rect);
            ShadowData shadowData2 = this.mBoxShadow;
            if (shadowData2 != null) {
                float f = shadowData2.spreadRadius - (shadowData2.blurRadius / 2.0f);
                if (shadowData2.isInset()) {
                    i = 1;
                } else {
                    i = -1;
                }
                float f2 = f * i;
                if (f2 > 0.0f) {
                    float fMin = Math.min(this.mChildBounds.width(), this.mChildBounds.height()) / 2.0f;
                    if (f2 > fMin) {
                        f2 = fMin;
                    }
                }
                this.mChildBounds.inset(f2, f2);
                RectF rectF = this.mChildBounds;
                ShadowData shadowData3 = this.mBoxShadow;
                rectF.offset(shadowData3.offsetX, shadowData3.offsetY);
                int i2 = 0;
                do {
                    float[] fArr2 = this.mCornerRadiusArray;
                    fArr2[i2] = Math.max(fArr2[i2] - f2, 0.0f);
                    i2++;
                } while (i2 < 8);
                adjustBorderRadiusForBound(this.mChildBounds, this.mCornerRadiusArray);
            }
            if (this.mBoxShadow != null) {
                float[] fArr3 = this.mCornerRadiusArray;
                buildShadowCorner(this.cornerPathLT, fArr3[0], fArr3[1]);
                buildShadowCorner(this.cornerPathRT, fArr3[2], fArr3[3]);
                buildShadowCorner(this.cornerPathRB, fArr3[4], fArr3[5]);
                buildShadowCorner(this.cornerPathLB, fArr3[6], fArr3[7]);
                buildShadowPaint();
                buildShadowPath();
            }
        }

        private void buildCornerShadowPaint(Paint paint, int[] iArr, float f, float f2) {
            ShadowData shadowData = this.mBoxShadow;
            float f3 = shadowData.blurRenderRadiusExtent;
            float f4 = (f + f2) / 2.0f;
            int length = multiplier.length;
            float f5 = 1.0f;
            float f6 = 0.0f;
            char c = 2;
            if (shadowData.isInset()) {
                if (f4 <= 1.0E-6d) {
                    paint.setShader(null);
                    return;
                }
                float f7 = f3 / f4;
                int i = length + 1;
                float[] fArr = new float[i];
                int[] iArr2 = new int[i];
                fArr[length] = 1.0f;
                iArr2[length] = this.mBoxShadow.color;
                int i2 = 1;
                while (i2 < length) {
                    int i3 = length - i2;
                    fArr[i3] = Math.max(f5 - ((i2 * f7) / (length - 1)), f6);
                    iArr2[i3] = Color.argb((int) (iArr[0] * multiplier[i2]), iArr[1], iArr[c], iArr[3]);
                    i2++;
                    f5 = 1.0f;
                    f6 = 0.0f;
                    c = 2;
                }
                fArr[0] = f6;
                iArr2[0] = Color.argb(0, iArr[1], iArr[c], iArr[3]);
                paint.setShader(new RadialGradient(f, f2, f4, iArr2, fArr, Shader.TileMode.CLAMP));
                return;
            }
            float f8 = f3 + f4;
            if (f8 <= 1.0E-6d) {
                paint.setShader(null);
                return;
            }
            float f9 = f4 / f8;
            int i4 = length + 1;
            float[] fArr2 = new float[i4];
            int[] iArr3 = new int[i4];
            fArr2[0] = 0.0f;
            fArr2[1] = f9;
            int i5 = this.mBoxShadow.color;
            iArr3[0] = i5;
            iArr3[1] = i5;
            for (int i6 = 2; i6 <= length; i6++) {
                int i7 = i6 - 1;
                fArr2[i6] = (((1.0f - f9) * i7) / (length - 1)) + f9;
                iArr3[i6] = Color.argb((int) (iArr[0] * multiplier[i7]), iArr[1], iArr[2], iArr[3]);
            }
            paint.setShader(new RadialGradient(f, f2, f8, iArr3, fArr2, Shader.TileMode.CLAMP));
        }
    }

    public void updateShadowAndOutline() {
        InsetDrawer insetDrawer;
        BorderRadius borderRadius = this.mChild.getLynxBackground().getBorderRadius();
        int width = this.mChild.getWidth();
        int height = this.mChild.getHeight();
        if (width != 0 && height != 0) {
            float[] array = null;
            if (borderRadius != null) {
                if (width > 0 && height > 0) {
                    borderRadius.updateSize(width, height);
                }
                array = borderRadius.getArray();
            }
            if (width > 0 && height > 0) {
                Rect childFrameRect = getChildFrameRect();
                Outline outline = this.mOutline;
                if (outline != null) {
                    outline.mFrameRect = childFrameRect;
                }
                ((ShadowView) this.mView).updateOutlineDrawer(outline);
                ((ShadowView) this.mView).updateShadow(this.mBoxShadowList, childFrameRect, array);
            }
            if (((ShadowView) this.mView).hasInset()) {
                LynxBaseUI lynxBaseUI = this.mChild;
                if (lynxBaseUI == null || lynxBaseUI.getLynxBackground() == null || (insetDrawer = this.mChild.getLynxBackground().getBoxShadowInsetDrawer()) == null) {
                    insetDrawer = new InsetDrawer((ShadowView) this.mView);
                    this.mChild.getLynxBackground().setBoxShadowInsetDrawer(insetDrawer);
                }
                insetDrawer.updateUIPosition(this.mChild.getLeft(), this.mChild.getTop());
            }
            this.mView.invalidate();
            return;
        }
        ((ShadowView) this.mView).clearShadowDrawerList();
        ((ShadowView) this.mView).clearOutlineDrawer();
    }

    public void setNeedUpdateShadow(boolean z) {
        this.mNeedUpdateShadow = z;
    }

    /* loaded from: classes43.dex */
    public static class InsetDrawer {
        public float mLeft;
        public ShadowView mShadowView;
        public float mTop;

        public InsetDrawer(ShadowView shadowView) {
            this.mShadowView = shadowView;
        }

        public void draw(Canvas canvas) {
            if (this.mShadowView != null) {
                int iSave = canvas.save();
                canvas.translate(-this.mLeft, -this.mTop);
                this.mShadowView.drawInset(canvas);
                canvas.restoreToCount(iSave);
            }
        }

        public void updateUIPosition(float f, float f2) {
            this.mLeft = f;
            this.mTop = f2;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void insertView(LynxUI lynxUI) {
        ((UIGroup) this.mChild).insertView(lynxUI);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI lynxBaseUI) {
        this.mChild.removeChild(lynxBaseUI);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeView(LynxBaseUI lynxBaseUI) {
        ((UIGroup) this.mChild).removeView(lynxBaseUI);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setBound(Rect rect) {
        this.mChild.setBound(rect);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLeft(int i) {
        this.mChild.setLeft(i);
    }

    public void setOutlineStyle(BorderStyle borderStyle) {
        getOrCreateOutline().mStyle = borderStyle;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOutlineWidth(float f) {
        getOrCreateOutline().mWidth = f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setTop(int i) {
        this.mChild.setTop(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateExtraData(Object obj) {
        this.mChild.updateExtraData(obj);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayoutInfo(LynxBaseUI lynxBaseUI) {
        this.mChild.updateLayoutInfo(lynxBaseUI);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ShadowView createView(Context context) {
        return new ShadowView(this, context);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public LynxBaseUI getChildAt(int i) {
        return this.mChild.mChildren.get(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setBoxShadow(ReadableArray readableArray) {
        this.mBoxShadowList = ShadowData.parseShadow(readableArray);
        updateShadowAndOutline();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOutlineColor(int i) {
        getOrCreateOutline().mColor = Integer.valueOf(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updatePropertiesInterval(StylesDiffMap stylesDiffMap) {
        getChild().updateProperties(stylesDiffMap);
        onPropsUpdated();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateSticky(float[] fArr) {
        this.mChild.updateSticky(fArr);
        invalidate();
    }

    /* loaded from: classes43.dex */
    public static class Outline {
        public Rect mFrameRect;
        public Paint mPaint;
        public Path mPath;
        public float mWidth;
        public BorderStyle mStyle = BorderStyle.NONE;
        public Integer mColor = Integer.valueOf(ViewCompat.MEASURED_STATE_MASK);

        public void onDraw(Canvas canvas) {
            Rect rect;
            BorderStyle borderStyle = this.mStyle;
            if (borderStyle != null && !borderStyle.equals(BorderStyle.NONE) && !this.mStyle.equals(BorderStyle.HIDDEN) && this.mWidth >= 0.001d && (rect = this.mFrameRect) != null && rect.width() >= 1 && this.mFrameRect.height() >= 1) {
                int iSave = canvas.save();
                doDraw(canvas);
                canvas.restoreToCount(iSave);
            }
        }

        private void doDraw(Canvas canvas) {
            int iRound;
            int iIntValue;
            Rect rect = this.mFrameRect;
            int i = rect.left;
            int i2 = rect.top;
            int iWidth = rect.width();
            int iHeight = rect.height();
            float f = this.mWidth;
            if (f < 1.0f) {
                iRound = 1;
            } else {
                iRound = Math.round(f);
            }
            Paint paint = new Paint();
            this.mPaint = paint;
            paint.setAntiAlias(false);
            this.mPaint.setStyle(Paint.Style.STROKE);
            Integer num = this.mColor;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = ViewCompat.MEASURED_STATE_MASK;
            }
            float f2 = i;
            float f3 = i2;
            float f4 = i - iRound;
            float f5 = i2 - iRound;
            int i3 = i + iWidth;
            float f6 = i3 + iRound;
            float f7 = i3;
            float f8 = iRound;
            float f9 = f8 * 0.5f;
            float f10 = f3 - f9;
            canvas.save();
            clipQuadrilateral(canvas, f2, f3, f4, f5, f6, f5, f7, f3);
            int i4 = iRound * 2;
            float f11 = iWidth + i4;
            this.mStyle.strokeBorderLine(canvas, this.mPaint, 1, this.mWidth, iIntValue, f4, f10, f6, f10, f11, f8);
            canvas.restore();
            int i5 = i2 + iHeight;
            float f12 = i5;
            float f13 = i5 + iRound;
            float f14 = f7 + f9;
            canvas.save();
            clipQuadrilateral(canvas, f7, f3, f7, f12, f6, f13, f6, f5);
            float f15 = iHeight + i4;
            this.mStyle.strokeBorderLine(canvas, this.mPaint, 2, this.mWidth, iIntValue, f14, f5, f14, f13, f15, f8);
            canvas.restore();
            float f16 = f12 + f9;
            canvas.save();
            clipQuadrilateral(canvas, f2, f12, f7, f12, f6, f13, f4, f13);
            this.mStyle.strokeBorderLine(canvas, this.mPaint, 3, this.mWidth, iIntValue, f6, f16, f4, f16, f11, f8);
            canvas.restore();
            float f17 = f2 - f9;
            canvas.save();
            clipQuadrilateral(canvas, f2, f3, f4, f5, f4, f13, f2, f12);
            this.mStyle.strokeBorderLine(canvas, this.mPaint, 0, this.mWidth, iIntValue, f17, f13, f17, f5, f15, f8);
            canvas.restore();
            this.mPaint.setAntiAlias(true);
        }

        private void clipQuadrilateral(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
            if (this.mPath == null) {
                this.mPath = new Path();
            }
            this.mPath.reset();
            this.mPath.moveTo(f, f2);
            this.mPath.lineTo(f3, f4);
            this.mPath.lineTo(f5, f6);
            this.mPath.lineTo(f7, f8);
            this.mPath.lineTo(f, f2);
            canvas.clipPath(this.mPath);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean containsPoint(float f, float f2) {
        return containsPoint(f, f2, false);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2) {
        return hitTest(f, f2, false);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        this.mChild.insertChild(lynxBaseUI, i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public void insertDrawList(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2) {
        ((LynxUI) this.mChild).insertDrawList(lynxBaseUI, lynxBaseUI2);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean checkStickyOnParentScroll(int i, int i2) {
        boolean zCheckStickyOnParentScroll = this.mChild.checkStickyOnParentScroll(i, i2);
        if (zCheckStickyOnParentScroll) {
            invalidate();
        }
        return zCheckStickyOnParentScroll;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean childrenContainPoint(float f, float f2) {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI == null) {
            return false;
        }
        return lynxBaseUI.childrenContainPoint(f, f2);
    }

    public UIShadowProxy(LynxContext lynxContext, LynxBaseUI lynxBaseUI) {
        super(lynxContext);
        this.mMatrix = new Matrix();
        this.mNeedUpdateShadow = false;
        this.mOverflow = 3;
        this.mChild = lynxBaseUI;
        lynxBaseUI.setParent(this);
        setSign(lynxBaseUI.getSign(), lynxBaseUI.getTagName());
        initialize();
        onInsertChild(lynxBaseUI, 0);
        super.insertDrawList(null, this.mChild);
        super.insertView((LynxUI) this.mChild);
        updateTransform();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean containsPoint(float f, float f2, boolean z) {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI == null) {
            return false;
        }
        return lynxBaseUI.containsPoint(f, f2, z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2, boolean z) {
        LynxBaseUI lynxBaseUI = this.mChild;
        if (lynxBaseUI == null) {
            return null;
        }
        return lynxBaseUI.hitTest(f, f2, z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean updateDrawingLayoutInfo(int i, int i2, Rect rect) {
        if (this.mChild.updateDrawingLayoutInfo(i, i2, rect)) {
            setNeedUpdateShadow(true);
            invalidate();
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public LynxBaseUI.TransOffset getTransformValue(float f, float f2, float f3, float f4) {
        return this.mChild.getTransformValue(f, f2, f3, f4);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        this.mChild.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        onLayoutUpdated();
    }
}
