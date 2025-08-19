package com.bytedance.live.livelink.kmp.impl.base.rtc;

import X.C0P1E;
import X.C0P1F;
import X.C0P1K;
import X.C0P1M;
import X.C0P22;
import X.C0P27;
import X.C0P2D;
import X.C0P2L;
import X.C0P2M;
import X.C0P2N;
import X.C0P2Q;
import X.C0P2R;
import X.C0P30;
import X.C0P34;
import X.C0P3C;
import X.C0P3F;
import X.C0P47;
import X.C0P48;
import X.C0P4B;
import X.C0P4G;
import X.C0P9S;
import X.C641960Ozv;
import X.C642330P1g;
import X.C642420P1p;
import X.C642430P1q;
import X.C642440P1r;
import X.C642590P2g;
import X.C642620P2j;
import X.C642900P3l;
import X.C642910P3m;
import X.C642920P3n;
import X.C642930P3o;
import X.C642940P3p;
import X.C642950P3q;
import X.C642960P3r;
import X.InterfaceC642470P1u;
import X.InterfaceC642480P1v;
import X.InterfaceC642540P2b;
import X.InterfaceC642630P2k;
import X.InterfaceC642730P2u;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.live.livelink.kmp.api.base.config.Character;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.api.core.mixer.AudioProfile;
import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.api.core.mixer.RTCWaterMarkRegion;
import com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig;
import com.bytedance.live.livelink.kmp.api.core.mixer.VideoCodec;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.data.Position;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.live.MixedStreamAudioConfig;
import com.ss.bytertc.engine.live.MixedStreamAudioProfile;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamControlConfig;
import com.ss.bytertc.engine.live.MixedStreamLayoutRegionConfig;
import com.ss.bytertc.engine.live.MixedStreamLayoutRegionImageWaterMarkConfig;
import com.ss.bytertc.engine.live.MixedStreamLayoutRegionType;
import com.ss.bytertc.engine.live.MixedStreamMediaType;
import com.ss.bytertc.engine.live.MixedStreamPushMode;
import com.ss.bytertc.engine.live.MixedStreamRenderMode;
import com.ss.bytertc.engine.live.MixedStreamTaskErrorCode;
import com.ss.bytertc.engine.live.MixedStreamTaskEvent;
import com.ss.bytertc.engine.live.MixedStreamTaskInfo;
import com.ss.bytertc.engine.live.MixedStreamType;
import com.ss.bytertc.engine.live.MixedStreamVideoCodecType;
import com.ss.bytertc.engine.live.MixedStreamVideoConfig;
import com.ss.bytertc.engine.live.SourceCrop;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public final class AndroidStreamMixerManager extends CommonStreamMixManager {
    public final InterfaceC642470P1u LJIIIIZZ;
    public final HashMap<String, MixedStreamConfig> LJIIIZ;
    public final HashMap<String, Boolean> LJIIJ;
    public boolean LJIIJJI;
    public MixStreamType LJIIL;

    public final C0P1E LJIJJ() {
        return this.LJIIIIZZ.LJIJJLI();
    }

    public final void LJJIFFI() {
        this.LJ.clear();
        this.LIZIZ.clear();
        for (String str : this.LJII) {
            InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
            if (interfaceC642540P2bLJIILL != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.LJII.clear();
        this.LJI = null;
        LIZLLL().release();
        this.LIZJ = null;
    }

    public final void LJIL() {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        MixStreamType mixStreamTypeLJI;
        boolean zBooleanValue;
        Character characterLIZIZ;
        InterfaceC642480P1v interfaceC642480P1vLJIIJ;
        Boolean bool;
        C0P1M c0p1mLJIILJJIL = LJIILJJIL();
        if (c0p1mLJIILJJIL != null) {
            Object objLIZ = C0P1F.LIZ(c0p1mLJIILJJIL, c0p1mLJIILJJIL.LIZ, "enableSetupAudioPushStream");
            if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = c0p1mLJIILJJIL.LJJIII;
            }
            if (zBooleanValue) {
                C0P1M c0p1mLJIILJJIL2 = LJIILJJIL();
                if (c0p1mLJIILJJIL2 != null) {
                    characterLIZIZ = c0p1mLJIILJJIL2.LIZIZ();
                } else {
                    characterLIZIZ = null;
                }
                if (characterLIZIZ != Character.ANCHOR && (interfaceC642480P1vLJIIJ = this.LIZ.LJIIJ()) != null) {
                    interfaceC642480P1vLJIIJ.LIZJ(false);
                }
            }
        }
        C0P1M c0p1mLJIILJJIL3 = LJIILJJIL();
        if (c0p1mLJIILJJIL3 != null && (mixStreamTypeLJI = c0p1mLJIILJJIL3.LJI()) != null) {
            int i = C0P2D.LIZ[mixStreamTypeLJI.ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3) {
                    this.LJI = LJIILIIL(MixStreamType.RTC_CLIENT_MIX);
                }
            } else {
                this.LJI = LJIILIIL(MixStreamType.SERVER_MIX);
            }
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null && (strLIZ4 = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_ENGINE_EVENT, null, new ALambdaS899S0100000_15(this, 736))) != null) {
            this.LJII.add(strLIZ4);
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL2 != null && (strLIZ3 = interfaceC642540P2bLJIILL2.LIZ(EventCategory.RTC_MIXER_EVENT, null, new ALambdaS899S0100000_15(this, 737))) != null) {
            this.LJII.add(strLIZ3);
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL3 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL3 != null && (strLIZ2 = interfaceC642540P2bLJIILL3.LIZ(EventCategory.RTC_ROOM_EVENT_EX, null, new ALambdaS899S0100000_15(this, 738))) != null) {
            this.LJII.add(strLIZ2);
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL4 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL4 != null && (strLIZ = interfaceC642540P2bLJIILL4.LIZ(EventCategory.LINK_USER_MANAGER, null, new ALambdaS899S0100000_15(this, 739))) != null) {
            this.LJII.add(strLIZ);
        }
        C0P30 c0p30LIZLLL = this.LIZ.LIZLLL();
        if (c0p30LIZLLL != null) {
            c0p30LIZLLL.LIZ(InterceptModule.STREAM_MIX, C0P48.LIZIZ, new C0P4G() { // from class: X.0P1l
                /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
                
                    if (kotlin.jvm.internal.Intrinsics.areEqual(r7, r0) == false) goto L28;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x00a9, code lost:
                
                    if (kotlin.jvm.internal.Intrinsics.areEqual(r7, r0) != false) goto L38;
                 */
                /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
                @Override // X.C0P4G
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C0P27 LIZ(X.C642590P2g r12) {
                    /*
                        Method dump skipped, instructions count: 408
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C642380P1l.LIZ(X.0P2g):X.0P27");
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidStreamMixerManager(LiveLinkService liveLinkService) {
        super(liveLinkService);
        Intrinsics.checkNotNullParameter(liveLinkService, "liveLinkService");
        this.LJIIIIZZ = liveLinkService;
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new HashMap<>();
        this.LJIIL = MixStreamType.NONE;
    }

    @Override // com.bytedance.live.livelink.kmp.impl.base.rtc.CommonStreamMixManager, X.C0P22
    public final void LJIIIIZZ(MixStreamType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "AndroidStreamMixerManager switchMixStreamType", new ALambdaS540S0200000_15(type, this, 67));
        }
    }

    public final VideoEncoderConfig LJIJJLI(String str) {
        MixStreamType mixStreamType;
        C0P2N c0p2nLJIILL;
        C642440P1r c642440P1r;
        C0P2Q c0p2q;
        C642330P1g c642330P1g;
        TaskMixerConfig taskMixerConfig = this.LIZIZ.get(str);
        if (taskMixerConfig != null) {
            mixStreamType = taskMixerConfig.LIZ;
        } else {
            mixStreamType = null;
        }
        if (mixStreamType != MixStreamType.SERVER_MIX || (c0p2nLJIILL = LJIILL()) == null || (c642440P1r = c0p2nLJIILL.LIZLLL) == null || (c0p2q = c642440P1r.LIZ) == null || (c642330P1g = c0p2q.LIZJ) == null) {
            return null;
        }
        return new VideoEncoderConfig(c642330P1g.LJ, c642330P1g.LIZLLL, c642330P1g.LIZJ, c642330P1g.LIZ, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    @Override // com.bytedance.live.livelink.kmp.impl.base.rtc.CommonStreamMixManager, X.C0P22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r9 = "taskId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "stopMixStream taskId "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "AndroidStreamMixerManager"
            X.C0P9S.LIZJ(r0, r1)
            java.util.HashMap<java.lang.String, com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig> r0 = r10.LIZIZ
            java.lang.Object r0 = r0.get(r11)
            com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig r0 = (com.bytedance.live.livelink.kmp.api.core.mixer.TaskMixerConfig) r0
            if (r0 == 0) goto L6f
            X.0P2R r2 = r0.LJ
            java.lang.String r8 = r0.LIZLLL
            if (r8 != 0) goto L2c
        L2a:
            java.lang.String r8 = ""
        L2c:
            java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = r10.LJIIJ
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.put(r11, r0)
            if (r2 == 0) goto L38
            r2.LIZ(r11)
        L38:
            X.0P1u r0 = r10.LJIIIIZZ
            X.0P30 r7 = r0.LIZLLL()
            r6 = 1
            if (r7 == 0) goto L63
            X.0P2g r5 = new X.0P2g
            com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule r4 = com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule.STREAM_MIX
            X.0P4A r3 = X.C0P4A.LIZIZ
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            r1 = 0
            kotlin.Pair r0 = kotlin.TuplesKt.to(r9, r11)
            r2[r1] = r0
            java.lang.String r0 = "roomId"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r8)
            r2[r6] = r0
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r2)
            r5.<init>(r4, r3, r0)
            r7.LIZIZ(r5)
        L63:
            X.0P1u r0 = r10.LIZ
            X.0P1v r0 = r0.LJIIJ()
            if (r0 == 0) goto L6e
            r0.LIZJ(r6)
        L6e:
            return
        L6f:
            r2 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidStreamMixerManager.LIZ(java.lang.String):void");
    }

    @Override // com.bytedance.live.livelink.kmp.impl.base.rtc.CommonStreamMixManager
    public final void LJIILLIIL(C0P2L event) {
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap<String, Object> map = event.LIZJ;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.Any> }");
        Object obj = map.get("info");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.bytertc.engine.live.MixedStreamTaskInfo");
        MixedStreamTaskInfo mixedStreamTaskInfo = (MixedStreamTaskInfo) obj;
        MixedStreamType mixedStreamType = MixedStreamType.MIXED_STREAM_TYPE_BY_SERVER;
        if (map.containsKey("type")) {
            Object obj2 = map.get("type");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.bytertc.engine.live.MixedStreamType");
            mixedStreamType = (MixedStreamType) obj2;
        }
        String taskId = mixedStreamTaskInfo.getTaskId();
        Object obj3 = map.get("event");
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.bytertc.engine.live.MixedStreamTaskEvent");
        MixedStreamTaskEvent mixedStreamTaskEvent = (MixedStreamTaskEvent) obj3;
        Object obj4 = map.get("error");
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.bytertc.engine.live.MixedStreamTaskErrorCode");
        MixedStreamTaskErrorCode mixedStreamTaskErrorCode = (MixedStreamTaskErrorCode) obj4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mix event: ");
        sb.append(mixedStreamTaskEvent);
        sb.append(", taskId: ");
        sb.append(taskId);
        sb.append(", error: ");
        sb.append(mixedStreamTaskErrorCode);
        sb.append(", mixType: ");
        sb.append(mixedStreamType);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(taskId, "taskId");
        onStreamMixEvent(taskId, mixedStreamTaskEvent, strRelease, mixedStreamTaskErrorCode, mixedStreamType.value());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ab  */
    @Override // com.bytedance.live.livelink.kmp.impl.base.rtc.CommonStreamMixManager, X.C0P22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidStreamMixerManager.LIZIZ(java.lang.String):void");
    }

    @Override // com.bytedance.live.livelink.kmp.impl.base.rtc.CommonStreamMixManager, X.C0P22
    public final boolean LJFF(final boolean z, final boolean z2) {
        C0P34 c0p34;
        MixStreamType mixStreamType;
        Character characterLIZIZ;
        MixStreamType mixStreamType2;
        final HashMap<String, RTCWaterMarkRegion> mapLIZIZ;
        Character characterLIZIZ2;
        Character characterLIZIZ3;
        boolean z3;
        MixStreamType mixStreamTypeLJI;
        C0P34 c0p34LJIIL;
        String str;
        Object obj;
        C0P3F c0p3fLJIJI;
        boolean zBooleanValue;
        Boolean bool;
        C0P27 c0p27LIZIZ;
        HashMap<String, Object> map;
        InterfaceC642630P2k interfaceC642630P2kLIZLLL;
        C0P1M c0p1mLJIILJJIL = LJIILJJIL();
        if (c0p1mLJIILJJIL != null) {
            c0p1mLJIILJJIL.LIZLLL();
        }
        Iterator<Map.Entry<String, TaskMixerConfig>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            final String taskId = it.next().getValue().LIZJ;
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            TaskMixerConfig taskMixerConfig = this.LIZIZ.get(taskId);
            if (taskMixerConfig != null) {
                c0p34 = taskMixerConfig.LJIIIZ;
                mixStreamType = taskMixerConfig.LIZ;
            } else {
                c0p34 = null;
                mixStreamType = null;
            }
            C0P1M c0p1mLJIILJJIL2 = LJIILJJIL();
            if (c0p1mLJIILJJIL2 != null) {
                characterLIZIZ = c0p1mLJIILJJIL2.LIZIZ();
            } else {
                characterLIZIZ = null;
            }
            Character character = Character.ANCHOR;
            if (characterLIZIZ == character && mixStreamType != (mixStreamType2 = MixStreamType.NONE) && c0p34 != null) {
                if (Intrinsics.areEqual(this.LJIIJ.get(taskId), Boolean.FALSE)) {
                    C0P9S.LIZLLL("AndroidStreamMixerManager", "updateMixStream taskStateMap[taskId] == false, return");
                } else {
                    final List<C642430P1q> regions = LJ();
                    C0P22 c0p22LJIJ = this.LIZ.LJIJ();
                    if (c0p22LJIJ != null && (interfaceC642630P2kLIZLLL = c0p22LJIJ.LIZLLL()) != null) {
                        mapLIZIZ = interfaceC642630P2kLIZLLL.LIZIZ();
                    } else {
                        mapLIZIZ = null;
                    }
                    Intrinsics.checkNotNullParameter(regions, "regions");
                    final TaskMixerConfig taskMixerConfig2 = this.LIZIZ.get(taskId);
                    if (taskMixerConfig2 == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateMixStream taskId=");
                        sb.append(taskId);
                        sb.append(" taskMixerConfig not found, return");
                        C0P3C.LIZ(StringBuilderCache.release(sb));
                    } else {
                        C0P1K c0p1k = taskMixerConfig2.LJFF;
                        if (c0p1k == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("updateMixStream taskId=");
                            sb2.append(taskId);
                            sb2.append(" mixStreamConfig is null, return");
                            C0P3C.LIZ(StringBuilderCache.release(sb2));
                        } else {
                            C0P34 c0p342 = taskMixerConfig2.LJIIIZ;
                            MixStreamType mixStreamType3 = taskMixerConfig2.LIZ;
                            final C0P2R c0p2r = taskMixerConfig2.LJ;
                            C0P1M c0p1mLJIILJJIL3 = LJIILJJIL();
                            if (c0p1mLJIILJJIL3 != null) {
                                characterLIZIZ2 = c0p1mLJIILJJIL3.LIZIZ();
                            } else {
                                characterLIZIZ2 = null;
                            }
                            if (characterLIZIZ2 == character && mixStreamType3 != mixStreamType2 && c0p342 != null) {
                                if (c0p2r != null && !c0p2r.LIZLLL()) {
                                    C0P9S.LIZLLL("AndroidStreamMixerManager", "updateMixStream before startMixStream, return");
                                } else {
                                    int i = c0p1k.LIZ;
                                    int i2 = c0p1k.LIZIZ;
                                    VideoEncoderConfig videoEncoderConfigLJIJJLI = LJIJJLI(taskId);
                                    if (videoEncoderConfigLJIJJLI != null && videoEncoderConfigLJIJJLI.height > 0 && videoEncoderConfigLJIJJLI.width > 0) {
                                        i = videoEncoderConfigLJIJJLI.width;
                                        i2 = videoEncoderConfigLJIJJLI.height;
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("updateMixStream before onMixStream, ");
                                    sb3.append(C642420P1p.LIZ(regions));
                                    C0P9S.LIZJ("AndroidStreamMixerManager", StringBuilderCache.release(sb3));
                                    final String strLIZIZ = c0p342.LIZIZ(i, i2, regions);
                                    if (strLIZIZ.length() == 0) {
                                        C0P9S.LIZLLL("AndroidStreamMixerManager", "updateMixStream onMixStream return null, return");
                                    } else {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("updateMixStream after onMixStream , taskId=");
                                        sb4.append(taskId);
                                        sb4.append(" mixType is :");
                                        sb4.append(mixStreamType3);
                                        sb4.append(", updateMixStream mixStream result: sei=");
                                        sb4.append(strLIZIZ);
                                        sb4.append(", region:");
                                        sb4.append(C642420P1p.LIZ(regions));
                                        C0P9S.LIZJ("AndroidStreamMixerManager", StringBuilderCache.release(sb4));
                                        Pair[] pairArr = new Pair[3];
                                        pairArr[0] = TuplesKt.to("taskId", taskId);
                                        pairArr[1] = TuplesKt.to("regions", regions);
                                        TaskMixerConfig taskMixerConfig3 = this.LIZIZ.get(taskId);
                                        if (taskMixerConfig3 == null || (str = taskMixerConfig3.LIZLLL) == null) {
                                            str = "";
                                        }
                                        pairArr[2] = TuplesKt.to("roomId", str);
                                        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                                        C0P30 c0p30LIZLLL = this.LJIIIIZZ.LIZLLL();
                                        if (c0p30LIZLLL != null && (c0p27LIZIZ = c0p30LIZLLL.LIZIZ(new C642590P2g(InterceptModule.STREAM_MIX, C0P4B.LIZIZ, mapHashMapOf))) != null && (map = c0p27LIZIZ.LIZJ) != null) {
                                            obj = map.get("force_update");
                                        } else {
                                            obj = null;
                                        }
                                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                        if (obj != null) {
                                            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                                                zBooleanValue = bool.booleanValue();
                                            } else {
                                                zBooleanValue = false;
                                            }
                                            booleanRef.element = zBooleanValue;
                                        }
                                        if ((!((ArrayList) regions).isEmpty()) && (c0p3fLJIJI = this.LJIIIIZZ.LJIJI()) != null) {
                                            c0p3fLJIJI.LIZIZ(0L, "updateMixStream", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.base.rtc.AndroidStreamMixerManager$updateMixStream$3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                    boolean z4;
                                                    C0P2R c0p2r2 = c0p2r;
                                                    if (c0p2r2 != null) {
                                                        String str2 = taskId;
                                                        TaskMixerConfig taskMixerConfig4 = taskMixerConfig2;
                                                        List<C642430P1q> list = regions;
                                                        String str3 = strLIZIZ;
                                                        if (!z && !booleanRef.element) {
                                                            z4 = false;
                                                        } else {
                                                            z4 = true;
                                                        }
                                                        c0p2r2.LIZIZ(str2, taskMixerConfig4, list, str3, z4, z2, mapLIZIZ);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            });
                                        }
                                    }
                                }
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("updateMixStream return notAnchor(");
                                C0P1M c0p1mLJIILJJIL4 = LJIILJJIL();
                                if (c0p1mLJIILJJIL4 != null) {
                                    characterLIZIZ3 = c0p1mLJIILJJIL4.LIZIZ();
                                } else {
                                    characterLIZIZ3 = null;
                                }
                                if (characterLIZIZ3 != character) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                sb5.append(z3);
                                sb5.append(") mixType=");
                                C0P1M c0p1mLJIILJJIL5 = LJIILJJIL();
                                if (c0p1mLJIILJJIL5 != null) {
                                    mixStreamTypeLJI = c0p1mLJIILJJIL5.LJI();
                                } else {
                                    mixStreamTypeLJI = null;
                                }
                                sb5.append(mixStreamTypeLJI);
                                sb5.append(" mixerCallBackNotNull(");
                                C0P1M c0p1mLJIILJJIL6 = LJIILJJIL();
                                if (c0p1mLJIILJJIL6 != null) {
                                    c0p34LJIIL = c0p1mLJIILJJIL6.LJIIL();
                                } else {
                                    c0p34LJIIL = null;
                                }
                                sb5.append(c0p34LJIIL);
                                sb5.append(')');
                                C0P9S.LIZLLL("AndroidStreamMixerManager", StringBuilderCache.release(sb5));
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final MixedStreamConfig LJIJI(String taskId, boolean z) {
        String strLIZLLL;
        MixStreamType mixStreamTypeLJI;
        Character characterLIZIZ;
        String str;
        String str2;
        MixedStreamVideoCodecType mixedStreamVideoCodecType;
        MixedStreamAudioProfile mixedStreamAudioProfile;
        boolean z2;
        int i;
        Boolean bool;
        C0P1M c0p1mLJIILJJIL;
        MixedStreamPushMode mixedStreamPushModeLJIILIIL;
        C0P2M c0p2m;
        C0P2M c0p2m2;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        TaskMixerConfig taskMixerConfig = this.LIZIZ.get(taskId);
        MixedStreamPushMode mixedStreamPushModeLJIILIIL2 = null;
        if (taskMixerConfig == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createMixedStreamConfig fail, taskMixerConfig is null,taskId=");
            sb.append(taskId);
            C0P3C.LIZ(StringBuilderCache.release(sb));
            return null;
        }
        TaskMixerConfig.TaskType taskType = taskMixerConfig.LIZIZ;
        TaskMixerConfig.TaskType taskType2 = TaskMixerConfig.TaskType.MAIN;
        if (taskType == taskType2) {
            C0P1K c0p1k = taskMixerConfig.LJFF;
            if (c0p1k != null) {
                strLIZLLL = c0p1k.LIZLLL();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createMixedStreamConfig fail, streamUrl is null,taskId=");
            sb2.append(taskId);
            sb2.append(" taskType=");
            sb2.append(taskMixerConfig.LIZIZ);
            C0P3C.LIZ(StringBuilderCache.release(sb2));
            return null;
        }
        strLIZLLL = taskMixerConfig.LJI;
        if (strLIZLLL != null) {
            C0P1K c0p1k2 = taskMixerConfig.LJFF;
            if (c0p1k2 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("createMixedStreamConfig fail, mixStreamConfig is null,taskId=");
                sb3.append(taskId);
                C0P3C.LIZ(StringBuilderCache.release(sb3));
                return null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("createMixedStreamConfig: mixType= ");
            sb4.append(taskMixerConfig.LIZ);
            sb4.append(",taskType= ");
            sb4.append(taskMixerConfig.LIZIZ);
            sb4.append(",streamUrl=");
            sb4.append(strLIZLLL);
            C0P9S.LIZJ("AndroidStreamMixerManager", StringBuilderCache.release(sb4));
            C0P1M c0p1mLJIILJJIL2 = LJIILJJIL();
            if (c0p1mLJIILJJIL2 != null) {
                mixStreamTypeLJI = c0p1mLJIILJJIL2.LJI();
            } else {
                mixStreamTypeLJI = null;
            }
            if (mixStreamTypeLJI != MixStreamType.NONE) {
                C0P1M c0p1mLJIILJJIL3 = LJIILJJIL();
                if (c0p1mLJIILJJIL3 != null) {
                    characterLIZIZ = c0p1mLJIILJJIL3.LIZIZ();
                } else {
                    characterLIZIZ = null;
                }
                if (characterLIZIZ == Character.ANCHOR && !TextUtils.isEmpty(strLIZLLL)) {
                    MixedStreamConfig mixedStreamConfigDefaultMixedStreamConfig = MixedStreamConfig.defaultMixedStreamConfig();
                    C0P2N c0p2nLJIILL = LJIILL();
                    if (c0p2nLJIILL != null && (c0p2m2 = c0p2nLJIILL.LIZJ) != null) {
                        str = c0p2m2.LIZIZ;
                    } else {
                        str = null;
                    }
                    mixedStreamConfigDefaultMixedStreamConfig.roomID = str;
                    C0P2N c0p2nLJIILL2 = LJIILL();
                    if (c0p2nLJIILL2 != null && (c0p2m = c0p2nLJIILL2.LIZJ) != null) {
                        str2 = c0p2m.LJ;
                    } else {
                        str2 = null;
                    }
                    mixedStreamConfigDefaultMixedStreamConfig.userID = str2;
                    MixedStreamVideoConfig mixedStreamVideoConfig = new MixedStreamVideoConfig();
                    mixedStreamVideoConfig.bitrate = c0p1k2.LIZJ;
                    mixedStreamVideoConfig.fps = c0p1k2.LIZLLL;
                    mixedStreamVideoConfig.height = c0p1k2.LIZIZ;
                    mixedStreamVideoConfig.width = c0p1k2.LIZ;
                    C0P1M c0p1mLJIILJJIL4 = LJIILJJIL();
                    if (c0p1mLJIILJJIL4 != null) {
                        Object objLIZ = C0P1F.LIZ(c0p1mLJIILJJIL4, c0p1mLJIILJJIL4.LIZ, "enableSetPushStreamMode");
                        if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null && bool.booleanValue() && (c0p1mLJIILJJIL = LJIILJJIL()) != null && c0p1mLJIILJJIL.LJIILIIL() != null) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("enableSetPushStreamMode setPushStreamMode: ");
                            C0P1M c0p1mLJIILJJIL5 = LJIILJJIL();
                            if (c0p1mLJIILJJIL5 != null) {
                                mixedStreamPushModeLJIILIIL = c0p1mLJIILJJIL5.LJIILIIL();
                            } else {
                                mixedStreamPushModeLJIILIIL = null;
                            }
                            sb5.append(mixedStreamPushModeLJIILIIL);
                            C0P9S.LIZJ("AndroidStreamMixerManager", StringBuilderCache.release(sb5));
                            MixedStreamControlConfig mixedStreamControlConfig = mixedStreamConfigDefaultMixedStreamConfig.controlConfig;
                            C0P1M c0p1mLJIILJJIL6 = LJIILJJIL();
                            if (c0p1mLJIILJJIL6 != null) {
                                mixedStreamPushModeLJIILIIL2 = c0p1mLJIILJJIL6.LJIILIIL();
                            }
                            mixedStreamControlConfig.pushStreamMode = mixedStreamPushModeLJIILIIL2;
                        }
                    }
                    if (c0p1k2.LJFF == VideoCodec.BYTEVC1) {
                        mixedStreamVideoCodecType = MixedStreamVideoCodecType.MIXED_STREAM_VIDEO_CODEC_TYPE_BYTEVC1;
                    } else {
                        mixedStreamVideoCodecType = MixedStreamVideoCodecType.MIXED_STREAM_VIDEO_CODEC_TYPE_H264;
                    }
                    mixedStreamVideoConfig.videoCodec = mixedStreamVideoCodecType;
                    mixedStreamVideoConfig.gop = (int) c0p1k2.LJ;
                    mixedStreamVideoConfig.enableBframe = c0p1k2.LJII;
                    mixedStreamConfigDefaultMixedStreamConfig.videoConfig = mixedStreamVideoConfig;
                    MixedStreamAudioConfig mixedStreamAudioConfig = new MixedStreamAudioConfig();
                    mixedStreamAudioConfig.channels = c0p1k2.LJIIJ;
                    mixedStreamAudioConfig.sampleRate = c0p1k2.LIZ();
                    if (c0p1k2.LJIIL == AudioProfile.HE) {
                        mixedStreamAudioProfile = MixedStreamAudioProfile.MIXED_STREAM_AUDIO_PROFILE_HEV1;
                    } else {
                        mixedStreamAudioProfile = MixedStreamAudioProfile.MIXED_STREAM_AUDIO_PROFILE_LC;
                    }
                    mixedStreamAudioConfig.audioProfile = mixedStreamAudioProfile;
                    mixedStreamAudioConfig.bitrate = c0p1k2.LJIIJJI;
                    mixedStreamConfigDefaultMixedStreamConfig.audioConfig = mixedStreamAudioConfig;
                    if (taskMixerConfig.LIZIZ == taskType2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    InterceptModule interceptModule = InterceptModule.STREAM_MIX;
                    C0P47 c0p47 = C0P47.LIZIZ;
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("mixedConfig", mixedStreamConfigDefaultMixedStreamConfig);
                    String str3 = mixedStreamConfigDefaultMixedStreamConfig.roomID;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    pairArr[1] = TuplesKt.to("roomId", str3);
                    pairArr[2] = TuplesKt.to("isMainTask", Boolean.valueOf(z2));
                    pairArr[3] = TuplesKt.to("taskID", taskId);
                    String str5 = taskMixerConfig.LJIIIIZZ;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    pairArr[4] = TuplesKt.to("extraBaseRoomId", str4);
                    C642590P2g c642590P2g = new C642590P2g(interceptModule, c0p47, MapsKt__MapsKt.hashMapOf(pairArr));
                    C0P30 c0p30LIZLLL = this.LJIIIIZZ.LIZLLL();
                    if (c0p30LIZLLL != null) {
                        c0p30LIZLLL.LIZIZ(c642590P2g);
                    }
                    VideoEncoderConfig videoEncoderConfigLJIJJLI = LJIJJLI(taskId);
                    if (videoEncoderConfigLJIJJLI != null) {
                        int i2 = videoEncoderConfigLJIJJLI.width;
                        if (i2 > 0 && (i = videoEncoderConfigLJIJJLI.height) > 0) {
                            MixedStreamVideoConfig mixedStreamVideoConfig2 = mixedStreamConfigDefaultMixedStreamConfig.videoConfig;
                            mixedStreamVideoConfig2.width = i2;
                            mixedStreamVideoConfig2.height = i;
                        }
                        int i3 = videoEncoderConfigLJIJJLI.maxBitrate;
                        if (i3 > 0) {
                            mixedStreamConfigDefaultMixedStreamConfig.videoConfig.bitrate = i3;
                        }
                        int i4 = videoEncoderConfigLJIJJLI.frameRate;
                        if (i4 > 0) {
                            mixedStreamConfigDefaultMixedStreamConfig.videoConfig.fps = i4;
                        }
                    }
                    if (z) {
                        c0p1k2.LJIILL = System.currentTimeMillis();
                    }
                    String str6 = String.format("#%06x", Arrays.copyOf(new Object[]{Integer.valueOf(c0p1k2.LJIIIIZZ)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    mixedStreamConfigDefaultMixedStreamConfig.backgroundColor = str6;
                    return mixedStreamConfigDefaultMixedStreamConfig;
                }
            }
            return null;
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("createMixedStreamConfig fail, streamUrl is null,taskId=");
        sb22.append(taskId);
        sb22.append(" taskType=");
        sb22.append(taskMixerConfig.LIZIZ);
        C0P3C.LIZ(StringBuilderCache.release(sb22));
        return null;
    }

    public final void LJIJ(List<C642430P1q> regions, String taskId, MixedStreamConfig mixedStreamConfig) {
        String str;
        C0P1K c0p1k;
        float f;
        MixedStreamMediaType mixedStreamMediaType;
        Intrinsics.checkNotNullParameter(regions, "regions");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(mixedStreamConfig, "mixedStreamConfig");
        TaskMixerConfig taskMixerConfig = this.LIZIZ.get(taskId);
        if (taskMixerConfig != null) {
            str = taskMixerConfig.LIZLLL;
        } else {
            str = null;
        }
        int size = regions.size();
        MixedStreamLayoutRegionConfig[] mixedStreamLayoutRegionConfigArr = new MixedStreamLayoutRegionConfig[size];
        for (int i = 0; i < size; i++) {
            C642430P1q c642430P1q = regions.get(i);
            if (TextUtils.isEmpty(c642430P1q.LIZIZ) && TextUtils.isEmpty(c642430P1q.LJJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("convertRegionsToLiveTranscoding interactId=");
                sb.append(c642430P1q.LIZIZ);
                sb.append(" wtnStreamId=");
                sb.append(c642430P1q.LJJ);
                C0P9S.LIZLLL("AndroidStreamMixerManager", StringBuilderCache.release(sb));
            } else {
                TaskMixerConfig taskMixerConfig2 = this.LIZIZ.get(taskId);
                if (taskMixerConfig2 != null) {
                    c0p1k = taskMixerConfig2.LJFF;
                } else {
                    c0p1k = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("convertRegionsToLiveTranscoding region.x=");
                sb2.append(c642430P1q.LIZLLL);
                sb2.append(" region.y=");
                sb2.append(c642430P1q.LJ);
                sb2.append(" region.width=");
                sb2.append(c642430P1q.LJFF);
                sb2.append(" region.height=");
                sb2.append(c642430P1q.LJI);
                C0P9S.LIZJ("AndroidStreamMixerManager", StringBuilderCache.release(sb2));
                String str2 = c642430P1q.LIZIZ;
                double d = c642430P1q.LIZLLL;
                double d2 = c642430P1q.LJ;
                double d3 = c642430P1q.LJFF;
                double d4 = c642430P1q.LJI;
                int i2 = c642430P1q.LJIILIIL;
                if (c642430P1q.LJIIL) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                double d5 = f;
                String str3 = c642430P1q.LJIJJ;
                C642620P2j c642620P2j = c642430P1q.LJIJJLI;
                String str4 = c642430P1q.LJJ;
                if (str4 == null) {
                    str4 = "";
                }
                MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfigLJJ = LJJ(taskId, str, c0p1k, str2, d, d2, d3, d4, i2, d5, str3, c642620P2j, str4, c642430P1q.LJJI, c642430P1q.LJJIFFI, c642430P1q.LJJII, c642430P1q.LJII);
                if (c642430P1q.LJIIJJI) {
                    mixedStreamMediaType = MixedStreamMediaType.MIXED_STREAM_MEDIA_TYPE_VIDEO_ONLY;
                } else {
                    mixedStreamMediaType = MixedStreamMediaType.MIXED_STREAM_MEDIA_TYPE_AUDIO_AND_VIDEO;
                }
                mixedStreamLayoutRegionConfigLJJ.mediaType = mixedStreamMediaType;
                mixedStreamLayoutRegionConfigLJJ.cornerRadius = c642430P1q.LJIJI;
                int i3 = c642430P1q.LJIIZILJ;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            mixedStreamLayoutRegionConfigLJJ.renderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_HIDDEN;
                        } else {
                            mixedStreamLayoutRegionConfigLJJ.renderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_ADAPTIVE;
                        }
                    } else {
                        mixedStreamLayoutRegionConfigLJJ.renderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_FIT;
                    }
                } else {
                    mixedStreamLayoutRegionConfigLJJ.renderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_HIDDEN;
                }
                mixedStreamLayoutRegionConfigLJJ.spatialPosition = new Position(c642430P1q.LJIILJJIL, c642430P1q.LJIILL, c642430P1q.LJIILLIIL);
                mixedStreamLayoutRegionConfigLJJ.applySpatialAudio = c642430P1q.LJIJ;
                mixedStreamLayoutRegionConfigLJJ.streamType = c642430P1q.LJIL;
                mixedStreamLayoutRegionConfigArr[i] = mixedStreamLayoutRegionConfigLJJ;
            }
        }
        mixedStreamConfig.regions = mixedStreamLayoutRegionConfigArr;
    }

    public final void LJJI(String str, MixedStreamTaskEvent mixedStreamTaskEvent, int i, int i2) {
        InterfaceC642540P2b interfaceC642540P2bLJIILL;
        HashMap map = new HashMap();
        map.put("taskId", str);
        map.put("errorCode", Integer.valueOf(i));
        map.put("mixType", Integer.valueOf(i2));
        if (mixedStreamTaskEvent == MixedStreamTaskEvent.START_SUCCESS && (interfaceC642540P2bLJIILL = this.LJIIIIZZ.LJIILL()) != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C642960P3r.LIZIZ, map));
        }
        if (mixedStreamTaskEvent == MixedStreamTaskEvent.START_FAILED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch to server mix failed, postprocess error code: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switch to server mix failed, error_msg");
            sb2.append(strRelease);
            C0P9S.LIZLLL("AndroidStreamMixerManager", StringBuilderCache.release(sb2));
            map.put("errorCode", 8304);
            InterfaceC642730P2u interfaceC642730P2uLJIILLIIL = this.LIZ.LJIILLIIL();
            if (interfaceC642730P2uLJIILLIIL != null) {
                interfaceC642730P2uLJIILLIIL.LJFF(8304, strRelease);
            }
            InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LJIIIIZZ.LJIILL();
            if (interfaceC642540P2bLJIILL2 != null) {
                interfaceC642540P2bLJIILL2.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C642960P3r.LIZIZ, map));
            }
            MixStreamType mixStreamType = this.LJIIL;
            if (mixStreamType != MixStreamType.NONE) {
                LJIIIIZZ(mixStreamType);
            }
        }
        this.LJIIJJI = false;
    }

    public final void LJIIZILJ(String taskId, boolean z, Map<String, RTCWaterMarkRegion> map, MixedStreamConfig mixedStreamConfig) {
        String str;
        C0P1K c0p1k;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(mixedStreamConfig, "mixedStreamConfig");
        if (map != null && map.size() != 0) {
            TaskMixerConfig taskMixerConfig = this.LIZIZ.get(taskId);
            if (taskMixerConfig != null) {
                str = taskMixerConfig.LIZLLL;
            } else {
                str = null;
            }
            MixedStreamLayoutRegionConfig[] oldRegions = mixedStreamConfig.regions;
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNullExpressionValue(oldRegions, "oldRegions");
            for (MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig : oldRegions) {
                arrayList.add(mixedStreamLayoutRegionConfig);
            }
            for (Map.Entry<String, RTCWaterMarkRegion> entry : map.entrySet()) {
                MixedStreamRenderMode mixedStreamRenderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_HIDDEN;
                int i = C641960Ozv.LIZIZ[entry.getValue().LJI.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            mixedStreamRenderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_ADAPTIVE;
                        }
                    } else {
                        mixedStreamRenderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_FIT;
                    }
                }
                TaskMixerConfig taskMixerConfig2 = this.LIZIZ.get(taskId);
                if (taskMixerConfig2 != null) {
                    c0p1k = taskMixerConfig2.LJFF;
                } else {
                    c0p1k = null;
                }
                str = str;
                MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfigLJJ = LJJ(taskId, str, c0p1k, entry.getKey(), entry.getValue().LIZ, entry.getValue().LIZIZ, entry.getValue().LIZJ, entry.getValue().LIZLLL, entry.getValue().LJ, entry.getValue().LJFF, "", null, "", false, false, VideoSuperResolutionMode.OFF, 100);
                mixedStreamLayoutRegionConfigLJJ.mediaType = MixedStreamMediaType.MIXED_STREAM_MEDIA_TYPE_VIDEO_ONLY;
                mixedStreamLayoutRegionConfigLJJ.renderMode = mixedStreamRenderMode;
                mixedStreamLayoutRegionConfigLJJ.regionContentType = MixedStreamLayoutRegionType.MIXED_STREAM_LAYOUT_REGION_TYPE_IMAGE;
                if (z) {
                    Object obj = entry.getValue().LJII;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Bitmap");
                    int width = ((Bitmap) obj).getWidth();
                    Object obj2 = entry.getValue().LJII;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.graphics.Bitmap");
                    mixedStreamLayoutRegionConfigLJJ.imageWaterMarkConfig = new MixedStreamLayoutRegionImageWaterMarkConfig(width, ((Bitmap) obj2).getHeight());
                    Object obj3 = entry.getValue().LJII;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type android.graphics.Bitmap");
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((Bitmap) obj3).getByteCount());
                    Object obj4 = entry.getValue().LJII;
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type android.graphics.Bitmap");
                    ((Bitmap) obj4).copyPixelsToBuffer(byteBufferAllocate);
                    mixedStreamLayoutRegionConfigLJJ.imageWaterMark = byteBufferAllocate.array();
                }
                arrayList.add(mixedStreamLayoutRegionConfigLJJ);
            }
            mixedStreamConfig.regions = (MixedStreamLayoutRegionConfig[]) arrayList.toArray(new MixedStreamLayoutRegionConfig[0]);
        }
    }

    public final void onStreamMixEvent(String taskId, MixedStreamTaskEvent eventType, String message, MixedStreamTaskErrorCode errorCode, int i) {
        InterfaceC642540P2b interfaceC642540P2bLJIILL;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        HashMap map = new HashMap();
        map.put("taskId", taskId);
        map.put("errorCode", Integer.valueOf(errorCode.value()));
        map.put("mixType", Integer.valueOf(i));
        map.put("isMain", Boolean.valueOf(Intrinsics.areEqual(taskId, this.LJFF)));
        if (!Intrinsics.areEqual(taskId, this.LJFF)) {
            if (eventType.value() == MixedStreamTaskEvent.STOP_FAILED.value() || eventType.value() == MixedStreamTaskEvent.START_FAILED.value() || eventType.value() == MixedStreamTaskEvent.UPDATE_FAILED.value()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("taskId: ");
                sb.append(taskId);
                sb.append(", extra stream mix failed: ");
                sb.append(errorCode);
                sb.append(", mixType: ");
                sb.append(i);
                sb.append(" msg : ");
                sb.append(message);
                C0P9S.LIZLLL("AndroidStreamMixerManager", StringBuilderCache.release(sb));
                InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LJIIIIZZ.LJIILL();
                if (interfaceC642540P2bLJIILL2 != null) {
                    interfaceC642540P2bLJIILL2.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C642900P3l.LIZIZ, map));
                }
            }
            if (eventType == MixedStreamTaskEvent.START_SUCCESS) {
                C0P9S.LIZJ("AndroidStreamMixerManager", "extra stream mix success");
                InterfaceC642540P2b interfaceC642540P2bLJIILL3 = this.LJIIIIZZ.LJIILL();
                if (interfaceC642540P2bLJIILL3 != null) {
                    interfaceC642540P2bLJIILL3.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C642910P3m.LIZIZ, map));
                    return;
                }
                return;
            }
            return;
        }
        if (errorCode == MixedStreamTaskErrorCode.MIX_IMAGE_FAIL) {
            InterfaceC642540P2b interfaceC642540P2bLJIILL4 = this.LJIIIIZZ.LJIILL();
            if (interfaceC642540P2bLJIILL4 != null) {
                interfaceC642540P2bLJIILL4.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C642940P3p.LIZIZ, map));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("taskId: ");
            sb2.append(taskId);
            sb2.append(", image mix failed: ");
            sb2.append(errorCode);
            sb2.append(", mixType: ");
            sb2.append(i);
            String strRelease = StringBuilderCache.release(sb2);
            InterfaceC642730P2u interfaceC642730P2uLJIILLIIL = this.LIZ.LJIILLIIL();
            if (interfaceC642730P2uLJIILLIIL != null) {
                interfaceC642730P2uLJIILLIIL.LJFF(8305, strRelease);
            }
            C0P9S.LIZLLL("AndroidStreamMixerManager", strRelease);
        }
        if (errorCode == MixedStreamTaskErrorCode.STREAM_SYNC_WORSE && (interfaceC642540P2bLJIILL = this.LJIIIIZZ.LJIILL()) != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C642950P3q.LIZIZ, map));
        }
        if (eventType == MixedStreamTaskEvent.START_SUCCESS) {
            if (this.LJIIJJI) {
                LJJI(taskId, eventType, errorCode.value(), i);
            }
            InterfaceC642540P2b interfaceC642540P2bLJIILL5 = this.LJIIIIZZ.LJIILL();
            if (interfaceC642540P2bLJIILL5 != null) {
                interfaceC642540P2bLJIILL5.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C642930P3o.LIZIZ, map));
            }
        }
        if (eventType == MixedStreamTaskEvent.START_FAILED) {
            if (this.LJIIJJI) {
                LJJI(taskId, eventType, errorCode.value(), i);
                return;
            }
            map.put("errorCode", 8300);
            InterfaceC642540P2b interfaceC642540P2bLJIILL6 = this.LJIIIIZZ.LJIILL();
            if (interfaceC642540P2bLJIILL6 == null) {
                return;
            }
            interfaceC642540P2bLJIILL6.LIZJ(new C0P2L(EventCategory.RTC_MIXER_EVENT, C642920P3n.LIZIZ, map));
        }
    }

    public final MixedStreamLayoutRegionConfig LJJ(String str, String str2, C0P1K c0p1k, String str3, double d, double d2, double d3, double d4, int i, double d5, String str4, C642620P2j c642620P2j, String str5, boolean z, boolean z2, VideoSuperResolutionMode videoSuperResolutionMode, int i2) {
        int i3;
        String str6;
        C0P2M c0p2m;
        int i4;
        int i5;
        int i6 = 0;
        if (c0p1k != null) {
            i3 = c0p1k.LIZ;
            i6 = c0p1k.LIZIZ;
        } else {
            i3 = 0;
        }
        VideoEncoderConfig videoEncoderConfigLJIJJLI = LJIJJLI(str);
        if (videoEncoderConfigLJIJJLI != null && (i4 = videoEncoderConfigLJIJJLI.width) > 0 && (i5 = videoEncoderConfigLJIJJLI.height) > 0) {
            i6 = i5;
            i3 = i4;
        }
        MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig = new MixedStreamLayoutRegionConfig();
        mixedStreamLayoutRegionConfig.userID = str3;
        double d6 = i3;
        mixedStreamLayoutRegionConfig.locationX = (int) (d * d6);
        double d7 = i6;
        mixedStreamLayoutRegionConfig.locationY = (int) (d2 * d7);
        mixedStreamLayoutRegionConfig.width = (int) (d3 * d6);
        mixedStreamLayoutRegionConfig.height = (int) (d4 * d7);
        mixedStreamLayoutRegionConfig.zOrder = i;
        mixedStreamLayoutRegionConfig.alpha = d5;
        mixedStreamLayoutRegionConfig.ignoreRtcSei = z2;
        mixedStreamLayoutRegionConfig.videoEnhancement = z;
        mixedStreamLayoutRegionConfig.superResolutionMode = videoSuperResolutionMode.value();
        mixedStreamLayoutRegionConfig.volume = i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMixedStreamRegionUser: locationX ");
        sb.append(mixedStreamLayoutRegionConfig.locationX);
        sb.append(" ,locationY: ");
        sb.append(mixedStreamLayoutRegionConfig.locationY);
        sb.append(" , width: ");
        sb.append(d3);
        sb.append(" ,height: ");
        sb.append(d4);
        C0P9S.LIZ("AndroidStreamMixerManager", StringBuilderCache.release(sb));
        if (str3 != null) {
            C0P2N c0p2nLJIILL = LJIILL();
            if (c0p2nLJIILL != null && (c0p2m = c0p2nLJIILL.LIZJ) != null) {
                str6 = c0p2m.LJ;
            } else {
                str6 = null;
            }
            if (Intrinsics.areEqual(str3, str6)) {
                mixedStreamLayoutRegionConfig.isLocalUser = true;
            }
        }
        if (c642620P2j != null) {
            SourceCrop sourceCrop = new SourceCrop();
            sourceCrop.locationX = c642620P2j.LIZ;
            sourceCrop.locationY = c642620P2j.LIZIZ;
            sourceCrop.heightProportion = c642620P2j.LIZLLL;
            sourceCrop.widthProportion = c642620P2j.LIZJ;
            mixedStreamLayoutRegionConfig.sourceCrop = sourceCrop;
        }
        if (TextUtils.isEmpty(str5)) {
            if (!TextUtils.isEmpty(str4)) {
                mixedStreamLayoutRegionConfig.roomID = str4;
            } else if (!TextUtils.isEmpty(str2)) {
                mixedStreamLayoutRegionConfig.roomID = str2;
                return mixedStreamLayoutRegionConfig;
            }
            return mixedStreamLayoutRegionConfig;
        }
        mixedStreamLayoutRegionConfig.wtnStreamID = str5;
        return mixedStreamLayoutRegionConfig;
    }
}
