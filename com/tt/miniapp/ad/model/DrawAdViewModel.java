package com.tt.miniapp.ad.model;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.util.NavigationBarUtil;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DrawAdViewModel {
    public int drawAdId;
    public String embedId;
    public boolean fullScreen;
    public int fullScreenHeightPx;
    public int fullScreenWidthRx;
    public int height;
    public boolean isHide;
    public boolean isInScrollView;
    public int left;
    public double scale;
    public int top;
    public String unitId;
    public int webviewId;
    public int width;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdViewModel{unitId='");
        sb.append(this.unitId);
        sb.append('\'');
        sb.append(", drawAdId=");
        sb.append(this.drawAdId);
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", scale=");
        sb.append(this.scale);
        sb.append(", fullScreen=");
        sb.append(this.fullScreen);
        sb.append(", isHide=");
        sb.append(this.isHide);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public boolean update(BdpAppContext bdpAppContext, ParamsProvider paramsProvider) {
        JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
        if (jSONObjectAsJsonObj.has("scale")) {
            double dOptDouble = jSONObjectAsJsonObj.optDouble("scale");
            this.scale = dOptDouble;
            getWindowHeight(bdpAppContext, this.fullScreen, dOptDouble, this.width, this.webviewId);
        }
        if (jSONObjectAsJsonObj.has("x")) {
            this.left = NativeDimenUtil.convertRxToPx(jSONObjectAsJsonObj.optInt("x"));
        }
        if (jSONObjectAsJsonObj.has("y")) {
            this.top = NativeDimenUtil.convertRxToPx(jSONObjectAsJsonObj.optInt("y"));
        }
        if (jSONObjectAsJsonObj.has("isInScrollView")) {
            this.isInScrollView = jSONObjectAsJsonObj.optBoolean("isInScrollView");
        }
        this.isHide = jSONObjectAsJsonObj.optBoolean("hidden", this.isHide);
        return true;
    }

    public DrawAdViewModel(BdpAppContext bdpAppContext, ParamsProvider paramsProvider) {
        try {
            JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
            this.drawAdId = jSONObjectAsJsonObj.optInt("drawAdId");
            this.webviewId = jSONObjectAsJsonObj.optInt("webviewId");
            this.unitId = jSONObjectAsJsonObj.optString("unitId");
            this.fullScreen = jSONObjectAsJsonObj.optBoolean("fullScreen", true);
            this.left = NativeDimenUtil.convertRxToPx(jSONObjectAsJsonObj.optInt("x", 0));
            this.top = NativeDimenUtil.convertRxToPx(jSONObjectAsJsonObj.optInt("y", 0));
            this.scale = jSONObjectAsJsonObj.optDouble("scale", 1.5d);
            int screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(bdpAppContext.getCurrentActivity());
            this.width = screenAvailableWidth;
            this.fullScreenWidthRx = NativeDimenUtil.convertPxToRx(screenAvailableWidth);
            getWindowHeight(bdpAppContext, this.fullScreen, this.scale, this.width, this.webviewId);
            this.isInScrollView = jSONObjectAsJsonObj.optBoolean("isInScrollView");
            if (jSONObjectAsJsonObj.has("hidden")) {
                this.isHide = jSONObjectAsJsonObj.optBoolean("hidden");
            }
            this.embedId = jSONObjectAsJsonObj.optString("embedId");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ad.mo.dra68", "<i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("DrawAdViewModel", e);
        }
    }

    private void getWindowHeight(BdpAppContext bdpAppContext, boolean z, double d, int i, int i2) {
        AppbrandSinglePage page;
        if (this.fullScreenHeightPx == 0) {
            Application applicationContext = bdpAppContext.getApplicationContext();
            WebViewManager.IRender render = ((WebViewManager) bdpAppContext.getService(WebViewManager.class)).getRender(i2);
            if (render != null) {
                page = render.getPage();
            } else {
                page = null;
            }
            int screenHeight = UIUtils.getScreenHeight(applicationContext);
            if (page != null) {
                int measuredHeight = page.getMeasuredHeight();
                if (measuredHeight != 0) {
                    screenHeight = measuredHeight;
                }
                if (page.isTabPage()) {
                    screenHeight = (int) (screenHeight - UIUtils.dip2Px(applicationContext, 50.0f));
                }
            }
            if (!TextUtils.equals("custom", NavigationBarUtil.getNavigationStyle(bdpAppContext))) {
                screenHeight -= UIUtils.getTitleBarHeight(applicationContext);
            }
            this.fullScreenHeightPx = screenHeight;
        }
        if (!z) {
            this.height = (int) (d * i);
        } else {
            this.height = this.fullScreenHeightPx;
        }
    }
}
