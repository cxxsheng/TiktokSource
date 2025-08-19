package com.ss.android.ugc.campaign.api.coin;

import X.C1107600eot;
import X.C1107670ep0;
import X.InterfaceC1107320eoR;
import X.InterfaceC1292220jcf;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes19.dex */
public interface ICoinGlobalManager extends InterfaceC1107320eoR {
    void afterBoot();

    void clearManagers(Fragment fragment, C1107600eot c1107600eot);

    InterfaceC1292220jcf createNetworkPartner();

    boolean curPageOpt();

    void eventShowFunnel(String str, String str2);

    Rect getCoinPendantPosition();

    C1107670ep0 getUnloginCoinPendantConfig();

    InterfaceC1107320eoR newCoinPendantManager(LifecycleOwner lifecycleOwner, Fragment fragment);

    @Override // X.InterfaceC1107320eoR
    /* synthetic */ void onClickBubbleEvent(String str);

    @Override // X.InterfaceC1107320eoR
    /* synthetic */ void onShowBubbleEvent(String str);

    void setTeenModeTurnOffStatus(boolean z);
}
