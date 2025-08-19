package com.bytedance.ttcjpaysdk.code.common.api;

import com.bytedance.caijing.sdk.infra.base.api.env.OnAppBackGroundListener;

/* loaded from: classes35.dex */
public interface IAppAbility extends IHostAbility {
    boolean isAppBackground();

    boolean isAppHot();

    void registerAppBackgroundListener(OnAppBackGroundListener onAppBackGroundListener);

    void unRegisterAppBackgroundListener(OnAppBackGroundListener onAppBackGroundListener);
}
