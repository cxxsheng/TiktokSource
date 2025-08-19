package com.bytedance.android.livesdkapi;

import X.C07LA;
import X.C07MI;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.List;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.dislike.LiveLongPressPanelService")
/* loaded from: classes16.dex */
public interface ILiveLongPressPanelService extends IService {
    void clickDouPlus(long j, String str, Context context);

    boolean enableDouplus();

    C07MI getFeedLongPressPanelParams(C07MI c07mi, Room room, Map<String, String> map);

    List<String> getLiveFeedItemList();

    int getLiveLongPressPanelStyle();

    boolean isNewLiveLongPressPanelEnable();

    boolean isUnloginPanelAlign2New();

    void logDouPlusShow(int i);

    boolean needLogin(C07LA c07la);
}
