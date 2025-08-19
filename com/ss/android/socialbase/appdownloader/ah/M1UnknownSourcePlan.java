package com.ss.android.socialbase.appdownloader.ah;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes35.dex */
public class M1UnknownSourcePlan extends AbsDevicePlan {
    @Override // com.ss.android.socialbase.appdownloader.ah.IAhDevicePlan
    public Intent getJumpIntent() {
        Intent intent = new Intent("android.settings.SECURITY_SETTINGS");
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        return intent;
    }

    public M1UnknownSourcePlan(Context context) {
        super(context, null, null);
    }
}
