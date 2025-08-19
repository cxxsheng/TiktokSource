package com.bytedance.android.livesdkapi.roomplayer;

import java.util.HashMap;

/* loaded from: classes5.dex */
public interface WtnPlayCallback {
    void onFail(String str);

    void onSuccess(String str, HashMap<String, Object> map);
}
