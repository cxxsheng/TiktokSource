package com.bytedance.live.livelink.kmp.impl.core.audio;

import X.C0P1E;
import X.C0P1F;
import X.C0P1M;
import X.C0P20;
import X.C0P22;
import X.C0P25;
import X.C0P2L;
import X.C0P2M;
import X.C0P2N;
import X.C0P2Z;
import X.C0P3F;
import X.C0P5L;
import X.C0P9S;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642480P1v;
import X.InterfaceC642540P2b;
import X.InterfaceC642710P2s;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.core.audio.AudioMode;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.AudioFrameCallbackMethod;
import com.ss.bytertc.engine.data.AudioPropertiesInfo;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.MediaStreamType;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS128S0110000_15;
import kotlin.jvm.internal.ALambdaS144S1200000_15;
import kotlin.jvm.internal.ALambdaS160S0101000_15;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS28S1110000_15;
import kotlin.jvm.internal.ALambdaS7S2110000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS85S1300000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes8.dex */
public class CommonAudioManager implements InterfaceC642480P1v {
    public final InterfaceC642470P1u LIZ;
    public final Set<String> LIZIZ;
    public final C0P2N LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, Boolean>> LJIIJJI;

    @Override // X.InterfaceC642480P1v
    public String LIZ() {
        return "";
    }

    @Override // X.InterfaceC642480P1v
    public void LJIILL(AudioFrameCallbackMethod method, AudioSampleRate audioSampleRate, AudioChannel audioChannel, Object obj) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(audioSampleRate, "audioSampleRate");
        Intrinsics.checkNotNullParameter(audioChannel, "audioChannel");
    }

    @Override // X.InterfaceC642480P1v
    public void LJJLIIJ() {
    }

    @Override // X.InterfaceC642480P1v
    public void LJLIIIL() {
    }

    @Override // X.InterfaceC642480P1v
    public void LLIILII(String filePath, String samiConfig) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(samiConfig, "samiConfig");
    }

    @Override // X.InterfaceC642480P1v
    public void setAudioScenario(int i) {
    }

    @Override // X.InterfaceC642480P1v
    public final boolean LJJZZI() {
        return this.LJI;
    }

    public final String LJIIZILJ() {
        String str;
        C0P2M c0p2m;
        C0P2N c0p2n = this.LIZJ;
        if (c0p2n != null && (c0p2m = c0p2n.LIZJ) != null) {
            str = c0p2m.LIZIZ;
        } else {
            str = null;
        }
        return String.valueOf(str);
    }

    public final void LJIJJ() {
        Set<String> set = this.LIZIZ;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        String strLIZ = null;
        if (interfaceC642540P2bLJIILL != null) {
            strLIZ = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_ENGINE_EVENT, null, new CommonAudioManager$init$1(this));
        }
        set.add(strLIZ);
    }

    public final void LJJ() {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager pause", new ALambdaS846S0100000_15(this, 524));
        }
    }

    public final void LJJIFFI() {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager resume", new ALambdaS846S0100000_15(this, 525));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LLD() {
        if (this.LJ == -1) {
            return;
        }
        this.LJ = -1;
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager disableAudioAEDReport", new ALambdaS846S0100000_15(this, 522));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LLIIIL() {
        if (this.LIZLLL == -1) {
            return;
        }
        this.LIZLLL = -1;
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager disableAudioAVDReport", new ALambdaS846S0100000_15(this, 523));
        }
    }

    @Override // X.InterfaceC642480P1v
    public void stop() {
        this.LJII = false;
        this.LJIIJ = false;
        this.LJIIIIZZ = false;
        LJIILLIIL(false);
        LJIL(LJIIZILJ(), true);
        LJIJJLI(LJIIZILJ(), true);
    }

    @Override // X.InterfaceC642480P1v
    public final void LJIILJJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableFramePublish originIsNeed= ");
        sb.append(this.LJII);
        sb.append(" isEnable=");
        sb.append(true);
        C0P9S.LIZJ("CommonAudioManager", StringBuilderCache.release(sb));
        this.LJII = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("location: setEnableFramePublish isEnable=");
        sb2.append(true);
        StringBuilderCache.release(sb2);
        LJIILLIIL(true);
    }

    public final void LJJI() {
        InterfaceC642540P2b interfaceC642540P2bLJIILL;
        for (String str : this.LIZIZ) {
            if (str != null && (interfaceC642540P2bLJIILL = this.LIZ.LJIILL()) != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.LIZIZ.clear();
    }

    @Override // X.InterfaceC642480P1v
    public final void LJLLI(boolean z) {
        this.LJIIIZ = z;
    }

    @Override // X.InterfaceC642480P1v
    public final void LJIIJJI(String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager updateAudioScene", new ALambdaS191S1100000_15(sceneId, this, 12));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJIILIIL(int i) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            interfaceC642410P1oLIZ.LLF(i);
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJLIL(int i) {
        if (this.LJ == i) {
            return;
        }
        this.LJ = i;
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager enableAudioAEDReport", new ALambdaS160S0101000_15(this, i, 6));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJLILLLLZI(int i) {
        if (this.LIZLLL == i) {
            return;
        }
        this.LIZLLL = i;
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager enableAudioVADReport", new ALambdaS160S0101000_15(this, i, 7));
        }
    }

    public CommonAudioManager(LiveLinkService linkService) {
        C0P2N c0p2n;
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.LIZ = linkService;
        this.LIZIZ = new LinkedHashSet();
        C0P25 c0p25 = linkService.LIZIZ;
        if (c0p25 != null) {
            c0p2n = (C0P2N) c0p25.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class));
        } else {
            c0p2n = null;
        }
        this.LIZJ = c0p2n;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = true;
        this.LJIIIIZZ = true;
        this.LJIIJJI = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC642480P1v
    public final void LJFF(AudioMode audioMode) {
        Intrinsics.checkNotNullParameter(audioMode, "audioMode");
        C0P9S.LIZJ("CommonAudioManager", "switchLiveAudioMode");
        InterfaceC642470P1u service = this.LIZ;
        Intrinsics.checkNotNullParameter(service, "service");
        C0P1E c0p1eLJIJJLI = service.LJIJJLI();
        if (c0p1eLJIJJLI != null) {
            int i = C0P2Z.LIZ[audioMode.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        i2 = 4;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i2 = 7;
                }
            }
            c0p1eLJIJJLI.switchAudioMode(i2);
        }
    }

    public final void LJIILLIIL(boolean z) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        InterfaceC642410P1o interfaceC642410P1oLIZ2;
        if (z) {
            InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
            if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ2 = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                interfaceC642410P1oLIZ2.startAudioCapture();
                return;
            }
            return;
        }
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ2 = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ2 == null || (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ2.LIZ()) == null) {
            return;
        }
        interfaceC642410P1oLIZ.stopAudioCapture();
    }

    @Override // X.InterfaceC642480P1v
    public final void LLFF(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioOriginalLevelReport old=");
        sb.append(this.LJIIJ);
        sb.append(" new=");
        sb.append(z);
        C0P9S.LIZJ("CommonAudioManager", StringBuilderCache.release(sb));
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager enableAudioOriginalLevelReport", new ALambdaS128S0110000_15(this, z, 8));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LIZJ(boolean z) {
        boolean zBooleanValue;
        AudioDeviceModule audioDeviceModuleLIZ;
        Boolean bool;
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null) {
            Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "enableSetupAudioPushStream");
            if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = c0p1mLIZ.LJJIII;
            }
            if (zBooleanValue) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enableAudioPushStream call enable=");
                sb.append(z);
                C0P9S.LIZJ("CommonAudioManager", StringBuilderCache.release(sb));
                C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
                if (c0p1eLJIJJLI != null && (audioDeviceModuleLIZ = c0p1eLJIJJLI.LIZ()) != null) {
                    audioDeviceModuleLIZ.enableAudioPushStream(z);
                }
            }
        }
    }

    @Override // X.InterfaceC642480P1v
    public final boolean LJIIL(String rtcUserId) {
        Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
        for (Map.Entry<String, ConcurrentHashMap<String, Boolean>> entry : this.LJIIJJI.entrySet()) {
            if (this.LJIIJ) {
                if (!Intrinsics.areEqual(entry.getKey(), LJIIZILJ()) && entry.getValue().containsKey(rtcUserId)) {
                    Boolean bool = entry.getValue().get(rtcUserId);
                    if (bool == null) {
                        return false;
                    }
                    return bool.booleanValue();
                }
            } else if (Intrinsics.areEqual(entry.getKey(), LJIIZILJ())) {
                Boolean bool2 = entry.getValue().get(rtcUserId);
                if (bool2 == null) {
                    return false;
                }
                return bool2.booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010d  */
    @Override // X.InterfaceC642480P1v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void start(boolean r11) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager.start(boolean):void");
    }

    @Override // X.InterfaceC642480P1v
    public final void LIZIZ(RemoteStreamKey remoteStreamKey, AudioAlignmentMode audioAlignmentMode) {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager-setAudioAlignmentProperty", new ALambdaS289S0300000_15(remoteStreamKey, this, audioAlignmentMode, 21));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJ(String roomId, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager muteLocalAudio", new ALambdaS28S1110000_15(this, roomId, z, 3));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJIIJ(StreamIndex streamIndex, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager unPublishAudioStream", new ALambdaS144S1200000_15(roomId, streamIndex, this, 5));
        }
    }

    public final void LJIJJLI(String str, boolean z) {
        C0P20 c0p20LIZJ;
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(str)) != null) {
            if (z) {
                c0p20LIZJ.LJIIIZ();
            } else {
                c0p20LIZJ.LJIILJJIL();
            }
        }
    }

    public final void LJIL(String str, boolean z) {
        C0P20 c0p20LIZJ;
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(str)) != null) {
            this.LJI = z;
            c0p20LIZJ.LJIIIIZZ(!z);
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJJLJ(StreamIndex streamIndex, AudioEncodeConfig audioEncodeConfig) {
        C0P3F c0p3fLJIJI;
        if (streamIndex != null && (c0p3fLJIJI = this.LIZ.LJIJI()) != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager-setAudioEncodeConfig", new ALambdaS289S0300000_15(streamIndex, this, audioEncodeConfig, 22));
        }
    }

    public final boolean LJIJ(String roomId, String rtcUserId) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.LJIIJJI.get(roomId);
        if (concurrentHashMap != null && (bool = concurrentHashMap.get(rtcUserId)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC642480P1v
    public void LLIIZ(String str, boolean z) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        InterfaceC642410P1o interfaceC642410P1oLIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableLocalAudio ");
        sb.append(z);
        sb.append(' ');
        sb.append(str);
        C0P9S.LIZJ("CommonAudioManager", StringBuilderCache.release(sb));
        if (z) {
            InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
            if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ2 = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                interfaceC642410P1oLIZ2.startAudioCapture();
                return;
            }
            return;
        }
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ2 = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ2 == null || (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ2.LIZ()) == null) {
            return;
        }
        interfaceC642410P1oLIZ.stopAudioCapture();
    }

    public final void LJIJI(boolean z, RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr) {
        int iIntValue;
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        Set<String> setKeySet;
        ConcurrentHashMap<String, Boolean> concurrentHashMap2;
        String str;
        C0P2M c0p2m;
        boolean z2;
        String strLJIIZILJ;
        Integer num;
        int length = remoteAudioPropertiesInfoArr.length;
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null) {
            Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "volumeThreshold");
            if ((objLIZ instanceof Integer) && (num = (Integer) objLIZ) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 30;
        }
        String[] strArr = new String[length];
        boolean[] zArr = new boolean[length];
        int[] iArr = new int[length];
        int[] iArr2 = new int[length];
        HashSet hashSet = new HashSet();
        String strLJIIZILJ2 = LJIIZILJ();
        boolean z3 = false;
        for (int i = 0; i < length; i++) {
            RemoteAudioPropertiesInfo remoteAudioPropertiesInfo = remoteAudioPropertiesInfoArr[i];
            String str2 = remoteAudioPropertiesInfo.streamKey.userId;
            Intrinsics.checkNotNullExpressionValue(str2, "info.streamKey.userId");
            strLJIIZILJ2 = remoteAudioPropertiesInfo.streamKey.roomId;
            Intrinsics.checkNotNullExpressionValue(strLJIIZILJ2, "info.streamKey.roomId");
            hashSet.add(str2);
            AudioPropertiesInfo audioPropertiesInfo = remoteAudioPropertiesInfo.audioPropertiesInfo;
            int i2 = audioPropertiesInfo.linearVolume;
            if (i2 >= iIntValue) {
                z2 = true;
            } else {
                z2 = false;
            }
            strArr[i] = str2;
            zArr[i] = z2;
            iArr[i] = i2;
            iArr2[i] = audioPropertiesInfo.vad;
            String str3 = remoteAudioPropertiesInfo.streamKey.roomId;
            Intrinsics.checkNotNullExpressionValue(str3, "info.streamKey.roomId");
            if (LJIJ(str3, str2) != z2) {
                z3 = true;
            }
            if (z) {
                strLJIIZILJ = LJIIZILJ();
            } else {
                strLJIIZILJ = remoteAudioPropertiesInfo.streamKey.roomId;
            }
            LJJII(strLJIIZILJ, str2, z2);
        }
        if (!z3 && this.LJIIJJI.containsKey(strLJIIZILJ2) && (concurrentHashMap = this.LJIIJJI.get(strLJIIZILJ2)) != null && (setKeySet = concurrentHashMap.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (z) {
                    C0P2N c0p2n = this.LIZJ;
                    if (c0p2n != null && (c0p2m = c0p2n.LIZJ) != null) {
                        str = c0p2m.LJ;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(next, str)) {
                        continue;
                    }
                }
                if (!hashSet.contains(next) && (concurrentHashMap2 = this.LJIIJJI.get(strLJIIZILJ2)) != null && Intrinsics.areEqual(concurrentHashMap2.get(next), Boolean.TRUE)) {
                    if (next != null) {
                        ConcurrentHashMap concurrentHashMap3 = this.LJIIJJI.get(strLJIIZILJ2);
                        if (concurrentHashMap3 != null) {
                            concurrentHashMap3.put(next, Boolean.FALSE);
                        }
                        z3 = true;
                    }
                }
            }
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.AUDIO_MANAGER, C0P5L.LIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("isMainRoom", Boolean.valueOf(z)), TuplesKt.to("updateMixTalkingState", Boolean.valueOf(z3)), TuplesKt.to("ids", strArr), TuplesKt.to("talkStates", zArr), TuplesKt.to("volumes", iArr), TuplesKt.to("vads", iArr2))));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJI(String roomId, String str, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager muteAllRemoteAudioStreams", new ALambdaS7S2110000_15(this, roomId, z, str, 1));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJIIIIZZ(String roomId, StreamIndex streamIndex, Map<String, Integer> volumes) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(volumes, "volumes");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager setRemoteAudioPlaybackVolume", new ALambdaS85S1300000_15((Map) volumes, (Map<String, Integer>) roomId, (String) streamIndex, (StreamIndex) this, (CommonAudioManager) 2));
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJIIIZ(String roomId, StreamIndex streamIndex, AudioContentTypeConfig config) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(config, "config");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager publishAudioStream", new ALambdaS85S1300000_15(roomId, this, streamIndex, config, 1));
        }
    }

    public final void LJJII(String str, String str2, boolean z) {
        Map<String, C0P20> mapLIZ;
        if (str == null) {
            InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
            if (interfaceC642710P2sLJIIIIZZ != null && (mapLIZ = interfaceC642710P2sLJIIIIZZ.LIZ()) != null) {
                for (Map.Entry<String, C0P20> entry : mapLIZ.entrySet()) {
                    if (this.LJIIJJI.containsKey(entry.getKey())) {
                        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.LJIIJJI.get(entry.getKey());
                        if (concurrentHashMap != null) {
                            concurrentHashMap.put(str2, Boolean.valueOf(z));
                        }
                    } else {
                        ConcurrentHashMap<String, Boolean> concurrentHashMap2 = new ConcurrentHashMap<>();
                        concurrentHashMap2.put(str2, Boolean.valueOf(z));
                        this.LJIIJJI.put(entry.getKey(), concurrentHashMap2);
                    }
                }
                return;
            }
            return;
        }
        if (this.LJIIJJI.containsKey(str)) {
            ConcurrentHashMap<String, Boolean> concurrentHashMap3 = this.LJIIJJI.get(str);
            if (concurrentHashMap3 != null) {
                concurrentHashMap3.put(str2, Boolean.valueOf(z));
                return;
            }
            return;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap4 = new ConcurrentHashMap<>();
        concurrentHashMap4.put(str2, Boolean.valueOf(z));
        this.LJIIJJI.put(str, concurrentHashMap4);
    }

    @Override // X.InterfaceC642480P1v
    public final void LIZLLL(final String roomId, final StreamIndex streamIndex, final String interactId, final int i) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager setRemoteAudioPlaybackVolume", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager$setRemoteAudioPlaybackVolume$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    InterfaceC642410P1o interfaceC642410P1oLIZ;
                    RemoteStreamKey remoteStreamKey = new RemoteStreamKey(roomId, interactId, streamIndex);
                    InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
                    if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
                        interfaceC642410P1oLIZ.LJFF(remoteStreamKey, i);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC642480P1v
    public final void LJII(final String roomId, final StreamIndex streamIndex, final String interactId, final boolean z, final String str) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonAudioManager muteRemoteAudioStream", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager$muteRemoteAudioStream$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C0P20 c0p20LIZJ;
                    C0P22 c0p22LJIJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("muteRemoteAudioStream roomId=");
                    sb.append(roomId);
                    sb.append(" interactId=");
                    sb.append(interactId);
                    sb.append(" mute=");
                    sb.append(z);
                    sb.append(" reason=");
                    sb.append(str);
                    sb.append(", call muteRemoteAudioStream isStopSubscribe=");
                    sb.append(z);
                    sb.append(", call updateMixStream updateLayout=false updateImage=false");
                    C0P9S.LIZJ("CommonAudioManager", StringBuilderCache.release(sb));
                    InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
                    if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(roomId)) != null) {
                        boolean z2 = z;
                        String str2 = interactId;
                        StreamIndex streamIndex2 = streamIndex;
                        String str3 = roomId;
                        CommonAudioManager commonAudioManager = this;
                        if (z2) {
                            c0p20LIZJ.LJIILIIL(str2, streamIndex2, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                        } else {
                            c0p20LIZJ.LJ(str2, streamIndex2, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                        }
                        if (Intrinsics.areEqual(str3, commonAudioManager.LJIIZILJ()) && (c0p22LJIJ = commonAudioManager.LIZ.LJIJ()) != null) {
                            c0p22LJIJ.LJFF(false, false);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
