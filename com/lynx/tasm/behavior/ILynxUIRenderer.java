package com.lynx.tasm.behavior;

import X.InterfaceC2292231Eh8;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.lynx.tasm.LynxBooleanOption;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.NativeFacade;
import com.lynx.tasm.PageConfig;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.LynxPageLoadListener;
import com.lynx.tasm.behavior.shadow.LayoutTick;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.performance.TimingCollector;

/* loaded from: classes46.dex */
public interface ILynxUIRenderer {
    void attachLynxView(LynxView lynxView, LynxContext lynxContext, Context context);

    void attachNativeFacade(NativeFacade nativeFacade);

    boolean blockNativeEvent(MotionEvent motionEvent);

    boolean consumeSlideEvent(MotionEvent motionEvent);

    boolean disableBindDrawChildHook();

    boolean dispatchKeyEvent(KeyEvent keyEvent);

    boolean enableTimingCollector();

    LynxBaseUI findLynxUIByIdSelector(String str);

    LynxBaseUI findLynxUIByIndex(int i);

    LynxBaseUI findLynxUIByName(String str);

    String getActualScreenshotMode();

    Bitmap getBitmapOfView();

    UIGroup<UIBody.UIBodyView> getLynxRootUI();

    long getNativeTimingCollectorPtr();

    int getNodeForLocation(float f, float f2, String str);

    DisplayMetrics getScreenMetrics();

    ThreadStrategyForRendering getSupportedThreadStrategy(ThreadStrategyForRendering threadStrategyForRendering);

    float[] getTransformValue(int i, float[] fArr);

    long getUIDelegatePtr();

    boolean isAccessibilityDisabled();

    LynxUIOwner lynxUIOwner();

    boolean needHandleDispatchKeyEvent();

    void onAttach();

    void onCreateTemplateRenderer(LynxContext lynxContext, TimingCollector timingCollector, LynxPageLoadListener lynxPageLoadListener, ThreadStrategyForRendering threadStrategyForRendering, BehaviorRegistry behaviorRegistry, LayoutTick layoutTick);

    void onDestroy();

    void onDestroyTemplateRenderer();

    void onDetach();

    void onEnterBackground();

    void onEnterBackgroundInternal();

    void onEnterForeground();

    void onEnterForegroundInternal();

    void onInitLynxTemplateRender(LynxContext lynxContext, BehaviorRegistry behaviorRegistry, UIBody.UIBodyView uIBodyView, LynxBooleanOption lynxBooleanOption);

    void onInitLynxView(LynxView lynxView, Context context, LynxGroup lynxGroup);

    void onLayout(boolean z, int i, int i2, int i3, int i4);

    void onPageConfigDecoded(PageConfig pageConfig);

    void onReloadAndInitAnyThreadPart();

    void onReloadAndInitUIThreadPart();

    boolean onTouchEvent(MotionEvent motionEvent, UIGroup uIGroup);

    void pauseRootLayoutAnimation();

    void performInnerMeasure(int i, int i2);

    void resumeRootLayoutAnimation();

    void scrollIntoViewFromUI(int i);

    void setContextFree(boolean z);

    void setFirstLayout();

    boolean shouldInvokeNativeViewMethod();

    void takeScreenshot(InterfaceC2292231Eh8 interfaceC2292231Eh8, String str);

    boolean useInvokeUIMethod();
}
