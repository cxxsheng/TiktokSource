package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C408360Ft1;
import X.InterfaceC1728110uxi;
import androidx.fragment.app.FragmentActivity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class OpenBulletServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenBulletServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    @Subscribe
    public final void onStartBulletActivity(C408360Ft1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.c.isSameConversation(event.LIZ)) {
            return;
        }
        PlatformAbility.LIZIZ.getBullet().LJIILL((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), event.LIZ, event.LIZIZ, event.LIZJ, event.LIZLLL, event.LJ, event.LJFF, this.c);
    }
}
