package com.ss.android.ugc.aweme.live;

import android.content.Context;
import com.google.gson.JsonObject;
import java.util.Map;

/* loaded from: classes2.dex */
public interface ILivePluginApi {
    Map<String, String> getSettingExtraParams();

    void putCommonParams(Map<String, String> map);

    void registerResourceFinder();

    void updateSettings(Context context, JsonObject jsonObject);
}
