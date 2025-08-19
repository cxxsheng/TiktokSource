package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1727980uxV;
import X.InterfaceC1728110uxi;
import X.InterfaceC1728480uyJ;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class LoadMapPluginServiceLogic extends RipsServiceLogic {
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
    public LoadMapPluginServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1727980uxV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1728480uyJ.LIZ.LIZ().execute(new Runnable() { // from class: X.0uxU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    PlatformAbility.LIZIZ.getMap().LIZJ((Context) this.a.getInjectionAware().get(Context.class, null));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.servicelogic.LoadMapPluginServiceLogic$onEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog.e("im_share_location", th);
                }
            }
        });
    }
}
