package kotlin.jvm.internal;

import X.C0P1E;
import X.C0P1M;
import X.C0P1Y;
import X.C0P20;
import X.C0P3N;
import X.C0P3W;
import X.C0P9S;
import X.C629590Ofy;
import X.C642490P1w;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.impl.core.link.LinkManager;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager$updateMainRoomSubscribeState$1$updateStream$1;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager$updateMainRoomSubscribeState$1$updateStream$2;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$1;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.MediaStreamType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class ALambdaS21S1210000_15 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S1210000_15 aLambdaS21S1210000_15) {
        Function3 chorusManager$updateMainRoomSubscribeState$1$updateStream$2;
        C0P20 c0p20LIZLLL = C642490P1w.LIZLLL((ChorusManager) aLambdaS21S1210000_15.l2);
        if (c0p20LIZLLL != null) {
            if (aLambdaS21S1210000_15.z3) {
                chorusManager$updateMainRoomSubscribeState$1$updateStream$2 = new ChorusManager$updateMainRoomSubscribeState$1$updateStream$1(c0p20LIZLLL);
            } else {
                chorusManager$updateMainRoomSubscribeState$1$updateStream$2 = new ChorusManager$updateMainRoomSubscribeState$1$updateStream$2(c0p20LIZLLL);
            }
            chorusManager$updateMainRoomSubscribeState$1$updateStream$2.invoke(aLambdaS21S1210000_15.s0, StreamIndex.STREAM_INDEX_MAIN, (MediaStreamType) aLambdaS21S1210000_15.l1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateMainRoomSubscribeState, uid: ");
            sb.append(aLambdaS21S1210000_15.s0);
            sb.append(", type: ");
            sb.append((MediaStreamType) aLambdaS21S1210000_15.l1);
            C0P9S.LIZ("ChorusManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S1210000_15 aLambdaS21S1210000_15) {
        Function3 chorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$2;
        C0P20 c0p20 = ((ChorusManager) aLambdaS21S1210000_15.l2).LJIJ;
        if (c0p20 != null) {
            if (aLambdaS21S1210000_15.z3) {
                chorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$2 = new ChorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$1(c0p20);
            } else {
                chorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$2 = new ChorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$2(c0p20);
            }
            chorusManager$updateSubRoomSubscribeByAnchor$1$updateStream$2.invoke(aLambdaS21S1210000_15.s0, StreamIndex.STREAM_INDEX_3RD, (MediaStreamType) aLambdaS21S1210000_15.l1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSubRoomSubscribeByAnchor, uid: ");
            sb.append(aLambdaS21S1210000_15.s0);
            sb.append(", type: ");
            sb.append((MediaStreamType) aLambdaS21S1210000_15.l1);
            C0P9S.LIZ("ChorusManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S1210000_15 aLambdaS21S1210000_15) throws JSONException {
        MixStreamType mixStreamTypeLJI;
        C0P3N c0p3nLIZIZ;
        if (((LinkManager) aLambdaS21S1210000_15.l2).LIZJ.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopLink isStopped skip ");
            sb.append(aLambdaS21S1210000_15.s0);
            C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb));
        } else {
            ((LinkManager) aLambdaS21S1210000_15.l2).LIZLLL.set(false);
            ((LinkManager) aLambdaS21S1210000_15.l2).LIZJ.set(true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stop skipResetLayer ");
            sb2.append(aLambdaS21S1210000_15.z3);
            sb2.append(" audioCert ");
            sb2.append(aLambdaS21S1210000_15.l1);
            sb2.append(" source ");
            sb2.append(aLambdaS21S1210000_15.s0);
            C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb2));
            Object obj = aLambdaS21S1210000_15.l1;
            if (obj != null) {
                PrivacyCertManager.getInstance().saveCert(1, obj, "PlatformUtils.startMix");
            }
            C629590Ofy.LIZ();
            C0P1E c0p1eLJIJJLI = ((LinkManager) aLambdaS21S1210000_15.l2).LIZ.LJIJJLI();
            if (c0p1eLJIJJLI != null) {
                LinkManager linkManager = (LinkManager) aLambdaS21S1210000_15.l2;
                C0P1Y c0p1yLJIJJ = linkManager.LIZ.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null) {
                    c0p3nLIZIZ.LJIIIZ(c0p1eLJIJJLI.LJI(), c0p1eLJIJJLI.LIZLLL());
                }
                c0p1eLJIJJLI.switchAudioMode(1);
                AudioDeviceModule audioDeviceModuleLIZ = c0p1eLJIJJLI.LIZ();
                if (audioDeviceModuleLIZ != null) {
                    audioDeviceModuleLIZ.EnableServerCfg();
                    audioDeviceModuleLIZ.enableBuiltInNS(true);
                }
                C0P9S.LIZJ("LinkManager", "set byte audio config to live config");
                if (linkManager.LJIJJLI()) {
                    c0p1eLJIJJLI.setShouldAutoReconnect(true);
                    c0p1eLJIJJLI.setEnableServerMix(false);
                    C0P9S.LIZJ("LinkManager", "ServerMixOpt stopLink setShouldAutoReconnect true setEnableServerMix false");
                }
                C0P1M c0p1mLJIILIIL = linkManager.LJIILIIL();
                if (c0p1mLJIILIIL != null) {
                    mixStreamTypeLJI = c0p1mLJIILIIL.LJI();
                } else {
                    mixStreamTypeLJI = null;
                }
                if (mixStreamTypeLJI == MixStreamType.SERVER_MIX) {
                    List<String> urls = c0p1eLJIJJLI.getUrls();
                    if (!urls.isEmpty()) {
                        c0p1eLJIJJLI.LJII();
                        c0p1eLJIJJLI.start(urls);
                        C0P9S.LIZJ("LinkManager", "start push stream ");
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("optServerMix ");
            sb3.append(((LinkManager) aLambdaS21S1210000_15.l2).LJIJJLI());
            sb3.append(" mServerStreamMixStartSuccess ");
            sb3.append(((LinkManager) aLambdaS21S1210000_15.l2).LJFF);
            C0P9S.LIZJ("LinkManager", StringBuilderCache.release(sb3));
            if (((LinkManager) aLambdaS21S1210000_15.l2).LJIJJLI() && ((LinkManager) aLambdaS21S1210000_15.l2).LJFF.get()) {
                C0P9S.LIZJ("LinkManager", "ServerMixOpt stopLink");
                LinkManager linkManager2 = (LinkManager) aLambdaS21S1210000_15.l2;
                final ALambdaS28S1110000_15 aLambdaS28S1110000_15 = new ALambdaS28S1110000_15(linkManager2, aLambdaS21S1210000_15.z3, aLambdaS21S1210000_15.s0, 6);
                linkManager2.LJI = new C0P3W(new Runnable() { // from class: X.0JaO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS28S1110000_15.invoke();
                    }
                });
            } else {
                ((LinkManager) aLambdaS21S1210000_15.l2).LJJII(aLambdaS21S1210000_15.s0, aLambdaS21S1210000_15.z3);
            }
            if (aLambdaS21S1210000_15.l1 != null) {
                PrivacyCertManager.getInstance().popCert(1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1210000_15(LinkManager linkManager, String str, boolean z, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l2 = linkManager;
        this.s0 = str;
        this.z3 = z;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1210000_15(ChorusManager chorusManager, boolean z, String str, MediaStreamType mediaStreamType, int i) {
        super(0);
        this.$t = i;
        this.l2 = chorusManager;
        this.z3 = z;
        this.s0 = str;
        this.l1 = mediaStreamType;
    }
}
