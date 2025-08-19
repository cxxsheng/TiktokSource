package com.ss.android.ugc.aweme.teen.recommendfeed.ui;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeDotEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.SubscribeGuideHelper;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenSubscribePresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenSubscribeFeedFragment$observeLoginAndLogout$1 extends FunctionReferenceImpl implements Function4<Integer, Boolean, Integer, User, Unit> {
    public TeenSubscribeFeedFragment$observeLoginAndLogout$1(Object obj) {
        super(4, obj, TeenSubscribeFeedFragment.class, "onAccountResult", "onAccountResult(IZILcom/ss/android/ugc/aweme/profile/model/User;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool, Integer num2, User user) {
        invoke(num.intValue(), bool.booleanValue(), num2.intValue(), user);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, boolean z, int i2, User user) {
        TeenSubscribeFeedFragment teenSubscribeFeedFragment = (TeenSubscribeFeedFragment) this.receiver;
        teenSubscribeFeedFragment.getClass();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    EventBusWrapper.post(new SubscribeDotEvent(0));
                    teenSubscribeFeedFragment.getStatusView().showEmpty();
                    teenSubscribeFeedFragment.G = false;
                    teenSubscribeFeedFragment.XV(false);
                    return;
                }
                return;
            }
            EventBusWrapper.post(new SubscribeDotEvent(0));
            teenSubscribeFeedFragment.G = false;
            return;
        }
        SubscribeGuideHelper.LIZIZ();
        if (!teenSubscribeFeedFragment.G && z) {
            teenSubscribeFeedFragment.M.getValue().getClass();
            TeenSubscribePresenter.LIZLLL();
        }
        teenSubscribeFeedFragment.XV(true);
    }
}
