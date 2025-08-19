package com.bytedance.sdk.account.api;

import X.C0VTY;
import X.C810030VjK;
import X.C810080VjP;

/* loaded from: classes13.dex */
public interface IBDAccount {
    String LIZ();

    String LIZIZ();

    void LIZJ(C810030VjK c810030VjK);

    String LIZLLL();

    void LJ(boolean z);

    int LJFF();

    String LJI();

    void LJII(boolean z);

    void LJIIIIZZ();

    void LJIIIZ();

    void LJIIJ(C0VTY c0vty);

    String getSecUserId();

    String getSessionKey();

    long getUserId();

    C810080VjP getUserInfo();

    boolean isLogin();

    void onReceiveLongConnectionMessage(String str);
}
