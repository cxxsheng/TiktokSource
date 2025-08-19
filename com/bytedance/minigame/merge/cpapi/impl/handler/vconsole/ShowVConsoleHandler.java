package com.bytedance.minigame.merge.cpapi.impl.handler.vconsole;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.minigame.merge.app.minigame.basic.util.FixAndroidWebviewKeyBoard;
import com.minigame.merge.miniapp.extraWeb.control.DebugWebViewControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class ShowVConsoleHandler extends AbsGameAsyncApiHandler {
    public final String TAG;

    public final void addVConsoleView(Activity activity) {
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        DebugWebViewControl debugWebViewControl = (DebugWebViewControl) getContext().getService(DebugWebViewControl.class);
        if (debugWebViewControl.getWebView() != null && viewGroup.getChildCount() > 0) {
            View childAt = viewGroup.getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            if (((ViewGroup) childAt).indexOfChild(debugWebViewControl.getWebView()) >= 0) {
                return;
            }
        }
        debugWebViewControl.initVConsoleViews(viewGroup, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388691;
        layoutParams.leftMargin = (int) UIUtils.dip2Px(activity, 10.0f);
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(activity, 15.0f);
        FixAndroidWebviewKeyBoard.assistActivity(activity, debugWebViewControl.getWebView());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final Activity currentActivity = getContext().getCurrentActivity();
        SwitchManager switchManager = (SwitchManager) getContext().getService(SwitchManager.class);
        if (currentActivity != null && !currentActivity.isFinishing() && !currentActivity.isDestroyed()) {
            if (switchManager.isVConsoleSwitchOn()) {
                BdpLogger.e(this.TAG, "vconsole is already opened");
                callbackOk();
                return;
            } else if (!switchManager.isVConsoleSwitchOn() && Intrinsics.areEqual(switchManager.getVConsoleSwitchFrom(), "click")) {
                BdpLogger.e(this.TAG, "vconsole is already closed by click");
                callbackInternalError("vconsole is already closed by click,please click open vconsole");
                return;
            } else {
                TimonTransmit.android_app_Activity_runOnUiThread(currentActivity, new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.vconsole.ShowVConsoleHandler.handleApi.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ShowVConsoleHandler.this.addVConsoleView(currentActivity);
                        ((SwitchManager) ShowVConsoleHandler.this.getContext().getService(SwitchManager.class)).setVConsoleSwitchOn(currentActivity, true, "api");
                        ShowVConsoleHandler.this.callbackOk();
                    }
                });
                return;
            }
        }
        BdpLogger.e(this.TAG, "unable to get current activity");
        callbackInternalError("unable to get current activity");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowVConsoleHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "ShowVConsoleHandler";
    }
}
