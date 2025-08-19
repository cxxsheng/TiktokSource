package com.bytedance.caijing.sdk.infra.base.api.network;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface CJNetworkService extends ICJService {

    public interface NetStateChangeListener {
        void onChange(NetWorkState netWorkState);
    }

    String getNetType(Context context);

    boolean isAvailable(Context context);

    boolean isWifi(Context context);

    void registerNetStateChangeListener(NetStateChangeListener netStateChangeListener);

    void unRegisterNetStateChangeListener(NetStateChangeListener netStateChangeListener);
}
