package com.lynx.tasm.behavior;

import X.InterfaceC2292231Eh8;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.lynx.tasm.ClayDelegate;
import com.lynx.tasm.LynxBooleanOption;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.NativeFacade;
import com.lynx.tasm.PageConfig;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.LynxPageLoadListener;
import com.lynx.tasm.behavior.shadow.LayoutTick;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.performance.TimingCollector;
import com.lynx.tasm.utils.ClayInitUtils;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public class LynxUIRendererClay implements ILynxUIRenderer {
    public static boolean mIsClayInited;
    public WeakReference<BehaviorRegistry> mBehaviorRegistry;
    public ClayDelegate mClayDelegate;
    public LynxUIRenderClayConfig mConfig;
    public WeakReference<LynxContext> mLynxContext;
    public LynxUIRenderer mLynxUIRenderer;
    public WeakReference<NativeFacade> mNativeFacade;
    public TimingCollector mTimingCollector;
    public UIBody mUIBody;
    public WeakReference<UIBody.UIBodyView> mUIBodyView;

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void attachLynxView(LynxView lynxView, LynxContext lynxContext, Context context) {
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean disableBindDrawChildHook() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean enableTimingCollector() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public String getActualScreenshotMode() {
        return "lynxview";
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public DisplayMetrics getScreenMetrics() {
        return null;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean isAccessibilityDisabled() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public LynxUIOwner lynxUIOwner() {
        return null;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean needHandleDispatchKeyEvent() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onDestroyTemplateRenderer() {
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void scrollIntoViewFromUI(int i) {
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean shouldInvokeNativeViewMethod() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean useInvokeUIMethod() {
        return true;
    }

    public static boolean isClayInited() {
        return mIsClayInited;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public UIGroup<UIBody.UIBodyView> getLynxRootUI() {
        return this.mUIBody;
    }

    public boolean enableClayCompatMode() {
        return this.mConfig.isEnableClayCompatMode();
    }

    public boolean enableClayRecycleEngine() {
        return this.mConfig.isEnableClayRecycleEngine();
    }

    public boolean enableDelegateInRenderkitMode() {
        return this.mConfig.isEnableDelegateWithRenderkitMode();
    }

    public boolean enableGLFunctorInRenderkitMode() {
        return this.mConfig.isEnableGLFunctorWithRenderkitMode();
    }

    public boolean enableTextureViewInRenderkitMode() {
        return this.mConfig.isEnableTextureViewWithRenderkitMode();
    }

    public int getImageTextureCacheMaxLimit() {
        return this.mConfig.getImageTextureCacheMaxLimit();
    }

    public int getLowEndImageTextureCacheMaxLimit() {
        return this.mConfig.getLowEndImageTextureCacheMaxLimit();
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onAttach() {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.onAttach();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onDetach() {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.onDetach();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onEnterBackground() {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate != null) {
            clayDelegate.onEnterBackground();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onEnterBackgroundInternal() {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.onEnterBackground();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onEnterForeground() {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate != null) {
            clayDelegate.onEnterForeground();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onEnterForegroundInternal() {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.onEnterForeground();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onReloadAndInitAnyThreadPart() {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.onReloadAndInitAnyThreadPart();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onReloadAndInitUIThreadPart() {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate != null) {
            clayDelegate.reloadAndInit();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void pauseRootLayoutAnimation() {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.pauseRootLayoutAnimation();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void resumeRootLayoutAnimation() {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.resumeRootLayoutAnimation();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void setFirstLayout() {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.setFirstLayout();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public Bitmap getBitmapOfView() {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate == null) {
            return null;
        }
        return clayDelegate.getBitmapOfView();
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public long getNativeTimingCollectorPtr() {
        TimingCollector timingCollector = this.mTimingCollector;
        if (timingCollector == null) {
            return 0L;
        }
        return timingCollector.getNativeTimingCollectorPtr();
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public long getUIDelegatePtr() {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate != null) {
            return clayDelegate.getUIDelegatePtr();
        }
        return 0L;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onDestroy() {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.onDestroy();
            this.mLynxUIRenderer = null;
        }
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate != null) {
            clayDelegate.onDestroy();
            this.mClayDelegate = null;
        }
    }

    public static void tryInitClaySo() {
        if (mIsClayInited) {
            return;
        }
        if (!LynxEnv.inst().isNativeLibraryLoaded()) {
            LLog.e("LynxUIRendererClay", "LynxEnv has not been inited, clay so init failed");
        } else {
            mIsClayInited = ClayInitUtils.initClaySo(LynxEnv.inst().getAppContext(), LynxEnv.inst().getLibraryLoader(), LynxEnv.inst().getResProvider());
        }
    }

    public LynxUIOwner lynxUIOwnerForNativeRendering() {
        LynxContext lynxContext;
        BehaviorRegistry behaviorRegistry;
        UIBody.UIBodyView uIBodyView;
        NativeFacade nativeFacade;
        if (this.mLynxUIRenderer == null) {
            WeakReference<LynxContext> weakReference = this.mLynxContext;
            if (weakReference != null) {
                lynxContext = weakReference.get();
            } else {
                lynxContext = null;
            }
            WeakReference<BehaviorRegistry> weakReference2 = this.mBehaviorRegistry;
            if (weakReference2 != null) {
                behaviorRegistry = weakReference2.get();
            } else {
                behaviorRegistry = null;
            }
            WeakReference<UIBody.UIBodyView> weakReference3 = this.mUIBodyView;
            if (weakReference3 != null) {
                uIBodyView = weakReference3.get();
            } else {
                uIBodyView = null;
            }
            if (lynxContext != null && behaviorRegistry != null) {
                LLog.i("LynxUIRendererClay", "LynxUIRendererClay delay init LynxUIOwner");
                this.mLynxUIRenderer = new LynxUIRenderer();
                this.mLynxUIRenderer.onInitLynxTemplateRender(lynxContext, behaviorRegistry, uIBodyView, null);
                WeakReference<NativeFacade> weakReference4 = this.mNativeFacade;
                if (weakReference4 != null && (nativeFacade = weakReference4.get()) != null) {
                    this.mLynxUIRenderer.attachNativeFacade(nativeFacade);
                }
            } else {
                LLog.e("LynxUIRendererClay", "LynxUIRendererClay delay init LynxUIOwner failed");
                return null;
            }
        }
        return this.mLynxUIRenderer.lynxUIOwner();
    }

    public LynxUIRendererClay(LynxUIRenderClayConfig lynxUIRenderClayConfig) {
        this.mConfig = lynxUIRenderClayConfig;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onPageConfigDecoded(PageConfig pageConfig) {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate != null) {
            clayDelegate.onPageConfigDecoded(pageConfig);
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void setContextFree(boolean z) {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.setContextFree(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean blockNativeEvent(MotionEvent motionEvent) {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer == null) {
            return false;
        }
        return lynxUIRenderer.blockNativeEvent(motionEvent);
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean consumeSlideEvent(MotionEvent motionEvent) {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer == null) {
            return false;
        }
        return lynxUIRenderer.consumeSlideEvent(motionEvent);
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate != null) {
            return clayDelegate.dispatchKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public LynxBaseUI findLynxUIByIdSelector(String str) {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer == null) {
            return null;
        }
        return lynxUIRenderer.findLynxUIByIdSelector(str);
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public LynxBaseUI findLynxUIByIndex(int i) {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer == null) {
            return null;
        }
        return lynxUIRenderer.findLynxUIByIndex(i);
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public LynxBaseUI findLynxUIByName(String str) {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer == null) {
            return null;
        }
        return lynxUIRenderer.findLynxUIByName(str);
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void attachNativeFacade(NativeFacade nativeFacade) {
        if (this.mLynxUIRenderer != null) {
            this.mLynxUIRenderer.attachNativeFacade(nativeFacade);
        } else {
            this.mNativeFacade = new WeakReference<>(nativeFacade);
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public ThreadStrategyForRendering getSupportedThreadStrategy(ThreadStrategyForRendering threadStrategyForRendering) {
        if (threadStrategyForRendering != ThreadStrategyForRendering.MULTI_THREADS && threadStrategyForRendering != ThreadStrategyForRendering.PART_ON_LAYOUT) {
            return threadStrategyForRendering;
        }
        LLog.e("LynxUIRendererClay", "Renderkit dont support MULTI_THREADS and PART_ON_LAYOUT currently, change to ALL_ON_UI");
        return ThreadStrategyForRendering.ALL_ON_UI;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void performInnerMeasure(int i, int i2) {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.performInnerMeasure(i, i2);
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public float[] getTransformValue(int i, float[] fArr) {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate != null) {
            return clayDelegate.getTransformValue(i, fArr);
        }
        return new float[0];
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean onTouchEvent(MotionEvent motionEvent, UIGroup uIGroup) {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer == null) {
            return false;
        }
        return lynxUIRenderer.onTouchEvent(motionEvent, uIGroup);
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void takeScreenshot(InterfaceC2292231Eh8 interfaceC2292231Eh8, String str) {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate == null) {
            return;
        }
        clayDelegate.takeScreenshot(interfaceC2292231Eh8);
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public int getNodeForLocation(float f, float f2, String str) {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate != null) {
            return clayDelegate.getNodeForLocation((int) f, (int) f2);
        }
        return 0;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onInitLynxView(LynxView lynxView, Context context, LynxGroup lynxGroup) {
        String id;
        if (lynxGroup != null) {
            id = lynxGroup.getID();
        } else {
            id = null;
        }
        this.mClayDelegate = ClayInitUtils.initClayDelegateForLynxView(lynxView, context, this, id);
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onInitLynxTemplateRender(LynxContext lynxContext, BehaviorRegistry behaviorRegistry, UIBody.UIBodyView uIBodyView, LynxBooleanOption lynxBooleanOption) {
        UIBody uIBody = new UIBody(lynxContext, uIBodyView);
        this.mUIBody = uIBody;
        lynxContext.setUIBody(uIBody);
        this.mLynxContext = new WeakReference<>(lynxContext);
        this.mBehaviorRegistry = new WeakReference<>(behaviorRegistry);
        this.mUIBodyView = new WeakReference<>(uIBodyView);
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LynxUIRenderer lynxUIRenderer = this.mLynxUIRenderer;
        if (lynxUIRenderer != null) {
            lynxUIRenderer.onLayout(z, i, i2, i3, i4);
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onCreateTemplateRenderer(LynxContext lynxContext, TimingCollector timingCollector, LynxPageLoadListener lynxPageLoadListener, ThreadStrategyForRendering threadStrategyForRendering, BehaviorRegistry behaviorRegistry, LayoutTick layoutTick) {
        ClayDelegate clayDelegate = this.mClayDelegate;
        if (clayDelegate == null) {
            return;
        }
        this.mTimingCollector = timingCollector;
        clayDelegate.onCreateTemplateRenderer(lynxContext);
    }
}
