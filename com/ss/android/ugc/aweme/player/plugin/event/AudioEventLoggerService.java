package com.ss.android.ugc.aweme.player.plugin.event;

import X.C18RH;
import X.C1920200zxX;
import X.C2193281Alv;
import X.C2194231AnS;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2194691AoC;
import X.C2195101Aor;
import X.C2195581Apd;
import X.C2195731Aps;
import X.C2195761Apv;
import X.InterfaceC2194271AnW;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2195751Apu;
import X.InterfaceC2196001AqJ;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199991Awk;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.miniluna.IMusicPluginGlueService;
import com.ss.android.ugc.aweme.musicdsp.MusicPermission;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public class AudioEventLoggerService extends C2195731Aps implements ActivityStack.OnAppBackGroundListener, IAudioLoggerEventService, InterfaceC2199061AvF, IMusicQueueListener, InterfaceC2199991Awk, InterfaceC2194271AnW {
    public final HashMap<String, String> a;
    public PlaybackState b;
    public final Lazy c;
    public C2194581Ao1 d;
    public String e;
    public HashMap<String, String> f;
    public String g;
    public final Lazy h;

    public void LJJJLL(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    public void LJJJZ(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
    }

    public void LJJL(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
    }

    public void LJJLI(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
    }

    public String LJJLIIIJLLLLLLLZ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return status;
    }

    public String LJJLIIJ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return status;
    }

    public String LJJLIL(String str) {
        return "pause";
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public boolean play(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean stop(C18RH c18rh) {
        return false;
    }

    public AudioEventLoggerService() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJ() {
        LJJLIIIJJIZ("page_change", ActivityStack.isAppBackGround());
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJIJI() {
        LJJLIIIJILLIZJL().LIZIZ().LJII = true;
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJIJJLI() {
        LJJLIIIJILLIZJL().LIZIZ().LJI = true;
    }

    public final AudioEventContext LJJLIIIJILLIZJL() {
        return (AudioEventContext) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        LJJLIIIJJIZ("forward", !ActivityStack.isAppBackGround());
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        LJJLIIIJJIZ("backward", !ActivityStack.isAppBackGround());
        LJJLIIIJILLIZJL().LIZIZ().LJFF = true;
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJJIFFI() {
        AudioEventContext audioEventContextLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        GlobalInfo globalInfoLIZJ = audioEventContextLJJLIIIJILLIZJL.LIZJ();
        ((ConcurrentHashMap) globalInfoLIZJ.LIZ.getValue()).clear();
        globalInfoLIZJ.LIZIZ.clear();
        C2195101Aor c2195101AorLIZIZ = audioEventContextLJJLIIIJILLIZJL.LIZIZ();
        c2195101AorLIZIZ.LIZ.LIZ = 0L;
        c2195101AorLIZIZ.LJFF = false;
        c2195101AorLIZIZ.LJ = false;
        c2195101AorLIZIZ.LJI = false;
        c2195101AorLIZIZ.LJII = false;
        c2195101AorLIZIZ.LIZJ = 0L;
        c2195101AorLIZIZ.LIZIZ = 0L;
        c2195101AorLIZIZ.LIZLLL = 0L;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        LJJIFFI();
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.removeMusicQueueListener(this);
        }
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJZ(this);
            interfaceC2194661Ao9.LJJ(this);
        }
        ActivityStack.removeAppBackGroundListener(this);
    }

    public final void LJJLIIIIJ() {
        String id;
        int iIntValue;
        C2194581Ao1 current;
        AudioEventContext audioEventContextLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI == null || (current = interfaceC2194751AoI.getCurrent()) == null || (id = current.getId()) == null) {
            id = "";
        }
        audioEventContextLJJLIIIJILLIZJL.getClass();
        Integer num = (Integer) ((ConcurrentHashMap) audioEventContextLJJLIIIJILLIZJL.LIZJ().LIZ.getValue()).get(id);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((ConcurrentHashMap) audioEventContextLJJLIIIJILLIZJL.LIZJ().LIZ.getValue()).put(id, Integer.valueOf(iIntValue + 1));
    }

    public String LJJLIIIJ() {
        String str;
        long currentPlaybackTime;
        C18RH c18rhLJIIIIZZ;
        C18RH c18rhLJJIJL;
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        InterfaceC2196001AqJ interfaceC2196001AqJ = (InterfaceC2196001AqJ) getService(InterfaceC2194801AoN.class);
        String str2 = null;
        if (interfaceC2196001AqJ != null && (c18rhLJJIJL = interfaceC2196001AqJ.LJJIJL()) != null) {
            str = c18rhLJJIJL.LIZ;
        } else {
            str = null;
        }
        long duration = 0;
        if (interfaceC2194661Ao9 != null) {
            currentPlaybackTime = interfaceC2194661Ao9.getCurrentPlaybackTime();
            duration = interfaceC2194661Ao9.getDuration();
        } else {
            currentPlaybackTime = 0;
        }
        if (Math.abs(currentPlaybackTime - duration) < 150) {
            return "finished";
        }
        if (interfaceC2194661Ao9 != null && (c18rhLJIIIIZZ = interfaceC2194661Ao9.LJIIIIZZ()) != null) {
            str2 = c18rhLJIIIIZZ.LIZ;
        }
        if (Intrinsics.areEqual(str2, "STOP_FROM_PAGE_EXIT")) {
            return "exit";
        }
        if (Intrinsics.areEqual(str, "FROM_CLICK_QUEUE") || Intrinsics.areEqual(str, "FROM_DELETE_QUEUE") || Intrinsics.areEqual(str, "FROM_CHANGE_PLAYLIST_AUTO_SET_DATA_SOURCE")) {
            return "shift";
        }
        if (!Intrinsics.areEqual(str, "FROM_SKIP_NEXT") && !Intrinsics.areEqual(str, "operation_from_notification_skip_to_next")) {
            if (Intrinsics.areEqual(str, "FROM_SLIDE_NEXT")) {
                return "next_slide";
            }
            if (!Intrinsics.areEqual(str, "FROM_SKIP_PREV") && !Intrinsics.areEqual(str, "operation_from_notification_skip_to_prev")) {
                if (!Intrinsics.areEqual(str, "FROM_SLIDE_PREV")) {
                    return "shift";
                }
                return "previous_slide";
            }
            return "previous_skip";
        }
        return "next_skip";
    }

    public void LJJLIIIJLJLI() {
        String id;
        int iIntValue;
        C2194521Anv c2194521Anv;
        MusicPermission musicPermission;
        Boolean downloadavailable;
        C2194581Ao1 current;
        HashMap<? extends String, ? extends String> map = this.f;
        String str = this.e;
        boolean zIsAppBackGround = ActivityStack.isAppBackGround();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_background", zIsAppBackGround ? 1 : 0);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJJLIIIJILLIZJL().LIZJ().LIZ.getValue();
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI == null || (current = interfaceC2194751AoI.getCurrent()) == null || (id = current.getId()) == null) {
            id = "";
        }
        Integer num = (Integer) concurrentHashMap.get(id);
        boolean zBooleanValue = false;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("play_action_time", iIntValue);
        eventMapBuilderNewBuilder.appendParam("copyright_type", str);
        C2194581Ao1 c2194581Ao1 = this.d;
        Long dspStatus = null;
        if (c2194581Ao1 != null) {
            dspStatus = c2194581Ao1.getDspStatus();
        }
        C2194581Ao1 c2194581Ao12 = this.d;
        if ((c2194581Ao12 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao12) != null && (musicPermission = c2194521Anv.LJIJJ) != null && (downloadavailable = musicPermission.getDownloadavailable()) != null) {
            zBooleanValue = downloadavailable.booleanValue();
        }
        eventMapBuilderNewBuilder.appendParam("premium_type", C2195761Apv.LIZ(dspStatus, zBooleanValue));
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LJJJLZIJ(eventMapBuilderNewBuilder);
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam(map);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        IMusicPluginGlueService iMusicPluginGlueService = (IMusicPluginGlueService) this.h.getValue();
        if (iMusicPluginGlueService != null) {
            iMusicPluginGlueService.LIZIZ("audio_play", mapBuilder);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNull(mapBuilder);
        linkedHashMap.putAll(mapBuilder);
        LJJLI(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio_play: ");
        sb.append(mapBuilder);
        LJJJLIIL(StringBuilderCache.release(sb));
    }

    public void LJJLIIIJJI() {
        long duration;
        long duration2;
        float fCoerceAtMost;
        String str;
        int i;
        C2194521Anv c2194521Anv;
        MusicPermission musicPermission;
        Boolean downloadavailable;
        C18RH c18rhLJIIIIZZ;
        C2194581Ao1 current;
        long j = LJJLIIIJILLIZJL().LIZIZ().LIZLLL;
        boolean zBooleanValue = false;
        if (100 <= j && j < 86400000) {
            HashMap<? extends String, ? extends String> map = this.f;
            String str2 = this.e;
            InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
            if (interfaceC2194661Ao9 != null) {
                duration = interfaceC2194661Ao9.getDuration();
            } else {
                duration = 0;
            }
            InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
            if (interfaceC2194751AoI != null && (current = interfaceC2194751AoI.getCurrent()) != null) {
                duration2 = current.getDuration();
            } else {
                duration2 = 0;
            }
            if (duration <= 0) {
                duration = duration2;
            }
            if (duration == 0) {
                fCoerceAtMost = 0.0f;
            } else {
                fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(j / duration, 1.0f);
            }
            InterfaceC2195751Apu interfaceC2195751Apu = (InterfaceC2195751Apu) getService(InterfaceC2194661Ao9.class);
            Long dspStatus = null;
            if (interfaceC2195751Apu != null && (c18rhLJIIIIZZ = interfaceC2195751Apu.LJIIIIZZ()) != null) {
                str = c18rhLJIIIIZZ.LIZ;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "STOP_FROM_BACKGROUND_CHANGED") && (LJJLIIIJILLIZJL().LIZIZ().LJFF || ActivityStack.isAppBackGround())) {
                i = 1;
            } else {
                i = 0;
            }
            boolean z = LJJLIIIJILLIZJL().LIZIZ().LJ;
            boolean z2 = LJJLIIIJILLIZJL().LIZIZ().LJII;
            boolean z3 = LJJLIIIJILLIZJL().LIZIZ().LJI;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_background", i);
            eventMapBuilderNewBuilder.appendParam("is_progress_bar_move", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("has_lyrics", z3 ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_lyrics_move", z2 ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fCoerceAtMost)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            eventMapBuilderNewBuilder.appendParam("duration_pct", str3);
            eventMapBuilderNewBuilder.appendParam("background_dur", LJJLIIIJILLIZJL().LIZIZ().LIZJ);
            eventMapBuilderNewBuilder.appendParam("foreground_dur", LJJLIIIJILLIZJL().LIZIZ().LIZIZ);
            eventMapBuilderNewBuilder.appendParam("audio_over_status", LJJLIIIJ());
            eventMapBuilderNewBuilder.appendParam("copyright_type", str2);
            C2194581Ao1 c2194581Ao1 = this.d;
            if (c2194581Ao1 != null) {
                dspStatus = c2194581Ao1.getDspStatus();
            }
            C2194581Ao1 c2194581Ao12 = this.d;
            if ((c2194581Ao12 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao12) != null && (musicPermission = c2194521Anv.LJIJJ) != null && (downloadavailable = musicPermission.getDownloadavailable()) != null) {
                zBooleanValue = downloadavailable.booleanValue();
            }
            eventMapBuilderNewBuilder.appendParam("premium_type", C2195761Apv.LIZ(dspStatus, zBooleanValue));
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJJJLZIJ(eventMapBuilderNewBuilder);
            if (map != null) {
                eventMapBuilderNewBuilder.appendParam(map);
            }
            LJJJLL(eventMapBuilderNewBuilder);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            IMusicPluginGlueService iMusicPluginGlueService = (IMusicPluginGlueService) this.h.getValue();
            if (iMusicPluginGlueService != null) {
                iMusicPluginGlueService.LIZIZ("audio_finish", mapBuilder);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNull(mapBuilder);
            linkedHashMap.putAll(mapBuilder);
            LJJJZ(linkedHashMap);
            LJJJLIIL("audio_finish: " + mapBuilder);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("total duration is illegal(");
        sb.append(j);
        sb.append("), ignore this audio_finish event.");
        LJJJLIIL(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJJJJJ(Map<String, String> eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        LJJLIIIJILLIZJL().LIZLLL(eventData);
    }

    public final void LJJLJ(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        LJJLIIIJILLIZJL().LIZIZ().LJ = true;
    }

    public AudioEventLoggerService(HashMap<String, String> map) {
        this.a = map;
        this.b = PlaybackState.PLAYBACK_STATE_STOPPED;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(517));
        this.e = "douyin+luna_streaming";
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(446));
    }

    public final void LJJJLIIL(String str) {
        IMusicPluginGlueService iMusicPluginGlueService = (IMusicPluginGlueService) this.h.getValue();
        if (iMusicPluginGlueService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dsp.AudioEventLoggerService");
            sb.append(':');
            sb.append(str);
            iMusicPluginGlueService.LIZJ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespcae) {
        Intrinsics.checkNotNullParameter(namespcae, "namespcae");
        super.onRegister(namespcae);
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this);
        }
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJI(this);
            interfaceC2194661Ao9.LJJJIL(this);
        }
        ActivityStack.addAppBackGroundListener(this);
    }

    public final void LJJJLZIJ(EventMapBuilder eventMapBuilder) {
        PlayMode playMode;
        Map<String, String> extras;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI == null || (playMode = interfaceC2194751AoI.getPlayMode()) == null) {
            playMode = PlayMode.LIST_LOOP;
        }
        eventMapBuilder.appendParam("play_mode", C2194691AoC.LJFF(playMode));
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) LJJLIIIJILLIZJL().LIZJ().LIZIZ);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) this.a);
        C2194581Ao1 c2194581Ao1 = this.d;
        if (c2194581Ao1 != null && (extras = c2194581Ao1.getExtras()) != null) {
            if (extras.containsKey("isfolded")) {
                eventMapBuilder.appendParam("isfolded", extras.get("isfolded"));
            }
            if (extras.containsKey("is_co-creator")) {
                eventMapBuilder.appendParam("is_co-creator", extras.get("is_co-creator"));
            }
        }
    }

    public final void LJJLJLI(boolean z) {
        AudioEventContext audioEventContextLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        audioEventContextLJJLIIIJILLIZJL.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis() - audioEventContextLJJLIIIJILLIZJL.LIZIZ().LIZ.LIZ;
        if (100 <= jUptimeMillis && jUptimeMillis < 86400000) {
            audioEventContextLJJLIIIJILLIZJL.LIZIZ().LIZ.getClass();
            audioEventContextLJJLIIIJILLIZJL.LIZIZ().LIZ.LIZIZ = jUptimeMillis;
            audioEventContextLJJLIIIJILLIZJL.LIZIZ().LIZLLL += jUptimeMillis;
            if (z) {
                audioEventContextLJJLIIIJILLIZJL.LIZIZ().LIZJ += jUptimeMillis;
            } else {
                audioEventContextLJJLIIIJILLIZJL.LIZIZ().LIZIZ += jUptimeMillis;
            }
        } else {
            audioEventContextLJJLIIIJILLIZJL.LIZIZ().LIZ.getClass();
            audioEventContextLJJLIIIJILLIZJL.LIZIZ().LIZ.LIZIZ = 0L;
        }
        audioEventContextLJJLIIIJILLIZJL.LIZIZ().LIZ.LIZ = SystemClock.uptimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJLIIIJL(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService.LJJLIIIJL(java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    @Override // X.InterfaceC2199061AvF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPlaybackStateChanged(com.ss.android.ugc.aweme.player.player.PlaybackState r4) {
        /*
            r3 = this;
            java.lang.String r0 = "currentState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int[] r1 = X.C1216590heg.LIZ
            int r0 = r4.ordinal()
            r2 = r1[r0]
            r0 = 1
            if (r2 == r0) goto Le0
            r0 = 2
            if (r2 == r0) goto Lcf
            r0 = 3
            r1 = 0
            if (r2 == r0) goto L98
            r0 = 4
            if (r2 != r0) goto L60
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = r3.b
            boolean r0 = r0.isPlayingState()
            if (r0 != 0) goto L32
            com.ss.android.ugc.aweme.player.plugin.event.AudioEventContext r0 = r3.LJJLIIIJILLIZJL()
            X.1Aor r0 = r0.LIZIZ()
            X.1AqG r2 = r0.LIZ
            long r0 = android.os.SystemClock.uptimeMillis()
            r2.LIZ = r0
        L32:
            boolean r0 = com.ss.android.ugc.aweme.utils.ActivityStack.isAppBackGround()
            r3.LJJLJLI(r0)
            java.lang.Class<X.1Ao9> r0 = X.InterfaceC2194661Ao9.class
            X.1AwX r0 = r3.getService(r0)
            X.1Apu r0 = (X.InterfaceC2195751Apu) r0
            if (r0 == 0) goto L54
            X.18RH r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L54
            java.lang.String r1 = r0.LIZ
            if (r1 == 0) goto L54
            int r0 = r1.hashCode()
            switch(r0) {
                case -1660904965: goto L63;
                case -1115260842: goto L6e;
                case -297278305: goto L79;
                case 673317165: goto L82;
                case 739143378: goto L8d;
                default: goto L54;
            }
        L54:
            java.lang.String r0 = "finish"
        L56:
            java.lang.String r0 = r3.LJJLIIJ(r0)
            r3.LJJLIIIJL(r0)
            r3.LJJLIIIJJI()
        L60:
            r3.b = r4
            return
        L63:
            java.lang.String r0 = "STOP_FROM_BACKGROUND_CHANGED"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = "backward"
            goto L56
        L6e:
            java.lang.String r0 = "STOP_FROM_PAGE_EXIT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = "exit"
            goto L56
        L79:
            java.lang.String r0 = "STOP_FROM_PLAYLIST_CHANGED"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8a
            goto L54
        L82:
            java.lang.String r0 = "STOP_FROM_DATA_SOURCE_CHANGED"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L54
        L8a:
            java.lang.String r0 = "shift"
            goto L56
        L8d:
            java.lang.String r0 = "STOP_FROM_EXTERNAL_PAGE_EXIT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = "external_exit"
            goto L56
        L98:
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = r3.b
            boolean r0 = r0.isPlayingState()
            if (r0 == 0) goto L60
            boolean r0 = com.ss.android.ugc.aweme.utils.ActivityStack.isAppBackGround()
            r3.LJJLJLI(r0)
            java.lang.Class<X.1Ao9> r0 = X.InterfaceC2194661Ao9.class
            X.1AwX r0 = r3.getService(r0)
            X.1Apu r0 = (X.InterfaceC2195751Apu) r0
            if (r0 == 0) goto Lb9
            X.18RH r0 = r0.LJIIJ()
            if (r0 == 0) goto Lb9
            java.lang.String r1 = r0.LIZ
        Lb9:
            java.lang.String r0 = "PAUSE_FROM_LOSS_FOCUS"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc7
            java.lang.String r0 = "open_other_app"
            r3.LJJLIIIJL(r0)
            goto L60
        Lc7:
            java.lang.String r0 = r3.LJJLIL(r1)
            r3.LJJLIIIJL(r0)
            goto L60
        Lcf:
            com.ss.android.ugc.aweme.player.plugin.event.AudioEventContext r0 = r3.LJJLIIIJILLIZJL()
            X.1Aor r0 = r0.LIZIZ()
            X.1AqG r2 = r0.LIZ
            long r0 = android.os.SystemClock.uptimeMillis()
            r2.LIZ = r0
            goto L60
        Le0:
            r3.LJJLIIIIJ()
            com.ss.android.ugc.aweme.player.plugin.event.AudioEventContext r0 = r3.LJJLIIIJILLIZJL()
            X.1Aor r0 = r0.LIZIZ()
            X.1AqG r2 = r0.LIZ
            long r0 = android.os.SystemClock.uptimeMillis()
            r2.LIZ = r0
            r3.LJJLIIIJLJLI()
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService.onPlaybackStateChanged(com.ss.android.ugc.aweme.player.player.PlaybackState):void");
    }

    @Override // X.InterfaceC2194271AnW
    public final void LJIIZILJ(C2194581Ao1 dataSource, C1920200zxX c1920200zxX) {
        String id;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        String id2 = dataSource.getId();
        C2194581Ao1 c2194581Ao1 = this.d;
        if (c2194581Ao1 != null) {
            id = c2194581Ao1.getId();
        } else {
            id = null;
        }
        if (!Intrinsics.areEqual(id2, id)) {
            return;
        }
        LJJLIIIJILLIZJL().LIZ(C2194231AnS.LIZ(c1920200zxX));
    }

    public final void LJJLIIIJJIZ(String status, boolean z) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (this.b.isPlayingState()) {
            LJJLJLI(z);
            LJJLIIIJL(status);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Music Player is not playing, ignore this audio_over event, status: ");
        sb.append(status);
        sb.append('.');
        LJJJLIIL(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        String str;
        this.b = PlaybackState.PLAYBACK_STATE_STOPPED;
        C2195101Aor c2195101AorLIZIZ = LJJLIIIJILLIZJL().LIZIZ();
        c2195101AorLIZIZ.LIZ.LIZ = 0L;
        c2195101AorLIZIZ.LJFF = false;
        c2195101AorLIZIZ.LJ = false;
        c2195101AorLIZIZ.LJI = false;
        c2195101AorLIZIZ.LJII = false;
        c2195101AorLIZIZ.LIZJ = 0L;
        c2195101AorLIZIZ.LIZIZ = 0L;
        c2195101AorLIZIZ.LIZLLL = 0L;
        LJJLIIIJILLIZJL().LIZIZ().LIZ.LIZ = SystemClock.uptimeMillis();
        if (c2194581Ao1 != null) {
            LJJLIIIJILLIZJL().LIZLLL(C2194231AnS.LIZJ(c2194581Ao1.getLoggerExtras(), c2194581Ao1.getRiskInfo()));
        }
        this.d = c2194581Ao1;
        if (!(c2194581Ao1 instanceof C2194521Anv)) {
            c2194581Ao1 = null;
        }
        if (C2193281Alv.LIZJ(c2194581Ao1)) {
            str = "douyin_test_play";
        } else {
            str = "douyin+luna_streaming";
        }
        this.e = str;
    }
}
