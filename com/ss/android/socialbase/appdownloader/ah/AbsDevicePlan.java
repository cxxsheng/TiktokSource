package com.ss.android.socialbase.appdownloader.ah;

import O.O;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;

/* loaded from: classes35.dex */
public abstract class AbsDevicePlan implements IAhDevicePlan {
    public final Context mContext;
    public final String mJumpPath;
    public final DownloadSetting mSetting;

    @Override // com.ss.android.socialbase.appdownloader.ah.IAhDevicePlan
    public boolean isValid() {
        if (this.mContext == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.ah.AbsDevicePlan", "isval", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("AbsDevicePlan", "isValid", O.C("Check is valid failed: ", th.toString()));
        }
        if (getJumpIntent().resolveActivity(this.mContext.getPackageManager()) == null) {
            return false;
        }
        return true;
    }

    public AbsDevicePlan(Context context, DownloadSetting downloadSetting, String str) {
        this.mContext = context;
        this.mSetting = downloadSetting;
        this.mJumpPath = str;
    }
}
