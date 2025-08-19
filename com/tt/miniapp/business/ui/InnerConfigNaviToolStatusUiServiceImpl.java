package com.tt.miniapp.business.ui;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.MiniAppViewService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS12S0111000_35;
import kotlin.jvm.internal.ALambdaS179S0101000_35;
import kotlin.jvm.internal.ALambdaS18S0001000_1;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InnerConfigNaviToolStatusUiServiceImpl extends InnerConfigNaviToolStatusUiService {
    public static final Companion Companion = new Companion();
    public ConcurrentLinkedDeque<Integer> capsuleObservedWebViewIdList;
    public Integer lastLayoutInDisplayCutoutMode;
    public ConcurrentLinkedDeque<Integer> systemBarsObservedWebViewIdList;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService
    public void onAppRoute(int i) {
        BdpPool.postMain(new ALambdaS179S0101000_35(this, i, 4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerConfigNaviToolStatusUiServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.capsuleObservedWebViewIdList = new ConcurrentLinkedDeque<>();
        this.systemBarsObservedWebViewIdList = new ConcurrentLinkedDeque<>();
    }

    public final void enterFullScreen(WebViewManager.IRender iRender) {
        Window window;
        Activity currentActivity = iRender.getAppContext().getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (Build.VERSION.SDK_INT >= 28) {
                this.lastLayoutInDisplayCutoutMode = Integer.valueOf(attributes.layoutInDisplayCutoutMode);
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        }
        ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getMiniAppView().setEnterFullscreen();
    }

    public final void exitFullScreen(WebViewManager.IRender iRender) {
        Window window;
        BdpTitleBar titleBar;
        Integer num;
        Activity currentActivity = iRender.getAppContext().getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (Build.VERSION.SDK_INT >= 28 && (num = this.lastLayoutInDisplayCutoutMode) != null) {
                Intrinsics.checkNotNull(num);
                attributes.layoutInDisplayCutoutMode = num.intValue();
            }
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5120);
            AppbrandSinglePage page = iRender.getPage();
            if (page != null && (titleBar = page.getTitleBar()) != null) {
                titleBar.LIZLLL();
            }
        }
    }

    @Override // com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService
    public boolean isPageShouldFullScreen(Integer num) {
        if (num == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isObservingPage, id=");
        sb.append(num);
        sb.append(", list=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.systemBarsObservedWebViewIdList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb.append(",res= ");
        sb.append(this.systemBarsObservedWebViewIdList.contains(num));
        BdpLogger.d("InnerConfigNaviToolStatusUiServiceImpl", StringBuilderCache.release(sb));
        return this.systemBarsObservedWebViewIdList.contains(num);
    }

    @Override // com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService
    public void configCapsule(WebViewManager.IRender render, int i, boolean z) {
        Intrinsics.checkNotNullParameter(render, "render");
        BdpPool.postMain(new ALambdaS12S0111000_35(this, z, i, 0));
    }

    @Override // com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService
    public void configSystemBars(WebViewManager.IRender render, int i, boolean z) {
        Intrinsics.checkNotNullParameter(render, "render");
        if (z) {
            BdpPool.postMain(new ALambdaS560S0200000_35(this, render, 70));
            CollectionsKt__MutableCollectionsKt.removeAll(this.systemBarsObservedWebViewIdList, new ALambdaS18S0001000_1(i, 57));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("systemBarsObservedWebViewIdList remove id=");
            sb.append(i);
            sb.append(";list=");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.systemBarsObservedWebViewIdList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            BdpLogger.d("InnerConfigNaviToolStatusUiServiceImpl", StringBuilderCache.release(sb));
            return;
        }
        BdpPool.postMain(new ALambdaS560S0200000_35(this, render, 71));
        if (!this.systemBarsObservedWebViewIdList.contains(Integer.valueOf(i))) {
            this.systemBarsObservedWebViewIdList.add(Integer.valueOf(i));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("systemBarsObservedWebViewIdList add id=");
        sb2.append(i);
        sb2.append(";list=");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(this.systemBarsObservedWebViewIdList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        BdpLogger.d("InnerConfigNaviToolStatusUiServiceImpl", StringBuilderCache.release(sb2));
    }
}
