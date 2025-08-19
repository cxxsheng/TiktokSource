package com.ss.android.ugc.aweme.plugin.xground.player.api;

import java.util.Map;

/* loaded from: classes12.dex */
public interface AuthListener {
    void onAuthResult(int i, String str, Map<String, String> map);

    void onAuthStart();

    void onLoginResult(int i, String str);
}
