package com.bytedance.android.livesdk.toolbarservice.api;

import X.C1623220sEX;
import X.InterfaceC1623130sEO;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes27.dex */
public interface IToolbarPlatformService extends IService {
    void doubleCheckToolbarData(IRoom iRoom, DataCenter dataCenter, Function2<? super String, ? super ILiveToolbarData, Unit> function2);

    InterfaceC1623130sEO getBottomToolbarLogImpl();

    void onInitToolbarData(DataCenter dataCenter);

    void registerPlaceHold(DataCenter dataCenter, C1623220sEX c1623220sEX);
}
