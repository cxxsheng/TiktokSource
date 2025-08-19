package com.tt.miniapp.launch;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.SafeBundle;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MiniAppLaunchConfig implements Parcelable {
    public int capsuleButtonTypeWhenFloat;
    public int capsuleButtonTypeWhenViewMode;
    public boolean closeOnTouchOutside;
    public float containerViewInitHeightRate;
    public float containerViewMaxHeightRate;
    public boolean dragDownWhenHalfState;
    public boolean dragUpWhenHalState;
    public boolean enableContainerViewScrollInContainer;
    public boolean fullScreenScrollDismiss;
    public boolean hideCapsuleButtonWhenFloat;
    public boolean hideStatusBarWhenFloat;
    public SchemaInfo mSchemaInfo;
    public BdpStartUpParam mStartUpParam;
    public boolean offsetViewWhenKeyboardShow;
    public boolean optimizeGesture;
    public int outsideColor;
    public boolean outsideColorAlphaGradient;
    public int outsideColorInitAlpha;
    public boolean secondPageJumpFullScreen;
    public boolean showLiveWindow;
    public boolean showLoading;
    public float topRadiusWhenFloat;
    public boolean viewModeLaunch;
    public static final MiniAppLaunchConfig DEFAULT = new MiniAppLaunchConfig();
    public static final Parcelable.Creator<MiniAppLaunchConfig> CREATOR = new Parcelable.Creator<MiniAppLaunchConfig>() { // from class: com.tt.miniapp.launch.MiniAppLaunchConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MiniAppLaunchConfig[] newArray(int i) {
            return new MiniAppLaunchConfig[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MiniAppLaunchConfig createFromParcel(Parcel parcel) {
            return new MiniAppLaunchConfig(parcel);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCapsuleButtonTypeWhenFloat() {
        return this.capsuleButtonTypeWhenFloat;
    }

    public int getCapsuleButtonTypeWhenViewMode() {
        return this.capsuleButtonTypeWhenViewMode;
    }

    public boolean getCloseOnTouchOutside() {
        return this.closeOnTouchOutside;
    }

    public float getContainerViewInitHeightRate() {
        return this.containerViewInitHeightRate;
    }

    public float getContainerViewMaxHeightRate() {
        return this.containerViewMaxHeightRate;
    }

    public boolean getEnableContainerViewScrollInContainer() {
        return this.enableContainerViewScrollInContainer;
    }

    public boolean getHideCapsuleButtonWhenFloat() {
        return this.hideCapsuleButtonWhenFloat;
    }

    public boolean getHideStatusBarWhenFloat() {
        return this.hideStatusBarWhenFloat;
    }

    public boolean getOptimizeGesture() {
        return this.optimizeGesture;
    }

    public int getOutsideColor() {
        return this.outsideColor;
    }

    public int getOutsideColorInitAlpha() {
        return this.outsideColorInitAlpha;
    }

    public SchemaInfo getSchemaInfo() {
        return this.mSchemaInfo;
    }

    public BdpStartUpParam getStartUpParam() {
        return this.mStartUpParam;
    }

    public float getTopRadiusWhenFloat() {
        return this.topRadiusWhenFloat;
    }

    public boolean isDragDownWhenHalfState() {
        return this.dragDownWhenHalfState;
    }

    public boolean isDragUpWhenHalState() {
        return this.dragUpWhenHalState;
    }

    public boolean isFullScreenScrollDismiss() {
        return this.fullScreenScrollDismiss;
    }

    public boolean isOffsetViewWhenKeyboardShow() {
        return this.offsetViewWhenKeyboardShow;
    }

    public boolean isOutsideColorAlphaGradient() {
        return this.outsideColorAlphaGradient;
    }

    public boolean isShowLiveWindow() {
        return this.showLiveWindow;
    }

    public boolean isShowLoading() {
        return this.showLoading;
    }

    public boolean isViewModeLaunch() {
        return this.viewModeLaunch;
    }

    public boolean isContainerViewEnableFullScreen() {
        if (this.containerViewMaxHeightRate == 1.0f) {
            return true;
        }
        return false;
    }

    public boolean isFloatStyleAndSecondPageJumpFullScreen() {
        if (isLaunchWithFloatStyle()) {
            return this.secondPageJumpFullScreen;
        }
        return false;
    }

    public boolean isLaunchWithFloatStyle() {
        if (this.containerViewInitHeightRate != 1.0f) {
            return true;
        }
        return false;
    }

    public boolean isSecondPageJumpFullScreen() {
        if (isLaunchWithFloatStyle()) {
            return this.secondPageJumpFullScreen;
        }
        return true;
    }

    public MiniAppLaunchConfig() {
        this.hideStatusBarWhenFloat = true;
        this.hideCapsuleButtonWhenFloat = true;
        this.containerViewInitHeightRate = 1.0f;
        this.containerViewMaxHeightRate = 1.0f;
        this.enableContainerViewScrollInContainer = true;
        this.showLoading = true;
        this.capsuleButtonTypeWhenFloat = 4;
        this.dragUpWhenHalState = true;
        this.dragDownWhenHalfState = true;
        this.capsuleButtonTypeWhenViewMode = 4;
    }

    public boolean isLaunchWithDirectTransparentStyle() {
        Bundle extras = this.mStartUpParam.getExtras();
        if (extras == null) {
            return false;
        }
        return extras.getBoolean("launch_from_feed_direct_play", false);
    }

    public boolean isLaunchWithLandscapeStyle() {
        Bundle extras = this.mStartUpParam.getExtras();
        if (extras == null) {
            return false;
        }
        return extras.getBoolean("launch_with_landscape_style", false);
    }

    public SafeBundle buildIPCBundle() throws Exception {
        if (this.mStartUpParam != null) {
            if (this.mSchemaInfo != null) {
                SafeBundle safeBundle = new SafeBundle(this.mStartUpParam.getExtras());
                safeBundle.putString("bdp_open_route_id", this.mStartUpParam.getRouteId());
                safeBundle.putLong("bdp_open_start_timestamp", this.mStartUpParam.getStartCurTimeMs());
                safeBundle.putLong("bdp_open_start_uptime", this.mStartUpParam.getStartUptimeMillis());
                safeBundle.putLong("bdp_start_activity_timestamp", this.mStartUpParam.getStartActivityTs());
                safeBundle.putLong("bdp_start_activity_uptime", this.mStartUpParam.getStartActivityCpuTime());
                safeBundle.putBoolean("cloud_clean_pkg", this.mStartUpParam.isCloudPkgClean);
                if (!TextUtils.isEmpty(this.mStartUpParam.getStartMode())) {
                    safeBundle.putString("mp_start_mode", this.mStartUpParam.getStartMode());
                    Object obj = this.mStartUpParam.get("start_up_animation_config");
                    if (obj instanceof Integer) {
                        safeBundle.LJ("start_up_animation_config", ((Integer) obj).intValue());
                    } else {
                        synchronized (safeBundle) {
                            safeBundle.a.putInt("start_up_animation_config", -1);
                        }
                    }
                    safeBundle.putString("launchConfig", toJsonString());
                    safeBundle.putString("mp_open_launch_id", this.mSchemaInfo.getAppId());
                    return safeBundle;
                }
                throw new Exception("you must set StartMode first!");
            }
            throw new Exception("you must set mSchemaInfo first!");
        }
        throw new Exception("you must set StartUpParam first!");
    }

    public String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key_launchConfig", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            jSONObject.put("key_hideStatusBarWhenFloat", this.hideStatusBarWhenFloat);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            jSONObject.put("key_hideCapsuleButtonWhenFloat", this.hideCapsuleButtonWhenFloat);
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        try {
            jSONObject.put("key_containerViewInitHeightRate", this.containerViewInitHeightRate);
        } catch (JSONException e4) {
            CatcherTrace.reportThrowable(e4, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        try {
            jSONObject.put("key_containerViewOptimizeGesture", this.optimizeGesture);
        } catch (JSONException e5) {
            CatcherTrace.reportThrowable(e5, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
        }
        try {
            jSONObject.put("key_containerViewMaxHeightRate", this.containerViewMaxHeightRate);
        } catch (JSONException e6) {
            CatcherTrace.reportThrowable(e6, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
        }
        try {
            jSONObject.put("key_enableContainerViewScrollInContainer", this.enableContainerViewScrollInContainer);
        } catch (JSONException e7) {
            CatcherTrace.reportThrowable(e7, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
        }
        try {
            jSONObject.put("key_outsideColor", this.outsideColor);
        } catch (JSONException e8) {
            CatcherTrace.reportThrowable(e8, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
        }
        try {
            jSONObject.put("key_outsideColorInitAlpha", this.outsideColorInitAlpha);
        } catch (JSONException e9) {
            CatcherTrace.reportThrowable(e9, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
        }
        try {
            jSONObject.put("key_outsideColorAlphaGradient", this.outsideColorAlphaGradient);
        } catch (JSONException e10) {
            CatcherTrace.reportThrowable(e10, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e10);
        }
        try {
            jSONObject.put("key_closeOnTouchOutside", this.closeOnTouchOutside);
        } catch (JSONException e11) {
            CatcherTrace.reportThrowable(e11, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e11);
        }
        try {
            jSONObject.put("key_fullScreenScrollDismiss", this.fullScreenScrollDismiss);
        } catch (JSONException e12) {
            CatcherTrace.reportThrowable(e12, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e12);
        }
        try {
            jSONObject.put("key_showLoading", this.showLoading);
        } catch (JSONException e13) {
            CatcherTrace.reportThrowable(e13, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e13);
        }
        try {
            jSONObject.put("key_showLiveWindow", this.showLiveWindow);
        } catch (JSONException e14) {
            CatcherTrace.reportThrowable(e14, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e14);
        }
        try {
            jSONObject.put("key_capsuleButtonTypeWhenFloat", this.capsuleButtonTypeWhenFloat);
        } catch (JSONException e15) {
            CatcherTrace.reportThrowable(e15, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e15);
        }
        try {
            jSONObject.put("key_topRadiusWhenFloat", this.topRadiusWhenFloat);
        } catch (JSONException e16) {
            CatcherTrace.reportThrowable(e16, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e16);
        }
        try {
            jSONObject.put("key_secondPageJumpFullScreen", this.secondPageJumpFullScreen);
        } catch (JSONException e17) {
            CatcherTrace.reportThrowable(e17, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e17);
        }
        try {
            jSONObject.put("key_dragUpWhenHalState", this.dragUpWhenHalState);
        } catch (JSONException e18) {
            CatcherTrace.reportThrowable(e18, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e18);
        }
        try {
            jSONObject.put("key_dragDownWhenHalfState", this.dragDownWhenHalfState);
        } catch (JSONException e19) {
            CatcherTrace.reportThrowable(e19, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e19);
        }
        try {
            jSONObject.put("key_offsetViewWhenKeyboardShow", this.offsetViewWhenKeyboardShow);
        } catch (JSONException e20) {
            CatcherTrace.reportThrowable(e20, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e20);
        }
        try {
            jSONObject.put("key_viewModeLaunch", this.viewModeLaunch);
        } catch (JSONException e21) {
            CatcherTrace.reportThrowable(e21, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e21);
        }
        try {
            jSONObject.put("key_capsuleButtonTypeWhenViewMode", this.capsuleButtonTypeWhenViewMode);
        } catch (JSONException e22) {
            CatcherTrace.reportThrowable(e22, "c.tt.m.lau.min5", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e22);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public void setCapsuleButtonTypeWhenFloat(int i) {
        this.capsuleButtonTypeWhenFloat = i;
    }

    public void setCapsuleButtonTypeWhenViewMode(int i) {
        this.capsuleButtonTypeWhenViewMode = i;
    }

    public void setCloseOnTouchOutside(boolean z) {
        this.closeOnTouchOutside = z;
    }

    public void setDragDownWhenHalfState(boolean z) {
        this.dragDownWhenHalfState = z;
    }

    public void setDragUpWhenHalState(boolean z) {
        this.dragUpWhenHalState = z;
    }

    public void setEnableContainerViewScrollInContainer(boolean z) {
        this.enableContainerViewScrollInContainer = z;
    }

    public void setFullScreenScrollDismiss(boolean z) {
        this.fullScreenScrollDismiss = z;
    }

    public void setHideCapsuleButtonWhenFloat(boolean z) {
        this.hideCapsuleButtonWhenFloat = z;
    }

    public void setHideStatusBarWhenFloat(boolean z) {
        this.hideStatusBarWhenFloat = z;
    }

    public void setOffsetViewWhenKeyboardShow(boolean z) {
        this.offsetViewWhenKeyboardShow = z;
    }

    public void setOptimizeGesture(boolean z) {
        this.optimizeGesture = z;
    }

    public void setOutsideColor(int i) {
        this.outsideColor = i;
    }

    public void setOutsideColorAlphaGradient(boolean z) {
        this.outsideColorAlphaGradient = z;
    }

    public void setSchemaInfo(SchemaInfo schemaInfo) {
        this.mSchemaInfo = schemaInfo;
    }

    public void setSecondPageJumpFullScreen(boolean z) {
        this.secondPageJumpFullScreen = z;
    }

    public void setShowLiveWindow(boolean z) {
        this.showLiveWindow = z;
    }

    public void setShowLoading(boolean z) {
        this.showLoading = z;
    }

    public void setStartUpParam(BdpStartUpParam bdpStartUpParam) {
        this.mStartUpParam = bdpStartUpParam;
    }

    public void setTopRadiusWhenFloat(float f) {
        this.topRadiusWhenFloat = f;
    }

    public void setViewModeLaunch(boolean z) {
        this.viewModeLaunch = z;
    }

    public void setContainerViewInitHeightRate(float f) {
        if (f > 1.0f) {
            DebugUtil.logOrThrow("MiniAppLaunchConfig", "containerViewInitHeightRate should lower than 1 now:", Float.valueOf(f));
            f = 1.0f;
        }
        this.containerViewInitHeightRate = f;
    }

    public void setOutsideColorInitAlpha(int i) {
        if (i < 0 || i > 255) {
            DebugUtil.logOrThrow("MiniAppLaunchConfig", "outsideColorInitAlpha except [0,255] now:", Integer.valueOf(i));
            i = 0;
        }
        this.outsideColorInitAlpha = i;
    }

    public void setContainerViewMaxHeightRate(float f) {
        if (f > 1.0f) {
            DebugUtil.logOrThrow("MiniAppLaunchConfig", "containerViewMaxHeightRate should lower than 1 now:", Float.valueOf(this.containerViewInitHeightRate));
            f = 1.0f;
        }
        if (f < this.containerViewInitHeightRate) {
            DebugUtil.logOrThrow("MiniAppLaunchConfig", "containerViewMaxHeightRate should bigger than containerViewInitHeightRate now containerViewMaxHeightRate:", Float.valueOf(f), "containerViewInitHeightRate:", Float.valueOf(this.containerViewInitHeightRate));
            f = this.containerViewInitHeightRate;
        }
        this.containerViewMaxHeightRate = f;
    }

    public MiniAppLaunchConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        this.hideStatusBarWhenFloat = true;
        this.hideCapsuleButtonWhenFloat = true;
        this.containerViewInitHeightRate = 1.0f;
        this.containerViewMaxHeightRate = 1.0f;
        this.enableContainerViewScrollInContainer = true;
        this.showLoading = true;
        this.capsuleButtonTypeWhenFloat = 4;
        this.dragUpWhenHalState = true;
        this.dragDownWhenHalfState = true;
        this.capsuleButtonTypeWhenViewMode = 4;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hideStatusBarWhenFloat = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hideCapsuleButtonWhenFloat = z2;
        this.containerViewInitHeightRate = parcel.readFloat();
        if (Build.VERSION.SDK_INT >= 29) {
            this.optimizeGesture = parcel.readBoolean();
        }
        this.containerViewMaxHeightRate = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.enableContainerViewScrollInContainer = z3;
        this.outsideColor = parcel.readInt();
        this.outsideColorInitAlpha = parcel.readInt();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.outsideColorAlphaGradient = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.closeOnTouchOutside = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.fullScreenScrollDismiss = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.showLoading = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.showLiveWindow = z8;
        this.capsuleButtonTypeWhenFloat = parcel.readInt();
        this.topRadiusWhenFloat = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.secondPageJumpFullScreen = z9;
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.dragUpWhenHalState = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.dragDownWhenHalfState = z11;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.offsetViewWhenKeyboardShow = z12;
        this.viewModeLaunch = parcel.readByte() != 0;
        this.capsuleButtonTypeWhenViewMode = parcel.readInt();
    }

    public static MiniAppLaunchConfig convert(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.optBoolean("key_launchConfig", false)) {
            MiniAppLaunchConfig miniAppLaunchConfig = new MiniAppLaunchConfig();
            miniAppLaunchConfig.setHideStatusBarWhenFloat(jSONObject.optBoolean("key_hideStatusBarWhenFloat", true));
            miniAppLaunchConfig.setHideCapsuleButtonWhenFloat(jSONObject.optBoolean("key_hideCapsuleButtonWhenFloat", true));
            miniAppLaunchConfig.setContainerViewInitHeightRate((float) jSONObject.optDouble("key_containerViewInitHeightRate", 1.0d));
            miniAppLaunchConfig.setOptimizeGesture(jSONObject.optBoolean("key_containerViewOptimizeGesture", false));
            miniAppLaunchConfig.setContainerViewMaxHeightRate((float) jSONObject.optDouble("key_containerViewMaxHeightRate", 1.0d));
            miniAppLaunchConfig.setEnableContainerViewScrollInContainer(jSONObject.optBoolean("key_enableContainerViewScrollInContainer", true));
            miniAppLaunchConfig.setOutsideColor(jSONObject.optInt("key_outsideColor", 0));
            miniAppLaunchConfig.setOutsideColorInitAlpha(jSONObject.optInt("key_outsideColorInitAlpha", 0));
            miniAppLaunchConfig.setOutsideColorAlphaGradient(jSONObject.optBoolean("key_outsideColorAlphaGradient", false));
            miniAppLaunchConfig.setCloseOnTouchOutside(jSONObject.optBoolean("key_closeOnTouchOutside", false));
            miniAppLaunchConfig.setFullScreenScrollDismiss(jSONObject.optBoolean("key_fullScreenScrollDismiss", false));
            miniAppLaunchConfig.setShowLoading(jSONObject.optBoolean("key_showLoading", true));
            miniAppLaunchConfig.setShowLiveWindow(jSONObject.optBoolean("key_showLiveWindow", false));
            miniAppLaunchConfig.setCapsuleButtonTypeWhenFloat(jSONObject.optInt("key_capsuleButtonTypeWhenFloat", 4));
            miniAppLaunchConfig.setTopRadiusWhenFloat((float) jSONObject.optDouble("key_topRadiusWhenFloat", 0.0d));
            miniAppLaunchConfig.setSecondPageJumpFullScreen(jSONObject.optBoolean("key_secondPageJumpFullScreen", false));
            miniAppLaunchConfig.setDragUpWhenHalState(jSONObject.optBoolean("key_dragUpWhenHalState", true));
            miniAppLaunchConfig.setDragDownWhenHalfState(jSONObject.optBoolean("key_dragDownWhenHalfState", true));
            miniAppLaunchConfig.setOffsetViewWhenKeyboardShow(jSONObject.optBoolean("key_offsetViewWhenKeyboardShow", false));
            miniAppLaunchConfig.setViewModeLaunch(jSONObject.optBoolean("key_viewModeLaunch", false));
            miniAppLaunchConfig.setCapsuleButtonTypeWhenViewMode(jSONObject.optInt("key_capsuleButtonTypeWhenViewMode", 4));
            return miniAppLaunchConfig;
        }
        return null;
    }

    public static MiniAppLaunchConfig convert(SafeBundle safeBundle) {
        Object obj;
        JSONObject jSONObject = null;
        if (safeBundle == null) {
            return null;
        }
        synchronized (safeBundle) {
            obj = safeBundle.a.get("launchConfig");
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof MiniAppLaunchConfig) {
            return (MiniAppLaunchConfig) obj;
        }
        if (obj instanceof String) {
            String strLIZIZ = safeBundle.LIZIZ("launchConfig");
            if (TextUtils.isEmpty(strLIZIZ)) {
                return null;
            }
            try {
                jSONObject = new JSONObject(strLIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.lau.min5", "con1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return convert(jSONObject);
        }
        BdpLogger.e("MiniAppLaunchConfig", "convert error value is not Parcelable or String please check it");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.tt.miniapp.launch.MiniAppLaunchConfig convert(com.bytedance.bdp.bdpbase.schema.SchemaInfo r6, com.bytedance.bdp.bdpbase.core.BdpStartUpParam r7) {
        /*
            android.os.Bundle r1 = r7.getExtras()
            r5 = 0
            if (r1 == 0) goto L17
            java.lang.String r0 = "launchConfig"
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L17
            boolean r0 = r1 instanceof com.tt.miniapp.launch.MiniAppLaunchConfig
            if (r0 == 0) goto L22
            com.tt.miniapp.launch.MiniAppLaunchConfig r1 = (com.tt.miniapp.launch.MiniAppLaunchConfig) r1
        L15:
            if (r1 != 0) goto L1b
        L17:
            com.tt.miniapp.launch.MiniAppLaunchConfig r1 = com.tt.miniapphost.util.SchemaUtil.getLaunchConfig(r6)
        L1b:
            r1.setStartUpParam(r7)
            r1.setSchemaInfo(r6)
            return r1
        L22:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L17
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L2f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L2f
            r0.<init>(r1)     // Catch: java.lang.Exception -> L2f
            r5 = r0
            goto L3e
        L2f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.lau.min5"
            java.lang.String r0 = "con1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L3e:
            com.tt.miniapp.launch.MiniAppLaunchConfig r1 = convert(r5)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.launch.MiniAppLaunchConfig.convert(com.bytedance.bdp.bdpbase.schema.SchemaInfo, com.bytedance.bdp.bdpbase.core.BdpStartUpParam):com.tt.miniapp.launch.MiniAppLaunchConfig");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.hideStatusBarWhenFloat ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hideCapsuleButtonWhenFloat ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.containerViewInitHeightRate);
        if (Build.VERSION.SDK_INT >= 29) {
            parcel.writeBoolean(this.optimizeGesture);
        }
        parcel.writeFloat(this.containerViewMaxHeightRate);
        parcel.writeByte(this.enableContainerViewScrollInContainer ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.outsideColor);
        parcel.writeInt(this.outsideColorInitAlpha);
        parcel.writeByte(this.outsideColorAlphaGradient ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.closeOnTouchOutside ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.fullScreenScrollDismiss ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showLoading ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showLiveWindow ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.capsuleButtonTypeWhenFloat);
        parcel.writeFloat(this.topRadiusWhenFloat);
        parcel.writeByte(this.secondPageJumpFullScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.dragUpWhenHalState ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.dragDownWhenHalfState ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.offsetViewWhenKeyboardShow ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.viewModeLaunch ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.capsuleButtonTypeWhenViewMode);
    }
}
