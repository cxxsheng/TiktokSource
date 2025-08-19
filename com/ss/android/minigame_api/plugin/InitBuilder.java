package com.ss.android.minigame_api.plugin;

import android.app.Application;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;

/* loaded from: classes48.dex */
public final class InitBuilder {
    public static final InitBuilder INSTANCE = new InitBuilder();
    public static String mAid;
    public static String mAppName;
    public static Application mApplication;
    public static IBaseLibDepend mBaseLibDepend;
    public static String mChannel;
    public static INetWorkDepend mINetWorkDepend;
    public static boolean mIsDebug;
    public static IMonitorDepend mMonitorDepend;
    public static String mPluginVersionCode;
    public static IRouterDepend mRouterDepend;
    public static String mUpdateVerisonCode;
    public static String mVersionCode;

    public final String getMAid() {
        return mAid;
    }

    public final String getMAppName() {
        return mAppName;
    }

    public final Application getMApplication() {
        return mApplication;
    }

    public final IBaseLibDepend getMBaseLibDepend() {
        return mBaseLibDepend;
    }

    public final String getMChannel() {
        return mChannel;
    }

    public final INetWorkDepend getMINetWorkDepend() {
        return mINetWorkDepend;
    }

    public final boolean getMIsDebug() {
        return mIsDebug;
    }

    public final IMonitorDepend getMMonitorDepend() {
        return mMonitorDepend;
    }

    public final String getMPluginVersionCode() {
        return mPluginVersionCode;
    }

    public final IRouterDepend getMRouterDepend() {
        return mRouterDepend;
    }

    public final String getMUpdateVerisonCode() {
        return mUpdateVerisonCode;
    }

    public final String getMVersionCode() {
        return mVersionCode;
    }

    public final void setMAid(String str) {
        mAid = str;
    }

    public final void setMAppName(String str) {
        mAppName = str;
    }

    public final void setMApplication(Application application) {
        mApplication = application;
    }

    public final void setMBaseLibDepend(IBaseLibDepend iBaseLibDepend) {
        mBaseLibDepend = iBaseLibDepend;
    }

    public final void setMChannel(String str) {
        mChannel = str;
    }

    public final void setMINetWorkDepend(INetWorkDepend iNetWorkDepend) {
        mINetWorkDepend = iNetWorkDepend;
    }

    public final void setMIsDebug(boolean z) {
        mIsDebug = z;
    }

    public final void setMMonitorDepend(IMonitorDepend iMonitorDepend) {
        mMonitorDepend = iMonitorDepend;
    }

    public final void setMPluginVersionCode(String str) {
        mPluginVersionCode = str;
    }

    public final void setMRouterDepend(IRouterDepend iRouterDepend) {
        mRouterDepend = iRouterDepend;
    }

    public final void setMUpdateVerisonCode(String str) {
        mUpdateVerisonCode = str;
    }

    public final void setMVersionCode(String str) {
        mVersionCode = str;
    }
}
