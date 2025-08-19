package com.bytedance.live.livelink.kmp.impl.core.instance;

import X.C0P1E;
import X.C0P1F;
import X.C0P1H;
import X.C0P1M;
import X.C0P1P;
import X.C0P1Y;
import X.C0P22;
import X.C0P25;
import X.C0P29;
import X.C0P2B;
import X.C0P2M;
import X.C0P2N;
import X.C0P2V;
import X.C0P30;
import X.C0P32;
import X.C0P35;
import X.C0P36;
import X.C0P3F;
import X.C0P3H;
import X.C0P3R;
import X.C0P3U;
import X.C0P4F;
import X.C0P5T;
import X.C0P9S;
import X.C470810IRo;
import X.C640570Oxg;
import X.C642440P1r;
import X.C642550P2c;
import X.C642580P2f;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642480P1v;
import X.InterfaceC642500P1x;
import X.InterfaceC642540P2b;
import X.InterfaceC642710P2s;
import X.InterfaceC642730P2u;
import X.InterfaceC642740P2v;
import android.opengl.EGLContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.params.LiveRtcMixStreamType;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidStreamMixerManager;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonRTCEngineManager;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonRTCRoomManager;
import com.bytedance.live.livelink.kmp.impl.base.statistic.InteractLogStatics;
import com.bytedance.live.livelink.kmp.impl.base.thread.ThreadManager;
import com.bytedance.live.livelink.kmp.impl.core.audio.AndroidAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.link.LinkManager;
import com.bytedance.live.livelink.kmp.impl.core.rtc.ForwardStreamManager;
import com.bytedance.live.livelink.kmp.impl.core.rtc.PublicStreamManager;
import com.bytedance.live.livelink.kmp.impl.core.sei.AndroidSeiManager;
import com.bytedance.live.livelink.kmp.impl.core.user.LinkUserManager;
import com.bytedance.live.livelink.kmp.impl.extend.ExtendManager;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager;
import com.bytedance.live.livelink.kmp.impl.extend.spatialaudio.SpatialAudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.opengl.GLThreadManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LiveLinkService implements InterfaceC642470P1u {
    public C642550P2c LIZ;
    public C0P25 LIZIZ;
    public ThreadManager LIZJ;
    public LinkManager LIZLLL;
    public C0P29 LJ;
    public CommonRTCEngineManager LJFF;
    public CommonRTCRoomManager LJI;
    public C0P1P LJII;
    public AndroidAudioManager LJIIIIZZ;
    public AndroidSeiManager LJIIIZ;
    public C642580P2f LJIIJ;
    public ForwardStreamManager LJIIJJI;
    public PublicStreamManager LJIIL;
    public AndroidStreamMixerManager LJIILIIL;
    public LinkUserManager LJIILJJIL;
    public InteractLogStatics LJIILL;
    public ExtendManager LJIILLIIL;
    public C0P1M LJIIZILJ;
    public C0P1E LJIJ;
    public final AtomicBoolean LJIJI = new AtomicBoolean(false);
    public final AtomicBoolean LJIJJ = new AtomicBoolean(false);

    @Override // X.InterfaceC642470P1u
    public final C0P1M LIZ() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P35 LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P30 LIZLLL() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P2V LJI() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC642470P1u
    public final InterfaceC642710P2s LJIIIIZZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P36 LJIIIZ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC642470P1u
    public final InterfaceC642480P1v LJIIJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC642470P1u
    public final InterfaceC642740P2v LJIIJJI() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC642470P1u
    public final InterfaceC642500P1x LJIIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P3H LJIILIIL() {
        return this.LJ;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P3U LJIILJJIL() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC642470P1u
    public final InterfaceC642540P2b LJIILL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC642470P1u
    public final InterfaceC642730P2u LJIILLIIL() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC642470P1u
    public final InterfaceC642090P0i LJIIZILJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P22 LJIJ() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P3F LJIJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P1Y LJIJJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P1E LJIJJLI() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P4F LIZIZ() {
        ExtendManager extendManager = this.LJIILLIIL;
        if (extendManager != null) {
            return (C0P4F) extendManager.LIZLLL.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC642470P1u
    public final ChorusManager LJ() {
        ExtendManager extendManager = this.LJIILLIIL;
        if (extendManager != null) {
            return (ChorusManager) extendManager.LIZIZ.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC642470P1u
    public final C0P5T LJFF() {
        ExtendManager extendManager = this.LJIILLIIL;
        if (extendManager != null) {
            return (C0P5T) extendManager.LJ.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC642470P1u
    public final SpatialAudioManager LJII() {
        ExtendManager extendManager = this.LJIILLIIL;
        if (extendManager != null) {
            return (SpatialAudioManager) extendManager.LIZJ.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC642470P1u
    public final void pause() {
        ThreadManager threadManager = this.LIZJ;
        if (threadManager != null) {
            threadManager.LIZIZ(0L, "LiveLinkService pause", new ALambdaS846S0100000_15(this, 527));
        }
    }

    @Override // X.InterfaceC642470P1u
    public final void resume() {
        ThreadManager threadManager = this.LIZJ;
        if (threadManager != null) {
            threadManager.LIZIZ(0L, "LiveLinkService pause", new ALambdaS846S0100000_15(this, 528));
        }
    }

    public final void LJJ() {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        CommonRTCRoomManager commonRTCRoomManager;
        String str;
        C0P2N c0p2n;
        C0P2M c0p2m;
        C0P9S.LIZJ("LiveLinkService", "createRTCRoom");
        CommonRTCEngineManager commonRTCEngineManager = this.LJFF;
        if (commonRTCEngineManager != null && (interfaceC642410P1oLIZ = commonRTCEngineManager.LIZ()) != null && (commonRTCRoomManager = this.LJI) != null) {
            C0P25 c0p25 = this.LIZIZ;
            if (c0p25 != null && (c0p2n = (C0P2N) c0p25.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null) {
                str = c0p2m.LIZIZ;
            } else {
                str = null;
            }
            commonRTCRoomManager.LIZIZ(interfaceC642410P1oLIZ, String.valueOf(str));
        }
    }

    public final void LJJI(C0P1M c0p1m) {
        boolean zBooleanValue;
        int i;
        C0P2N c0p2n;
        C642440P1r c642440P1r;
        C0P3R c0p3r;
        Boolean bool;
        LiveCore.Builder builderLJIILLIIL;
        C640570Oxg interact;
        C0P9S.LIZJ("LiveLinkService", "updateConfig");
        if (Intrinsics.areEqual(c0p1m, this.LJIIZILJ)) {
            C0P9S.LIZLLL("LiveLinkService", "updateConfig config is same as current config ignore");
            return;
        }
        this.LJIIZILJ = c0p1m;
        C0P9S.LIZJ("LiveLinkService", "updateLinkParams");
        C0P25 c0p25 = this.LIZIZ;
        if (c0p25 != null) {
            C0P1E c0p1e = this.LJIJ;
            C0P3R c0p3r2 = new C0P3R();
            if (c0p1e != null && (builderLJIILLIIL = c0p1e.LJIILLIIL()) != null && (interact = builderLJIILLIIL.getInteract()) != null) {
                c0p3r2.LIZ = interact.mixOnClient;
                c0p3r2.LIZIZ = interact.enableSingleChorusFixedAVSync;
                c0p3r2.LIZJ = interact.singleChorusRenderSinkMaxSize;
                c0p3r2.LIZLLL = interact.singleChorusAuxMaxDelay;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config mixOnClient# ");
            sb.append(c0p3r2.LIZ);
            C0P9S.LIZ("VPassConfigParser", StringBuilderCache.release(sb));
            c0p25.LIZ(c0p3r2, "TYPE_VPASS_CONFIG");
        }
        C0P2B.LIZ(this, c0p1m.LJIIJ());
        boolean zLIZ = C470810IRo.LIZ(c0p1m.LJIIIIZZ(), "rtc_ab_server_mix_switch_opt", "rtc_enable_server_mix_switch_opt", false);
        C0P1M c0p1m2 = this.LJIIZILJ;
        if (c0p1m2 != null) {
            c0p1m2.LJIIJJI = zLIZ;
            C0P1F.LIZIZ(c0p1m2, c0p1m2.LIZ, "optServerMixSwitch", Boolean.valueOf(zLIZ));
        }
        C0P9S.LIZJ("LiveLinkService", "checkMixStreamType");
        if (c0p1m.LIZIZ() == Character.ANCHOR) {
            MixStreamType mixStreamTypeLJI = c0p1m.LJI();
            MixStreamType mixStreamType = MixStreamType.NONE;
            if (mixStreamTypeLJI == mixStreamType) {
                C0P9S.LIZJ("LiveLinkService", "set default mix stream type to SERVER_MIX");
                c0p1m.LJIJ(MixStreamType.SERVER_MIX);
            }
            if (c0p1m.LJI() != mixStreamType) {
                Object objLIZ = C0P1F.LIZ(c0p1m, c0p1m.LIZ, "needCheckClientMixerParams");
                if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = c0p1m.LJJIZ;
                }
                if (zBooleanValue) {
                    try {
                        C0P25 c0p252 = this.LIZIZ;
                        if (c0p252 != null && (c0p3r = (C0P3R) c0p252.LIZIZ("TYPE_VPASS_CONFIG", Reflection.getOrCreateKotlinClass(C0P3R.class))) != null && c0p3r.LIZ != null) {
                            C0P9S.LIZJ("LiveLinkService", "checkMixOnClientParams mixOnClient Params: " + c0p3r.LIZ);
                            boolean zLJIL = LJIL(c0p1m.LJ().toString(), c0p3r.LIZ);
                            if (c0p1m.LJI() != mixStreamType) {
                                if (zLJIL) {
                                    C0P9S.LIZJ("LiveLinkService", "enableMixOnClient true set mix stream type to RTC_CLIENT_MIX");
                                    c0p1m.LJIJ(MixStreamType.RTC_CLIENT_MIX);
                                } else {
                                    C0P9S.LIZJ("LiveLinkService", "enableMixOnClient false set mix stream type to SERVER_MIX");
                                    c0p1m.LJIJ(MixStreamType.SERVER_MIX);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.ins3.LiveLinkService", "chmixoclip", "java/lang/Exception", ProfileManager.VERSION);
                        C0P9S.LIZLLL("LiveLinkService", "checkMixOnClientParams error " + e);
                    }
                    C0P25 c0p253 = this.LIZIZ;
                    if (c0p253 != null && (c0p2n = (C0P2N) c0p253.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c642440P1r = c0p2n.LIZLLL) != null) {
                        i = c642440P1r.LIZIZ;
                    } else {
                        i = -1;
                    }
                    C0P9S.LIZJ("LiveLinkService", "checkRTCExtInfo mix type " + i);
                    if (i == LiveRtcMixStreamType.SERVER_MIX.getValue()) {
                        c0p1m.LJIJ(MixStreamType.SERVER_MIX);
                    } else if (i == LiveRtcMixStreamType.RTC_CLIENT_MIX.getValue()) {
                        c0p1m.LJIJ(MixStreamType.RTC_CLIENT_MIX);
                    }
                }
            }
        } else {
            MixStreamType mixStreamTypeLJI2 = c0p1m.LJI();
            MixStreamType mixStreamType2 = MixStreamType.NONE;
            if (mixStreamTypeLJI2 != mixStreamType2) {
                C0P9S.LIZLLL("LiveLinkService", "Guest doesn't need mix stream!");
                c0p1m.LJIJ(mixStreamType2);
            }
        }
        c0p1m.LJJIJIL = 5;
        C0P1F.LIZIZ(c0p1m, c0p1m.LIZ, "logReportInterval", 5);
        c0p1m.LJJIIJ = true;
        C0P32 c0p32 = c0p1m.LIZ;
        Boolean bool2 = Boolean.TRUE;
        C0P1F.LIZIZ(c0p1m, c0p32, "roiOn", bool2);
        C0P1F.LIZIZ(c0p1m, c0p1m.LIZ, "enableInteractConnectionStatics", Boolean.FALSE);
        C0P1F.LIZIZ(c0p1m, c0p1m.LIZ, "enableRemoteUserStatics", bool2);
        EGLContext eGLContext = GLThreadManager.getEGLContext();
        Intrinsics.checkNotNullExpressionValue(eGLContext, "getEGLContext()");
        C0P1F.LIZIZ(c0p1m, c0p1m.LIZ, "EGLContext", eGLContext);
        if (c0p1m.LIZIZ() == Character.ANCHOR) {
            C0P1H.LIZ(this);
        }
    }

    public static boolean LJIL(String str, JSONObject jSONObject) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() % 100);
        if (jSONObject != null) {
            try {
                if (jSONObject.optJSONObject("byte") != null) {
                    int i = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "byte"), str);
                    C0P9S.LIZJ("LiveLinkService", "checkVendorClientMixPercentage scene " + str + " percentage " + i);
                    if (i <= iCurrentTimeMillis) {
                        return false;
                    }
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.ins3.LiveLinkService", "chvenclimixper14", "java/lang/Exception", ProfileManager.VERSION);
                C0P9S.LIZLLL("LiveLinkService", "checkVendorClientMixPercentage error " + e);
            }
        }
        return false;
    }
}
