package com.ss.android.ugc.aweme.face2face.v2.share_panel;

import X.AbstractC1088120eJT;
import X.C0VSS;
import X.C997903oU;
import X.InterfaceC1081140e8D;
import android.app.Activity;
import android.os.SystemClock;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;

/* loaded from: classes24.dex */
public final class F2fSharePanelChannelPresenter extends AbstractC1088120eJT {
    public long e;
    public final ChannelKey d = ChannelKey.f2f;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 294));

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        return this.d;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final void b0() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "share_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_video_share_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.v2.share_panel.F2fSharePanelChannelPresenter", "com.ss.android.ugc.aweme.face2face.v2.share_panel.F2fSharePanelChannelPresenter", "onChannelShow", "()V", "0");
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final boolean X() {
        if (this.e != 0 && SystemClock.elapsedRealtime() - this.e < 300) {
            return true;
        }
        this.e = SystemClock.elapsedRealtime();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("enter_from", C997903oU.LIZ(currentActivity));
        c0vss.LIZ.putInt("FACE_TO_FACE_ENTRANCE_INTENT_KEY", 65282);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, "//radar");
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
        return true;
    }
}
