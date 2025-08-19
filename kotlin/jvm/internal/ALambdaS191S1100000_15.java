package kotlin.jvm.internal;

import X.C0P1L;
import X.C0P1P;
import X.C0P20;
import X.C0P22;
import X.C0P25;
import X.C0P29;
import X.C0P2L;
import X.C0P3F;
import X.C0P4R;
import X.C0P5H;
import X.C0P9P;
import X.C0P9S;
import X.C642180P0r;
import X.C642490P1w;
import X.C642550P2c;
import X.C642580P2f;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642540P2b;
import X.InterfaceC642710P2s;
import X.InterfaceC642720P2t;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.profit.format.voicechat.rtc.ProfitRTCService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion;
import com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidStreamMixerManager;
import com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidWaterMarkManager;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonRTCEngineManager;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonRTCRoomManager;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonStreamMixManager;
import com.bytedance.live.livelink.kmp.impl.base.thread.TaskExecutor;
import com.bytedance.live.livelink.kmp.impl.base.thread.ThreadManager;
import com.bytedance.live.livelink.kmp.impl.core.audio.AndroidAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.live.livelink.kmp.impl.core.link.LinkManager;
import com.bytedance.live.livelink.kmp.impl.core.rtc.ForwardStreamManager;
import com.bytedance.live.livelink.kmp.impl.core.rtc.PublicStreamManager;
import com.bytedance.live.livelink.kmp.impl.core.sei.AndroidSeiManager;
import com.bytedance.live.livelink.kmp.impl.core.user.LinkUserManager;
import com.bytedance.live.livelink.kmp.impl.extend.ExtendManager;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ClientMixChorusManager;
import com.bytedance.live.livelink.kmp.impl.extend.other.ExtendOtherContext;
import com.bytedance.live.livelink.kmp.impl.extend.spatialaudio.SpatialAudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS191S1100000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(ILinkServiceExternal iLinkServiceExternal, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = iLinkServiceExternal;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(ProfitRTCService profitRTCService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = profitRTCService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(AndroidWaterMarkManager androidWaterMarkManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = androidWaterMarkManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(String str, ProfitRTCService profitRTCService, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = profitRTCService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(String str, CommonStreamMixManager commonStreamMixManager, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = commonStreamMixManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(String str, CommonAudioManager commonAudioManager, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = commonAudioManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(String str, LinkManager linkManager, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = linkManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) aLambdaS191S1100000_15.l1;
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.notifyRtcData(aLambdaS191S1100000_15.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        InterfaceC642540P2b interfaceC642540P2b = ((C0P4R) aLambdaS191S1100000_15.l1).LIZJ().LJIIIIZZ;
        if (interfaceC642540P2b != null) {
            interfaceC642540P2b.LIZIZ(aLambdaS191S1100000_15.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS104S1000000_6(aLambdaS191S1100000_15.s0, 1));
        ((LiveProGameByteSinkManager) aLambdaS191S1100000_15.l1).LIZJ("click", "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        ISpatialAudio iSpatialAudioLJIIJ = C642490P1w.LJIIJ((SpatialAudioManager) aLambdaS191S1100000_15.l1, aLambdaS191S1100000_15.s0);
        if (iSpatialAudioLJIIJ != null) {
            iSpatialAudioLJIIJ.disableRemoteOrientation();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        HashMap<String, RTCWaterMarkRegion> map = ((AndroidWaterMarkManager) aLambdaS191S1100000_15.l1).LIZIZ;
        if (map != null && map.containsKey(aLambdaS191S1100000_15.s0)) {
            ((AndroidWaterMarkManager) aLambdaS191S1100000_15.l1).LIZIZ.remove(aLambdaS191S1100000_15.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("另一台设备清晰度已切换为");
        sb.append(((LiveProByteSinkManager) aLambdaS191S1100000_15.l1).LIZIZ.get(aLambdaS191S1100000_15.s0));
        ToastUtil.centerToast(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS191S1100000_15 aLambdaS191S1100000_15) throws JSONException {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rtc.audio_scene_id", aLambdaS191S1100000_15.s0);
            InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = ((CommonAudioManager) aLambdaS191S1100000_15.l1).LIZ.LJIIZILJ();
            if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                interfaceC642410P1oLIZ.LIZ(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.au.CommonAudioManager$updateAudioScene$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        C0P20 c0p20LIZJ;
        C0P9S.LIZJ("ForwardStreamManager", "pauseForwardStreamToAllRooms");
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = ((ForwardStreamManager) aLambdaS191S1100000_15.l1).LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(aLambdaS191S1100000_15.s0)) != null) {
            c0p20LIZJ.LLFZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        C0P20 c0p20LIZJ;
        C0P9S.LIZJ("ForwardStreamManager", "resumeForwardStreamToAllRooms");
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = ((ForwardStreamManager) aLambdaS191S1100000_15.l1).LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(aLambdaS191S1100000_15.s0)) != null) {
            c0p20LIZJ.LLILIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("另一台设备清晰度已切换为");
        sb.append(((LiveProGameByteSinkManager) aLambdaS191S1100000_15.l1).LIZIZ.get(aLambdaS191S1100000_15.s0));
        ToastUtil.centerToast(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        ((ProfitRTCService) aLambdaS191S1100000_15.l1).getClass();
        ((ProfitRTCService) aLambdaS191S1100000_15.l1).getClass();
        CopyOnWriteArrayList<C0P9P> copyOnWriteArrayList = ((ProfitRTCService) aLambdaS191S1100000_15.l1).b;
        String str = aLambdaS191S1100000_15.s0;
        Iterator<C0P9P> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().onUserJoined(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLeaveRtcRoomSuccess: ");
        sb.append(aLambdaS191S1100000_15.s0);
        ALogger.i("ProfitRTCService", StringBuilderCache.release(sb));
        ((ProfitRTCService) aLambdaS191S1100000_15.l1).getClass();
        ProfitRTCService profitRTCService = (ProfitRTCService) aLambdaS191S1100000_15.l1;
        profitRTCService.getClass();
        CopyOnWriteArrayList<C0P9P> copyOnWriteArrayList = profitRTCService.b;
        String str = aLambdaS191S1100000_15.s0;
        Iterator<C0P9P> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().LJ(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        String str = aLambdaS191S1100000_15.s0;
        if (str != null) {
            ProfitRTCService profitRTCService = (ProfitRTCService) aLambdaS191S1100000_15.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" onRemoteRtcUserJoined");
            ALogger.i("ProfitRTCService", StringBuilderCache.release(sb));
            Iterator<C0P9P> it = profitRTCService.b.iterator();
            while (it.hasNext()) {
                it.next().onUserJoined(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        String str = aLambdaS191S1100000_15.s0;
        if (str != null) {
            ProfitRTCService profitRTCService = (ProfitRTCService) aLambdaS191S1100000_15.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" onRemoteRtcUserLeave");
            ALogger.i("ProfitRTCService", StringBuilderCache.release(sb));
            Iterator<C0P9P> it = profitRTCService.b.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(str);
            }
            profitRTCService.d.remove(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        if (((CommonRTCRoomManager) aLambdaS191S1100000_15.l1).LIZIZ.size() > 0 && ((CommonRTCRoomManager) aLambdaS191S1100000_15.l1).LIZIZ.containsKey(aLambdaS191S1100000_15.s0)) {
            C0P20 c0p20 = ((CommonRTCRoomManager) aLambdaS191S1100000_15.l1).LIZIZ.get(aLambdaS191S1100000_15.s0);
            Intrinsics.checkNotNull(c0p20, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.base.rtc.IRTCRoom");
            c0p20.destroy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destroy room ");
            sb.append(aLambdaS191S1100000_15.s0);
            C0P9S.LIZJ("CommonRTCRoomManager", StringBuilderCache.release(sb));
            ((CommonRTCRoomManager) aLambdaS191S1100000_15.l1).LIZIZ.remove(aLambdaS191S1100000_15.s0);
            InterfaceC642540P2b interfaceC642540P2bLJIILL = ((CommonRTCRoomManager) aLambdaS191S1100000_15.l1).LIZ.LJIILL();
            if (interfaceC642540P2bLJIILL != null) {
                interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_ROOM_MANAGER, C0P5H.LIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", aLambdaS191S1100000_15.s0))));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        Map<String, C0P20> linkedHashMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveAllRTCRooms from ");
        sb.append(aLambdaS191S1100000_15.s0);
        C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = ((LinkManager) aLambdaS191S1100000_15.l1).LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ == null || (linkedHashMap = interfaceC642710P2sLJIIIIZZ.LIZ()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        for (Map.Entry<String, C0P20> entry : linkedHashMap.entrySet()) {
            C0P20 value = entry.getValue();
            String key = entry.getKey();
            LinkManager linkManager = (LinkManager) aLambdaS191S1100000_15.l1;
            String str = aLambdaS191S1100000_15.s0;
            C0P3F c0p3fLJIJI = linkManager.LIZ.LJIJI();
            if (c0p3fLJIJI != null) {
                c0p3fLJIJI.LIZIZ(0L, "LinkManager-leaveRoom", new ALambdaS39S2200000_15(key, str, value, linkManager, 1));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        C0P1L c0p1l = (C0P1L) aLambdaS191S1100000_15.l1;
        ConcurrentHashMap<String, C642180P0r> concurrentHashMap = c0p1l.LJI;
        String str = aLambdaS191S1100000_15.s0;
        synchronized (concurrentHashMap) {
            if (c0p1l.LJI.containsKey(str)) {
                C642180P0r c642180P0rRemove = c0p1l.LJI.remove(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove sink interactId:");
                sb.append(str);
                sb.append(", [");
                sb.append(c0p1l);
                sb.append(']');
                C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb));
                if (c642180P0rRemove != null) {
                    c642180P0rRemove.g.LIZIZ = null;
                    InterfaceC642720P2t interfaceC642720P2t = c642180P0rRemove.h;
                    if (interfaceC642720P2t != null) {
                        interfaceC642720P2t.release();
                    }
                }
            }
        }
        C0P22 c0p22LJIJ = ((C0P1L) aLambdaS191S1100000_15.l1).LIZ.LJIJ();
        if (c0p22LJIJ != null) {
            c0p22LJIJ.LJFF(true, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS191S1100000_15 r10) {
        /*
            r2 = 0
            r6 = 0
            kotlin.jvm.internal.ALambdaS104S1000000_6 r5 = new kotlin.jvm.internal.ALambdaS104S1000000_6
            java.lang.String r1 = r10.s0
            r0 = 0
            r5.<init>(r1, r0)
            r4 = 0
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIZILJ(r2, r6, r6, r5)
            java.lang.Object r0 = r10.l1
            com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager r0 = (com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager) r0
            X.0PLG r0 = r0.LIZJ
            if (r0 == 0) goto L20
            X.0Ovs r0 = r0.LJIIIZ()
            if (r0 == 0) goto L20
            r0.LIZIZ()
        L20:
            java.lang.Object r0 = r10.l1
            com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager r0 = (com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager) r0
            X.0PLG r0 = r0.LIZJ
            if (r0 == 0) goto L76
            X.0Ovs r6 = r0.LJIIIZ()
            if (r6 == 0) goto L76
            java.lang.Object r0 = r10.l1
            com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager r0 = (com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager) r0
            int r1 = r0.LIZLLL
            r3 = 1
            if (r1 >= 0) goto L38
            r1 = 1
        L38:
            r2 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L84
            java.lang.Object[] r7 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r7[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L84
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r9.<init>(r4, r0)
            r0 = 845799016(0x3269de68, float:1.3612954E-8)
            r9.setHashTokenValue(r0)
            r9.psm = r4
            r3 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "switchVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L84
        L76:
            java.lang.Object r2 = r10.l1
            com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager r2 = (com.bytedance.android.live.broadcast.liveprocast.service.LiveProByteSinkManager) r2
            java.lang.String r1 = "cancel"
            java.lang.String r0 = "click"
            r2.LIZJ(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L84:
            r6.switchVideoCapture(r1)
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS191S1100000_15.invoke$0(kotlin.jvm.internal.ALambdaS191S1100000_15):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        try {
            if (!StringsKt__StringsKt.isBlank(aLambdaS191S1100000_15.s0)) {
                JSONObject jSONObject = new JSONObject(aLambdaS191S1100000_15.s0);
                if (jSONObject.has("type")) {
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "type");
                    Intrinsics.checkNotNullExpressionValue(string, "msgJson.getString(\"type\")");
                    if (Intrinsics.areEqual("push", string)) {
                        String string2 = JSONObjectProtectorUtils.getString(jSONObject, MiPushCommandMessage.KEY_COMMAND);
                        Intrinsics.checkNotNullExpressionValue(string2, "msgJson.getString(\"command\")");
                        String string3 = JSONObjectProtectorUtils.getString(jSONObject, "params");
                        Intrinsics.checkNotNullExpressionValue(string3, "msgJson.getString(\"params\")");
                        JSONObject jSONObject2 = new JSONObject(string3);
                        if (StringsKt__StringsJVMKt.equals("switch_mix_type", string2, true) && jSONObject2.has("mix_type")) {
                            String string4 = JSONObjectProtectorUtils.getString(jSONObject2, "mix_type");
                            Intrinsics.checkNotNullExpressionValue(string4, "paramsJson.getString(\"mix_type\")");
                            if (StringsKt__StringsJVMKt.equals("server", string4, true)) {
                                ((CommonStreamMixManager) aLambdaS191S1100000_15.l1).LJIIIIZZ(MixStreamType.SERVER_MIX);
                            } else if (StringsKt__StringsJVMKt.equals("client", string4, true) || StringsKt__StringsJVMKt.equals("rtc_client", string4, true)) {
                                ((CommonStreamMixManager) aLambdaS191S1100000_15.l1).LJIIIIZZ(MixStreamType.RTC_CLIENT_MIX);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.rt.CommonStreamMixManager$handleSwitchMixTypeMsg$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C0P9S.LIZIZ("CommonStreamMixManager", "handleSwitchMixTypeMsg exception " + e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS191S1100000_15 aLambdaS191S1100000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((LiveLinkService) aLambdaS191S1100000_15.l1);
        sb.append(" release source ");
        sb.append(aLambdaS191S1100000_15.s0);
        C0P9S.LIZJ("LiveLinkService", StringBuilderCache.release(sb));
        if (((LiveLinkService) aLambdaS191S1100000_15.l1).LJIJI.get()) {
            C0P9S.LIZLLL("LiveLinkService", "already release skip");
        } else {
            ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIJI.set(true);
            ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIJJ.set(false);
            LinkManager linkManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LIZLLL;
            if (linkManager != null) {
                linkManager.LJJ();
            }
            ExtendManager extendManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIILLIIL;
            if (extendManager != null) {
                ((SpatialAudioManager) extendManager.LIZJ.getValue()).LIZIZ.clear();
                ChorusManager chorusManager = (ChorusManager) extendManager.LIZIZ.getValue();
                ClientMixChorusManager clientMixChorusManager = chorusManager.LJIILJJIL;
                clientMixChorusManager.LJ.clear();
                C642490P1w.LJIIL(clientMixChorusManager, clientMixChorusManager.LJFF);
                clientMixChorusManager.LJFF = null;
                chorusManager.LJIILIIL.LIZJ.clear();
                chorusManager.LJIIL.LIZJ.clear();
                ((ExtendOtherContext) extendManager.LJFF.getValue()).LIZIZ.clear();
            }
            C0P1P c0p1p = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJII;
            if (c0p1p != null) {
                c0p1p.LJIIJ();
            }
            AndroidSeiManager androidSeiManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIIIZ;
            if (androidSeiManager != null) {
                androidSeiManager.LJII();
            }
            AndroidAudioManager androidAudioManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIIIIZZ;
            if (androidAudioManager != null) {
                androidAudioManager.LJJI();
            }
            ForwardStreamManager forwardStreamManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIIJJI;
            if (forwardStreamManager != null) {
                forwardStreamManager.LJII();
            }
            PublicStreamManager publicStreamManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIIL;
            if (publicStreamManager != null) {
                publicStreamManager.LJ();
            }
            AndroidStreamMixerManager androidStreamMixerManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIILIIL;
            if (androidStreamMixerManager != null) {
                androidStreamMixerManager.LJJIFFI();
            }
            LinkUserManager linkUserManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIILJJIL;
            if (linkUserManager != null) {
                linkUserManager.LJIIIIZZ();
            }
            CommonRTCRoomManager commonRTCRoomManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJI;
            if (commonRTCRoomManager != null) {
                commonRTCRoomManager.LIZLLL();
            }
            CommonRTCEngineManager commonRTCEngineManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJFF;
            if (commonRTCEngineManager != null) {
                commonRTCEngineManager.LIZJ();
            }
            C0P25 c0p25 = ((LiveLinkService) aLambdaS191S1100000_15.l1).LIZIZ;
            if (c0p25 != null) {
                c0p25.LIZJ();
            }
            C642580P2f c642580P2f = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJIIJ;
            if (c642580P2f != null) {
                c642580P2f.LIZLLL();
            }
            C642550P2c c642550P2c = ((LiveLinkService) aLambdaS191S1100000_15.l1).LIZ;
            if (c642550P2c != null) {
                c642550P2c.LIZLLL();
            }
            C0P29 c0p29 = ((LiveLinkService) aLambdaS191S1100000_15.l1).LJ;
            if (c0p29 != null) {
                c0p29.LJ();
            }
            ThreadManager threadManager = ((LiveLinkService) aLambdaS191S1100000_15.l1).LIZJ;
            if (threadManager != null) {
                threadManager.LIZ.LIZ();
                threadManager.LIZIZ.LIZ();
                ((TaskExecutor) threadManager.LIZJ.getValue()).LIZ();
                Iterator it = ((ArrayList) threadManager.LIZLLL).iterator();
                while (it.hasNext()) {
                    CustomWorkThread customWorkThread = (CustomWorkThread) it.next();
                    customWorkThread.getClass();
                    try {
                        customWorkThread.LIZ.quitSafely();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.l.liv92.km.api.ba.thr2.CustomWorkThread", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                        customWorkThread.LIZ.quit();
                    }
                }
                ((ArrayList) threadManager.LIZLLL).clear();
            }
            LiveLinkService liveLinkService = (LiveLinkService) aLambdaS191S1100000_15.l1;
            liveLinkService.LJIILL = null;
            liveLinkService.LJIILLIIL = null;
            liveLinkService.LJII = null;
            liveLinkService.LJIIIZ = null;
            liveLinkService.LJIIIIZZ = null;
            liveLinkService.LJIIJJI = null;
            liveLinkService.LJIIL = null;
            liveLinkService.LJIILIIL = null;
            liveLinkService.LJIILJJIL = null;
            liveLinkService.LIZLLL = null;
            liveLinkService.LJI = null;
            liveLinkService.LJFF = null;
            liveLinkService.LIZIZ = null;
            liveLinkService.LJIIJ = null;
            liveLinkService.LIZ = null;
            liveLinkService.LJ = null;
            liveLinkService.LJIJ = null;
            liveLinkService.LJIIZILJ = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf A[Catch: Exception -> 0x015f, TryCatch #0 {Exception -> 0x015f, blocks: (B:23:0x009f, B:25:0x00b3, B:27:0x00bb, B:29:0x00c7, B:31:0x00cb, B:33:0x00cf, B:35:0x00f1, B:36:0x00f4, B:38:0x00fa, B:40:0x0102, B:42:0x011e, B:45:0x0126, B:46:0x0128, B:48:0x0130, B:53:0x013e, B:56:0x0143, B:61:0x015c), top: B:69:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1 A[Catch: Exception -> 0x015f, TryCatch #0 {Exception -> 0x015f, blocks: (B:23:0x009f, B:25:0x00b3, B:27:0x00bb, B:29:0x00c7, B:31:0x00cb, B:33:0x00cf, B:35:0x00f1, B:36:0x00f4, B:38:0x00fa, B:40:0x0102, B:42:0x011e, B:45:0x0126, B:46:0x0128, B:48:0x0130, B:53:0x013e, B:56:0x0143, B:61:0x015c), top: B:69:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011e A[Catch: Exception -> 0x015f, TryCatch #0 {Exception -> 0x015f, blocks: (B:23:0x009f, B:25:0x00b3, B:27:0x00bb, B:29:0x00c7, B:31:0x00cb, B:33:0x00cf, B:35:0x00f1, B:36:0x00f4, B:38:0x00fa, B:40:0x0102, B:42:0x011e, B:45:0x0126, B:46:0x0128, B:48:0x0130, B:53:0x013e, B:56:0x0143, B:61:0x015c), top: B:69:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0180  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.ALambdaS191S1100000_15 r18) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS191S1100000_15.invoke$15(kotlin.jvm.internal.ALambdaS191S1100000_15):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(CommonRTCRoomManager commonRTCRoomManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = commonRTCRoomManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(SpatialAudioManager spatialAudioManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = spatialAudioManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(C0P1L c0p1l, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0p1l;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(LiveLinkService liveLinkService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveLinkService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(ForwardStreamManager forwardStreamManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = forwardStreamManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(C0P4R c0p4r, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0p4r;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(LiveProGameByteSinkManager liveProGameByteSinkManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveProGameByteSinkManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S1100000_15(LiveProByteSinkManager liveProByteSinkManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveProByteSinkManager;
        this.s0 = str;
    }
}
