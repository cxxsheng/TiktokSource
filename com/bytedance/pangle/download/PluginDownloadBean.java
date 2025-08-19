package com.bytedance.pangle.download;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;

/* loaded from: classes3.dex */
public class PluginDownloadBean {
    public int mApiVersionMax = UserPublishActiveness.INVALID_VALUE;
    public int mApiVersionMin;
    public List<String> mBackupUrlList;
    public int mFlag;
    public long mFollowId;
    public String mMd5;
    public String mPackageName;
    public String mUrl;
    public int mVersionCode;

    public boolean isUnInstall() {
        if (this.mFlag == 1) {
            return true;
        }
        return false;
    }

    public boolean isRevert() {
        if (this.mFlag == 3) {
            return true;
        }
        return false;
    }
}
