package com.ss.android.ugc.aweme.hotsoon.flame.api;

import X.C1166630gM6;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public interface IFlameService {
    PublishCallback createPublishTaskCallback();

    QUIModule getFeedFlameIncomeTipsModule(int i);

    QUIModule getFeedSendFlameModule(int i, int i2);

    Map<String, Class<?>> getFlameTaskExecutors();

    MutableLiveData<C1166630gM6> getTaskStartSearchData();

    boolean isBlockIncentiveSendEntrance();

    void sendClickFlameBoardEntranceEvent(String str, String str2, String str3, String str4, String str5);

    void sendFlame(HashMap<String, String> map, boolean z, Function1<? super Long, Unit> function1);
}
