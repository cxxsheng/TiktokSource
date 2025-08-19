package com.bytedance.live.livelink.kmp.impl.core.rtc;

import X.C0P20;
import X.C0P3F;
import X.C0P3U;
import X.C0P9S;
import X.C642680P2p;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import X.InterfaceC642710P2s;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.data.ForwardStreamInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.ALambdaS21S2300000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class ForwardStreamManager implements C0P3U {
    public final InterfaceC642470P1u LIZ;
    public final Set<String> LIZIZ;

    public final void LJI() {
        String strLIZ;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null && (strLIZ = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_ROOM_EVENT, null, AFLambdaS369S0000000_15.get$arr$(271))) != null) {
            this.LIZIZ.add(strLIZ);
        }
    }

    public final void LJII() {
        for (String str : this.LIZIZ) {
            InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
            if (interfaceC642540P2bLJIILL != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.LIZIZ.clear();
    }

    public ForwardStreamManager(LiveLinkService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZIZ = new LinkedHashSet();
    }

    @Override // X.C0P3U
    public final void LIZIZ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "ForwardStreamManager pauseForwardStreamToAllRooms", new ALambdaS191S1100000_15(this, roomId, 16));
        }
    }

    @Override // X.C0P3U
    public final void LIZLLL(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "ForwardStreamManager resumeForwardStreamToAllRooms", new ALambdaS191S1100000_15(this, roomId, 17));
        }
    }

    @Override // X.C0P3U
    public final int LJFF(String roomId) {
        C0P20 c0p20LIZJ;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C0P9S.LIZJ("ForwardStreamManager", "stopForwardStreamToRooms");
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(roomId)) != null) {
            return c0p20LIZJ.LJJLIIIJJIZ();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.Throwable, org.json.JSONException] */
    public static Pair LJ(String str, List list) throws JSONException {
        String str2;
        String str3;
        String strValueOf;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        Iterator it = list.iterator();
        while (true) {
            String strOptString = null;
            if (it.hasNext()) {
                C642680P2p c642680P2p = (C642680P2p) it.next();
                String str4 = c642680P2p.LIZIZ;
                if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(String.valueOf(c642680P2p.LIZIZ)).optJSONObject("live_rtc_engine_config");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("rtc_token");
                        }
                        strValueOf = String.valueOf(strOptString);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.rt.ForwardStreamManager", "handleForwardStream", "java/lang/Exception", ProfileManager.VERSION);
                        C0P9S.LIZIZ("ForwardStreamManager", "handleForwardStreamParams exception " + e);
                        strValueOf = "";
                    }
                    ForwardStreamInfo forwardStreamInfo = new ForwardStreamInfo(c642680P2p.LIZ, strValueOf);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("room_id", c642680P2p.LIZ);
                        jSONObject2.put("token", strValueOf);
                        jSONArray.put(jSONObject2);
                        str2 = "room_id";
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.im.co.rt.ForwardStreamManager", "handleForwardStream", "org/json/JSONException", ProfileManager.VERSION);
                        C0P9S.LIZIZ("ForwardStreamManager", "handleForwardStreamParams exception " + e2);
                        str2 = e2;
                    }
                    arrayList.add(forwardStreamInfo);
                }
            } else {
                try {
                    break;
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.l.liv92.km.im.co.rt.ForwardStreamManager", "handleForwardStream", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    str3 = str2;
                }
            }
        }
        str2 = str;
        jSONObject.put("rooms_info", jSONArray);
        str3 = str2;
        if (str2 != null) {
            boolean z = !StringsKt__StringsKt.isBlank(str2);
            str3 = str2;
            if (z) {
                jSONObject.put("room_group_id", str2);
                str3 = str2;
            }
        }
        return new Pair(arrayList, str3);
    }

    @Override // X.C0P3U
    public final void LIZ(String roomId, String str, List infos) {
        C0P20 c0p20LIZJ;
        C0P3F c0p3fLJIJI;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(infos, "infos");
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(roomId)) != null && (c0p3fLJIJI = this.LIZ.LJIJI()) != null) {
            c0p3fLJIJI.LIZIZ(0L, "ForwardStreamManager startForwardStreamToRooms", new ALambdaS21S2300000_15(roomId, infos, this, str, c0p20LIZJ, 0));
        }
    }

    @Override // X.C0P3U
    public final void LIZJ(String roomId, String str, List infos) {
        C0P20 c0p20LIZJ;
        C0P3F c0p3fLJIJI;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(infos, "infos");
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(roomId)) != null && (c0p3fLJIJI = this.LIZ.LJIJI()) != null) {
            c0p3fLJIJI.LIZIZ(0L, "ForwardStreamManager updateForwardStreamToRooms", new ALambdaS21S2300000_15(roomId, infos, this, str, c0p20LIZJ, 1));
        }
    }
}
