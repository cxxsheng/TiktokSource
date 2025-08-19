package com.bytedance.ug.sdk.luckydog.api.settings;

import X.InterfaceC463101kQ;
import com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public interface ILuckyDogCommonSettingsService {

    public enum Channel {
        STATIC,
        DYNAMIC,
        POLL
    }

    boolean firstSettingHasRequestBack(Channel channel);

    ArrayList<PollSettingsModel.StageConfig> getCurrentPollingSettingsDataByStageName(String str);

    PollSettingsModel.StageConfig getCurrentPollingSettingsDataByStageNameAndCid(String str, int i);

    Object getSettingsByKey(Channel channel, String str);

    <T> T getSettingsByKey(Channel channel, String str, Class<T> cls);

    <T> T getSettingsByKey(Channel channel, String str, Type type);

    void getSettingsByKey(Channel channel, List<String> list, InterfaceC463101kQ interfaceC463101kQ);

    void init();

    boolean registerPollingSettingFinishDataHandler(boolean z, IUpdateSettingFinishDataListener iUpdateSettingFinishDataListener);

    boolean registerUpdateSettingFinishHandler(Channel channel, IUpdateSettingFinishListener iUpdateSettingFinishListener);

    void release();

    boolean unRegisterUpdateSettingFinishHandlerWithKey(Channel channel, IUpdateSettingFinishListener iUpdateSettingFinishListener);

    void updateSettingIfNeededFromScene(Channel channel, String str);
}
