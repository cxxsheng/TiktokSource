package com.tt.miniapp.msg.onUserCaptureScreen;

import android.app.Application;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.content.ContextCompat;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;

/* loaded from: classes3.dex */
public class TakeScreenshotManager {
    public final Application mApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    public ContentObserver mExternalObserver;
    public ContentObserver mInternalObserver;
    public volatile boolean mIsRegister;
    public final TakeScreenshotObserver mScreenShotObserver;
    public static final String[] KEYWORDS = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏"};
    public static final String[] CAMERA_SNAPSHOT_KEYWORDS = {"tmp.png"};
    public static final String[] MEDIA_PROJECTIONS = {"_data", "datetaken"};

    public interface TakeScreenshotObserver {
        void onUserCaptureScreen(String str, long j);
    }

    public static void android_content_ContentResolver_fork_by_transmit_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        com_tt_miniapp_msg_onUserCaptureScreen_TakeScreenshotManager_1052990471_android_content_ContentResolver_registerContentObserver(contentResolver, uri, z, contentObserver);
    }

    public static void com_tt_miniapp_msg_onUserCaptureScreen_TakeScreenshotManager_1052990471_android_content_ContentResolver_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100600, contentResolver)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        Object[] objArr = {uri, Boolean.valueOf(z), contentObserver};
        if (HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(1052990471);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.registerContentObserver(uri, z, contentObserver);
    }

    public static void com_tt_miniapp_msg_onUserCaptureScreen_TakeScreenshotManager_169898105_android_content_ContentResolver_unregisterContentObserver(ContentResolver contentResolver, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        Object[] objArr = {contentObserver};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(169898105);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(contentObserver);
    }

    public void unregisterTakeScreenshotObserver() {
        if (!this.mIsRegister) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("TakeScreenshotManager", "observers is unregister");
                return;
            }
            return;
        }
        if (this.mInternalObserver != null) {
            com_tt_miniapp_msg_onUserCaptureScreen_TakeScreenshotManager_169898105_android_content_ContentResolver_unregisterContentObserver(this.mApplication.getContentResolver(), this.mInternalObserver);
        }
        if (this.mExternalObserver != null) {
            com_tt_miniapp_msg_onUserCaptureScreen_TakeScreenshotManager_169898105_android_content_ContentResolver_unregisterContentObserver(this.mApplication.getContentResolver(), this.mExternalObserver);
        }
        this.mInternalObserver = null;
        this.mExternalObserver = null;
        this.mIsRegister = false;
    }

    public void registerTakeScreenshotObserver() {
        String str;
        boolean z = false;
        if (this.mIsRegister) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("TakeScreenshotManager", "observers is register");
                return;
            }
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && this.mApplication.getApplicationInfo().targetSdkVersion >= 33) {
            str = "android.permission.READ_MEDIA_IMAGES";
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        if (ContextCompat.checkSelfPermission(this.mApplication, str) != 0) {
            BdpLogger.i("TakeScreenshotManager", "no storage permission, should not register contentObserver");
            return;
        }
        BdpLogger.i("TakeScreenshotManager", "registerTakeScreenShotObserver");
        if (this.mInternalObserver == null) {
            this.mInternalObserver = new MediaContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, this.mScreenShotObserver);
        }
        if (this.mExternalObserver == null) {
            this.mExternalObserver = new MediaContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.mScreenShotObserver);
        }
        if (i > 28) {
            z = true;
        }
        android_content_ContentResolver_fork_by_transmit_registerContentObserver(this.mApplication.getContentResolver(), MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, this.mInternalObserver);
        android_content_ContentResolver_fork_by_transmit_registerContentObserver(this.mApplication.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, this.mExternalObserver);
        this.mIsRegister = true;
    }

    public TakeScreenshotManager(TakeScreenshotObserver takeScreenshotObserver) {
        this.mScreenShotObserver = takeScreenshotObserver;
    }
}
