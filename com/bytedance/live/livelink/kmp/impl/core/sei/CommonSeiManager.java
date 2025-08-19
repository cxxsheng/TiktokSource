package com.bytedance.live.livelink.kmp.impl.core.sei;

import X.C0P1E;
import X.C0P1K;
import X.C0P1M;
import X.C0P22;
import X.C0P34;
import X.C0P5A;
import X.C0P9S;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import X.InterfaceC642740P2v;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.sei.SeiDataType;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class CommonSeiManager implements InterfaceC642740P2v {
    public final InterfaceC642470P1u LIZ;
    public final Set<String> LIZIZ;
    public volatile boolean LIZJ;
    public int LIZLLL;
    public long LJ;
    public AndroidPublishSeiCache LJFF;
    public boolean LJI;

    @Override // X.InterfaceC642740P2v
    public void LIZJ(Object obj, String str) {
    }

    @Override // X.InterfaceC642740P2v
    public void LJ(String interactId, Object seiData, SeiDataType seiDataType) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(seiData, "seiData");
        Intrinsics.checkNotNullParameter(seiDataType, "seiDataType");
    }

    @Override // X.InterfaceC642740P2v
    public final void LIZLLL() {
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ != null) {
            c0p22LJIJ.LJFF(true, false);
        }
    }

    @Override // X.InterfaceC642740P2v
    public final Object LIZIZ() {
        int size;
        AndroidPublishSeiCache androidPublishSeiCache;
        AndroidPublishSeiCache androidPublishSeiCache2 = this.LJFF;
        if (androidPublishSeiCache2 != null) {
            synchronized (androidPublishSeiCache2.LIZIZ) {
                size = ((ArrayList) androidPublishSeiCache2.LIZIZ).size();
            }
        } else {
            size = 0;
        }
        if (size > 0 && (androidPublishSeiCache = this.LJFF) != null) {
            return androidPublishSeiCache.LIZJ();
        }
        return null;
    }

    public final void LJI() {
        String strLIZ;
        Set<String> set = this.LIZIZ;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        String strLIZ2 = null;
        if (interfaceC642540P2bLJIILL != null) {
            strLIZ = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_ENGINE_EVENT, new C0P5A("onSEIMessageReceived"), new CommonSeiManager$init$1(this));
        } else {
            strLIZ = null;
        }
        set.add(strLIZ);
        Set<String> set2 = this.LIZIZ;
        InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL2 != null) {
            strLIZ2 = interfaceC642540P2bLJIILL2.LIZ(EventCategory.AUDIO_MANAGER, null, new CommonSeiManager$init$2(this));
        }
        set2.add(strLIZ2);
    }

    public void LJII() {
        InterfaceC642540P2b interfaceC642540P2bLJIILL;
        for (String str : this.LIZIZ) {
            if (str != null && (interfaceC642540P2bLJIILL = this.LIZ.LJIILL()) != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.LIZIZ.clear();
    }

    @Override // X.InterfaceC642740P2v
    public final void start() {
        Character characterLIZIZ;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start call isAnchor=");
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null) {
            characterLIZIZ = c0p1mLIZ.LIZIZ();
        } else {
            characterLIZIZ = null;
        }
        if (characterLIZIZ == Character.ANCHOR) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C0P9S.LIZJ("CommonSeiManager", StringBuilderCache.release(sb));
        AndroidPublishSeiCache androidPublishSeiCache = this.LJFF;
        if (androidPublishSeiCache != null) {
            ((ArrayList) androidPublishSeiCache.LIZIZ).clear();
        }
        InterfaceC642470P1u linkService = this.LIZ;
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.LJFF = new AndroidPublishSeiCache(linkService);
        this.LJI = false;
    }

    @Override // X.InterfaceC642740P2v
    public final void stop() {
        boolean z;
        Character characterLIZIZ;
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        boolean z2 = false;
        if (c0p1mLIZ != null && c0p1mLIZ.LJIILLIIL()) {
            z = true;
        } else {
            z = false;
        }
        C0P1M c0p1mLIZ2 = this.LIZ.LIZ();
        if (c0p1mLIZ2 != null) {
            characterLIZIZ = c0p1mLIZ2.LIZIZ();
        } else {
            characterLIZIZ = null;
        }
        if (characterLIZIZ == Character.ANCHOR) {
            z2 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop call isClientMix=");
        sb.append(z);
        sb.append(" isAnchor=");
        sb.append(z2);
        C0P9S.LIZJ("CommonSeiManager", StringBuilderCache.release(sb));
        if (z && z2) {
            this.LJI = true;
            C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
            if (c0p1eLJIJJLI == null) {
                return;
            }
            c0p1eLJIJJLI.addSeiField("app_data", null, -1, true, true, 0);
            c0p1eLJIJJLI.addSeiField("canvas", null, -1, true, true, 0);
            c0p1eLJIJJLI.addSeiField("source", null, -1, true, true, 0);
        }
        AndroidPublishSeiCache androidPublishSeiCache = this.LJFF;
        if (androidPublishSeiCache != null) {
            ((ArrayList) androidPublishSeiCache.LIZIZ).clear();
        }
        this.LJFF = null;
    }

    public CommonSeiManager(LiveLinkService linkService) {
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.LIZ = linkService;
        this.LIZIZ = new LinkedHashSet();
    }

    @Override // X.InterfaceC642740P2v
    public final void LIZ(String appDataStr) throws JSONException {
        Intrinsics.checkNotNullParameter(appDataStr, "appDataStr");
        try {
            if (this.LJI) {
                C0P9S.LIZJ("CommonSeiManager", "Interact sei already cleared, don't add again!");
                return;
            }
            C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
            if (c0p1eLJIJJLI == null) {
                return;
            }
            C0P1M c0p1mLIZ = this.LIZ.LIZ();
            if (c0p1mLIZ != null) {
                if (c0p1mLIZ.LJIILJJIL()) {
                    c0p1eLJIJJLI.addSeiField("app_data", appDataStr, 1, false, false, 0);
                    c0p1eLJIJJLI.addSeiField("ts", Long.valueOf(System.currentTimeMillis()), 1, false, true, 0);
                }
                JSONObject jSONObjectPut = new JSONObject().put("w", c0p1mLIZ.LJJIJL.LIZ).put("h", c0p1mLIZ.LJJIJL.LIZIZ).put("bgnd", c0p1mLIZ.LJJIJL.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …().backgroundColorString)");
                c0p1eLJIJJLI.addSeiField("canvas", jSONObjectPut, -1, true, true, 0);
            }
            c0p1eLJIJJLI.addSeiField("app_data", appDataStr, -1, true, true, 0);
            c0p1eLJIJJLI.addSeiField("source", "LiveCore_Android_MixStream_byte", -1, true, true, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.sei.CommonSeiManager", "composeRtcClientMixSei", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("composeRtcClientMixSei catch Exception ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
            C0P9S.LIZLLL("CommonSeiManager", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC642740P2v
    public final Object LJFF(Object obj) throws JSONException {
        String strLIZIZ;
        C0P34 c0p34LJIIL;
        String str = "";
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ == null || !c0p1mLIZ.LJIILJJIL() || c0p1mLIZ.LJI() != MixStreamType.SERVER_MIX || !this.LIZJ) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (obj != null) {
            this.LIZLLL++;
            return null;
        }
        if (this.LIZLLL >= 3) {
            C0P9S.LIZJ("CommonSeiManager", "Updating talking state has been delayed " + this.LIZLLL + " frames.");
        }
        this.LIZLLL = 0;
        this.LJ = jCurrentTimeMillis;
        this.LIZJ = false;
        try {
            C0P1K c0p1k = c0p1mLIZ.LJJIJL;
            int i = c0p1k.LIZ;
            int i2 = c0p1k.LIZIZ;
            C0P22 c0p22LJIJ = this.LIZ.LJIJ();
            if (c0p22LJIJ == null || (c0p34LJIIL = c0p1mLIZ.LJIIL()) == null || (strLIZIZ = c0p34LJIIL.LIZIZ(i, i2, c0p22LJIJ.LJ())) == null) {
                strLIZIZ = "";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("app_data", strLIZIZ);
            jSONObject.put("ts", jCurrentTimeMillis);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "appDataJson.toString()");
            str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.sei.CommonSeiManager", "composeServerMixSei", "java/lang/Exception", ProfileManager.VERSION);
            C0P9S.LIZIZ("CommonSeiManager", "composeServerMixSei error=" + e.getMessage() + ' ' + ExceptionsKt__ExceptionsKt.stackTraceToString(e));
        }
        AndroidPublishSeiCache androidPublishSeiCache = this.LJFF;
        if (androidPublishSeiCache == null) {
            return null;
        }
        return androidPublishSeiCache.LIZIZ(str);
    }
}
