package com.ss.android.ugc.aweme.mute.mutebusiness.manager;

import X.AbstractC1292820jdd;
import X.C02JK;
import X.C0HU0;
import X.C1292570jdE;
import X.C1862190yRy;
import X.C21337418Vl;
import X.C2249841Cux;
import X.C2249891Cv2;
import X.C2249941Cv7;
import X.C2249951Cv8;
import X.C2250101CvN;
import X.C871930Y2i;
import X.C928050a9I;
import X.InterfaceC2249861Cuz;
import X.InterfaceC2249871Cv0;
import X.InterfaceC2249901Cv3;
import X.InterfaceC2249911Cv4;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.IMuteRemindManager;
import com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class MuteRemindManager extends AbstractC1292820jdd implements InterfaceC2249861Cuz, IMuteModeChangeListener, InterfaceC2249901Cv3, InterfaceC2249911Cv4, InterfaceC2249871Cv0, IMuteRemindManager {
    public static boolean b;
    public static boolean d;
    public static final MuteRemindManager a = new MuteRemindManager();
    public static long c = -1;

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteRemindManager
    public final void LIZLLL() {
        b = false;
    }

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterBackground() {
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
    public final void onMuteModeStatusChanged(int i) {
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteRemindManager
    public final boolean LIZIZ() {
        return C2249951Cv8.d;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteRemindManager
    public final boolean LJFF() {
        return b;
    }

    @Override // X.AbstractC1292820jdd
    public final void LJI() throws JSONException {
        C02JK.LIZIZ("mute remind manager on render", new String[]{"a_log"});
        if (!C2249891Cv2.b) {
            LJIIIIZZ();
        }
    }

    public static boolean LJII() {
        if ((System.currentTimeMillis() - c) / 1000 <= 180 || !C0HU0.LIZ) {
            return false;
        }
        MuteModeUtils muteModeUtils = MuteModeUtils.LIZ;
        if (!MuteModeUtils.LJFF() || !MuteFunctionSwitchManager.LIZ() || !ABManager.getInstance().getBooleanValue(true, "mute_aweme_feed_button_showing_opt", 31744, false)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterForeground() throws JSONException {
        if (C2249941Cv7.b) {
            MuteExternalEventListenersManager muteExternalEventListenersManager = MuteExternalEventListenersManager.a;
            ((CopyOnWriteArrayList) C1292570jdE.LIZ.LIZ).add(new AbstractC1292820jdd[]{this}[0]);
        }
        if (LJII() && C2249841Cux.b && C2249841Cux.c) {
            C02JK.LIZIZ("try show remind when douyin back to front", new String[]{"a_log"});
            LJIIIZ(null, true);
        }
    }

    public final void LJIIIIZZ() throws JSONException {
        if (C2249941Cv7.b) {
            C02JK.LIZIZ("cold launch try show remind", new String[]{"a_log"});
            LJIIIZ(null, true);
            C2249941Cv7.b = false;
        } else if (C2249951Cv8.c) {
            C02JK.LIZIZ("hot launch try show remind", new String[]{"a_log"});
            LJIIIZ(null, true);
            C2249951Cv8.c = false;
        } else if (C2250101CvN.LIZ) {
            C02JK.LIZIZ("short hot launch try show remind", new String[]{"a_log"});
            LJIIIZ(null, true);
            C2250101CvN.LIZ = false;
        } else if (d) {
            C02JK.LIZIZ("mute recover try show remind", new String[]{"a_log"});
            LJIIIZ(AFLambdaS346S0000000_48.get$arr$(415), false);
        }
        C02JK.LIZIZ("trigger remind but cannot show", new String[]{"a_log"});
        C2249951Cv8.d = false;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteRemindManager
    public final void setRemindRemoveDueToMuteCancel(boolean z) {
        d = z;
    }

    @Override // X.InterfaceC2249871Cv0
    public final void LIZ(C21337418Vl c21337418Vl) throws JSONException {
        if ((c21337418Vl != null && c21337418Vl.LIZ) || !C2249891Cv2.b) {
            return;
        }
        C02JK.LIZIZ("splash finish trigger remind", new String[]{"a_log"});
        LJIIIIZZ();
    }

    @Override // X.InterfaceC2249911Cv4
    public final void LIZJ(C871930Y2i event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C2249891Cv2.c && !C2249891Cv2.b) {
            if (C2249951Cv8.d || C2249941Cv7.b) {
                C02JK.LIZIZ("resume play trigger remind", new String[]{"a_log"});
                LJIIIIZZ();
            }
        }
    }

    @Override // X.InterfaceC2249901Cv3
    public final void LJ(C928050a9I event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C2249891Cv2.c && !C2249891Cv2.b) {
            if (C2249951Cv8.d || C2249941Cv7.b) {
                C02JK.LIZIZ("live resume trigger remind", new String[]{"a_log"});
                LJIIIIZZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
    public final void onMuteModeHearVoiceStatusChanged(boolean z) throws JSONException {
        if (z) {
            d = true;
            C02JK.LIZIZ("remove mute remind", new String[]{"a_log"});
            EventBusWrapper.postSticky(new C1862190yRy(false, true));
        } else {
            if (!d) {
                return;
            }
            LJIIIIZZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(kotlin.jvm.functions.Function0 r7, boolean r8) throws org.json.JSONException {
        /*
            com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils r0 = com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils.LIZ
            boolean r0 = com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils.LJFF()
            r6 = 0
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            r2 = 1
            if (r0 == 0) goto L35
            r0.LLJJJIL()
            java.util.HashMap<java.lang.Long, java.lang.Long> r0 = X.C0UY3.LIZ
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L35
            java.lang.String r1 = "live"
        L1f:
            X.1CvH r0 = new X.1CvH
            r0.<init>(r1)
            r0.LIZJ()
            X.0yRy r0 = new X.0yRy
            r0.<init>(r2, r8)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.postSticky(r0)
            if (r7 == 0) goto L34
            r7.invoke()
        L34:
            return
        L35:
            java.lang.String r1 = "video"
            goto L1f
        L38:
            java.lang.String r0 = "app_log"
            java.lang.String[] r5 = new java.lang.String[]{r0}
            java.lang.String r0 = "try show remind, global mute is false"
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            r4.append(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "has mute experience: "
            r1.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils.LJFF()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.append(r0)
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "in mute mode: "
            r3.append(r0)
            X.0b4r r2 = com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils.LIZJ
            if (r2 != 0) goto L77
            X.0b4r r2 = new X.0b4r
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r6)
            r2.<init>(r1, r0)
        L77:
            java.lang.Boolean r0 = r2.LIZ
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r4.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "MuteBusinessMonitor"
            r1.<init>(r0)
            java.lang.StackTraceElement[] r1 = r1.getStackTrace()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            java.lang.String r0 = " "
            r2.append(r0)
            java.util.Iterator r1 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r1)
        La8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r1.next()
            r2.append(r0)
            java.lang.String r0 = "\n\t"
            r2.append(r0)
            goto La8
        Lbb:
            java.lang.String r1 = r2.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.String r0 = "mute_open_douyin"
            X.C02JK.LIZ(r0, r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteRemindManager.LJIIIZ(kotlin.jvm.functions.Function0, boolean):void");
    }
}
