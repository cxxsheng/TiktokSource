package com.bytedance.live.livelink.kmp.impl.extend.chorus;

import X.C0P20;
import X.C0P22;
import X.C0P28;
import X.C0P2M;
import X.C0P2N;
import X.C0P2P;
import X.C0P2S;
import X.C0P38;
import X.C0P3G;
import X.C0P3T;
import X.C0P3V;
import X.C0P3X;
import X.C0P45;
import X.C0P46;
import X.C0P47;
import X.C0P4C;
import X.C0P4I;
import X.C0P4O;
import X.C0P4P;
import X.C0P4R;
import X.C0P9S;
import X.C642400P1n;
import X.C642460P1t;
import X.C642490P1w;
import X.C642570P2e;
import X.C642820P3d;
import X.C642840P3f;
import X.C642850P3g;
import X.C642860P3h;
import X.C642870P3i;
import X.C642880P3j;
import X.C643010P3w;
import X.C643020P3x;
import X.C643030P3y;
import X.InterfaceC642410P1o;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread;
import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import com.bytedance.live.livelink.kmp.impl.extend.InterceptorCallExtendKt;
import com.bytedance.live.livelink.kmp.impl.extend.subroom.RtcBusinessType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.live.ChorusCacheSyncMode;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RoomProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS128S0110000_15;
import kotlin.jvm.internal.ALambdaS144S1200000_15;
import kotlin.jvm.internal.ALambdaS15S0120000_15;
import kotlin.jvm.internal.ALambdaS21S1210000_15;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class ChorusManager implements C0P2P, C0P4R, C0P2S {
    public final ExtendContext LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public C0P2N LJ;
    public Integer LJFF;
    public Integer LJI;
    public Integer LJII;
    public Integer LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public final ChorusVideoSinkManager LJIIJJI;
    public final ChorusInterceptorManager LJIIL;
    public final C642460P1t LJIILIIL;
    public final ClientMixChorusManager LJIILJJIL;
    public C0P3G LJIILL;
    public String LJIILLIIL;
    public int LJIIZILJ;
    public C0P20 LJIJ;
    public C0P3T LJIJI;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    @Override // X.C0P2S
    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.C0P2S
    public final String LJ() {
        return this.LJIIJ;
    }

    @Override // X.C0P2S
    public final boolean LJI() {
        return this.LIZJ;
    }

    @Override // X.C0P2S
    public final String LJII() {
        return this.LJIILLIIL;
    }

    @Override // X.C0P2S
    public final C0P3T LJIIIIZZ() {
        return this.LJIJI;
    }

    @Override // X.C0P2S
    public final int LJIIIZ() {
        return this.LJIIZILJ;
    }

    @Override // X.C0P2S
    public final String LJIIJJI() {
        return this.LIZLLL;
    }

    @Override // X.C0P2S
    public final C0P3G getRole() {
        return this.LJIILL;
    }

    @Override // X.C0P3E
    public final void LLIILZL() {
        this.LJIILIIL.LLIILZL();
    }

    @Override // X.C0P2P
    public final void LJZL() {
        C0P9S.LIZ("ChorusManager", "startRealTimeChorus");
        this.LIZJ = true;
    }

    public final int LJIIZILJ() {
        C642490P1w.LJIIIZ(this, "stopChorus", "");
        C0P9S.LIZ("ChorusManager", "multi_chorus_livelink stopChorus");
        if (C642490P1w.LJFF(this) == null) {
            return -1;
        }
        C642490P1w.LJIILIIL(this, "ChorusManager stopChorus", new ALambdaS846S0100000_15(this, 547));
        return 0;
    }

    @Override // X.C0P2P
    public final int LJJZ() {
        C0P9S.LIZ("ChorusManager", "multi_chorus_livelink stopChorusCacheSync");
        C642490P1w.LJIIIZ(this, "stopChorusCacheSync", "");
        final InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF(this);
        if (interfaceC642410P1oLJFF == null) {
            return -1;
        }
        C642490P1w.LJIILIIL(this, "ChorusManager stopChorusCacheSync", new Function0<Unit>() { // from class: com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager$stopChorusCacheSync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZIZ = false;
                interfaceC642410P1oLJFF.LJJZ();
                ChorusVideoSinkManager chorusVideoSinkManager = this.this$0.LJIIJJI;
                List<String> list = chorusVideoSinkManager.LIZJ;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (C642490P1w.LJIIIIZZ(chorusVideoSinkManager, (String) next)) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    chorusVideoSinkManager.LIZ((String) it2.next());
                }
                ((ArrayList) chorusVideoSinkManager.LIZJ).clear();
                if (chorusVideoSinkManager.LIZLLL.size() > 10) {
                    Iterator it3 = ((LinkedHashMap) chorusVideoSinkManager.LIZLLL).entrySet().iterator();
                    while (it3.hasNext()) {
                        C642490P1w.LJIIL(chorusVideoSinkManager, (CustomWorkThread) ((Map.Entry) it3.next()).getValue());
                    }
                    ((LinkedHashMap) chorusVideoSinkManager.LIZLLL).clear();
                }
                return Unit.INSTANCE;
            }
        });
        return 0;
    }

    public final void LJIILJJIL() {
        ChorusInterceptorManager chorusInterceptorManager = this.LJIIL;
        chorusInterceptorManager.getClass();
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(chorusInterceptorManager, InterceptModule.SEI_MANAGER, new C0P3X("process_recv_rtc_sei_msg_before_to_biz"), new ALambdaS899S0100000_15(chorusInterceptorManager, 769)), chorusInterceptorManager.LIZJ);
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(chorusInterceptorManager, InterceptModule.STREAM_MIX, C0P47.LIZIZ, new ALambdaS899S0100000_15(chorusInterceptorManager, 770)), chorusInterceptorManager.LIZJ);
        DisposableKt.bind(C642570P2e.LIZ(chorusInterceptorManager, EventCategory.RTC_ROOM_EVENT, null, new ChorusInterceptorManager$init$3(chorusInterceptorManager)), chorusInterceptorManager.LIZJ);
        DisposableKt.bind(C642570P2e.LIZ(chorusInterceptorManager, EventCategory.RTC_ROOM_EVENT_EX, null, new ChorusInterceptorManager$init$4(chorusInterceptorManager)), chorusInterceptorManager.LIZJ);
        C642460P1t c642460P1t = this.LJIILIIL;
        c642460P1t.getClass();
        EventCategory eventCategory = EventCategory.RTC_MIXER_EVENT;
        DisposableKt.bind(C642570P2e.LIZ(c642460P1t, eventCategory, C643020P3x.LIZIZ, new ServerMixChorusSpatialAudioManager$init$1(c642460P1t)), c642460P1t.LIZJ);
        DisposableKt.bind(C642570P2e.LIZ(c642460P1t, eventCategory, C0P4P.LIZIZ, new ServerMixChorusSpatialAudioManager$init$2(c642460P1t)), c642460P1t.LIZJ);
        InterceptModule interceptModule = InterceptModule.SERVER_STREAM_MIX;
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(c642460P1t, interceptModule, C0P45.LIZIZ, new ALambdaS899S0100000_15(c642460P1t, 775)), c642460P1t.LIZJ);
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(c642460P1t, interceptModule, C0P46.LIZIZ, new ALambdaS899S0100000_15(c642460P1t, 776)), c642460P1t.LIZJ);
        ClientMixChorusManager clientMixChorusManager = this.LJIILJJIL;
        clientMixChorusManager.getClass();
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(clientMixChorusManager, InterceptModule.CLIENT_STREAM_MIX, C0P4I.LIZIZ, new ALambdaS899S0100000_15(clientMixChorusManager, 774)), clientMixChorusManager.LJ);
        DisposableKt.bind(C642570P2e.LIZ(clientMixChorusManager, eventCategory, C0P3V.LIZIZ, new ClientMixChorusManager$init$2(clientMixChorusManager)), clientMixChorusManager.LJ);
        DisposableKt.bind(C642570P2e.LIZ(clientMixChorusManager, eventCategory, C643010P3w.LIZIZ, new ClientMixChorusManager$init$3(clientMixChorusManager)), clientMixChorusManager.LJ);
        DisposableKt.bind(C642570P2e.LIZ(clientMixChorusManager, eventCategory, C643030P3y.LIZIZ, new ClientMixChorusManager$init$4(clientMixChorusManager)), clientMixChorusManager.LJ);
        DisposableKt.bind(C642570P2e.LIZ(clientMixChorusManager, eventCategory, C0P4O.LIZIZ, new ClientMixChorusManager$init$5(clientMixChorusManager)), clientMixChorusManager.LJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    @Override // X.C0P2P
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILLIZIL() {
        /*
            r4 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isRealTimeChorusScene: "
            r1.append(r0)
            boolean r0 = r4.LIZJ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "stopRealTimeChorus"
            X.C642490P1w.LJIIIZ(r4, r0, r1)
            boolean r0 = r4.LIZJ
            if (r0 != 0) goto L1c
            return
        L1c:
            X.0P3G r1 = r4.LJIILL
            X.0P3g r0 = X.C642850P3g.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = 1
            if (r0 != 0) goto L3d
            X.0P3G r0 = r4.LJIILL
            boolean r0 = X.C0P38.LIZ(r0)
            if (r0 != 0) goto L3d
            X.0P1M r0 = X.C642490P1w.LIZIZ(r4)
            if (r0 == 0) goto L95
            com.bytedance.live.livelink.kmp.api.base.config.Character r1 = r0.LIZIZ()
        L39:
            com.bytedance.live.livelink.kmp.api.base.config.Character r0 = com.bytedance.live.livelink.kmp.api.base.config.Character.ANCHOR
            if (r1 != r0) goto L63
        L3d:
            java.lang.String r1 = "ChorusManager"
            java.lang.String r0 = "leaveChorusRoom"
            X.C0P9S.LIZ(r1, r0)
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 546(0x222, float:7.65E-43)
            r1.<init>(r4, r0)
            java.lang.String r0 = "ChorusManager leaveChorusRoom"
            X.C642490P1w.LJIILIIL(r4, r0, r1)
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 548(0x224, float:7.68E-43)
            r1.<init>(r4, r0)
            java.lang.String r0 = "ChorusManager unPublishChorusRoomAudioStream"
            X.C642490P1w.LJIILIIL(r4, r0, r1)
            java.lang.String r1 = r4.LJIIJ
            com.ss.bytertc.engine.type.MediaStreamType r0 = com.ss.bytertc.engine.type.MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO
            r4.LJIILIIL(r1, r3, r0)
        L63:
            X.0P3i r1 = X.C642870P3i.LIZIZ
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4.LJIILL = r1
            r2 = 0
            r4.LLILLL(r2)
            kotlin.jvm.internal.ALambdaS128S0110000_15 r1 = new kotlin.jvm.internal.ALambdaS128S0110000_15
            r0 = 14
            r1.<init>(r4, r2, r0)
            java.lang.String r0 = "ChorusManager updateSDKConfigParams"
            X.C642490P1w.LJIILIIL(r4, r0, r1)
            r4.LIZ(r2)
            r4.LJIJJ(r2)
            java.lang.String r1 = r4.LJIIJ
            com.ss.bytertc.engine.data.AudioAlignmentMode r0 = com.ss.bytertc.engine.data.AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF
            r4.LJLLLL(r1, r0)
            X.0P22 r0 = X.C642490P1w.LJII(r4)
            if (r0 == 0) goto L92
            r0.LJFF(r3, r3)
        L92:
            r4.LIZJ = r2
            return
        L95:
            r1 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager.LLILLIZIL():void");
    }

    public final void LJIILL(String effectType) {
        Intrinsics.checkNotNullParameter(effectType, "effectType");
        ChorusInterceptorManager chorusInterceptorManager = this.LJIIL;
        chorusInterceptorManager.getClass();
        chorusInterceptorManager.LIZLLL = effectType;
    }

    @Override // X.C0P3E
    public final void LLFII(List<String> singerList) {
        Intrinsics.checkNotNullParameter(singerList, "singerList");
        this.LJIILIIL.LLFII(singerList);
    }

    @Override // X.C0P2P
    public final void LLILLL(boolean z) {
        C642490P1w.LJIILIIL(this, "ChorusManager updateChorusAudioScene", new ALambdaS128S0110000_15(this, z, 13));
    }

    @Override // X.C0P2S
    public final boolean LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        ChorusVideoSinkManager chorusVideoSinkManager = this.LJIIJJI;
        chorusVideoSinkManager.getClass();
        return ((ArrayList) chorusVideoSinkManager.LIZJ).contains(uid);
    }

    public ChorusManager(ExtendContext extendContext) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        this.LIZ = extendContext;
        this.LIZLLL = "";
        this.LJIIJJI = new ChorusVideoSinkManager(extendContext, this);
        this.LJIIL = new ChorusInterceptorManager(extendContext, this);
        this.LJIILIIL = new C642460P1t(extendContext, this);
        this.LJIILJJIL = new ClientMixChorusManager(extendContext, this);
        this.LJIILL = C642870P3i.LIZIZ;
        this.LJIILLIIL = C642490P1w.LJ(this);
        this.LJIIZILJ = LivePhotoEditExperiments.DEFAULT;
        this.LJIJI = C642820P3d.LIZIZ;
    }

    @Override // X.C0P2P
    public final int LJZ(ChorusCacheSyncMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_chorus_livelink startChorusCacheSync ChorusCacheSyncMode: ");
        sb.append(mode);
        C0P9S.LIZ("ChorusManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ChorusCacheSyncMode: ");
        sb2.append(mode);
        C642490P1w.LJIIIZ(this, "startChorusCacheSync", StringBuilderCache.release(sb2));
        if (C642490P1w.LJFF(this) == null) {
            return -1;
        }
        C642490P1w.LJIILIIL(this, "ChorusManager startChorusCacheSync", new ALambdaS540S0200000_15(mode, this, 76));
        return 0;
    }

    @Override // X.C0P2P
    public final void LLIIL(boolean z) {
        int i;
        Object obj;
        if (!C0P38.LIZ(this.LJIILL)) {
            return;
        }
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rtc.chorus_ref_time_mode", i);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.l.liv92.km.im.ext4.chorus.ChorusManager", "sevicsin3ref3timod1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        JSONObject jSONObject2 = new JSONObject();
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = jSONObject2;
        }
        C642490P1w.LJIILIIL(this, "ChorusManager setRuntimeParameters", new ALambdaS540S0200000_15(this, (JSONObject) obj2, 75));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.ss.bytertc.engine.data.StreamIndex] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, com.ss.bytertc.engine.data.StreamIndex] */
    @Override // X.C0P2P
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r13) {
        /*
            r12 = this;
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            com.ss.bytertc.engine.data.StreamIndex r0 = com.ss.bytertc.engine.data.StreamIndex.STREAM_INDEX_MAIN
            r2.element = r0
            r5 = -1
            if (r13 == 0) goto Lc2
            X.0P3G r0 = r12.LJIILL
            X.0P3g r1 = X.C642850P3g.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L20
            X.0P3G r3 = r12.LJIILL
            X.0P3j r0 = X.C642880P3j.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Lc2
        L20:
            r0 = 3
            java.lang.Integer[] r4 = new java.lang.Integer[r0]
            r3 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r4[r3] = r0
            r3 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r4[r3] = r0
            r3 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r4[r3] = r0
            java.lang.Integer r0 = r12.LJIIIIZZ
            boolean r0 = kotlin.collections.ArraysKt.contains(r4, r0)
            if (r0 == 0) goto Lc0
            java.lang.Integer r0 = r12.LJIIIIZZ
            if (r0 == 0) goto Lc0
            int r9 = r0.intValue()
        L48:
            java.lang.Integer r0 = r12.LJFF
            if (r0 == 0) goto Lbd
            int r0 = r0.intValue()
            r11 = 10
            if (r0 != r11) goto Lbd
            java.lang.Integer r0 = r12.LJI
            if (r0 == 0) goto L5c
            int r11 = r0.intValue()
        L5c:
            java.lang.Integer r0 = r12.LJI
            if (r0 == 0) goto Lb9
            int r0 = r0.intValue()
            if (r0 <= 0) goto Lb9
            java.lang.Integer r0 = r12.LJI
            if (r0 == 0) goto Lb9
            int r7 = r0.intValue()
        L6e:
            java.lang.Integer r0 = r12.LJII
            if (r0 == 0) goto Lb7
            int r0 = r0.intValue()
            if (r0 <= 0) goto Lb7
            java.lang.Integer r0 = r12.LJII
            if (r0 == 0) goto Lb7
            int r6 = r0.intValue()
        L80:
            X.0P3G r0 = r12.LJIILL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L8c
            com.ss.bytertc.engine.data.StreamIndex r0 = com.ss.bytertc.engine.data.StreamIndex.STREAM_INDEX_3RD
            r2.element = r0
        L8c:
            r8 = 0
            r4 = 1
        L8e:
            com.ss.bytertc.engine.data.AudioEncodeConfig r3 = new com.ss.bytertc.engine.data.AudioEncodeConfig
            r10 = -1
            r5 = r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateChorusVoiceCodecConfig, AudioEncodeConfig: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ChorusManager"
            X.C0P9S.LIZ(r0, r1)
            kotlin.jvm.internal.ALambdaS289S0300000_15 r1 = new kotlin.jvm.internal.ALambdaS289S0300000_15
            r0 = 27
            r1.<init>(r12, r2, r3, r0)
            java.lang.String r0 = "ChorusManager updateChorusVoiceCodecConfig"
            X.C642490P1w.LJIILIIL(r12, r0, r1)
            return
        Lb7:
            r6 = 1
            goto L80
        Lb9:
            r7 = 64000(0xfa00, float:8.9683E-41)
            goto L6e
        Lbd:
            r11 = 20
            goto L5c
        Lc0:
            r9 = 1
            goto L48
        Lc2:
            r4 = -1
            r6 = -1
            r7 = -1
            r8 = -1
            r9 = -1
            r11 = -1
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusManager.LIZ(boolean):void");
    }

    public final void LJIJJ(boolean z) {
        Pair pair;
        Object obj;
        C0P3G c0p3g = this.LJIILL;
        int i = 0;
        if (Intrinsics.areEqual(c0p3g, C642850P3g.LIZIZ)) {
            pair = TuplesKt.to(2, 1);
        } else if (Intrinsics.areEqual(c0p3g, C642880P3j.LIZIZ)) {
            pair = TuplesKt.to(2, 2);
        } else if (Intrinsics.areEqual(c0p3g, C642860P3h.LIZIZ)) {
            pair = TuplesKt.to(0, 2);
        } else if (Intrinsics.areEqual(c0p3g, C642840P3f.LIZIZ)) {
            pair = TuplesKt.to(0, 3);
        } else if (Intrinsics.areEqual(c0p3g, C642870P3i.LIZIZ)) {
            pair = TuplesKt.to(0, 0);
        } else {
            pair = TuplesKt.to(0, 0);
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (!z) {
            iIntValue2 = 0;
        } else {
            i = iIntValue;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rtc.chorus_ref_time_mode", i);
            jSONObject.put("rtc.set_realtime_chorus_role", iIntValue2);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.l.liv92.km.im.ext4.chorus.ChorusManager", "urol1andtimod1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        JSONObject jSONObject2 = new JSONObject();
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = jSONObject2;
        }
        C642490P1w.LJIILIIL(this, "ChorusManager updateRoleAndTimeMode", new ALambdaS540S0200000_15(this, (JSONObject) obj2, 77));
    }

    @Override // X.C0P3E
    public final void LJFF(C0P4C layout, int i) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.LJIILIIL.LJFF(layout, i);
    }

    @Override // X.C0P2P
    public final void LJLIIL(byte[] data, StreamSycnInfoConfig config) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(config, "config");
        C642490P1w.LJIILIIL(this, "ChorusManager sendStreamSyncInfo", new ALambdaS289S0300000_15(this, data, config, 25));
    }

    public final int LJIILLIIL(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBase : ");
        sb.append(z);
        sb.append(", onlySendPts: ");
        sb.append(z2);
        C642490P1w.LJIIIZ(this, "startChorus", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("multi_chorus_livelink startChorus isBase : ");
        sb2.append(z);
        sb2.append(", onlySendPts: ");
        sb2.append(z2);
        C0P9S.LIZ("ChorusManager", StringBuilderCache.release(sb2));
        if (C642490P1w.LJFF(this) == null) {
            return -1;
        }
        C642490P1w.LJIILIIL(this, "ChorusManager startChorus", new ALambdaS15S0120000_15(this, z2, z, 1));
        return 0;
    }

    public final int LJIJI(C0P3T role, String mainChorusRtcUid) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mainChorusRtcUid, "mainChorusRtcUid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_chorus_livelink stopChorusCacheSync  updateMixedChorusRole role： ");
        sb.append(role);
        sb.append(", main chorus id: ");
        sb.append(mainChorusRtcUid);
        C0P9S.LIZ("ChorusManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("role: ");
        sb2.append(role);
        sb2.append(", main chorus id: ");
        sb2.append(mainChorusRtcUid);
        C642490P1w.LJIIIZ(this, "updateMixedChorusRole", StringBuilderCache.release(sb2));
        if (C642490P1w.LJFF(this) == null) {
            return -1;
        }
        C642490P1w.LJIILIIL(this, "ChorusManager updateMixedChorusRole", new ALambdaS144S1200000_15(this, role, mainChorusRtcUid, 8));
        return 0;
    }

    @Override // X.C0P2S
    public final void LJLLLL(String str, AudioAlignmentMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (str != null && str.length() != 0) {
            if (true ^ StringsKt__StringsKt.isBlank(C642490P1w.LJ(this))) {
                C642490P1w.LJIILIIL(this, "ChorusManager setAudioAlignmentProperty", new ALambdaS289S0300000_15(this, new RemoteStreamKey(C642490P1w.LJ(this), str, StreamIndex.STREAM_INDEX_MAIN), mode, 26));
            }
            if (mode == AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF) {
                str = null;
            }
            this.LJIIIZ = str;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioAlignment, main room ref or uid is null, uid: ");
        sb.append(str);
        C0P9S.LIZ("ChorusManager", StringBuilderCache.release(sb));
    }

    @Override // X.C0P2P
    public final void LJIIL(String uid, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaderUID=");
        sb.append(this.LJIIJ);
        sb.append(", uid=");
        sb.append(uid);
        C642490P1w.LJIIIZ(this, "setLeaderSingerUid", StringBuilderCache.release(sb));
        if (this.LJIIJ != null && (!StringsKt__StringsKt.isBlank(r0)) && uid.length() == 0 && C0P38.LIZ(this.LJIILL)) {
            LJIIJ(C642840P3f.LIZIZ, z);
        }
        this.LJIIJ = uid;
        if (uid.length() == 0 && (str = this.LJIIIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
            LJLLLL(this.LJIIIZ, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF);
        } else if (!Intrinsics.areEqual(this.LJIIJ, this.LJIIIZ) && Intrinsics.areEqual(this.LJIILL, C642840P3f.LIZIZ)) {
            LJLLLL(this.LJIIJ, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING);
        }
        C0P22 c0p22LJII = C642490P1w.LJII(this);
        if (c0p22LJII != null) {
            c0p22LJII.LJFF(true, true);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setLeaderSingerUid leaderUID=");
        sb2.append(this.LJIIJ);
        sb2.append(", uid=");
        sb2.append(uid);
        C0P9S.LIZ("ChorusManager", StringBuilderCache.release(sb2));
    }

    @Override // X.C0P2P
    public final void LLIFFJFJJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("info: ");
        sb.append(str);
        sb.append(", config: ");
        sb.append(str2);
        C642490P1w.LJIIIZ(this, "setRealTimeChorusInfo", StringBuilderCache.release(sb));
        this.LJ = C642400P1n.LIZ(str);
        if (str2 != null && str2.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                this.LJFF = Integer.valueOf(jSONObject.optInt("enc_packet_size"));
                this.LJI = Integer.valueOf(jSONObject.optInt("enc_bitrate"));
                this.LJII = Integer.valueOf(jSONObject.optInt("enc_channel"));
                this.LJIIIIZZ = Integer.valueOf(jSONObject.optInt("use_inband_fec", 1));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.l.liv92.km.im.ext4.chorus.ChorusManager", "serea1ticho2i", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setRealTimeChorusInfo: ");
        sb2.append(str);
        sb2.append(", config: ");
        sb2.append(str2);
        C0P9S.LIZ("ChorusManager", StringBuilderCache.release(sb2));
    }

    @Override // X.C0P2P
    public final void LJIIJ(C0P3G role, boolean z) {
        String str;
        String str2;
        C0P2M c0p2m;
        C0P2M c0p2m2;
        Intrinsics.checkNotNullParameter(role, "role");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isRealtimeChorusScene ");
        sb.append(this.LIZJ);
        sb.append(", from ");
        sb.append(this.LJIILL);
        sb.append(" to ");
        sb.append(role);
        sb.append('$');
        C0P9S.LIZ("ChorusManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isRealtimeChorusScene ");
        sb2.append(this.LIZJ);
        sb2.append(", from ");
        sb2.append(this.LJIILL);
        sb2.append(" to ");
        sb2.append(role);
        sb2.append('$');
        C642490P1w.LJIIIZ(this, "setRealTimeChorusRole", StringBuilderCache.release(sb2));
        synchronized (this.LJIILL) {
            if (this.LIZJ && !Intrinsics.areEqual(this.LJIILL, role)) {
                this.LJIILL = role;
                C0P2N c0p2n = this.LJ;
                if (c0p2n == null || (c0p2m2 = c0p2n.LIZJ) == null || (str = c0p2m2.LIZIZ) == null) {
                    str = "";
                }
                if (c0p2n == null || (c0p2m = c0p2n.LIZJ) == null || (str2 = c0p2m.LIZLLL) == null) {
                    str2 = "";
                }
                C0P28 c0p28 = new C0P28(str, str2, RoomProfile.CHORUS, false, false, true, false, true, RtcBusinessType.REAL_TIME_CHORUS);
                if (Intrinsics.areEqual(role, C642850P3g.LIZIZ)) {
                    if (this.LJIJ == null) {
                        C642490P1w.LIZ(c0p28, this, new ALambdaS899S0100000_15(this, 771));
                    }
                    C642490P1w.LJIILIIL(this, "ChorusManager publishChorusRoomAudioStream", new ALambdaS540S0200000_15(this, new AudioContentTypeConfig(true, false, false), 74));
                    LJLLLL(this.LJIIJ, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF);
                } else if (!Intrinsics.areEqual(role, C642880P3j.LIZIZ) && !Intrinsics.areEqual(role, C642860P3h.LIZIZ)) {
                    if (Intrinsics.areEqual(role, C642840P3f.LIZIZ)) {
                        if (z) {
                            if (this.LJIJ != null) {
                                String str3 = this.LJIIJ;
                                MediaStreamType mediaStreamType = MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO;
                                if (str3 != null) {
                                    C642490P1w.LJIILIIL(this, "ChorusManager updateSubRoomSubscribeByAnchor", new ALambdaS21S1210000_15(this, false, str3, mediaStreamType, 2));
                                }
                            } else {
                                C642490P1w.LIZ(C0P28.LIZ(c0p28, 351), this, new ALambdaS899S0100000_15(this, 773));
                            }
                        } else {
                            C0P9S.LIZ("ChorusManager", "leaveChorusRoom");
                            C642490P1w.LJIILIIL(this, "ChorusManager leaveChorusRoom", new ALambdaS846S0100000_15(this, 546));
                        }
                        C642490P1w.LJIILIIL(this, "ChorusManager unPublishChorusRoomAudioStream", new ALambdaS846S0100000_15(this, 548));
                        LJLLLL(this.LJIIJ, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING);
                        LJIILIIL(this.LJIIJ, true, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                    }
                } else {
                    String str4 = this.LJIIJ;
                    MediaStreamType mediaStreamType2 = MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO;
                    LJIILIIL(str4, false, mediaStreamType2);
                    if (z) {
                        String str5 = this.LJIIJ;
                        if (str5 != null) {
                            C642490P1w.LJIILIIL(this, "ChorusManager updateSubRoomSubscribeByAnchor", new ALambdaS21S1210000_15(this, true, str5, mediaStreamType2, 2));
                        }
                    } else {
                        C642490P1w.LIZ(C0P28.LIZ(c0p28, 383), this, new ALambdaS899S0100000_15(this, 772));
                    }
                    C642490P1w.LJIILIIL(this, "ChorusManager unPublishChorusRoomAudioStream", new ALambdaS846S0100000_15(this, 548));
                    LJLLLL(this.LJIIJ, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF);
                }
                LLILLL(true);
                C642490P1w.LJIILIIL(this, "ChorusManager updateSDKConfigParams", new ALambdaS128S0110000_15(this, true, 14));
                LIZ(true);
                LJIJJ(true);
            }
        }
    }

    @Override // X.C0P2S
    public final void LJIILIIL(String str, boolean z, MediaStreamType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null) {
            return;
        }
        C642490P1w.LJIILIIL(this, "ChorusManager updateMainRoomSubscribeState", new ALambdaS21S1210000_15(this, z, str, type, 1));
    }

    public final void LJIJ(int i, String taskId, String syncRoomID, String syncUserId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(syncRoomID, "syncRoomID");
        Intrinsics.checkNotNullParameter(syncUserId, "syncUserId");
        this.LJIILLIIL = syncRoomID;
        this.LJIIZILJ = i;
    }
}
