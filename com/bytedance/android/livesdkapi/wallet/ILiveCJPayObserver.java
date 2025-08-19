package com.bytedance.android.livesdkapi.wallet;

import java.util.Map;

/* loaded from: classes25.dex */
public interface ILiveCJPayObserver {
    void onEvent(String str, Map<String, String> map);

    void onPayCallback(LiveCJPayResult liveCJPayResult);
}
