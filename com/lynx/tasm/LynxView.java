package com.lynx.tasm;

import X.C0E4J;
import X.C0WNA;
import X.C0XNL;
import X.C1250440iXH;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C1534300pv7;
import X.InterfaceC2292721Ehv;
import X.ViewOnClickListenerC303160Bnj;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.security.processor.DouyinProvider;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.lynx.devtoolwrapper.LogBoxLogLevel;
import com.lynx.devtoolwrapper.LynxBaseInspectorOwner;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.jsbridge.JSModule;
import com.lynx.jsbridge.LynxModuleFactory;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.LynxConfigInfo;
import com.lynx.tasm.TimingHandler;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ILynxUIRenderer;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.behavior.KeyboardEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.herotransition.HeroTransitionManager;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper;
import com.lynx.tasm.core.VSyncMonitor;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import com.lynx.tasm.performance.TimingCollector;
import com.lynx.tasm.theme.LynxTheme;
import com.lynx.tasm.utils.CallStackUtil;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.lancet.lynx.LynxTeenSecLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import defpackage.v2;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes46.dex */
public class LynxView extends UIBody.UIBodyView {
    public static final Looper sMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
    public boolean mCanDispatchTouchEvent;
    public boolean mDispatchTouchEventToDev;
    public volatile boolean mHasReportedAccessFromNonUiThread;
    public boolean mIsAccessibilityDisabled;
    public KeyboardEvent mKeyboardEvent;
    public LynxTemplateRender mLynxTemplateRender;
    public ILynxUIRenderer mLynxUIRender;
    public String mUrl;

    public LynxPerfMetric forceGetPerf() {
        return null;
    }

    @Override // android.view.View
    public Object getTag() {
        return "lynxview";
    }

    public void loadTemplate(LynxLoadMeta lynxLoadMeta) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_loadTemplate(this, lynxLoadMeta);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_onDetachedFromWindow(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_LynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.UIBody.UIBodyView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_LynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void renderSSR(byte[] bArr, String str, Map map) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderSSR(this, bArr, str, map);
    }

    public void renderSSRUrl(String str, Map map) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderSSRUrl(this, str, map);
    }

    public void renderTemplate(byte[] bArr, TemplateData templateData) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplate(this, bArr, templateData);
    }

    public void renderTemplate(byte[] bArr, Map map) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplate(this, bArr, map);
    }

    public void renderTemplateBundle(TemplateBundle templateBundle, TemplateData templateData, String str) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateBundle(this, templateBundle, templateData, str);
    }

    public void renderTemplateUrl(String str, TemplateData templateData) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateUrl(this, str, templateData);
    }

    public void renderTemplateUrl(String str, String str2) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateUrl(this, str, str2);
    }

    public void renderTemplateUrl(String str, Map map) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateUrl(this, str, map);
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, TemplateData templateData, String str) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateWithBaseUrl(this, bArr, templateData, str);
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, String str, String str2) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateWithBaseUrl(this, bArr, str, str2);
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, Map map, String str) {
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateWithBaseUrl(this, bArr, map, str);
    }

    public KeyboardEvent getKeyboardEvent() {
        return this.mKeyboardEvent;
    }

    @Override // com.lynx.tasm.behavior.ui.UIBody.UIBodyView
    public boolean isAccessibilityDisabled() {
        return this.mIsAccessibilityDisabled;
    }

    public static LynxViewBuilder builder() {
        return new LynxViewBuilder();
    }

    public void attachEngineToUIThread() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.attachEngineToUIThread();
        }
    }

    public void detachEngineFromUIThread() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.detachEngineFromUIThread();
        }
    }

    public void syncFlush() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.syncFlush();
        }
    }

    public boolean enableAirStrictMode() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.enableAirStrictMode();
        }
        return false;
    }

    public boolean enableJSRuntime() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.enableJSRuntime();
        }
        return true;
    }

    public HashMap<String, Object> getAllTimingInfo() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.getAllTimingInfo();
        }
        return null;
    }

    public long getFirstMeasureTime() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return -1L;
        }
        return lynxTemplateRender.getFirstMeasureTime();
    }

    public LynxConfigInfo getLynxConfigInfo() {
        return new LynxConfigInfo.Builder().buildLynxConfigInfo();
    }

    public LynxContext getLynxContext() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.getLynxContext();
        }
        return null;
    }

    public UIGroup<UIBody.UIBodyView> getLynxUIRoot() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.getLynxRootUI();
    }

    public String getPageVersion() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return "";
        }
        return lynxTemplateRender.getPageVersion();
    }

    public String getRenderPhase() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.getRenderPhase();
        }
        return null;
    }

    public String getTemplateUrl() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.getTemplateUrl();
    }

    public ThreadStrategyForRendering getThreadStrategyForRendering() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.getThreadStrategyForRendering();
    }

    public ILynxUIRenderer lynxUIRenderer() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.lynxUIRenderer();
        }
        return null;
    }

    public void pauseRootLayoutAnimation() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.pauseRootLayoutAnimation();
    }

    public void reloadAndInit() {
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.onReloadAndInitUIThreadPart();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    public void resumeRootLayoutAnimation() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.resumeRootLayoutAnimation();
    }

    public void startLynxRuntime() {
        checkAccessFromNonUiThread("startLynxRuntime");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.startLynxRuntime();
    }

    public LynxBaseInspectorOwner getBaseInspectorOwner() {
        LynxDevtool devTool;
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null && (devTool = lynxTemplateRender.getDevTool()) != null) {
            return devTool.LJFF();
        }
        return null;
    }

    public LynxTheme getTheme() {
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null) {
            LynxFeatureCounter.count(74, lynxContext.getInstanceId());
        }
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.getTheme();
    }

    public void com_lynx_tasm_LynxView__onDetachedFromWindow$___twin___() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetachedFromWindow:");
        sb.append(hashCode());
        LLog.i("Lynx", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.onDetachedFromWindow();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachedToWindow:");
        sb.append(hashCode());
        LLog.i("Lynx", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.onAttachedToWindow();
        }
    }

    public void onEnterBackground() {
        checkAccessFromNonUiThread("onEnterBackground");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterBackground");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.onEnterBackground();
        }
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.onEnterBackground();
        }
    }

    public void onEnterForeground() {
        checkAccessFromNonUiThread("onEnterForeground");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterForeground ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.onEnterForeground();
        }
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null) {
            iLynxUIRendererLynxUIRenderer.onEnterForeground();
        }
    }

    public void processRender() {
        checkAccessFromNonUiThread("processRender");
        if (this.mLynxTemplateRender == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxView call processRender in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        this.mLynxTemplateRender.processRender();
    }

    public void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynxview destroy ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        TraceEvent.beginSection("DestroyLynxView");
        if (this.mKeyboardEvent.isStart()) {
            this.mKeyboardEvent.stop();
        }
        if (this.mLynxTemplateRender != null) {
            HeroTransitionManager.inst().onLynxViewDestroy(this);
            this.mLynxTemplateRender.onDetachedFromWindow();
            this.mLynxTemplateRender.destroy();
            this.mLynxTemplateRender = null;
        }
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mA11yWrapper;
        if (lynxAccessibilityWrapper != null) {
            lynxAccessibilityWrapper.onDestroy();
        }
        TraceEvent.endSection("DestroyLynxView");
    }

    public LynxView(Context context) {
        super(context);
        this.mDispatchTouchEventToDev = true;
    }

    public void addLynxViewClientV2(LynxViewClientV2 lynxViewClientV2) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.addLynxViewClientV2(lynxViewClientV2);
        }
    }

    public void addRuntimeLifecycleListener(InterfaceC2292721Ehv interfaceC2292721Ehv) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.addRuntimeLifecycleListener(interfaceC2292721Ehv);
        }
    }

    public void reloadTemplate(TemplateData templateData) {
        reloadTemplate(templateData, null);
    }

    public void removeLynxViewClientV2(LynxViewClientV2 lynxViewClientV2) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.removeLynxViewClientV2(lynxViewClientV2);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIBody.UIBodyView
    public void setAttachLynxPageUICallback(UIBody.UIBodyView.attachLynxPageUICallback attachlynxpageuicallback) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.setAttachLynxPageUICallback(attachlynxpageuicallback);
        }
    }

    public void setFluencyTracerEnabled(LynxBooleanOption lynxBooleanOption) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.setFluencyTracerEnabled(lynxBooleanOption);
        }
    }

    public void updateData(Map<String, Object> map) {
        updateData(map, (String) null);
    }

    public void updateGlobalProps(Map<String, Object> map) {
        updateGlobalProps(TemplateData.fromMap(map));
    }

    public static LynxViewBuilder builder(Context context) {
        return new LynxViewBuilder();
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_onDetachedFromWindow(LynxView lynxView) {
        C1250440iXH.LIZJ.removePageContainer(lynxView);
        lynxView.com_lynx_tasm_LynxView__onDetachedFromWindow$___twin___();
    }

    public void addLynxViewClient(LynxViewClient lynxViewClient) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.addLynxViewClient(lynxViewClient);
    }

    @Override // com.lynx.tasm.behavior.ui.UIBody.UIBodyView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.onRootViewDraw(canvas);
        }
    }

    public LynxBaseUI findUIByIdSelector(String str) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.findUIByIdSelector(str);
    }

    public LynxBaseUI findUIByIndex(int i) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.findUIByIndex(i);
        }
        return null;
    }

    public LynxBaseUI findUIByName(String str) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.findUIByName(str);
    }

    public View findViewByIdSelector(String str) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.findViewByIdSelector(str);
    }

    public View findViewByName(String str) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.findViewByName(str);
    }

    public void getCurrentData(LynxGetDataCallback lynxGetDataCallback) {
        checkAccessFromNonUiThread("getCurrentData");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.getCurrentData(lynxGetDataCallback);
    }

    public JSModule getJSModule(String str) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return null;
        }
        return lynxTemplateRender.getJSModule(str);
    }

    public void putParamsForReportingEvents(Map<String, Object> map) {
        LynxTemplateRender lynxTemplateRender;
        if (map != null && (lynxTemplateRender = this.mLynxTemplateRender) != null) {
            lynxTemplateRender.putExtraParamsForReportingEvents(map);
        }
    }

    public void removeLynxViewClient(LynxViewClient lynxViewClient) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.removeLynxViewClient(lynxViewClient);
    }

    public void runOnTasmThread(Runnable runnable) {
        checkAccessFromNonUiThread("runOnTasmThread");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.runOnTasmThread(runnable);
    }

    public void setAsyncImageInterceptor(ImageInterceptor imageInterceptor) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.setAsyncImageInterceptor(imageInterceptor);
    }

    public void setEnableUIFlush(boolean z) {
        checkAccessFromNonUiThread("setEnableUIFlush");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.setEnableUIFlush(z);
    }

    public void setExtraTiming(TimingHandler.ExtraTimingInfo extraTimingInfo) {
        LynxTemplateRender lynxTemplateRender;
        if (extraTimingInfo != null && (lynxTemplateRender = this.mLynxTemplateRender) != null) {
            lynxTemplateRender.setExtraTiming(extraTimingInfo);
        }
    }

    public void setGlobalProps(TemplateData templateData) {
        checkAccessFromNonUiThread("setGlobalProps");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.updateGlobalProps(templateData);
    }

    public void setImageInterceptor(ImageInterceptor imageInterceptor) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.setImageInterceptor(imageInterceptor);
    }

    public void setLongTaskMonitorEnabled(LynxBooleanOption lynxBooleanOption) {
        this.mLynxTemplateRender.setLongTaskMonitorEnabled(lynxBooleanOption);
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null) {
            lynxContext.setLongTaskMonitorEnabled(lynxBooleanOption);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        boolean z;
        if (onClickListener == null) {
            z = true;
        } else {
            z = false;
        }
        setFocusableInTouchMode(z);
        INVOKESPECIAL_com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener(this, onClickListener);
    }

    public void updateData(String str) {
        updateData(str, (String) null);
    }

    public void updateGlobalProps(TemplateData templateData) {
        checkAccessFromNonUiThread("updateGlobalProps");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.updateGlobalProps(templateData);
    }

    public void updateMetaData(LynxUpdateMeta lynxUpdateMeta) {
        checkAccessFromNonUiThread("updateMetaData");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null && lynxUpdateMeta != null) {
            lynxTemplateRender.updateMetaData(lynxUpdateMeta);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIBody.UIBodyView, com.lynx.tasm.behavior.ui.IDrawChildHook.IDrawChildHookBinding
    public void bindDrawChildHook(IDrawChildHook iDrawChildHook) {
        if (lynxUIRenderer() != null && lynxUIRenderer().disableBindDrawChildHook()) {
            return;
        }
        super.bindDrawChildHook(iDrawChildHook);
    }

    public Map<String, Object> getPageDataByKey(String[] strArr) {
        checkAccessFromNonUiThread("getPageDataByKey");
        if (strArr != null && strArr.length != 0) {
            LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
            if (lynxTemplateRender == null) {
                return null;
            }
            return lynxTemplateRender.getPageDataByKey(strArr);
        }
        LLog.i("LynxView", "getPageDataByKey called with empty keys.");
        return null;
    }

    public void setGlobalProps(Map<String, Object> map) {
        checkAccessFromNonUiThread("setGlobalProps");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.updateGlobalProps(TemplateData.fromMap(map));
    }

    public void setTheme(LynxTheme lynxTheme) {
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null) {
            LynxFeatureCounter.count(73, lynxContext.getInstanceId());
        }
        checkAccessFromNonUiThread("setTheme");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.setTheme(lynxTheme);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        LynxTemplateRender lynxTemplateRender;
        if (lynxUIRenderer() != null && lynxUIRenderer().needHandleDispatchKeyEvent()) {
            boolean zDispatchKeyEvent = lynxUIRenderer().dispatchKeyEvent(keyEvent);
            if (zDispatchKeyEvent && (lynxTemplateRender = this.mLynxTemplateRender) != null) {
                lynxTemplateRender.onDispatchInputEvent(keyEvent);
            }
            return zDispatchKeyEvent;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void preloadDynamicComponents(String[] strArr) {
        checkAccessFromNonUiThread("preloadDynamicComponents");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload lazy bundles: ");
        sb.append(TextUtils.join(", ", strArr));
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null && strArr != null && strArr.length != 0) {
            lynxTemplateRender.preloadLazyBundles(strArr);
        }
    }

    public void resetData(TemplateData templateData) {
        checkAccessFromNonUiThread("resetData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetData with json in ");
        sb.append(templateData.toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.resetData(templateData);
    }

    public void setTheme(ByteBuffer byteBuffer) {
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null) {
            LynxFeatureCounter.count(73, lynxContext.getInstanceId());
        }
        checkAccessFromNonUiThread("setTheme");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null && byteBuffer != null) {
            lynxTemplateRender.setTheme(byteBuffer);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVisibility:");
        sb.append(hashCode());
        sb.append(" ");
        sb.append(i);
        LLog.i("Lynx", StringBuilderCache.release(sb));
    }

    public void updateFontScacle(float f) {
        int instanceId;
        checkAccessFromNonUiThread("updateFontScale");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null && lynxTemplateRender.getLynxContext() != null) {
            instanceId = this.mLynxTemplateRender.getLynxContext().getInstanceId();
        } else {
            instanceId = -1;
        }
        LynxFeatureCounter.count(68, instanceId);
        LynxTemplateRender lynxTemplateRender2 = this.mLynxTemplateRender;
        if (lynxTemplateRender2 == null) {
            return;
        }
        lynxTemplateRender2.updateFontScale(f);
    }

    public void updateFontScale(float f) {
        int instanceId;
        checkAccessFromNonUiThread("updateFontScale");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null && lynxTemplateRender.getLynxContext() != null) {
            instanceId = this.mLynxTemplateRender.getLynxContext().getInstanceId();
        } else {
            instanceId = -1;
        }
        LynxFeatureCounter.count(68, instanceId);
        LynxTemplateRender lynxTemplateRender2 = this.mLynxTemplateRender;
        if (lynxTemplateRender2 == null) {
            return;
        }
        lynxTemplateRender2.updateFontScale(f);
    }

    private void checkAccessFromNonUiThread(String str) {
        int iId;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && lynxContext.enableEventReporter() && LynxEnv.inst().enableCheckAccessFromNonUIThread() && !this.mHasReportedAccessFromNonUiThread && sMainLooper != Looper.myLooper() && !TextUtils.isEmpty(this.mUrl)) {
            this.mHasReportedAccessFromNonUiThread = true;
            HashMap map = new HashMap();
            map.put("url", this.mUrl);
            if (getThreadStrategyForRendering() != null) {
                iId = getThreadStrategyForRendering().id();
            } else {
                iId = -1;
            }
            map.put("thread_mode", Integer.valueOf(iId));
            map.put("lynx_sdk_version", LynxEnv.inst().getLynxVersion());
            map.put("method", str);
            LynxEventReporter.onEvent("lynxsdk_access_lynxview_from_non_ui_thread", map, -1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e A[PHI: r1
      0x003e: PHI (r1v7 int) = (r1v4 int), (r1v8 int) binds: [B:30:0x0064, B:22:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067 A[PHI: r1
      0x0067: PHI (r1v5 int) = (r1v4 int), (r1v7 int) binds: [B:30:0x0064, B:24:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void com_lynx_tasm_LynxView__loadTemplate$___twin___(com.lynx.tasm.LynxLoadMeta r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            boolean r0 = r5.isLayoutRequested()
            if (r0 == 0) goto L45
            com.lynx.tasm.LynxLoadMode r1 = com.lynx.tasm.LynxLoadMode.PRE_PAINTING
            com.lynx.tasm.LynxLoadMode r0 = r6.getLoadMode()
            if (r1 != r0) goto L45
            int r0 = r5.getChildCount()
            if (r0 <= 0) goto L1a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(r5)
        L1a:
            android.view.ViewGroup$LayoutParams r4 = r5.getLayoutParams()
            r3 = 0
            if (r4 == 0) goto L6b
            int r0 = r4.width
            if (r0 < 0) goto L6b
        L25:
            r2 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            if (r4 == 0) goto L69
            int r0 = r4.height
            if (r0 < 0) goto L69
        L31:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            r5.measure(r1, r0)
            if (r4 == 0) goto L63
            int r1 = r4.width
            if (r1 < 0) goto L63
        L3e:
            int r0 = r4.height
            if (r0 < 0) goto L67
        L42:
            r5.layout(r3, r3, r1, r0)
        L45:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadTemplate with LynxLoadMeta in "
            r1.append(r0)
            java.lang.String r0 = r5.toString()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LynxView"
            com.lynx.tasm.base.LLog.i(r0, r1)
            com.lynx.tasm.LynxTemplateRender r0 = r5.mLynxTemplateRender
            if (r0 != 0) goto L6d
            return
        L63:
            r1 = 0
            if (r4 == 0) goto L67
            goto L3e
        L67:
            r0 = 0
            goto L42
        L69:
            r0 = 0
            goto L31
        L6b:
            r0 = 0
            goto L25
        L6d:
            r0.loadTemplate(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.LynxView.com_lynx_tasm_LynxView__loadTemplate$___twin___(com.lynx.tasm.LynxLoadMeta):void");
    }

    public boolean com_lynx_tasm_LynxView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxView onInterceptTouchEvent, this: ");
            sb.append(hashCode());
            LLog.i("Lynx", StringBuilderCache.release(sb));
            if (isChildLynxPageUI()) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
            if (lynxTemplateRender != null && this.mCanDispatchTouchEvent) {
                lynxTemplateRender.onInterceptTouchEvent(motionEvent);
            }
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Throwable th) {
            if (this.mLynxTemplateRender != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("An exception occurred during onInterceptTouchEvent(): ");
                sb2.append(th.getMessage());
                LynxError lynxError = new LynxError(109900, StringBuilderCache.release(sb2), "This error is caught by native, please ask Lynx for help", "error");
                lynxError.setCallStack(CallStackUtil.getStackTraceStringTrimmed(th));
                this.mLynxTemplateRender.onErrorOccurred(lynxError);
                return false;
            }
            return false;
        }
    }

    public boolean com_lynx_tasm_LynxView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxView onTouchEvent, this: ");
            sb.append(hashCode());
            LLog.i("Lynx", StringBuilderCache.release(sb));
            if (isChildLynxPageUI()) {
                return super.onTouchEvent(motionEvent);
            }
            LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
            if (lynxTemplateRender != null) {
                if (this.mCanDispatchTouchEvent) {
                    lynxTemplateRender.onTouchEvent(motionEvent);
                }
                if (!this.mLynxTemplateRender.blockNativeEvent(motionEvent) || getParent() == null) {
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                return true;
            }
            return true;
        } catch (Throwable th) {
            if (this.mLynxTemplateRender != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("An exception occurred during onTouchEvent(): ");
                sb2.append(th.getMessage());
                LynxError lynxError = new LynxError(109900, StringBuilderCache.release(sb2), "This error is caught by native, please ask Lynx for help", "error");
                lynxError.setCallStack(CallStackUtil.getStackTraceStringTrimmed(th));
                this.mLynxTemplateRender.onErrorOccurred(lynxError);
                return false;
            }
            return false;
        }
    }

    public void initWithLynxViewBuilder(LynxViewBuilder lynxViewBuilder) {
        ILynxUIRenderer iLynxUIRendererCreateLynxUIRender = lynxViewBuilder.uiRenderCreator.createLynxUIRender();
        this.mLynxUIRender = iLynxUIRendererCreateLynxUIRender;
        lynxViewBuilder.threadStrategy = iLynxUIRendererCreateLynxUIRender.getSupportedThreadStrategy(lynxViewBuilder.threadStrategy);
        if (lynxViewBuilder.lynxBackgroundRuntime != null) {
            initLynxViewWithRuntime(getContext(), lynxViewBuilder);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new lynxview detail ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        this.mLynxUIRender.onInitLynxView(this, getContext(), lynxViewBuilder.lynxRuntimeOptions.getLynxGroup());
        initialize(getContext(), lynxViewBuilder);
    }

    public void setExtraTiming(Map<String, Long> map) {
        if (map != null && this.mLynxTemplateRender != null) {
            TimingHandler.ExtraTimingInfo extraTimingInfo = new TimingHandler.ExtraTimingInfo();
            if (map.containsKey("open_time")) {
                extraTimingInfo.mOpenTime = map.get("open_time").longValue();
            }
            if (map.containsKey("container_init_start")) {
                extraTimingInfo.mContainerInitStart = map.get("container_init_start").longValue();
            }
            if (map.containsKey("container_init_end")) {
                extraTimingInfo.mContainerInitEnd = map.get("container_init_end").longValue();
            }
            if (map.containsKey("prepare_template_start")) {
                extraTimingInfo.mPrepareTemplateStart = map.get("prepare_template_start").longValue();
            }
            if (map.containsKey("prepare_template_end")) {
                extraTimingInfo.mPrepareTemplateEnd = map.get("prepare_template_end").longValue();
            }
            this.mLynxTemplateRender.setExtraTiming(extraTimingInfo);
        }
    }

    public void updateData(TemplateData templateData) {
        checkAccessFromNonUiThread("updateData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData with data in ");
        sb.append(templateData.toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.updateData(templateData);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxView dispatchTouchEvent, this: ");
            sb.append(hashCode());
            sb.append(", touch: ");
            sb.append(motionEvent.getActionMasked());
            LLog.i("Lynx", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            if (this.mLynxTemplateRender != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("An exception occurred during dispatchTouchEvent(): ");
                sb2.append(th.getMessage());
                LynxError lynxError = new LynxError(109900, StringBuilderCache.release(sb2), "This error is caught by native, please ask Lynx for help", "error");
                lynxError.setCallStack(CallStackUtil.getStackTraceStringTrimmed(th));
                this.mLynxTemplateRender.onErrorOccurred(lynxError);
            }
        }
        if (this.mLynxTemplateRender == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null && iLynxUIRendererLynxUIRenderer.shouldInvokeNativeViewMethod()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (isChildLynxPageUI()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (LynxEnv.inst().isHighlightTouchEnabled()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("LynxView: dispatch touch for lynx ");
                sb3.append(hashCode());
                sb3.append(", touch ");
                sb3.append(action);
                showMessageOnConsole(StringBuilderCache.release(sb3), LogBoxLogLevel.Info.ordinal());
            }
            this.mCanDispatchTouchEvent = true;
        }
        if (this.mCanDispatchTouchEvent) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            zDispatchTouchEvent = this.mLynxTemplateRender.dispatchTouchEvent(motionEvent);
            motionEvent.setLocation(x, y);
            if (zDispatchTouchEvent && this.mLynxTemplateRender.blockNativeEvent(motionEvent) && getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else {
            zDispatchTouchEvent = false;
        }
        if (action == 1 || action == 3) {
            if (LynxEnv.inst().isHighlightTouchEnabled()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("LynxView: dispatch touch for lynx ");
                sb4.append(hashCode());
                sb4.append(", touch ");
                sb4.append(action);
                showMessageOnConsole(StringBuilderCache.release(sb4), LogBoxLogLevel.Info.ordinal());
            }
            this.mCanDispatchTouchEvent = false;
        }
        if (zDispatchTouchEvent) {
            if (this.mDispatchTouchEventToDev) {
                this.mLynxTemplateRender.onDispatchInputEvent(motionEvent);
            }
            if (this.mLynxTemplateRender.consumeSlideEvent(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public void innerSetMeasuredDimension(int i, int i2) {
        setMeasuredDimension(i, i2);
    }

    public void setEnableUserCodeCache(boolean z, String str) {
        setEnableUserBytecode(z, str);
    }

    public void setEnableUserBytecode(boolean z, String str) {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.setEnableBytecode(z, str);
        }
    }

    public LynxView(Context context, LynxViewBuilder lynxViewBuilder) {
        super(context);
        this.mDispatchTouchEventToDev = true;
        initWithLynxViewBuilder(lynxViewBuilder);
    }

    public static void INVOKESPECIAL_com_lynx_tasm_LynxView_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(UIBody.UIBodyView uIBodyView, View.OnClickListener onClickListener) {
        if (onClickListener != null && C1254720ieB.LIZIZ) {
            onClickListener = new ViewOnClickListenerC303160Bnj(onClickListener);
        }
        super.setOnClickListener(onClickListener);
    }

    private void showMessageOnConsole(String str, int i) {
        LynxBaseInspectorOwner baseInspectorOwner = getBaseInspectorOwner();
        if (baseInspectorOwner == null) {
            return;
        }
        baseInspectorOwner.showMessageOnConsole(str, i);
    }

    public void getSessionStorageItem(String str, PlatformCallBack platformCallBack) {
        checkAccessFromNonUiThread("getSessionStorageItem");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.getSessionStorageItem(str, platformCallBack);
        }
    }

    public void setSessionStorageItem(String str, TemplateData templateData) {
        LynxTemplateRender lynxTemplateRender;
        checkAccessFromNonUiThread("setSessionStorageItem");
        if (templateData != null && (lynxTemplateRender = this.mLynxTemplateRender) != null) {
            lynxTemplateRender.setSessionStorageItem(str, templateData);
        }
    }

    public void setTimingCollector(TimingCollector timingCollector, ILynxUIRenderer iLynxUIRenderer) {
        if (timingCollector == null) {
            return;
        }
        if (iLynxUIRenderer != null && !iLynxUIRenderer.enableTimingCollector()) {
            return;
        }
        super.setTimingCollector(timingCollector);
    }

    public void triggerEventBus(String str, List<Object> list) {
        checkAccessFromNonUiThread("triggerEventBus");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.triggerEventBus(str, list);
    }

    public void unsubscribeSessionStorage(String str, double d) {
        checkAccessFromNonUiThread("removeGlobalSharedDataListener");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            lynxTemplateRender.unsubscribeSessionStorage(str, d);
        }
    }

    public void updateViewport(int i, int i2) {
        checkAccessFromNonUiThread("updateViewport");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.updateViewport(i, i2);
    }

    public LynxView(Context context, ILynxEngine iLynxEngine) {
        super(context);
        this.mDispatchTouchEventToDev = true;
        this.mLynxTemplateRender = (LynxTemplateRender) iLynxEngine;
        initialize(context, null);
    }

    public static void INVOKESPECIAL_com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener(UIBody.UIBodyView uIBodyView, View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            onClickListener = new AdViewOnClickDelegate(onClickListener);
        }
        INVOKESPECIAL_com_lynx_tasm_LynxView_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(uIBodyView, onClickListener);
    }

    public static void INVOKESPECIAL_com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener(UIBody.UIBodyView uIBodyView, View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(uIBodyView, onClickListener);
        }
        INVOKESPECIAL_com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener(uIBodyView, onClickListener);
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_loadTemplate(LynxView lynxView, LynxLoadMeta lynxLoadMeta) {
        lynxView.com_lynx_tasm_LynxView__loadTemplate$___twin___(lynxLoadMeta);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            String url = lynxLoadMeta.getUrl();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, url);
        }
    }

    private void initLynxTemplateRender(Context context, LynxViewBuilder lynxViewBuilder) {
        if (this.mLynxTemplateRender != null) {
            this.mLynxTemplateRender.attachLynxView(this);
        } else {
            this.mIsAccessibilityDisabled = this.mLynxUIRender.isAccessibilityDisabled();
            this.mLynxTemplateRender = new LynxTemplateRender(context, this, lynxViewBuilder);
        }
    }

    public void com_lynx_tasm_LynxView__renderSSRUrl$___twin___(String str, Map<String, Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderSSRUrl ");
        sb.append(str);
        LLog.d("LynxView", StringBuilderCache.release(sb));
        this.mUrl = str;
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderSSRUrl(str, map);
    }

    public boolean registerDynamicComponent(String str, TemplateBundle templateBundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register lazy bundle with TemplateBundle: ");
        sb.append(str);
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return false;
        }
        return lynxTemplateRender.registerLazyBundle(str, templateBundle);
    }

    public void renderSSRUrl(String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderSSRUrl ");
        sb.append(str);
        LLog.d("LynxView", StringBuilderCache.release(sb));
        this.mUrl = str;
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderSSRUrl(str, templateData);
    }

    public double subscribeSessionStorage(String str, PlatformCallBack platformCallBack) {
        checkAccessFromNonUiThread("subscribeSessionStorage");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.subscribeSessionStorage(str, platformCallBack);
        }
        return -1.0d;
    }

    public void updateScreenMetrics(int i, int i2) {
        checkAccessFromNonUiThread("updateScreenMetrics");
        if (this.mLynxTemplateRender == null) {
            return;
        }
        DisplayMetricsHolder.updateDisplayMetrics(i, i2);
        this.mLynxTemplateRender.updateScreenMetrics(i, i2);
    }

    public LynxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDispatchTouchEventToDev = true;
    }

    public static void INVOKESPECIAL_com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener(UIBody.UIBodyView uIBodyView, View.OnClickListener onClickListener) {
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(uIBodyView, onClickListener);
        }
        INVOKESPECIAL_com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener(uIBodyView, onClickListener);
    }

    public static boolean com_lynx_tasm_LynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(LynxView lynxView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(lynxView.com_lynx_tasm_LynxView__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, lynxView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_lynx_tasm_LynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LynxView lynxView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(lynxView.com_lynx_tasm_LynxView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, lynxView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void initialize(Context context, LynxViewBuilder lynxViewBuilder) {
        setFocusableInTouchMode(true);
        if (!LynxEnv.inst().enableFreshRateOpt()) {
            VSyncMonitor.setCurrentWindowManager((WindowManager) context.getSystemService("window"));
        }
        VSyncMonitor.initUIThreadChoreographer();
        initLynxTemplateRender(context, lynxViewBuilder);
        this.mKeyboardEvent = new KeyboardEvent(getLynxContext());
    }

    public void com_lynx_tasm_LynxView__renderTemplate$___twin___(byte[] bArr, Map<String, Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplate with init data in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderTemplate(bArr, map);
    }

    public void com_lynx_tasm_LynxView__renderTemplateUrl$___twin___(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateUrl ");
        sb.append(str);
        sb.append("with jsonData in");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        this.mUrl = str;
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderTemplateUrl(str, str2);
    }

    public void processLayout(String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processLayout ");
        sb.append(str);
        sb.append("with templateData in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.processLayout(str, templateData);
    }

    public void processLayoutWithSSRUrl(String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processLayoutWithSSRUrl in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.processLayoutWithSSRUrl(str, templateData);
    }

    public void reloadTemplate(TemplateData templateData, TemplateData templateData2) {
        checkAccessFromNonUiThread("reloadTemplate");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reloadTemplate with data: ");
        sb.append(String.valueOf(templateData));
        sb.append(", with globalProps:");
        sb.append(String.valueOf(templateData2));
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.reloadTemplate(templateData, templateData2);
    }

    public void sendGlobalEventToLepus(String str, List<Object> list) {
        if (LynxEnv.inst().isHighlightTouchEnabled()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxView: send global event ");
            sb.append(str);
            sb.append(" to lepus for lynx ");
            sb.append(hashCode());
            showMessageOnConsole(StringBuilderCache.release(sb), LogBoxLogLevel.Info.ordinal());
        }
        checkAccessFromNonUiThread("sendGlobalEventToLepus");
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.sendGlobalEventToLepus(str, list);
    }

    public void ssrHydrateUrl(String str, Map<String, Object> map) {
        if (map != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ssrHydrateUrl  ");
            sb.append(str);
            sb.append(" with data in ");
            sb.append(map.toString());
            LLog.d("LynxView", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ssrHydrateUrl  ");
            sb2.append(str);
            LLog.d("LynxView", StringBuilderCache.release(sb2));
        }
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.ssrHydrateUrl(str, map);
    }

    public void updateData(String str, String str2) {
        checkAccessFromNonUiThread("updateData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData with json in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.updateData(str, str2);
    }

    public void com_lynx_tasm_LynxView__renderTemplate$___twin___(byte[] bArr, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplate with templateData in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderTemplate(bArr, templateData);
    }

    public void com_lynx_tasm_LynxView__renderTemplateUrl$___twin___(String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateUrl ");
        sb.append(str);
        sb.append("with templateData in");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        this.mUrl = str;
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderTemplateUrl(str, templateData);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMeasure:");
        sb.append(hashCode());
        sb.append(", width");
        sb.append(View.MeasureSpec.toString(i));
        sb.append(", height");
        sb.append(View.MeasureSpec.toString(i2));
        LLog.d("Lynx", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            super.onMeasure(i, i2);
            return;
        }
        lynxTemplateRender.onMeasure(i, i2);
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null && iLynxUIRendererLynxUIRenderer.shouldInvokeNativeViewMethod()) {
            super.onMeasure(i, i2);
        }
    }

    public void sendGlobalEvent(String str, JavaOnlyArray javaOnlyArray) {
        if (LynxEnv.inst().isHighlightTouchEnabled()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxView: send global event ");
            sb.append(str);
            sb.append(" for lynx ");
            sb.append(hashCode());
            showMessageOnConsole(StringBuilderCache.release(sb), LogBoxLogLevel.Info.ordinal());
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LynxView sendGlobalEvent ");
        sb2.append(str);
        sb2.append(" with this: ");
        sb2.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb2));
        if (this.mLynxTemplateRender == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("LynxVew sendGlobalEvent failed since mLynxTemplateRender is null with this: ");
            sb3.append(toString());
            LLog.e("LynxView", StringBuilderCache.release(sb3));
            return;
        }
        if (enableAirStrictMode()) {
            triggerEventBus(str, javaOnlyArray);
        } else {
            this.mLynxTemplateRender.sendGlobalEvent(str, javaOnlyArray);
        }
    }

    public void ssrHydrateUrl(String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ssrHydrateUrl  ");
        sb.append(str);
        sb.append(" with data in ");
        sb.append(templateData.toString());
        LLog.d("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.ssrHydrateUrl(str, templateData);
    }

    public void updateData(Map<String, Object> map, String str) {
        checkAccessFromNonUiThread("updateData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData with map in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.updateData(map, str);
    }

    private void initLynxViewWithRuntime(Context context, LynxViewBuilder lynxViewBuilder) {
        LynxBackgroundRuntime lynxBackgroundRuntime = lynxViewBuilder.lynxBackgroundRuntime;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init LynxView with runtime, ");
        sb.append(lynxBackgroundRuntime);
        LLog.w("LynxView", StringBuilderCache.release(sb));
        if (lynxBackgroundRuntime.attachToLynxView()) {
            LynxModuleFactory moduleFactory = lynxBackgroundRuntime.getModuleFactory();
            List<C1534300pv7> wrappers = lynxViewBuilder.lynxRuntimeOptions.getWrappers();
            moduleFactory.getClass();
            if (wrappers != null && wrappers.size() != 0) {
                for (C1534300pv7 c1534300pv7 : wrappers) {
                    String strLIZIZ = c1534300pv7.LIZIZ();
                    if (moduleFactory.LIZ.containsKey(strLIZIZ)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Duplicated LynxModule For Name: ");
                        sb2.append(strLIZIZ);
                        sb2.append(", will be ignored");
                        LLog.w("LynxModuleFactory", StringBuilderCache.release(sb2));
                    }
                    moduleFactory.LIZ.putIfAbsent(strLIZIZ, c1534300pv7);
                }
            }
            lynxViewBuilder.lynxRuntimeOptions.merge(lynxBackgroundRuntime.getLynxRuntimeOptions());
            initialize(context, lynxViewBuilder);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Build LynxView using an used LynxBackgroundRuntime: ");
        sb3.append(lynxBackgroundRuntime);
        throw new RuntimeException(StringBuilderCache.release(sb3));
    }

    public void com_lynx_tasm_LynxView__renderTemplateUrl$___twin___(String str, Map<String, Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateUrl ");
        sb.append(str);
        sb.append("with Map in");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        this.mUrl = str;
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderTemplateUrl(str, map);
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateUrl(LynxView lynxView, String str, String str2) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(lynxView).loadNewUrl(str);
        }
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateUrl(lynxView, str, str2);
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateUrl(LynxView lynxView, String str, TemplateData templateData) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(lynxView).loadNewUrl(str);
        }
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateUrl(lynxView, str, templateData);
    }

    public void com_lynx_tasm_LynxView__renderSSR$___twin___(byte[] bArr, String str, Map<String, Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderSSR ");
        sb.append(str);
        LLog.d("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderSSR(bArr, str, map);
    }

    public void renderSSR(byte[] bArr, String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderSSR ");
        sb.append(str);
        LLog.d("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderSSR(bArr, str, templateData);
    }

    public static void com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateUrl(LynxView lynxView, String str, Map map) {
        if (C0WNA.LIZ().LIZLLL()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateUrl$___twin___(str, (Map<String, Object>) map);
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ(lynxView, str);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateUrl$___twin___((String) pairLIZ.getFirst(), (Map<String, Object>) map);
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderSSRUrl(LynxView lynxView, String str, Map map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderSSRUrl: ");
        sb.append(str);
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderSSRUrl")) {
            lynxView.com_lynx_tasm_LynxView__renderSSRUrl$___twin___(str, map);
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplate(LynxView lynxView, byte[] bArr, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplate2: ");
        sb.append(lynxView.getTemplateUrl());
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(lynxView.getTemplateUrl(), "renderTemplate2")) {
            lynxView.com_lynx_tasm_LynxView__renderTemplate$___twin___(bArr, templateData);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            String templateUrl = lynxView.getTemplateUrl();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, templateUrl);
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateUrl(LynxView lynxView, String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateUrl1: ");
        sb.append(str);
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateUrl1")) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateUrl$___twin___(str, templateData);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateUrl(LynxView lynxView, String str, Map map) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(lynxView).loadNewUrl(str);
        }
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateUrl(lynxView, str, map);
    }

    public void com_lynx_tasm_LynxView__renderTemplateBundle$___twin___(TemplateBundle templateBundle, TemplateData templateData, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateBundle with templateData in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderTemplateBundle(templateBundle, templateData, str);
    }

    public void com_lynx_tasm_LynxView__renderTemplateWithBaseUrl$___twin___(byte[] bArr, Map<String, Object> map, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateWithBaseUrl ");
        sb.append(str);
        sb.append("with map in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        this.mUrl = str;
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderTemplateWithBaseUrl(bArr, map, str);
    }

    public void processLayoutWithTemplateBundle(TemplateBundle templateBundle, TemplateData templateData, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processLayoutWithTemplateBundle in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.processLayoutWithTemplateBundle(templateBundle, templateData, str);
    }

    public void ssrHydrate(byte[] bArr, String str, TemplateData templateData) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ssrHydrate ");
        sb.append(str);
        if (templateData == null) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" with data in ");
            sb2.append(templateData.toString());
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        LLog.d("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.ssrHydrateWithBaseUrl(bArr, templateData, str);
    }

    public static void com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateUrl(LynxView lynxView, String str, String str2) {
        if (C0WNA.LIZ().LIZLLL()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateUrl$___twin___(str, str2);
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ(lynxView, str);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateUrl$___twin___((String) pairLIZ.getFirst(), str2);
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplate(LynxView lynxView, byte[] bArr, Map map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplate1: ");
        sb.append(lynxView.getTemplateUrl());
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(lynxView.getTemplateUrl(), "renderTemplate1")) {
            lynxView.com_lynx_tasm_LynxView__renderTemplate$___twin___(bArr, (Map<String, Object>) map);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            String templateUrl = lynxView.getTemplateUrl();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, templateUrl);
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateUrl(LynxView lynxView, String str, Map map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateUrl3: ");
        sb.append(str);
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateUrl3")) {
            com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateUrl(lynxView, str, map);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public void com_lynx_tasm_LynxView__renderTemplateWithBaseUrl$___twin___(byte[] bArr, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateWithBaseUrl ");
        sb.append(str2);
        sb.append("with string data in");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        this.mUrl = str2;
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderTemplateWithBaseUrl(bArr, str, str2);
    }

    public void ssrHydrate(byte[] bArr, String str, Map<String, Object> map) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ssrHydrate ");
        sb.append(str);
        if (map == null) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" with data in ");
            sb2.append(map.toString());
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        LLog.d("LynxView", StringBuilderCache.release(sb));
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.ssrHydrateWithBaseUrl(bArr, map, str);
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateUrl(LynxView lynxView, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateUrl2: ");
        sb.append(str);
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateUrl2")) {
            com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateUrl(lynxView, str, str2);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public void com_lynx_tasm_LynxView__renderTemplateWithBaseUrl$___twin___(byte[] bArr, TemplateData templateData, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateWithBaseUrl ");
        sb.append(str);
        sb.append("with templateData in ");
        sb.append(toString());
        LLog.i("LynxView", StringBuilderCache.release(sb));
        this.mUrl = str;
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender == null) {
            return;
        }
        lynxTemplateRender.renderTemplateWithBaseUrl(bArr, templateData, str);
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateWithBaseUrl(LynxView lynxView, byte[] bArr, String str, String str2) {
        if (str2 != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(lynxView).loadNewUrl(str2);
        }
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateWithBaseUrl(lynxView, bArr, str, str2);
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateWithBaseUrl(LynxView lynxView, byte[] bArr, TemplateData templateData, String str) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(lynxView).loadNewUrl(str);
        }
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateWithBaseUrl(lynxView, bArr, templateData, str);
    }

    public static void com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateWithBaseUrl(LynxView lynxView, byte[] bArr, Map map, String str) {
        if (C0WNA.LIZ().LIZLLL()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateWithBaseUrl$___twin___(bArr, (Map<String, Object>) map, str);
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ(lynxView, str);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateWithBaseUrl$___twin___(bArr, (Map<String, Object>) map, (String) pairLIZ.getFirst());
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderSSR(LynxView lynxView, byte[] bArr, String str, Map map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderSSR: ");
        sb.append(str);
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderSSR")) {
            lynxView.com_lynx_tasm_LynxView__renderSSR$___twin___(bArr, str, map);
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateBundle(LynxView lynxView, TemplateBundle templateBundle, TemplateData templateData, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateBundle: ");
        sb.append(str);
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateBundle")) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateBundle$___twin___(templateBundle, templateData, str);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateWithBaseUrl(LynxView lynxView, byte[] bArr, Map map, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateWithBaseUrl2: ");
        sb.append(str);
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateWithBaseUrl2")) {
            com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateWithBaseUrl(lynxView, bArr, map, str);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxViewLancet_renderTemplateWithBaseUrl(LynxView lynxView, byte[] bArr, Map map, String str) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(lynxView).loadNewUrl(str);
        }
        com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateWithBaseUrl(lynxView, bArr, map, str);
    }

    public static void com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateWithBaseUrl(LynxView lynxView, byte[] bArr, String str, String str2) {
        if (C0WNA.LIZ().LIZLLL()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateWithBaseUrl$___twin___(bArr, str, str2);
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ(lynxView, str2);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateWithBaseUrl$___twin___(bArr, str, (String) pairLIZ.getFirst());
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateWithBaseUrl(LynxView lynxView, byte[] bArr, TemplateData templateData, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateWithBaseUrl1: ");
        sb.append(str);
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateWithBaseUrl1")) {
            com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateWithBaseUrl(lynxView, bArr, templateData, str);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public static void com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateWithBaseUrl(LynxView lynxView, byte[] bArr, TemplateData templateData, String str) {
        if (C0WNA.LIZ().LIZLLL()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateWithBaseUrl$___twin___(bArr, templateData, str);
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ(lynxView, str);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            lynxView.com_lynx_tasm_LynxView__renderTemplateWithBaseUrl$___twin___(bArr, templateData, (String) pairLIZ.getFirst());
        }
    }

    public static void com_lynx_tasm_LynxView_com_ss_android_ugc_aweme_lancet_lynx_LynxTeenSecLancet_renderTemplateWithBaseUrl(LynxView lynxView, byte[] bArr, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateWithBaseUrl3: ");
        sb.append(str2);
        LynxTeenSecLancet.printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str2, "renderTemplateWithBaseUrl3")) {
            com_lynx_tasm_LynxView_com_bytedance_ies_security_lancet_lynx_LynxSecLancet_renderTemplateWithBaseUrl(lynxView, bArr, str, str2);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.getClass();
            UIActionUtil.LIZJ(lynxView, str2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mLynxTemplateRender == null) {
            return;
        }
        ILynxUIRenderer iLynxUIRendererLynxUIRenderer = lynxUIRenderer();
        if (iLynxUIRendererLynxUIRenderer != null && iLynxUIRendererLynxUIRenderer.shouldInvokeNativeViewMethod()) {
            super.onLayout(z, i, i2, i3, i4);
        }
        this.mLynxTemplateRender.onLayout(z, i, i2, i3, i4);
        if (z && getLynxContext() != null && getLynxContext().useRelativeKeyboardHeightApi() && this.mKeyboardEvent.isStart()) {
            this.mKeyboardEvent.detectKeyboardChangeAndSendEvent();
        }
    }
}
