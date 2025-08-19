package com.ss.android.ugc.aweme.feed.performance;

import X.C0ZVG;
import X.C903530ZPw;
import X.C903880ZRf;
import X.InterfaceC909240Zex;
import X.InterfaceC919400ZvL;
import X.InterfaceC925600a5L;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedNoStreamMonitor {
    public static boolean LJIILLIIL = true;
    public boolean LIZ;
    public Aweme LIZIZ;
    public Room LIZJ;
    public InterfaceC909240Zex LIZLLL;
    public C0ZVG LJ;
    public ViewGroup LJFF;
    public View LJI;
    public String LJII;
    public final HashMap<String, String> LJIIIIZZ;
    public long LJIIIZ;
    public InterfaceC919400ZvL LJIIJ;
    public final C903880ZRf LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlayerFirstFrameSection {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlayerFirstFrameSection[] $VALUES;
        public static final PlayerFirstFrameSection first_frame_ready;
        public static final PlayerFirstFrameSection first_frame_render;
        public static final PlayerFirstFrameSection first_video_decode;
        public static final PlayerFirstFrameSection first_video_package;
        public static final PlayerFirstFrameSection idel;
        public static final PlayerFirstFrameSection player_dns_analysis;
        public static final PlayerFirstFrameSection sdk_dns_analysis;
        public static final PlayerFirstFrameSection tcp_connect;
        public static final PlayerFirstFrameSection tcp_first_package;

        public static EnumEntries<PlayerFirstFrameSection> getEntries() {
            return $ENTRIES;
        }

        public static PlayerFirstFrameSection[] values() {
            return (PlayerFirstFrameSection[]) $VALUES.clone();
        }

        static {
            PlayerFirstFrameSection playerFirstFrameSection = new PlayerFirstFrameSection("idel", 0);
            idel = playerFirstFrameSection;
            PlayerFirstFrameSection playerFirstFrameSection2 = new PlayerFirstFrameSection("sdk_dns_analysis", 1);
            sdk_dns_analysis = playerFirstFrameSection2;
            PlayerFirstFrameSection playerFirstFrameSection3 = new PlayerFirstFrameSection("player_dns_analysis", 2);
            player_dns_analysis = playerFirstFrameSection3;
            PlayerFirstFrameSection playerFirstFrameSection4 = new PlayerFirstFrameSection("tcp_connect", 3);
            tcp_connect = playerFirstFrameSection4;
            PlayerFirstFrameSection playerFirstFrameSection5 = new PlayerFirstFrameSection("tcp_first_package", 4);
            tcp_first_package = playerFirstFrameSection5;
            PlayerFirstFrameSection playerFirstFrameSection6 = new PlayerFirstFrameSection("first_video_package", 5);
            first_video_package = playerFirstFrameSection6;
            PlayerFirstFrameSection playerFirstFrameSection7 = new PlayerFirstFrameSection("first_video_decode", 6);
            first_video_decode = playerFirstFrameSection7;
            PlayerFirstFrameSection playerFirstFrameSection8 = new PlayerFirstFrameSection("first_frame_render", 7);
            first_frame_render = playerFirstFrameSection8;
            PlayerFirstFrameSection playerFirstFrameSection9 = new PlayerFirstFrameSection("first_frame_ready", 8);
            first_frame_ready = playerFirstFrameSection9;
            PlayerFirstFrameSection[] playerFirstFrameSectionArr = {playerFirstFrameSection, playerFirstFrameSection2, playerFirstFrameSection3, playerFirstFrameSection4, playerFirstFrameSection5, playerFirstFrameSection6, playerFirstFrameSection7, playerFirstFrameSection8, playerFirstFrameSection9};
            $VALUES = playerFirstFrameSectionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playerFirstFrameSectionArr);
        }

        public static PlayerFirstFrameSection valueOf(String str) {
            return (PlayerFirstFrameSection) Enum.valueOf(PlayerFirstFrameSection.class, str);
        }

        public PlayerFirstFrameSection(String str, int i) {
        }
    }

    public final LivePlayerView LIZ() {
        LivePlayerView playerView;
        InterfaceC909240Zex interfaceC909240Zex = this.LIZLLL;
        if (interfaceC909240Zex == null || (playerView = interfaceC909240Zex.getPlayerView()) == null) {
            C0ZVG c0zvg = this.LJ;
            if (c0zvg != null) {
                return c0zvg.b;
            }
            return null;
        }
        return playerView;
    }

    public FeedNoStreamMonitor(TransmitHandler mMainHandler) {
        Intrinsics.checkNotNullParameter(mMainHandler, "mMainHandler");
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = -1L;
        this.LJIIJJI = new C903880ZRf(mMainHandler);
        this.LJIIL = true;
        this.LJIILJJIL = -1L;
        this.LJIILL = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(long r18) {
        /*
            Method dump skipped, instructions count: 1537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.performance.FeedNoStreamMonitor.LIZIZ(long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r39) {
        /*
            Method dump skipped, instructions count: 2024
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.performance.FeedNoStreamMonitor.LIZLLL(int):void");
    }

    public final void LIZJ(Aweme aweme, C0ZVG c0zvg, ViewGroup viewGroup, View view, InterfaceC919400ZvL interfaceC919400ZvL, String str, Integer num, Fragment fragment) {
        Room roomLIZ;
        boolean zBooleanValue;
        boolean zLJ;
        String str2;
        ILivePlayerClient client;
        C903530ZPw c903530ZPwContext;
        ILivePlayerClient client2;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        Boolean value;
        InterfaceC919400ZvL interfaceC919400ZvL2;
        InterfaceC919400ZvL interfaceC919400ZvL3;
        ILivePlayerClient client3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!fragment.isResumed()) {
            return;
        }
        this.LIZIZ = aweme;
        State currentState = null;
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        this.LIZJ = roomLIZ;
        this.LIZLLL = null;
        this.LJ = c0zvg;
        this.LJFF = viewGroup;
        this.LJI = view;
        this.LJII = str;
        this.LJIIJ = interfaceC919400ZvL;
        C903880ZRf c903880ZRf = this.LJIIJJI;
        c903880ZRf.LIZIZ = LIZ();
        c903880ZRf.LIZJ = viewGroup;
        c903880ZRf.LIZLLL = interfaceC919400ZvL;
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        boolean zBooleanValue2 = false;
        if (interfaceC925600a5L != null) {
            zBooleanValue = ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_no_stream_auto_fix_play_enable", Boolean.FALSE)).booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue && (interfaceC919400ZvL2 = c903880ZRf.LIZLLL) != null && interfaceC919400ZvL2.LJ() && (num == null || num.intValue() != 0)) {
            LivePlayerView livePlayerView = c903880ZRf.LIZIZ;
            if (livePlayerView != null && (client3 = livePlayerView.getClient()) != null) {
                currentState = client3.getCurrentState();
            }
            if (!Intrinsics.areEqual(currentState, State.Stopped.INSTANCE) && !Intrinsics.areEqual(currentState, State.Released.INSTANCE) && (interfaceC919400ZvL3 = c903880ZRf.LIZLLL) != null) {
                interfaceC919400ZvL3.LIZ();
            }
        }
        if (C903880ZRf.LIZ() > 0 && !c903880ZRf.LJ) {
            c903880ZRf.LJ = true;
            c903880ZRf.LIZ.postDelayed(c903880ZRf.LJI, C903880ZRf.LIZ());
        }
        this.LIZ = false;
        this.LJIIIZ = System.currentTimeMillis();
        InterfaceC919400ZvL interfaceC919400ZvL4 = this.LJIIJ;
        if (interfaceC919400ZvL4 != null) {
            zLJ = interfaceC919400ZvL4.LJ();
        } else {
            zLJ = false;
        }
        this.LJIIL = zLJ;
        this.LJIIIIZZ.clear();
        HashMap<String, String> map = this.LJIIIIZZ;
        if (this.LJIILIIL) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("pre_first_frame", str2);
        LivePlayerView livePlayerViewLIZ = LIZ();
        if (livePlayerViewLIZ != null && (client2 = livePlayerViewLIZ.getClient()) != null && (eventHub = client2.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && (value = firstFrame.getValue()) != null) {
            zBooleanValue2 = value.booleanValue();
        }
        this.LJIILIIL = zBooleanValue2;
        LivePlayerView livePlayerViewLIZ2 = LIZ();
        if (livePlayerViewLIZ2 != null && (client = livePlayerViewLIZ2.getClient()) != null && (c903530ZPwContext = client.context()) != null) {
            c903530ZPwContext.LJIIJ = Boolean.FALSE;
        }
    }
}
