package com.ss.android.ugc.aweme.base.ui.bridge;

import X.AbstractC837770Wmy;
import X.C0XP8;
import X.C1BNM;
import X.C1BQJ;
import X.C1BQU;
import X.C1BQW;
import X.C1BS8;
import X.C1BT3;
import X.C1BUN;
import X.C1BUQ;
import X.C1BUR;
import X.C1FFD;
import X.C1FK6;
import X.C2207911BMs;
import X.C2209221BRt;
import X.C2307651FEi;
import X.InterfaceC19822612aL;
import X.InterfaceC2207221BKb;
import X.InterfaceC2211051BYu;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.config.ITabColorThemeManagerProxy;

/* loaded from: classes42.dex */
public interface IHomeStructCommonBridgeService {
    boolean A7();

    String B7(boolean z);

    C1BT3 C7();

    boolean D7(C1BUN c1bun, String str, boolean z, String str2);

    C1BS8 E7();

    boolean F7();

    ITabColorThemeManagerProxy G7();

    C1FFD H7();

    C1BUQ I7(C1BNM c1bnm, C1BUR c1bur);

    C1BQW J7(C1BNM c1bnm, C1BQU c1bqu);

    String K7(int i);

    boolean L7(String str);

    String LIZ(String str);

    long LIZIZ();

    String LIZJ();

    C2307651FEi LIZLLL(String str);

    InterfaceC19822612aL LJ(String str, CommonForceTrigger commonForceTrigger);

    String M7(Fragment fragment);

    String N7(FragmentActivity fragmentActivity);

    Bundle O7(TabRouteConfig tabRouteConfig);

    C0XP8 P7(String str);

    int Q7();

    String R7();

    boolean S7();

    boolean T7();

    C1FK6 U7();

    C1BQJ V7(C2209221BRt c2209221BRt);

    String W7();

    Object X7();

    String Y7();

    void Z7(View view);

    String a8();

    InterfaceC2207221BKb b8(C2207911BMs c2207911BMs);

    InterfaceC2211051BYu c8(Context context, ViewGroup viewGroup);

    boolean d8();

    AbstractC837770Wmy e8();

    boolean f8(String str);

    String getCurUserId();

    String getServerDeviceId();

    boolean isFoldDevice();

    boolean isMainActivity(Activity activity);

    boolean y7(String str);

    boolean z7();
}
