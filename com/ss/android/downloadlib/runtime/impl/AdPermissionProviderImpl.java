package com.ss.android.downloadlib.runtime.impl;

import X.C0KY8;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.common.DefaultPermissionChecker;
import com.ss.android.download.api.config.DownloadPermissionChecker;
import com.ss.android.download.api.config.IPermissionCallback;
import com.ss.android.download.api.runtime.IAdPermissionProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;

/* loaded from: classes35.dex */
public final class AdPermissionProviderImpl implements IAdPermissionProvider {
    public static final Companion Companion = new Companion();
    public final DefaultPermissionChecker defaultPermissionChecker;
    public final boolean enableRuntime;
    public final boolean needDefaultFactory;

    public static final class Companion {
    }

    public AdPermissionProviderImpl(boolean z) {
        boolean z2;
        if (GlobalInfo.getDownloadPermissionChecker() == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.needDefaultFactory = z2;
        this.defaultPermissionChecker = new DefaultPermissionChecker();
        this.enableRuntime = z;
    }

    @Override // com.ss.android.download.api.runtime.IAdPermissionProvider
    public boolean hasPermissions(Context context, List<String> list) {
        if (this.enableRuntime) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdPermissionProviderImpl", "hasPermissions", "采用Runtime的能力,检查是否具有某个权限");
            IAdPermissionDepend iAdPermissionDepend = (IAdPermissionDepend) BDASdkServiceManager.Companion.getService(IAdPermissionDepend.class, null);
            if (iAdPermissionDepend == null) {
                return false;
            }
            return iAdPermissionDepend.hasPermissions(context, list);
        }
        TTDownloaderLogger.INSTANCE.innerLogD("AdPermissionProviderImpl", "hasPermissions", "未开启Runtime能力,使用初始化注入能力检查权限");
        boolean z = true;
        for (String str : list) {
            if ((this.needDefaultFactory && !this.defaultPermissionChecker.hasPermission(context, str)) || (!this.needDefaultFactory && !GlobalInfo.getDownloadPermissionChecker().hasPermission(context, str))) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.ss.android.download.api.runtime.IAdPermissionProvider
    public boolean requestPermission(Activity activity, final List<String> list, final C0KY8 c0ky8) {
        try {
            if (this.enableRuntime) {
                TTDownloaderLogger.INSTANCE.innerLogD("AdPermissionProviderImpl", "hasPermissions", "采用Runtime的能力,请求权限");
                IAdPermissionDepend iAdPermissionDepend = (IAdPermissionDepend) BDASdkServiceManager.Companion.getService(IAdPermissionDepend.class, null);
                if (iAdPermissionDepend != null) {
                    iAdPermissionDepend.requestPermission(activity, list, c0ky8);
                    return true;
                }
                return true;
            }
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            tTDownloaderLogger.innerLogD("AdPermissionProviderImpl", "requestPermission", "未采用Runtime的能力,依然使用初始化注入的能力请求权限");
            if (this.needDefaultFactory) {
                tTDownloaderLogger.innerLogD("AdPermissionProviderImpl", "requestPermission", "初始化未注入权限申请能力,采用SDK内置的默认能力申请权限");
                DefaultPermissionChecker defaultPermissionChecker = this.defaultPermissionChecker;
                Object[] array = list.toArray(new String[0]);
                if (array != null) {
                    defaultPermissionChecker.requestPermission(activity, (String[]) array, new IPermissionCallback() { // from class: com.ss.android.downloadlib.runtime.impl.AdPermissionProviderImpl.requestPermission.1
                        @Override // com.ss.android.download.api.config.IPermissionCallback
                        public void onGranted() {
                            c0ky8.onResult(true, list, new ArrayList());
                        }

                        @Override // com.ss.android.download.api.config.IPermissionCallback
                        public void onDenied(String str) {
                            c0ky8.onResult(false, new ArrayList(), list);
                        }
                    });
                    return true;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            tTDownloaderLogger.innerLogD("AdPermissionProviderImpl", "requestPermission", "使用初始化注入的权限申请能力申请权限");
            DownloadPermissionChecker downloadPermissionChecker = GlobalInfo.getDownloadPermissionChecker();
            Object[] array2 = list.toArray(new String[0]);
            if (array2 != null) {
                downloadPermissionChecker.requestPermission(activity, (String[]) array2, new IPermissionCallback() { // from class: com.ss.android.downloadlib.runtime.impl.AdPermissionProviderImpl.requestPermission.2
                    @Override // com.ss.android.download.api.config.IPermissionCallback
                    public void onGranted() {
                        c0ky8.onResult(true, list, new ArrayList());
                    }

                    @Override // com.ss.android.download.api.config.IPermissionCallback
                    public void onDenied(String str) {
                        c0ky8.onResult(false, new ArrayList(), list);
                    }
                });
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ru.im.AdPermissionProviderImpl", "repe", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE("AdPermissionProviderImpl", "requestPermission", "申请权限过程中抛出异常,返回错误的结果");
            return false;
        }
    }

    @Override // com.ss.android.download.api.runtime.IAdPermissionProvider
    public void onRequestPermissionsResult(Activity activity, int i, List<String> list, int[] iArr) {
        if (this.needDefaultFactory) {
            DefaultPermissionChecker defaultPermissionChecker = this.defaultPermissionChecker;
            Object[] array = list.toArray(new String[0]);
            if (array != null) {
                defaultPermissionChecker.onRequestPermissionsResult(activity, i, (String[]) array, iArr);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        TTDownloaderLogger.INSTANCE.innerLogD("AdPermissionProviderImpl", "onRequestPermissionsResult", "使用初始化注入的能力,暴露SDK内部Activity的onRequestPermissionsResult回调");
        DownloadPermissionChecker downloadPermissionChecker = GlobalInfo.getDownloadPermissionChecker();
        Object[] array2 = list.toArray(new String[0]);
        if (array2 != null) {
            downloadPermissionChecker.onRequestPermissionsResult(activity, i, (String[]) array2, iArr);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
