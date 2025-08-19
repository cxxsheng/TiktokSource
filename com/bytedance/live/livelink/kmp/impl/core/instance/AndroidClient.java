package com.bytedance.live.livelink.kmp.impl.core.instance;

import X.AbstractC641380Oyz;
import X.C0CCD;
import X.C0P0H;
import X.C0P0K;
import X.C0P0R;
import X.C0P1F;
import X.C0P1I;
import X.C0P1K;
import X.C0P1M;
import X.C0P1O;
import X.C0P1W;
import X.C0P1Y;
import X.C0P20;
import X.C0P21;
import X.C0P22;
import X.C0P25;
import X.C0P2M;
import X.C0P2N;
import X.C0P2P;
import X.C0P32;
import X.C0P36;
import X.C0P37;
import X.C0P3F;
import X.C0P3G;
import X.C0P3N;
import X.C0P3T;
import X.C0P3U;
import X.C0P4C;
import X.C0P4E;
import X.C0P4F;
import X.C0P5E;
import X.C0P5F;
import X.C0P5G;
import X.C0P5H;
import X.C0P5T;
import X.C0P9S;
import X.C629640Og3;
import X.C637140Os9;
import X.C640750Oxy;
import X.C641020OyP;
import X.C641190Oyg;
import X.C641780Ozd;
import X.C641840Ozj;
import X.C641890Ozo;
import X.C641940Ozt;
import X.C641990Ozy;
import X.C642350P1i;
import X.C642510P1y;
import X.C642520P1z;
import X.C642550P2c;
import X.C642640P2l;
import X.C642680P2p;
import X.C642800P3b;
import X.C642810P3c;
import X.C642820P3d;
import X.C642830P3e;
import X.C642840P3f;
import X.C642850P3g;
import X.C642860P3h;
import X.C642870P3i;
import X.C642880P3j;
import X.C643370P5g;
import X.C644630PAc;
import X.InterfaceC316300CLh;
import X.InterfaceC640360OxL;
import X.InterfaceC641520OzD;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642480P1v;
import X.InterfaceC642500P1x;
import X.InterfaceC642630P2k;
import X.InterfaceC642740P2v;
import X.InterfaceC644820PAv;
import android.opengl.EGLContext;
import android.util.AndroidRuntimeException;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.config.InteractMode;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.video.VideoDataType;
import com.bytedance.live.livelink.kmp.api.core.mixer.FrameType;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion;
import com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig;
import com.bytedance.live.livelink.kmp.api.core.rtc.PublicStreamType;
import com.bytedance.live.livelink.kmp.api.core.video.VideoPipelineType;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonRTCEngineManager;
import com.bytedance.live.livelink.kmp.impl.base.rtc.CommonRTCRoomManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.AndroidClient;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager;
import com.bytedance.live.livelink.kmp.impl.extend.spatialaudio.SpatialAudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;
import com.ss.bytertc.engine.NetworkTimeInfo;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.audio.ISimilaritySingScoringManager;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.AudioFrameCallbackMethod;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.RemoteVideoConfig;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.live.ChorusCacheSyncMode;
import com.ss.bytertc.engine.live.MixedStreamVideoType;
import com.ss.bytertc.engine.type.MediaTypeEnhancementConfig;
import com.ss.bytertc.engine.type.SubtitleConfig;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS128S0110000_15;
import kotlin.jvm.internal.ALambdaS160S0101000_15;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS28S1110000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AndroidClient implements Client {
    public final InterfaceC642470P1u LIZ;
    public InterfaceC316300CLh LIZIZ;
    public C637140Os9 LIZJ;
    public AndroidRTCRoom LIZLLL;
    public AndroidRTCRoom LJ;
    public AndroidRTCEngine LJFF;
    public final Set<String> LJI;
    public C642520P1z LJII;
    public C642510P1y LJIIIIZZ;
    public C0P37 LJIIIZ;

    @Override // com.bytedance.android.livelinksdk.Client
    public final C641990Ozy LLI() {
        return null;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final RTCRoomEx LLL() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final RTCEngine getRtcEngine() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final RTCRoom getRtcRoom() {
        return this.LIZLLL;
    }

    public final C0P2P LJIIL() {
        return this.LIZ.LJ();
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final JSONObject getDebugInfo() {
        return new JSONObject();
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void pause() {
        this.LIZ.pause();
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void resume() {
        this.LIZ.resume();
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LIZLLL() {
        InterfaceC642740P2v interfaceC642740P2vLJIIJJI = this.LIZ.LJIIJJI();
        if (interfaceC642740P2vLJIIJJI != null) {
            interfaceC642740P2vLJIIJJI.LIZLLL();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLIIJ() {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LJJLIIJ();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJZ() {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            return c0p2pLJIIL.LJJZ();
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final boolean LJJZZI() {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            return interfaceC642480P1vLJIIJ.LJJZZI();
        }
        return false;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLIIIL() {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LJLIIIL();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLLILLLL() {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            return ((ChorusManager) c0p2pLJIIL).LJIIZILJ();
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJZL() {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            c0p2pLJIIL.LJZL();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLD() {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LLD();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIIL() {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LLIIIL();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIILZL() {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            c0p2pLJIIL.LLIILZL();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILLIZIL() {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            c0p2pLJIIL.LLILLIZIL();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final ISimilaritySingScoringManager LLJJJJLIIL() {
        AndroidRTCEngine androidRTCEngine = this.LJFF;
        if (androidRTCEngine != null) {
            return androidRTCEngine.getSimilaritySingScoringManager();
        }
        return null;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final String getRtcRoomId() {
        String roomId;
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        if (androidRTCRoom != null) {
            roomId = androidRTCRoom.getRoomId();
        } else {
            roomId = null;
        }
        return String.valueOf(roomId);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void stop() {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LJIIIZ(null, "AndroidClient stop", false);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int stopNetworkDetection() {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            return interfaceC642500P1xLJIIL.stopNetworkDetection();
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJFF() {
        C0P9S.LIZJ("AndroidClient", "startPushData");
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LJFF();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLIIIJILLIZJL() {
        C0P9S.LIZJ("AndroidClient", "joinChannel");
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LIZJ(getRtcRoomId(), null, false, false);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLIIIJJIZ() {
        String roomId;
        C0P3U c0p3uLJIILJJIL = this.LIZ.LJIILJJIL();
        if (c0p3uLJIILJJIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            c0p3uLJIILJJIL.LJFF(String.valueOf(roomId));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJLIIIJLJLI() {
        InterfaceC642630P2k interfaceC642630P2kLIZLLL;
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ != null && (interfaceC642630P2kLIZLLL = c0p22LJIJ.LIZLLL()) != null) {
            interfaceC642630P2kLIZLLL.LJJLIIIJLJLI();
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJLIIIJLLLLLLLZ() {
        InterfaceC642630P2k interfaceC642630P2kLIZLLL;
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ != null && (interfaceC642630P2kLIZLLL = c0p22LJIJ.LIZLLL()) != null) {
            interfaceC642630P2kLIZLLL.LJJLIIIJLLLLLLLZ();
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final boolean LJJLL() {
        MixStreamType mixStreamTypeLJI;
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null) {
            mixStreamTypeLJI = c0p1mLIZ.LJI();
        } else {
            mixStreamTypeLJI = null;
        }
        if (mixStreamTypeLJI == MixStreamType.RTC_CLIENT_MIX) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLJLLL() {
        C0P9S.LIZJ("AndroidClient", "stopSubtitle");
        C0P4F c0p4fLIZIZ = this.LIZ.LIZIZ();
        if (c0p4fLIZIZ != null) {
            return c0p4fLIZIZ.LJLJLLL();
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLLJ() {
        C0P9S.LIZJ("AndroidClient", "startInteract");
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LJ(null);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final boolean LJZI() {
        C0P3N c0p3nLIZIZ;
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null) {
            return c0p3nLIZIZ.LJII;
        }
        return false;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLFZ() {
        String roomId;
        C0P3U c0p3uLJIILJJIL = this.LIZ.LJIILJJIL();
        if (c0p3uLJIILJJIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            c0p3uLJIILJJIL.LIZIZ(String.valueOf(roomId));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final NetworkTimeInfo LLIIIZ() {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            return interfaceC642410P1oLIZ.LLIIIZ();
        }
        return null;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILIL() {
        String roomId;
        C0P3U c0p3uLJIILJJIL = this.LIZ.LJIILJJIL();
        if (c0p3uLJIILJJIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            c0p3uLJIILJJIL.LIZLLL(String.valueOf(roomId));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIZ() {
        String roomId;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        AndroidRTCRoom androidRTCRoom = this.LJ;
        if (androidRTCRoom != null && (roomId = androidRTCRoom.getRoomId()) != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJIIJ(StreamIndex.STREAM_INDEX_3RD, roomId);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Os9, X.0PAv, java.lang.Object] */
    @Override // com.bytedance.android.livelinksdk.Client
    public final InterfaceC644820PAv LLJJJJJIL() {
        C637140Os9 c637140Os9 = this.LIZJ;
        if (c637140Os9 != null) {
            Intrinsics.checkNotNull(c637140Os9);
            return c637140Os9;
        }
        ?? r0 = new InterfaceC644820PAv() { // from class: X.0Os9
            public C637130Os8 LIZ;

            @Override // X.InterfaceC644820PAv
            public final void init() {
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                C0P1Y c0p1yLJIJJ = this.LIZIZ.LIZ.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    c637100Os5LIZIZ.LJ();
                }
            }

            @Override // X.InterfaceC644820PAv
            public final void release() {
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                C0P1Y c0p1yLJIJJ = this.LIZIZ.LIZ.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    c637100Os5LIZIZ.LJI();
                }
            }

            @Override // X.InterfaceC644820PAv
            public final int LIZIZ(VideoMixer.VideoMixerDescription videoMixerDescription) {
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                C0P1Y c0p1yLJIJJ = this.LIZIZ.LIZ.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    return c637100Os5LIZIZ.LIZJ(videoMixerDescription);
                }
                return 0;
            }

            @Override // X.InterfaceC644820PAv
            public final void LIZJ(TEBundle tEBundle) {
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                C0P1Y c0p1yLJIJJ = this.LIZIZ.LIZ.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    c637100Os5LIZIZ.LJIIIZ(tEBundle);
                }
            }

            @Override // X.InterfaceC644820PAv
            public final void LIZLLL(int i) {
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                C0P1Y c0p1yLJIJJ = this.LIZIZ.LIZ.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    c637100Os5LIZIZ.LJIIIIZZ(i);
                }
            }

            @Override // X.InterfaceC644820PAv
            public final void LJFF(boolean z) {
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                C0P1Y c0p1yLJIJJ = this.LIZIZ.LIZ.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    c637100Os5LIZIZ.LIZLLL(z);
                }
            }

            @Override // X.InterfaceC644820PAv
            public final void LJI(C644680PAh c644680PAh) {
                C0P1Y c0p1yLJIJJ;
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                AndroidClient androidClient = this.LIZIZ;
                if (androidClient.LIZIZ != null && (c0p1yLJIJJ = androidClient.LIZ.LJIJJ()) != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    c637100Os5LIZIZ.LJII(this.LIZ);
                }
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0Os8] */
            @Override // X.InterfaceC644820PAv
            public final void LIZ(final C644680PAh c644680PAh) {
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                C0P1Y c0p1yLJIJJ;
                C0P3N c0p3nLIZIZ2;
                C637100Os5 c637100Os5LIZIZ2;
                C637130Os8 c637130Os8 = this.LIZ;
                if (c637130Os8 != null && (c0p1yLJIJJ = this.LIZIZ.LIZ.LJIJJ()) != null && (c0p3nLIZIZ2 = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ2 = c0p3nLIZIZ2.LIZIZ()) != null) {
                    c637100Os5LIZIZ2.LJII(c637130Os8);
                }
                this.LIZ = new InterfaceC637160OsB(c644680PAh) { // from class: X.0Os8
                    public final InterfaceC637150OsA LIZ;

                    @Override // X.InterfaceC637160OsB
                    public final void LIZIZ() {
                        InterfaceC637150OsA interfaceC637150OsA = this.LIZ;
                        if (interfaceC637150OsA != null) {
                            interfaceC637150OsA.LIZIZ();
                        }
                    }

                    {
                        this.LIZ = c644680PAh;
                    }

                    @Override // X.InterfaceC637160OsB
                    public final void LIZ(VideoFrame videoFrame) {
                        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
                        InterfaceC637150OsA interfaceC637150OsA = this.LIZ;
                        if (interfaceC637150OsA != null) {
                            interfaceC637150OsA.LIZ(videoFrame);
                        }
                    }
                };
                C0P1Y c0p1yLJIJJ2 = this.LIZIZ.LIZ.LJIJJ();
                if (c0p1yLJIJJ2 != null && (c0p3nLIZIZ = c0p1yLJIJJ2.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    c637100Os5LIZIZ.LIZ(this.LIZ);
                }
            }

            @Override // X.InterfaceC644820PAv
            public final void LJ(int i, VideoFrame videoFrame) {
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                C0P1Y c0p1yLJIJJ = this.LIZIZ.LIZ.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    c637100Os5LIZIZ.LJFF(i, videoFrame);
                }
            }

            @Override // X.InterfaceC644820PAv
            public final void LJII(int i, VideoMixer.VideoMixerDescription videoMixerDescription) {
                C0P3N c0p3nLIZIZ;
                C637100Os5 c637100Os5LIZIZ;
                C0P1Y c0p1yLJIJJ = this.LIZIZ.LIZ.LJIJJ();
                if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null && (c637100Os5LIZIZ = c0p3nLIZIZ.LIZIZ()) != null) {
                    c637100Os5LIZIZ.LJIIJ(i, videoMixerDescription);
                }
            }
        };
        this.LIZJ = r0;
        Intrinsics.checkNotNull(r0);
        return r0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void disableRemoteOrientation() {
        String roomId;
        SpatialAudioManager spatialAudioManagerLJII = this.LIZ.LJII();
        if (spatialAudioManagerLJII != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            spatialAudioManagerLJII.LIZ(String.valueOf(roomId));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void dispose() {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient dispose", new ALambdaS846S0100000_15(this, 526));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final C641020OyP getConfig() {
        C0P32 c0p32;
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null && (c0p32 = c0p1mLIZ.LIZ) != null) {
            return c0p32.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void start() {
        C0P9S.LIZJ("AndroidClient", "start");
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LIZJ(getRtcRoomId(), null, true, true);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLL() {
        String roomId;
        C0P9S.LIZJ("AndroidClient", "leaveExRtcRoom");
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LJLLI(false);
        }
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LJ;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            interfaceC642500P1xLJIIL.LJIIJJI(String.valueOf(roomId));
        }
        InterfaceC316300CLh interfaceC316300CLh = this.LIZIZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(this, 1002, 0L, new Object[0]);
        }
    }

    public final void LJ(String str) {
        this.LJI.add(str);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLIIIIL(C640750Oxy c640750Oxy) {
        throw new AndroidRuntimeException("Hidden API");
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJIIIIZZ(String str) {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LJIIIIZZ(str);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLIL(int i) {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LJLIL(i);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLILLLLZI(int i) {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LJLILLLLZI(i);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLJJI(int i) {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            return interfaceC642500P1xLJIIL.LJLJJI(i);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLJJL(float f) {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            return interfaceC642500P1xLJIIL.LJLJJL(f);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJZ(ChorusCacheSyncMode chorusCacheSyncMode) {
        C0P2P c0p2pLJIIL;
        if (chorusCacheSyncMode == null || (c0p2pLJIIL = LJIIL()) == null) {
            return -1;
        }
        return c0p2pLJIIL.LJZ(chorusCacheSyncMode);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLFII(List<String> list) {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            c0p2pLJIIL.LLFII(list);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIL(boolean z) {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            c0p2pLJIIL.LLIIL(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILLL(boolean z) {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            c0p2pLJIIL.LLILLL(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILZ(boolean z) {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LLILZ(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLJJJJ(List<? extends C641940Ozt> infos) {
        Intrinsics.checkNotNullParameter(infos, "infos");
        return LJLLL(infos, "");
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLFF(boolean z) {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            ((ChorusManager) c0p2pLJIIL).LIZJ = z;
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLI(boolean z) {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            c0p2pLJIIL.LIZ(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLLIIII(List<? extends C641940Ozt> infos) {
        Intrinsics.checkNotNullParameter(infos, "infos");
        return LLIIIJ(infos, "");
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLIL(String str) {
        C0P22 c0p22LJIJ;
        if (str != null && (c0p22LJIJ = this.LIZ.LJIJ()) != null) {
            c0p22LJIJ.LIZ(str);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void setAudioScenario(int i) {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.setAudioScenario(i);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void updateSdkParams(String str) {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LIZLLL(str);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LIZ(String str) {
        String roomId;
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            interfaceC642500P1xLJIIL.LIZIZ(String.valueOf(roomId), String.valueOf(str));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LIZIZ(String str) {
        C0P36 c0p36LJIIIZ = this.LIZ.LJIIIZ();
        if (c0p36LJIIIZ != null) {
            return c0p36LJIIIZ.LIZIZ(String.valueOf(str), PublicStreamType.VIDEO_AUDIO);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LIZJ(boolean z) {
        String roomId;
        SpatialAudioManager spatialAudioManagerLJII;
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        if (androidRTCRoom != null && (roomId = androidRTCRoom.getRoomId()) != null && (spatialAudioManagerLJII = this.LIZ.LJII()) != null) {
            spatialAudioManagerLJII.LIZIZ(roomId, z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJI(String str) {
        C0P36 c0p36LJIIIZ = this.LIZ.LJIIIZ();
        if (c0p36LJIIIZ != null) {
            return c0p36LJIIIZ.LIZ(String.valueOf(str), PublicStreamType.VIDEO_AUDIO);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJII(boolean z) {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient muteLocalVideo", new ALambdaS128S0110000_15(z, this, 10));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJLIIIJL(String waterMarkId) {
        InterfaceC642630P2k interfaceC642630P2kLIZLLL;
        Intrinsics.checkNotNullParameter(waterMarkId, "waterMarkId");
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ != null && (interfaceC642630P2kLIZLLL = c0p22LJIJ.LIZLLL()) != null) {
            return interfaceC642630P2kLIZLLL.LJJLIIIJL(waterMarkId);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLZ(boolean z) {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient muteAllRemoteVideoStreams", new ALambdaS128S0110000_15(z, this, 9));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLF(int i) {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient setPlayBackVolume", new ALambdaS160S0101000_15(i, this, 8));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLII(boolean z) {
        C0P1O c0p1oLJFF;
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null) {
            c0p1oLJFF.LJIIZILJ(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILZIL(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener) {
        C0P3N c0p3nLIZIZ;
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null) {
            c0p3nLIZIZ.LJI(iLiveCoreVideoFrameAvailableListener);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILZLL(AudioContentTypeConfig audioContentTypeConfig) {
        String roomId;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        AndroidRTCRoom androidRTCRoom = this.LJ;
        if (androidRTCRoom != null && (roomId = androidRTCRoom.getRoomId()) != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJIIIZ(roomId, StreamIndex.STREAM_INDEX_3RD, audioContentTypeConfig);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIZLLLIL(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener) {
        C0P3N c0p3nLIZIZ;
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null) {
            c0p3nLIZIZ.LIZ(iLiveCoreVideoFrameAvailableListener);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJI(boolean z) {
        C0P3N c0p3nLIZIZ;
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null) {
            c0p3nLIZIZ.LJII(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJILJIL(boolean z) {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient setOnlyConsumeAllRemoteSei", new ALambdaS128S0110000_15(z, this, 12));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJ(boolean z) {
        String roomId;
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LJ;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            interfaceC642500P1xLJIIL.LLF(String.valueOf(roomId), z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJI(AbstractC641380Oyz abstractC641380Oyz) {
        C642510P1y c642510P1y = this.LJIIIIZZ;
        C642520P1z c642520P1z = null;
        if (c642510P1y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcRoomEventHandler");
            c642510P1y = null;
        }
        c642510P1y.LIZLLL = abstractC641380Oyz;
        C642520P1z c642520P1z2 = this.LJII;
        if (c642520P1z2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEngineEventHandler");
        } else {
            c642520P1z = c642520P1z2;
        }
        c642520P1z.LIZLLL = abstractC641380Oyz;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJIII(Map<String, Integer> map) {
        String roomId;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        AndroidRTCRoom androidRTCRoom = this.LJ;
        if (androidRTCRoom != null && (roomId = androidRTCRoom.getRoomId()) != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJIIIIZZ(roomId, StreamIndex.STREAM_INDEX_3RD, map);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJL(boolean z) {
        C0P3N c0p3nLIZIZ;
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p3nLIZIZ = c0p1yLJIJJ.LIZIZ()) != null) {
            c0p3nLIZIZ.LJIIJ(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int removeRemotePosition(String str) {
        SpatialAudioManager spatialAudioManagerLJII;
        String roomId;
        if (str == null || (spatialAudioManagerLJII = this.LIZ.LJII()) == null) {
            return -1;
        }
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        if (androidRTCRoom != null) {
            roomId = androidRTCRoom.getRoomId();
        } else {
            roomId = null;
        }
        spatialAudioManagerLJII.LJ(String.valueOf(roomId), str);
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void sendSdkControlMsg(String str) {
        C0P22 c0p22LJIJ;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (c0p22LJIJ = this.LIZ.LJIJ()) != null) {
            c0p22LJIJ.LJIIIZ(str);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void setUserVisibility(boolean z) {
        String roomId;
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            interfaceC642500P1xLJIIL.LLF(String.valueOf(roomId), z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void stop(boolean z) {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LJIIIZ(null, "AndroidClient stop", z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJIIJJI(String str) {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAudioScene sceneId=");
        sb.append(str);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        if (str != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJIIJJI(str);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJLIL(SubtitleConfig subtitleConfig) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startSubtitle mode: ");
        sb.append(subtitleConfig.mode);
        sb.append(" targetLanuage: ");
        sb.append(subtitleConfig.targetLanguage);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P4F c0p4fLIZIZ = this.LIZ.LIZIZ();
        if (c0p4fLIZIZ != null) {
            return c0p4fLIZIZ.LJJLIL(subtitleConfig);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLLI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableExtRtcRoomLocalAudioPropertiesReport enable=");
        sb.append(z);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LJLLI(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLFF(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioOriginalLevelReport enable ");
        sb.append(z);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LLFF(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIIILZ(boolean z) {
        C0P1O c0p1oLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSingleViewMode singleViewMode=");
        sb.append(z);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null) {
            c0p1oLJFF.LJIILL(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJIJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMixStreamAudioEffectType effectType=");
        sb.append(str);
        sb.append(' ');
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        ChorusManager chorusManagerLJ = this.LIZ.LJ();
        if (chorusManagerLJ != null) {
            chorusManagerLJ.LJIILL(str);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLJJIJIIJIL(C641840Ozj c641840Ozj) {
        SpatialAudioManager spatialAudioManagerLJII;
        String roomId;
        if (c641840Ozj == null || (spatialAudioManagerLJII = this.LIZ.LJII()) == null) {
            return -1;
        }
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        if (androidRTCRoom != null) {
            roomId = androidRTCRoom.getRoomId();
        } else {
            roomId = null;
        }
        spatialAudioManagerLJII.LJI(String.valueOf(roomId), C0P21.LIZ(c641840Ozj));
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJZ(InterfaceC316300CLh interfaceC316300CLh) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setListener ");
        sb.append(interfaceC316300CLh);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        this.LIZIZ = interfaceC316300CLh;
        C642510P1y c642510P1y = this.LJIIIIZZ;
        C0P37 c0p37 = null;
        if (c642510P1y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcRoomEventHandler");
            c642510P1y = null;
        }
        c642510P1y.LIZJ = interfaceC316300CLh;
        C642520P1z c642520P1z = this.LJII;
        if (c642520P1z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEngineEventHandler");
            c642520P1z = null;
        }
        c642520P1z.LIZJ = interfaceC316300CLh;
        C0P37 c0p372 = this.LJIIIZ;
        if (c0p372 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWTNEventHandler");
        } else {
            c0p37 = c0p372;
        }
        c0p37.LIZ = interfaceC316300CLh;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLLII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLocalVideoDenoiseMode enable ");
        sb.append(z);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient setLocalVideoDenoiseMode", new ALambdaS128S0110000_15(this, z, 11));
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLIIIL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableRtcAudioDiagnosis enable ");
        sb.append(z);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null) {
            c0p1mLIZ.LJJIIZ = z;
            C0P1F.LIZIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "enableRtcAudioDiagnosis", Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLILZ(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRTCRuntimeParameters ");
        sb.append(jSONObject);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LIZ(jSONObject);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLILZJ(boolean z) {
        String roomId;
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ != null) {
            AndroidRTCRoom androidRTCRoom = this.LJ;
            C642640P2l c642640P2l = null;
            String roomId2 = null;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            String strValueOf = String.valueOf(roomId);
            if (z) {
                AndroidRTCRoom androidRTCRoom2 = this.LIZLLL;
                if (androidRTCRoom2 != null) {
                    roomId2 = androidRTCRoom2.getRoomId();
                }
                c642640P2l = new C642640P2l(String.valueOf(roomId2), MixedStreamVideoType.MIXED_STREAM_VIDEO_TYPE_3RD);
            }
            c0p22LJIJ.LJIIJ(strValueOf, c642640P2l);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void setRuntimeParameters(String str) {
        if (str == null) {
            return;
        }
        try {
            InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
            if (interfaceC642500P1xLJIIL != null) {
                interfaceC642500P1xLJIIL.LIZ(new JSONObject(str));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.ins3.AndroidClient", "serunpar2", "java/lang/Exception", ProfileManager.VERSION);
            C0P9S.LIZLLL("AndroidClient", "setRuntimeParameters exception" + e);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJIIJ(Config.InteractMode interactMode) {
        InterfaceC642500P1x interfaceC642500P1xLJIIL;
        InteractMode interactMode2;
        if (interactMode != null && (interfaceC642500P1xLJIIL = this.LIZ.LJIIL()) != null) {
            switch (C0P1I.LIZJ[interactMode.ordinal()]) {
                case 1:
                    interactMode2 = InteractMode.FM;
                    break;
                case 2:
                    interactMode2 = InteractMode.PK;
                    break;
                case 3:
                    interactMode2 = InteractMode.PK_CROSS;
                    break;
                case 4:
                    interactMode2 = InteractMode.KTV;
                    break;
                case 5:
                    interactMode2 = InteractMode.MVP;
                    break;
                case 6:
                    interactMode2 = InteractMode.EQUAL_TALK_ROOM;
                    break;
                case 7:
                    interactMode2 = InteractMode.KTV_PRI;
                    break;
                case 8:
                    interactMode2 = InteractMode.KTV_CAMERA;
                    break;
                case 9:
                    interactMode2 = InteractMode.GAME_AUDIO;
                    break;
                case 10:
                    interactMode2 = InteractMode.NORMAL;
                    break;
                case 11:
                    interactMode2 = InteractMode.VIDEO_TALK_CAMERA;
                    break;
                case 12:
                    interactMode2 = InteractMode.VIDEO_TALK;
                    break;
                case 13:
                    interactMode2 = InteractMode.MULTI_ANCHOR;
                    break;
                case 14:
                    interactMode2 = InteractMode.SHARE_VIDEO;
                    break;
                case 15:
                    interactMode2 = InteractMode.SHARE_VIDEO_PRI;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            interfaceC642500P1xLJIIL.LJIIL(interactMode2);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLI(final boolean z) {
        final String roomId;
        C0P3F c0p3fLJIJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAllRemoteRender roomId=");
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        String roomId2 = null;
        if (androidRTCRoom != null) {
            roomId2 = androidRTCRoom.getRoomId();
        }
        sb.append(roomId2);
        sb.append(" canRender=");
        sb.append(z);
        sb.append(" enableAllSubscribeRemoteVideo=");
        final boolean z2 = true;
        sb.append(true);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        AndroidRTCRoom androidRTCRoom2 = this.LIZLLL;
        if (androidRTCRoom2 != null && (roomId = androidRTCRoom2.getRoomId()) != null && (c0p3fLJIJI = this.LIZ.LJIJI()) != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient enableAllRemoteRender", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.core.instance.AndroidClient$enableAllRemoteRender$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C0P1O c0p1oLJFF;
                    C0P1Y c0p1yLJIJJ = this.this$0.LIZ.LJIJJ();
                    if (c0p1yLJIJJ != null && (c0p1oLJFF = c0p1yLJIJJ.LJFF()) != null) {
                        c0p1oLJFF.LJ(z, z2);
                    }
                    InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.this$0.LIZ.LJIIJ();
                    if (interfaceC642480P1vLJIIJ != null) {
                        interfaceC642480P1vLJIIJ.LJI(roomId, "enableAllRemoteRender", !z);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLFZ(Config.MixStreamType mixStreamType) {
        String roomId;
        MixStreamType mixStreamType2;
        if (mixStreamType == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchMixType roomId=");
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        if (androidRTCRoom != null) {
            roomId = androidRTCRoom.getRoomId();
        } else {
            roomId = null;
        }
        sb.append(roomId);
        sb.append(" serverMode=");
        sb.append(mixStreamType);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ != null) {
            int i = C0P1I.LIZIZ[mixStreamType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            mixStreamType2 = MixStreamType.RTC_CLIENT_MIX;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        mixStreamType2 = MixStreamType.CLIENT_MIX;
                    }
                } else {
                    mixStreamType2 = MixStreamType.SERVER_MIX;
                }
            } else {
                mixStreamType2 = MixStreamType.NONE;
            }
            c0p22LJIJ.LJIIIIZZ(mixStreamType2);
        }
    }

    public AndroidClient(LiveLinkService service) {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        String str;
        C0P2N c0p2n;
        C0P2M c0p2m;
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LJI = new LinkedHashSet();
        CommonRTCEngineManager commonRTCEngineManager = service.LJFF;
        if (commonRTCEngineManager != null && (interfaceC642410P1oLIZ = commonRTCEngineManager.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init rtc engine on init created engine ");
            sb.append(interfaceC642410P1oLIZ);
            C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
            this.LJFF = new AndroidRTCEngine(service, interfaceC642410P1oLIZ);
        }
        CommonRTCRoomManager commonRTCRoomManager = service.LJI;
        if (commonRTCRoomManager != null) {
            C0P25 c0p25 = service.LIZIZ;
            if (c0p25 != null && (c0p2n = (C0P2N) c0p25.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null) {
                str = c0p2m.LIZIZ;
            } else {
                str = null;
            }
            C0P20 c0p20LIZJ = commonRTCRoomManager.LIZJ(String.valueOf(str));
            if (c0p20LIZJ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init main rtc room on init created room ");
                sb2.append(c0p20LIZJ);
                C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb2));
                this.LIZLLL = new AndroidRTCRoom(service, c0p20LIZJ);
            }
        }
        C0P9S.LIZJ("AndroidClient", "initEventObserver");
        C642520P1z c642520P1z = new C642520P1z(service);
        c642520P1z.LIZIZ = this;
        this.LJII = c642520P1z;
        C642510P1y c642510P1y = new C642510P1y(service);
        c642510P1y.LIZIZ = this;
        this.LJIIIIZZ = c642510P1y;
        C0P37 c0p37 = new C0P37(service);
        c0p37.LIZIZ = this;
        this.LJIIIZ = c0p37;
        C642550P2c c642550P2c = service.LIZ;
        if (c642550P2c != null) {
            LJ(c642550P2c.LIZ(EventCategory.RTC_WTN_STREAM_EVENT, null, new ALambdaS899S0100000_15(this, 749)));
        }
        C642550P2c c642550P2c2 = service.LIZ;
        if (c642550P2c2 != null) {
            LJ(c642550P2c2.LIZ(EventCategory.RTC_ENGINE_EVENT, null, new ALambdaS899S0100000_15(this, 750)));
        }
        C642550P2c c642550P2c3 = service.LIZ;
        if (c642550P2c3 != null) {
            LJ(c642550P2c3.LIZ(EventCategory.RTC_ENGINE_EVENT_EX, null, new ALambdaS899S0100000_15(this, 751)));
        }
        C642550P2c c642550P2c4 = service.LIZ;
        if (c642550P2c4 != null) {
            LJ(c642550P2c4.LIZ(EventCategory.RTC_ROOM_EVENT, null, new ALambdaS899S0100000_15(this, 752)));
        }
        C642550P2c c642550P2c5 = service.LIZ;
        if (c642550P2c5 != null) {
            LJ(c642550P2c5.LIZ(EventCategory.RTC_ROOM_EVENT_EX, null, new ALambdaS899S0100000_15(this, 753)));
        }
        C642550P2c c642550P2c6 = service.LIZ;
        if (c642550P2c6 != null) {
            c642550P2c6.LIZ(EventCategory.LINK_MANAGER, null, new ALambdaS899S0100000_15(this, 754));
        }
        C642550P2c c642550P2c7 = service.LIZ;
        if (c642550P2c7 != null) {
            LJ(c642550P2c7.LIZ(EventCategory.VIDEO_MANAGER, null, new ALambdaS899S0100000_15(this, 742)));
        }
        C642550P2c c642550P2c8 = service.LIZ;
        if (c642550P2c8 != null) {
            LJ(c642550P2c8.LIZ(EventCategory.AUDIO_MANAGER, null, new ALambdaS899S0100000_15(this, 743)));
        }
        C642550P2c c642550P2c9 = service.LIZ;
        if (c642550P2c9 != null && (strLIZ4 = c642550P2c9.LIZ(EventCategory.RTC_ROOM_MANAGER, C0P5G.LIZIZ, new ALambdaS899S0100000_15(this, 744))) != null) {
            LJ(strLIZ4);
        }
        C642550P2c c642550P2c10 = service.LIZ;
        if (c642550P2c10 != null && (strLIZ3 = c642550P2c10.LIZ(EventCategory.RTC_ROOM_MANAGER, C0P5H.LIZIZ, new ALambdaS899S0100000_15(this, 745))) != null) {
            LJ(strLIZ3);
        }
        C642550P2c c642550P2c11 = service.LIZ;
        if (c642550P2c11 != null && (strLIZ2 = c642550P2c11.LIZ(EventCategory.RTC_ENGINE_MANAGER, C0P5E.LIZIZ, new ALambdaS899S0100000_15(this, 746))) != null) {
            LJ(strLIZ2);
        }
        C642550P2c c642550P2c12 = service.LIZ;
        if (c642550P2c12 != null && (strLIZ = c642550P2c12.LIZ(EventCategory.RTC_ENGINE_MANAGER, C0P5F.LIZIZ, new ALambdaS899S0100000_15(this, 747))) != null) {
            LJ(strLIZ);
        }
        C642550P2c c642550P2c13 = service.LIZ;
        if (c642550P2c13 != null) {
            LJ(c642550P2c13.LIZ(EventCategory.RTC_MIXER_EVENT, null, new ALambdaS899S0100000_15(this, 748)));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJ(String str, InterfaceC640360OxL interfaceC640360OxL) {
        throw new AndroidRuntimeException("Unsupported");
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void setRemoteAudioPlaybackVolume(String str, int i) {
        LJLJI(str, i, "");
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLJ(StreamIndex streamIndex, AudioEncodeConfig audioEncodeConfig) {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        if (streamIndex != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJJLJ(streamIndex, audioEncodeConfig);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLIIL(byte[] bArr, StreamSycnInfoConfig streamSycnInfoConfig) {
        C0P2P c0p2pLJIIL;
        if (bArr != null && streamSycnInfoConfig != null && (c0p2pLJIIL = LJIIL()) != null) {
            c0p2pLJIIL.LJLIIL(bArr, streamSycnInfoConfig);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLFFF(String str, String str2) {
        C0P5T c0p5tLJFF = this.LIZ.LJFF();
        if (c0p5tLJFF != null) {
            c0p5tLJFF.LIZ(str, str2);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIFFJFJJ(String str, String str2) {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            c0p2pLJIIL.LLIFFJFJJ(str, str2);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIZ(String str, boolean z) {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        InterfaceC642470P1u interfaceC642470P1u = this.LIZ;
        if (interfaceC642470P1u != null && (interfaceC642480P1vLJIIJ = interfaceC642470P1u.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LLIIZ(str, z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLIL(boolean z, boolean z2) {
        C0P2P c0p2pLJIIL = LJIIL();
        if (c0p2pLJIIL != null) {
            return ((ChorusManager) c0p2pLJIIL).LJIILLIIL(z, z2);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLIIIJJI(String str, boolean z) {
        C0P3F c0p3fLJIJI;
        if (str != null && (c0p3fLJIJI = this.LIZ.LJIJI()) != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient muteRemoteVideoStream", new ALambdaS28S1110000_15(str, z, this, 4));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLLLL(String str, AudioAlignmentMode audioAlignmentMode) {
        String roomId;
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        if (androidRTCRoom != null) {
            roomId = androidRTCRoom.getRoomId();
        } else {
            roomId = null;
        }
        RemoteStreamKey remoteStreamKey = new RemoteStreamKey(roomId, str, StreamIndex.STREAM_INDEX_MAIN);
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LIZIZ(remoteStreamKey, audioAlignmentMode);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIILII(String str, String str2) {
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        if (str != null && str2 != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LLIILII(str, str2);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLILII(String str, VideoCanvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C0P36 c0p36LJIIIZ = this.LIZ.LJIIIZ();
        if (c0p36LJIIIZ != null) {
            return c0p36LJIIIZ.LLILII(str, canvas);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJIJIL(Client.ChorusSpatialAudioLayout chorusSpatialAudioLayout, int i) {
        C0P2P c0p2pLJIIL;
        C0P4C c0p4c;
        if (chorusSpatialAudioLayout != null && (c0p2pLJIIL = LJIIL()) != null) {
            if (chorusSpatialAudioLayout.ordinal() == 1) {
                c0p4c = C0P4E.LIZIZ;
            } else {
                c0p4c = new C0P4C() { // from class: X.0P4D
                };
            }
            c0p2pLJIIL.LJFF(c0p4c, i);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLF(Boolean bool, String str) {
        if (str != null && bool != null) {
            bool.booleanValue();
            C0P2P c0p2pLJIIL = LJIIL();
            if (c0p2pLJIIL != null) {
                c0p2pLJIIL.LJIIL(str, bool.booleanValue());
            }
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LL(String str, boolean z) {
        C0P3F c0p3fLJIJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOnlyConsumeRemoteSei interactId=");
        sb.append(str);
        sb.append(" onlyConsumeSei=");
        sb.append(z);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        if (str != null && (c0p3fLJIJI = this.LIZ.LJIJI()) != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient setOnlyConsumeRemoteSei", new ALambdaS28S1110000_15(this, str, z, 5));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIJLIL(String str, String str2) {
        String roomId;
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            interfaceC642500P1xLJIIL.LJII(String.valueOf(roomId), String.valueOf(str), String.valueOf(str2));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJIJIL(JSONObject jSONObject, Client.FrameType frameType) {
        FrameType frameType2;
        Intrinsics.checkNotNullParameter(frameType, "frameType");
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ != null) {
            int i = C0P1I.LIZ[frameType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            frameType2 = FrameType.METADATA_SEI;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        frameType2 = FrameType.SEI;
                    }
                } else {
                    frameType2 = FrameType.METADATA;
                }
            } else {
                frameType2 = FrameType.DEFAULT_OCCUPY;
            }
            c0p22LJIJ.LJIIJJI(jSONObject, frameType2);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJLL(Client.ChorusRole chorusRole, Boolean bool) {
        C0P3G c0p3g;
        if (chorusRole != null && bool != null) {
            bool.booleanValue();
            C0P2P c0p2pLJIIL = LJIIL();
            if (c0p2pLJIIL != null) {
                int iOrdinal = chorusRole.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            if (iOrdinal != 4) {
                                c0p3g = C642870P3i.LIZIZ;
                            } else {
                                c0p3g = C642860P3h.LIZIZ;
                            }
                        } else {
                            c0p3g = C642840P3f.LIZIZ;
                        }
                    } else {
                        c0p3g = C642880P3j.LIZIZ;
                    }
                } else {
                    c0p3g = C642850P3g.LIZIZ;
                }
                c0p2pLJIIL.LJIIJ(c0p3g, bool.booleanValue());
            }
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLJLLIL(String str, C641840Ozj c641840Ozj) {
        SpatialAudioManager spatialAudioManagerLJII;
        String roomId;
        if (str == null || c641840Ozj == null || (spatialAudioManagerLJII = this.LIZ.LJII()) == null) {
            return -1;
        }
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        if (androidRTCRoom != null) {
            roomId = androidRTCRoom.getRoomId();
        } else {
            roomId = null;
        }
        spatialAudioManagerLJII.LJFF(String.valueOf(roomId), str, C0P21.LIZ(c641840Ozj));
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLLIIL(C641890Ozo c641890Ozo, VideoSuperResolutionMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVideoSuperResolution streamKey ");
        sb.append(c641890Ozo);
        sb.append(" mode ");
        sb.append(mode);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        if (c641890Ozo == null) {
            return -1;
        }
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidClient setRemoteVideoSuperResolution", new ALambdaS289S0300000_15(this, c641890Ozo, mode, 23));
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLLIILIL(Config.ChorusCharacter chorusCharacter, String str) {
        C0P2P c0p2pLJIIL;
        C0P3T c0p3t;
        if (chorusCharacter == null || (c0p2pLJIIL = LJIIL()) == null) {
            return -1;
        }
        int iOrdinal = chorusCharacter.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    c0p3t = C642820P3d.LIZIZ;
                } else {
                    c0p3t = C642800P3b.LIZIZ;
                }
            } else {
                c0p3t = C642830P3e.LIZIZ;
            }
        } else {
            c0p3t = C642810P3c.LIZIZ;
        }
        return ((ChorusManager) c0p2pLJIIL).LJIJI(c0p3t, str);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLJLJ(boolean z, String str) {
        String roomId;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteLocalAudio roomId=");
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        String roomId2 = null;
        if (androidRTCRoom != null) {
            roomId2 = androidRTCRoom.getRoomId();
        }
        sb.append(roomId2);
        sb.append(" mute=");
        sb.append(z);
        sb.append(" reason=");
        sb.append(str);
        sb.append(", call muteLocalAudio isStopPublish=");
        sb.append(z);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        AndroidRTCRoom androidRTCRoom2 = this.LIZLLL;
        if (androidRTCRoom2 != null && (roomId = androidRTCRoom2.getRoomId()) != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJ(roomId, z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLLL(List<? extends C641940Ozt> infos, String str) {
        String roomId;
        Intrinsics.checkNotNullParameter(infos, "infos");
        C0P3U c0p3uLJIILJJIL = this.LIZ.LJIILJJIL();
        if (c0p3uLJIILJJIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            String strValueOf = String.valueOf(roomId);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(infos, 10));
            for (C641940Ozt c641940Ozt : infos) {
                String str2 = c641940Ozt.LIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "it.roomId");
                arrayList.add(new C642680P2p(str2, c641940Ozt.LIZIZ));
            }
            c0p3uLJIILJJIL.LIZ(strValueOf, str, arrayList);
            return 0;
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLIIIJ(List<? extends C641940Ozt> infos, String str) {
        String roomId;
        Intrinsics.checkNotNullParameter(infos, "infos");
        C0P3U c0p3uLJIILJJIL = this.LIZ.LJIILJJIL();
        if (c0p3uLJIILJJIL != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            String strValueOf = String.valueOf(roomId);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(infos, 10));
            for (C641940Ozt c641940Ozt : infos) {
                String str2 = c641940Ozt.LIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "it.roomId");
                arrayList.add(new C642680P2p(str2, c641940Ozt.LIZIZ));
            }
            c0p3uLJIILJJIL.LIZJ(strValueOf, str, arrayList);
            return 0;
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIJI(boolean z, String str) {
        String roomId;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchAudio roomId=");
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        String roomId2 = null;
        if (androidRTCRoom != null) {
            roomId2 = androidRTCRoom.getRoomId();
        }
        sb.append(roomId2);
        sb.append(" enable=");
        sb.append(z);
        sb.append(" reason=");
        sb.append(str);
        sb.append(", call muteLocalAudio isStopPublish=");
        boolean z2 = !z;
        sb.append(z2);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        AndroidRTCRoom androidRTCRoom2 = this.LIZLLL;
        if (androidRTCRoom2 != null && (roomId = androidRTCRoom2.getRoomId()) != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJ(roomId, z2);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILLJJLI(boolean z, String str) {
        String roomId;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteAllRemoteAudioStreams roomId=");
        AndroidRTCRoom androidRTCRoom = this.LIZLLL;
        String roomId2 = null;
        if (androidRTCRoom != null) {
            roomId2 = androidRTCRoom.getRoomId();
        }
        sb.append(roomId2);
        sb.append(" mute=");
        sb.append(z);
        sb.append(" reason=");
        sb.append(str);
        sb.append(", call muteAllRemoteAudioStreams isStopSubscribe=");
        sb.append(z);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        AndroidRTCRoom androidRTCRoom2 = this.LIZLLL;
        if (androidRTCRoom2 != null && (roomId = androidRTCRoom2.getRoomId()) != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJI(roomId, str, z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJZIJLIL(String str, C0CCD c0ccd) {
        JSONObject jSONObject;
        String str2;
        C0P1K c0p1k;
        if (str != null) {
            TaskMixerConfig taskMixerConfig = new TaskMixerConfig();
            MixStreamType mixStreamType = MixStreamType.SERVER_MIX;
            Intrinsics.checkNotNullParameter(mixStreamType, "<set-?>");
            taskMixerConfig.LIZ = mixStreamType;
            taskMixerConfig.LIZJ = str;
            taskMixerConfig.LJI = String.valueOf(c0ccd.LIZIZ);
            C641190Oyg c641190Oyg = c0ccd.LIZLLL;
            String strLJI = null;
            if (c641190Oyg != null) {
                jSONObject = c641190Oyg.LIZ;
            } else {
                jSONObject = null;
            }
            taskMixerConfig.LJII = jSONObject;
            if (c641190Oyg != null) {
                str2 = c641190Oyg.LJII;
            } else {
                str2 = null;
            }
            taskMixerConfig.LJIIIIZZ = str2;
            C0P1M c0p1mLIZ = this.LIZ.LIZ();
            if (c0p1mLIZ != null) {
                c0p1k = c0p1mLIZ.LJJIJL;
            } else {
                c0p1k = null;
            }
            taskMixerConfig.LJFF = c0p1k;
            C642350P1i c642350P1i = new C642350P1i();
            InterfaceC641520OzD interfaceC641520OzD = c0ccd.LIZJ;
            if (interfaceC641520OzD != null) {
                c642350P1i.LIZ = interfaceC641520OzD;
            }
            taskMixerConfig.LJIIIZ = c642350P1i;
            TaskMixerConfig.TaskType taskType = TaskMixerConfig.TaskType.EXTRA;
            Intrinsics.checkNotNullParameter(taskType, "<set-?>");
            taskMixerConfig.LIZIZ = taskType;
            InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
            if (interfaceC642500P1xLJIIL != null) {
                strLJI = interfaceC642500P1xLJIIL.LJI();
            }
            String strValueOf = String.valueOf(strLJI);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            taskMixerConfig.LIZLLL = strValueOf;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startExtraStreamMixTask extraConfig={");
            sb.append(c0ccd.LIZIZ);
            sb.append(" mixType=");
            sb.append(c0ccd.LIZ);
            C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
            C0P22 c0p22LJIJ = this.LIZ.LJIJ();
            if (c0p22LJIJ != null) {
                c0p22LJIJ.LJIIL(taskMixerConfig);
            }
            C0P22 c0p22LJIJ2 = this.LIZ.LJIJ();
            if (c0p22LJIJ2 != null) {
                c0p22LJIJ2.LIZIZ(str);
            }
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJIIIZ(String str, boolean z, String str2) {
        AndroidRTCRoom androidRTCRoom;
        String roomId;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        if (str != null && (androidRTCRoom = this.LIZLLL) != null && (roomId = androidRTCRoom.getRoomId()) != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJII(roomId, StreamIndex.STREAM_INDEX_MAIN, str, z, str2);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJILJILJ(String str, String str2, boolean z) {
        String roomId;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        AndroidRTCRoom androidRTCRoom = this.LJ;
        if (androidRTCRoom != null && (roomId = androidRTCRoom.getRoomId()) != null && str != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LJII(roomId, StreamIndex.STREAM_INDEX_3RD, str, z, str2);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJILLL(String str, IVideoSink videoSink, VideoPixelFormat videoPixelFormat) {
        Intrinsics.checkNotNullParameter(videoSink, "videoSink");
        C0P36 c0p36LJIIIZ = this.LIZ.LJIIIZ();
        if (c0p36LJIIIZ != null) {
            RemoteVideoSinkConfig remoteVideoSinkConfig = new RemoteVideoSinkConfig();
            remoteVideoSinkConfig.pixelFormat = videoPixelFormat;
            c0p36LJIIIZ.LIZJ(str, videoSink, remoteVideoSinkConfig);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJL(Client.AudioFrameCallbackType type, int i, C0P0R c0p0r) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            AudioFrameCallbackMethod audioFrameCallbackMethodFromId = AudioFrameCallbackMethod.fromId(type.value());
            Intrinsics.checkNotNullExpressionValue(audioFrameCallbackMethodFromId, "fromId(type.value())");
            AudioSampleRate audioSampleRateFromId = AudioSampleRate.fromId(i);
            Intrinsics.checkNotNullExpressionValue(audioSampleRateFromId, "fromId(sampleRate)");
            AudioChannel audioChannelFromId = AudioChannel.fromId(1);
            Intrinsics.checkNotNullExpressionValue(audioChannelFromId, "fromId(channelCount)");
            interfaceC642480P1vLJIIJ.LJIILL(audioFrameCallbackMethodFromId, audioSampleRateFromId, audioChannelFromId, c0p0r);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJLIL(String str, C0CCD c0ccd, int i) {
        ChorusManager chorusManagerLJ;
        if (str != null && c0ccd != null && (chorusManagerLJ = this.LIZ.LJ()) != null) {
            String str2 = c0ccd.LIZLLL.LJII;
            Intrinsics.checkNotNullExpressionValue(str2, "extraConfig.model.baseRoomID");
            String str3 = c0ccd.LIZLLL.LJIIIIZZ;
            Intrinsics.checkNotNullExpressionValue(str3, "extraConfig.model.baseUId");
            chorusManagerLJ.LJIJ(c0ccd.LIZLLL.LJIIJJI, str, str2, str3);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLJI(String str, int i, String str2) {
        AndroidRTCRoom androidRTCRoom;
        String roomId;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteAudioPlaybackVolume roomId=");
        AndroidRTCRoom androidRTCRoom2 = this.LIZLLL;
        String roomId2 = null;
        if (androidRTCRoom2 != null) {
            roomId2 = androidRTCRoom2.getRoomId();
        }
        sb.append(roomId2);
        sb.append(" interactId=");
        sb.append(str);
        sb.append(" volume=");
        sb.append(i);
        sb.append(" reason=");
        sb.append(str2);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        if (str != null && (androidRTCRoom = this.LIZLLL) != null && (roomId = androidRTCRoom.getRoomId()) != null && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
            interfaceC642480P1vLJIIJ.LIZLLL(roomId, StreamIndex.STREAM_INDEX_MAIN, str, i);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLJJLIIIJLLLLLLLZ(String waterMarkId, Client.RTCWaterMarkRegion region, long j) {
        RTCWaterMarkRegion.TranscoderImageRenderMode transcoderImageRenderMode;
        InterfaceC642630P2k interfaceC642630P2kLIZLLL;
        Intrinsics.checkNotNullParameter(waterMarkId, "waterMarkId");
        Intrinsics.checkNotNullParameter(region, "region");
        if (waterMarkId.length() == 0) {
            C0P9S.LIZLLL("AndroidClient", "addWaterMarkWithId waterMarkId param error, waterMarkId is null or empty");
            return -1;
        }
        RTCWaterMarkRegion rTCWaterMarkRegion = new RTCWaterMarkRegion();
        rTCWaterMarkRegion.LIZ = region.LIZ;
        rTCWaterMarkRegion.LIZIZ = region.LIZIZ;
        rTCWaterMarkRegion.LIZJ = region.LIZJ;
        rTCWaterMarkRegion.LIZLLL = region.LIZLLL;
        rTCWaterMarkRegion.LJ = region.LJ;
        rTCWaterMarkRegion.LJFF = region.LJFF;
        rTCWaterMarkRegion.LJII = region.LJII;
        int value = region.LJI.getValue();
        if (value != 0) {
            if (value != 1) {
                if (value == 2 || value != 3) {
                    transcoderImageRenderMode = RTCWaterMarkRegion.TranscoderImageRenderMode.RENDER_FIT;
                } else {
                    transcoderImageRenderMode = RTCWaterMarkRegion.TranscoderImageRenderMode.RENDER_ADAPTIVE;
                }
            } else {
                transcoderImageRenderMode = RTCWaterMarkRegion.TranscoderImageRenderMode.RENDER_HIDDEN;
            }
        } else {
            transcoderImageRenderMode = RTCWaterMarkRegion.TranscoderImageRenderMode.RENDER_UNKNOWN;
        }
        rTCWaterMarkRegion.LJI = transcoderImageRenderMode;
        C0P22 c0p22LJIJ = this.LIZ.LJIJ();
        if (c0p22LJIJ == null || (interfaceC642630P2kLIZLLL = c0p22LJIJ.LIZLLL()) == null) {
            return 0;
        }
        return interfaceC642630P2kLIZLLL.LIZ(waterMarkId, rTCWaterMarkRegion);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJLLL(ByteBuffer byteBuffer, long j, Object... extraDatas) {
        C0P1Y c0p1yLJIJJ;
        C0P1W c0p1wLJ;
        Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
        if (byteBuffer != null && (c0p1yLJIJJ = this.LIZ.LJIJJ()) != null && (c0p1wLJ = c0p1yLJIJJ.LJ(VideoPipelineType.VIDEO_RTC_PUBLISH_PIPELINE, "VideoPublishExternalInputNode")) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("extra_datas", Arrays.copyOf(extraDatas, extraDatas.length));
            c0p1wLJ.LIZJ(new C0P0K(true, VideoDataType.I420, new C0P0H(byteBuffer), 16, 16, 1000000 * j, linkedHashMap));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILL(int i, int i2, int i3, int i4) {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.LLILL(i, i2, i3, i4);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJLILLLLZIIL(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            interfaceC642500P1xLJIIL.setCellularEnhancement(new MediaTypeEnhancementConfig(z, z2, z3, z4, z5));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLFFI(String str, StreamIndex streamIndex, int i, int i2, int i3) {
        String roomId;
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null) {
            AndroidRTCRoom androidRTCRoom = this.LIZLLL;
            if (androidRTCRoom != null) {
                roomId = androidRTCRoom.getRoomId();
            } else {
                roomId = null;
            }
            c0p1yLJIJJ.LIZJ(String.valueOf(roomId), str, streamIndex, new RemoteVideoConfig(i, i2, i3));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJJIL(RTCRoomConfig rTCRoomConfig, C641780Ozd c641780Ozd, C644630PAc c644630PAc, C643370P5g c643370P5g, Client.RtcBusinessType rtcBusinessType, boolean z) {
        String str;
        String str2;
        C642510P1y c642510P1y = this.LJIIIIZZ;
        String str3 = null;
        if (c642510P1y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcRoomEventHandler");
            c642510P1y = null;
        }
        c642510P1y.LJ = c644630PAc;
        C642510P1y c642510P1y2 = this.LJIIIIZZ;
        if (c642510P1y2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcRoomEventHandler");
            c642510P1y2 = null;
        }
        c642510P1y2.LJFF = c643370P5g;
        InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
        if (interfaceC642500P1xLJIIL != null) {
            if (c641780Ozd != null) {
                str = c641780Ozd.LIZLLL;
            } else {
                str = null;
            }
            String strValueOf = String.valueOf(str);
            if (c641780Ozd != null) {
                str2 = c641780Ozd.LIZ;
            } else {
                str2 = null;
            }
            String strValueOf2 = String.valueOf(str2);
            if (c641780Ozd != null) {
                str3 = c641780Ozd.LJFF;
            }
            interfaceC642500P1xLJIIL.LJIIJ(strValueOf, strValueOf2, new UserInfo(str3, ""), z, rTCRoomConfig);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJJ(EGLContext eGLContext, int i, boolean z, float[] fArr, int i2, int i3, long j, Object... extraDatas) {
        C0P1W c0p1wLJ;
        Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
        C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
        if (c0p1yLJIJJ != null && (c0p1wLJ = c0p1yLJIJJ.LJ(VideoPipelineType.VIDEO_RTC_PUBLISH_PIPELINE, "VideoPublishExternalInputNode")) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("extra_datas", Arrays.copyOf(extraDatas, extraDatas.length));
            c0p1wLJ.LIZJ(new C0P0K(true, VideoDataType.Texture, new C629640Og3(null, eGLContext, i, z, fArr), i2, i3, j * 1000000, linkedHashMap));
        }
    }
}
