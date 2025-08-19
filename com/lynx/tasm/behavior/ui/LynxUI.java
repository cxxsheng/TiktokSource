package com.lynx.tasm.behavior.ui;

import O.O;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.animation.AnimationInfo;
import com.lynx.tasm.animation.keyframe.KeyframeManager;
import com.lynx.tasm.animation.layout.LayoutAnimationManager;
import com.lynx.tasm.animation.transition.TransitionAnimationManager;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.herotransition.HeroAnimOwner;
import com.lynx.tasm.behavior.herotransition.HeroTransitionManager;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.shapes.BasicShape;
import com.lynx.tasm.behavior.ui.shapes.LynxOffsetCalculator;
import com.lynx.tasm.behavior.ui.utils.BackgroundManager;
import com.lynx.tasm.behavior.ui.utils.PlatformLength;
import com.lynx.tasm.behavior.ui.utils.TransformRaw;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import com.lynx.tasm.service.ILynxSystemInvokeService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.utils.BitmapUtils;
import com.lynx.tasm.utils.DeviceUtils;
import com.lynx.tasm.utils.FloatUtils;
import com.lynx.tasm.utils.UnitUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public abstract class LynxUI<T extends View> extends LynxBaseUI {
    public static final boolean ENABLE_ZINDEX = false;
    public AnimationInfo[] mAnimationInfos;
    public BackgroundManager mBackgroundManager;
    public BasicShape mClipPath;
    public LynxBaseUI mDrawHead;
    public boolean mEnableReuseAnimationState;
    public boolean mFirstRender;
    public float mGrayscaleAmount;
    public HeroAnimOwner mHeroAnimOwner;
    public boolean mIsAutoOffsetRotate;
    public KeyframeManager mKeyframeManager;
    public float mLastOffsetEffectRotate;
    public float mLastOffsetEffectX;
    public float mLastOffsetEffectY;
    public LayoutAnimationManager mLayoutAnimator;
    public float mOffsetDistance;
    public boolean mOffsetHasChanged;
    public BasicShape mOffsetPath;
    public float mOffsetRotate;
    public boolean mOverlappingRendering;
    public ReadableArray mRawOffsetShape;
    public boolean mSetVisibleByCSS;
    public TransitionAnimationManager mTransitionAnimator;
    public T mView;

    public T createView(Context context) {
        return null;
    }

    public T createView(Context context, Object obj) {
        return null;
    }

    public LynxUI getTransitionUI() {
        return null;
    }

    public void initAccessibilityDelegate() {
    }

    public void setLayoutAnimationCreateTimingFunc(String str) {
    }

    public BackgroundManager getBackgroundManager() {
        return this.mBackgroundManager;
    }

    public LynxBaseUI getDrawHead() {
        return this.mDrawHead;
    }

    public HeroAnimOwner getFakeSharedElementManager() {
        return this.mHeroAnimOwner;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public KeyframeManager getKeyframeManager() {
        return this.mKeyframeManager;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public LayoutAnimationManager getLayoutAnimator() {
        return this.mLayoutAnimator;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public TransitionAnimationManager getTransitionAnimator() {
        return this.mTransitionAnimator;
    }

    public T getView() {
        return this.mView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean getVisibility() {
        return this.mSetVisibleByCSS;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        handleLayout();
    }

    public void execPauseAnim() {
        this.mHeroAnimOwner.executePauseAnim();
    }

    public void execResumeAnim() {
        this.mHeroAnimOwner.executeResumeAnim();
    }

    public int getBackgroundColor() {
        return this.mBackgroundManager.getBackgroundColor();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getRealTimeTranslationZ() {
        return this.mView.getTranslationZ();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationX() {
        return this.mView.getTranslationX();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationY() {
        return this.mView.getTranslationY();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void invalidate() {
        this.mView.invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void requestLayout() {
        this.mView.requestLayout();
    }

    private void prepareKeyframeManager() {
        if (this.mKeyframeManager == null) {
            this.mKeyframeManager = new KeyframeManager(this);
        }
    }

    private void prepareLayoutAnimator() {
        if (this.mLayoutAnimator == null) {
            this.mLayoutAnimator = new LayoutAnimationManager();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean enableLayoutAnimation() {
        LayoutAnimationManager layoutAnimationManager = this.mLayoutAnimator;
        if (layoutAnimationManager != null && layoutAnimationManager.isValid()) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getScaleX() {
        T t2 = this.mView;
        if (t2 == null) {
            return 1.0f;
        }
        return t2.getScaleX();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getScaleY() {
        T t2 = this.mView;
        if (t2 == null) {
            return 1.0f;
        }
        return t2.getScaleY();
    }

    public boolean isRtl() {
        if (this.mLynxDirection == 2) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
        KeyframeManager keyframeManager = this.mKeyframeManager;
        if (keyframeManager != null) {
            keyframeManager.onAttach();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDrawingPositionChanged() {
        if (!this.mView.isLayoutRequested()) {
            handleLayout();
            invalidate();
        }
    }

    private boolean shouldDoTransformTransition() {
        TransitionAnimationManager transitionAnimationManager;
        if (!this.mIsFirstAnimatedReady && this.hasTransformChanged && (transitionAnimationManager = this.mTransitionAnimator) != null && transitionAnimationManager.containTransition(4096)) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        TransitionAnimationManager transitionAnimationManager = this.mTransitionAnimator;
        if (transitionAnimationManager != null) {
            transitionAnimationManager.onDestroy();
        }
        KeyframeManager keyframeManager = this.mKeyframeManager;
        if (keyframeManager != null) {
            keyframeManager.onDestroy();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public Matrix getTransformMatrix() {
        T t2 = this.mView;
        if (t2 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(t2) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(this.mView);
        }
        return super.getTransformMatrix();
    }

    public boolean hasOverlappingRenderingEnabled() {
        if (DeviceUtils.isHuaWei() && !DeviceUtils.is64BitDevice()) {
            LLog.i("LynxUI", "Disable overlap rendering for Huawei 32bit machine");
            return false;
        }
        return this.mOverlappingRendering;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean isUserInteractionEnabled() {
        T t2;
        if (this.userInteractionEnabled && (t2 = this.mView) != null && t2.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isVisible() {
        T t2 = this.mView;
        if (t2 == null || t2.getVisibility() != 0 || this.mView.getAlpha() == 0.0f) {
            return false;
        }
        return this.mView.isAttachedToWindow();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        KeyframeManager keyframeManager = this.mKeyframeManager;
        if (keyframeManager != null) {
            keyframeManager.onDetach();
        }
        LayoutAnimationManager layoutAnimationManager = this.mLayoutAnimator;
        if (layoutAnimationManager != null) {
            layoutAnimationManager.applyLatestLayoutInfoToUI();
        }
    }

    public boolean hasAnimationRunning() {
        KeyframeManager keyframeManager = this.mKeyframeManager;
        if (keyframeManager == null || !keyframeManager.hasAnimationRunning()) {
            TransitionAnimationManager transitionAnimationManager = this.mTransitionAnimator;
            if (transitionAnimationManager == null || !transitionAnimationManager.hasAnimationRunning()) {
                T t2 = this.mView;
                if (t2 != null && t2.getAnimation() != null) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        if (getBound() == null || (getBound().width() > 0 && getBound().height() > 0)) {
            if (this.mSetVisibleByCSS) {
                this.mView.setVisibility(0);
                return;
            }
            return;
        }
        this.mView.setVisibility(8);
    }

    public void setLayoutParamsInternal() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        UIParent uIParent = this.mParent;
        if (uIParent != null && (uIParent instanceof UIGroup) && ((LynxBaseUI) uIParent).needCustomLayout() && (layoutParamsGenerateLayoutParams = ((LynxBaseUI) this.mParent).generateLayoutParams((layoutParams = this.mView.getLayoutParams()))) != null && layoutParams != layoutParamsGenerateLayoutParams) {
            updateLayoutParams(layoutParamsGenerateLayoutParams);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        super.initialize();
        T t2 = (T) createView(this.mContext, this.mParam);
        this.mView = t2;
        if (t2 == null) {
            this.mView = (T) createView(this.mContext);
        }
        if (this.mView == null) {
            return;
        }
        this.mHeroAnimOwner = new HeroAnimOwner(this);
        BackgroundManager backgroundManager = new BackgroundManager(this, getLynxContext());
        this.mBackgroundManager = backgroundManager;
        setLynxBackground(backgroundManager);
        this.mBackgroundManager.setDrawableCallback(this.mDrawableCallback);
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null && lynxAccessibilityWrapper.enableHelper()) {
            initAccessibilityDelegate();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        String strRelease;
        if (TraceEvent.isTracingStarted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxUI.measure.");
            sb.append(getTagName());
            strRelease = StringBuilderCache.release(sb);
            TraceEvent.beginSection(strRelease);
        } else {
            strRelease = null;
        }
        setLayoutParamsInternal();
        this.mView.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        if (TraceEvent.isTracingStarted()) {
            TraceEvent.endSection(strRelease);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleLayout() {
        /*
            r7 = this;
            boolean r0 = com.lynx.tasm.base.TraceEvent.isTracingStarted()
            if (r0 == 0) goto Lb5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "LynxUI.layout."
            r1.append(r0)
            java.lang.String r0 = r7.getTagName()
            r1.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.lynx.tasm.base.TraceEvent.beginSection(r6)
        L1d:
            T extends android.view.View r5 = r7.mView
            int r4 = r7.getLeft()
            int r3 = r7.getTop()
            int r2 = r7.getLeft()
            int r0 = r7.getWidth()
            int r2 = r2 + r0
            int r1 = r7.getTop()
            int r0 = r7.getHeight()
            int r1 = r1 + r0
            r5.layout(r4, r3, r2, r1)
            com.lynx.tasm.behavior.ui.UIParent r0 = r7.getParent()
            boolean r0 = r0 instanceof com.lynx.tasm.behavior.ui.UIShadowProxy
            if (r0 == 0) goto L4d
            com.lynx.tasm.behavior.ui.UIParent r0 = r7.getParent()
            com.lynx.tasm.behavior.ui.UIShadowProxy r0 = (com.lynx.tasm.behavior.ui.UIShadowProxy) r0
            r0.updateTransform()
        L4d:
            T extends android.view.View r0 = r7.mView
            android.view.ViewParent r0 = r0.getParent()
            boolean r0 = r0 instanceof android.view.ViewGroup
            if (r0 == 0) goto L88
            T extends android.view.View r0 = r7.mView
            android.view.ViewParent r3 = r0.getParent()
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            float r0 = r7.getSkewX()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 0
            if (r0 != 0) goto Lb3
            float r0 = r7.getSkewY()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Lb3
            r1 = 0
        L72:
            int r0 = r7.getOverflow()
            if (r0 != 0) goto L7a
            if (r1 == 0) goto L7f
        L7a:
            r3.setClipChildren(r2)
            if (r1 != 0) goto L88
        L7f:
            T extends android.view.View r1 = r7.mView
            android.graphics.Rect r0 = r7.getBoundRectForOverflow()
            androidx.core.view.ViewCompat.setClipBounds(r1, r0)
        L88:
            int r0 = r7.getOverflow()
            if (r0 == 0) goto La9
            int r0 = r7.getWidth()
            if (r0 == 0) goto L9a
            int r0 = r7.getHeight()
            if (r0 != 0) goto La9
        L9a:
            T extends android.view.View r1 = r7.mView
            boolean r0 = r1 instanceof com.lynx.tasm.behavior.ui.text.AndroidText
            if (r0 == 0) goto La9
            com.lynx.tasm.behavior.ui.text.AndroidText r1 = (com.lynx.tasm.behavior.ui.text.AndroidText) r1
            int r0 = r7.getOverflow()
            r1.setOverflow(r0)
        La9:
            boolean r0 = com.lynx.tasm.base.TraceEvent.isTracingStarted()
            if (r0 == 0) goto Lb2
            com.lynx.tasm.base.TraceEvent.endSection(r6)
        Lb2:
            return
        Lb3:
            r1 = 1
            goto L72
        Lb5:
            r6 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.LynxUI.handleLayout():void");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAnimationNodeReady() {
        super.onAnimationNodeReady();
        updatePerspectiveToView();
        if (shouldDoTransform()) {
            this.mBackgroundManager.setTransformOrigin(this.mTransformOrigin);
            if (shouldDoTransformTransition()) {
                this.mTransitionAnimator.applyTransformTransition(this);
            } else {
                TransitionAnimationManager transitionAnimationManager = this.mTransitionAnimator;
                if (transitionAnimationManager != null) {
                    transitionAnimationManager.endTransitionAnimator(4096);
                }
                this.mBackgroundManager.setTransform(this.mTransformRaw);
            }
        }
        if (this.mOffsetHasChanged) {
            BasicShape basicShape = this.mOffsetPath;
            if (basicShape != null) {
                float[] fArrPointAtProgress = LynxOffsetCalculator.pointAtProgress(basicShape.getPath(getWidth(), getHeight()), this.mOffsetDistance);
                if (this.mIsAutoOffsetRotate) {
                    applyOffsetAndRotate(fArrPointAtProgress[0], fArrPointAtProgress[1], fArrPointAtProgress[2]);
                } else {
                    applyOffsetAndRotate(fArrPointAtProgress[0], fArrPointAtProgress[1], this.mOffsetRotate);
                }
            }
            this.mOffsetHasChanged = false;
        }
        TransitionAnimationManager transitionAnimationManager2 = this.mTransitionAnimator;
        if (transitionAnimationManager2 != null) {
            transitionAnimationManager2.startTransitions();
        }
        KeyframeManager keyframeManager = this.mKeyframeManager;
        if (keyframeManager != null) {
            keyframeManager.notifyAnimationUpdated();
        }
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.isTouchMoving() && this.mHasTranslateDiff) {
            this.mContext.onPropsChanged(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updatePerspectiveToView() {
        /*
            r7 = this;
            com.lynx.tasm.behavior.LynxContext r0 = r7.mContext
            android.util.DisplayMetrics r0 = r0.getScreenMetrics()
            float r4 = r0.density
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            if (r0 == 0) goto L41
            int r0 = r0.size()
            r3 = 1
            if (r0 <= r3) goto L41
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            int r1 = r0.getInt(r3)
            r0 = 3
            if (r1 == r0) goto L41
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            int r0 = r0.getInt(r3)
            r2 = 0
            if (r0 != 0) goto L5c
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            double r2 = r0.getDouble(r2)
            double r0 = (double) r4
            double r2 = r2 * r0
            double r2 = r2 * r0
            float r0 = com.lynx.tasm.behavior.ui.LynxBaseUI.CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER
            double r0 = (double) r0
            double r2 = r2 * r0
            float r0 = (float) r2
        L33:
            float r1 = r7.mPrePerspectiveValue
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 == 0) goto L40
            r7.mPrePerspectiveValue = r0
            T extends android.view.View r1 = r7.mView
            r1.setCameraDistance(r0)
        L40:
            return
        L41:
            int r1 = r7.getWidth()
            int r0 = r7.getHeight()
            if (r1 <= r0) goto L57
            int r0 = r7.getWidth()
        L4f:
            float r1 = (float) r0
            float r1 = r1 * r4
            float r0 = com.lynx.tasm.behavior.ui.LynxBaseUI.CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER
            float r1 = r1 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            goto L96
        L57:
            int r0 = r7.getHeight()
            goto L4f
        L5c:
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            int r0 = r0.getInt(r3)
            if (r0 == r3) goto L6d
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            int r1 = r0.getInt(r3)
            r0 = 2
            if (r1 != r0) goto Laa
        L6d:
            com.lynx.tasm.behavior.LynxContext r0 = r7.mContext
            com.lynx.tasm.behavior.ui.UIBody r0 = r0.getUIBody()
            if (r0 == 0) goto Laa
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            int r0 = r0.getInt(r3)
            r5 = 4636737291354636288(0x4059000000000000, double:100.0)
            if (r0 != r3) goto L98
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            double r2 = r0.getDouble(r2)
            double r2 = r2 / r5
            com.lynx.tasm.behavior.LynxContext r0 = r7.mContext
            com.lynx.tasm.behavior.ui.UIBody r0 = r0.getUIBody()
            int r0 = r0.getLatestWidth()
        L90:
            double r0 = (double) r0
            double r2 = r2 * r0
        L92:
            float r1 = (float) r2
            float r1 = r1 * r4
            float r0 = com.lynx.tasm.behavior.ui.LynxBaseUI.CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER
        L96:
            float r0 = r0 * r1
            goto L33
        L98:
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            double r2 = r0.getDouble(r2)
            double r2 = r2 / r5
            com.lynx.tasm.behavior.LynxContext r0 = r7.mContext
            com.lynx.tasm.behavior.ui.UIBody r0 = r0.getUIBody()
            int r0 = r0.getLatestHeight()
            goto L90
        Laa:
            com.lynx.react.bridge.ReadableArray r0 = r7.mPerspective
            double r2 = r0.getDouble(r2)
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.LynxUI.updatePerspectiveToView():void");
    }

    public void setDrawHead(LynxBaseUI lynxBaseUI) {
        this.mDrawHead = lynxBaseUI;
    }

    public LynxUI(LynxContext lynxContext) {
        this(lynxContext, null);
    }

    public void execEnterAnim(HeroTransitionManager.LynxViewEnterFinishListener lynxViewEnterFinishListener) {
        this.mHeroAnimOwner.executeEnterAnim(lynxViewEnterFinishListener);
    }

    public void execExitAnim(HeroTransitionManager.LynxViewExitFinishListener lynxViewExitFinishListener) {
        this.mHeroAnimOwner.executeExitAnim(lynxViewExitFinishListener);
    }

    public void onAnimationEnd(String str) {
        this.mHeroAnimOwner.onAnimationEnd(str);
    }

    public void setEnterAnim(AnimationInfo animationInfo) {
        this.mHeroAnimOwner.setEnterAnim(animationInfo);
    }

    public void setExitAnim(AnimationInfo animationInfo) {
        this.mHeroAnimOwner.setExitAnim(animationInfo);
    }

    public void setPauseAnim(AnimationInfo animationInfo) {
        this.mHeroAnimOwner.setPauseAnim(animationInfo);
    }

    public void setResumeAnim(AnimationInfo animationInfo) {
        this.mHeroAnimOwner.setResumeAnim(animationInfo);
    }

    @LynxProp(name = "shared-element")
    public void setShareElement(String str) {
        this.mHeroAnimOwner.setSharedElementName(str);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "lynx-test-tag")
    public void setTestID(String str) {
        this.mView.setTag(str);
    }

    public LynxUI(Context context) {
        this((LynxContext) context);
    }

    public ReadableMap getKeyframes(String str) {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            return lynxContext.getKeyframes(str);
        }
        return null;
    }

    @LynxProp(defaultBoolean = false, name = "accessibility-elements-hidden")
    public void setAccessibilityElementsHidden(boolean z) {
        int i;
        T t2 = this.mView;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        t2.setImportantForAccessibility(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setAccessibilityHeading(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.mView.setAccessibilityHeading(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setAccessibilityValue(String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.mView.setStateDescription(str);
        }
    }

    public void setAnimation(AnimationInfo animationInfo) {
        prepareKeyframeManager();
        this.mKeyframeManager.setAnimation(animationInfo);
    }

    @LynxProp(name = "clip-path")
    public void setClipPath(ReadableArray readableArray) {
        this.mClipPath = BasicShape.CreateFromReadableArray(readableArray, this.mContext.getScreenMetrics().scaledDensity);
    }

    @LynxProp(name = "offset-distance")
    public void setOffsetDistance(float f) {
        if (this.mOffsetDistance != f) {
            this.mOffsetDistance = f;
            this.mOffsetHasChanged = true;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initTransitionAnimator(ReadableMap readableMap) {
        if (this.mTransitionAnimator == null) {
            this.mTransitionAnimator = new TransitionAnimationManager(getTransitionUI());
        }
        if (!this.mTransitionAnimator.initializeFromConfig(readableMap)) {
            this.mTransitionAnimator = null;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "accessibility-label")
    public void setAccessibilityLabel(Dynamic dynamic) {
        super.setAccessibilityLabel(dynamic);
        T t2 = this.mView;
        if (t2 != null) {
            t2.setFocusable(true);
            this.mView.setContentDescription(getAccessibilityLabel());
        }
    }

    @LynxProp(defaultBoolean = true, name = "enable-reuse-animation-state")
    public void setEnableReuseAnimationState(boolean z) {
        LynxContext lynxContext;
        this.mEnableReuseAnimationState = z;
        if (!z && (lynxContext = this.mContext) != null) {
            LynxFeatureCounter.count(69, lynxContext.getInstanceId());
        }
    }

    @LynxProp(name = "enter-transition-name")
    public void setEnterTransitionName(ReadableArray readableArray) {
        AnimationInfo animationInfo = AnimationInfo.toAnimationInfo(readableArray);
        if (animationInfo != null) {
            LynxContext lynxContext = this.mContext;
            if (lynxContext != null) {
                LynxFeatureCounter.count(64, lynxContext.getInstanceId());
            }
            HeroTransitionManager.inst().registerEnterAnim(this, animationInfo);
        }
    }

    @LynxProp(name = "exit-transition-name")
    public void setExitTransitionName(ReadableArray readableArray) {
        AnimationInfo animationInfo = AnimationInfo.toAnimationInfo(readableArray);
        if (animationInfo != null) {
            LynxContext lynxContext = this.mContext;
            if (lynxContext != null) {
                LynxFeatureCounter.count(65, lynxContext.getInstanceId());
            }
            HeroTransitionManager.inst().registerExitAnim(this, animationInfo);
        }
    }

    @LynxProp(name = "layout-animation-create-delay")
    public void setLayoutAnimationCreateDelay(double d) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(61, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.getLayoutCreateAnimation().setDelay((long) d);
    }

    @LynxProp(name = "layout-animation-create-duration")
    public void setLayoutAnimationCreateDuration(double d) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(61, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.setLayoutAnimationCreateDuration(d);
    }

    @LynxProp(name = "layout-animation-create-property")
    public void setLayoutAnimationCreateProperty(int i) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(61, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.getLayoutCreateAnimation().setAnimatedProperty(i);
    }

    @LynxProp(name = "layout-animation-create-timing-function")
    public void setLayoutAnimationCreateTimingFunc(ReadableArray readableArray) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(61, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.getLayoutCreateAnimation().setInterpolator(readableArray);
    }

    @LynxProp(name = "layout-animation-delete-delay")
    public void setLayoutAnimationDeleteDelay(double d) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(63, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.getLayoutDeleteAnimation().setDelay((long) d);
    }

    @LynxProp(name = "layout-animation-delete-duration")
    public void setLayoutAnimationDeleteDuration(double d) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(63, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.setLayoutAnimationDeleteDuration(d);
    }

    @LynxProp(name = "layout-animation-delete-property")
    public void setLayoutAnimationDeleteProperty(int i) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(63, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.getLayoutDeleteAnimation().setAnimatedProperty(i);
    }

    @LynxProp(name = "layout-animation-delete-timing-function")
    public void setLayoutAnimationDeleteTimingFunc(ReadableArray readableArray) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(63, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.getLayoutDeleteAnimation().setInterpolator(readableArray);
    }

    @LynxProp(name = "layout-animation-update-delay")
    public void setLayoutAnimationUpdateDelay(double d) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(62, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.getLayoutUpdateAnimation().setDelay((long) d);
    }

    @LynxProp(name = "layout-animation-update-duration")
    public void setLayoutAnimationUpdateDuration(double d) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(62, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.setLayoutAnimationUpdateDuration(d);
    }

    @LynxProp(name = "layout-animation-update-property")
    public void setLayoutAnimationUpdateProperty(int i) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(62, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.getLayoutUpdateAnimation().setAnimatedProperty(i);
    }

    @LynxProp(name = "layout-animation-update-timing-function")
    public void setLayoutAnimationUpdateTimingFunc(ReadableArray readableArray) {
        prepareLayoutAnimator();
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            LynxFeatureCounter.count(62, lynxContext.getInstanceId());
        }
        this.mLayoutAnimator.getLayoutUpdateAnimation().setInterpolator(readableArray);
    }

    @LynxProp(name = "offset-path")
    public void setOffsetPath(ReadableArray readableArray) {
        if (this.mRawOffsetShape != readableArray) {
            this.mRawOffsetShape = readableArray;
            this.mOffsetPath = BasicShape.CreateFromReadableArray(readableArray, this.mContext.getScreenMetrics().scaledDensity);
            this.mOffsetHasChanged = true;
        }
    }

    @LynxProp(name = "offset-rotate")
    public void setOffsetRotate(float f) {
        if (this.mOffsetRotate != f) {
            this.mOffsetRotate = f;
            this.mOffsetHasChanged = true;
            if (f != -1024.0f) {
                this.mIsAutoOffsetRotate = false;
            } else {
                this.mIsAutoOffsetRotate = true;
            }
        }
    }

    @LynxProp(name = "pause-transition-name")
    public void setPauseTransitionName(ReadableArray readableArray) {
        AnimationInfo animationInfo = AnimationInfo.toAnimationInfo(readableArray);
        if (animationInfo != null) {
            LynxContext lynxContext = this.mContext;
            if (lynxContext != null) {
                LynxFeatureCounter.count(66, lynxContext.getInstanceId());
            }
            HeroTransitionManager.inst().registerPauseAnim(this, animationInfo);
        }
    }

    @LynxProp(name = "hardware-layer")
    public void setRenderToHardwareTexture(boolean z) {
        int i;
        if (z) {
            LynxContext lynxContext = this.mContext;
            if (lynxContext != null) {
                LynxFeatureCounter.count(59, lynxContext.getInstanceId());
            }
            i = 2;
        } else {
            i = 0;
        }
        this.mView.setLayerType(i, null);
    }

    @LynxProp(name = "resume-transition-name")
    public void setResumeTransitionName(ReadableArray readableArray) {
        AnimationInfo animationInfo = AnimationInfo.toAnimationInfo(readableArray);
        if (animationInfo != null) {
            LynxContext lynxContext = this.mContext;
            if (lynxContext != null) {
                LynxFeatureCounter.count(67, lynxContext.getInstanceId());
            }
            HeroTransitionManager.inst().registerResumeAnim(this, animationInfo);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "transform")
    public void setTransform(ReadableArray readableArray) {
        this.mHasTranslateDiff = hasTranslateDiff(readableArray);
        super.setTransform(readableArray);
        if (getKeyframeManager() != null) {
            getKeyframeManager().notifyPropertyUpdated("Transform", this.mTransformRaw);
        }
    }

    public void setVisibilityForView(int i) {
        if (i == 0) {
            this.mSetVisibleByCSS = true;
            this.mView.setVisibility(0);
        } else {
            if (i != 4) {
                return;
            }
            this.mSetVisibleByCSS = false;
            this.mView.setVisibility(4);
        }
    }

    public boolean hasTranslateDiff(ReadableArray readableArray) {
        boolean z;
        boolean z2;
        List<TransformRaw> transformRaw = TransformRaw.toTransformRaw(readableArray);
        if (Float.compare(TransformRaw.hasXValue(this.mTransformRaw), TransformRaw.hasXValue(transformRaw)) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (Float.compare(TransformRaw.hasYValue(this.mTransformRaw), TransformRaw.hasYValue(transformRaw)) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setAccessibilityElement(Dynamic dynamic) {
        super.setAccessibilityElement(dynamic);
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
        if (this.mView != null && this.mAccessibilityElementStatus != -1 && lynxAccessibilityWrapper != null && lynxAccessibilityWrapper.enableHelper()) {
            T t2 = this.mView;
            int i = 1;
            if (this.mAccessibilityElementStatus != 1) {
                i = 2;
            }
            ViewCompat.setImportantForAccessibility(t2, i);
        }
    }

    @LynxProp(defaultFloat = 1.0f, name = "opacity")
    public void setAlpha(float f) {
        if (getKeyframeManager() != null) {
            getKeyframeManager().notifyPropertyUpdated("Alpha", Float.valueOf(f));
        }
        TransitionAnimationManager transitionAnimationManager = this.mTransitionAnimator;
        if (transitionAnimationManager != null && transitionAnimationManager.containTransition(1)) {
            this.mTransitionAnimator.applyPropertyTransition(this, 1, Float.valueOf(f));
            return;
        }
        if (f != this.mView.getAlpha()) {
            this.mView.setAlpha(f);
        }
        LayoutAnimationManager layoutAnimationManager = this.mLayoutAnimator;
        if (layoutAnimationManager != null) {
            layoutAnimationManager.updateAlpha(f);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setAnimation(ReadableArray readableArray) {
        if (readableArray == null) {
            KeyframeManager keyframeManager = this.mKeyframeManager;
            if (keyframeManager != null) {
                keyframeManager.endAllAnimation();
                this.mKeyframeManager = null;
            }
            this.mAnimationInfos = null;
            return;
        }
        prepareKeyframeManager();
        int size = readableArray.size();
        AnimationInfo[] animationInfoArr = new AnimationInfo[size];
        for (int i = 0; i < size; i++) {
            animationInfoArr[i] = AnimationInfo.toAnimationInfo(readableArray.getArray(i));
        }
        this.mAnimationInfos = animationInfoArr;
        this.mKeyframeManager.setAnimations(animationInfoArr);
    }

    @LynxProp(name = "overlap")
    public void setOverlap(Dynamic dynamic) {
        if (dynamic == null) {
            this.mOverlappingRendering = true;
            return;
        }
        ReadableType type = dynamic.getType();
        if (type == ReadableType.Boolean) {
            this.mOverlappingRendering = dynamic.asBoolean();
        } else {
            if (type != ReadableType.String) {
                return;
            }
            this.mOverlappingRendering = dynamic.asString().equalsIgnoreCase("true");
        }
    }

    @LynxProp(name = "transform-order")
    public void setTransformOrder(Dynamic dynamic) {
        if (dynamic == null) {
            this.mBackgroundManager.setTransformOrder(true);
            return;
        }
        ReadableType type = dynamic.getType();
        if (type == ReadableType.Boolean) {
            this.mBackgroundManager.setTransformOrder(dynamic.asBoolean());
        } else {
            if (type != ReadableType.String) {
                return;
            }
            this.mBackgroundManager.setTransformOrder(dynamic.asString().equalsIgnoreCase("true"));
        }
    }

    public void updateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            layoutParams.width = getWidth();
            layoutParams.height = getHeight();
            if (layoutParams != this.mView.getLayoutParams()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mView, layoutParams);
                return;
            }
            return;
        }
        throw new RuntimeException("LayoutPrams should not be null");
    }

    @LynxProp(defaultInt = 1, name = "visibility")
    public void setVisibility(int i) {
        TransitionAnimationManager transitionAnimationManager = this.mTransitionAnimator;
        if (transitionAnimationManager != null && transitionAnimationManager.containTransition(128)) {
            this.mTransitionAnimator.applyPropertyTransition(this, 128, Integer.valueOf(i));
            return;
        }
        int visibility = this.mView.getVisibility();
        if (i == 1) {
            this.mSetVisibleByCSS = true;
            this.mView.setVisibility(0);
            visibility = 0;
        } else if (i == 0) {
            this.mSetVisibleByCSS = false;
            visibility = 4;
            this.mView.setVisibility(4);
        }
        if (getParent() instanceof UIShadowProxy) {
            ((LynxUI) getParent()).setVisibilityForView(visibility);
        }
    }

    @LynxProp(name = "filter")
    public void setFilter(ReadableArray readableArray) {
        if (this.mView == null) {
            return;
        }
        if (readableArray != null && readableArray.size() == 3) {
            int i = readableArray.getInt(0);
            double d = readableArray.getDouble(1);
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        T t2 = this.mView;
                        if (t2 instanceof AndroidView) {
                            ((AndroidView) t2).setBlur((float) d);
                            return;
                        }
                        return;
                    }
                    return;
                }
                float fDoubleValue = (float) ((Double) UnitUtils.clamp(Double.valueOf(1.0d - d), Double.valueOf(0.0d), Double.valueOf(1.0d))).doubleValue();
                if (FloatUtils.floatsEqual(this.mGrayscaleAmount, fDoubleValue)) {
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setSaturation(fDoubleValue);
                Paint paint = new Paint(1);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                this.mView.setLayerType(2, paint);
                this.mGrayscaleAmount = fDoubleValue;
                return;
            }
        }
        this.mView.setLayerType(0, null);
        T t3 = this.mView;
        if (t3 instanceof AndroidView) {
            ((AndroidView) t3).removeBlur();
        }
        this.mGrayscaleAmount = 1.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setSign(int i, String str) {
        super.setSign(i, str);
    }

    public void onListCellAppear(String str, UIList uIList) {
        super.onListCellAppear(str, (LynxBaseUI) uIList);
        restoreKeyframeStateFromStorage(str, uIList);
    }

    public LynxUI(LynxContext lynxContext, Object obj) {
        super(lynxContext, obj);
        this.mGrayscaleAmount = 1.0f;
        this.mSetVisibleByCSS = true;
        this.mOverlappingRendering = true;
        this.mEnableReuseAnimationState = true;
        this.mFirstRender = true;
        this.mOffsetRotate = -1024.0f;
        this.mIsAutoOffsetRotate = true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean checkStickyOnParentScroll(int i, int i2) {
        PointF pointF;
        boolean zCheckStickyOnParentScroll = super.checkStickyOnParentScroll(i, i2);
        if (this.mSticky != null) {
            LynxBaseUI.Sticky sticky = this.mSticky;
            pointF = new PointF(sticky.x, sticky.y);
        } else {
            pointF = null;
        }
        this.mBackgroundManager.setPostTranlate(pointF);
        return zCheckStickyOnParentScroll;
    }

    public void insertDrawList(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2) {
        lynxBaseUI2.setDrawParent(this);
        if (lynxBaseUI == null) {
            LynxBaseUI lynxBaseUI3 = this.mDrawHead;
            if (lynxBaseUI3 != null) {
                lynxBaseUI3.mPreviousDrawUI = lynxBaseUI2;
                lynxBaseUI2.mNextDrawUI = lynxBaseUI3;
            }
            this.mDrawHead = lynxBaseUI2;
            return;
        }
        LynxBaseUI lynxBaseUI4 = lynxBaseUI.mNextDrawUI;
        if (lynxBaseUI4 != null) {
            lynxBaseUI4.mPreviousDrawUI = lynxBaseUI2;
            lynxBaseUI2.mNextDrawUI = lynxBaseUI4;
        }
        lynxBaseUI2.mPreviousDrawUI = lynxBaseUI;
        lynxBaseUI.mNextDrawUI = lynxBaseUI2;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public void onFocusChanged(boolean z, boolean z2) {
        if (!z2) {
            InputMethodManager inputMethodManager = LynxEnv.inst().getInputMethodManager();
            if (inputMethodManager == null) {
                LLog.w("LynxUI", "Failed to get InputMethodManager");
            } else if (z) {
                inputMethodManager.showSoftInput(this.mView, 1);
            } else {
                inputMethodManager.hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
            }
        }
    }

    private void restoreKeyframeStateFromStorage(String str, UIList uIList) {
        if (this.mEnableReuseAnimationState && !TextUtils.isEmpty(str) && this.mAnimationInfos != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Animation_");
            sb.append(constructListStateCacheKey(getTagName(), str, getIdSelector()));
            String strRelease = StringBuilderCache.release(sb);
            KeyframeManager keyframeManager = (KeyframeManager) uIList.nativeListStateCache.get(strRelease);
            if (keyframeManager != null) {
                uIList.nativeListStateCache.remove(strRelease);
                KeyframeManager keyframeManager2 = this.mKeyframeManager;
                if (keyframeManager2 != null) {
                    keyframeManager2.detachFromUI();
                    this.mKeyframeManager = null;
                }
                keyframeManager.attachToUI(this);
                this.mKeyframeManager = keyframeManager;
            } else {
                prepareKeyframeManager();
            }
            this.mKeyframeManager.setAnimations(this.mAnimationInfos);
            this.mKeyframeManager.notifyAnimationUpdated();
        }
    }

    @LynxUIMethod
    public void takeScreenshot(ReadableMap readableMap, Callback callback) {
        Bitmap.Config config;
        Bitmap.CompressFormat compressFormat;
        String str;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView == null) {
            callback.invoke(6, javaOnlyMap);
            return;
        }
        if (readableMap.getString("format", "jpeg").equals("png")) {
            config = Bitmap.Config.ARGB_8888;
            compressFormat = Bitmap.CompressFormat.PNG;
            str = "data:image/png;base64,";
        } else {
            config = Bitmap.Config.RGB_565;
            compressFormat = Bitmap.CompressFormat.JPEG;
            str = "data:image/jpeg;base64,";
        }
        float f = (float) readableMap.getDouble("scale", 1.0d);
        try {
            ILynxSystemInvokeService iLynxSystemInvokeService = (ILynxSystemInvokeService) LynxServiceCenter.inst().getService(ILynxSystemInvokeService.class);
            if (iLynxSystemInvokeService != null) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = iLynxSystemInvokeService.takeScreenshot(this.mView, config);
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.mView.getWidth(), this.mView.getHeight(), config);
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                boolean zIsDirty = this.mView.isDirty();
                this.mView.draw(canvas);
                if (zIsDirty) {
                    this.mView.postInvalidate();
                }
            }
            if (f != 1.0f) {
                Matrix matrix = new Matrix();
                matrix.setScale(f, f);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), matrix, true);
            }
            String strBitmapToBase64 = BitmapUtils.bitmapToBase64(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, compressFormat, 100, 2);
            javaOnlyMap.putInt("width", bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth());
            javaOnlyMap.putInt("height", bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
            new StringBuilder();
            javaOnlyMap.putString("data", O.C(str, strBitmapToBase64));
            callback.invoke(0, javaOnlyMap);
        } catch (Throwable unused) {
            callback.invoke(1, javaOnlyMap);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellDisAppear(String str, LynxBaseUI lynxBaseUI, boolean z) {
        super.onListCellDisAppear(str, lynxBaseUI, z);
        saveKeyframeStateToStorage(str, lynxBaseUI, z);
    }

    private void saveKeyframeStateToStorage(String str, LynxBaseUI lynxBaseUI, boolean z) {
        if (this.mEnableReuseAnimationState && !TextUtils.isEmpty(str)) {
            if (z && this.mKeyframeManager == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Animation_");
            sb.append(constructListStateCacheKey(getTagName(), str, getIdSelector()));
            String strRelease = StringBuilderCache.release(sb);
            if (!z) {
                lynxBaseUI.removeKeyFromNativeStorage(strRelease);
            } else {
                lynxBaseUI.storeKeyToNativeStorage(strRelease, this.mKeyframeManager);
            }
            KeyframeManager keyframeManager = this.mKeyframeManager;
            if (keyframeManager != null) {
                keyframeManager.detachFromUI();
            }
            this.mKeyframeManager = null;
        }
    }

    public void applyOffsetAndRotate(float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(TransformRaw.createTransformRaw(1, new PlatformLength(f - this.mLastOffsetEffectX, 0), 0, new PlatformLength(f2 - this.mLastOffsetEffectY, 0), 0, new PlatformLength(0.0f, 0), 0));
        arrayList.add(TransformRaw.createTransformRaw(32, f3 - this.mLastOffsetEffectRotate, 0, 0.0f, 0, 0.0f, 0));
        this.mLastOffsetEffectX = f;
        this.mLastOffsetEffectY = f2;
        this.mLastOffsetEffectRotate = f3;
        if (this.mBackgroundManager.getTransformProps() == null) {
            this.mBackgroundManager.setTransform(arrayList);
        } else {
            this.mBackgroundManager.appendTransform(arrayList);
        }
    }
}
