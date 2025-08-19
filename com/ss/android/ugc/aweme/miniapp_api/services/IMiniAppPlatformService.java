package com.ss.android.ugc.aweme.miniapp_api.services;

import com.bytedance.sync.interfaze.ISyncClient;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import java.util.Map;

/* loaded from: classes30.dex */
public interface IMiniAppPlatformService {
    void addMicroAppAnchor(MicroAppModel microAppModel, AddMicroAppAnchorCallback addMicroAppAnchorCallback);

    void addMicroAppAnchorDirectly(MicroAppModel microAppModel, AddMicroAppAnchorCallback addMicroAppAnchorCallback);

    Map<String, String> getByteSyncCommonParams();

    Object getMiniAppCardEntryService();

    Object getOfficialMiniAppCardEntryService();

    Class<?> getSideBarEntranceClazz();

    void handleByteSyncData(ISyncClient.Data data);

    void reportMiniAppHomepageSideBar(JsonObject jsonObject);
}
