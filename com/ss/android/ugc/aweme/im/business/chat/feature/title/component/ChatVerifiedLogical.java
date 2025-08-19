package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C1721570unA;
import X.C1853250yDY;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class ChatVerifiedLogical extends BasicRipsLogic<C1721570unA> {
    public final SingleSessionInfo singleSessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        EventBusWrapper.register(this);
        updateState();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        updateState();
    }

    private final void updateState() {
        setState(new ALambdaS918S0100000_34(this, 468));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        updateState();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserUpdate(C1853250yDY event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        IMUser fromUser = this.singleSessionInfo.getFromUser();
        if (fromUser != null) {
            uid = fromUser.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, event.LIZ)) {
            updateState();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatVerifiedLogical(InjectionAware injectionAware, SingleSessionInfo singleSessionInfo) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(singleSessionInfo, "singleSessionInfo");
        this.singleSessionInfo = singleSessionInfo;
    }
}
