package com.ss.android.ugc.aweme.feed.wormhole;

import X.C0ZVZ;
import X.C904870ZVa;
import X.InterfaceC904770ZUq;
import android.os.SystemClock;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveRevLinkFeedPlayOptConfig;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class PlayCachePreview implements InterfaceC904770ZUq {
    public static final PlayCachePreview$Companion$cacheSeiMap$1 LIZ = new PlayCachePreview$Companion$cacheSeiMap$1();

    @Override // X.InterfaceC904770ZUq
    public final void onUnBind() {
        enable();
    }

    @Override // X.InterfaceC904770ZUq
    public final boolean enable() {
        ILiveService liveService = TTLiveService.getLiveService();
        if ((liveService == null || !Intrinsics.areEqual(liveService.getLiveSettingValue("live_rev_player_sei_cache_enable", Boolean.FALSE), Boolean.TRUE)) && !LiveRevLinkFeedPlayOptConfig.enabled()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC904770ZUq
    public final String LIZ(String str) {
        C904870ZVa c904870ZVa;
        if (!enable() || str == null || (c904870ZVa = (C904870ZVa) LIZ.get((Object) str)) == null) {
            return null;
        }
        return c904870ZVa.LIZ;
    }

    @Override // X.InterfaceC904770ZUq
    public final void LIZIZ(String str) {
        C904870ZVa c904870ZVa;
        if (enable() && str != null && (c904870ZVa = (C904870ZVa) LIZ.get((Object) str)) != null) {
            c904870ZVa.LIZIZ = true;
        }
    }

    @Override // X.InterfaceC904770ZUq
    public final void LIZLLL(String str) {
        C904870ZVa c904870ZVa;
        if (enable() && str != null && (c904870ZVa = (C904870ZVa) LIZ.get((Object) str)) != null) {
            c904870ZVa.LIZIZ = true;
        }
    }

    @Override // X.InterfaceC904770ZUq
    public final boolean LJ(String str) {
        if (!enable()) {
            return false;
        }
        if (!C0ZVZ.LIZIZ(str) && !C0ZVZ.LIZ(str)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC904770ZUq
    public final void LJFF(String str) {
        C904870ZVa c904870ZVa;
        if (enable() && str != null && (c904870ZVa = (C904870ZVa) LIZ.get((Object) str)) != null) {
            c904870ZVa.LIZJ = SystemClock.uptimeMillis();
        }
    }

    @Override // X.InterfaceC904770ZUq
    public final void LIZJ(String str, String str2) {
        String str3;
        if (enable() && str != null && str2 != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "\\\"ver\\\":2", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) {
                PlayCachePreview$Companion$cacheSeiMap$1 playCachePreview$Companion$cacheSeiMap$1 = LIZ;
                C904870ZVa c904870ZVa = (C904870ZVa) playCachePreview$Companion$cacheSeiMap$1.get((Object) str);
                if (c904870ZVa == null) {
                    playCachePreview$Companion$cacheSeiMap$1.put(str, new C904870ZVa(str2));
                    return;
                }
                if (c904870ZVa.LIZIZ) {
                    c904870ZVa.LIZIZ = false;
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null && Intrinsics.areEqual(liveService.getLiveSettingValue("live_rev_player_sei_cache_report", Boolean.FALSE), Boolean.TRUE) && c904870ZVa.LIZJ > 0 && SystemClock.uptimeMillis() - c904870ZVa.LIZJ > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        c904870ZVa.LIZJ = SystemClock.uptimeMillis();
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("event_type", "link_sei_cache_change");
                        pairArr[1] = TuplesKt.to("room_id", str);
                        if ((C0ZVZ.LIZJ(str2) && LJ(c904870ZVa.LIZ)) || ((LJ(str2) && C0ZVZ.LIZJ(c904870ZVa.LIZ)) || ((C0ZVZ.LIZIZ(str2) && C0ZVZ.LIZ(c904870ZVa.LIZ)) || (C0ZVZ.LIZ(str2) && C0ZVZ.LIZIZ(c904870ZVa.LIZ))))) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        pairArr[2] = TuplesKt.to("status", str3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_rd_revenue_link_metrics", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.feed.wormhole.PlayCachePreview", "com.ss.android.ugc.aweme.feed.wormhole.PlayCachePreview", "cacheSei", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                }
                c904870ZVa.LIZ = str2;
            }
        }
    }
}
