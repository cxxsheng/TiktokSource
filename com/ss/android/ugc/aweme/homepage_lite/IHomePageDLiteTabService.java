package com.ss.android.ugc.aweme.homepage_lite;

import X.InterfaceC1140790fgQ;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public interface IHomePageDLiteTabService {
    String getCurrentPageName();

    boolean hasShowLuckyEntranceGuide();

    void initUGTaskCardPitayaTollCallBack(InterfaceC1140790fgQ interfaceC1140790fgQ);

    void invokeOnTaskDismiss();

    boolean isCameraBottomEntrance();

    boolean isCameraRightFirstEntrance();

    boolean isLuckyBagBottomEntrance();

    boolean isLuckyBagRightFirstEntrance();

    boolean isTopRightLuckyBagBubbleShowing();

    void showPopViewCallBack(Function0<Unit> function0, Function0<Unit> function02);
}
