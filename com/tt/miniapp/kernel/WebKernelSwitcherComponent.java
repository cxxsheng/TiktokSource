package com.tt.miniapp.kernel;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.kernel.SwitcherTipView;
import com.tt.miniapp.kernel.WebKernelSwitcherLogic;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.refresh.SwipeSizeDetectLayout;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS33S1101000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class WebKernelSwitcherComponent extends StatefulNativeComponent {
    public static final Companion Companion = new Companion();
    public static final HashMap<Integer, NativeComponentService.ComponentCreateListener> componentCreateListenerMap = new HashMap<>();
    public boolean hasClickToast;
    public boolean hasShowedDialog;
    public final Lazy hintOther$delegate;
    public final Lazy hintVideo$delegate;
    public boolean isForeground;
    public final Lazy logic$delegate;
    public Runnable pendingRunnable;
    public View rootView;
    public final Lazy sp$delegate;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WebKernelSwitcherLogic.ExperimentGroup.values().length];
            try {
                iArr[WebKernelSwitcherLogic.ExperimentGroup.TIP_AND_DIALOG.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.kernel.WebKernelSwitcherComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[WebKernelSwitcherLogic.ExperimentGroup.TIP_AND_DIALOG_V2.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.kernel.WebKernelSwitcherComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[WebKernelSwitcherLogic.ExperimentGroup.ONLY_DIALOG.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.kernel.WebKernelSwitcherComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
    }

    private final String getHintOther() {
        return (String) this.hintOther$delegate.getValue();
    }

    private final String getHintVideo() {
        return (String) this.hintVideo$delegate.getValue();
    }

    private final SharedPreferences getSp() {
        return (SharedPreferences) this.sp$delegate.getValue();
    }

    public final WebKernelSwitcherLogic getLogic() {
        return (WebKernelSwitcherLogic) this.logic$delegate.getValue();
    }

    public final void showLoadingProgress() {
        getLogic().registerTTWebLoadingListener(new AnonymousClass1());
    }

    /* renamed from: com.tt.miniapp.kernel.WebKernelSwitcherComponent$showLoadingProgress$1, reason: invalid class name */
    public static final class AnonymousClass1 implements WebKernelSwitcherLogic.TTWebLoadingListener {
        public int currentProgress;

        @Override // com.tt.miniapp.kernel.WebKernelSwitcherLogic.TTWebLoadingListener
        public void onLoadStarted() {
            BdpLogger.i("WebKernelSwitcherComponent", "showLoadingProgress, onLoadStarted");
            BdpPool.runOnMain(new ALambdaS842S0100000_11(WebKernelSwitcherComponent.this, 572));
        }

        @Override // com.tt.miniapp.kernel.WebKernelSwitcherLogic.TTWebLoadingListener
        public void onLoadSucceed() {
            BdpLogger.i("WebKernelSwitcherComponent", "showLoadingProgress, onLoadSucceed");
            BdpPool.runOnMain(new ALambdaS842S0100000_11(WebKernelSwitcherComponent.this, 573));
        }

        public AnonymousClass1() {
        }

        @Override // com.tt.miniapp.kernel.WebKernelSwitcherLogic.TTWebLoadingListener
        public void onProgressChanged(int i) {
            int i2 = this.currentProgress;
            if (i < i2) {
                this.currentProgress = i2 + 1;
            } else {
                this.currentProgress = i;
            }
            if (this.currentProgress > 100) {
                this.currentProgress = 100;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showLoadingProgress, onProgressChanged, ");
            sb.append(i);
            sb.append(", ");
            sb.append(this.currentProgress);
            BdpLogger.i("WebKernelSwitcherComponent", StringBuilderCache.release(sb));
            BdpPool.runOnMain(new ALambdaS536S0200000_11(WebKernelSwitcherComponent.this, this, 125));
        }

        @Override // com.tt.miniapp.kernel.WebKernelSwitcherLogic.TTWebLoadingListener
        public void onLoadFailed(int i, String str) {
            BdpLogger.i("WebKernelSwitcherComponent", "showLoadingProgress, onLoadFailed");
            BdpPool.runOnMain(new ALambdaS33S1101000_11(WebKernelSwitcherComponent.this, i, str, 3));
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onViewCreated() {
        super.onViewCreated();
        BdpLogger.i("WebKernelSwitcherComponent", "onViewCreated");
    }

    public static final class Companion {
        public final JSONObject obtainJsonCreateComponent(boolean z) throws JSONException {
            JSONObject jSONObject = new JSONObject("{\"isExperiment\":true,\"renderType\":\"cover\"}");
            jSONObject.put("isContainVideo", z);
            return jSONObject;
        }

        public final void destroy(MiniAppContext appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            int currentWebViewId = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getCurrentWebViewId();
            HashMap<Integer, NativeComponentService.ComponentCreateListener> map = WebKernelSwitcherComponent.componentCreateListenerMap;
            NativeComponentService.ComponentCreateListener componentCreateListener = map.get(Integer.valueOf(currentWebViewId));
            if (componentCreateListener != null) {
                map.remove(Integer.valueOf(currentWebViewId));
                ((NativeComponentService) appContext.getService(NativeComponentService.class)).unregisterComponentCreateListener(componentCreateListener);
            }
        }

        public final void init(final MiniAppContext appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            final int currentWebViewId = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getCurrentWebViewId();
            WebKernelSwitcherLogic.Companion companion = WebKernelSwitcherLogic.Companion;
            if (companion.isContainsImportantComponent(appContext, currentWebViewId)) {
                BdpLogger.i("WebKernelSwitcherComponent", "init, isContainsImportantComponent");
                createWebKernelSwitcherComponent(appContext, companion.isContainVideoComponent(appContext, currentWebViewId));
            } else {
                NativeComponentService.ComponentCreateListener componentCreateListener = new NativeComponentService.ComponentCreateListener() { // from class: com.tt.miniapp.kernel.WebKernelSwitcherComponent$Companion$init$listener$1
                    @Override // com.tt.miniapp.component.nativeview.NativeComponentService.ComponentCreateListener
                    public void onComponentCreate(BaseAppComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        if (component.getWebViewId() != currentWebViewId) {
                            return;
                        }
                        WebKernelSwitcherLogic.Companion companion2 = WebKernelSwitcherLogic.Companion;
                        if (companion2.isImportantComponent(component)) {
                            BdpLogger.i("WebKernelSwitcherComponent", "onComponentCreate, isImportantComponent");
                            WebKernelSwitcherComponent.Companion.createWebKernelSwitcherComponent(appContext, companion2.isVideoComponent(component));
                            ((NativeComponentService) appContext.getService(NativeComponentService.class)).unregisterComponentCreateListener(this);
                        }
                    }
                };
                WebKernelSwitcherComponent.componentCreateListenerMap.put(Integer.valueOf(currentWebViewId), componentCreateListener);
                ((NativeComponentService) appContext.getService(NativeComponentService.class)).registerComponentCreateListener(componentCreateListener);
            }
        }

        public final void createWebKernelSwitcherComponent(MiniAppContext miniAppContext, boolean z) {
            ((LaunchTaskOptService) miniAppContext.getService(LaunchTaskOptService.class)).delayUITask("WebKernelSwitcherComponent", new ALambdaS124S0110000_11(z, miniAppContext, 10));
        }
    }

    public final void waitLoadComplete(final String str) {
        getLogic().registerTTWebLoadingListener(new WebKernelSwitcherLogic.TTWebLoadingListener() { // from class: com.tt.miniapp.kernel.WebKernelSwitcherComponent.waitLoadComplete.1
            @Override // com.tt.miniapp.kernel.WebKernelSwitcherLogic.TTWebLoadingListener
            public void onLoadStarted() {
                BdpLogger.i("WebKernelSwitcherComponent", "waitLoadComplete, onLoadStarted");
            }

            @Override // com.tt.miniapp.kernel.WebKernelSwitcherLogic.TTWebLoadingListener
            public void onLoadSucceed() {
                BdpLogger.i("WebKernelSwitcherComponent", "waitLoadComplete, onLoadSucceed");
                final WebKernelSwitcherComponent webKernelSwitcherComponent = WebKernelSwitcherComponent.this;
                if (webKernelSwitcherComponent.isForeground) {
                    webKernelSwitcherComponent.tryShowRestartDialog(str);
                } else {
                    final String str2 = str;
                    webKernelSwitcherComponent.pendingRunnable = new Runnable() { // from class: com.tt.miniapp.kernel.WebKernelSwitcherComponent$waitLoadComplete$1$onLoadSucceed$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            webKernelSwitcherComponent.tryShowRestartDialog(str2);
                        }
                    };
                }
            }

            @Override // com.tt.miniapp.kernel.WebKernelSwitcherLogic.TTWebLoadingListener
            public void onProgressChanged(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("waitLoadComplete, onProgressChanged, ");
                sb.append(i);
                BdpLogger.i("WebKernelSwitcherComponent", StringBuilderCache.release(sb));
            }

            @Override // com.tt.miniapp.kernel.WebKernelSwitcherLogic.TTWebLoadingListener
            public void onLoadFailed(int i, String str2) {
                BdpLogger.i("WebKernelSwitcherComponent", "waitLoadComplete, onLoadFailed");
                WebKernelSwitcherComponent webKernelSwitcherComponent = WebKernelSwitcherComponent.this;
                if (webKernelSwitcherComponent.hasClickToast) {
                    SwitcherReporter.INSTANCE.reportTTWebViewResult(webKernelSwitcherComponent.getMiniAppContext(), 0, i, str2);
                }
            }
        });
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        BdpLogger.i("WebKernelSwitcherComponent", "onDestroy");
        getLogic().onDestroy();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        BdpLogger.i("WebKernelSwitcherComponent", "onPagePause");
        this.isForeground = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebKernelSwitcherComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.sp$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(miniAppContext, 358));
        this.hintVideo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(miniAppContext, 569));
        this.hintOther$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(miniAppContext, 568));
        this.logic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(miniAppContext, 570));
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        BdpLogger.i("WebKernelSwitcherComponent", "onPageResume");
        this.isForeground = true;
        BdpPool.postMain(1000L, new ALambdaS842S0100000_11(this, 571));
    }

    public final void tryShowRestartDialog(String str) {
        if (this.hasShowedDialog) {
            return;
        }
        this.hasShowedDialog = true;
        long j = 60;
        long jCurrentTimeMillis = (((System.currentTimeMillis() / 1000) / j) / j) / 24;
        long j2 = getSp().getLong("key_last_show_dialog_date", 0L);
        int i = getSp().getInt("key_show_dialog_count", 0);
        if (j2 != jCurrentTimeMillis) {
            getSp().edit().putLong("key_last_show_dialog_date", jCurrentTimeMillis).apply();
            getSp().edit().putInt("key_show_dialog_count", 1).apply();
            tryShowRestartDialog$showDialog(this, str);
        } else if (i < 2) {
            getSp().edit().putInt("key_show_dialog_count", i + 1).apply();
            tryShowRestartDialog$showDialog(this, str);
        } else {
            BdpLogger.i("WebKernelSwitcherComponent", "tryShowRestartDialog, ignore");
        }
    }

    public static final void tryShowRestartDialog$showDialog(WebKernelSwitcherComponent webKernelSwitcherComponent, String str) {
        SwitcherReporter.INSTANCE.reportPopupShow(webKernelSwitcherComponent.getMiniAppContext(), str);
        BdpPool.runOnMain(new ALambdaS187S1100000_11(webKernelSwitcherComponent, str, 29));
    }

    public static final SwitcherTipView onCreateView$createSwitcherTipView(final WebKernelSwitcherComponent webKernelSwitcherComponent, Context context, String str) {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        int titleBarHeight;
        RelativeLayout.LayoutParams layoutParams2;
        AppbrandSinglePage currentPage;
        SwipeSizeDetectLayout refreshLayout;
        boolean zIsCustomTitleBar = ((TitleBarService) webKernelSwitcherComponent.getMiniAppContext().getService(TitleBarService.class)).isCustomTitleBar();
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) webKernelSwitcherComponent.getMiniAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        int[] rules = null;
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && (refreshLayout = currentPage.getRefreshLayout()) != null) {
            layoutParams = refreshLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
            rules = layoutParams2.getRules();
        }
        if (rules != null && rules.length > 10 && rules[10] == -1) {
            z = true;
        } else {
            z = false;
        }
        if (!zIsCustomTitleBar && !z) {
            titleBarHeight = 0;
        } else {
            titleBarHeight = UIUtils.getTitleBarHeight(context);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView, topPadding: ");
        sb.append(titleBarHeight);
        sb.append(", isCustomTitleBar: ");
        sb.append(zIsCustomTitleBar);
        sb.append(", isTransparentMode: ");
        sb.append(z);
        BdpLogger.i("WebKernelSwitcherComponent", StringBuilderCache.release(sb));
        SwitcherTipView switcherTipView = new SwitcherTipView(context, titleBarHeight);
        if (str.length() > 4) {
            switcherTipView.setBoldText(str, str.length() - 4, str.length());
        } else {
            switcherTipView.setBoldText(str, 0, 0);
        }
        switcherTipView.setListener(new SwitcherTipView.Listener() { // from class: com.tt.miniapp.kernel.WebKernelSwitcherComponent$onCreateView$createSwitcherTipView$1$1
            @Override // com.tt.miniapp.kernel.SwitcherTipView.Listener
            public void onClose() {
                WebKernelSwitcherComponent webKernelSwitcherComponent2 = this.this$0;
                webKernelSwitcherComponent2.hasClickToast = false;
                SwitcherReporter.INSTANCE.reportToastClick(webKernelSwitcherComponent2.getMiniAppContext(), "close");
                this.this$0.waitLoadComplete("toast");
            }

            @Override // com.tt.miniapp.kernel.SwitcherTipView.Listener
            public void onHintTextClick() {
                WebKernelSwitcherComponent webKernelSwitcherComponent2 = this.this$0;
                webKernelSwitcherComponent2.hasClickToast = true;
                SwitcherReporter.INSTANCE.reportToastClick(webKernelSwitcherComponent2.getMiniAppContext(), "retry");
                this.this$0.showLoadingProgress();
            }
        });
        return switcherTipView;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        View viewOnCreateView$createSwitcherTipView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView, properties: ");
        sb.append(properties.asJsonObj());
        sb.append(", ");
        WebKernelSwitcherLogic.Companion companion = WebKernelSwitcherLogic.Companion;
        sb.append(companion.getExperimentGroup());
        BdpLogger.i("WebKernelSwitcherComponent", StringBuilderCache.release(sb));
        boolean zOptBoolean = properties.asJsonObj().optBoolean("isContainVideo", false);
        int i = WhenMappings.$EnumSwitchMapping$0[companion.getExperimentGroup().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                viewOnCreateView$createSwitcherTipView = new View(context);
            } else {
                waitLoadComplete("popup");
                viewOnCreateView$createSwitcherTipView = new View(context);
            }
        } else {
            waitLoadComplete("forceDialog");
            if (zOptBoolean) {
                SwitcherReporter.INSTANCE.reportToastShow(getMiniAppContext());
                String text = getHintVideo();
                Intrinsics.checkNotNullExpressionValue(text, "text");
                viewOnCreateView$createSwitcherTipView = onCreateView$createSwitcherTipView(this, context, text);
                container.addView(viewOnCreateView$createSwitcherTipView);
            } else {
                SwitcherReporter.INSTANCE.reportToastShow(getMiniAppContext());
                String text2 = getHintOther();
                Intrinsics.checkNotNullExpressionValue(text2, "text");
                viewOnCreateView$createSwitcherTipView = onCreateView$createSwitcherTipView(this, context, text2);
                container.addView(viewOnCreateView$createSwitcherTipView);
            }
        }
        this.rootView = viewOnCreateView$createSwitcherTipView;
        return viewOnCreateView$createSwitcherTipView;
    }
}
