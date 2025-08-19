package com.ss.android.ugc.aweme.album.ilasdk;

import X.C1G59;
import X.C530450KkS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes9.dex */
public final class ComplianceEventListener {
    public static final ComplianceEventListener LIZ = new ComplianceEventListener();

    @Subscribe
    public final void onGuestModeChangeEvent(GuestModeChangeEvent guestModeChangeEvent) {
        if (guestModeChangeEvent != null) {
            ILASDKInitializer.LIZ.getClass();
            if (ILASDKInitializer.LIZIZ) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ComplianceEventListener] teen mode change! cur model:");
                sb.append(guestModeChangeEvent.getStatus());
                sb.append('!');
                C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
                if (guestModeChangeEvent.getStatus()) {
                    ThreadExtensionKt.LIZIZ(AFLambdaS314S0000000_16.get$arr$(77));
                }
            }
        }
    }

    @Subscribe
    public final void onTeenModeChangeEvent(TeenageModeChangeEvent teenageModeChangeEvent) {
        if (teenageModeChangeEvent != null) {
            ILASDKInitializer.LIZ.getClass();
            if (ILASDKInitializer.LIZIZ) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ComplianceEventListener] teen mode change! cur model:");
                sb.append(teenageModeChangeEvent.getStatus());
                sb.append('!');
                C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
                if (teenageModeChangeEvent.getStatus()) {
                    ThreadExtensionKt.LIZIZ(AFLambdaS314S0000000_16.get$arr$(78));
                }
            }
        }
    }
}
