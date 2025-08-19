package com.lynx.tasm.behavior.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.animation.keyframe.KeyframeManager;
import com.lynx.tasm.animation.layout.LayoutAnimationManager;
import com.lynx.tasm.animation.transition.TransitionAnimationManager;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.CSSPropertySetter;
import com.lynx.tasm.behavior.ForegroundListener;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxIntersectionObserver;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxPropGroup;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.lynx.tasm.behavior.PatchFinishListener;
import com.lynx.tasm.behavior.PropertiesDispatcher;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.TouchEventDispatcher;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.event.EventTargetBase;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityHelper;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll;
import com.lynx.tasm.behavior.ui.scroll.IScrollSticky;
import com.lynx.tasm.behavior.ui.utils.BorderStyle;
import com.lynx.tasm.behavior.ui.utils.LynxBackground;
import com.lynx.tasm.behavior.ui.utils.LynxMask;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.behavior.ui.utils.TransformOrigin;
import com.lynx.tasm.behavior.ui.utils.TransformRaw;
import com.lynx.tasm.behavior.utils.PropsUpdater;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxEventDetail;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.LynxNewGestureDelegate;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.handler.BaseGestureHandler;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.SizeValue;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public abstract class LynxBaseUI implements UIParent, EventTarget, PropertiesDispatcher, Cloneable, LynxNewGestureDelegate {
    public boolean hasTransformChanged;
    public ArrayList mAccessibilityActions;
    public int mAccessibilityElementStatus;
    public ArrayList<String> mAccessibilityElements;
    public ArrayList<String> mAccessibilityElementsA11y;
    public boolean mAccessibilityEnableTap;
    public String mAccessibilityId;
    public boolean mAccessibilityKeepFocused;
    public String mAccessibilityLabel;
    public String mAccessibilityRoleDescription;
    public String mAccessibilityStatus;
    public LynxAccessibilityHelper.LynxAccessibilityTraits mAccessibilityTraits;
    public int mBackgroundColor;
    public Bitmap.Config mBitmapConfig;
    public boolean mBlockListEvent;
    public boolean mBlockNativeEvent;
    public ArrayList<ArrayList<SizeValue>> mBlockNativeEventAreas;
    public int mBorderBottomWidth;
    public int mBorderLeftWidth;
    public int mBorderRightWidth;
    public int mBorderSpacingIndex;
    public int mBorderTopWidth;
    public int mBorderWidth;
    public Rect mBound;
    public ArrayList<Runnable> mBoundingClientRectCallbacks;
    public int mCSSPosition;
    public final List<LynxBaseUI> mChildren;
    public boolean mClipToRadius;
    public boolean mConsumeHoverEvent;
    public ArrayList<ArrayList<Float>> mConsumeSlideEventAngles;
    public LynxContext mContext;
    public ReadableMap mDataset;
    public UIParent mDrawParent;
    public DrawableCallback mDrawableCallback;
    public boolean mEnableBitmapGradient;
    public Boolean mEnableExposureUIMargin;
    public boolean mEnableScrollMonitor;
    public boolean mEnableTouchPseudoPropagation;
    public EventTarget.EnableStatus mEventThrough;
    public Map<String, EventsListener> mEvents;
    public String mExposureArea;
    public String mExposureID;
    public String mExposureScene;
    public float mExposureScreenMarginBottom;
    public float mExposureScreenMarginLeft;
    public float mExposureScreenMarginRight;
    public float mExposureScreenMarginTop;
    public String mExposureUIMarginBottom;
    public String mExposureUIMarginLeft;
    public String mExposureUIMarginRight;
    public String mExposureUIMarginTop;
    public float mExtraOffsetX;
    public float mExtraOffsetY;
    public int mFlattenChildrenCount;
    public boolean mFocusable;
    public float mFontSize;
    public int mGestureArenaMemberId;
    public Map<Integer, GestureDetector> mGestureDetectors;
    public Map<Integer, BaseGestureHandler> mGestureHandlers;
    public boolean mHasRadius;
    public boolean mHasTranslateDiff;
    public int mHeight;
    public float mHitSlopBottom;
    public float mHitSlopLeft;
    public float mHitSlopRight;
    public float mHitSlopTop;
    public Matrix mHitTestMatrix;
    public String mIdSelector;
    public EventTarget.EnableStatus mIgnoreFocus;
    public int mImageRendering;
    public boolean mIncludeNativeGesture;
    public boolean mIsFirstAnimatedReady;
    public boolean mIsTransformNode;
    public final Point mLastSize;
    public float mLastTranslateZ;
    public final Point mLatestSize;
    public int mLeft;
    public LynxBackground mLynxBackground;
    public int mLynxDirection;
    public LynxMask mLynxMask;
    public int mMarginBottom;
    public int mMarginLeft;
    public int mMarginRight;
    public int mMarginTop;
    public float mMaxHeight;
    public String mName;
    public boolean mNeedSortChildren;
    public LynxBaseUI mNextDrawUI;
    public int mNodeIndex;
    public WeakReference<int[]> mOffsetDescendantRectToLynxView;
    public boolean mOnResponseChain;
    public int mOriginLeft;
    public int mOriginTop;
    public int mOverflow;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public Object mParam;
    public UIParent mParent;
    public ReadableArray mPerspective;
    public float mPrePerspectiveValue;
    public LynxBaseUI mPreviousDrawUI;
    public final JavaOnlyMap mProps;
    public int mPseudoStatus;
    public String mRefId;
    public String mScrollMonitorTag;
    public volatile ScrollStateChangeListener mScrollStateChangeListener;
    public boolean mShouldAttachChildrenView;
    public int mSign;
    public float mSkewX;
    public float mSkewY;
    public boolean mSkipLayoutUpdated;
    public boolean mSkipRedirection;
    public volatile Set<ScrollStateChangeListener> mStateChangeListeners;
    public Sticky mSticky;
    public String mTagName;
    public String mTestTagName;
    public int mTop;
    public float mTouchSlop;
    public Matrix mTransformMatrix;
    public TransformOrigin mTransformOrigin;
    public List<TransformRaw> mTransformRaw;
    public float mTranslationZ;
    public CSSPropertySetter.UIPaintStyles mUIPaintStyles;
    public Dynamic mUseLocalCache;
    public int mWidth;
    public boolean nativeInteractionEnabled;
    public boolean userInteractionEnabled;
    public static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5};
    public static final int[] sDefaultOffsetToLynxView = {Integer.MIN_VALUE, Integer.MIN_VALUE};
    public static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);

    public boolean canHaveFlattenChild() {
        return true;
    }

    public void consumeGesture(boolean z) {
    }

    public boolean dispatchEvent(LynxEventDetail lynxEventDetail) {
        return false;
    }

    @Override // com.lynx.tasm.behavior.PropertiesDispatcher
    public void dispatchProperties(StylesDiffMap stylesDiffMap) {
    }

    public boolean dispatchTouch(MotionEvent motionEvent) {
        return false;
    }

    public boolean enableLayoutAnimation() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.UIParent
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return null;
    }

    public LynxBaseUI getExposeReceiveTarget() {
        return this;
    }

    public int getInitialOverflowType() {
        return 1;
    }

    public KeyframeManager getKeyframeManager() {
        return null;
    }

    public LayoutAnimationManager getLayoutAnimator() {
        return null;
    }

    public float getScaleX() {
        return 1.0f;
    }

    public float getScaleY() {
        return 1.0f;
    }

    public int getScrollX() {
        return 0;
    }

    public int getScrollY() {
        return 0;
    }

    public TransitionAnimationManager getTransitionAnimator() {
        return null;
    }

    public float getTranslationX() {
        return 0.0f;
    }

    public float getTranslationY() {
        return 0.0f;
    }

    public Object getValueFromNativeStorage(String str) {
        return null;
    }

    public boolean getVisibility() {
        return true;
    }

    public void initTransitionAnimator(ReadableMap readableMap) {
    }

    public boolean initialPropsFlushed(String str, String str2) {
        return true;
    }

    public void initialize() {
    }

    public void interceptGesture(boolean z) {
    }

    @Override // com.lynx.tasm.behavior.ui.UIParent
    public void invalidate() {
    }

    public boolean isAccessibilityDirectionVertical() {
        return true;
    }

    public boolean isAccessibilityHostUI() {
        return false;
    }

    public boolean isCustomHittest() {
        return false;
    }

    public boolean isFlatten() {
        return false;
    }

    public boolean isOverlay() {
        return false;
    }

    public boolean isScrollContainer() {
        return false;
    }

    public boolean isScrollable() {
        return false;
    }

    public boolean isVisible() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void offResponseChain() {
        this.mOnResponseChain = false;
    }

    public void onAnimationNodeReady() {
    }

    public void onAnimationUpdated() {
    }

    public void onBeforeAnimation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
    }

    public void onBorderRadiusUpdated(int i) {
    }

    public void onDrawingPositionChanged() {
    }

    public void onFocusChanged(boolean z, boolean z2) {
    }

    public void onLayoutFinish(long j) {
    }

    public void onLayoutFinish(long j, LynxBaseUI lynxBaseUI) {
    }

    public void onNodeReload() {
    }

    public void onNodeRemoved() {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onResponseChain() {
        this.mOnResponseChain = true;
    }

    public void removeChildrenExposureUI() {
    }

    public void removeKeyFromNativeStorage(String str) {
    }

    public void renderIfNeeded() {
    }

    public boolean requestChildUIRectangleOnScreen(LynxBaseUI lynxBaseUI, Rect rect, boolean z) {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.UIParent
    public void requestLayout() {
    }

    public float[] scrollBy(float f, float f2) {
        return new float[]{0.0f, 0.0f, f, f2};
    }

    @LynxProp(name = "accessibility-heading")
    public void setAccessibilityHeading(boolean z) {
    }

    @LynxProp(name = "accessibility-value")
    public void setAccessibilityValue(String str) {
    }

    public void setAnimation(ReadableArray readableArray) {
    }

    @LynxProp(name = "caret-color")
    public void setCaretColor(String str) {
    }

    public void setInitialPropsHasFlushed(String str, String str2) {
    }

    public void storeKeyToNativeStorage(String str, Object obj) {
    }

    public void updateExtraData(Object obj) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean enableTouchPseudoPropagation() {
        return this.mEnableTouchPseudoPropagation;
    }

    public int flattenChildrenCount() {
        return this.mFlattenChildrenCount;
    }

    public ArrayList<String> getAccessibilityActions() {
        return this.mAccessibilityActions;
    }

    public int getAccessibilityElementStatus() {
        return this.mAccessibilityElementStatus;
    }

    public ArrayList<String> getAccessibilityElements() {
        return this.mAccessibilityElements;
    }

    public ArrayList<String> getAccessibilityElementsA11y() {
        return this.mAccessibilityElementsA11y;
    }

    public boolean getAccessibilityEnableTap() {
        return this.mAccessibilityEnableTap;
    }

    public String getAccessibilityId() {
        return this.mAccessibilityId;
    }

    public boolean getAccessibilityKeepFocused() {
        return this.mAccessibilityKeepFocused;
    }

    public CharSequence getAccessibilityLabel() {
        return this.mAccessibilityLabel;
    }

    public String getAccessibilityRoleDescription() {
        return this.mAccessibilityRoleDescription;
    }

    public String getAccessibilityStatus() {
        return this.mAccessibilityStatus;
    }

    public LynxAccessibilityHelper.LynxAccessibilityTraits getAccessibilityTraits() {
        return this.mAccessibilityTraits;
    }

    public int getBorderBottomWidth() {
        return this.mBorderBottomWidth;
    }

    public int getBorderLeftWidth() {
        return this.mBorderLeftWidth;
    }

    public int getBorderRightWidth() {
        return this.mBorderRightWidth;
    }

    public int getBorderTopWidth() {
        return this.mBorderTopWidth;
    }

    public Rect getBound() {
        return this.mBound;
    }

    public int getCSSPositionType() {
        return this.mCSSPosition;
    }

    public List<LynxBaseUI> getChildren() {
        return this.mChildren;
    }

    public boolean getClipToRadius() {
        return this.mClipToRadius;
    }

    @Override // com.lynx.tasm.behavior.event.EventTargetBase
    public ReadableMap getDataset() {
        return this.mDataset;
    }

    public Dynamic getEnableLocalCache() {
        return this.mUseLocalCache;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public Map<String, EventsListener> getEvents() {
        return this.mEvents;
    }

    public String getExposureArea() {
        return this.mExposureArea;
    }

    public String getExposureID() {
        return this.mExposureID;
    }

    public String getExposureScene() {
        return this.mExposureScene;
    }

    public float getExposureScreenMarginBottom() {
        return this.mExposureScreenMarginBottom;
    }

    public float getExposureScreenMarginLeft() {
        return this.mExposureScreenMarginLeft;
    }

    public float getExposureScreenMarginRight() {
        return this.mExposureScreenMarginRight;
    }

    public float getExposureScreenMarginTop() {
        return this.mExposureScreenMarginTop;
    }

    public String getExposureUIMarginBottom() {
        return this.mExposureUIMarginBottom;
    }

    public String getExposureUIMarginLeft() {
        return this.mExposureUIMarginLeft;
    }

    public String getExposureUIMarginRight() {
        return this.mExposureUIMarginRight;
    }

    public String getExposureUIMarginTop() {
        return this.mExposureUIMarginTop;
    }

    public float getFontSize() {
        return this.mFontSize;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public int getGestureArenaMemberId() {
        return this.mGestureArenaMemberId;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public Map<Integer, GestureDetector> getGestureDetectorMap() {
        return this.mGestureDetectors;
    }

    public boolean getHasRadius() {
        return this.mHasRadius;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public String getIdSelector() {
        return this.mIdSelector;
    }

    public int getImageRendering() {
        return this.mImageRendering;
    }

    public boolean getIncludeNativeGesture() {
        return this.mIncludeNativeGesture;
    }

    public Point getLastSize() {
        return this.mLastSize;
    }

    public float getLastTranslateZ() {
        return this.mLastTranslateZ;
    }

    public Point getLatestSize() {
        return this.mLatestSize;
    }

    public int getLeft() {
        return this.mLeft;
    }

    public LynxBackground getLynxBackground() {
        return this.mLynxBackground;
    }

    public LynxContext getLynxContext() {
        return this.mContext;
    }

    public LynxMask getLynxMask() {
        return this.mLynxMask;
    }

    public int getMarginBottom() {
        return this.mMarginBottom;
    }

    public int getMarginLeft() {
        return this.mMarginLeft;
    }

    public int getMarginRight() {
        return this.mMarginRight;
    }

    public int getMarginTop() {
        return this.mMarginTop;
    }

    public String getName() {
        return this.mName;
    }

    public boolean getNeedSortChildren() {
        return this.mNeedSortChildren;
    }

    public LynxBaseUI getNextDrawUI() {
        return this.mNextDrawUI;
    }

    public int getNodeIndex() {
        return this.mNodeIndex;
    }

    public int getOriginLeft() {
        return this.mOriginLeft;
    }

    public int getOriginTop() {
        return this.mOriginTop;
    }

    public int getOverflow() {
        return this.mOverflow;
    }

    public int getPaddingBottom() {
        return this.mPaddingBottom;
    }

    public int getPaddingLeft() {
        return this.mPaddingLeft;
    }

    public int getPaddingRight() {
        return this.mPaddingRight;
    }

    public int getPaddingTop() {
        return this.mPaddingTop;
    }

    public UIParent getParent() {
        return this.mParent;
    }

    public LynxBaseUI getPreviousDrawUI() {
        return this.mPreviousDrawUI;
    }

    public JavaOnlyMap getProps() {
        return this.mProps;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public int getPseudoStatus() {
        return this.mPseudoStatus;
    }

    public float getRealTimeTranslationZ() {
        return this.mTranslationZ;
    }

    public String getRefIdSelector() {
        return this.mRefId;
    }

    public String getScrollMonitorTag() {
        return this.mScrollMonitorTag;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public int getSign() {
        return this.mSign;
    }

    public float getSkewX() {
        return this.mSkewX;
    }

    public float getSkewY() {
        return this.mSkewY;
    }

    public boolean getSkipRedirection() {
        return this.mSkipRedirection;
    }

    public String getTagName() {
        return this.mTagName;
    }

    public int getTop() {
        return this.mTop;
    }

    public TransformOrigin getTransformOriginStr() {
        return this.mTransformOrigin;
    }

    public List<TransformRaw> getTransformRaws() {
        return this.mTransformRaw;
    }

    public float getTranslationZ() {
        return this.mTranslationZ;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isEnableScrollMonitor() {
        return this.mEnableScrollMonitor;
    }

    public boolean isFirstAnimatedReady() {
        return this.mIsFirstAnimatedReady;
    }

    public boolean isFocusable() {
        return this.mFocusable;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean isOnResponseChain() {
        return this.mOnResponseChain;
    }

    public boolean isUserInteractionEnabled() {
        return this.userInteractionEnabled;
    }

    public void flattenChildrenCountDecrement() {
        this.mFlattenChildrenCount--;
    }

    public void flattenChildrenCountIncrement() {
        this.mFlattenChildrenCount++;
    }

    public LynxBaseUI getDrawParent() {
        return (LynxBaseUI) this.mDrawParent;
    }

    public String getExposeUniqueID() {
        return String.valueOf(this.mSign);
    }

    public Matrix getHitTestMatrix() {
        this.mHitTestMatrix.reset();
        return this.mHitTestMatrix;
    }

    public final int getLatestHeight() {
        return this.mLatestSize.y;
    }

    public final int getLatestWidth() {
        return this.mLatestSize.x;
    }

    public JSONObject getPlatformCustomInfo() {
        return new JSONObject();
    }

    public String getTestID() {
        String str = this.mTestTagName;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public Matrix getTransformMatrix() {
        this.mTransformMatrix.reset();
        return this.mTransformMatrix;
    }

    public Window getWindow() {
        return ContextUtils.getWindow(this.mContext);
    }

    public boolean isEnableNewGesture() {
        if (this.mGestureArenaMemberId > 0) {
            return true;
        }
        return false;
    }

    public void onNodeReady() {
        onAnimationNodeReady();
        afterAnimationNodeReady();
    }

    public void recognizeGesturere() {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            lynxContext.onGestureRecognized(this);
        }
    }

    private boolean isImageConfigBadCase() {
        if (Build.VERSION.SDK_INT == 25 && isMeizu15()) {
            return true;
        }
        return false;
    }

    public Rect getBoundRectForOverflow() {
        if (getOverflow() == 3) {
            return null;
        }
        return getClipBounds();
    }

    public boolean getEnableExposureUIMargin() {
        Boolean bool = this.mEnableExposureUIMargin;
        if (bool != null) {
            return bool.booleanValue();
        }
        return this.mContext.getEnableExposureUIMargin();
    }

    public int[] getOffsetDescendantRectToLynxView() {
        int[] iArr = this.mOffsetDescendantRectToLynxView.get();
        if (iArr != null) {
            return iArr;
        }
        return sDefaultOffsetToLynxView;
    }

    public CSSPropertySetter.UIPaintStyles getOrCreateUIPaintStyles() {
        if (this.mUIPaintStyles == null) {
            this.mUIPaintStyles = new CSSPropertySetter.UIPaintStyles();
        }
        return this.mUIPaintStyles;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public EventTarget getRootLynxPageUI() {
        EventTarget parentLynxPageUI = this;
        while (parentLynxPageUI != null && parentLynxPageUI.getParentLynxPageUI() != null) {
            parentLynxPageUI = parentLynxPageUI.getParentLynxPageUI();
        }
        return parentLynxPageUI;
    }

    public TouchEventDispatcher getTouchEventDispatcher() {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            return lynxContext.getTouchEventDispatcher();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean hasConsumeSlideEventAngles() {
        ArrayList<ArrayList<Float>> arrayList = this.mConsumeSlideEventAngles;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean hasSizeChanged() {
        return !this.mLastSize.equals(this.mLatestSize);
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean isClickable() {
        Map<String, EventsListener> map = this.mEvents;
        if (map != null && map.containsKey("tap")) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean isLongClickable() {
        Map<String, EventsListener> map = this.mEvents;
        if (map != null && map.containsKey("longpress")) {
            return true;
        }
        return false;
    }

    public void onAttach() {
        this.mLynxBackground.onAttach();
        LynxMask lynxMask = this.mLynxMask;
        if (lynxMask != null) {
            lynxMask.onAttach();
        }
    }

    public void onDetach() {
        this.mLynxBackground.onDetach();
        LynxMask lynxMask = this.mLynxMask;
        if (lynxMask != null) {
            lynxMask.onDetach();
        }
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public EventTarget parent() {
        UIParent uIParent = this.mParent;
        if (uIParent instanceof EventTarget) {
            return (EventTarget) uIParent;
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.event.EventTargetBase
    public EventTargetBase parentResponder() {
        UIParent uIParent = this.mParent;
        if (uIParent instanceof EventTargetBase) {
            return (EventTargetBase) uIParent;
        }
        return null;
    }

    private float getTouchSlop() {
        if (this.mOnResponseChain) {
            return this.mTouchSlop * this.mContext.getResources().getDisplayMetrics().density;
        }
        return 0.0f;
    }

    private synchronized void initScrollStateChangeListener() {
        if (this.mScrollStateChangeListener != null) {
            return;
        }
        this.mScrollStateChangeListener = new ScrollStateChangeListener() { // from class: com.lynx.tasm.behavior.ui.LynxBaseUI.2
            @Override // com.lynx.tasm.behavior.ui.ScrollStateChangeListener
            public void onScrollStateChanged(int i) {
                ScrollStateChangeListener[] scrollStateChangeListenerArr;
                synchronized (LynxBaseUI.this) {
                    scrollStateChangeListenerArr = (ScrollStateChangeListener[]) LynxBaseUI.this.mStateChangeListeners.toArray(new ScrollStateChangeListener[LynxBaseUI.this.mStateChangeListeners.size()]);
                }
                for (ScrollStateChangeListener scrollStateChangeListener : scrollStateChangeListenerArr) {
                    scrollStateChangeListener.onScrollStateChanged(i);
                }
            }
        };
    }

    public static boolean isMeizu() {
        String str = Build.BRAND;
        if (str == null || str.toLowerCase(Locale.ENGLISH).indexOf("meizu") <= -1) {
            return false;
        }
        return true;
    }

    public static boolean isMeizu15() {
        if (isMeizu()) {
            String str = Build.DEVICE;
            if (!TextUtils.isEmpty(str)) {
                return str.contains("15");
            }
            return false;
        }
        return false;
    }

    public void afterAnimationNodeReady() {
        if (this.mIsFirstAnimatedReady) {
            this.mIsFirstAnimatedReady = false;
        }
        Point point = this.mLastSize;
        Point point2 = this.mLatestSize;
        point.x = point2.x;
        point.y = point2.y;
        this.hasTransformChanged = false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public HashMap<String, EventTarget> getChildrenLynxPageUI() {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.getUIBody() != null) {
            return this.mContext.getUIBody().getChildrenLynxPageUI();
        }
        return null;
    }

    public GestureArenaManager getGestureArenaManager() {
        LynxUIOwner lynxUIOwner;
        LynxContext lynxContext = this.mContext;
        if (lynxContext == null || (lynxUIOwner = lynxContext.getLynxUIOwner()) == null) {
            return null;
        }
        return lynxUIOwner.getGestureArenaManager();
    }

    public LynxBaseUI getParentBaseUI() {
        UIParent uIParent = this.mParent;
        if (uIParent instanceof UIShadowProxy) {
            return (LynxBaseUI) ((LynxBaseUI) uIParent).getParent();
        }
        return (LynxBaseUI) uIParent;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public EventTarget getParentLynxPageUI() {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.getUIBody() != null) {
            return this.mContext.getUIBody().getParentLynxPageUI();
        }
        return null;
    }

    public Rect getRectWithoutTransform() {
        float originLeft = getOriginLeft();
        float originTop = getOriginTop();
        return new Rect((int) originLeft, (int) originTop, (int) (originLeft + getWidth()), (int) (originTop + getHeight()));
    }

    public void layout() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().layout();
        }
    }

    public void measure() {
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().measure();
        }
    }

    public final boolean shouldDoTransform() {
        if (!this.hasTransformChanged) {
            if ((TransformRaw.hasPercent(this.mTransformRaw) || TransformOrigin.hasPercent(this.mTransformOrigin)) && hasSizeChanged()) {
                return true;
            }
            return false;
        }
        return true;
    }

    private void sendLayoutChangeEvent() {
        Map<String, EventsListener> map = this.mEvents;
        if (map != null && map.containsKey("layoutchange")) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(getSign(), "layoutchange", getPositionInfo(LynxEnv.inst().enableTransformForPositionCalculation())));
        }
    }

    public boolean eventThrough() {
        EventTarget.EnableStatus enableStatus = this.mEventThrough;
        if (enableStatus == EventTarget.EnableStatus.Enable) {
            return true;
        }
        if (enableStatus == EventTarget.EnableStatus.Disable || parent() == null) {
            return false;
        }
        EventTarget eventTargetParent = parent();
        if (eventTargetParent instanceof UIBody) {
            return false;
        }
        return eventTargetParent.eventThrough();
    }

    public Rect getClipBounds() {
        int i;
        int width = getWidth();
        int height = getHeight();
        DisplayMetrics screenMetrics = getLynxContext().getScreenMetrics();
        int i2 = 0;
        if ((getOverflow() & 1) != 0) {
            int i3 = screenMetrics.widthPixels;
            i = -i3;
            width += i3 * 2;
        } else {
            i = 0;
        }
        if ((getOverflow() & 2) != 0) {
            int i4 = screenMetrics.heightPixels;
            i2 = -i4;
            height += i4 * 2;
        }
        return new Rect(i, i2, width + i, height + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<Integer, BaseGestureHandler> getGestureHandlers() {
        if (!isEnableNewGesture()) {
            return null;
        }
        if (this.mGestureHandlers == null && (this instanceof GestureArenaMember)) {
            this.mGestureHandlers = BaseGestureHandler.convertToGestureHandler(getSign(), getLynxContext(), (GestureArenaMember) this, getGestureDetectorMap());
        }
        return this.mGestureHandlers;
    }

    public Rect getRectToWindow() {
        UIBody.UIBodyView bodyView = this.mContext.getUIBody().getBodyView();
        if (bodyView == null) {
            return new Rect();
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(bodyView, iArr);
        Rect boundingClientRect = getBoundingClientRect();
        boundingClientRect.offset(iArr[0], iArr[1]);
        return boundingClientRect;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean ignoreFocus() {
        EventTarget.EnableStatus enableStatus = this.mIgnoreFocus;
        if (enableStatus == EventTarget.EnableStatus.Enable) {
            return true;
        }
        if (enableStatus == EventTarget.EnableStatus.Disable || parent() == null) {
            return false;
        }
        EventTarget eventTargetParent = parent();
        if (eventTargetParent instanceof UIBody) {
            return false;
        }
        return eventTargetParent.ignoreFocus();
    }

    public void onLayoutUpdated() {
        if (this.mSkipLayoutUpdated) {
            return;
        }
        this.mLynxBackground.updatePaddingWidths(this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, this.mPaddingLeft);
        LynxMask lynxMask = this.mLynxMask;
        if (lynxMask != null) {
            lynxMask.updatePaddingWidths(this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, this.mPaddingLeft);
        }
        invalidate();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPropsUpdated() {
        GestureArenaManager gestureArenaManager;
        if (this.mContext != null) {
            this.mContext.addUIToExposedMap(this);
        }
        if (this.mGestureHandlers != null && (this instanceof GestureArenaMember) && (gestureArenaManager = getGestureArenaManager()) != null && !gestureArenaManager.isMemberExist(getGestureArenaMemberId())) {
            this.mGestureArenaMemberId = gestureArenaManager.addMember((GestureArenaMember) this);
        }
    }

    public void uiOwnerDidPerformLayout() {
        if (this.mBoundingClientRectCallbacks.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.mBoundingClientRectCallbacks);
        this.mBoundingClientRectCallbacks.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    private LynxMask getOrCreateLynxMask() {
        if (this.mLynxMask == null) {
            LynxMask lynxMask = new LynxMask(this.mContext);
            this.mLynxMask = lynxMask;
            lynxMask.setDrawableCallback(this.mDrawableCallback);
            this.mLynxMask.setFontSize(this.mFontSize);
            this.mLynxMask.setEnableBitmapGradient(this.mEnableBitmapGradient);
            this.mLynxMask.setBitmapConfig(this.mBitmapConfig);
            this.mLynxMask.setBorderWidth(SPACING_TYPES[this.mBorderSpacingIndex], this.mBorderWidth);
            this.mLynxMask.updatePaddingWidths(this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, this.mPaddingLeft);
        }
        return this.mLynxMask;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void destroy() {
        LynxUIOwner lynxUIOwner;
        if (this instanceof PatchFinishListener) {
            this.mContext.unregisterPatchFinishListener((PatchFinishListener) this);
        }
        if ((this instanceof ForegroundListener) && (lynxUIOwner = this.mContext.getLynxUIOwner()) != null) {
            lynxUIOwner.unregisterForegroundListener((ForegroundListener) this);
        }
        if (this.mContext.getIntersectionObserverManager() != null) {
            this.mContext.getIntersectionObserverManager().removeAttachedIntersectionObserver(this);
        }
        this.mLynxBackground.onDetach();
        LynxMask lynxMask = this.mLynxMask;
        if (lynxMask != null) {
            lynxMask.onDetach();
        }
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            lynxAccessibilityWrapper.addOrRemoveUIFromExclusiveMap(this, false);
        }
        GestureArenaManager gestureArenaManager = getGestureArenaManager();
        if (gestureArenaManager != null && (this instanceof GestureArenaMember)) {
            gestureArenaManager.removeMember((GestureArenaMember) this);
        }
        Map<Integer, BaseGestureHandler> map = this.mGestureHandlers;
        if (map != null) {
            map.clear();
        }
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LynxBaseUI m740clone() {
        LynxBaseUI lynxBaseUICreateUI = this.mContext.getLynxUIOwner().createUI(this.mTagName, false);
        applyUIPaintStylesToTarget(lynxBaseUICreateUI);
        Iterator<LynxBaseUI> it = getChildren().iterator();
        while (it.hasNext()) {
            LynxBaseUI lynxBaseUIM740clone = it.next().m740clone();
            lynxBaseUICreateUI.insertChild(lynxBaseUIM740clone, lynxBaseUICreateUI.getChildren().size());
            ((UIGroup) lynxBaseUICreateUI).insertView((LynxUI) lynxBaseUIM740clone);
        }
        lynxBaseUICreateUI.updateProperties(new StylesDiffMap(this.mProps));
        lynxBaseUICreateUI.updateLayoutSize(getWidth(), getHeight());
        lynxBaseUICreateUI.updateLayout(getLeft(), getTop(), getWidth(), getHeight(), getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom(), getMarginLeft(), getMarginTop(), getMarginRight(), lynxBaseUICreateUI.getMarginBottom(), getBorderLeftWidth(), getBorderTopWidth(), getBorderRightWidth(), getBorderBottomWidth(), getBound());
        lynxBaseUICreateUI.onLayoutFinish(0L, null);
        lynxBaseUICreateUI.onNodeReady();
        return lynxBaseUICreateUI;
    }

    public Rect getBoundingClientRect() {
        int scrollY;
        ViewGroup bodyView = this.mContext.getUIBody().getBodyView();
        int scrollX = 0;
        if (bodyView == null) {
            return new Rect(0, 0, getWidth(), getHeight());
        }
        if (this instanceof LynxUI) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = ((LynxUI) this).mView;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof UIShadowProxy.ShadowView) {
                ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                if (viewGroup.getChildCount() > 0) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                }
            }
            Rect rect = new Rect();
            View rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRootView();
            if (bodyView.getRootView() != rootView && (rootView instanceof ViewGroup)) {
                bodyView = (ViewGroup) rootView;
            }
            try {
                bodyView.offsetDescendantRectToMyCoords(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, rect);
                rect.offset(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt));
            } catch (IllegalArgumentException unused) {
            }
            int[] offsetDescendantRectToLynxView = getOffsetDescendantRectToLynxView();
            int i = offsetDescendantRectToLynxView[0];
            if (i != Integer.MIN_VALUE) {
                rect.offset(i, offsetDescendantRectToLynxView[1]);
            }
            scrollY = rect.top;
            scrollX = rect.left;
        } else if (this instanceof LynxFlattenUI) {
            UIParent uIParent = this.mParent;
            if (uIParent != null && uIParent != this.mContext.getUIBody()) {
                LynxBaseUI parentBaseUI = this;
                scrollY = 0;
                while ((parentBaseUI instanceof LynxFlattenUI) && parentBaseUI != this.mContext.getUIBody()) {
                    scrollX += parentBaseUI.getOriginLeft();
                    scrollY += parentBaseUI.getOriginTop();
                    parentBaseUI = parentBaseUI.getParentBaseUI();
                }
                if (parentBaseUI != null) {
                    Rect boundingClientRect = parentBaseUI.getBoundingClientRect();
                    scrollX += boundingClientRect.left - parentBaseUI.getScrollX();
                    scrollY += boundingClientRect.top - parentBaseUI.getScrollY();
                }
            } else {
                scrollX = this.mLeft;
                scrollY = this.mTop;
            }
        } else {
            scrollY = 0;
        }
        return new Rect(scrollX, scrollY, getWidth() + scrollX, getHeight() + scrollY);
    }

    public Rect getRect() {
        float width = getWidth() * getScaleX();
        float height = getHeight() * getScaleY();
        float originLeft = ((getOriginLeft() + (getWidth() / 2.0f)) - (width / 2.0f)) + getTranslationX();
        float originTop = ((getOriginTop() + (getHeight() / 2.0f)) - (height / 2.0f)) + getTranslationY();
        Rect rect = new Rect((int) originLeft, (int) originTop, (int) (originLeft + width), (int) (originTop + height));
        if (rect.width() + this.mHitSlopLeft + this.mHitSlopRight >= Float.MIN_VALUE) {
            float fHeight = rect.height();
            float f = this.mHitSlopTop;
            float f2 = this.mHitSlopBottom;
            if (fHeight + f + f2 >= Float.MIN_VALUE) {
                rect.top = (int) (rect.top - f);
                rect.bottom = (int) (rect.bottom + f2);
                rect.left = (int) (rect.left - this.mHitSlopLeft);
                rect.right = (int) (rect.right + this.mHitSlopRight);
            }
        }
        return rect;
    }

    @LynxProp(defaultBoolean = false, name = "block-list-event")
    public void setBlockListEvent(boolean z) {
        this.mBlockListEvent = z;
    }

    @LynxProp(defaultBoolean = false, name = "block-native-event")
    public void setBlockNativeEvent(boolean z) {
        this.mBlockNativeEvent = z;
    }

    public void setBorderColor(Integer num) {
        setBorderColorForAllSpacingIndex(num);
    }

    public void setBound(Rect rect) {
        this.mBound = rect;
    }

    @LynxProp(defaultFloat = 1.0f, name = "position")
    public final void setCSSPosition(int i) {
        this.mCSSPosition = i;
    }

    @LynxProp(name = "dataset")
    public void setDataset(ReadableMap readableMap) {
        this.mDataset = readableMap;
    }

    public void setDrawParent(UIParent uIParent) {
        this.mDrawParent = uIParent;
    }

    @LynxProp(name = "enable-scroll-monitor")
    public void setEnableScrollMonitor(boolean z) {
        this.mEnableScrollMonitor = z;
    }

    public void setEvents(Map<String, EventsListener> map) {
        this.mEvents = map;
    }

    @LynxProp(name = "exposure-area")
    public void setExposureArea(String str) {
        this.mExposureArea = str;
    }

    @LynxProp(name = "exposure-ui-margin-bottom")
    public void setExposureUIMarginBottom(String str) {
        this.mExposureUIMarginBottom = str;
    }

    @LynxProp(name = "exposure-ui-margin-left")
    public void setExposureUIMarginLeft(String str) {
        this.mExposureUIMarginLeft = str;
    }

    @LynxProp(name = "exposure-ui-margin-right")
    public void setExposureUIMarginRight(String str) {
        this.mExposureUIMarginRight = str;
    }

    @LynxProp(name = "exposure-ui-margin-top")
    public void setExposureUIMarginTop(String str) {
        this.mExposureUIMarginTop = str;
    }

    @LynxProp(name = "idSelector")
    public void setIdSelector(String str) {
        this.mIdSelector = str;
    }

    @LynxProp(name = "image-rendering")
    public void setImageRendering(int i) {
        this.mImageRendering = i;
    }

    public void setLastTranslateZ(float f) {
        this.mLastTranslateZ = f;
    }

    @LynxProp(name = "local-cache")
    public void setLocalCache(Dynamic dynamic) {
        this.mUseLocalCache = dynamic;
    }

    public void setLynxBackground(LynxBackground lynxBackground) {
        this.mLynxBackground = lynxBackground;
    }

    @LynxProp(defaultInt = 3, name = "direction")
    public void setLynxDirection(int i) {
        this.mLynxDirection = i;
    }

    public void setLynxMask(LynxMask lynxMask) {
        this.mLynxMask = lynxMask;
    }

    @LynxProp(name = "name")
    public void setName(String str) {
        this.mName = str;
    }

    @LynxProp(defaultBoolean = false, name = "native-interaction-enabled")
    public void setNativeInteractionEnabled(boolean z) {
        this.nativeInteractionEnabled = z;
    }

    public void setNeedSortChildren(boolean z) {
        this.mNeedSortChildren = z;
    }

    public void setNextDrawUI(LynxBaseUI lynxBaseUI) {
        this.mNextDrawUI = lynxBaseUI;
    }

    public void setNodeIndex(int i) {
        this.mNodeIndex = i;
    }

    public void setOriginLeft(int i) {
        this.mOriginLeft = i;
    }

    public void setOriginTop(int i) {
        this.mOriginTop = i;
    }

    @LynxProp(name = "perspective")
    public void setPerspective(ReadableArray readableArray) {
        this.mPerspective = readableArray;
    }

    public void setPreviousDrawUI(LynxBaseUI lynxBaseUI) {
        this.mPreviousDrawUI = lynxBaseUI;
    }

    @LynxProp(name = "react-ref")
    public void setRefIdSelector(String str) {
        this.mRefId = str;
    }

    @LynxProp(name = "scroll-monitor-tag")
    public void setScrollMonitorTag(String str) {
        this.mScrollMonitorTag = str;
    }

    public void setSkewX(float f) {
        this.mSkewX = f;
    }

    public void setSkewY(float f) {
        this.mSkewY = f;
    }

    @LynxProp(name = "skip-redirection")
    public void setSkipRedirection(boolean z) {
        this.mSkipRedirection = z;
    }

    @LynxProp(name = "lynx-test-tag")
    public void setTestID(String str) {
        this.mTestTagName = str;
    }

    public void setTranslationZ(float f) {
        this.mTranslationZ = f;
    }

    @LynxProp(defaultBoolean = true, name = "user-interaction-enabled")
    public void setUserInteractionEnabled(boolean z) {
        this.userInteractionEnabled = z;
    }

    public void updateMaxHeight(float f) {
        this.mMaxHeight = f;
    }

    /* loaded from: classes32.dex */
    public class DrawableCallback implements Drawable.Callback {
        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        }

        public DrawableCallback() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            LynxBaseUI.this.invalidate();
        }
    }

    public class Sticky extends RectF {
        public float x;
        public float y;

        public Sticky() {
        }
    }

    public class TransOffset {
        public float[] left_bottom;
        public float[] left_top;
        public float[] right_bottom;
        public float[] right_top;

        public TransOffset() {
        }
    }

    public LynxBaseUI(LynxContext lynxContext) {
        this(lynxContext, null);
    }

    public void applyUIPaintStylesToTarget(LynxBaseUI lynxBaseUI) {
        CSSPropertySetter.updateUIPaintStyle(lynxBaseUI, this.mUIPaintStyles);
    }

    public int getIndex(LynxBaseUI lynxBaseUI) {
        return this.mChildren.indexOf(lynxBaseUI);
    }

    public void scrollIntoView(ReadableMap readableMap) {
        scrollIntoView(readableMap, null);
    }

    @LynxProp(name = "accessibility-actions")
    public void setAccessibilityActions(ReadableArray readableArray) {
        this.mAccessibilityActions = readableArray.asArrayList();
    }

    @LynxProp(name = "background-clip")
    public void setBackgroundClip(ReadableArray readableArray) {
        this.mLynxBackground.setLayerClip(readableArray);
    }

    @LynxProp(name = "enable-exposure-ui-margin")
    public void setEnableExposureUIMargin(boolean z) {
        this.mEnableExposureUIMargin = Boolean.valueOf(z);
    }

    @LynxProp(name = "exposure-scene")
    public void setExposureScene(String str) {
        this.mContext.removeUIFromExposedMap(this);
        this.mExposureScene = str;
    }

    @LynxProp(name = "exposure-screen-margin-bottom")
    public void setExposureScreenMarginBottom(String str) {
        this.mExposureScreenMarginBottom = UnitUtils.toPx(str);
    }

    @LynxProp(name = "exposure-screen-margin-left")
    public void setExposureScreenMarginLeft(String str) {
        this.mExposureScreenMarginLeft = UnitUtils.toPx(str);
    }

    @LynxProp(name = "exposure-screen-margin-right")
    public void setExposureScreenMarginRight(String str) {
        this.mExposureScreenMarginRight = UnitUtils.toPx(str);
    }

    @LynxProp(name = "exposure-screen-margin-top")
    public void setExposureScreenMarginTop(String str) {
        this.mExposureScreenMarginTop = UnitUtils.toPx(str);
    }

    public void setHeight(int i) {
        this.mHeight = i;
        onLayoutUpdated();
    }

    public void setLeft(int i) {
        this.mLeft = i;
        this.mOriginLeft = i;
        onLayoutUpdated();
    }

    public void setOffsetDescendantRectToLynxView(int[] iArr) {
        this.mOffsetDescendantRectToLynxView = new WeakReference<>(iArr);
    }

    public void setOverflow(int i) {
        setOverflowWithMask((short) 3, i);
    }

    public void setTop(int i) {
        this.mTop = i;
        this.mOriginTop = i;
        onLayoutUpdated();
    }

    public void setWidth(int i) {
        this.mWidth = i;
        onLayoutUpdated();
    }

    public final void updateProperties(StylesDiffMap stylesDiffMap) {
        updatePropertiesInterval(stylesDiffMap);
        afterPropsUpdated(stylesDiffMap);
    }

    public LynxBaseUI(Context context) {
        this((LynxContext) context);
    }

    public LynxBaseUI getChildAt(int i) {
        return this.mChildren.get(i);
    }

    public void removeChild(LynxBaseUI lynxBaseUI) {
        this.mChildren.remove(lynxBaseUI);
        lynxBaseUI.setParent(null);
    }

    @LynxProp(defaultBoolean = false, name = "accessibility-exclusive-focus")
    public void setAccessibilityExclusiveFocus(boolean z) {
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            lynxAccessibilityWrapper.addOrRemoveUIFromExclusiveMap(this, z);
        }
    }

    @LynxProp(name = "background-image")
    public void setBackgroundImage(ReadableArray readableArray) {
        this.mLynxBackground.setLayerImage(readableArray, this);
        invalidate();
    }

    @LynxProp(name = "background-origin")
    public void setBackgroundOrigin(ReadableArray readableArray) {
        this.mLynxBackground.setLayerOrigin(readableArray);
        invalidate();
    }

    @LynxProp(name = "background-position")
    public void setBackgroundPosition(ReadableArray readableArray) {
        this.mLynxBackground.setLayerPosition(readableArray);
        invalidate();
    }

    @LynxProp(name = "background-repeat")
    public void setBackgroundRepeat(ReadableArray readableArray) {
        this.mLynxBackground.setLayerRepeat(readableArray);
        invalidate();
    }

    @LynxProp(name = "background-size")
    public void setBackgroundSize(ReadableArray readableArray) {
        this.mLynxBackground.setLayerSize(readableArray);
        invalidate();
    }

    public void setBorderColor(String str) {
        LLog.DTHROW(new RuntimeException("setBorderColor(String) is deprecated.This has no effect."));
    }

    @LynxProp(name = "box-shadow")
    public void setBoxShadow(ReadableArray readableArray) {
        UIParent uIParent = this.mParent;
        if (uIParent instanceof UIShadowProxy) {
            ((LynxBaseUI) uIParent).setBoxShadow(readableArray);
        }
    }

    @LynxProp(name = "focusable")
    public void setFocusable(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.mFocusable = zBooleanValue;
    }

    @LynxProp(name = "mask-clip")
    public void setMaskClip(ReadableArray readableArray) {
        getOrCreateLynxMask().setLayerClip(readableArray);
        invalidate();
    }

    @LynxProp(name = "mask-image")
    public void setMaskImage(ReadableArray readableArray) {
        getOrCreateLynxMask().setLayerImage(readableArray, this);
        invalidate();
    }

    @LynxProp(name = "mask-origin")
    public void setMaskOrigin(ReadableArray readableArray) {
        getOrCreateLynxMask().setLayerOrigin(readableArray);
        invalidate();
    }

    @LynxProp(name = "mask-position")
    public void setMaskPosition(ReadableArray readableArray) {
        getOrCreateLynxMask().setLayerPosition(readableArray);
        invalidate();
    }

    @LynxProp(name = "mask-repeat")
    public void setMaskRepeat(ReadableArray readableArray) {
        getOrCreateLynxMask().setLayerRepeat(readableArray);
        invalidate();
    }

    @LynxProp(name = "mask-size")
    public void setMaskSize(ReadableArray readableArray) {
        getOrCreateLynxMask().setLayerSize(readableArray);
        invalidate();
    }

    @LynxProp(defaultInt = ViewCompat.MEASURED_STATE_MASK, name = "outline-color")
    public void setOutlineColor(int i) {
        UIParent uIParent = this.mParent;
        if (uIParent instanceof UIShadowProxy) {
            ((LynxBaseUI) uIParent).setOutlineColor(i);
        }
    }

    @LynxProp(defaultInt = -1, name = "outline-style")
    public void setOutlineStyle(int i) {
        UIParent uIParent = this.mParent;
        if (uIParent instanceof UIShadowProxy) {
            ((UIShadowProxy) uIParent).setOutlineStyle(BorderStyle.parse(i));
        }
    }

    @LynxProp(defaultInt = 0, name = "outline-width")
    public void setOutlineWidth(float f) {
        UIParent uIParent = this.mParent;
        if (uIParent instanceof UIShadowProxy) {
            ((LynxBaseUI) uIParent).setOutlineWidth(f);
        }
    }

    @LynxProp(name = "overflow")
    public void setOverflow(Integer num) {
        int iIntValue;
        if (num == null) {
            iIntValue = getInitialOverflowType();
        } else {
            iIntValue = num.intValue();
        }
        setOverflow(iIntValue);
    }

    @LynxProp(name = "overflow-x")
    public void setOverflowX(Integer num) {
        int iIntValue;
        if (num == null) {
            iIntValue = getInitialOverflowType();
        } else {
            iIntValue = num.intValue();
        }
        setOverflowWithMask((short) 1, iIntValue);
    }

    @LynxProp(name = "overflow-y")
    public void setOverflowY(Integer num) {
        int iIntValue;
        if (num == null) {
            iIntValue = getInitialOverflowType();
        } else {
            iIntValue = num.intValue();
        }
        setOverflowWithMask((short) 2, iIntValue);
    }

    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        if (stylesDiffMap != null && !stylesDiffMap.isEmpty()) {
            invalidate();
        }
        onPropsUpdated();
        onAnimationUpdated();
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            lynxAccessibilityWrapper.handleMutationStyleUpdate(this, stylesDiffMap);
        }
    }

    @LynxProp(name = "a11y-id")
    public void setA11yId(Dynamic dynamic) {
        String strAsString;
        if (dynamic != null && ReadableType.String == dynamic.getType()) {
            strAsString = dynamic.asString();
        } else {
            strAsString = "";
        }
        this.mAccessibilityId = strAsString;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    @com.lynx.tasm.behavior.LynxProp(name = "accessibility-enable-tap")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setAccessibilityEnableTap(com.lynx.react.bridge.Dynamic r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1e
            com.lynx.react.bridge.ReadableType r1 = r3.getType()
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.String
            if (r1 != r0) goto L15
            java.lang.String r0 = r3.asString()
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
        L12:
            r2.mAccessibilityEnableTap = r0
            return
        L15:
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.Boolean
            if (r1 != r0) goto L1e
            boolean r0 = r3.asBoolean()
            goto L12
        L1e:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.LynxBaseUI.setAccessibilityEnableTap(com.lynx.react.bridge.Dynamic):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    @com.lynx.tasm.behavior.LynxProp(name = "android-accessibility-keep-focused")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setAccessibilityKeepFocused(com.lynx.react.bridge.Dynamic r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1e
            com.lynx.react.bridge.ReadableType r1 = r3.getType()
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.String
            if (r1 != r0) goto L15
            java.lang.String r0 = r3.asString()
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
        L12:
            r2.mAccessibilityKeepFocused = r0
            return
        L15:
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.Boolean
            if (r1 != r0) goto L1e
            boolean r0 = r3.asBoolean()
            goto L12
        L1e:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.LynxBaseUI.setAccessibilityKeepFocused(com.lynx.react.bridge.Dynamic):void");
    }

    @LynxProp(name = "accessibility-role-description")
    public void setAccessibilityRoleDescription(Dynamic dynamic) {
        if (dynamic != null && dynamic.getType() == ReadableType.String) {
            this.mAccessibilityRoleDescription = dynamic.asString();
        }
    }

    @LynxProp(name = "accessibility-status")
    public void setAccessibilityStatus(Dynamic dynamic) {
        if (dynamic != null && dynamic.getType() == ReadableType.String) {
            this.mAccessibilityStatus = dynamic.asString();
        }
    }

    @LynxProp(name = "accessibility-traits")
    public void setAccessibilityTraits(Dynamic dynamic) {
        if (dynamic != null && dynamic.getType() == ReadableType.String) {
            this.mAccessibilityTraits = LynxAccessibilityHelper.LynxAccessibilityTraits.fromValue(dynamic.asString());
        }
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void setChildrenLynxPageUI(HashMap<String, EventTarget> map) {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.getUIBody() != null) {
            this.mContext.getUIBody().setChildrenLynxPageUI(map);
        }
    }

    @LynxProp(defaultBoolean = false, name = "android-consume-hover-event")
    public void setConsumeHoverEvent(boolean z) {
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null && lynxAccessibilityWrapper.enableHelper()) {
            this.mConsumeHoverEvent = z;
        }
    }

    @LynxProp(name = "bitmap-gradient")
    public void setEnableBitmapGradient(boolean z) {
        this.mEnableBitmapGradient = z;
        this.mLynxBackground.setEnableBitmapGradient(z);
        LynxMask lynxMask = this.mLynxMask;
        if (lynxMask != null) {
            lynxMask.setEnableBitmapGradient(z);
        }
        invalidate();
    }

    @LynxProp(name = "enable-touch-pseudo-propagation")
    public void setEnableTouchPseudoPropagation(Dynamic dynamic) {
        if (dynamic == null) {
            this.mEnableTouchPseudoPropagation = true;
            return;
        }
        try {
            this.mEnableTouchPseudoPropagation = dynamic.asBoolean();
        } catch (Throwable th) {
            LLog.i("LynxBaseUI", th.toString());
            this.mEnableTouchPseudoPropagation = true;
        }
    }

    @LynxProp(defaultFloat = 1.0E21f, name = "font-size")
    public void setFontSize(float f) {
        if (f != 1.0E21f) {
            this.mFontSize = f;
            this.mLynxBackground.setFontSize(f);
            LynxMask lynxMask = this.mLynxMask;
            if (lynxMask != null) {
                lynxMask.setFontSize(this.mFontSize);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void setParentLynxPageUI(EventTarget eventTarget) {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.getUIBody() != null) {
            this.mContext.getUIBody().setParentLynxPageUI(eventTarget);
        }
    }

    @LynxProp(name = "transform-origin")
    public void setTransformOrigin(ReadableArray readableArray) {
        this.hasTransformChanged = true;
        TransformOrigin transformOrigin = TransformOrigin.TRANSFORM_ORIGIN_DEFAULT;
        this.mTransformOrigin = transformOrigin;
        if (readableArray == null) {
            return;
        }
        TransformOrigin transformOriginMakeTransformOrigin = TransformOrigin.MakeTransformOrigin(readableArray);
        this.mTransformOrigin = transformOriginMakeTransformOrigin;
        if (transformOriginMakeTransformOrigin == null) {
            LLog.e("LynxBaseUI", "transform params error.");
            this.mTransformOrigin = transformOrigin;
        }
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void startEventBubble(long j) {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.getEventEmitter() != null) {
            this.mContext.getEventEmitter().startEventBubble(j);
        }
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void startEventCapture(long j) {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.getEventEmitter() != null) {
            this.mContext.getEventEmitter().startEventCapture(j);
        }
    }

    public void updatePropertiesInterval(StylesDiffMap stylesDiffMap) {
        if (stylesDiffMap != null && !stylesDiffMap.isEmpty()) {
            this.mProps.merge(stylesDiffMap.mBackingMap);
            PropsUpdater.updateProps(this, stylesDiffMap);
        }
    }

    private void setBorderColorForAllSpacingIndex(Integer num) {
        float fIntValue;
        float fIntValue2 = 1.0E21f;
        if (num == null) {
            fIntValue = 1.0E21f;
        } else {
            fIntValue = num.intValue() & ViewCompat.MEASURED_SIZE_MASK;
            fIntValue2 = num.intValue() >>> 24;
        }
        int i = 1;
        do {
            this.mLynxBackground.setBorderColor(SPACING_TYPES[i], fIntValue, fIntValue2);
            i++;
        } while (i <= 4);
    }

    private float toPix(String str) {
        return UnitUtils.toPxWithDisplayMetrics(str, this.mContext.getUIBody().getFontSize(), getFontSize(), r1.getWidth(), r1.getHeight(), 1.0E21f, this.mContext.getScreenMetrics());
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean consumeSlideEvent(float f) {
        ArrayList<ArrayList<Float>> arrayList = this.mConsumeSlideEventAngles;
        if (arrayList == null) {
            return false;
        }
        Iterator<ArrayList<Float>> it = arrayList.iterator();
        while (it.hasNext()) {
            ArrayList<Float> next = it.next();
            if (f >= next.get(0).floatValue() && f <= next.get(1).floatValue()) {
                return true;
            }
        }
        return false;
    }

    public void copyPropFromOldUiInUpdateFlatten(LynxBaseUI lynxBaseUI) {
        this.mIsFirstAnimatedReady = lynxBaseUI.mIsFirstAnimatedReady;
        this.mLastSize.set(lynxBaseUI.getLastSize().x, lynxBaseUI.getLastSize().y);
        this.mLatestSize.set(lynxBaseUI.getLatestSize().x, lynxBaseUI.getLatestSize().y);
        this.mFlattenChildrenCount = lynxBaseUI.mFlattenChildrenCount;
        setEvents(lynxBaseUI.getEvents());
    }

    public void notifyScrollStateChanged(int i) {
        ScrollStateChangeListener[] scrollStateChangeListenerArr;
        if (this.mStateChangeListeners == null) {
            return;
        }
        synchronized (this) {
            scrollStateChangeListenerArr = (ScrollStateChangeListener[]) this.mStateChangeListeners.toArray(new ScrollStateChangeListener[this.mStateChangeListeners.size()]);
        }
        for (ScrollStateChangeListener scrollStateChangeListener : scrollStateChangeListenerArr) {
            scrollStateChangeListener.onScrollStateChanged(i);
        }
    }

    public void registerScrollStateListener(ScrollStateChangeListener scrollStateChangeListener) {
        if (scrollStateChangeListener == null) {
            return;
        }
        synchronized (this) {
            if (this.mStateChangeListeners == null) {
                this.mStateChangeListeners = new HashSet();
            }
            this.mStateChangeListeners.add(scrollStateChangeListener);
            if (this.mStateChangeListeners.size() != 1) {
                return;
            }
            initScrollStateChangeListener();
            UIParent parent = getParent();
            if (parent instanceof LynxBaseUI) {
                ((LynxBaseUI) parent).registerScrollStateListener(this.mScrollStateChangeListener);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @LynxProp(name = "accessibility-element")
    public void setAccessibilityElement(Dynamic dynamic) {
        ?? AsBoolean = 1;
        AsBoolean = 1;
        AsBoolean = 1;
        if (dynamic != null) {
            ReadableType type = dynamic.getType();
            if (type == ReadableType.String) {
                AsBoolean = Boolean.parseBoolean(dynamic.asString());
            } else if (type != ReadableType.Int && type != ReadableType.Number && type != ReadableType.Long) {
                if (type == ReadableType.Boolean) {
                    AsBoolean = dynamic.asBoolean();
                }
            } else if (dynamic.asInt() == 0) {
                AsBoolean = 0;
            }
        }
        this.mAccessibilityElementStatus = AsBoolean;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @com.lynx.tasm.behavior.LynxProp(name = "accessibility-label")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setAccessibilityLabel(com.lynx.react.bridge.Dynamic r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L33
            com.lynx.react.bridge.ReadableType r1 = r3.getType()
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.String
            if (r1 != r0) goto L11
            java.lang.String r0 = r3.asString()
        Le:
            r2.mAccessibilityLabel = r0
            return
        L11:
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.Int
            if (r1 == r0) goto L2a
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.Number
            if (r1 == r0) goto L2a
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.Long
            if (r1 == r0) goto L2a
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.Boolean
            if (r1 != r0) goto L33
            boolean r0 = r3.asBoolean()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto Le
        L2a:
            int r0 = r3.asInt()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto Le
        L33:
            java.lang.String r0 = ""
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.LynxBaseUI.setAccessibilityLabel(com.lynx.react.bridge.Dynamic):void");
    }

    @LynxProp(defaultInt = 0, name = "background-color")
    public void setBackgroundColor(int i) {
        this.mBackgroundColor = i;
        if (getKeyframeManager() != null) {
            getKeyframeManager().notifyPropertyUpdated("BackgroundColor", Integer.valueOf(i));
        }
        if (getTransitionAnimator() != null && getTransitionAnimator().containTransition(64)) {
            getTransitionAnimator().applyPropertyTransition(this, 64, Integer.valueOf(i));
        } else {
            this.mLynxBackground.setBackgroundColor(i);
            invalidate();
        }
    }

    @LynxProp(name = "clip-radius")
    public void setClipToRadius(Dynamic dynamic) {
        boolean z;
        if (dynamic == null) {
            return;
        }
        ReadableType type = dynamic.getType();
        if (type == ReadableType.Boolean) {
            this.mClipToRadius = dynamic.asBoolean();
            return;
        }
        if (type != ReadableType.String) {
            return;
        }
        String strAsString = dynamic.asString();
        if (!strAsString.equalsIgnoreCase("true") && !strAsString.equalsIgnoreCase("yes")) {
            z = false;
        } else {
            z = true;
        }
        this.mClipToRadius = z;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void setEventID(long j) {
        LynxBaseUI lynxBaseUI;
        if (getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this)))) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getEventEmitter() != null) {
            lynxBaseUI.getLynxContext().getEventEmitter().setEventID(j);
        }
    }

    @LynxProp(name = "event-through")
    public void setEventThrough(Dynamic dynamic) {
        EventTarget.EnableStatus enableStatus;
        if (dynamic == null) {
            this.mEventThrough = EventTarget.EnableStatus.Undefined;
            return;
        }
        try {
            if (dynamic.asBoolean()) {
                enableStatus = EventTarget.EnableStatus.Enable;
            } else {
                enableStatus = EventTarget.EnableStatus.Disable;
            }
            this.mEventThrough = enableStatus;
        } catch (Throwable th) {
            LLog.i("LynxBaseUI", th.toString());
            this.mEventThrough = EventTarget.EnableStatus.Undefined;
        }
    }

    @LynxProp(name = "exposure-id")
    public void setExposureID(Dynamic dynamic) {
        this.mContext.removeUIFromExposedMap(this);
        String strAsString = dynamic.asString();
        if (strAsString != null && !strAsString.isEmpty()) {
            this.mExposureID = strAsString;
            return;
        }
        this.mExposureID = null;
        LLog.e("LynxBaseUI", "setExposureID(Dynamic exposureID) failed, since it is not number/string, or it is empty string");
        LLog.DTHROW(new RuntimeException("setExposureID(Dynamic exposureID) failed, since it is not number/string, or it is empty string"));
    }

    @LynxProp(name = "ignore-focus")
    public void setIgnoreFocus(Dynamic dynamic) {
        EventTarget.EnableStatus enableStatus;
        if (dynamic == null) {
            this.mIgnoreFocus = EventTarget.EnableStatus.Undefined;
            return;
        }
        try {
            if (dynamic.asBoolean()) {
                enableStatus = EventTarget.EnableStatus.Enable;
            } else {
                enableStatus = EventTarget.EnableStatus.Disable;
            }
            this.mIgnoreFocus = enableStatus;
        } catch (Throwable th) {
            LLog.i("LynxBaseUI", th.toString());
            this.mIgnoreFocus = EventTarget.EnableStatus.Undefined;
        }
    }

    @LynxProp(name = "intersection-observers")
    public void setIntersectionObservers(ReadableArray readableArray) {
        this.mContext.getIntersectionObserverManager().removeAttachedIntersectionObserver(this);
        if (readableArray != null && this.mEvents.containsKey("intersection")) {
            for (int i = 0; i < readableArray.size(); i++) {
                ReadableMap map = readableArray.getMap(i);
                if (map != null) {
                    this.mContext.getIntersectionObserverManager().addIntersectionObserver(new LynxIntersectionObserver(this.mContext.getIntersectionObserverManager(), map, this));
                }
            }
        }
    }

    public void setTransform(ReadableArray readableArray) {
        this.hasTransformChanged = true;
        List<TransformRaw> transformRaw = TransformRaw.toTransformRaw(readableArray);
        this.mTransformRaw = transformRaw;
        setTranslationZ(TransformRaw.hasZValue(transformRaw));
        if (getParent() instanceof UIShadowProxy) {
            ((UIShadowProxy) getParent()).updateTransform();
        }
    }

    public void unRegisterScrollStateListener(ScrollStateChangeListener scrollStateChangeListener) {
        boolean zIsEmpty;
        if (scrollStateChangeListener != null && this.mStateChangeListeners != null) {
            synchronized (this) {
                this.mStateChangeListeners.remove(scrollStateChangeListener);
                zIsEmpty = this.mStateChangeListeners.isEmpty();
            }
            if (zIsEmpty) {
                UIParent parent = getParent();
                if (parent instanceof LynxBaseUI) {
                    ((LynxBaseUI) parent).unRegisterScrollStateListener(this.mScrollStateChangeListener);
                }
            }
        }
    }

    public void updateSticky(float[] fArr) {
        if (fArr != null && fArr.length >= 4) {
            Sticky sticky = new Sticky();
            this.mSticky = sticky;
            ((RectF) sticky).left = fArr[0];
            ((RectF) sticky).top = fArr[1];
            ((RectF) sticky).right = fArr[2];
            ((RectF) sticky).bottom = fArr[3];
            sticky.y = 0.0f;
            sticky.x = 0.0f;
            Cloneable parentBaseUI = getParentBaseUI();
            if (parentBaseUI instanceof IScrollSticky) {
                ((IScrollSticky) parentBaseUI).setEnableSticky();
                return;
            }
            return;
        }
        this.mSticky = null;
    }

    public float[] getLocationOnScreen(float[] fArr) {
        View view;
        int[] iArr = new int[2];
        if (isFlatten()) {
            fArr[0] = fArr[0] + getLeft();
            fArr[1] = fArr[1] + getTop();
        }
        if (isFlatten()) {
            UIParent uIParent = this.mDrawParent;
            if (uIParent == null) {
                LLog.e("LynxBaseUI", "mDrawParent of flattenUI is null, which causes the value getLocationOnScreen returns is not the correct coordinates relative to the screen!");
                return fArr;
            }
            view = ((LynxUI) uIParent).getView();
            fArr[0] = fArr[0] - view.getScrollX();
            fArr[1] = fArr[1] - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
        } else {
            view = ((LynxUI) this).getView();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view.getRootView(), iArr);
        transformFromViewToRootView(view, fArr);
        fArr[0] = fArr[0] + iArr[0];
        fArr[1] = fArr[1] + iArr[1];
        return fArr;
    }

    @LynxProp(name = "accessibility-elements")
    public void setAccessibilityElements(Dynamic dynamic) {
        if (dynamic != null && dynamic.getType() == ReadableType.String) {
            String[] strArrSplit = dynamic.asString().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length > 0) {
                if (this.mAccessibilityElements == null) {
                    this.mAccessibilityElements = new ArrayList<>();
                }
                this.mAccessibilityElements.clear();
                for (String str : strArrSplit) {
                    this.mAccessibilityElements.add(str);
                }
                LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
                if (lynxAccessibilityWrapper != null) {
                    lynxAccessibilityWrapper.addAccessibilityElementsUI(this);
                }
            }
        }
    }

    @LynxProp(name = "accessibility-elements-a11y")
    public void setAccessibilityElementsA11y(Dynamic dynamic) {
        if (dynamic != null && dynamic.getType() == ReadableType.String) {
            String[] strArrSplit = dynamic.asString().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length > 0) {
                if (this.mAccessibilityElementsA11y == null) {
                    this.mAccessibilityElementsA11y = new ArrayList<>();
                }
                this.mAccessibilityElementsA11y.clear();
                for (String str : strArrSplit) {
                    this.mAccessibilityElementsA11y.add(str);
                }
                LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mContext.getLynxAccessibilityWrapper();
                if (lynxAccessibilityWrapper != null) {
                    lynxAccessibilityWrapper.addAccessibilityElementsA11yUI(this);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGestureDetectors(Map<Integer, GestureDetector> map) {
        GestureArenaManager gestureArenaManager;
        Map<Integer, BaseGestureHandler> map2;
        this.mGestureDetectors = map;
        if (map == null || map.isEmpty() || (gestureArenaManager = getGestureArenaManager()) == null) {
            return;
        }
        if (gestureArenaManager.isMemberExist(getGestureArenaMemberId()) && (map2 = this.mGestureHandlers) != null) {
            map2.clear();
            this.mGestureHandlers = null;
        }
        if (this.mGestureHandlers == null && getSign() > 0 && (this instanceof GestureArenaMember)) {
            Map<Integer, BaseGestureHandler> mapConvertToGestureHandler = BaseGestureHandler.convertToGestureHandler(getSign(), getLynxContext(), (GestureArenaMember) this, getGestureDetectorMap());
            this.mGestureHandlers = mapConvertToGestureHandler;
            if (mapConvertToGestureHandler != null) {
                this.mIncludeNativeGesture = false;
                Iterator<Integer> it = mapConvertToGestureHandler.keySet().iterator();
                while (it.hasNext()) {
                    if (it.next().intValue() == 7) {
                        this.mIncludeNativeGesture = true;
                        return;
                    }
                }
            }
        }
    }

    public void setParent(UIParent uIParent) {
        ScrollStateChangeListener[] scrollStateChangeListenerArr;
        ScrollStateChangeListener[] scrollStateChangeListenerArr2;
        if (this.mStateChangeListeners == null) {
            this.mParent = uIParent;
            return;
        }
        int i = 0;
        if (uIParent instanceof LynxBaseUI) {
            synchronized (this) {
                scrollStateChangeListenerArr2 = (ScrollStateChangeListener[]) this.mStateChangeListeners.toArray(new ScrollStateChangeListener[this.mStateChangeListeners.size()]);
            }
            int length = scrollStateChangeListenerArr2.length;
            while (i < length) {
                ((LynxBaseUI) uIParent).registerScrollStateListener(scrollStateChangeListenerArr2[i]);
                i++;
            }
        } else if (this.mParent instanceof LynxBaseUI) {
            synchronized (this) {
                scrollStateChangeListenerArr = (ScrollStateChangeListener[]) this.mStateChangeListeners.toArray(new ScrollStateChangeListener[this.mStateChangeListeners.size()]);
            }
            int length2 = scrollStateChangeListenerArr.length;
            while (i < length2) {
                ((LynxBaseUI) this.mParent).unRegisterScrollStateListener(scrollStateChangeListenerArr[i]);
                i++;
            }
        }
        this.mParent = uIParent;
    }

    public void updateLayoutInfo(LynxBaseUI lynxBaseUI) {
        updateLayoutInfo(lynxBaseUI.getLeft(), lynxBaseUI.getTop(), lynxBaseUI.getWidth(), lynxBaseUI.getHeight(), lynxBaseUI.getPaddingLeft(), lynxBaseUI.getPaddingTop(), lynxBaseUI.getPaddingRight(), lynxBaseUI.getPaddingBottom(), lynxBaseUI.getMarginLeft(), lynxBaseUI.getMarginTop(), lynxBaseUI.getMarginRight(), lynxBaseUI.getMarginBottom(), lynxBaseUI.getBorderLeftWidth(), lynxBaseUI.getBorderTopWidth(), lynxBaseUI.getBorderRightWidth(), lynxBaseUI.getBorderBottomWidth(), lynxBaseUI.getBound());
        this.mOriginLeft = lynxBaseUI.getOriginLeft();
        this.mOriginTop = lynxBaseUI.getOriginTop();
    }

    private JavaOnlyMap getPositionInfo(boolean z) {
        RectF rectF;
        new RectF();
        if (z) {
            rectF = LynxUIHelper.convertRectFromUIToRootUI(this, new RectF(0.0f, 0.0f, getWidth(), getHeight()));
        } else {
            rectF = new RectF(getBoundingClientRect());
        }
        float f = getLynxContext().getScreenMetrics().density;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("id", getIdSelector());
        javaOnlyMap.putMap("dataset", (WritableMap) getDataset());
        javaOnlyMap.putDouble("left", rectF.left / f);
        javaOnlyMap.putDouble("top", rectF.top / f);
        javaOnlyMap.putDouble("right", rectF.right / f);
        javaOnlyMap.putDouble("bottom", rectF.bottom / f);
        javaOnlyMap.putDouble("width", rectF.width() / f);
        javaOnlyMap.putDouble("height", rectF.height() / f);
        return javaOnlyMap;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean blockNativeEvent(MotionEvent motionEvent) {
        if (this.mBlockNativeEvent) {
            return true;
        }
        if (this.mBlockNativeEventAreas == null) {
            return false;
        }
        LynxTouchEvent.Point pointConvert = new LynxTouchEvent.Point(motionEvent.getX(), motionEvent.getY()).convert(getLynxContext().getUIBody().getBoundingClientRect(), getBoundingClientRect());
        boolean z = false;
        for (int i = 0; i < this.mBlockNativeEventAreas.size(); i++) {
            ArrayList<SizeValue> arrayList = this.mBlockNativeEventAreas.get(i);
            if (arrayList != null && arrayList.size() == 4) {
                float fConvertToDevicePx = arrayList.get(0).convertToDevicePx(r3.right - r3.left);
                float fConvertToDevicePx2 = arrayList.get(1).convertToDevicePx(r3.bottom - r3.top);
                float fConvertToDevicePx3 = arrayList.get(2).convertToDevicePx(r3.right - r3.left) + fConvertToDevicePx;
                float fConvertToDevicePx4 = arrayList.get(3).convertToDevicePx(r3.bottom - r3.top) + fConvertToDevicePx2;
                if (pointConvert.getX() >= fConvertToDevicePx && pointConvert.getX() < fConvertToDevicePx3 && pointConvert.getY() >= fConvertToDevicePx2 && pointConvert.getY() < fConvertToDevicePx4) {
                    LLog.i("LynxBaseUI", "blocked this point!");
                    return true;
                }
                z = false;
            }
        }
        return z;
    }

    @LynxProp(name = "block-native-event-areas")
    public void setBlockNativeEventAreas(Dynamic dynamic) {
        this.mBlockNativeEventAreas = null;
        if (dynamic != null && dynamic.getType() == ReadableType.Array && dynamic.asArray() != null) {
            ReadableArray readableArrayAsArray = dynamic.asArray();
            ArrayList<ArrayList<SizeValue>> arrayList = new ArrayList<>();
            for (int i = 0; i < readableArrayAsArray.size(); i++) {
                ReadableArray array = readableArrayAsArray.getArray(i);
                if (array != null && array.size() == 4) {
                    SizeValue sizeValueFromCSSString = SizeValue.fromCSSString(array.getString(0));
                    SizeValue sizeValueFromCSSString2 = SizeValue.fromCSSString(array.getString(1));
                    SizeValue sizeValueFromCSSString3 = SizeValue.fromCSSString(array.getString(2));
                    SizeValue sizeValueFromCSSString4 = SizeValue.fromCSSString(array.getString(3));
                    if (sizeValueFromCSSString != null && sizeValueFromCSSString2 != null && sizeValueFromCSSString3 != null && sizeValueFromCSSString4 != null) {
                        ArrayList<SizeValue> arrayList2 = new ArrayList<>();
                        arrayList2.add(sizeValueFromCSSString);
                        arrayList2.add(sizeValueFromCSSString2);
                        arrayList2.add(sizeValueFromCSSString3);
                        arrayList2.add(sizeValueFromCSSString4);
                        arrayList.add(arrayList2);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setBlockNativeEventAreas ");
                        sb.append(i);
                        sb.append("th type error");
                        LLog.w("LynxBaseUI", StringBuilderCache.release(sb));
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setBlockNativeEventAreas ");
                    sb2.append(i);
                    sb2.append("th type error, size != 4");
                    LLog.w("LynxBaseUI", StringBuilderCache.release(sb2));
                }
            }
            if (arrayList.size() > 0) {
                this.mBlockNativeEventAreas = arrayList;
                return;
            } else {
                LLog.w("LynxBaseUI", "setBlockNativeEventAreas empty areas");
                return;
            }
        }
        LLog.w("LynxBaseUI", "setBlockNativeEventAreas input type error");
    }

    @LynxProp(name = "consume-slide-event")
    public void setConsumeSlideEvent(ReadableArray readableArray) {
        if (readableArray == null) {
            this.mConsumeSlideEventAngles = null;
            return;
        }
        try {
            ArrayList<Object> arrayList = readableArray.toArrayList();
            this.mConsumeSlideEventAngles = new ArrayList<>();
            Iterator<Object> it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof ArrayList) && ((ArrayList) next).size() == 2 && (((ArrayList) next).get(0) instanceof Number) && (((ArrayList) next).get(1) instanceof Number)) {
                    ArrayList<Float> arrayList2 = new ArrayList<>();
                    arrayList2.add(Float.valueOf(((Number) ((ArrayList) next).get(0)).floatValue()));
                    arrayList2.add(Float.valueOf(((Number) ((ArrayList) next).get(1)).floatValue()));
                    this.mConsumeSlideEventAngles.add(arrayList2);
                }
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setConsumeSlideEvent failed since ");
            sb.append(th.getMessage());
            LLog.e("LynxBaseUI", StringBuilderCache.release(sb));
        }
    }

    @LynxProp(name = "hit-slop")
    public void setHitSlop(Dynamic dynamic) {
        if (dynamic != null) {
            ReadableType type = dynamic.getType();
            ReadableType readableType = ReadableType.Map;
            if (type != readableType && dynamic.getType() != ReadableType.String) {
                return;
            }
            if (dynamic.getType() == readableType && dynamic.asMap().size() > 0) {
                ReadableMap readableMapAsMap = dynamic.asMap();
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMapAsMap.keySetIterator();
                List listAsList = Arrays.asList("top", "bottom", "left", "right");
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    if (listAsList.contains(strNextKey)) {
                        float px = UnitUtils.toPx(readableMapAsMap.getString(strNextKey));
                        int iIndexOf = listAsList.indexOf(strNextKey);
                        if (iIndexOf != 0) {
                            if (iIndexOf != 1) {
                                if (iIndexOf != 2) {
                                    if (iIndexOf == 3) {
                                        float f = this.mHitSlopRight;
                                        if (f == px) {
                                            px = f;
                                        }
                                        this.mHitSlopRight = px;
                                    }
                                } else {
                                    float f2 = this.mHitSlopLeft;
                                    if (f2 == px) {
                                        px = f2;
                                    }
                                    this.mHitSlopLeft = px;
                                }
                            } else {
                                float f3 = this.mHitSlopBottom;
                                if (f3 == px) {
                                    px = f3;
                                }
                                this.mHitSlopBottom = px;
                            }
                        } else {
                            float f4 = this.mHitSlopTop;
                            if (f4 == px) {
                                px = f4;
                            }
                            this.mHitSlopTop = px;
                        }
                    }
                }
                return;
            }
            float px2 = UnitUtils.toPx(dynamic.asString());
            if (this.mHitSlopTop == px2 && this.mHitSlopBottom == px2 && this.mHitSlopLeft == px2 && this.mHitSlopRight == px2) {
                return;
            }
            this.mHitSlopRight = px2;
            this.mHitSlopLeft = px2;
            this.mHitSlopBottom = px2;
            this.mHitSlopTop = px2;
        }
    }

    @LynxProp(name = "image-config")
    public void setImageConfig(String str) {
        if (str != null && !str.equalsIgnoreCase("")) {
            if (str.equalsIgnoreCase("ALPHA_8")) {
                this.mBitmapConfig = Bitmap.Config.ALPHA_8;
            } else if (str.equalsIgnoreCase("RGB_565")) {
                if (!isImageConfigBadCase()) {
                    this.mBitmapConfig = Bitmap.Config.RGB_565;
                } else {
                    LLog.w("LynxBaseUI setImageConfig warn: ", "RGB_565 can't be set on Meizu15");
                    this.mBitmapConfig = null;
                }
            } else if (str.equalsIgnoreCase("ARGB_8888")) {
                this.mBitmapConfig = Bitmap.Config.ARGB_8888;
            } else if (str.equalsIgnoreCase("RGBA_F16")) {
                if (Build.VERSION.SDK_INT >= 26) {
                    this.mBitmapConfig = Bitmap.Config.RGBA_F16;
                } else {
                    LLog.w("LynxBaseUI setImageConfig warn: ", "RGBA_F16 requires build version >= VERSION_CODES.O");
                    this.mBitmapConfig = null;
                }
            } else if (str.equalsIgnoreCase("HARDWARE")) {
                if (Build.VERSION.SDK_INT >= 26) {
                    this.mBitmapConfig = Bitmap.Config.HARDWARE;
                } else {
                    this.mBitmapConfig = null;
                    LLog.w("LynxBaseUI setImageConfig warn: ", "HARDWARE requires build version >= VERSION_CODES.O");
                }
            } else {
                this.mBitmapConfig = null;
            }
            LynxBackground lynxBackground = this.mLynxBackground;
            if (lynxBackground != null) {
                lynxBackground.setBitmapConfig(this.mBitmapConfig);
            }
            LynxMask lynxMask = this.mLynxMask;
            if (lynxMask != null) {
                lynxMask.setBitmapConfig(this.mBitmapConfig);
                return;
            }
            return;
        }
        this.mBitmapConfig = null;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onPseudoStatusChanged(int i, int i2) {
        this.mPseudoStatus = i2;
    }

    public boolean childrenContainPoint(float f, float f2) {
        return childrenContainPoint(f, f2, false);
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean containsPoint(float f, float f2) {
        return containsPoint(f, f2, false);
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2) {
        return hitTest(f, f2, false);
    }

    public void setSign(int i, String str) {
        this.mSign = i;
        this.mTagName = str;
    }

    public final void updateLayoutSize(int i, int i2) {
        Point point = this.mLatestSize;
        point.x = i;
        point.y = i2;
    }

    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        this.mChildren.add(i, lynxBaseUI);
        lynxBaseUI.setParent(this);
    }

    public void setBorderRadius(int i, String str) {
        LLog.DTHROW(new RuntimeException("setBorderWidth(int, String) is deprecated.This has no effect."));
    }

    @LynxPropGroup(defaultInt = -1, names = {"border-style", "border-left-style", "border-right-style", "border-top-style", "border-bottom-style"})
    public void setBorderStyle(int i, int i2) {
        this.mLynxBackground.setBorderStyle(SPACING_TYPES[i], i2);
    }

    public void setBorderWidth(int i, String str) {
        LLog.DTHROW(new RuntimeException("setBorderWidth(int, String) is deprecated.This has no effect."));
    }

    public void setOverflowWithMask(short s, int i) {
        int i2;
        int i3 = this.mOverflow;
        if (i == 0) {
            i2 = s | i3;
        } else {
            i2 = (~s) & i3;
        }
        this.mOverflow = i2;
        requestLayout();
    }

    public void setPosition(int i, int i2) {
        this.mLeft = i;
        this.mTop = i2;
        this.mOriginTop = i2;
        this.mOriginLeft = i;
    }

    @Override // com.lynx.tasm.gesture.LynxNewGestureDelegate
    public void consumeGesture(int i, ReadableMap readableMap) {
        if (isEnableNewGesture() && readableMap != null) {
            boolean z = readableMap.getBoolean("inner", true);
            boolean z2 = readableMap.getBoolean("consume", true);
            if (z) {
                consumeGesture(z2);
            } else {
                interceptGesture(z2);
            }
        }
    }

    @LynxUIMethod
    public void fetchAccessibilityTargets(ReadableMap readableMap, Callback callback) {
        if (this.mContext.getLynxAccessibilityWrapper() != null) {
            this.mContext.getLynxAccessibilityWrapper().fetchAccessibilityTargets(this, callback);
        }
    }

    @LynxUIMethod
    public void innerText(ReadableMap readableMap, Callback callback) {
        if (this.mContext.getLynxAccessibilityWrapper() != null) {
            this.mContext.getLynxAccessibilityWrapper().innerText(this, callback);
        }
    }

    public void onListCellAppear(String str, LynxBaseUI lynxBaseUI) {
        if (this.mBlockListEvent) {
            return;
        }
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().onListCellAppear(str, lynxBaseUI);
        }
    }

    public void onListCellPrepareForReuse(String str, LynxBaseUI lynxBaseUI) {
        if (this.mBlockListEvent) {
            return;
        }
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().onListCellPrepareForReuse(str, lynxBaseUI);
        }
    }

    @LynxUIMethod
    public void requestAccessibilityFocus(ReadableMap readableMap, Callback callback) {
        if (this.mContext.getLynxAccessibilityWrapper() != null) {
            this.mContext.getLynxAccessibilityWrapper().requestAccessibilityFocus(this, callback);
        }
    }

    @LynxPropGroup(customType = "Color", names = {"border-left-color", "border-right-color", "border-top-color", "border-bottom-color"})
    public void setBorderColor(int i, Integer num) {
        this.mLynxBackground.setBorderColorForSpacingIndex(SPACING_TYPES[i + 1], num);
    }

    @LynxPropGroup(names = {"border-radius", "border-top-left-radius", "border-top-right-radius", "border-bottom-right-radius", "border-bottom-left-radius"})
    public void setBorderRadius(int i, ReadableArray readableArray) {
        this.mHasRadius = false;
        if (this.mLynxBackground.setBorderRadius(i, readableArray)) {
            this.mHasRadius = true;
        }
        onBorderRadiusUpdated(i);
    }

    @LynxPropGroup(names = {"border-width", "border-left-width", "border-right-width", "border-top-width", "border-bottom-width"})
    public void setBorderWidth(int i, int i2) {
        this.mBorderSpacingIndex = i;
        this.mBorderWidth = i2;
        LynxBackground lynxBackground = this.mLynxBackground;
        int[] iArr = SPACING_TYPES;
        float f = i2;
        lynxBackground.setBorderWidth(iArr[i], f);
        LynxMask lynxMask = this.mLynxMask;
        if (lynxMask != null) {
            lynxMask.setBorderWidth(iArr[i], f);
        }
    }

    @Override // com.lynx.tasm.gesture.LynxNewGestureDelegate
    public void setGestureDetectorState(int i, int i2) {
        GestureArenaManager gestureArenaManager;
        if (!isEnableNewGesture() || (gestureArenaManager = getGestureArenaManager()) == null) {
            return;
        }
        gestureArenaManager.setGestureDetectorState(getGestureArenaMemberId(), i, i2);
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void startEventFire(boolean z, long j) {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.getEventEmitter() != null) {
            this.mContext.getEventEmitter().startEventFire(z, j);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
    @LynxUIMethod
    public void boundingClientRect(final ReadableMap readableMap, final Callback callback) {
        LynxUIOwner lynxUIOwner = this.mContext.getLynxUIOwner();
        if (lynxUIOwner == null) {
            boundingClientRectInner(readableMap, callback);
            return;
        }
        UIBody rootUI = lynxUIOwner.getRootUI();
        if (rootUI == null) {
            boundingClientRectInner(readableMap, callback);
            return;
        }
        ?? view = rootUI.getView();
        if (view == 0) {
            boundingClientRectInner(readableMap, callback);
        } else if (!view.isLayoutRequested()) {
            boundingClientRectInner(readableMap, callback);
        } else {
            this.mContext.getLynxUIOwner().registerBoundingClientRectUI(this);
            this.mBoundingClientRectCallbacks.add(new Runnable() { // from class: com.lynx.tasm.behavior.ui.LynxBaseUI.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxBaseUI.this.boundingClientRectInner(readableMap, callback);
                }
            });
        }
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onEventBubble(boolean z, long j) {
        if (z) {
            if (getRootLynxPageUI() != null) {
                getRootLynxPageUI().startEventFire(false, j);
            }
        } else if (getParentLynxPageUI() != null) {
            getParentLynxPageUI().startEventBubble(j);
        } else {
            startEventFire(false, j);
        }
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onEventFire(boolean z, long j) {
        LynxBaseUI lynxBaseUI;
        if (getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this)))) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getEventEmitter() != null) {
            lynxBaseUI.getLynxContext().getEventEmitter().startEventFire(z, j);
        }
    }

    public void boundingClientRectInner(ReadableMap readableMap, Callback callback) {
        RectF relativePositionInfo = LynxUIHelper.getRelativePositionInfo(this, readableMap);
        float f = getLynxContext().getScreenMetrics().density;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("id", getIdSelector());
        javaOnlyMap.putMap("dataset", (WritableMap) getDataset());
        javaOnlyMap.putDouble("left", relativePositionInfo.left / f);
        javaOnlyMap.putDouble("top", relativePositionInfo.top / f);
        javaOnlyMap.putDouble("right", relativePositionInfo.right / f);
        javaOnlyMap.putDouble("bottom", relativePositionInfo.bottom / f);
        javaOnlyMap.putDouble("width", relativePositionInfo.width() / f);
        javaOnlyMap.putDouble("height", relativePositionInfo.height() / f);
        callback.invoke(0, javaOnlyMap);
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onEventCapture(boolean z, long j) {
        LynxBaseUI lynxBaseUI;
        if (z) {
            if (getRootLynxPageUI() != null) {
                getRootLynxPageUI().startEventFire(false, j);
            }
        } else {
            if (getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this)))) != null) {
                if (lynxBaseUI.getLynxContext() == null || lynxBaseUI.getLynxContext().getEventEmitter() == null) {
                    return;
                }
                lynxBaseUI.getLynxContext().getEventEmitter().startEventCapture(j);
                return;
            }
            startEventBubble(j);
        }
    }

    public void transformFromViewToRootView(View view, float[] fArr) {
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view).isIdentity()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view).mapPoints(fArr);
        }
        View rootView = view.getRootView();
        while (view != rootView) {
            View view2 = (View) view.getParent();
            if (view2 == null) {
                LLog.e("LynxBaseUI", "transformFromViewToRootView failed, parent is null.");
                return;
            }
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            fArr[0] = fArr[0] - view2.getScrollX();
            fArr[1] = fArr[1] - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2);
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view2).isIdentity()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view2).mapPoints(fArr);
            }
            view = view2;
        }
    }

    public LynxBaseUI(LynxContext lynxContext, Object obj) {
        this.mChildren = new ArrayList();
        this.mProps = new JavaOnlyMap();
        this.mIncludeNativeGesture = false;
        this.mDataset = new JavaOnlyMap();
        this.mNodeIndex = 0;
        this.mHasRadius = false;
        this.mSkipLayoutUpdated = false;
        this.mOverflow = 0;
        this.mClipToRadius = false;
        this.mFocusable = false;
        EventTarget.EnableStatus enableStatus = EventTarget.EnableStatus.Undefined;
        this.mIgnoreFocus = enableStatus;
        this.mPerspective = null;
        this.mPrePerspectiveValue = 0.0f;
        this.hasTransformChanged = false;
        this.userInteractionEnabled = true;
        this.nativeInteractionEnabled = false;
        this.mSticky = null;
        this.mMaxHeight = -1.0f;
        this.mBackgroundColor = 0;
        this.mEnableExposureUIMargin = null;
        this.mSkewX = 0.0f;
        this.mSkewY = 0.0f;
        this.mShouldAttachChildrenView = false;
        this.mExtraOffsetX = 0.0f;
        this.mExtraOffsetY = 0.0f;
        this.mAccessibilityLabel = "";
        this.mAccessibilityId = "";
        this.mAccessibilityElementStatus = -1;
        this.mAccessibilityEnableTap = false;
        this.mAccessibilityKeepFocused = false;
        this.mConsumeHoverEvent = false;
        this.mAccessibilityTraits = LynxAccessibilityHelper.LynxAccessibilityTraits.NONE;
        this.mDrawableCallback = new DrawableCallback();
        this.mBitmapConfig = null;
        this.mCSSPosition = 1;
        this.mTouchSlop = 8.0f;
        this.mOnResponseChain = false;
        this.mBlockNativeEvent = false;
        this.mBlockNativeEventAreas = null;
        this.mEventThrough = enableStatus;
        this.mFlattenChildrenCount = 0;
        this.mNeedSortChildren = false;
        this.mLastTranslateZ = 0.0f;
        this.mEnableTouchPseudoPropagation = true;
        this.mTransformMatrix = new Matrix();
        this.mHitTestMatrix = new Matrix();
        this.mConsumeSlideEventAngles = null;
        this.mBlockListEvent = false;
        this.mOffsetDescendantRectToLynxView = new WeakReference<>(null);
        this.mUseLocalCache = null;
        this.mSkipRedirection = false;
        this.mImageRendering = -1;
        this.mBoundingClientRectCallbacks = new ArrayList<>();
        this.mIsFirstAnimatedReady = true;
        this.mHasTranslateDiff = false;
        this.mLynxDirection = 3;
        this.mContext = lynxContext;
        this.mParam = obj;
        LynxBackground lynxBackground = new LynxBackground(lynxContext);
        this.mLynxBackground = lynxBackground;
        lynxBackground.setDrawableCallback(this.mDrawableCallback);
        float fDipToPx = PixelUtils.dipToPx(14.0f, lynxContext.getScreenMetrics().density);
        this.mFontSize = fDipToPx;
        this.mLynxBackground.setFontSize(fDipToPx);
        this.mLatestSize = new Point();
        this.mLastSize = new Point();
        initialize();
    }

    public boolean checkStickyOnParentScroll(int i, int i2) {
        if (this.mSticky == null) {
            return false;
        }
        float left = getLeft() - i;
        float top = getTop() - i2;
        Sticky sticky = this.mSticky;
        float f = ((RectF) sticky).left;
        if (left < f) {
            sticky.x = f - left;
        } else {
            if (getParentBaseUI() == null) {
                LLog.e("LynxBaseUI", "checkStickyOnParentScroll failed, parent is null.");
                return false;
            }
            int width = getParentBaseUI().getWidth();
            float width2 = getWidth() + left;
            Sticky sticky2 = this.mSticky;
            float f2 = ((RectF) sticky2).right;
            float f3 = width;
            if (width2 + f2 > f3) {
                sticky2.x = Math.max((f3 - width2) - f2, ((RectF) sticky2).left - left);
            } else {
                sticky2.x = 0.0f;
            }
        }
        Sticky sticky3 = this.mSticky;
        float f4 = ((RectF) sticky3).top;
        if (top < f4) {
            sticky3.y = f4 - top;
            return true;
        }
        if (getParentBaseUI() == null) {
            LLog.e("LynxBaseUI", "checkStickyOnParentScroll failed, parent is null.");
            return false;
        }
        int height = getParentBaseUI().getHeight();
        float height2 = getHeight() + top;
        Sticky sticky4 = this.mSticky;
        float f5 = ((RectF) sticky4).bottom;
        float f6 = height;
        if (height2 + f5 > f6) {
            sticky4.y = Math.max((f6 - height2) - f5, ((RectF) sticky4).top - top);
            return true;
        }
        sticky4.y = 0.0f;
        return true;
    }

    @LynxUIMethod
    public void requestUIInfo(ReadableMap readableMap, Callback callback) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                if (readableMap.getBoolean(strNextKey, false)) {
                    arrayList.add(strNextKey);
                }
            }
        }
        if (readableMap != null && readableMap.getBoolean("androidEnableTransformProps", false)) {
            z = true;
        } else {
            z = false;
        }
        JavaOnlyMap positionInfo = getPositionInfo(z);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (arrayList.contains("id")) {
            javaOnlyMap.put("id", getIdSelector());
        }
        if (arrayList.contains("dataset")) {
            javaOnlyMap.put("dataset", getDataset());
        }
        if (arrayList.contains("rect")) {
            javaOnlyMap.put("left", positionInfo.get("left"));
            javaOnlyMap.put("top", positionInfo.get("top"));
            javaOnlyMap.put("right", positionInfo.get("right"));
            javaOnlyMap.put("bottom", positionInfo.get("bottom"));
        }
        if (arrayList.contains("size")) {
            javaOnlyMap.put("width", positionInfo.get("width"));
            javaOnlyMap.put("height", positionInfo.get("height"));
        }
        if (arrayList.contains("scrollOffset")) {
            float f = getLynxContext().getScreenMetrics().density;
            javaOnlyMap.put("scrollLeft", Float.valueOf(getScrollX() / f));
            javaOnlyMap.put("scrollTop", Float.valueOf(getScrollY() / f));
        }
        if (arrayList.contains("node")) {
            javaOnlyMap.put("node", new JavaOnlyMap());
        }
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public void scrollIntoView(ReadableMap readableMap, Callback callback) {
        String str;
        String str2;
        String str3;
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, "missing the param of `scrollIntoViewOptions`");
                return;
            }
            return;
        }
        HashMap map = (HashMap) readableMap.asHashMap().get("scrollIntoViewOptions");
        if (map == null) {
            callback.invoke(4, "missing the param of `scrollIntoViewOptions`");
            return;
        }
        if (map.containsKey("behavior")) {
            str = (String) map.get("behavior");
        } else {
            str = "auto";
        }
        if (map.containsKey("block")) {
            str2 = (String) map.get("block");
        } else {
            str2 = "start";
        }
        if (map.containsKey("inline")) {
            str3 = (String) map.get("inline");
        } else {
            str3 = "nearest";
        }
        scrollIntoView(str.equals("smooth"), str2, str3, callback);
    }

    public void scrollIntoView(boolean z, String str, String str2) {
        scrollIntoView(z, str, str2, null);
    }

    public String constructListStateCacheKey(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("_");
        if (str3 == null) {
            str3 = "";
        }
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }

    public void onListCellDisAppear(String str, LynxBaseUI lynxBaseUI, boolean z) {
        if (this.mBlockListEvent) {
            return;
        }
        Iterator<LynxBaseUI> it = this.mChildren.iterator();
        while (it.hasNext()) {
            it.next().onListCellDisAppear(str, lynxBaseUI, z);
        }
    }

    public boolean updateDrawingLayoutInfo(int i, int i2, Rect rect) {
        boolean z;
        boolean z2 = true;
        if (this.mLeft != i) {
            this.mLeft = i;
            z = true;
        } else {
            z = false;
        }
        if (this.mTop != i2) {
            this.mTop = i2;
        } else {
            z2 = z;
        }
        this.mBound = rect;
        if (z2) {
            onDrawingPositionChanged();
        }
        return z2;
    }

    public boolean childrenContainPoint(float f, float f2, boolean z) {
        if (this.mContext.getEnableEventRefactor()) {
            for (LynxBaseUI child : this.mChildren) {
                if (child instanceof UIShadowProxy) {
                    child = ((UIShadowProxy) child).getChild();
                }
                float[] targetPoint = getTargetPoint(f, f2, getScrollX(), getScrollY(), child.getRectWithoutTransform(), child.getTransformMatrix());
                if (z || child.isUserInteractionEnabled()) {
                    if (child.getVisibility() && child.containsPoint(targetPoint[0], targetPoint[1], z)) {
                        return true;
                    }
                }
            }
            return false;
        }
        float scrollX = ((f + getScrollX()) - getOriginLeft()) - getTranslationX();
        float scrollY = ((f2 + getScrollY()) - getOriginTop()) - getTranslationY();
        for (LynxBaseUI lynxBaseUI : this.mChildren) {
            if (z || lynxBaseUI.isUserInteractionEnabled()) {
                if (lynxBaseUI.getVisibility() && lynxBaseUI.containsPoint(scrollX, scrollY, z)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean containsPoint(float f, float f2, boolean z) {
        float touchSlop = getTouchSlop();
        if (this.mContext.getEnableEventRefactor()) {
            Rect rectWithoutTransform = getRectWithoutTransform();
            float f3 = -touchSlop;
            if (f3 - this.mHitSlopLeft <= f && (rectWithoutTransform.right - rectWithoutTransform.left) + touchSlop + this.mHitSlopRight >= f && f3 - this.mHitSlopTop <= f2 && (rectWithoutTransform.bottom - rectWithoutTransform.top) + touchSlop + this.mHitSlopBottom >= f2) {
                return true;
            }
            if (getOverflow() == 0) {
                return false;
            }
            if (getOverflow() == 1) {
                if (f2 < rectWithoutTransform.top || f2 > rectWithoutTransform.bottom) {
                    return false;
                }
            } else if (getOverflow() == 2 && (f < rectWithoutTransform.left || f > rectWithoutTransform.right)) {
                return false;
            }
            return childrenContainPoint(f, f2, z);
        }
        Rect rect = getRect();
        if (rect.left - touchSlop < f && rect.right + touchSlop > f && rect.top - touchSlop < f2 && rect.bottom + touchSlop > f2) {
            return true;
        }
        if (getOverflow() == 0) {
            return false;
        }
        if (getOverflow() == 1) {
            if (rect.top - touchSlop >= f2 || rect.bottom + touchSlop <= f2) {
                return false;
            }
        } else if (getOverflow() == 2 && (rect.left - touchSlop >= f || rect.right + touchSlop <= f)) {
            return false;
        }
        return childrenContainPoint(f, f2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.lynx.tasm.behavior.event.EventTarget hitTest(float r21, float r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.LynxBaseUI.hitTest(float, float, boolean):com.lynx.tasm.behavior.event.EventTarget");
    }

    public TransOffset getTransformValue(float f, float f2, float f3, float f4) {
        TransOffset transOffset = new TransOffset();
        float[] fArr = {f, f3};
        getLocationOnScreen(fArr);
        transOffset.left_top = fArr;
        float[] fArr2 = {this.mWidth + f2, f3};
        getLocationOnScreen(fArr2);
        transOffset.right_top = fArr2;
        float[] fArr3 = {this.mWidth + f2, this.mHeight + f4};
        getLocationOnScreen(fArr3);
        transOffset.right_bottom = fArr3;
        float[] fArr4 = {f, this.mHeight + f4};
        getLocationOnScreen(fArr4);
        transOffset.left_bottom = fArr4;
        return transOffset;
    }

    public void scrollIntoView(boolean z, String str, String str2, Callback callback) {
        Boolean bool = Boolean.FALSE;
        LynxBaseUI lynxBaseUI = (LynxBaseUI) getParent();
        while (true) {
            if (lynxBaseUI == null) {
                break;
            }
            if (lynxBaseUI instanceof AbsLynxUIScroll) {
                ((AbsLynxUIScroll) lynxBaseUI).scrollInto(this, z, str, str2);
                bool = Boolean.TRUE;
                break;
            }
            lynxBaseUI = (LynxBaseUI) lynxBaseUI.getParent();
        }
        if (!bool.booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scrollIntoView failed for nodeId:");
            sb.append(getSign());
            LLog.e("LynxBaseUI", StringBuilderCache.release(sb));
            if (callback != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("scrollIntoView failed for nodeId:");
                sb2.append(getSign());
                callback.invoke(8, StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        callback.invoke(0);
    }

    public float[] getTargetPoint(float f, float f2, int i, int i2, View view, Matrix matrix) {
        return getTargetPoint(f, f2, i, i2, new Rect(view.getLeft(), view.getTop(), 0, 0), matrix);
    }

    public float[] getTargetPoint(float f, float f2, int i, int i2, Rect rect, Matrix matrix) {
        float[] fArr = {(f + i) - rect.left, (f2 + i2) - rect.top};
        Matrix hitTestMatrix = getHitTestMatrix();
        if (matrix.invert(hitTestMatrix)) {
            float[] fArr2 = {fArr[0], fArr[1]};
            hitTestMatrix.mapPoints(fArr2);
            fArr[0] = fArr2[0];
            fArr[1] = fArr2[1];
            return fArr;
        }
        fArr[0] = Float.MAX_VALUE;
        fArr[1] = Float.MAX_VALUE;
        return fArr;
    }

    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, Rect rect) {
        updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, 0, 0, 0, 0, i9, i10, i11, i12, rect);
        onLayoutUpdated();
    }

    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        this.mSkipLayoutUpdated = true;
        updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        this.mSkipLayoutUpdated = false;
        onLayoutUpdated();
        sendLayoutChangeEvent();
    }

    public void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null && lynxContext.isTouchMoving() && Float.compare(this.mWidth, 0.0f) != 0 && Float.compare(this.mHeight, 0.0f) != 0 && (Float.compare(this.mLeft, i) != 0 || Float.compare(this.mTop, i2) != 0)) {
            this.mContext.onPropsChanged(this);
        }
        setPosition(i, i2);
        this.mWidth = i3;
        this.mHeight = i4;
        this.mPaddingLeft = i5;
        this.mPaddingRight = i7;
        this.mPaddingBottom = i8;
        this.mPaddingTop = i6;
        this.mMarginLeft = i9;
        this.mMarginTop = i10;
        this.mMarginRight = i11;
        this.mMarginBottom = i12;
        this.mBorderTopWidth = i14;
        this.mBorderBottomWidth = i16;
        this.mBorderLeftWidth = i13;
        this.mBorderRightWidth = i15;
        this.mBound = rect;
    }
}
