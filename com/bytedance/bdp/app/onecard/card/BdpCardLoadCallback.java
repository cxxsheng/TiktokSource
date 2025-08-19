package com.bytedance.bdp.app.onecard.card;

import java.util.Map;

/* loaded from: classes43.dex */
public interface BdpCardLoadCallback {
    void onFail(int i, String str, Exception exc);

    void onStageInfo(String str, Map<String, String> map);

    void onSuccess(BdpCard bdpCard, String str);
}
