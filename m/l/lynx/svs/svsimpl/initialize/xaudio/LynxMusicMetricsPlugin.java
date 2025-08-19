package m.l.lynx.svs.svsimpl.initialize.xaudio;

import X.AbstractC2200471AxW;
import X.C2200341AxJ;
import X.C2200351AxK;
import X.C2200481AxX;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2200631Axm;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.svsimpl.initialize.xaudio.LynxMusicMetricsPlugin;

/* loaded from: classes42.dex */
public final class LynxMusicMetricsPlugin extends AbstractC2200471AxW implements ActivityStack.OnAppBackGroundListener {
    public static final C2200351AxK d = new InterfaceC2200631Axm() { // from class: X.1AxK
        @Override // X.InterfaceC2200631Axm
        public final LynxMusicMetricsPlugin create() {
            return new LynxMusicMetricsPlugin();
        }
    };
    public PlaybackState b = PlaybackState.PLAYBACK_STATE_STOPPED;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(579));

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        LJIJI("forward");
    }

    public final AudioEventContext LJIJ() {
        return (AudioEventContext) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        LJIJI("backward");
        LJIJ().LIZ().LIZLLL = true;
    }

    @Override // X.InterfaceC2349911Gry
    public final void onDetach() {
        AudioEventContext audioEventContextLJIJ = LJIJ();
        GlobalInfo globalInfoLIZIZ = audioEventContextLJIJ.LIZIZ();
        ((HashMap) globalInfoLIZIZ.LIZ.getValue()).clear();
        globalInfoLIZIZ.LIZIZ.clear();
        C2200341AxJ c2200341AxJLIZ = audioEventContextLJIJ.LIZ();
        c2200341AxJLIZ.LIZ.LIZ = 0L;
        c2200341AxJLIZ.LIZLLL = false;
        c2200341AxJLIZ.LIZJ = false;
        c2200341AxJLIZ.LIZIZ = 0L;
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349911Gry
    public final void LJIILLIIL(C2200481AxX attachInfo) {
        Intrinsics.checkNotNullParameter(attachInfo, "attachInfo");
        this.a = attachInfo;
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349921Grz
    public final void LJIIL(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        LJIJ().LIZ().LIZJ = true;
    }

    public final void LJIJI(String str) {
        if (this.b.isPlayingState()) {
            LJIJJLI(!ActivityStack.isAppBackGround());
            LJIJJ(str);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Music Player is not playing, ignore this audio_over event, status: ");
        sb.append(str);
        sb.append('.');
        StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349861Grt
    public final void LJI(InterfaceC2200501AxZ interfaceC2200501AxZ) {
        Map<String, String> extras;
        this.b = PlaybackState.PLAYBACK_STATE_STOPPED;
        C2200341AxJ c2200341AxJLIZ = LJIJ().LIZ();
        c2200341AxJLIZ.LIZ.LIZ = 0L;
        c2200341AxJLIZ.LIZLLL = false;
        c2200341AxJLIZ.LIZJ = false;
        c2200341AxJLIZ.LIZIZ = 0L;
        LJIJ().LIZ().LIZ.LIZ = System.currentTimeMillis();
        if (interfaceC2200501AxZ != null && (extras = interfaceC2200501AxZ.getExtras()) != null) {
            AudioEventContext audioEventContextLJIJ = LJIJ();
            audioEventContextLJIJ.getClass();
            audioEventContextLJIJ.LIZIZ().LIZIZ.putAll(extras);
            String str = audioEventContextLJIJ.LIZIZ().LIZIZ.get("is_progress_bar_move");
            if (str != null && Boolean.parseBoolean(str)) {
                audioEventContextLJIJ.LIZ().LIZJ = true;
            }
            String str2 = audioEventContextLJIJ.LIZIZ().LIZIZ.get("is_lyrics_move");
            if (str2 != null && Boolean.parseBoolean(str2)) {
                audioEventContextLJIJ.LIZ().getClass();
            }
        }
    }

    public final void LJIJJ(String str) {
        long j = LJIJ().LIZ().LIZ.LIZIZ;
        int i = 1;
        if (100 <= j && j < 86400000) {
            if (!Intrinsics.areEqual(str, "forward") && (Intrinsics.areEqual(str, "backward") || !ActivityStack.isAppBackGround())) {
                i = 0;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_background", i);
            eventMapBuilderNewBuilder.appendParam("audio_over_status", str);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJIIZILJ(eventMapBuilderNewBuilder);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("audio_over", mapBuilder, "m.l.lynx.svs.svsimpl.initialize.xaudio.LynxMusicMetricsPlugin", "m.l.lynx.svs.svsimpl.initialize.xaudio.LynxMusicMetricsPlugin", "logAudioOverActual", "(Ljava/lang/String;)V", "0");
            Objects.toString(mapBuilder);
        }
    }

    public final void LJIJJLI(boolean z) {
        AudioEventContext audioEventContextLJIJ = LJIJ();
        audioEventContextLJIJ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - audioEventContextLJIJ.LIZ().LIZ.LIZ;
        if (100 <= jCurrentTimeMillis && jCurrentTimeMillis < 86400000) {
            audioEventContextLJIJ.LIZ().LIZ.getClass();
            audioEventContextLJIJ.LIZ().LIZ.LIZIZ = jCurrentTimeMillis;
            audioEventContextLJIJ.LIZ().LIZIZ += jCurrentTimeMillis;
            if (z) {
                audioEventContextLJIJ.LIZ().getClass();
            } else {
                audioEventContextLJIJ.LIZ().getClass();
            }
        } else {
            audioEventContextLJIJ.LIZ().LIZ.getClass();
            audioEventContextLJIJ.LIZ().LIZ.LIZIZ = 0L;
        }
        audioEventContextLJIJ.LIZ().LIZ.LIZ = System.currentTimeMillis();
    }

    public final void LJIIZILJ(EventMapBuilder eventMapBuilder) {
        String str = LJIJ().LIZIZ().LIZIZ.get("music_id");
        if (str != null) {
            eventMapBuilder.appendParam("music_id", str);
        }
        String str2 = LJIJ().LIZIZ().LIZIZ.get("meta_song_id");
        if (str2 != null) {
            eventMapBuilder.appendParam("meta_song_id", str2);
        }
        String str3 = LJIJ().LIZIZ().LIZIZ.get("music_author_id");
        if (str3 != null) {
            eventMapBuilder.appendParam("music_author_id", str3);
        }
        String str4 = LJIJ().LIZIZ().LIZIZ.get("page");
        if (str4 != null) {
            eventMapBuilder.appendParam("page", str4);
        }
        String str5 = LJIJ().LIZIZ().LIZIZ.get("chart_id");
        if (str5 != null) {
            eventMapBuilder.appendParam("chart_id", str5);
        }
        String str6 = LJIJ().LIZIZ().LIZIZ.get("order");
        if (str6 != null) {
            eventMapBuilder.appendParam("order", str6);
        }
        String str7 = LJIJ().LIZIZ().LIZIZ.get("copyright_app_flag");
        if (str7 != null) {
            eventMapBuilder.appendParam("copyright_app_flag", str7);
        }
        String str8 = LJIJ().LIZIZ().LIZIZ.get("enter_from");
        if (str8 != null) {
            eventMapBuilder.appendParam("enter_from", str8);
        }
        String str9 = LJIJ().LIZIZ().LIZIZ.get("enter_method");
        if (str9 != null) {
            eventMapBuilder.appendParam("enter_method", str9);
        }
        String str10 = LJIJ().LIZIZ().LIZIZ.get("is_lyrics_move");
        if (str10 != null) {
            eventMapBuilder.appendParam("is_lyrics_move", str10);
        }
        String str11 = LJIJ().LIZIZ().LIZIZ.get("queue_name");
        if (str11 != null) {
            eventMapBuilder.appendParam("queue_name", str11);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0143  */
    @Override // X.AbstractC2200471AxW, X.InterfaceC2349921Grz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState r14) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.l.lynx.svs.svsimpl.initialize.xaudio.LynxMusicMetricsPlugin.LJIIJJI(com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState):void");
    }
}
