package com.tt.miniapp.permission.subpage.microapk;

import X.C0J6I;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper;

/* loaded from: classes4.dex */
public final class MicroApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1 implements MicroApkApiHelper.MicroApkApiListener {
    public final /* synthetic */ MicroApkApiHelper.MicroApkApiListener $listener;
    public final /* synthetic */ BdpAppContext $mAppContext;

    @Override // com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper.MicroApkApiListener
    public void success(C0J6I c0j6i) {
        this.$listener.success(c0j6i);
        MicroApkApiHelper.INSTANCE.reportMicroApkApiError(this.$mAppContext, "requestSetProactiveMsgConfig", true, null, null);
    }

    public MicroApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1(MicroApkApiHelper.MicroApkApiListener microApkApiListener, BdpAppContext bdpAppContext) {
        this.$listener = microApkApiListener;
        this.$mAppContext = bdpAppContext;
    }

    @Override // com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper.MicroApkApiListener
    public void fail(Integer num, String str) {
        this.$listener.fail(num, str);
        MicroApkApiHelper.INSTANCE.reportMicroApkApiError(this.$mAppContext, "requestSetProactiveMsgConfig", false, num, str);
    }
}
