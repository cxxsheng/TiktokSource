package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class DialogRedirectImpl extends DialogRedirect {
    public final Activity activity;
    public final Intent intent;
    public final int requestCode;

    @Override // com.huawei.hms.common.internal.DialogRedirect
    public final void redirect() {
        Intent intent = this.intent;
        if (intent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this.activity, intent, this.requestCode);
        }
    }

    public DialogRedirectImpl(Intent intent, Activity activity, int i) {
        this.intent = intent;
        this.activity = activity;
        this.requestCode = i;
    }
}
