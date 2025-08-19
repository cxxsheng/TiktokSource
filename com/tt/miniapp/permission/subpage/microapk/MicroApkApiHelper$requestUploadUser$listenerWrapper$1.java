package com.tt.miniapp.permission.subpage.microapk;

import X.C0J6I;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper;

/* loaded from: classes4.dex */
public final class MicroApkApiHelper$requestUploadUser$listenerWrapper$1 implements MicroApkApiHelper.MicroApkApiListener {
    public final /* synthetic */ MicroApkApiHelper.MicroApkApiListener $listener;
    public final /* synthetic */ BdpAppContext $mAppContext;

    @Override // com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper.MicroApkApiListener
    public void success(C0J6I c0j6i) {
        MicroApkApiHelper.MicroApkApiListener microApkApiListener = this.$listener;
        if (microApkApiListener != null) {
            microApkApiListener.success(c0j6i);
        }
        MicroApkApiHelper.INSTANCE.reportMicroApkApiError(this.$mAppContext, "requestUploadUser", true, null, null);
    }

    public MicroApkApiHelper$requestUploadUser$listenerWrapper$1(MicroApkApiHelper.MicroApkApiListener microApkApiListener, BdpAppContext bdpAppContext) {
        this.$listener = microApkApiListener;
        this.$mAppContext = bdpAppContext;
    }

    @Override // com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper.MicroApkApiListener
    public void fail(Integer num, String str) {
        MicroApkApiHelper.MicroApkApiListener microApkApiListener = this.$listener;
        if (microApkApiListener != null) {
            microApkApiListener.fail(num, str);
        }
        MicroApkApiHelper.INSTANCE.reportMicroApkApiError(this.$mAppContext, "requestUploadUser", false, num, str);
    }
}
