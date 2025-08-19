package com.ss.android.downloadlib.runtime.impl;

import X.InterfaceC2252441Cz9;
import android.content.Context;
import com.bytedance.android.ad.sdk.api.user.IAdUserDepend;
import com.bytedance.android.ad.sdk.model.UserInfo;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AdUserInfoProviderImpl implements IAdUserInfoProvider {
    public static final Companion Companion = new Companion();
    public final boolean enableRuntime;

    public static final class Companion {
    }

    @Override // com.ss.android.download.api.runtime.IAdUserInfoProvider
    public AppInfo getAppUserInfo() {
        AppInfo appInfo = GlobalInfo.getAppInfo();
        if (this.enableRuntime) {
            UserInfo currentUserInfo = null;
            IAdUserDepend iAdUserDepend = (IAdUserDepend) BDASdkServiceManager.Companion.getService(IAdUserDepend.class, null);
            if (iAdUserDepend != null) {
                currentUserInfo = iAdUserDepend.getCurrentUserInfo();
            }
            if (appInfo != null && currentUserInfo != null) {
                appInfo.setUniqueId(currentUserInfo.LIZJ);
                appInfo.setHasBoundPhone(currentUserInfo.LJFF);
                appInfo.setSecUid(currentUserInfo.LIZIZ);
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(appInfo, "appInfo");
        return appInfo;
    }

    @Override // com.ss.android.download.api.runtime.IAdUserInfoProvider
    public String getCurrentTelecomCarrier() {
        if (this.enableRuntime) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdHostUIProviderImpl", "getCurrentTelecomCarrier", "采用Runtime的能力,获取了宿主用户的相关信息,得知了手机运营商信息");
            IAdUserDepend iAdUserDepend = (IAdUserDepend) BDASdkServiceManager.Companion.getService(IAdUserDepend.class, null);
            if (iAdUserDepend == null) {
                return null;
            }
            return iAdUserDepend.getCurrentTelecomCarrier();
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdHostUIProviderImpl", "getCurrentTelecomCarrier", "未采用Runtime能力,无法获取运营商信息");
        return null;
    }

    @Override // com.ss.android.download.api.runtime.IAdUserInfoProvider
    public boolean hasLogin() {
        if (this.enableRuntime) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdHostUIProviderImpl", "hasLogin", "采用Runtime的能力,获取了宿主用户的相关信息,获取到当前用户是否登陆的信息");
            IAdUserDepend iAdUserDepend = (IAdUserDepend) BDASdkServiceManager.Companion.getService(IAdUserDepend.class, null);
            if (iAdUserDepend == null) {
                return false;
            }
            return iAdUserDepend.hasLogin();
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdHostUIProviderImpl", "hasLogin", "未采用Runtime的能力,无法获取用户是否登陆的状态");
        return false;
    }

    public AdUserInfoProviderImpl(boolean z) {
        this.enableRuntime = z;
    }

    @Override // com.ss.android.download.api.runtime.IAdUserInfoProvider
    public void logout(Context context) {
        if (this.enableRuntime) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            tTDownloaderLogger.innerLogD("AdHostUIProviderImpl", "hasLogin", "采用Runtime的能力,获取了宿主用户的相关信息,执行登出操作");
            IAdUserDepend iAdUserDepend = (IAdUserDepend) BDASdkServiceManager.Companion.getService(IAdUserDepend.class, null);
            if (iAdUserDepend != null) {
                iAdUserDepend.logout(context);
                return;
            } else {
                tTDownloaderLogger.innerLogE("AdHostUIProviderImpl", "login", "未注入Runtime能力,无法执行登出操作");
                return;
            }
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdHostUIProviderImpl", "logout", "未采用Runtime的能力,无法执行登出操作");
    }

    @Override // com.ss.android.download.api.runtime.IAdUserInfoProvider
    public void login(Context context, InterfaceC2252441Cz9 interfaceC2252441Cz9) {
        if (this.enableRuntime) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            tTDownloaderLogger.innerLogD("AdHostUIProviderImpl", "login", "采用Runtime的能力,获取了宿主用户的相关信息,执行登陆操作");
            IAdUserDepend iAdUserDepend = (IAdUserDepend) BDASdkServiceManager.Companion.getService(IAdUserDepend.class, null);
            if (iAdUserDepend != null) {
                iAdUserDepend.login(context, interfaceC2252441Cz9);
                return;
            } else {
                tTDownloaderLogger.innerLogE("AdHostUIProviderImpl", "login", "未注入Runtime能力,无法执行登陆操作");
                return;
            }
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdHostUIProviderImpl", "login", "未采用Runtime的能力,无法执行登陆操作");
    }
}
