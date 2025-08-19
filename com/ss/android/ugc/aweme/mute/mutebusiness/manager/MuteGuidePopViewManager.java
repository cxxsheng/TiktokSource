package com.ss.android.ugc.aweme.mute.mutebusiness.manager;

import X.C02JK;
import X.C0H3C;
import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C2006507mm;
import X.C2236151CXi;
import X.C2249841Cux;
import X.C2249941Cv7;
import X.C997103oM;
import X.InterfaceC2249851Cuy;
import X.InterfaceC2249861Cuz;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.main.manager.VolumeChangeTrigger;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteGuidePopViewManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteOpenDouyinConfigsSettings;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide.MuteInnerPushManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MuteGuidePopViewManager implements InterfaceC2249851Cuy, InterfaceC2249861Cuz {
    public static boolean c;
    public static final MuteGuidePopViewManager a = new MuteGuidePopViewManager();
    public static int b = -1;
    public static long d = -1;

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterBackground() {
    }

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterForeground() {
        if (C2236151CXi.LIZ && C2249941Cv7.b) {
            MuteVolumeObserverManager muteVolumeObserverManager = MuteVolumeObserverManager.a;
            Integer numLIZJ = MuteVolumeObserverManager.LIZJ();
            if (numLIZJ != null) {
                int iIntValue = numLIZJ.intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cold start volume is ");
                sb.append(iIntValue);
                C02JK.LIZIZ(StringBuilderCache.release(sb), new String[]{"a_log"});
                b = iIntValue;
            }
        }
        MuteVolumeObserverManager muteVolumeObserverManager2 = MuteVolumeObserverManager.a;
        MuteVolumeObserverManager.LIZIZ(new C0H3C() { // from class: X.1Cuw
            @Override // X.C0H3C
            public final void LIZ(int i) {
                if (C2249841Cux.b) {
                    C02JK.LIZIZ("volume change, check should show mute guide", new String[]{"a_log"});
                    MuteGuidePopViewManager.LIZIZ();
                }
            }
        });
        if (C2249841Cux.b && C2249841Cux.c) {
            C02JK.LIZIZ("hot launch volume change, check should show mute guide", new String[]{"a_log"});
            LIZIZ();
        }
    }

    public static void LIZIZ() {
        int iLIZLLL;
        int iIntValue;
        ComponentActivity componentActivity;
        long jCurrentTimeMillis = (System.currentTimeMillis() - d) / 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch time to now cost ");
        sb.append(jCurrentTimeMillis);
        sb.append(" s");
        C02JK.LIZIZ(StringBuilderCache.release(sb), new String[]{"a_log"});
        if (C2236151CXi.LIZ) {
            C2006507mm c2006507mm = (C2006507mm) MuteOpenDouyinConfigsSettings.LIZ.getValue();
            if (c2006507mm != null) {
                iLIZLLL = c2006507mm.LIZLLL();
            } else {
                iLIZLLL = 10;
            }
            if (jCurrentTimeMillis <= iLIZLLL && d > 0) {
                MuteInnerPushManager muteInnerPushManager = MuteInnerPushManager.INSTANCE;
                if (muteInnerPushManager.shouldShowMuteDialogTimeOpt() && PopViewManager.LJI(EnterHomeTrigger.LIZ).isEmpty() && PopViewManager.LJI(AppForegroundTrigger.LIZ).isEmpty()) {
                    MuteVolumeObserverManager muteVolumeObserverManager = MuteVolumeObserverManager.a;
                    Integer numLIZJ = MuteVolumeObserverManager.LIZJ();
                    if (numLIZJ != null) {
                        iIntValue = numLIZJ.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
                    Pair<Boolean, Integer> pair = FeedSmartVolumeManagerV2.LJIJ;
                    if (pair != null && pair.getFirst().booleanValue() && !muteInnerPushManager.volumeChangeBeyondLimit(pair.getSecond().intValue(), iIntValue)) {
                        C02JK.LIZIZ("volume change unsatisfied", new String[]{"a_log"});
                        return;
                    }
                    if (!muteInnerPushManager.volumeChangeBeyondLimit(b, iIntValue)) {
                        return;
                    }
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity instanceof FragmentActivity) {
                        componentActivity = (ComponentActivity) topActivity;
                    } else {
                        componentActivity = null;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isColdBoot", true);
                    if (componentActivity != null) {
                        VolumeChangeTrigger volumeChangeTrigger = VolumeChangeTrigger.LIZ;
                        volumeChangeTrigger.getClass();
                        PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(volumeChangeTrigger)}, new ALambdaS878S0100000_47(bundle, 195));
                        C112K c112k = C112J.LIZJ;
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        PopViewManager.LJIILL(C112K.LIZ(c112k, applicationContext, componentActivity), volumeChangeTrigger);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2249851Cuy
    public final void LIZ(int i) {
        String str;
        if (c) {
            return;
        }
        boolean z = true;
        c = true;
        if (i == 25) {
            C02JK.LIZIZ("volume down is clicked and is in foreground? : " + C2249841Cux.b, new String[]{"a_log"});
        } else {
            z = false;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str = "turn_down";
        } else {
            str = "turn_up";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        eventMapBuilderNewBuilder.appendParam("duration", iCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_system_volume_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteGuidePopViewManager", "com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteGuidePopViewManager", "onVolumeKeyClick", "(I)V", "0");
    }
}
