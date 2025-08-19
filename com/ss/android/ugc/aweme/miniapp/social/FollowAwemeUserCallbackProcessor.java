package com.ss.android.ugc.aweme.miniapp.social;

import android.os.Bundle;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;

/* loaded from: classes30.dex */
public final class FollowAwemeUserCallbackProcessor {
    public static final FollowAwemeUserCallbackProcessor LIZ = new FollowAwemeUserCallbackProcessor();

    public static void LIZ(AsyncIpcHandler asyncIpcHandler, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("result", "fail");
        bundle.putInt("error_code", i);
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
    }
}
