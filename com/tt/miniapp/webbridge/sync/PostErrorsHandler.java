package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;

/* loaded from: classes4.dex */
public class PostErrorsHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public boolean canOverride() {
        return false;
    }

    @Override // X.C0JQ4
    public String act() {
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).postError(this.mArgs);
        return makeOkMsg();
    }
}
