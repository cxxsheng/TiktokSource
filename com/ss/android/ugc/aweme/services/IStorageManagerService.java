package com.ss.android.ugc.aweme.services;

import X.InterfaceC2221041Bpb;
import android.app.Activity;
import java.util.List;

/* loaded from: classes5.dex */
public interface IStorageManagerService {

    public interface StorageClearScene {
        void markerClearScene(String str);
    }

    void cleanTempFiles(String str);

    List<InterfaceC2221041Bpb> getStorageList();

    boolean isReinforceStorageManagementEnabled();

    void launchDiskManagerActivity();

    void showStorageFullDialog();

    void showStorageFullDialog(Activity activity);
}
