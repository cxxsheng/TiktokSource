package com.ss.android.socialbase.appdownloader.ah;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class AndroidUnknownSourcePlan extends AbsDevicePlan {
    @Override // com.ss.android.socialbase.appdownloader.ah.IAhDevicePlan
    public Intent getJumpIntent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(this.mContext.getPackageName());
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse(StringBuilderCache.release(sb)));
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        intent.addFlags(268435456);
        return intent;
    }

    public AndroidUnknownSourcePlan(Context context) {
        super(context, null, null);
    }
}
