package com.ss.android.ugc.aweme.dsp.common.utils;

import X.C12OC;
import X.C2189451Afk;
import X.C2190321Ah9;
import X.C2191341Ain;
import X.C2191391Ais;
import X.C2191521Aj5;
import X.C2191621AjF;
import X.C2192731Al2;
import X.C2192911AlK;
import X.C2192931AlM;
import X.C2193161Alj;
import X.C2193201Aln;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2194691AoC;
import X.C2196301Aqn;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2197561Asp;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequestKt;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegateKt;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.publish.PlaylistEditDialogClickArea;
import com.ss.android.ugc.aweme.dsp.common.utils.publish.PublishPlaylistClickArea;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.DirectlyGuideState;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoLogParams;
import com.ss.android.ugc.aweme.dsp.playpage.event.StayDspPlayerEvent;
import com.ss.android.ugc.aweme.dsp.settings.MusicRouteTraceConfig;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS18S2000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicLoggerUtil {
    public static String LIZ = "";

    public static String LJII() {
        DirectlyGuideState.Companion.getClass();
        if (!Intrinsics.areEqual(DirectlyGuideState.hasShownDirectlyGuideRadioButton, Boolean.TRUE)) {
            return null;
        }
        return C2197561Asp.LIZIZ();
    }

    public static void LIZ(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("is_install_luna", String.valueOf(LunaDownloadUtils.LJII().LIZIZ));
    }

    public static EventMapBuilder LIZLLL(EventMapBuilder eventMapBuilder) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (GuideUseLunaUtils.LJIL(false)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("is_install_luna", str);
        return eventMapBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r3) {
        /*
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = X.C12P2.LIZ
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = X.C12P2.LIZLLL()
            java.lang.String r2 = "0"
            if (r0 == 0) goto L1c
            int r1 = r0.getDownloadProcess()
            if (r1 > 0) goto L30
            r0 = 0
        L16:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            if (r1 != 0) goto L1d
        L1c:
            r1 = r2
        L1d:
            java.lang.String r0 = "is_downloading"
            r3.appendParam(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIJJLI()
            if (r0 == 0) goto L2a
            java.lang.String r2 = "1"
        L2a:
            java.lang.String r0 = "is_downloaded_luna"
            r3.appendParam(r0, r2)
            return
        L30:
            r0 = 100
            if (r1 < r0) goto L36
            r0 = 2
            goto L16
        L36:
            r0 = 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LIZIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.util.HashMap r3) {
        /*
            java.lang.String r0 = "eventMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = X.C12P2.LIZ
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = X.C12P2.LIZLLL()
            java.lang.String r2 = "0"
            if (r0 == 0) goto L1c
            int r1 = r0.getDownloadProcess()
            if (r1 > 0) goto L30
            r0 = 0
        L16:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            if (r1 != 0) goto L1d
        L1c:
            r1 = r2
        L1d:
            java.lang.String r0 = "is_downloading"
            r3.put(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIJJLI()
            if (r0 == 0) goto L2a
            java.lang.String r2 = "1"
        L2a:
            java.lang.String r0 = "is_downloaded_luna"
            r3.put(r0, r2)
            return
        L30:
            r0 = 100
            if (r1 < r0) goto L36
            r0 = 2
            goto L16
        L36:
            r0 = 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LIZJ(java.util.HashMap):void");
    }

    public static String LJJLJLI(PageContext pageContext) {
        String enterFrom;
        TabInfo tabInfo;
        String enterFrom2;
        if (pageContext != null) {
            MDPageKey mDPageKey = pageContext.b;
            if (mDPageKey == null) {
                MobParam mobParam = pageContext.c;
                if (mobParam != null && (enterFrom2 = mobParam.getEnterFrom()) != null) {
                    return enterFrom2;
                }
            } else {
                C2189451Afk c2189451AfkLIZJ = C2191621AjF.LIZJ(mDPageKey);
                if (c2189451AfkLIZJ != null && (tabInfo = c2189451AfkLIZJ.LJFF) != null) {
                    return tabInfo.getEventLoggerName();
                }
                MobParam mobParam2 = pageContext.c;
                if (mobParam2 == null || (enterFrom = mobParam2.getEnterFrom()) == null) {
                    return "";
                }
                return enterFrom;
            }
        }
        return "";
    }

    public static String LJJLL(SongListInfo songListInfo) {
        String str;
        String secUid;
        SongListOwnerInfo ownerInfo;
        MDPageKey mDPageKeyLIZ = C2193161Alj.LIZ();
        if (mDPageKeyLIZ == null || (str = C2191621AjF.LIZJ(mDPageKeyLIZ).LJ) == null) {
            str = "";
        }
        if (songListInfo != null && (ownerInfo = songListInfo.getOwnerInfo()) != null) {
            secUid = ownerInfo.getSecUid();
        } else {
            secUid = null;
        }
        if (Intrinsics.areEqual(str, secUid)) {
            return "create";
        }
        return "collection";
    }

    public static void LJJIIJZLJL(Type type) {
        if (type != null && C2191341Ain.LIZJ != 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", type.getValue());
            eventMapBuilderNewBuilder.appendParam("duration", SystemClock.uptimeMillis() - C2191341Ain.LIZJ);
            eventMapBuilderNewBuilder.appendParam("feed_total", SystemClock.uptimeMillis() - C2191341Ain.LIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dsp_perf_feed_render", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logFeedRender", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/Type;)V", "0");
        }
    }

    public static void LJJIIZI(PageContext pageContext) {
        String str;
        if (!C2191521Aj5.LIZLLL && C2191521Aj5.LIZIZ > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (pageContext != null) {
                str = pageContext.a;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("page", str);
            eventMapBuilderNewBuilder.appendParam("request_duration", C2191521Aj5.LIZJ);
            eventMapBuilderNewBuilder.appendParam("duration", SystemClock.uptimeMillis() - C2191521Aj5.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("music_performance_first_show_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logFirstShowTimeBaseOnEnterDsp", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;)V", "0");
            C2191521Aj5.LIZLLL = true;
        }
    }

    public static void LJJIJL(C2196311Aqo c2196311Aqo) {
        String str;
        String str2;
        String str3;
        C2196321Aqp c2196321Aqp;
        String str4;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("dsp_type", DspType.MINI.getType());
        String str5 = "";
        if (c2196311Aqo == null || (map3 = c2196311Aqo.LJIIIZ) == null || (str = map3.get("scene_name")) == null) {
            str = "";
        }
        eventMapBuilder.appendParam("scene_name", str);
        if (c2196311Aqo == null || (map2 = c2196311Aqo.LJIIIZ) == null || (str2 = map2.get("luckydog_task_id")) == null) {
            str2 = "";
        }
        eventMapBuilder.appendParam("luckydog_task_id", str2);
        if (c2196311Aqo == null || (map = c2196311Aqo.LJIIIZ) == null || (str3 = map.get("cross_task_id")) == null) {
            str3 = "";
        }
        eventMapBuilder.appendParam("cross_task_id", str3);
        if (c2196311Aqo != null && (c2196321Aqp = c2196311Aqo.LIZ) != null && (str4 = c2196321Aqp.LIZ) != null) {
            str5 = str4;
        }
        eventMapBuilder.appendParam("previous_page", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_excitation_icon_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logLunaExcitationIconShow", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;)V", "0");
    }

    public static void LJJJJJL(String url) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(url, "url");
        Lazy lazy = MusicRouteTraceConfig.LIZIZ;
        if (((C2192931AlM) lazy.getValue()).LIZ()) {
            int iNextInt = new SecureRandom().nextInt();
            Integer numValueOf = Integer.valueOf(((C2192931AlM) lazy.getValue()).LIZIZ());
            if (numValueOf.intValue() != 0) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 100;
            }
            if (iNextInt % iIntValue == 0) {
                String simpleName = ActivityStack.getTopActivity().getClass().getSimpleName();
                Observable observableJust = Observable.just(new Throwable("Just For Trace"));
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                RxJavaExtensionKt.LJ(observableJust).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS18S2000000_4(simpleName, url, 1), 35), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(306), 35));
            }
        }
    }

    public static void LJJLIIIJLJLI(StayDspPlayerEvent stayDspPlayerEvent) {
        if (stayDspPlayerEvent == null) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", stayDspPlayerEvent.getEnterFrom());
        eventMapBuilder.appendParam("page", stayDspPlayerEvent.getPage());
        eventMapBuilder.appendParam("page_duration", stayDspPlayerEvent.getPageDuration());
        eventMapBuilder.appendParam("open_method", stayDspPlayerEvent.getOpenMethod());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(stayDspPlayerEvent.getEventName(), eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logStaySubPlayerTime", "(Lcom/ss/android/ugc/aweme/dsp/playpage/event/StayDspPlayerEvent;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LJI(com.ss.android.ugc.aweme.player.player.PageContext r5) {
        /*
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r4 = "dsp"
            if (r5 == 0) goto Ld
            java.lang.String r1 = r5.a
            if (r1 != 0) goto Le
        Ld:
            r1 = r4
        Le:
            java.lang.String r0 = "page"
            r3.put(r0, r1)
            if (r5 == 0) goto L93
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.getPreviousPage()
            if (r0 == 0) goto L35
            java.lang.String r1 = "previous_page"
            r3.put(r1, r0)
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData r0 = r0.getMiniLunaEnterData()
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.a
            if (r0 == 0) goto L35
            r3.put(r1, r0)
        L35:
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L93
            java.lang.String r0 = r0.getEnterFrom()
        L3d:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = ""
            if (r0 == 0) goto L85
            if (r5 == 0) goto L4c
            java.lang.String r0 = r5.a
            if (r0 == 0) goto L4c
            r4 = r0
        L4c:
            java.lang.String r0 = "enter_from"
            r3.put(r0, r4)
            if (r5 == 0) goto L5d
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L5d
            java.lang.String r1 = r0.getEnterMethod()
            if (r1 != 0) goto L5e
        L5d:
            r1 = r2
        L5e:
            java.lang.String r0 = "enter_method"
            r3.put(r0, r1)
            if (r5 == 0) goto L70
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.getSceneName()
            if (r0 == 0) goto L70
            r2 = r0
        L70:
            java.lang.String r0 = "scene_name"
            r3.put(r0, r2)
            if (r5 == 0) goto L84
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L84
            java.util.HashMap r0 = r0.getExtra()
            if (r0 == 0) goto L84
            r3.putAll(r0)
        L84:
            return r3
        L85:
            if (r5 == 0) goto L91
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L91
            java.lang.String r4 = r0.getEnterFrom()
            if (r4 != 0) goto L4c
        L91:
            r4 = r2
            goto L4c
        L93:
            r0 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJI(com.ss.android.ugc.aweme.player.player.PageContext):java.util.HashMap");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIZ(java.lang.String r2) {
        /*
            if (r2 == 0) goto Lb
            int r0 = r2.hashCode()
            java.lang.String r1 = "song"
            switch(r0) {
                case -465765809: goto L6d;
                case -348153923: goto L36;
                case 116765: goto L2b;
                case 3443508: goto L22;
                case 3536149: goto L65;
                case 76843690: goto L17;
                case 592170984: goto Lc;
                case 668214673: goto L5c;
                case 816611170: goto L53;
                case 1704790709: goto L4a;
                case 1957569947: goto L41;
                default: goto Lb;
            }
        Lb:
            return r2
        Lc:
            java.lang.String r0 = "confirm_toast"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r2 = "toast"
            return r2
        L17:
            java.lang.String r0 = "similar_songs"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r2 = "pop_songs"
            return r2
        L22:
            java.lang.String r1 = "play"
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto Lb
            return r1
        L2b:
            java.lang.String r0 = "vip"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r2 = "click_vip"
            return r2
        L36:
            java.lang.String r0 = "playlist_collect"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r2 = "favourite"
            return r2
        L41:
            java.lang.String r0 = "install"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            return r2
        L4a:
            java.lang.String r0 = "right_button"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            return r2
        L53:
            java.lang.String r0 = "playlist_song"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6c
            return r2
        L5c:
            java.lang.String r0 = "confirm_button"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            return r2
        L65:
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L6c
            return r2
        L6c:
            return r1
        L6d:
            java.lang.String r0 = "playlist_guide"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            return r2
        L76:
            java.lang.String r2 = "btn"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJIIIZ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r1.equals("right_button") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if (r1.equals("playlist_song") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if (r1.equals("comment_info") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
    
        if (r1.equals("confirm_button") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        if (r1.equals("confirm_toast") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        if (r1.equals("similar_songs") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006c, code lost:
    
        if (r1.equals("comment_slogan") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r1.equals("song") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007e, code lost:
    
        if (r1.equals("play") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0087, code lost:
    
        if (r1.equals("vip") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0090, code lost:
    
        if (r1.equals("playlist_collect") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a5, code lost:
    
        if (r1.equals("playlist_guide") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
    
        if (r1.equals("comment_like") != false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea LJIIIIZZ(java.lang.String r1) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1678958759: goto Lca;
                case -1656344274: goto Lbf;
                case -1508655510: goto Lb4;
                case -465765809: goto L9f;
                case -419070811: goto L94;
                case -348153923: goto L8a;
                case 116765: goto L81;
                case 3443508: goto L78;
                case 3536149: goto L6f;
                case 64304062: goto L66;
                case 76843690: goto L5d;
                case 93819220: goto L52;
                case 592170984: goto L49;
                case 668214673: goto L40;
                case 795300494: goto L37;
                case 795385207: goto La9;
                case 816611170: goto L2e;
                case 1427818632: goto L23;
                case 1704790709: goto L1a;
                case 1957569947: goto Lf;
                default: goto Lc;
            }
        Lc:
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r0 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea.BLANK
            return r0
        Lf:
            java.lang.String r0 = "install"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r0 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea.INSTALL
            return r0
        L1a:
            java.lang.String r0 = "right_button"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L23:
            java.lang.String r0 = "download"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r0 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea.DOWNLOAD
            return r0
        L2e:
            java.lang.String r0 = "playlist_song"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L37:
            java.lang.String r0 = "comment_info"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L40:
            java.lang.String r0 = "confirm_button"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L49:
            java.lang.String r0 = "confirm_toast"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L52:
            java.lang.String r0 = "blank"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r0 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea.BLANK
            return r0
        L5d:
            java.lang.String r0 = "similar_songs"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L66:
            java.lang.String r0 = "comment_slogan"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L6f:
            java.lang.String r0 = "song"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L78:
            java.lang.String r0 = "play"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L81:
            java.lang.String r0 = "vip"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L8a:
            java.lang.String r0 = "playlist_collect"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        L94:
            java.lang.String r0 = "listen_in_aweme"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r0 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea.LISTEN_IN_AWEME
            return r0
        L9f:
            java.lang.String r0 = "playlist_guide"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb1
            goto Lc
        La9:
            java.lang.String r0 = "comment_like"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
        Lb1:
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r0 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea.CONFIRM
            return r0
        Lb4:
            java.lang.String r0 = "left_button"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r0 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea.CANCEL
            return r0
        Lbf:
            java.lang.String r0 = "confirm_cancel_download"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r0 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea.CONFIRM_CANCEL_DOWNLOAD
            return r0
        Lca:
            java.lang.String r0 = "close_button"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r0 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea.CLOSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJIIIIZZ(java.lang.String):com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea");
    }

    public static HashMap LJ(PageContext pageContext, C2194581Ao1 c2194581Ao1) {
        HashMap<String, String> loggerExtras = c2194581Ao1.getLoggerExtras();
        loggerExtras.putAll(LJI(pageContext));
        return loggerExtras;
    }

    public static void LJIILIIL(PageContext pageContext, SongListInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIILJJIL(LJJLJLI(pageContext), data);
    }

    public static void LJIL(C2194521Anv dataSource, PageContext pageContext) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        HashMap mapLJ = LJ(pageContext, dataSource);
        mapLJ.put("previous_page", LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_favourite_song", mapLJ, "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDspCancelCollectSong", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;)V", "0");
    }

    public static void LJJI(C2194521Anv dataSource, PageContext pageContext) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        HashMap mapLJ = LJ(pageContext, dataSource);
        mapLJ.put("previous_page", LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_song", mapLJ, "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDspCollectSong", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;)V", "0");
    }

    public static void LJIIJJI(FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData, String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) feedAnchorPlaylistVideoCreatePageReportData.LIZ());
        }
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_playlist_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logAnchorCreatePlaylistFinish", "(Lcom/ss/android/ugc/aweme/external/FeedAnchorPlaylistVideoCreatePageReportData;Ljava/lang/String;)V", "0");
    }

    public static void LJIILJJIL(String str, SongListInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("playlist_id", data.getId());
        eventMapBuilder.appendParam("playlist_type", LJJLL(data));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_playlist", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logClickPlaylist", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/apibean/SongListInfo;)V", "0");
    }

    public static void LJIJI(String str, SongListInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("playlist_id", data.getId());
        eventMapBuilder.appendParam("playlist_type", LJJLL(data));
        eventMapBuilder.appendParam("status", !data.isInvalid() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_delete", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDeletePlaylist", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/apibean/SongListInfo;)V", "0");
    }

    public static void LJJLIIIJILLIZJL(PageContext pageContext, SongListInfo songListInfo) {
        String id;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", LJJLJLI(pageContext));
        if (songListInfo != null) {
            id = songListInfo.getId();
        } else {
            id = null;
        }
        eventMapBuilder.appendParam("playlist_id", id);
        eventMapBuilder.appendParam("playlist_type", LJJLL(songListInfo));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_playlist", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logShowPlaylist", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/apibean/SongListInfo;)V", "0");
    }

    public static void LJJLJ(PageContext pageContext, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJLJLI(pageContext));
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_playlist_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logUserPlaylistShow", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LJFF(X.C2194521Anv r4, com.ss.android.ugc.aweme.player.player.PageContext r5) {
        /*
            java.util.HashMap r3 = r4.getLoggerExtras()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r0 = "page"
            java.lang.String r4 = "dsp"
            r2.put(r0, r4)
            if (r5 == 0) goto L70
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L21
            java.lang.String r1 = r0.getPreviousPage()
            if (r1 == 0) goto L21
            java.lang.String r0 = "previous_page"
            r2.put(r0, r1)
        L21:
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.getEnterFrom()
        L29:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L62
            if (r5 == 0) goto L38
            java.lang.String r0 = r5.a
            if (r0 == 0) goto L38
            r4 = r0
        L38:
            java.lang.String r0 = "enter_from"
            r2.put(r0, r4)
            if (r5 == 0) goto L4a
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L4a
            java.lang.String r0 = r0.getEnterMethod()
            if (r0 == 0) goto L4a
            r1 = r0
        L4a:
            java.lang.String r0 = "enter_method"
            r2.put(r0, r1)
            if (r5 == 0) goto L5e
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L5e
            java.util.HashMap r0 = r0.getExtra()
            if (r0 == 0) goto L5e
            r2.putAll(r0)
        L5e:
            r3.putAll(r2)
            return r3
        L62:
            if (r5 == 0) goto L6e
            com.ss.android.ugc.aweme.external.MobParam r0 = r5.c
            if (r0 == 0) goto L6e
            java.lang.String r4 = r0.getEnterFrom()
            if (r4 != 0) goto L38
        L6e:
            r4 = r1
            goto L38
        L70:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJFF(X.1Anv, com.ss.android.ugc.aweme.player.player.PageContext):java.util.HashMap");
    }

    public static String LJIIJ(SongListInfo playlist, boolean z) {
        Intrinsics.checkNotNullParameter(playlist, "playlist");
        String secUid = null;
        if (z) {
            String curSecUserId = AccountProxyService.userService().getCurSecUserId();
            SongListOwnerInfo ownerInfo = playlist.getOwnerInfo();
            if (ownerInfo != null) {
                secUid = ownerInfo.getSecUid();
            }
            if (Intrinsics.areEqual(curSecUserId, secUid)) {
                return "my_create_playlist";
            }
            return "my_collection_playlist";
        }
        MDPageKey mDPageKeyLIZ = C2193161Alj.LIZ();
        if (mDPageKeyLIZ != null) {
            String str = C2191621AjF.LIZJ(mDPageKeyLIZ).LJ;
            SongListOwnerInfo ownerInfo2 = playlist.getOwnerInfo();
            if (ownerInfo2 != null) {
                secUid = ownerInfo2.getSecUid();
            }
            if (Intrinsics.areEqual(str, secUid)) {
                return "others_create_playlist";
            }
            return "others_collection_playlist";
        }
        return "others_collection_playlist";
    }

    public static void LJIILLIIL(String entranceType, PlaylistVideoLogParams playlistVideoLogParams) {
        HashMap<? extends String, ? extends String> map;
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("entrance_type", entranceType);
        if (playlistVideoLogParams != null) {
            map = new HashMap<>();
            String str = playlistVideoLogParams.a;
            if (str != null) {
                map.put("from_item_id", str);
            }
            String str2 = playlistVideoLogParams.b;
            if (str2 != null) {
                map.put("from_playlist_id", str2);
            }
            String str3 = playlistVideoLogParams.c;
            if (str3 != null) {
                map.put("from_author_id", str3);
            }
            String str4 = playlistVideoLogParams.d;
            if (str4 != null) {
                map.put("enter_from", str4);
            }
            String str5 = playlistVideoLogParams.e;
            if (str5 != null) {
                map.put("click_page", str5);
            }
            Integer num = playlistVideoLogParams.f;
            if (num != null) {
                map.put("is_from_shoot_guide", String.valueOf(num.intValue()));
            }
        } else {
            map = null;
        }
        eventMapBuilder.appendParam(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_playlist_shoot_entrance", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logClickPlaylistShootEntrance", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/playlist/videopublishment/PlaylistVideoLogParams;)V", "0");
    }

    public static void LJIJJLI(C2196311Aqo c2196311Aqo, String displayProgress) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(displayProgress, "displayProgress");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c2196311Aqo != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
        }
        if (GuideUseLunaUtils.LJIL(true)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str);
        if (GuideUseLunaUtils.LJIL(true)) {
            str2 = "full_version";
        } else {
            str2 = "download";
        }
        eventMapBuilderNewBuilder.appendParam("banner_type", str2);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C12OC.LIZ(displayProgress, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_download_cancel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDownloadCancelConfirmDialogShow", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Ljava/lang/String;)V", "0");
    }

    public static void LJJIIJ(Type type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (C2191341Ain.LIZIZ == 0) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type.getValue());
        eventMapBuilderNewBuilder.appendParam("duration", SystemClock.uptimeMillis() - C2191341Ain.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("feed_total", SystemClock.uptimeMillis() - C2191341Ain.LIZ);
        eventMapBuilderNewBuilder.appendParam("count", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dsp_perf_feed_entity", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logFeedEntity", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/Type;I)V", "0");
    }

    public static void LJJIZ(C2196311Aqo c2196311Aqo, DiversionDialogTechData diversionDialogTechData) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c2196311Aqo != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
        }
        if (diversionDialogTechData != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) diversionDialogTechData.LIZ());
        }
        eventMapBuilderNewBuilder.appendParam("direct_type", DirectToLunaType.POPUP.getValue());
        if (GuideUseLunaUtils.LJIL(false)) {
            str = "full_version";
        } else {
            str = "download";
        }
        eventMapBuilderNewBuilder.appendParam("banner_type", str);
        String strLJII = LJII();
        if (strLJII != null) {
            eventMapBuilderNewBuilder.appendParam("active_pop_status", strLJII);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_dialog_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logLunaGuideDialogShow", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Lcom/ss/android/ugc/aweme/dsp/luna/DiversionDialogTechData;Ljava/util/HashMap;)V", "0");
    }

    public static void LJJJJ(String issueName, Throwable t2) {
        Intrinsics.checkNotNullParameter(issueName, "issueName");
        Intrinsics.checkNotNullParameter(t2, "t");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("issue_name", issueName);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("throwable_name", t2.getClass().getSimpleName());
        if (t2.getStackTrace().length > 0) {
            eventMapBuilderNewBuilder.appendParam("throwable_from_class", t2.getStackTrace()[0].getClassName());
            String fileName = t2.getStackTrace()[0].getFileName();
            if (fileName == null) {
                fileName = "unknown";
            }
            eventMapBuilderNewBuilder.appendParam("throwable_from_file", fileName);
            eventMapBuilderNewBuilder.appendParam("throwable_from_method", t2.getStackTrace()[0].getMethodName());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("custom_music_chart_issue", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "logMusicChartIssue", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "0");
    }

    public static void LJJLIIIJL(C2192911AlK c2192911AlK, C2192731Al2 c2192731Al2) {
        int iLJIILIIL;
        boolean z;
        String str;
        C2194581Ao1 current;
        DspPlaylist dspPlaylistLJIILIIL;
        C2194581Ao1 current2;
        DspPlaylist dspPlaylistLJIILIIL2;
        int iLJIILIIL2 = -1;
        if (c2192911AlK != null && (current2 = c2192911AlK.getCurrent()) != null && (dspPlaylistLJIILIIL2 = c2192911AlK.LJIILIIL()) != null) {
            iLJIILIIL = dspPlaylistLJIILIIL2.LJIILIIL(current2);
        } else {
            iLJIILIIL = -1;
        }
        if (c2192731Al2 != null && (current = c2192731Al2.getCurrent()) != null && (dspPlaylistLJIILIIL = c2192731Al2.LJIILIIL()) != null) {
            iLJIILIIL2 = dspPlaylistLJIILIIL.LJIILIIL(current);
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("page", "dsp");
        if (c2192911AlK != null && c2192911AlK.LJIJJLI()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("main_player_playing", str);
        if (c2192731Al2 == null || !c2192731Al2.LJIJJLI()) {
            str2 = "0";
        }
        eventMapBuilder.appendParam("second_player_playing", str2);
        eventMapBuilder.appendParam("main_player_playing_index", iLJIILIIL);
        eventMapBuilder.appendParam("second_player_playing_index", iLJIILIIL2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("my_music_exit_info", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logSongIndexWhenExit", "(Lcom/ss/android/ugc/aweme/dsp/playerservice/controller/AbsPlayerController;Lcom/ss/android/ugc/aweme/dsp/playerservice/controller/AbsPlayerController;)V", "0");
    }

    public static void LJJ(PlayMode playMode, C2194521Anv dataSource, PageContext pageContext) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        HashMap mapLJ = LJ(pageContext, dataSource);
        mapLJ.put("mode_status", C2194691AoC.LJFF(playMode));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("play_mode", mapLJ, "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDspChangePlayMode", "(Lcom/ss/android/ugc/aweme/player/queue/PlayMode;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;Lcom/ss/android/ugc/aweme/player/player/PageContext;)V", "0");
    }

    public static void LJJIJ(long j, String str, Bundle bundle) {
        Map<String, String> stringMap;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (bundle != null && (stringMap = PrefetchRequestKt.toStringMap(HunterBulletDelegateKt.LIZ(bundle))) != null) {
            eventMapBuilder.appendParam(stringMap);
        }
        eventMapBuilder.appendParam("stay_time", j);
        eventMapBuilder.appendParam("btn_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("install_unsuccess_page_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logInstallFailClick", "(Landroid/os/Bundle;Ljava/lang/String;J)V", "0");
    }

    public static void LJJIJIIJI(long j, String str, Bundle bundle) {
        Map<String, String> stringMap;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (bundle != null && (stringMap = PrefetchRequestKt.toStringMap(HunterBulletDelegateKt.LIZ(bundle))) != null) {
            eventMapBuilder.appendParam(stringMap);
        }
        eventMapBuilder.appendParam("stay_time", j);
        eventMapBuilder.appendParam("btn_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("install_success_page_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logInstallSuccessClick", "(Landroid/os/Bundle;Ljava/lang/String;J)V", "0");
    }

    public static void LJJJLZIJ(String playlistId, String management, String status) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(management, "management");
        Intrinsics.checkNotNullParameter(status, "status");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilder.appendParam("enter_from", "playlist_detail");
        eventMapBuilder.appendParam("management", management);
        eventMapBuilder.appendParam("status", status);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_manage_finish", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistManageFinish", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIJJ(C2196311Aqo c2196311Aqo, String clickArea, String displayProgress) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(displayProgress, "displayProgress");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_area", clickArea);
        if (c2196311Aqo != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
        }
        if (GuideUseLunaUtils.LJIL(true)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str);
        if (GuideUseLunaUtils.LJIL(true)) {
            str2 = "full_version";
        } else {
            str2 = "download";
        }
        eventMapBuilderNewBuilder.appendParam("banner_type", str2);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C12OC.LIZ(displayProgress, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_download_cancel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDownloadCancelConfirmDialogClick", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJJIJIL(String groupId, String playlistId, String isShootGuide) {
        String str;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(isShootGuide, "isShootGuide");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("is_from_shoot_guide", isShootGuide);
        if (GuideUseLunaUtils.LJIL(false)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("leave_aweme_banner_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logLeaveAwemeBannerShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJJIL(DialogElement type, C2196311Aqo c2196311Aqo, DiversionDialogTechData diversionDialogTechData) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type.getValue());
        if (c2196311Aqo != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
        }
        if (diversionDialogTechData != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) diversionDialogTechData.LIZ());
        }
        eventMapBuilderNewBuilder.appendParam("direct_type", DirectToLunaType.POPUP.getValue());
        if (GuideUseLunaUtils.LJIL(false)) {
            str = "full_version";
        } else {
            str = "download";
        }
        eventMapBuilderNewBuilder.appendParam("banner_type", str);
        String strLJII = LJII();
        if (strLJII != null) {
            eventMapBuilderNewBuilder.appendParam("active_pop_status", strLJII);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_element_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logLunaGuideDialogElementShow", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/DialogElement;Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Lcom/ss/android/ugc/aweme/dsp/luna/DiversionDialogTechData;Ljava/util/HashMap;)V", "0");
    }

    public static void LJJJ(C2196311Aqo c2196311Aqo, DiversionDialogTechData diversionDialogTechData, HashMap map) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c2196311Aqo != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
        }
        if (diversionDialogTechData != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) diversionDialogTechData.LIZ());
        }
        eventMapBuilderNewBuilder.appendParam("direct_type", DirectToLunaType.POPUP.getValue());
        if (GuideUseLunaUtils.LJIL(false)) {
            str = "full_version";
        } else {
            str = "download";
        }
        eventMapBuilderNewBuilder.appendParam("banner_type", str);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        String strLJII = LJII();
        if (strLJII != null) {
            eventMapBuilderNewBuilder.appendParam("active_pop_status", strLJII);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_dialog_user_touch_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logLunaGuideDialogTouch", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Lcom/ss/android/ugc/aweme/dsp/luna/DiversionDialogTechData;Ljava/util/HashMap;)V", "0");
    }

    public static void LJJJJL(String query, String searchId, String searchStatus) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(searchStatus, "searchStatus");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlist_detail");
        eventMapBuilderNewBuilder.appendParam("query", query);
        eventMapBuilderNewBuilder.appendParam("search_method", "input");
        eventMapBuilderNewBuilder.appendParam("search_id", searchId);
        eventMapBuilderNewBuilder.appendParam("request_id", "");
        eventMapBuilderNewBuilder.appendParam("search_status", searchStatus);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_addsong_search_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistAddSongSearchResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009e A[PHI: r0
      0x009e: PHI (r0v11 java.lang.String) = (r0v10 java.lang.String), (r0v23 java.lang.String) binds: [B:21:0x0090, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIII(com.ss.android.ugc.aweme.player.player.PageContext r7, java.lang.String r8, X.C2194581Ao1 r9) {
        /*
            java.lang.String r0 = "pageContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "loadStatus"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.external.MobParam r6 = r7.c
            if (r6 != 0) goto Lf
            return
        Lf:
            if (r9 != 0) goto L12
            return
        L12:
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
            r2 = 0
            if (r0 == 0) goto L7b
            r0 = r9
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r0
            r0.getLunaOriginData()
            java.lang.String r0 = X.C2193201Aln.LIZ(r9)
            if (r0 != 0) goto L9e
            java.lang.String r0 = "Src is luna, but luna src is null"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
        L28:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r5.<init>()
            java.util.HashMap r0 = LJ(r7, r9)
            r5.appendParam(r0)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r6.getPreviousPage()
            r5.appendParam(r1, r0)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = r6.getEnterMethod()
            r5.appendParam(r1, r0)
            long r3 = android.os.SystemClock.uptimeMillis()
            long r0 = r6.getStartTime()
            long r3 = r3 - r0
            java.lang.String r0 = "duration"
            r5.appendParam(r0, r3)
            java.lang.String r0 = "status"
            r5.appendParam(r0, r8)
            java.lang.String r1 = "music_id"
            java.lang.String r0 = r9.getId()
            r5.appendParam(r1, r0)
            java.lang.String r0 = "meta_song_id"
            r5.appendParam(r0, r2)
            java.util.Map r1 = r5.builder()
            java.lang.String r0 = "enter_w_guide_page"
            java.lang.String r2 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r3 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r4 = "logEnterPlayPage"
            java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Ljava/lang/String;Lcom/ss/android/ugc/aweme/player/queue/IDataSource;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        L7b:
            boolean r0 = r9 instanceof X.C2194521Anv
            if (r0 == 0) goto L28
            r0 = r9
            X.1Anv r0 = (X.C2194521Anv) r0
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r0.LIZ
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.musicdsp.SongInfo r0 = r0.getSongInfo()
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.getSongId()
            if (r0 != 0) goto L9e
        L92:
            boolean r0 = r9.getReallyPlayable()
            if (r0 == 0) goto L28
            java.lang.String r0 = "Src is Dsp, but Dsp original src is null"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            goto L28
        L9e:
            r2 = r0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJJIII(com.ss.android.ugc.aweme.player.player.PageContext, java.lang.String, X.1Ao1):void");
    }

    public static void LJJJJI(int i, int i2, int i3, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        eventMapBuilderNewBuilder.appendParam("response_count", i);
        eventMapBuilderNewBuilder.appendParam("response_filtered_count", i2);
        eventMapBuilderNewBuilder.appendParam("request_count", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_feed_loaded", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logMusicFeedLoaded", "(Ljava/lang/String;III)V", "0");
    }

    public static void LJJJJLL(long j, String playlistId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("song_count", j);
        eventMapBuilderNewBuilder.appendParam("is_select_all", Boolean.valueOf(z2));
        eventMapBuilderNewBuilder.appendParam("success", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_batch_add_songs", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistBatchAddSongs", "(Ljava/lang/String;JZZ)V", "0");
    }

    public static void LJJL(String str, boolean z, String str2, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo) {
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_id", str);
        if (z) {
            str3 = "exit";
        } else {
            str3 = "added_playlist";
        }
        eventMapBuilderNewBuilder.appendParam("complete_action", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("select_playlist", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logSelectPlaylistEvent", "(Ljava/lang/String;ZLjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
    }

    public static void LJJJLL(String playlistAuthorId, String playlistId, String previousPage, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(playlistAuthorId, "playlistAuthorId");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", "");
        eventMapBuilderNewBuilder.appendParam("author_id", "");
        eventMapBuilderNewBuilder.appendParam("playlist_author_id", playlistAuthorId);
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        if (z) {
            str = "unfold";
        } else {
            str = "fold";
        }
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_info_fold", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistInfoFold", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }

    public static void LJJLIIIJJIZ(Boolean bool, C2194521Anv c2194521Anv, String str, String str2) {
        String strLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
        if (c2194521Anv != null) {
            if (c2194521Anv instanceof MDLunaDataSource) {
                ((MDLunaDataSource) c2194521Anv).getLunaOriginData();
                strLIZIZ = C2193201Aln.LIZJ(c2194521Anv);
                if (strLIZIZ == null) {
                    EnsureManager.ensureNotReachHere("Src is luna, but luna src is null");
                    strLIZIZ = null;
                }
            } else {
                MDMediaStruct mDMediaStruct = c2194521Anv.LIZ;
                if (mDMediaStruct == null || (strLIZIZ = C2193201Aln.LIZIZ(mDMediaStruct)) == null) {
                    if (c2194521Anv.getReallyPlayable()) {
                        EnsureManager.ensureNotReachHere("Src is Dsp, but Dsp original src is null");
                    }
                    strLIZIZ = null;
                }
            }
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("playlist_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("song_delete", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logSongDelete", "(Ljava/lang/Boolean;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJJIJLIJ(C2196311Aqo c2196311Aqo, DiversionDialogTechData diversionDialogTechData, String str, HashMap map) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c2196311Aqo != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
        }
        if (diversionDialogTechData != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) diversionDialogTechData.LIZ());
        }
        eventMapBuilderNewBuilder.appendParam("direct_type", DirectToLunaType.POPUP.getValue());
        if (GuideUseLunaUtils.LJIL(false)) {
            str2 = "full_version";
        } else {
            str2 = "download";
        }
        eventMapBuilderNewBuilder.appendParam("banner_type", str2);
        eventMapBuilderNewBuilder.appendParam("click_area", str);
        long j = -1;
        if (GuideUseLunaUtils.LIZJ >= 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - GuideUseLunaUtils.LIZJ;
            GuideUseLunaUtils.LIZJ = -1L;
            j = jCurrentTimeMillis;
        }
        eventMapBuilderNewBuilder.appendParam("stay_time", String.valueOf(j));
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        String strLJII = LJII();
        if (strLJII != null) {
            eventMapBuilderNewBuilder.appendParam("active_pop_status", strLJII);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_dismiss", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logLunaGuideDialogDismiss", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Lcom/ss/android/ugc/aweme/dsp/luna/DiversionDialogTechData;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJJJJZI(long j, long j2, String playlistId, long j3, boolean z) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("load_count", j);
        eventMapBuilderNewBuilder.appendParam("song_count", j2);
        eventMapBuilderNewBuilder.appendParam("success", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("duration", j3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_batch_load_songs", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistBatchLoadSongs", "(Ljava/lang/String;JJZJ)V", "0");
    }

    public static void LJIILL(String playlistId, String str, HashMap map, FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData, String str2) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("playlist_id", playlistId);
        if (str != null) {
            eventMapBuilder.appendParam("entrance_type", str);
        }
        if (str2 != null) {
            eventMapBuilder.appendParam("click_page", str2);
        }
        if (map != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        eventMapBuilder.appendParam("unavailable_reason", "available");
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) feedAnchorPlaylistVideoCreatePageReportData.LIZ());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_shoot_pop_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logClickPlaylistCreateVideoByUserEntrance", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lcom/ss/android/ugc/aweme/external/FeedAnchorPlaylistVideoCreatePageReportData;Ljava/lang/String;)V", "0");
    }

    public static void LJJJJLI(String musicId, String metaSongId, String rank, String query, String searchId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        Intrinsics.checkNotNullParameter(rank, "rank");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlist_detail");
        eventMapBuilderNewBuilder.appendParam("music_id", musicId);
        eventMapBuilderNewBuilder.appendParam("meta_song_id", metaSongId);
        eventMapBuilderNewBuilder.appendParam("rank", rank);
        eventMapBuilderNewBuilder.appendParam("query", query);
        eventMapBuilderNewBuilder.appendParam("search_id", searchId);
        eventMapBuilderNewBuilder.appendParam("request_id", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_addsong_search_result_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistAddSongSearchResultClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJJJZ(String playlistId, String str, String previousPage, PlaylistEditDialogClickArea clickArea, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlist_detail");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("click_area", clickArea.getValue());
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistSettingsClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/common/utils/publish/PlaylistEditDialogClickArea;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
    }

    public static void LJJLI(String playlistId, int i, String enterFrom, PublishPlaylistClickArea clickArea, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("num_of_playlist", i);
        eventMapBuilderNewBuilder.appendParam("click_area", clickArea.getValue());
        C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_post_playlist_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logSelectPlaylistPageClickEvent", "(Ljava/lang/String;ILjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/common/utils/publish/PublishPlaylistClickArea;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
    }

    public static void LJJLIIIJJI(String playlistId, String unavailableReason, String str, HashMap map, FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(unavailableReason, "unavailableReason");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("playlist_id", playlistId);
        if (str != null) {
            eventMapBuilder.appendParam("entrance_type", str);
        }
        if (map != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        eventMapBuilder.appendParam("unavailable_reason", unavailableReason);
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) feedAnchorPlaylistVideoCreatePageReportData.LIZ());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_playlist_shoot_entrance", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logShowPlaylistShootEntrance", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lcom/ss/android/ugc/aweme/external/FeedAnchorPlaylistVideoCreatePageReportData;)V", "0");
    }

    public static void LJIIL(SongListInfo songListInfo, String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_type", LJJLL(songListInfo));
        eventMapBuilderNewBuilder.appendParam("playlist_id", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        if (str4 != null) {
            eventMapBuilderNewBuilder.appendParam("enter_method", str4);
        }
        if (str5 != null) {
            eventMapBuilderNewBuilder.appendParam("group_id", str5);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_favourite_playlist", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logCancelCollectPlaylist", "(Lcom/ss/android/ugc/aweme/apibean/SongListInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIJ(SongListInfo songListInfo, String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_type", LJJLL(songListInfo));
        eventMapBuilderNewBuilder.appendParam("playlist_id", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        if (str4 != null) {
            eventMapBuilderNewBuilder.appendParam("enter_method", str4);
        }
        if (str5 != null) {
            eventMapBuilderNewBuilder.appendParam("group_id", str5);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_playlist", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logCollectPlaylist", "(Lcom/ss/android/ugc/aweme/apibean/SongListInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJJJI(TabInfo page, DiversionEntranceParam diversionEntranceParam, MiniLunaEnterData miniLunaEnterData, MiniLunaPage miniLunaPage, MiniLunaSceneName miniLunaSceneName, Map map) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(page, "page");
        String method = null;
        if (miniLunaEnterData != null) {
            str = miniLunaEnterData.a;
            EnterMiniMethod enterMiniMethod = miniLunaEnterData.b;
            if (enterMiniMethod != null) {
                method = enterMiniMethod.getMethod();
            }
            str2 = miniLunaEnterData.c;
            str3 = miniLunaEnterData.d;
            LJJIFFI(page, diversionEntranceParam, str, method, str2, str3, DspType.MINI.getType(), miniLunaPage, miniLunaSceneName, map);
        }
        str = null;
        if (miniLunaEnterData != null) {
            str2 = miniLunaEnterData.c;
            str3 = miniLunaEnterData.d;
        } else {
            str2 = null;
            str3 = null;
        }
        LJJIFFI(page, diversionEntranceParam, str, method, str2, str3, DspType.MINI.getType(), miniLunaPage, miniLunaSceneName, map);
    }

    public static void LJJJJZ(long j, long j2, long j3, long j4, String playlistId, boolean z) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("chunk_count", j);
        eventMapBuilderNewBuilder.appendParam("song_count", j2);
        eventMapBuilderNewBuilder.appendParam("is_select_all", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("duration", j4);
        eventMapBuilderNewBuilder.appendParam("failed_chunk", j3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_batch_delete_songs", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistBatchDeleteSongs", "(Ljava/lang/String;JJJZJ)V", "0");
    }

    public static void LJJJLIIL(String playlistId, String str, String str2, String str3, int i, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("page", str3);
        eventMapBuilderNewBuilder.appendParam("song_count", i);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_edit_return_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistEditReturnClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
    }

    public static void LJIIZILJ(String playlistId, String unavailableReason, String str, HashMap map, FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData, String str2) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(unavailableReason, "unavailableReason");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("playlist_id", playlistId);
        if (str != null) {
            eventMapBuilder.appendParam("entrance_type", str);
        }
        if (map != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        if (str2 != null) {
            eventMapBuilder.appendParam("click_page", str2);
        }
        eventMapBuilder.appendParam("unavailable_reason", unavailableReason);
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) feedAnchorPlaylistVideoCreatePageReportData.LIZ());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_playlist_shoot_entrance", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logClickPlaylistShootEntrance", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lcom/ss/android/ugc/aweme/external/FeedAnchorPlaylistVideoCreatePageReportData;Ljava/lang/String;)V", "0");
    }

    public static void LJJIJIIJIL(String groupId, String playlistId, DirectToLunaActionType actionType, String isShootGuide, Integer num, String str) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(isShootGuide, "isShootGuide");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("type", actionType.getValue());
        eventMapBuilderNewBuilder.appendParam("is_from_shoot_guide", isShootGuide);
        if (num != null) {
            eventMapBuilderNewBuilder.appendParam("status", num.intValue());
        }
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("failure_reason", str);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("leave_aweme_banner_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logLeaveAwemeBannerClick", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaActionType;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    public static void LJJLIIIJLLLLLLLZ(C2196311Aqo c2196311Aqo, String clickArea, int i, String str, String str2, DiversionDialogTechData diversionDialogTechData) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c2196311Aqo != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
        }
        String strLJII = LJII();
        if (strLJII != null) {
            eventMapBuilderNewBuilder.appendParam("active_pop_status", strLJII);
        }
        eventMapBuilderNewBuilder.appendParam("direct_type", DirectToLunaType.POPUP.getValue());
        eventMapBuilderNewBuilder.appendParam("click_area", LJIIIIZZ(clickArea).getValue());
        if (GuideUseLunaUtils.LJIL(false)) {
            str3 = "full_version";
        } else {
            str3 = "download";
        }
        eventMapBuilderNewBuilder.appendParam("banner_type", str3);
        eventMapBuilderNewBuilder.appendParam("pop_style", i);
        if (diversionDialogTechData == null || (str4 = diversionDialogTechData.a) == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("process_id", str4);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("pop_song_type", str);
        }
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("pop_song_id", str2);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logTrackLunaGuideDialogClick", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/luna/DiversionDialogTechData;)V", "0");
    }

    public static void LJJLIIIIJ(String enterFrom, String creationId, String shootPreviousPage, String str, String str2, HashMap map, FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(shootPreviousPage, "shootPreviousPage");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("shoot_way", "my_playlist_shoot_entrance");
        eventMapBuilder.appendParam("creation_id", creationId);
        eventMapBuilder.appendParam("shoot_previous_page", shootPreviousPage);
        if (str != null) {
            eventMapBuilder.appendParam("enter_method", str);
        }
        if (str2 != null) {
            eventMapBuilder.appendParam("playlist_id", str2);
        }
        if (map != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            String str3 = feedAnchorPlaylistVideoCreatePageReportData.a;
            if (str3 != null) {
                eventMapBuilder.appendParam("from_item_id", str3);
            }
            String str4 = feedAnchorPlaylistVideoCreatePageReportData.b;
            if (str4 != null) {
                eventMapBuilder.appendParam("from_playlist_id", str4);
            }
            String str5 = feedAnchorPlaylistVideoCreatePageReportData.c;
            if (str5 != null) {
                eventMapBuilder.appendParam("from_author_id", str5);
            }
        }
        eventMapBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logShoot", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lcom/ss/android/ugc/aweme/external/FeedAnchorPlaylistVideoCreatePageReportData;)V", "0");
    }

    public static void LJJIFFI(TabInfo page, DiversionEntranceParam diversionEntranceParam, String str, String str2, String str3, String str4, String str5, MiniLunaPage miniLunaPage, MiniLunaSceneName miniLunaSceneName, Map map) {
        String eventLoggerName;
        String page2;
        Intrinsics.checkNotNullParameter(page, "page");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page", "dsp");
        if (Intrinsics.areEqual(str5, DspType.MINI.getType())) {
            int i = C2191391Ais.LIZIZ[page.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        eventLoggerName = page.getEventLoggerName();
                    } else {
                        MiniLunaPage.Companion.getClass();
                        eventLoggerName = MiniLunaPage.SINGLE_PLAY_PAGE.getPage();
                    }
                } else {
                    MiniLunaPage.Companion.getClass();
                    eventLoggerName = MiniLunaPage.LIBRARY.getPage();
                }
            } else {
                MiniLunaPage.Companion.getClass();
                eventLoggerName = MiniLunaPage.TRACK_RECOMMEND.getPage();
            }
        } else if (page == TabInfo.DSP_GUESS_LIKE) {
            eventLoggerName = "dsp_recommend";
        } else {
            eventLoggerName = page.getEventLoggerName();
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", eventLoggerName);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_mini_method", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("from_meta_song_id", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("from_item_id", str4);
        eventMapBuilderNewBuilder.appendParamIfNotNull("dsp_type", str5);
        String sceneName = null;
        if (miniLunaPage != null) {
            page2 = miniLunaPage.getPage();
        } else {
            page2 = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("mini_page", page2);
        if (miniLunaSceneName != null) {
            sceneName = miniLunaSceneName.getSceneName();
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("scene_name", sceneName);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZLLL(eventMapBuilderNewBuilder);
        MiniLunaLoggerUtil.LIZIZ(eventMapBuilderNewBuilder, diversionEntranceParam);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dsp_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDspTabShow", "(Lcom/ss/android/ugc/aweme/dsp/TabInfo;Lcom/ss/android/ugc/aweme/external/DiversionEntranceParam;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/luna/MiniLunaPage;Lcom/ss/android/ugc/aweme/dsp/luna/MiniLunaSceneName;Ljava/util/Map;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder, java.lang.Object] */
    public static void LJJIIZ(String playlistId, String str, String str2, String str3, String str4, Integer num, boolean z, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo, FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData, int i) {
        ?? r11 = z;
        if ((i & 64) != 0) {
            r11 = 0;
        }
        if ((i & 128) != 0) {
            publishPlaylistAnchorInfo = null;
        }
        if ((i & 256) != 0) {
            feedAnchorPlaylistVideoCreatePageReportData = null;
        }
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        ?? NewBuilder = EventMapBuilder.newBuilder();
        NewBuilder.appendParam("playlist_id", playlistId);
        NewBuilder.appendParam("enter_method", str);
        NewBuilder.appendParam("is_empty", str2);
        NewBuilder.appendParam("enter_from", str3);
        NewBuilder.appendParam("queue_name", str4);
        NewBuilder.appendParam("add_song_num", num);
        NewBuilder.appendParam("is_create", r11);
        Intrinsics.checkNotNull(NewBuilder);
        C2190321Ah9.LIZ(NewBuilder, publishPlaylistAnchorInfo);
        C2190321Ah9.LIZ(NewBuilder, publishPlaylistAnchorInfo);
        if (feedAnchorPlaylistVideoCreatePageReportData != null) {
            String str5 = feedAnchorPlaylistVideoCreatePageReportData.a;
            if (str5 != null) {
                NewBuilder.appendParam("from_item_id", str5);
            }
            String str6 = feedAnchorPlaylistVideoCreatePageReportData.b;
            if (str6 != null) {
                NewBuilder.appendParam("from_playlist_id", str6);
            }
            String str7 = feedAnchorPlaylistVideoCreatePageReportData.c;
            if (str7 != null) {
                NewBuilder.appendParam("from_author_id", str7);
            }
            Long l = feedAnchorPlaylistVideoCreatePageReportData.f;
            if (l != null) {
                NewBuilder.appendParam("num_of_playlist", String.valueOf(l.longValue()));
            }
            String str8 = feedAnchorPlaylistVideoCreatePageReportData.g;
            if (str8 != null) {
                NewBuilder.appendParam("is_music_target", str8);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("finish_add_song", NewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logFinishAddSong", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;Lcom/ss/android/ugc/aweme/external/FeedAnchorPlaylistVideoCreatePageReportData;)V", "0");
    }

    public static void LJJJJJ(String enterFrom, String enterMethod, String awemeMusicId, String groupId, String playlistId, DirectToLunaType directType, String isShootGuide, Integer num, String str, String str2, int i) {
        String str3;
        if ((i & 128) != 0) {
            num = null;
        }
        if ((i & 256) != 0) {
            str = null;
        }
        if ((i & 512) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(awemeMusicId, "awemeMusicId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(directType, "directType");
        Intrinsics.checkNotNullParameter(isShootGuide, "isShootGuide");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("type", directType.getValue());
        eventMapBuilderNewBuilder.appendParam("music_id", awemeMusicId);
        eventMapBuilderNewBuilder.appendParam("is_from_shoot_guide", isShootGuide);
        if (GuideUseLunaUtils.LJIL(false)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str3);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder);
        if (num != null) {
            num.intValue();
            eventMapBuilderNewBuilder.appendParam("favorite_status", num.toString());
        }
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("create_playlist_video_btn_type", str);
        }
        eventMapBuilderNewBuilder.appendParam("show_source", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_playlist_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logMusicPlaylistButtonShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaType;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJJJJIZL(String enterFrom, String enterMethod, String groupId, String playlistId, DirectToLunaType directType, String isShootGuide, int i, String failureReason, DirectToLunaClickArea directToLunaClickArea, String str, String str2, int i2) {
        String value;
        String value2;
        if ((i2 & 256) != 0) {
            directToLunaClickArea = null;
        }
        if ((i2 & 512) != 0) {
            str = null;
        }
        if ((i2 & 1024) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(directType, "directType");
        Intrinsics.checkNotNullParameter(isShootGuide, "isShootGuide");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        eventMapBuilderNewBuilder.appendParam("playlist_id", playlistId);
        eventMapBuilderNewBuilder.appendParam("type", directType.getValue());
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("failure_reason", failureReason);
        eventMapBuilderNewBuilder.appendParam("is_from_shoot_guide", isShootGuide);
        if (GuideUseLunaUtils.LJIL(false)) {
            if (directToLunaClickArea == null || (value2 = directToLunaClickArea.getValue()) == null) {
                value2 = DirectToLunaClickArea.CONFIRM.getValue();
            }
            eventMapBuilderNewBuilder.appendParam("action_type", value2);
        } else {
            if (directToLunaClickArea == null || (value = directToLunaClickArea.getValue()) == null) {
                value = DirectToLunaClickArea.DOWNLOAD.getValue();
            }
            eventMapBuilderNewBuilder.appendParam("action_type", value);
        }
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("create_playlist_video_btn_type", str);
        }
        eventMapBuilderNewBuilder.appendParam("show_source", str2);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_playlist_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logMusicPlaylistButtonClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaType;Ljava/lang/String;ILjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaClickArea;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJJLIL(String page, String enterFrom, String enterMethod, String musicId, String groupId, String metaSongId, String mvId, String mediaType, String str, String str2, String str3, Integer num, Long l, String str4, String str5, GuideUseLunaDialogScene guideDialogScene, int i, String str6, HashMap map, String str7, int i2) {
        String groupType = str3;
        String audioType = str2;
        HashMap map2 = map;
        String str8 = str4;
        String authorId = str;
        String guideVersion = "";
        if ((i2 & 256) != 0) {
            authorId = "";
        }
        if ((i2 & 512) != 0) {
            audioType = "";
        }
        if ((i2 & 1024) != 0) {
            groupType = "";
        }
        if ((i2 & 8192) != 0) {
            str8 = "";
        }
        if ((i2 & 16384) == 0) {
            guideVersion = str5;
        }
        String str9 = null;
        if ((262144 & i2) != 0) {
            map2 = null;
        }
        if ((i2 & 524288) == 0) {
            str9 = str7;
        }
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(audioType, "audioType");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(guideVersion, "guideVersion");
        Intrinsics.checkNotNullParameter(guideDialogScene, "guideDialogScene");
        C2194691AoC.LJ(page, enterFrom, enterMethod, musicId, groupId, metaSongId, mvId, mediaType, authorId, audioType, groupType, num, l, str8, guideVersion, guideDialogScene, i, str6, map2, str9);
    }
}
