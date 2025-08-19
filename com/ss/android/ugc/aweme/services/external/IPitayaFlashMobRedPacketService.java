package com.ss.android.ugc.aweme.services.external;

import androidx.lifecycle.LiveData;

/* loaded from: classes5.dex */
public interface IPitayaFlashMobRedPacketService {

    public static final class DefaultImpls {
    }

    LiveData<String> getReceivedRedPacketAction();

    void handleDeleteActionCallBack(String str, int i, String str2);

    void handlePrivacyActionCallBack(String str, int i, String str2);

    boolean isWeakNetConnectionType();

    void mobPitayaRedPacketJsbEvent(boolean z, int i, String str, Integer num);

    void registerDeleteActionCallback(IPitayaFlashMobRedPacketAction iPitayaFlashMobRedPacketAction);

    void registerPrivacyActionCallback(IPitayaFlashMobRedPacketAction iPitayaFlashMobRedPacketAction);

    void removeDeleteActionList();

    void removePrivacyActionList();

    void setReceivedRedPacketAction(String str);
}
