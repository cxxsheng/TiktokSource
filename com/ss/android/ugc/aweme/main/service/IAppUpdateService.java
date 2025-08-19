package com.ss.android.ugc.aweme.main.service;

import X.AbstractC192212101n;
import X.AnonymousClass1205;
import X.C12F0;
import X.C12F1;
import X.C19765312Eu;
import X.C19768612Gb;
import X.InterfaceC19768512Ga;
import X.InterfaceC19771812Hh;
import android.app.Activity;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public interface IAppUpdateService {
    void addUpdateCheckInterceptor();

    void addUpdateListener(AnonymousClass1205 anonymousClass1205);

    boolean canRunInstallApkTrigger();

    boolean canShowRedDot(AbstractC192212101n abstractC192212101n);

    boolean checkForUpdate(IBDNetworkTagContextProvider iBDNetworkTagContextProvider);

    void checkForUpdateNew(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z);

    void checkGuideDialogShouldShow(boolean z);

    void checkUpdateForPay(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, C12F0 c12f0);

    void downloadThenInstall(IBDNetworkTagContextProvider iBDNetworkTagContextProvider);

    LegoRequest getCheckUpdateTask();

    BaseComponent<?> getSideBarShowRedDotComponent();

    C19765312Eu getUpdateInfoData();

    boolean isUpdating();

    void onForceAppUpdate(String str, Activity activity, AlertDialog alertDialog, Function1<? super AlertDialog, Unit> function1);

    void onRedDotClick(AbstractC192212101n abstractC192212101n);

    void onRedDotShow(AbstractC192212101n abstractC192212101n);

    void removeUpdateListener(AnonymousClass1205 anonymousClass1205);

    InterfaceC19768512Ga requestUpdateInfoAndShowDialog(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, C12F1 c12f1, C19768612Gb c19768612Gb);

    void showUpdateDialog(C19765312Eu c19765312Eu, C12F1 c12f1);

    void startCheckUpdateTask();

    void startInHouseCheckTask(InterfaceC19771812Hh interfaceC19771812Hh);
}
