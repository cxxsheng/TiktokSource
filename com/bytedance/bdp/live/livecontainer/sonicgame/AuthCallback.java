package com.bytedance.bdp.live.livecontainer.sonicgame;

import java.util.List;

/* loaded from: classes25.dex */
public interface AuthCallback {
    void onDeny(List<AuthResult> list);

    void onFail(String str);

    void onSuccess(List<AuthResult> list);
}
