package com.ss.android.ugc.aweme.player.plugin.event;

import X.C1216600heh;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class LunaAudioEventLoggerService extends AudioEventLoggerService {
    public PageContext i;
    public String j;
    public boolean k;
    public IAudioLoggerEventService.AudioEventLoggerListener l;

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJJIJIIJI(IAudioLoggerEventService.AudioEventLoggerListener audioEventLoggerListener) {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    public final String LJJLIL(String str) {
        return str == null ? "pause" : str;
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService, X.InterfaceC2199061AvF
    public final void onRenderStart() {
        LJJLIIIJLJLI();
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    public final void LJJLIIIJJI() {
        LJJLL();
        super.LJJLIIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    public final void LJJLIIIJLJLI() {
        LJJLL();
        super.LJJLIIIJLJLI();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025 A[RETURN] */
    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJLIIIJ() {
        /*
            r2 = this;
            java.lang.Class<X.1Ao9> r0 = X.InterfaceC2194661Ao9.class
            X.1AwX r0 = r2.getService(r0)
            X.1Apu r0 = (X.InterfaceC2195751Apu) r0
            if (r0 == 0) goto L50
            X.18RH r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L50
            java.lang.String r1 = r0.LIZ
            if (r1 == 0) goto L50
            java.lang.String r0 = "STOP_FROM_DATA_SOURCE_CHANGED"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L50
        L1e:
            int r0 = r1.hashCode()
            switch(r0) {
                case -1115260842: goto L45;
                case -921573019: goto L5e;
                case -266459705: goto L31;
                case 329713257: goto L3a;
                case 739143378: goto L26;
                case 1217196875: goto L55;
                default: goto L25;
            }
        L25:
            return r1
        L26:
            java.lang.String r0 = "STOP_FROM_EXTERNAL_PAGE_EXIT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L25
            java.lang.String r1 = "external_exit"
            return r1
        L31:
            java.lang.String r0 = "previous_skip"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L42
            return r1
        L3a:
            java.lang.String r0 = "previous_slide"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L25
        L42:
            java.lang.String r1 = "previous"
            return r1
        L45:
            java.lang.String r0 = "STOP_FROM_PAGE_EXIT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L25
            java.lang.String r1 = "exit"
            return r1
        L50:
            java.lang.String r1 = super.LJJLIIIJ()
            goto L1e
        L55:
            java.lang.String r0 = "next_skip"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L67
            return r1
        L5e:
            java.lang.String r0 = "next_slide"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L67
            return r1
        L67:
            java.lang.String r1 = "next"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.plugin.event.LunaAudioEventLoggerService.LJJLIIIJ():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLL() {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.plugin.event.LunaAudioEventLoggerService.LJJLL():void");
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    public final void LJJLIIIJL(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        LJJLL();
        super.LJJLIIIJL(status);
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    public final String LJJLIIJ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return LJJLIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    public final void LJJJZ(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        MiniLunaLoggerUtil.LIZJ(eventMap, this.i);
        LJJZ(new ALambdaS835S0100000_4(eventMap, (Map<String, String>) 620));
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    public final void LJJL(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        MiniLunaLoggerUtil.LIZJ(eventMap, this.i);
        IAudioLoggerEventService.AudioEventLoggerListener audioEventLoggerListener = this.l;
        if (audioEventLoggerListener != null) {
            audioEventLoggerListener.onAudioOverFinish(eventMap);
        }
        LJJZ(new ALambdaS835S0100000_4(eventMap, (Map<String, String>) 621));
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    public final void LJJLI(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        MiniLunaLoggerUtil.LIZJ(eventMap, this.i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("track_show", eventMap, "com.ss.android.ugc.aweme.player.plugin.event.LunaAudioEventLoggerService", "com.ss.android.ugc.aweme.player.plugin.event.LunaAudioEventLoggerService", "audioPlayFinish", "(Ljava/util/Map;)V", "0");
        IAudioLoggerEventService.AudioEventLoggerListener audioEventLoggerListener = this.l;
        if (audioEventLoggerListener != null) {
            audioEventLoggerListener.onAudioPlayFinish(eventMap);
        }
        LJJZ(new ALambdaS835S0100000_4(eventMap, (Map<String, String>) 622));
    }

    public final void LJJZ(Function0<Unit> function0) {
        C2194521Anv c2194521Anv;
        C2194581Ao1 c2194581Ao1 = this.d;
        String str = null;
        if ((c2194581Ao1 instanceof MDLunaDataSource) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null) {
            str = c2194521Anv.LIZLLL;
        }
        if (Intrinsics.areEqual(str, NetMediaType.UGC_VIDEO.getServerValue()) || Intrinsics.areEqual(str, NetMediaType.MV.getServerValue())) {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService, X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        int i = C1216600heh.LIZ[currentState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                super.onPlaybackStateChanged(currentState);
                return;
            } else {
                super.onPlaybackStateChanged(currentState);
                this.j = null;
                return;
            }
        }
        LJJLIIIIJ();
        LJJLIIIJILLIZJL().LIZIZ().LIZ.LIZ = SystemClock.uptimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    public final void LJJJLL(EventMapBuilder eventMapBuilder) {
        long duration;
        float fCoerceAtMost;
        C2194581Ao1 current;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null && (current = interfaceC2194751AoI.getCurrent()) != null) {
            duration = current.getDuration();
        } else {
            duration = 0;
        }
        long j = LJJLIIIJILLIZJL().LIZIZ().LIZLLL;
        if (duration == 0) {
            fCoerceAtMost = 0.0f;
        } else {
            fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(j / duration, 1.0f);
        }
        eventMapBuilder.appendParam("audio_finish_status", LJJLIIIJ());
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fCoerceAtMost)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        eventMapBuilder.appendParam("duration_pct", str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c A[RETURN] */
    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJLIIIJLLLLLLLZ(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "status"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -677145915: goto L2e;
                case 1810752208: goto L23;
                case 2121976803: goto L18;
                case 2132962493: goto Ld;
                default: goto Lc;
            }
        Lc:
            return r2
        Ld:
            java.lang.String r0 = "open_other_app"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "audio_focus_loss"
            return r2
        L18:
            java.lang.String r0 = "backward"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "background"
            return r2
        L23:
            java.lang.String r0 = "page_to_mini_luna"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "exit"
            return r2
        L2e:
            java.lang.String r0 = "forward"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "foreground"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.plugin.event.LunaAudioEventLoggerService.LJJLIIIJLLLLLLLZ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService, X.InterfaceC2199991Awk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean play(X.C18RH r4) {
        /*
            r3 = this;
            java.lang.String r0 = r3.j
            if (r0 != 0) goto L2b
            java.lang.String r1 = "other"
            if (r4 == 0) goto L90
            java.lang.String r2 = r4.LIZ
            if (r2 == 0) goto L90
            int r0 = r2.hashCode()
            switch(r0) {
                case -1016658216: goto L84;
                case -1016586728: goto L78;
                case -217551456: goto L6c;
                case 489419614: goto L63;
                case 489491102: goto L5a;
                case 537623502: goto L51;
                case 537694990: goto L48;
                case 934952896: goto L3f;
                case 1986101398: goto L36;
                case 1986172886: goto L2d;
                default: goto L13;
            }
        L13:
            r3.j = r2
            com.ss.android.ugc.aweme.player.plugin.event.AudioEventContext r2 = r3.LJJLIIIJILLIZJL()
            java.lang.String r0 = r3.j
            if (r0 == 0) goto L1e
            r1 = r0
        L1e:
            java.lang.String r0 = "play_action_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r2.LIZ(r0)
        L2b:
            r0 = 0
            return r0
        L2d:
            java.lang.String r0 = "FROM_SLIDE_PREV"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L81
            goto L13
        L36:
            java.lang.String r0 = "FROM_SLIDE_NEXT"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L8d
            goto L13
        L3f:
            java.lang.String r0 = "FROM_FINISH_TO_NEXT"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L75
            goto L13
        L48:
            java.lang.String r0 = "operation_from_notification_skip_to_prev"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L81
            goto L13
        L51:
            java.lang.String r0 = "operation_from_notification_skip_to_next"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L8d
            goto L13
        L5a:
            java.lang.String r0 = "FROM_SKIP_PREV"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L81
            goto L13
        L63:
            java.lang.String r0 = "FROM_SKIP_NEXT"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L8d
            goto L13
        L6c:
            java.lang.String r0 = "FROM_AUTO_SINGLE_LOOP"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L75
            goto L13
        L75:
            java.lang.String r2 = "auto_play"
            goto L13
        L78:
            java.lang.String r0 = "operation_from_media_session_skip_to_prev"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L81
            goto L13
        L81:
            java.lang.String r2 = "previous"
            goto L13
        L84:
            java.lang.String r0 = "operation_from_media_session_skip_to_next"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L8d
            goto L13
        L8d:
            java.lang.String r2 = "next"
            goto L13
        L90:
            r2 = r1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.plugin.event.LunaAudioEventLoggerService.play(X.18RH):boolean");
    }

    public LunaAudioEventLoggerService(HashMap<String, String> map, PageContext pageContext) {
        super(map);
        this.i = pageContext;
    }

    public /* synthetic */ LunaAudioEventLoggerService(PageContext pageContext, int i) {
        this((HashMap<String, String>) null, (i & 2) != 0 ? null : pageContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    @Override // com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService, com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCurrentDataSourceChanged(X.C2194581Ao1 r11, X.C18RH r12) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.plugin.event.LunaAudioEventLoggerService.onCurrentDataSourceChanged(X.1Ao1, X.18RH):void");
    }
}
