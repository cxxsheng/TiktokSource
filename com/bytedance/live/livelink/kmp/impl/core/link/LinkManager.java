package com.bytedance.live.livelink.kmp.impl.core.link;

import X.C0P1E;
import X.C0P1F;
import X.C0P1K;
import X.C0P1M;
import X.C0P1Y;
import X.C0P20;
import X.C0P22;
import X.C0P2L;
import X.C0P2M;
import X.C0P2N;
import X.C0P2V;
import X.C0P34;
import X.C0P35;
import X.C0P3F;
import X.C0P3H;
import X.C0P3W;
import X.C0P4N;
import X.C0P5A;
import X.C0P9S;
import X.C642290P1c;
import X.C642610P2i;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642480P1v;
import X.InterfaceC642500P1x;
import X.InterfaceC642540P2b;
import X.InterfaceC642630P2k;
import X.InterfaceC642710P2s;
import X.InterfaceC642730P2u;
import X.InterfaceC642740P2v;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.config.InteractMode;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.core.mixer.FrameType;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion;
import com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.PublishState;
import com.ss.bytertc.engine.data.PublishStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.MediaTypeEnhancementConfig;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.ALambdaS21S1210000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS67S2100000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LinkManager implements InterfaceC642500P1x {
    public static final /* synthetic */ int LJIIJ = 0;
    public final InterfaceC642470P1u LIZ;
    public final Set<String> LIZIZ;
    public final AtomicBoolean LIZJ;
    public final AtomicBoolean LIZLLL;
    public C0P3W LJ;
    public final AtomicBoolean LJFF;
    public C0P3W LJI;
    public final AtomicBoolean LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC642500P1x
    public final String LJI() {
        return LJIILL();
    }

    public final C0P1M LJIILIIL() {
        return this.LIZ.LIZ();
    }

    public final InterfaceC642410P1o LJIILJJIL() {
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null) {
            return interfaceC642090P0iLJIIZILJ.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC642500P1x
    public final void LJFF() {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-startPushData", new ALambdaS846S0100000_15(this, 534));
        }
    }

    public final void LJJ() {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-release", new ALambdaS846S0100000_15(this, 533));
        }
    }

    @Override // X.InterfaceC642500P1x
    public final int stopNetworkDetection() {
        C0P9S.LIZJ("LinkManager", "stopNetworkDetection");
        InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = LJIILJJIL();
        if (interfaceC642410P1oLJIILJJIL != null) {
            return interfaceC642410P1oLJIILJJIL.stopNetworkDetection();
        }
        return -1;
    }

    public final String LJIILL() {
        String str;
        C0P2N c0p2n;
        C0P2M c0p2m;
        C0P35 c0p35LIZJ = this.LIZ.LIZJ();
        if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null) {
            str = c0p2m.LIZIZ;
        } else {
            str = null;
        }
        return String.valueOf(str);
    }

    public final boolean LJIJJLI() {
        MixStreamType mixStreamTypeLJI;
        C0P1M c0p1mLJIILIIL = LJIILIIL();
        if (c0p1mLJIILIIL != null && c0p1mLJIILIIL.LJII()) {
            C0P1M c0p1mLJIILIIL2 = LJIILIIL();
            Character characterLIZIZ = null;
            if (c0p1mLJIILIIL2 != null) {
                mixStreamTypeLJI = c0p1mLJIILIIL2.LJI();
            } else {
                mixStreamTypeLJI = null;
            }
            if (mixStreamTypeLJI == MixStreamType.SERVER_MIX) {
                C0P1M c0p1mLJIILIIL3 = LJIILIIL();
                if (c0p1mLJIILIIL3 != null) {
                    characterLIZIZ = c0p1mLJIILIIL3.LIZIZ();
                }
                if (characterLIZIZ == Character.ANCHOR) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LJJIFFI() {
        int iIntValue;
        Integer num;
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 535);
            C0P1M c0p1mLJIILIIL = LJIILIIL();
            if (c0p1mLJIILIIL != null) {
                Object objLIZ = C0P1F.LIZ(c0p1mLJIILIIL, c0p1mLJIILIIL.LIZ, "logReportInterval");
                if ((objLIZ instanceof Integer) && (num = (Integer) objLIZ) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = c0p1mLJIILIIL.LJJIJIL;
                }
            } else {
                iIntValue = 5;
            }
            c0p3fLJIJI.LIZ(iIntValue * 1000, "LinkManager interact stats report", aLambdaS846S0100000_15);
        }
    }

    public final void LJIJ() {
        MixStreamType mixStreamTypeLJI;
        C0P22 c0p22LJIJ;
        C0P1Y c0p1yLJIJJ;
        C0P9S.LIZJ("LinkManager", "handleServerMix");
        C0P1M c0p1mLJIILIIL = LJIILIIL();
        if (c0p1mLJIILIIL != null) {
            mixStreamTypeLJI = c0p1mLJIILIIL.LJI();
        } else {
            mixStreamTypeLJI = null;
        }
        if (mixStreamTypeLJI == MixStreamType.SERVER_MIX && (c0p1yLJIJJ = this.LIZ.LJIJJ()) != null) {
            c0p1yLJIJJ.LJI();
        }
        C0P1M c0p1mLJIILIIL2 = LJIILIIL();
        if (c0p1mLJIILIIL2 != null && c0p1mLJIILIIL2.LJII() && C642290P1c.LIZ(this.LIZ) && (c0p22LJIJ = this.LIZ.LJIJ()) != null) {
            c0p22LJIJ.LJI();
        }
    }

    public final void LJIJJ() {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        String strLIZ5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" init");
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null && (strLIZ5 = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_ENGINE_EVENT, null, new ALambdaS899S0100000_15(this, 761))) != null) {
            this.LIZIZ.add(strLIZ5);
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL2 != null && (strLIZ4 = interfaceC642540P2bLJIILL2.LIZ(EventCategory.RTC_ENGINE_EVENT_EX, null, new ALambdaS899S0100000_15(this, 762))) != null) {
            this.LIZIZ.add(strLIZ4);
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL3 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL3 != null && (strLIZ3 = interfaceC642540P2bLJIILL3.LIZ(EventCategory.RTC_ROOM_EVENT, null, new ALambdaS899S0100000_15(this, 763))) != null) {
            this.LIZIZ.add(strLIZ3);
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL4 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL4 != null && (strLIZ2 = interfaceC642540P2bLJIILL4.LIZ(EventCategory.RTC_ROOM_EVENT_EX, null, new ALambdaS899S0100000_15(this, 764))) != null) {
            this.LIZIZ.add(strLIZ2);
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL5 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL5 != null && (strLIZ = interfaceC642540P2bLJIILL5.LIZ(EventCategory.RTC_MIXER_EVENT, null, new ALambdaS899S0100000_15(this, 765))) != null) {
            this.LIZIZ.add(strLIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI() {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.core.link.LinkManager.LJIJI():void");
    }

    @Override // X.InterfaceC642500P1x
    public final void LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-setRuntimeParams", new ALambdaS540S0200000_15(params, this, 70));
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LIZLLL(String str) {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-updateLiveClientParams", new ALambdaS191S1100000_15(str, this, 15));
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LJ(Object obj) {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-startMix", new ALambdaS540S0200000_15(obj, this, 71));
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LJIIIIZZ(String str) {
        C0P3F c0p3fLJIJI;
        if (str != null && (!StringsKt__StringsKt.isBlank(str)) && (c0p3fLJIJI = this.LIZ.LJIJI()) != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-updateRtcExtInfo", new ALambdaS67S2100000_15(str, this, str, 3));
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LJIIJJI(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZ(0L, "LinkManager-leaveRTCRoom", new ALambdaS67S2100000_15(roomId, "AndroidClient leaveExRtcRoom", this, 1));
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LJIIL(InteractMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-switchInteractMode", new ALambdaS540S0200000_15(mode, this, 72));
        }
    }

    @Override // X.InterfaceC642500P1x
    public final int LJLJJI(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startNetworkDetection isTestUpLink");
        sb.append(true);
        sb.append(" upLinkBitrate");
        sb.append(i);
        sb.append(" isTestDownLink ");
        sb.append(false);
        sb.append(" downLinkBitrate ");
        sb.append(0);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = LJIILJJIL();
        if (interfaceC642410P1oLJIILJJIL != null) {
            return interfaceC642410P1oLJIILJJIL.LJLJJI(i);
        }
        return -1;
    }

    @Override // X.InterfaceC642500P1x
    public final int LJLJJL(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNetBandwidthCompetitionBackgroupLoss ");
        sb.append(f);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = LJIILJJIL();
        if (interfaceC642410P1oLJIILJJIL != null) {
            return interfaceC642410P1oLJIILJJIL.LJLJJL(f);
        }
        return -1;
    }

    @Override // X.InterfaceC642500P1x
    public final int setCellularEnhancement(MediaTypeEnhancementConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCellularEnhancement config ");
        sb.append(config);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = LJIILJJIL();
        if (interfaceC642410P1oLJIILJJIL != null) {
            return interfaceC642410P1oLJIILJJIL.setCellularEnhancement(config);
        }
        return -1;
    }

    public LinkManager(LiveLinkService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZIZ = new LinkedHashSet();
        this.LIZJ = new AtomicBoolean(false);
        this.LIZLLL = new AtomicBoolean(false);
        this.LJFF = new AtomicBoolean(false);
        this.LJII = new AtomicBoolean(false);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 531));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 532));
    }

    public final void LJIL(int i) {
        boolean z;
        int i2;
        if (i != 1 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        int i3 = 3;
        if (z) {
            i2 = 1;
        } else if (i == 2) {
            i2 = 2;
        } else if (i != 3 && i != 5) {
            i2 = 0;
        } else {
            i2 = 3;
        }
        C0P1M c0p1mLJIILIIL = LJIILIIL();
        if (c0p1mLJIILIIL != null && c0p1mLJIILIIL.LJIILLIIL()) {
            i3 = 2;
        }
        C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
        if (c0p1eLJIJJLI != null) {
            c0p1eLJIJJLI.onInteractEvent(7, 0, Integer.valueOf(i3), Integer.valueOf(i2));
        }
    }

    public final void LJJI(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBusinessId ");
        sb.append(str);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            C0P1M c0p1mLJIILIIL = LJIILIIL();
            if (c0p1mLJIILIIL != null) {
                c0p1mLJIILIIL.LJJJJI = str;
                C0P1F.LIZIZ(c0p1mLJIILIIL, c0p1mLJIILIIL.LIZ, "businessId", str);
            }
            InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = LJIILJJIL();
            if (interfaceC642410P1oLJIILJJIL != null) {
                interfaceC642410P1oLJIILJJIL.LJIIZILJ(str);
            }
            InterfaceC642410P1o interfaceC642410P1oLJIILJJIL2 = LJIILJJIL();
            if (interfaceC642410P1oLJIILJJIL2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rtc.scene_tag", str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onBusinessIdChanged ");
                sb2.append(str);
                C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb2));
                C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
                if (c0p1eLJIJJLI != null) {
                    c0p1eLJIJJLI.onInteractEvent(13, 0, str);
                }
                interfaceC642410P1oLJIILJJIL2.LIZ(jSONObject);
            }
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LLILZ(boolean z) throws JSONException {
        C0P9S.LIZJ("LinkManager", "setNetBandwidthCompetitionStatus " + z);
        InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = LJIILJJIL();
        if (interfaceC642410P1oLJIILJJIL != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_competition", z);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("rtc.net_bandwidth_competition", jSONObject);
                C0P9S.LIZJ("LinkManager", "setNetBandwidthCompetitionStatus " + jSONObject2);
                interfaceC642410P1oLJIILJJIL.LIZ(jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.lin.LinkManager", "setNetBandwidthCompetitionStatus", "java/lang/Exception", ProfileManager.VERSION);
                C0P9S.LIZIZ("LinkManager", "setNetBandwidthCompetitionStatus exception " + e);
            }
        }
    }

    public final void LJIIZILJ(C0P2L c0p2l) {
        LocalStreamStats localStreamStats;
        Object obj;
        Object obj2;
        Character characterLIZIZ;
        Boolean bool;
        MixStreamType mixStreamTypeLJI;
        C0P22 c0p22LJIJ;
        C0P1K c0p1k;
        String str = c0p2l.LIZIZ.LIZ;
        int iHashCode = str.hashCode();
        C0P34 c0p34LJIIL = null;
        if (iHashCode != -1932693357) {
            if (iHashCode != -1642280985) {
                if (iHashCode == 1109158934 && str.equals("onVideoPublishStateChanged")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onVideoPublishStateChanged ");
                    sb.append(c0p2l);
                    C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
                    Object obj3 = c0p2l.LIZJ.get("roomId");
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    Object obj4 = c0p2l.LIZJ.get("uid");
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                    Object obj5 = c0p2l.LIZJ.get("state");
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.ss.bytertc.engine.data.PublishState{ com.bytedance.live.livelink.kmp.api.base.rtc.RTCModel_live_link_kmp_apiKt.PublishState }");
                    PublishState publishState = (PublishState) obj5;
                    Object obj6 = c0p2l.LIZJ.get(MiPushCommandMessage.KEY_REASON);
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.ss.bytertc.engine.data.PublishStateChangeReason{ com.bytedance.live.livelink.kmp.api.base.rtc.RTCModel_live_link_kmp_apiKt.PublishStateChangeReason }");
                    PublishStateChangeReason publishStateChangeReason = (PublishStateChangeReason) obj6;
                    C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
                    if (c0p1eLJIJJLI != null) {
                        c0p1eLJIJJLI.onInteractEvent(12, 0, obj3, obj4, Integer.valueOf(publishState.value()), Integer.valueOf(publishStateChangeReason.value()));
                        return;
                    }
                    return;
                }
                return;
            }
            if (!str.equals("onRoomStateChangedWithReason")) {
                return;
            }
            HashMap<String, Object> map = c0p2l.LIZJ;
            if (map != null) {
                obj = map.get("state");
            } else {
                obj = null;
            }
            if (!(obj instanceof RoomState)) {
                obj = null;
            }
            HashMap<String, Object> map2 = c0p2l.LIZJ;
            if (map2 != null) {
                obj2 = map2.get(MiPushCommandMessage.KEY_REASON);
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof RoomStateChangeReason)) {
                obj2 = null;
            }
            if (obj != RoomState.JOIN_SUCCESS || obj2 != RoomStateChangeReason.JOIN_ROOM) {
                return;
            }
            boolean zAreEqual = Intrinsics.areEqual(c0p2l.LIZJ.get("roomId"), LJIILL());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("join room success isMainRoom=");
            sb2.append(zAreEqual);
            C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb2));
            if (!zAreEqual) {
                return;
            }
            C0P9S.LIZJ("LinkManager", "main room join link success");
            InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
            if (interfaceC642540P2bLJIILL != null) {
                interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.LINK_MANAGER, new C0P5A() { // from class: X.0P4M
                }, MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", String.valueOf(c0p2l.LIZJ.get("roomId"))))));
            }
            InterfaceC642730P2u interfaceC642730P2uLJIILLIIL = this.LIZ.LJIILLIIL();
            if (interfaceC642730P2uLJIILLIIL != null) {
                interfaceC642730P2uLJIILLIIL.LJI();
            }
            C0P1M c0p1mLJIILIIL = LJIILIIL();
            if (c0p1mLJIILIIL != null) {
                characterLIZIZ = c0p1mLJIILIIL.LIZIZ();
            } else {
                characterLIZIZ = null;
            }
            if (characterLIZIZ != Character.ANCHOR) {
                return;
            }
            C0P1M c0p1mLIZ = this.LIZ.LIZ();
            if (c0p1mLIZ != null) {
                Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "enableStartMixTimeOpt");
                if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null && bool.booleanValue()) {
                    C0P1M c0p1mLIZ2 = this.LIZ.LIZ();
                    if (c0p1mLIZ2 != null) {
                        mixStreamTypeLJI = c0p1mLIZ2.LJI();
                    } else {
                        mixStreamTypeLJI = null;
                    }
                    MixStreamType mixStreamType = MixStreamType.RTC_CLIENT_MIX;
                    if (mixStreamTypeLJI == mixStreamType && ((c0p22LJIJ = this.LIZ.LJIJ()) == null || c0p22LJIJ.LIZJ() == null)) {
                        C0P22 c0p22LJIJ2 = this.LIZ.LJIJ();
                        if (c0p22LJIJ2 != null) {
                            TaskMixerConfig taskMixerConfig = new TaskMixerConfig();
                            taskMixerConfig.LIZJ = "rtc_client_mix_task";
                            String strLJIILL = LJIILL();
                            Intrinsics.checkNotNullParameter(strLJIILL, "<set-?>");
                            taskMixerConfig.LIZLLL = strLJIILL;
                            TaskMixerConfig.TaskType taskType = TaskMixerConfig.TaskType.MAIN;
                            Intrinsics.checkNotNullParameter(taskType, "<set-?>");
                            taskMixerConfig.LIZIZ = taskType;
                            Intrinsics.checkNotNullParameter(mixStreamType, "<set-?>");
                            taskMixerConfig.LIZ = mixStreamType;
                            C0P1M c0p1mLIZ3 = this.LIZ.LIZ();
                            if (c0p1mLIZ3 != null) {
                                c0p1k = c0p1mLIZ3.LJJIJL;
                            } else {
                                c0p1k = null;
                            }
                            taskMixerConfig.LJFF = c0p1k;
                            C0P1M c0p1mLIZ4 = this.LIZ.LIZ();
                            if (c0p1mLIZ4 != null) {
                                c0p34LJIIL = c0p1mLIZ4.LJIIL();
                            }
                            taskMixerConfig.LJIIIZ = c0p34LJIIL;
                            c0p22LJIJ2.LJIIL(taskMixerConfig);
                        }
                        C0P9S.LIZJ("LinkManager", "start client mix on joined room success");
                        C0P22 c0p22LJIJ3 = this.LIZ.LJIJ();
                        if (c0p22LJIJ3 != null) {
                            c0p22LJIJ3.LIZIZ("rtc_client_mix_task");
                        }
                    }
                }
            }
            C0P22 c0p22LJIJ4 = this.LIZ.LJIJ();
            if (c0p22LJIJ4 == null) {
                return;
            }
            c0p22LJIJ4.LJFF(true, false);
            return;
        }
        if (!str.equals("onLocalStreamStats")) {
            return;
        }
        Object obj7 = c0p2l.LIZJ.get("stats");
        if (!(obj7 instanceof LocalStreamStats) || (localStreamStats = (LocalStreamStats) obj7) == null) {
            return;
        }
        LJIL(localStreamStats.txQuality);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJIILLIIL(C0P2L c0p2l) {
        RemoteStreamKey remoteStreamKey;
        Integer num;
        String str = c0p2l.LIZIZ.LIZ;
        String userId = null;
        LocalStreamStats localStreamStats = null;
        userId = null;
        int iIntValue = 0;
        switch (str.hashCode()) {
            case -1932693357:
                if (str.equals("onLocalStreamStats")) {
                    Object obj = c0p2l.LIZJ.get("index");
                    if (!(obj instanceof StreamIndex)) {
                        obj = null;
                    }
                    Object obj2 = c0p2l.LIZJ.get("stats");
                    if (obj2 instanceof LocalStreamStats) {
                        localStreamStats = (LocalStreamStats) obj2;
                    }
                    if (obj == StreamIndex.STREAM_INDEX_MAIN && localStreamStats != null) {
                        LJIL(localStreamStats.txQuality);
                        break;
                    }
                }
                break;
            case -1349867671:
                if (str.equals("onError")) {
                    Object obj3 = c0p2l.LIZJ.get("err");
                    if ((obj3 instanceof Integer) && (num = (Integer) obj3) != null) {
                        iIntValue = num.intValue();
                    }
                    InterfaceC642730P2u interfaceC642730P2uLJIILLIIL = this.LIZ.LJIILLIIL();
                    if (interfaceC642730P2uLJIILLIIL != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Error code ");
                        sb.append(iIntValue);
                        interfaceC642730P2uLJIILLIIL.LJFF(iIntValue, StringBuilderCache.release(sb));
                        break;
                    }
                }
                break;
            case -1097440953:
                if (str.equals("onVideoSolutionDescription")) {
                    Object obj4 = c0p2l.LIZJ.get("width");
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = ((Integer) obj4).intValue();
                    Object obj5 = c0p2l.LIZJ.get("height");
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue3 = ((Integer) obj5).intValue();
                    Object obj6 = c0p2l.LIZJ.get("fps");
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue4 = ((Integer) obj6).intValue();
                    Object obj7 = c0p2l.LIZJ.get("max_send_kbps");
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue5 = ((Integer) obj7).intValue();
                    Object obj8 = c0p2l.LIZJ.get("min_send_kbps");
                    Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue6 = ((Integer) obj8).intValue();
                    C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
                    if (c0p1eLJIJJLI != null) {
                        c0p1eLJIJJLI.onInteractEvent(11, 0, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5), Integer.valueOf(iIntValue6));
                        break;
                    }
                }
                break;
            case 201580245:
                if (str.equals("onNetworkDetectionDuringTheCallResult")) {
                    Object obj9 = c0p2l.LIZJ.get("rtt");
                    Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue7 = ((Integer) obj9).intValue();
                    Object obj10 = c0p2l.LIZJ.get("lost_rate");
                    Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) obj10).floatValue();
                    Object obj11 = c0p2l.LIZJ.get("bitrate_bps");
                    Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue8 = ((Integer) obj11).intValue();
                    Object obj12 = c0p2l.LIZJ.get("jitter");
                    Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue9 = ((Integer) obj12).intValue();
                    Object obj13 = c0p2l.LIZJ.get("background_loss");
                    Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue2 = ((Float) obj13).floatValue();
                    Object obj14 = c0p2l.LIZJ.get("request_bitrate_bps_max");
                    Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue10 = ((Integer) obj14).intValue();
                    C0P1E c0p1eLJIJJLI2 = this.LIZ.LJIJJLI();
                    if (c0p1eLJIJJLI2 != null) {
                        c0p1eLJIJJLI2.onInteractEvent(10, 0, Integer.valueOf(iIntValue7), Float.valueOf(fFloatValue), Integer.valueOf(iIntValue8), Integer.valueOf(iIntValue9), Float.valueOf(fFloatValue2), Integer.valueOf(iIntValue10));
                        break;
                    }
                }
                break;
            case 1086908205:
                if (str.equals("onFirstRemoteVideoFrameDecoded")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ON_FIRST_REMOTE_VIDEO_FRAME_DECODED ");
                    sb2.append(c0p2l.LIZJ);
                    C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb2));
                    Object obj15 = c0p2l.LIZJ.get("remoteStreamKey");
                    if ((obj15 instanceof RemoteStreamKey) && (remoteStreamKey = (RemoteStreamKey) obj15) != null) {
                        userId = remoteStreamKey.getUserId();
                    }
                    String strValueOf = String.valueOf(userId);
                    InterfaceC642730P2u interfaceC642730P2uLJIILLIIL2 = this.LIZ.LJIILLIIL();
                    if (interfaceC642730P2uLJIILLIIL2 != null) {
                        interfaceC642730P2uLJIILLIIL2.LIZJ(strValueOf);
                        break;
                    }
                }
                break;
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LIZIZ(String roomId, String message) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(message, "message");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-sendMessageToRoom", new ALambdaS67S2100000_15(this, roomId, message, 2));
        }
    }

    public final void LJJIII(int i, JSONObject jSONObject) {
        FrameType frameType = FrameType.SEI;
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i == 4) {
                    frameType = FrameType.METADATA_SEI;
                }
            } else {
                frameType = FrameType.METADATA;
            }
        } else {
            frameType = FrameType.DEFAULT_OCCUPY;
        }
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ != null) {
            c0p22LJIJ.LJIIJJI(jSONObject, frameType);
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LLF(String roomId, boolean z) {
        C0P20 c0p20LIZJ;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibility roomId ");
        sb.append(roomId);
        sb.append(" enable ");
        sb.append(z);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(roomId)) != null) {
            c0p20LIZJ.setUserVisibility(z);
        }
    }

    public final void LJJII(String source, boolean z) throws JSONException {
        InterfaceC642630P2k interfaceC642630P2kLIZLLL;
        HashMap<String, RTCWaterMarkRegion> mapLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopInternal skipResetLayer ");
        sb.append(z);
        sb.append(" source ");
        sb.append(source);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642730P2u interfaceC642730P2uLJIILLIIL = this.LIZ.LJIILLIIL();
        if (interfaceC642730P2uLJIILLIIL != null) {
            interfaceC642730P2uLJIILLIIL.LIZLLL();
        }
        Intrinsics.checkNotNullParameter(source, "source");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-leaveAllRTCRoom", new ALambdaS191S1100000_15(source, this, 14));
        }
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.stop();
        }
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null) {
            c0p1yLJIJJ.stop(z);
        }
        InterfaceC642740P2v interfaceC642740P2vLJIIJJI = this.LIZ.LJIIJJI();
        if (interfaceC642740P2vLJIIJJI != null) {
            interfaceC642740P2vLJIIJJI.stop();
        }
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ != null) {
            c0p22LJIJ.stop();
        }
        C0P22 c0p22LJIJ2 = this.LIZ.LJIJ();
        if (c0p22LJIJ2 != null && (interfaceC642630P2kLIZLLL = c0p22LJIJ2.LIZLLL()) != null && (mapLIZIZ = interfaceC642630P2kLIZLLL.LIZIZ()) != null) {
            mapLIZIZ.clear();
        }
        C0P2V c0p2vLJI = this.LIZ.LJI();
        if (c0p2vLJI != null) {
            c0p2vLJI.LIZLLL(source);
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.LINK_MANAGER, C0P4N.LIZIZ));
        }
        C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
        if (c0p1eLJIJJLI != null) {
            c0p1eLJIJJLI.onInteractEvent(12, 0, "", "", Integer.valueOf(PublishState.UNPUBLISHED.value()), Integer.valueOf(PublishStateChangeReason.UNPUBLISH.value()));
        }
        C0P1E c0p1eLJIJJLI2 = this.LIZ.LJIJJLI();
        if (c0p1eLJIJJLI2 != null) {
            c0p1eLJIJJLI2.onInteractEvent(2, 0, new Object[0]);
        }
        LLILZ(false);
        InterfaceC642740P2v interfaceC642740P2vLJIIJJI2 = this.LIZ.LJIIJJI();
        if (interfaceC642740P2vLJIIJJI2 != null) {
            interfaceC642740P2vLJIIJJI2.LIZLLL();
        }
        C0P9S.LIZJ("LinkManager", "unregisterLiveForInteractListener");
        C0P1E c0p1eLJIJJLI3 = this.LIZ.LJIJJLI();
        if (c0p1eLJIJJLI3 != null) {
            c0p1eLJIJJLI3.LJIIIIZZ(null);
        }
        C0P9S.LIZJ("LinkManager", "stopInteractStatsReport");
        this.LJII.set(false);
        C0P3H c0p3hLJIILIIL = this.LIZ.LJIILIIL();
        if (c0p3hLJIILIIL != null) {
            c0p3hLJIILIIL.LIZLLL((C642610P2i) this.LJIIIZ.getValue());
        }
        InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = LJIILJJIL();
        if (interfaceC642410P1oLJIILJJIL != null) {
            interfaceC642410P1oLJIILJJIL.LJIIZILJ("");
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LJIIIZ(Object obj, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-stopLink", new ALambdaS21S1210000_15(this, source, z, obj, 0));
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LJII(final String roomId, final String rtcUserId, final String message) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
        Intrinsics.checkNotNullParameter(message, "message");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager-sendUserMessageInRoom", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.core.link.LinkManager$sendUserMessageInRoom$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C0P20 c0p20LIZJ;
                    InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.this$0.LIZ.LJIIIIZZ();
                    if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(roomId)) != null) {
                        c0p20LIZJ.LIZIZ(rtcUserId, message, MessageConfig.UNRELIABLE_ORDERED);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LIZJ(final String roomId, final Object obj, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLink roomId=");
        sb.append(roomId);
        sb.append(" needPushData=");
        sb.append(z);
        sb.append(" needStartMix=");
        sb.append(z2);
        sb.append(" audioCert=");
        sb.append(obj);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "LinkManager - startLink", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.core.link.LinkManager$startLink$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:156:0x0323  */
                /* JADX WARN: Removed duplicated region for block: B:158:0x032b  */
                /* JADX WARN: Removed duplicated region for block: B:160:0x0333  */
                /* JADX WARN: Removed duplicated region for block: B:162:0x033b  */
                /* JADX WARN: Removed duplicated region for block: B:163:0x033f  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 901
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.core.link.LinkManager$startLink$1.invoke():java.lang.Object");
                }
            });
        }
    }

    @Override // X.InterfaceC642500P1x
    public final void LLILL(int i, int i2, int i3, int i4) throws JSONException {
        C0P9S.LIZJ("LinkManager", "setNetBandwidthCompetitionContrainsParam minBitrateKbps " + i + " initBitrateKbps " + i2 + " maxBitrateKbps " + i3 + " containScreenMinBitrateKbps " + i4);
        InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = LJIILJJIL();
        if (interfaceC642410P1oLJIILJJIL != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rate_kbps_min", i);
                jSONObject.put("rate_kbps_init", i2);
                jSONObject.put("rate_kbps_max", i3);
                jSONObject.put("rate_kbps_contain_screen_min", i4);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("contrains_param", jSONObject);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("rtc.net_bandwidth_competition", jSONObject2);
                C0P9S.LIZJ("LinkManager", "setNetBandwidthCompetitionContrainsParam " + jSONObject3);
                interfaceC642410P1oLJIILJJIL.LIZ(jSONObject3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.lin.LinkManager", "setNetBandwidthCompetitionContrainsParam", "java/lang/Exception", ProfileManager.VERSION);
                C0P9S.LIZIZ("LinkManager", "setNetBandwidthCompetitionContrainsParam exception " + e);
            }
        }
    }

    @Override // X.InterfaceC642500P1x
    public final int LJIIJ(String roomId, String token, UserInfo userInfo, boolean z, RTCRoomConfig roomConfig) {
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ;
        C0P20 c0p20LIZIZ;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(roomConfig, "roomConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinRTCRoom roomId ");
        sb.append(roomId);
        sb.append(" token ");
        sb.append(token);
        sb.append(" userInfo ");
        sb.append(userInfo);
        sb.append(" userVisibility ");
        sb.append(z);
        sb.append(" roomConfig ");
        sb.append(roomConfig);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642410P1o interfaceC642410P1oLJIILJJIL = LJIILJJIL();
        if (interfaceC642410P1oLJIILJJIL != null) {
            InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ2 = this.LIZ.LJIIIIZZ();
            if ((interfaceC642710P2sLJIIIIZZ2 != null && (c0p20LIZIZ = interfaceC642710P2sLJIIIIZZ2.LIZJ(roomId)) != null) || ((interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ()) != null && (c0p20LIZIZ = interfaceC642710P2sLJIIIIZZ.LIZIZ(interfaceC642410P1oLJIILJJIL, roomId)) != null)) {
                return c0p20LIZIZ.LJIIL(token, userInfo, z, roomConfig);
            }
            C0P9S.LIZIZ("LinkManager", "joinRTCRoom failed, rtcRoom is null");
            if (Unit.INSTANCE != null) {
                return -1;
            }
        }
        C0P9S.LIZIZ("LinkManager", "joinRTCRoom failed, rtcEngine is null");
        return -1;
    }
}
