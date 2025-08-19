package com.ss.android.socialbase.appdownloader.ah;

import android.content.Context;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;

/* loaded from: classes35.dex */
public class O1DevicePlan extends AbsDevicePlan {
    @Override // com.ss.android.socialbase.appdownloader.ah.IAhDevicePlan
    public Intent getJumpIntent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DownloadConstants.LOWER_OPPO);
        sb.append(".filemanager.intent.action.BROWSER_FILE");
        Intent intent = new Intent(StringBuilderCache.release(sb));
        intent.putExtra("CurrentDir", this.mJumpPath);
        intent.putExtra("CurrentMode", 1);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        intent.addFlags(1073741824);
        return intent;
    }

    public O1DevicePlan(Context context, DownloadSetting downloadSetting, String str) {
        super(context, downloadSetting, str);
    }
}
