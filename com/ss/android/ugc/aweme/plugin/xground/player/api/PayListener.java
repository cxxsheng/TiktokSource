package com.ss.android.ugc.aweme.plugin.xground.player.api;

import java.util.Map;

/* loaded from: classes12.dex */
public interface PayListener {
    void onPayResult(int i, String str, Map<String, String> map);

    void onPayStart(Map<String, String> map);
}
