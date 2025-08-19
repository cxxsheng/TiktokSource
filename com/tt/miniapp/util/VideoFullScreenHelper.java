package com.tt.miniapp.util;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.webkit.WebChromeClient;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.view.FullScreenVideoLayout;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.miniapphost.util.UIUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class VideoFullScreenHelper {
    public boolean isFullScreen;
    public boolean isLivePlayer;
    public BdpAppContext mAppContext;
    public WebChromeClient.CustomViewCallback mCallback;
    public String mComponentId;
    public View mCustomerView;
    public FullScreenVideoLayout mFullScreenLayout;
    public ScreenDirection mScreenDirection = ScreenDirection.LANDSCAPE;
    public int mOldScreenDirection = -1;

    public enum ScreenDirection {
        PORTRAIT,
        LANDSCAPE,
        REVERSE_LANDSCAPE
    }

    public static void com_tt_miniapp_view_FullScreenVideoLayout_fork_by_sceneContext_setId(FullScreenVideoLayout fullScreenVideoLayout, int i) {
        fullScreenVideoLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(fullScreenVideoLayout, "com.tt.miniapp.util.VideoFullScreenHelper.getFullScreenLayout()");
    }

    public ScreenDirection getDirection() {
        return this.mScreenDirection;
    }

    public boolean isFullScreen() {
        return this.isFullScreen;
    }

    public boolean isLivePlayer() {
        return this.isLivePlayer;
    }

    public boolean exitFullScreenManual() {
        WebChromeClient.CustomViewCallback customViewCallback = this.mCallback;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            return true;
        }
        return false;
    }

    public void setComponentId(String str) {
        this.mComponentId = str;
    }

    public void setDirection(ScreenDirection screenDirection) {
        this.mScreenDirection = screenDirection;
    }

    public void setIsLivePlayer(boolean z) {
        this.isLivePlayer = z;
    }

    public void exitFullScreen(Activity activity) {
        exitFullScreen(activity, -1);
    }

    public VideoFullScreenHelper(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    public ScreenDirection getScreenDirection(int i) {
        if (i == 90) {
            return ScreenDirection.REVERSE_LANDSCAPE;
        }
        if (i == -90) {
            return ScreenDirection.LANDSCAPE;
        }
        return ScreenDirection.PORTRAIT;
    }

    private FullScreenVideoLayout getFullScreenLayout(Activity activity) {
        View viewInflate = null;
        if (activity == null) {
            return null;
        }
        if (this.mFullScreenLayout == null) {
            ViewStub viewStub = (ViewStub) activity.findViewById(R.id.nsl);
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            }
            FullScreenVideoLayout fullScreenVideoLayout = (FullScreenVideoLayout) activity.findViewById(R.id.nrt);
            this.mFullScreenLayout = fullScreenVideoLayout;
            if (fullScreenVideoLayout == null && (viewInflate instanceof FullScreenVideoLayout)) {
                FullScreenVideoLayout fullScreenVideoLayout2 = (FullScreenVideoLayout) viewInflate;
                this.mFullScreenLayout = fullScreenVideoLayout2;
                com_tt_miniapp_view_FullScreenVideoLayout_fork_by_sceneContext_setId(fullScreenVideoLayout2, R.id.nrt);
            }
        }
        return this.mFullScreenLayout;
    }

    private void updateScreenOrientation(Activity activity, int i) {
        UIUtils.setActivityOrientation(((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig(), activity, i);
        ((LaunchScheduler) this.mAppContext.getService(LaunchScheduler.class)).setSavedScreenOrientation(i);
    }

    public void exitFullScreen(Activity activity, int i) {
        View view = this.mCustomerView;
        if (view == null) {
            return;
        }
        int i2 = 1;
        VideoUtils.showOrHideNaviBar(view, true);
        if (WindowAdapterUtil.isAdaptLargeScreenAndEnableOrientation(activity)) {
            i2 = this.mOldScreenDirection;
        }
        updateScreenOrientation(activity, i2);
        FullScreenVideoLayout fullScreenLayout = getFullScreenLayout(activity);
        if (fullScreenLayout != null) {
            fullScreenLayout.exitFullScreen();
        }
        this.isFullScreen = false;
        if (i >= 0) {
            publishFullScreenEvent(i, this.mComponentId, false);
        }
        this.mScreenDirection = ScreenDirection.LANDSCAPE;
        this.mComponentId = "";
        this.mCustomerView = null;
        this.mCallback = null;
    }

    public void enterFullScreen(Activity activity, View view, WebChromeClient.CustomViewCallback customViewCallback) {
        enterFullScreen(activity, view, customViewCallback, -1);
    }

    private void publishFullScreenEvent(int i, String str, boolean z) throws JSONException {
        WebViewManager webViewManager;
        String str2;
        if (!TextUtils.isEmpty(str) && (webViewManager = (WebViewManager) this.mAppContext.getService(WebViewManager.class)) != null) {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put("fullScreen", Boolean.valueOf(z));
            jsonBuilder.put("id", str);
            JSONObject jSONObjectBuild = jsonBuilder.build();
            if (this.isLivePlayer) {
                str2 = "onLivePlayerFullscreenChange";
            } else {
                str2 = "onVideoFullScreenChange";
            }
            webViewManager.publish(i, str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild));
        }
    }

    public void enterFullScreen(Activity activity, View view, WebChromeClient.CustomViewCallback customViewCallback, int i) {
        int i2;
        boolean z;
        WebChromeClient.CustomViewCallback customViewCallback2;
        if (this.mCustomerView != null && (customViewCallback2 = this.mCallback) != null) {
            customViewCallback2.onCustomViewHidden();
            return;
        }
        this.mCallback = customViewCallback;
        this.mCustomerView = view;
        ScreenDirection screenDirection = this.mScreenDirection;
        boolean z2 = false;
        if (screenDirection == ScreenDirection.PORTRAIT) {
            i2 = 1;
        } else if (screenDirection == ScreenDirection.REVERSE_LANDSCAPE) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.mOldScreenDirection = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity);
        updateScreenOrientation(activity, i2);
        FullScreenVideoLayout fullScreenLayout = getFullScreenLayout(activity);
        if (fullScreenLayout == null) {
            Event.Builder builder = Event.builder("mp_video_fullscreen_error");
            if (activity == null) {
                z = true;
            } else {
                z = false;
            }
            builder.kv("activityIsNull", Boolean.valueOf(z));
            if (activity != null && activity.findViewById(R.id.nsl) == null) {
                z2 = true;
            }
            builder.kv("viewStubIsNull", Boolean.valueOf(z2));
            builder.flush();
            return;
        }
        fullScreenLayout.enterFullScreen(view);
        this.isFullScreen = true;
        if (i >= 0) {
            publishFullScreenEvent(i, this.mComponentId, true);
        }
        VideoUtils.showOrHideNaviBar(view, false);
    }
}
