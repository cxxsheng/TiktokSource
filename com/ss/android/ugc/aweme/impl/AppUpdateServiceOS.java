package com.ss.android.ugc.aweme.impl;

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
import com.ss.android.ugc.aweme.main.service.IAppUpdateService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AppUpdateServiceOS implements IAppUpdateService {
    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void addUpdateCheckInterceptor() {
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void addUpdateListener(AnonymousClass1205 updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public boolean canRunInstallApkTrigger() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public boolean canShowRedDot(AbstractC192212101n redDotModel) {
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public boolean checkForUpdate(IBDNetworkTagContextProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void checkForUpdateNew(IBDNetworkTagContextProvider provider, boolean z) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    public void checkForUpdateNew(IBDNetworkTagContextProvider provider, boolean z, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void checkGuideDialogShouldShow(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void checkUpdateForPay(IBDNetworkTagContextProvider provider, C12F0 c12f0) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    public void clearRedDotShowNumForTest() {
    }

    public void clearUpdateApkForTest() {
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void downloadThenInstall(IBDNetworkTagContextProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public LegoRequest getCheckUpdateTask() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public BaseComponent<?> getSideBarShowRedDotComponent() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public C19765312Eu getUpdateInfoData() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public boolean isUpdating() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void onForceAppUpdate(String str, Activity activity, AlertDialog alertDialog, Function1<? super AlertDialog, Unit> setForeUpdateDialog) {
        Intrinsics.checkNotNullParameter(setForeUpdateDialog, "setForeUpdateDialog");
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void onRedDotClick(AbstractC192212101n redDotModel) {
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void onRedDotShow(AbstractC192212101n redDotModel) {
        Intrinsics.checkNotNullParameter(redDotModel, "redDotModel");
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void removeUpdateListener(AnonymousClass1205 updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public InterfaceC19768512Ga requestUpdateInfoAndShowDialog(IBDNetworkTagContextProvider provider, C12F1 requestScene, C19768612Gb requestParams) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void showUpdateDialog(C19765312Eu updateInfoData, C12F1 requestScene) {
        Intrinsics.checkNotNullParameter(updateInfoData, "updateInfoData");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void startCheckUpdateTask() {
    }

    @Override // com.ss.android.ugc.aweme.main.service.IAppUpdateService
    public void startInHouseCheckTask(InterfaceC19771812Hh interfaceC19771812Hh) {
    }
}
