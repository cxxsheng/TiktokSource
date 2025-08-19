package com.bytedance.android.livesdkapi.room.controller;

import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;

/* loaded from: classes25.dex */
public interface ILiveMergeRoomControllerProvider extends ILiveRoomControllerProvider {
    ILiveRoomController getController(String str, String str2, ILiveRoomControllerProvider.ProviderSource providerSource);

    void substituteClearLiveRoomController(String str, String str2, ILiveRoomControllerProvider.ProviderSource providerSource);
}
