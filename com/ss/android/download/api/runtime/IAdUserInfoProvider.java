package com.ss.android.download.api.runtime;

import X.InterfaceC2252441Cz9;
import android.content.Context;
import com.ss.android.download.api.model.AppInfo;

/* loaded from: classes35.dex */
public interface IAdUserInfoProvider {
    AppInfo getAppUserInfo();

    String getCurrentTelecomCarrier();

    boolean hasLogin();

    void login(Context context, InterfaceC2252441Cz9 interfaceC2252441Cz9);

    void logout(Context context);
}
