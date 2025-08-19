package com.lynx.tasm.behavior;

import X.C14Q4;
import X.C14Q9;
import X.InterfaceC2292231Eh8;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.BuildConfig;
import com.lynx.tasm.LynxBooleanOption;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.NativeFacade;
import com.lynx.tasm.PageConfig;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.LynxPageLoadListener;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.shadow.LayoutTick;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.performance.TimingCollector;
import com.lynx.tasm.performance.longtasktiming.LynxLongTaskMonitor;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public class LynxUIRenderer implements ILynxUIRenderer {
    public boolean mEnableFiberArc;
    public boolean mEnableMultiTouch;
    public boolean mEnableNewGesture;
    public TouchEventDispatcher mEventDispatcher;
    public boolean mIsUpdatedConfig;
    public LynxBooleanOption mLongTaskMonitorEnabled;
    public WeakReference<LynxContext> mLynxContext;
    public LynxUIOwner mLynxUIOwner;
    public long mNativeUIDelegatePtr;
    public PaintingContext mPaintingContext;
    public String mScreenshotMode = "fullscreen";
    public ShadowNodeOwner mShadowNodeOwner;
    public String mTapSlop;
    public TimingCollector mTimingCollector;
    public static final Object mSyncObject = new Object();
    public static HandlerThread mPixelCopyHandlerThread = null;

    /* renamed from: com_lynx_tasm_behavior_LynxUIRenderer_-943043756_android_view_PixelCopy_request, reason: not valid java name */
    public static void m739x2780de9a(Surface surface, Rect rect, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, rect, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        Object[] objArr = {surface, rect, bitmap, onPixelCopyFinishedListener, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, rect, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-943043756);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, rect, bitmap, onPixelCopyFinishedListener, handler);
    }

    public static native long nativeCreateUIDelegate(long j, long j2);

    public static native void nativeDestroyUIDelegate(long j);

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean disableBindDrawChildHook() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean enableTimingCollector() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public ThreadStrategyForRendering getSupportedThreadStrategy(ThreadStrategyForRendering threadStrategyForRendering) {
        return threadStrategyForRendering;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean isAccessibilityDisabled() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean needHandleDispatchKeyEvent() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onEnterBackground() {
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onEnterForeground() {
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onInitLynxView(LynxView lynxView, Context context, LynxGroup lynxGroup) {
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onReloadAndInitUIThreadPart() {
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean shouldInvokeNativeViewMethod() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean useInvokeUIMethod() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public String getActualScreenshotMode() {
        return this.mScreenshotMode;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public LynxUIOwner lynxUIOwner() {
        return this.mLynxUIOwner;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onEnterBackgroundInternal() {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            lynxUIOwner.onEnterBackground();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onEnterForegroundInternal() {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            lynxUIOwner.onEnterForeground();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void pauseRootLayoutAnimation() {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            lynxUIOwner.pauseRootLayoutAnimation();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void resumeRootLayoutAnimation() {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            lynxUIOwner.resumeRootLayoutAnimation();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void setFirstLayout() {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            lynxUIOwner.setFirstLayout();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public UIGroup<UIBody.UIBodyView> getLynxRootUI() {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            return lynxUIOwner.getRootUI();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public long getNativeTimingCollectorPtr() {
        TimingCollector timingCollector = this.mTimingCollector;
        if (timingCollector != null) {
            return timingCollector.getNativeTimingCollectorPtr();
        }
        return 0L;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public DisplayMetrics getScreenMetrics() {
        ShadowNodeOwner shadowNodeOwner = this.mShadowNodeOwner;
        if (shadowNodeOwner != null) {
            return shadowNodeOwner.getScreenMetrics();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onAttach() {
        UIBody rootUI;
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null && (rootUI = lynxUIOwner.getRootUI()) != null) {
            rootUI.onAttach();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onDestroy() {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            lynxUIOwner.destroy();
        }
        TouchEventDispatcher touchEventDispatcher = this.mEventDispatcher;
        if (touchEventDispatcher != null) {
            touchEventDispatcher.destroy();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onDetach() {
        UIBody rootUI;
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null && (rootUI = lynxUIOwner.getRootUI()) != null) {
            rootUI.onDetach();
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onReloadAndInitAnyThreadPart() {
        TouchEventDispatcher touchEventDispatcher = this.mEventDispatcher;
        if (touchEventDispatcher != null) {
            touchEventDispatcher.destroy();
        }
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            lynxUIOwner.reset();
        }
    }

    public static synchronized void startPixelCopyHandlerThreadIfNecessary() {
        if (mPixelCopyHandlerThread == null && LynxEnv.inst().isLynxDebugEnabled()) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PixelCopier");
            mPixelCopyHandlerThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
    }

    public void EnsureEventDispatcher() {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null && this.mEventDispatcher == null) {
            TouchEventDispatcher touchEventDispatcher = new TouchEventDispatcher(lynxUIOwner);
            this.mEventDispatcher = touchEventDispatcher;
            touchEventDispatcher.setHasTouchPseudo(this.mLynxUIOwner.getHasTouchPseudo());
            if (this.mIsUpdatedConfig) {
                this.mIsUpdatedConfig = false;
                updateEventDispatcherConfig();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public Bitmap getBitmapOfView() {
        LynxView lynxView = this.mLynxContext.get().getLynxView();
        if (lynxView != null && lynxView.getWidth() > 0 && lynxView.getHeight() > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(lynxView.getWidth(), lynxView.getHeight(), Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawColor(getParentBackgroundColor(lynxView));
            drawViewToBitmap(lynxView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, canvas);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public long getUIDelegatePtr() {
        long nativePaintingContextPtr;
        long nativeLayoutContextPtr;
        if (this.mNativeUIDelegatePtr == 0) {
            PaintingContext paintingContext = this.mPaintingContext;
            if (paintingContext != null) {
                nativePaintingContextPtr = paintingContext.getNativePaintingContextPtr();
            } else {
                nativePaintingContextPtr = 0;
            }
            ShadowNodeOwner shadowNodeOwner = this.mShadowNodeOwner;
            if (shadowNodeOwner != null) {
                nativeLayoutContextPtr = shadowNodeOwner.getNativeLayoutContextPtr();
            } else {
                nativeLayoutContextPtr = 0;
            }
            if (nativePaintingContextPtr != 0 && nativeLayoutContextPtr != 0) {
                this.mNativeUIDelegatePtr = nativeCreateUIDelegate(nativePaintingContextPtr, nativeLayoutContextPtr);
            }
        }
        return this.mNativeUIDelegatePtr;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onDestroyTemplateRenderer() {
        TimingCollector timingCollector = this.mTimingCollector;
        if (timingCollector != null) {
            timingCollector.destroy();
            this.mTimingCollector = null;
        }
        ShadowNodeOwner shadowNodeOwner = this.mShadowNodeOwner;
        if (shadowNodeOwner != null) {
            shadowNodeOwner.destroy();
            this.mShadowNodeOwner = null;
        }
        PaintingContext paintingContext = this.mPaintingContext;
        if (paintingContext != null) {
            paintingContext.destroy();
            this.mPaintingContext = null;
        }
        long j = this.mNativeUIDelegatePtr;
        if (j != 0) {
            nativeDestroyUIDelegate(j);
            this.mNativeUIDelegatePtr = 0L;
        }
    }

    private void updateEventDispatcherConfig() {
        if (this.mLynxUIOwner.getContext() != null) {
            LynxContext context = this.mLynxUIOwner.getContext();
            context.setTouchEventDispatcher(this.mEventDispatcher);
            String str = this.mTapSlop;
            if (str != null && !str.equals("50px")) {
                this.mEventDispatcher.setTapSlop(UnitUtils.toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, context.getScreenMetrics()));
            }
            this.mEventDispatcher.setHasTouchPseudo(this.mEnableFiberArc);
            this.mEventDispatcher.setEnableMultiTouch(this.mEnableMultiTouch);
            if (this.mEnableNewGesture && (!BuildConfig.enable_lite.booleanValue())) {
                this.mEventDispatcher.setGestureArenaManager(this.mLynxUIOwner.getGestureArenaManager());
            }
        }
    }

    private Bitmap getBitmapOfScreen() {
        ArrayList<Dialog> arrayListLIZ;
        LynxView lynxView = this.mLynxContext.get().getLynxView();
        if (lynxView == null || lynxView.getWidth() <= 0 || lynxView.getHeight() <= 0) {
            return null;
        }
        Bitmap bitmapCreateScreenBitmap = createScreenBitmap(lynxView);
        if (bitmapCreateScreenBitmap == null) {
            LLog.i("LynxUIRenderer", "getBitmapOfScreen: get null from createScreenBitmap");
            return null;
        }
        View rootView = lynxView.getRootView();
        if (rootView == null) {
            LLog.e("LynxUIRenderer", "getBitmapOfScreen: lynxDecoderView is null");
            return null;
        }
        Canvas canvas = new Canvas(bitmapCreateScreenBitmap);
        canvas.drawColor(getParentBackgroundColor(rootView));
        C14Q4 c14q4 = C14Q9.LIZ.LIZ;
        if (c14q4 != null) {
            arrayListLIZ = c14q4.LIZ();
        } else {
            arrayListLIZ = null;
        }
        ArrayList<View> arrayList = new ArrayList<>();
        if (arrayListLIZ != null) {
            int size = arrayListLIZ.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(arrayListLIZ.get(i).getWindow()));
            }
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(rootView.getWidth(), rootView.getHeight(), Bitmap.Config.ARGB_8888);
        drawViewToBitmap(rootView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(rootView, iArr);
        int i2 = iArr[0];
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (Rect) null, new Rect(i2, iArr[1], rootView.getWidth() + i2, iArr[1] + rootView.getHeight()), (Paint) null);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        drawOverlayViewToScreenCanvas(canvas, arrayList);
        return bitmapCreateScreenBitmap;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void setContextFree(boolean z) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            lynxUIOwner.setContextFree(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void attachNativeFacade(NativeFacade nativeFacade) {
        if (this.mLynxUIOwner != null) {
            this.mLynxUIOwner.attachNativeFacade(nativeFacade);
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean blockNativeEvent(MotionEvent motionEvent) {
        TouchEventDispatcher touchEventDispatcher = this.mEventDispatcher;
        if (touchEventDispatcher != null) {
            return touchEventDispatcher.blockNativeEvent(motionEvent);
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean consumeSlideEvent(MotionEvent motionEvent) {
        TouchEventDispatcher touchEventDispatcher = this.mEventDispatcher;
        if (touchEventDispatcher != null) {
            return touchEventDispatcher.consumeSlideEvent(motionEvent);
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public LynxBaseUI findLynxUIByIdSelector(String str) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            return lynxUIOwner.findLynxUIByIdSelector(str);
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public LynxBaseUI findLynxUIByIndex(int i) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            return lynxUIOwner.findLynxUIByIndex(i);
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public LynxBaseUI findLynxUIByName(String str) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            return lynxUIOwner.findLynxUIByName(str);
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void scrollIntoViewFromUI(int i) {
        LynxBaseUI node;
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null && lynxUIOwner.getRootSign() != -1 && (node = this.mLynxUIOwner.getNode(i)) != null) {
            node.scrollIntoView(false, "center", "center", null);
        }
    }

    private Bitmap createScreenBitmap(View view) {
        WindowManager windowManager;
        if (view == null || view.getContext() == null || (windowManager = (WindowManager) view.getContext().getSystemService("window")) == null) {
            return null;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(displayMetrics.widthPixels, displayMetrics.heightPixels, Bitmap.Config.ARGB_8888);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getParentBackgroundColor(View view) {
        int color;
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                while (parent instanceof View) {
                    ViewParent parent2 = parent.getParent();
                    Drawable background = ((View) parent).getBackground();
                    if (!(background instanceof ColorDrawable) || (color = ((ColorDrawable) background).getColor()) == 0) {
                        parent = parent2;
                    } else {
                        return color;
                    }
                }
                return -1;
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return -1;
            }
        }
        return -1;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onPageConfigDecoded(PageConfig pageConfig) {
        LynxContext lynxContext;
        this.mIsUpdatedConfig = true;
        this.mTapSlop = pageConfig.getTapSlop();
        this.mEnableMultiTouch = pageConfig.getEnableMultiTouch();
        this.mEnableFiberArc = pageConfig.getEnableFiberArc();
        boolean zIsEnableNewGesture = pageConfig.isEnableNewGesture();
        this.mEnableNewGesture = zIsEnableNewGesture;
        if (zIsEnableNewGesture && (true ^ BuildConfig.enable_lite.booleanValue())) {
            WeakReference<LynxContext> weakReference = this.mLynxContext;
            if (weakReference != null) {
                lynxContext = weakReference.get();
            } else {
                lynxContext = null;
            }
            this.mLynxUIOwner.initGestureArenaManager(lynxContext);
        }
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null && lynxUIOwner.getRootUI() != null) {
            this.mLynxUIOwner.getRootUI().onPageConfigDecoded(pageConfig);
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public boolean onTouchEvent(MotionEvent motionEvent, UIGroup uIGroup) {
        EnsureEventDispatcher();
        TouchEventDispatcher touchEventDispatcher = this.mEventDispatcher;
        if (touchEventDispatcher != null) {
            return touchEventDispatcher.onTouchEvent(motionEvent, uIGroup);
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void takeScreenshot(InterfaceC2292231Eh8 interfaceC2292231Eh8, String str) {
        this.mScreenshotMode = str;
        if (str != null && str.equals("lynxview")) {
            getBitmapOfView();
        } else {
            getBitmapOfScreen();
        }
        interfaceC2292231Eh8.LIZ();
    }

    private void drawOverlayViewToScreenCanvas(Canvas canvas, ArrayList<View> arrayList) {
        if (canvas != null && arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                View view = arrayList.get(i);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                drawViewToBitmap(view, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                int i2 = iArr[0];
                canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (Rect) null, new Rect(i2, iArr[1], view.getWidth() + i2, iArr[1] + view.getHeight()), (Paint) null);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void performInnerMeasure(int i, int i2) {
        int rootWidth;
        int rootHeight;
        LynxContext lynxContext;
        WeakReference<LynxContext> weakReference = this.mLynxContext;
        LynxView lynxView = null;
        if (weakReference != null && (lynxContext = weakReference.get()) != null) {
            lynxView = lynxContext.getLynxView();
        }
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null && lynxView != null) {
            lynxUIOwner.performMeasure();
            int mode = View.MeasureSpec.getMode(i);
            if (mode != Integer.MIN_VALUE && mode != 0) {
                rootWidth = View.MeasureSpec.getSize(i);
            } else {
                rootWidth = this.mLynxUIOwner.getRootWidth();
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 != Integer.MIN_VALUE && mode2 != 0) {
                rootHeight = View.MeasureSpec.getSize(i2);
            } else {
                rootHeight = this.mLynxUIOwner.getRootHeight();
            }
            lynxView.innerSetMeasuredDimension(rootWidth, rootHeight);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performInnerMeasure failed, mLynxUIOwner:");
        sb.append(this.mLynxUIOwner);
        sb.append(",lynxView:");
        sb.append(lynxView);
        LLog.e("LynxUIRenderer", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public float[] getTransformValue(int i, float[] fArr) {
        LynxBaseUI node;
        LynxBaseUI.TransOffset transformValue;
        float[] fArr2 = new float[32];
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null && (node = lynxUIOwner.getNode(i)) != null) {
            int i2 = 0;
            do {
                if (i2 == 0) {
                    transformValue = node.getTransformValue(fArr[BoxModelOffset.PAD_LEFT.ordinal()] + fArr[BoxModelOffset.BORDER_LEFT.ordinal()] + fArr[BoxModelOffset.LAYOUT_LEFT.ordinal()], ((-fArr[BoxModelOffset.PAD_RIGHT.ordinal()]) - fArr[BoxModelOffset.BORDER_RIGHT.ordinal()]) - fArr[BoxModelOffset.LAYOUT_RIGHT.ordinal()], fArr[BoxModelOffset.PAD_TOP.ordinal()] + fArr[BoxModelOffset.BORDER_TOP.ordinal()] + fArr[BoxModelOffset.LAYOUT_TOP.ordinal()], ((-fArr[BoxModelOffset.PAD_BOTTOM.ordinal()]) - fArr[BoxModelOffset.BORDER_BOTTOM.ordinal()]) - fArr[BoxModelOffset.LAYOUT_BOTTOM.ordinal()]);
                } else if (i2 == 1) {
                    transformValue = node.getTransformValue(fArr[BoxModelOffset.BORDER_LEFT.ordinal()] + fArr[BoxModelOffset.LAYOUT_LEFT.ordinal()], (-fArr[BoxModelOffset.BORDER_RIGHT.ordinal()]) - fArr[BoxModelOffset.LAYOUT_RIGHT.ordinal()], fArr[BoxModelOffset.BORDER_TOP.ordinal()] + fArr[BoxModelOffset.LAYOUT_TOP.ordinal()], (-fArr[BoxModelOffset.BORDER_BOTTOM.ordinal()]) - fArr[BoxModelOffset.LAYOUT_BOTTOM.ordinal()]);
                } else if (i2 == 2) {
                    transformValue = node.getTransformValue(fArr[BoxModelOffset.LAYOUT_LEFT.ordinal()], -fArr[BoxModelOffset.LAYOUT_RIGHT.ordinal()], fArr[BoxModelOffset.LAYOUT_TOP.ordinal()], -fArr[BoxModelOffset.LAYOUT_BOTTOM.ordinal()]);
                } else {
                    transformValue = node.getTransformValue((-fArr[BoxModelOffset.MARGIN_LEFT.ordinal()]) + fArr[BoxModelOffset.LAYOUT_LEFT.ordinal()], fArr[BoxModelOffset.MARGIN_RIGHT.ordinal()] - fArr[BoxModelOffset.LAYOUT_RIGHT.ordinal()], (-fArr[BoxModelOffset.MARGIN_TOP.ordinal()]) + fArr[BoxModelOffset.LAYOUT_TOP.ordinal()], fArr[BoxModelOffset.MARGIN_BOTTOM.ordinal()] - fArr[BoxModelOffset.LAYOUT_BOTTOM.ordinal()]);
                }
                if (transformValue != null) {
                    int i3 = i2 * 8;
                    float[] fArr3 = transformValue.left_top;
                    fArr2[i3] = fArr3[0];
                    fArr2[i3 + 1] = fArr3[1];
                    float[] fArr4 = transformValue.right_top;
                    fArr2[i3 + 2] = fArr4[0];
                    fArr2[i3 + 3] = fArr4[1];
                    float[] fArr5 = transformValue.right_bottom;
                    fArr2[i3 + 4] = fArr5[0];
                    fArr2[i3 + 5] = fArr5[1];
                    float[] fArr6 = transformValue.left_bottom;
                    fArr2[i3 + 6] = fArr6[0];
                    fArr2[i3 + 7] = fArr6[1];
                }
                i2++;
            } while (i2 < 4);
        }
        return fArr2;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void attachLynxView(LynxView lynxView, LynxContext lynxContext, Context context) {
        if (lynxContext != null) {
            lynxContext.setBaseContext(context);
            lynxContext.setLynxView(lynxView);
            TouchEventDispatcher touchEventDispatcher = this.mEventDispatcher;
            if (touchEventDispatcher != null) {
                touchEventDispatcher.attachContext(context);
            }
        }
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            lynxUIOwner.attachUIBodyView(lynxView);
        }
    }

    public float[] convertPointFromScreenToGivenUI(float f, float f2, LynxBaseUI lynxBaseUI) {
        float[] fArr = {f, f2};
        float[] fArr2 = new float[2];
        lynxBaseUI.getLocationOnScreen(fArr2);
        fArr[0] = fArr[0] - fArr2[0];
        fArr[1] = fArr[1] - fArr2[1];
        return fArr;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public int getNodeForLocation(float f, float f2, String str) {
        ArrayList<Integer> arrayListLIZIZ;
        if (str == null) {
            return 0;
        }
        if (str.equals("fullscreen")) {
            C14Q4 c14q4 = C14Q9.LIZ.LIZ;
            if (c14q4 != null && (arrayListLIZIZ = c14q4.LIZIZ()) != null) {
                for (int size = arrayListLIZIZ.size() - 1; size >= 0; size--) {
                    int iFindNodeIdForLocationFromUI = findNodeIdForLocationFromUI(f, f2, arrayListLIZIZ.get(size).intValue(), str);
                    if (iFindNodeIdForLocationFromUI != 0 && iFindNodeIdForLocationFromUI != arrayListLIZIZ.get(size).intValue()) {
                        return iFindNodeIdForLocationFromUI;
                    }
                }
            }
            return findNodeIdForLocationFromUI(f, f2, 0, str);
        }
        return findNodeIdForLocationFromUI(f, f2, 0, str);
    }

    private void drawViewToBitmap(View view, Bitmap bitmap, Canvas canvas) {
        int i;
        try {
            if (LynxEnv.inst().isPixelCopyEnabled() && (i = Build.VERSION.SDK_INT) >= 26) {
                int[] iArr = new int[2];
                if (i >= 29) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInSurface(view, iArr);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                }
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl").getDeclaredField("mSurface");
                if (view.getRootView().getParent() == null) {
                    view.draw(canvas);
                    return;
                }
                Surface surface = (Surface) declaredField.get(view.getRootView().getParent());
                Object obj = mSyncObject;
                synchronized (obj) {
                    int i2 = iArr[0];
                    Rect rect = new Rect(i2, iArr[1], view.getWidth() + i2, iArr[1] + view.getHeight());
                    PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.lynx.tasm.behavior.LynxUIRenderer.1
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public void onPixelCopyFinished(int i3) {
                            Object obj2 = LynxUIRenderer.mSyncObject;
                            synchronized (obj2) {
                                obj2.notify();
                            }
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(mPixelCopyHandlerThread.getLooper());
                    QmiHandler.setName2(transmitHandler, "LynxUIRenderer_drawViewToBitmap");
                    m739x2780de9a(surface, rect, bitmap, onPixelCopyFinishedListener, transmitHandler);
                    try {
                        obj.wait(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    } catch (InterruptedException e) {
                        LLog.e("DevTool Screenshot", e.toString());
                    }
                }
                return;
            }
            view.draw(canvas);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onInitLynxTemplateRender(LynxContext lynxContext, BehaviorRegistry behaviorRegistry, UIBody.UIBodyView uIBodyView, LynxBooleanOption lynxBooleanOption) {
        LynxUIOwner lynxUIOwner = new LynxUIOwner(lynxContext, behaviorRegistry, uIBodyView);
        this.mLynxUIOwner = lynxUIOwner;
        if (uIBodyView == null) {
            lynxUIOwner.setContextFree(true);
        }
        lynxContext.setLynxUIOwner(this.mLynxUIOwner);
        this.mLynxContext = new WeakReference<>(lynxContext);
        this.mLongTaskMonitorEnabled = lynxBooleanOption;
        startPixelCopyHandlerThreadIfNecessary();
    }

    public int findNodeIdForLocationFromUI(float f, float f2, int i, String str) {
        LynxUI transitionUI;
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner != null) {
            if (i == 0) {
                transitionUI = lynxUIOwner.getRootUI();
            } else {
                LynxBaseUI node = lynxUIOwner.getNode(i);
                if (node != null) {
                    transitionUI = ((LynxUI) node).getTransitionUI();
                }
            }
            if (transitionUI != null) {
                float[] fArrConvertPointFromScreenToGivenUI = {f, f2};
                if (str != null && str.equals("fullscreen")) {
                    fArrConvertPointFromScreenToGivenUI = convertPointFromScreenToGivenUI(f, f2, transitionUI);
                }
                EventTarget eventTargetHitTest = transitionUI.hitTest(fArrConvertPointFromScreenToGivenUI[0], fArrConvertPointFromScreenToGivenUI[1], true);
                if (eventTargetHitTest != null) {
                    return eventTargetHitTest.getSign();
                }
            }
        }
        return 0;
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LynxContext lynxContext;
        if (this.mLynxUIOwner == null) {
            LLog.e("LynxUIRenderer", "onLayout failed, mLynxUIOwner is null");
            return;
        }
        WeakReference<LynxContext> weakReference = this.mLynxContext;
        if (weakReference != null && (lynxContext = weakReference.get()) != null) {
            boolean zWillProcessTask = LynxLongTaskMonitor.willProcessTask("LynxTemplateRender.Layout", lynxContext.getInstanceId(), this.mLongTaskMonitorEnabled);
            this.mLynxUIOwner.performLayout();
            if (zWillProcessTask) {
                LynxLongTaskMonitor.didProcessTask();
                return;
            }
            return;
        }
        this.mLynxUIOwner.performLayout();
    }

    @Override // com.lynx.tasm.behavior.ILynxUIRenderer
    public void onCreateTemplateRenderer(LynxContext lynxContext, TimingCollector timingCollector, LynxPageLoadListener lynxPageLoadListener, ThreadStrategyForRendering threadStrategyForRendering, BehaviorRegistry behaviorRegistry, LayoutTick layoutTick) {
        LynxUIOwner lynxUIOwner = this.mLynxUIOwner;
        if (lynxUIOwner == null) {
            return;
        }
        this.mTimingCollector = timingCollector;
        this.mPaintingContext = new PaintingContext(lynxUIOwner, threadStrategyForRendering.id());
        this.mShadowNodeOwner = new ShadowNodeOwner(lynxContext, behaviorRegistry, layoutTick);
        lynxContext.setShadowNodeOwner(this.mShadowNodeOwner);
    }
}
