package com.bytedance.live.livelink.kmp.impl.base.rtc;

import X.C0P1F;
import X.C0P1M;
import X.C0P22;
import X.C0P27;
import X.C0P2D;
import X.C0P2L;
import X.C0P2M;
import X.C0P2N;
import X.C0P2R;
import X.C0P2V;
import X.C0P30;
import X.C0P35;
import X.C0P3F;
import X.C0P48;
import X.C0P9S;
import X.C642430P1q;
import X.C642590P2g;
import X.C642640P2l;
import X.InterfaceC642470P1u;
import X.InterfaceC642480P1v;
import X.InterfaceC642500P1x;
import X.InterfaceC642630P2k;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.api.core.mixer.FrameType;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.UserInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS128S0110000_15;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class CommonStreamMixManager implements C0P22 {
    public final InterfaceC642470P1u LIZ;
    public final HashMap<String, TaskMixerConfig> LIZIZ;
    public JSONObject LIZJ;
    public final Lazy LIZLLL;
    public final ConcurrentHashMap<String, C642640P2l> LJ;
    public String LJFF;
    public C0P2R LJI;
    public final Set<String> LJII;

    @Override // X.C0P22
    public void LIZ(String str) {
        throw null;
    }

    @Override // X.C0P22
    public void LIZIZ(String str) {
        throw null;
    }

    @Override // X.C0P22
    public boolean LJFF(boolean z, boolean z2) {
        throw null;
    }

    @Override // X.C0P22
    public void LJIIIIZZ(MixStreamType mixStreamType) {
        throw null;
    }

    public void LJIILLIIL(C0P2L c0p2l) {
        throw null;
    }

    @Override // X.C0P22
    public final String LJII() {
        return this.LJFF;
    }

    public final C0P1M LJIILJJIL() {
        return this.LIZ.LIZ();
    }

    @Override // X.C0P22
    public final InterfaceC642630P2k LIZLLL() {
        return (InterfaceC642630P2k) this.LIZLLL.getValue();
    }

    @Override // X.C0P22
    public final C0P2R LIZJ() {
        TaskMixerConfig taskMixerConfig = this.LIZIZ.get("rtc_client_mix_task");
        if (taskMixerConfig != null) {
            return taskMixerConfig.LJ;
        }
        return null;
    }

    @Override // X.C0P22
    public final void LJI() {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonStreamMixManager restartServerMix", new ALambdaS128S0110000_15(true, this, 7));
        }
    }

    public final C0P2N LJIILL() {
        C0P35 c0p35LIZJ = this.LIZ.LIZJ();
        if (c0p35LIZJ != null) {
            return (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class));
        }
        return null;
    }

    @Override // X.C0P22
    public final void stop() {
        for (Map.Entry<String, TaskMixerConfig> entry : this.LIZIZ.entrySet()) {
            C0P2R c0p2r = entry.getValue().LJ;
            if (c0p2r != null) {
                c0p2r.LIZ(entry.getValue().LIZJ);
            }
        }
        this.LIZIZ.clear();
    }

    @Override // X.C0P22
    public final List<C642430P1q> LJ() {
        String strLJI;
        String str;
        boolean zLJIIL;
        C0P27 c0p27LIZIZ;
        String str2;
        C0P2M c0p2m;
        ArrayList arrayList = new ArrayList();
        C0P2V c0p2vLJI = this.LIZ.LJI();
        if (c0p2vLJI != null) {
            ConcurrentHashMap<String, CopyOnWriteArrayList<UserInfo>> concurrentHashMapLJFF = c0p2vLJI.LJFF();
            InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
            if (interfaceC642500P1xLJIIL != null) {
                strLJI = interfaceC642500P1xLJIIL.LJI();
            } else {
                strLJI = null;
            }
            String strValueOf = String.valueOf(strLJI);
            C0P2N c0p2nLJIILL = LJIILL();
            if (c0p2nLJIILL == null || (c0p2m = c0p2nLJIILL.LIZJ) == null || (str = c0p2m.LJ) == null) {
                str = "";
            }
            if ((!StringsKt__StringsKt.isBlank(str)) && (!StringsKt__StringsKt.isBlank(strValueOf)) && c0p2vLJI.LJ(strValueOf, str) == null) {
                c0p2vLJI.LIZJ(strValueOf, new UserInfo(str, ""));
            }
            for (Map.Entry<String, CopyOnWriteArrayList<UserInfo>> entry : concurrentHashMapLJFF.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                String roomId = key;
                CopyOnWriteArrayList<UserInfo> value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "entry.value");
                Iterator<UserInfo> it = value.iterator();
                while (it.hasNext()) {
                    UserInfo next = it.next();
                    C642430P1q c642430P1q = new C642430P1q();
                    c642430P1q.LIZIZ = next.uid;
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    c642430P1q.LJIJJ = roomId;
                    InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
                    if (interfaceC642480P1vLJIIJ != null) {
                        String str3 = next.uid;
                        Intrinsics.checkNotNullExpressionValue(str3, "user.uid");
                        zLJIIL = interfaceC642480P1vLJIIJ.LJIIL(str3);
                    } else {
                        zLJIIL = false;
                    }
                    c642430P1q.LJIIIZ = zLJIIL;
                    C0P30 c0p30LIZLLL = this.LIZ.LIZLLL();
                    if (c0p30LIZLLL != null) {
                        c0p27LIZIZ = c0p30LIZLLL.LIZIZ(new C642590P2g(InterceptModule.STREAM_MIX, C0P48.LIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("interactId", next.uid), TuplesKt.to("region", c642430P1q))));
                        if (c0p27LIZIZ != null && !c0p27LIZIZ.LIZ) {
                            arrayList.add(c642430P1q);
                        }
                    } else {
                        c0p27LIZIZ = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("skip ");
                    sb.append(next);
                    sb.append(", reason ");
                    if (c0p27LIZIZ != null) {
                        str2 = c0p27LIZIZ.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    C0P9S.LIZJ("CommonStreamMixManager", StringBuilderCache.release(sb));
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("formMixRegionList regionList=");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
            C0P9S.LIZJ("CommonStreamMixManager", StringBuilderCache.release(sb2));
            return arrayList;
        }
        return arrayList;
    }

    @Override // X.C0P22
    public final void LJIIIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonStreamMixManager handleSwitchMixTypeMsg", new ALambdaS191S1100000_15(msg, this, 11));
        }
    }

    public CommonStreamMixManager(LiveLinkService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZIZ = new HashMap<>();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 518));
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = "";
        this.LJII = new LinkedHashSet();
    }

    public final C0P2R LJIILIIL(MixStreamType mixStreamType) {
        int i = C0P2D.LIZ[mixStreamType.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createMixer error, type = ");
                sb.append(mixStreamType);
                C0P9S.LIZIZ("CommonStreamMixManager", StringBuilderCache.release(sb));
                return null;
            }
            InterfaceC642470P1u linkService = this.LIZ;
            Intrinsics.checkNotNullParameter(linkService, "linkService");
            return new AndroidRtcClientStreamMixer(linkService);
        }
        InterfaceC642470P1u linkService2 = this.LIZ;
        Intrinsics.checkNotNullParameter(linkService2, "linkService");
        return new AndroidServerStreamMixer(linkService2);
    }

    @Override // X.C0P22
    public final void LJIIL(TaskMixerConfig takMixerConfig) {
        Boolean boolValueOf;
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(takMixerConfig, "takMixerConfig");
        String str = takMixerConfig.LIZJ;
        MixStreamType mixStreamType = takMixerConfig.LIZ;
        C0P1M c0p1mLJIILJJIL = LJIILJJIL();
        if (c0p1mLJIILJJIL != null) {
            c0p1mLJIILJJIL.LIZLLL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerMixerManager ");
        sb.append(takMixerConfig);
        sb.append(" stackTrace=");
        sb.append("");
        sb.append(" getEnableStackTraceLog=");
        C0P1M c0p1mLJIILJJIL2 = LJIILJJIL();
        Integer numValueOf = null;
        if (c0p1mLJIILJJIL2 != null) {
            boolValueOf = Boolean.valueOf(c0p1mLJIILJJIL2.LIZLLL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" getStackTraceLogDepth=");
        C0P1M c0p1mLJIILJJIL3 = LJIILJJIL();
        if (c0p1mLJIILJJIL3 != null) {
            Object objLIZ = C0P1F.LIZ(c0p1mLJIILJJIL3, c0p1mLJIILJJIL3.LIZ, "stackTraceLogDepth");
            if ((objLIZ instanceof Integer) && (num = (Integer) objLIZ) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = c0p1mLJIILJJIL3.LJIIIIZZ;
            }
            numValueOf = Integer.valueOf(iIntValue);
        }
        sb.append(numValueOf);
        C0P9S.LIZJ("CommonStreamMixManager", StringBuilderCache.release(sb));
        if (str != null && this.LIZIZ.containsKey(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("taskId already exist, taskId = ");
            sb2.append(str);
            C0P9S.LIZLLL("CommonStreamMixManager", StringBuilderCache.release(sb2));
            return;
        }
        if (takMixerConfig.LIZIZ == TaskMixerConfig.TaskType.MAIN) {
            this.LJFF = str;
            takMixerConfig.LJ = this.LJI;
        } else {
            takMixerConfig.LJ = LJIILIIL(mixStreamType);
        }
        this.LIZIZ.put(str, takMixerConfig);
    }

    @Override // X.C0P22
    public final void LJIIJ(String roomId, C642640P2l c642640P2l) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (c642640P2l != null) {
            this.LJ.put(roomId, c642640P2l);
        } else if (this.LJ.containsKey(roomId)) {
            this.LJ.remove(roomId);
        }
        LJFF(false, false);
    }

    @Override // X.C0P22
    public final void LJIIJJI(JSONObject jSONObject, FrameType frameType) {
        C0P3F c0p3fLJIJI;
        Intrinsics.checkNotNullParameter(frameType, "frameType");
        C0P9S.LIZ("CommonStreamMixManager", "updateAuthInfo");
        if (frameType != FrameType.DEFAULT_OCCUPY && (c0p3fLJIJI = this.LIZ.LJIJI()) != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonStreamMixManager updateAuthInfo", new ALambdaS289S0300000_15(this, frameType, jSONObject, 20));
        }
    }
}
