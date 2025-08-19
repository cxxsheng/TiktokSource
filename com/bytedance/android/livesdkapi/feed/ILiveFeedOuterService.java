package com.bytedance.android.livesdkapi.feed;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.feed.LiveFeedOuterService")
/* loaded from: classes37.dex */
public interface ILiveFeedOuterService extends IService {
    Context appContext();

    Fragment createDrawerFeedFragment();

    Fragment createLiveFeedFragment();

    Locale currentLocale();

    void delayInit();

    void feedProtoInit();

    IService feedUrlService();

    Map<String, String> getSettingExtraParams();

    boolean hasShowFlowRemindInOneMonth(Context context);

    void init();

    void putCommonParams(Map<String, String> map);

    void setAppContext(Context context);

    boolean showRecordPublishChannelDot(Context context);

    void updateFlowRemind(Context context);

    void updateRecordPublishChannel(Context context);

    void updateSettings(Context context, JsonObject jsonObject);
}
