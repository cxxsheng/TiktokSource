package com.ss.android.ugc.aweme.playereventreporter.service;

import X.C20098113dg;
import X.C20098313di;
import X.C20098413dj;
import X.C20098713dm;
import X.C20098813dn;
import X.C20099013dp;
import X.C20112513g0;
import X.C20112613g1;
import X.C20112713g2;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.playereventreporter.callback.UpdateCallback;
import com.ss.android.ugc.aweme.playereventreporter.service.report.IPlayerEventReporter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PlayerReportServiceWrapper implements IPlayerEventReportService {
    public final IPlayerEventReporter LIZIZ = new IPlayerEventReporter() { // from class: X.13gM
        @Override // com.ss.android.ugc.aweme.playereventreporter.service.report.IPlayerEventReporter
        public final void LIZ() {
        }

        @Override // com.ss.android.ugc.aweme.playereventreporter.service.report.IPlayerEventReporter
        public final void LIZJ() {
        }

        @Override // com.ss.android.ugc.aweme.playereventreporter.service.report.IPlayerEventReporter
        public final void LJ(C20098413dj vps) {
            Intrinsics.checkNotNullParameter(vps, "vps");
            C20116613gf c20116613gf = new C20116613gf(0);
            String str = vps.LJI;
            C20116213gb c20116213gb = c20116613gf.LIZ;
            c20116213gb.LIZIZ = str;
            c20116213gb.LIZ = vps.LIZ;
            c20116213gb.LIZJ = vps.LJII;
            c20116213gb.LIZLLL = vps.LJIIIIZZ;
            c20116213gb.LJ = vps.LJIIIZ;
            c20116213gb.LJFF = vps.LJIIJ;
            c20116213gb.LJI = vps.LJIIJJI;
            c20116213gb.LJII = vps.LJIIL;
            String str2 = (String) vps.LJIIZILJ.get("play_sess");
            final C20116213gb c20116213gb2 = c20116613gf.LIZ;
            c20116213gb2.LJIIIZ = str2;
            c20116213gb2.LJIIJ = vps.LJIILLIIL;
            c20116213gb2.LJIIL = null;
            c20116213gb2.LJIIIIZZ = vps.LJIILIIL;
            ExecutorService executorService = C20059413Tx.LIZLLL;
            if (executorService != null) {
                executorService.execute(new Runnable() { // from class: X.13gT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C20116313gc c20116313gc = new C20116313gc();
                        c20116313gc.LIZIZ("enter_from", c20116213gb2.LIZ);
                        c20116313gc.LIZIZ("request_id", c20116213gb2.LIZIZ);
                        c20116313gc.LIZIZ("duration", c20116213gb2.LIZJ);
                        c20116313gc.LIZIZ("is_first", c20116213gb2.LIZLLL);
                        c20116313gc.LIZIZ("group_id", c20116213gb2.LJ);
                        c20116313gc.LIZIZ("is_from_feed_cache", c20116213gb2.LJFF);
                        c20116313gc.LIZIZ("top_activity", c20116213gb2.LJI);
                        c20116313gc.LIZIZ("feed_tab", c20116213gb2.LJII);
                        c20116313gc.LIZIZ("preloader_type", String.valueOf(c20116213gb2.LJIIIIZZ));
                        c20116313gc.LIZIZ("play_sess", c20116213gb2.LJIIIZ);
                        c20116313gc.LIZIZ("access", c20116213gb2.LJIIJ);
                        c20116313gc.LIZ(1, "report_tag");
                        JSONObject jSONObject = new JSONObject(c20116313gc.LIZ);
                        for (String str3 : c20116213gb2.LJIIJJI.keySet()) {
                            jSONObject.put(str3, c20116213gb2.LJIIJJI.get(str3));
                        }
                        IEvent iEventLIZJ = C20059413Tx.LIZJ();
                        if (iEventLIZJ != null) {
                            iEventLIZJ.onEvent("video_request", jSONObject);
                        }
                        if (c20116213gb2.LJIIL != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("video_request", jSONObject);
                            UpdateCallback updateCallback = c20116213gb2.LJIIL;
                            Intrinsics.checkNotNull(updateCallback);
                            updateCallback.update(4, linkedHashMap);
                        }
                    }
                });
            }
        }

        @Override // com.ss.android.ugc.aweme.playereventreporter.service.report.IPlayerEventReporter
        public final void LIZLLL(C20112513g0 vff, VideoInfo videoInfo) {
            String enterFrom;
            Intrinsics.checkNotNullParameter(vff, "vff");
            C20116513ge c20116513ge = new C20116513ge(0);
            if (videoInfo != null) {
                enterFrom = videoInfo.getEnterFrom();
            } else {
                enterFrom = null;
            }
            C20115513gU c20115513gU = c20116513ge.LIZ;
            c20115513gU.LIZ = enterFrom;
            c20115513gU.LIZIZ = vff.LIZ;
            c20115513gU.LIZJ = vff.LIZIZ;
            c20115513gU.LIZLLL = vff.LIZJ;
            c20115513gU.LJ = vff.LIZLLL;
            c20115513gU.LJII = vff.LJI;
            c20115513gU.LJFF = vff.LJ;
            c20115513gU.LJI = vff.LJFF;
            c20115513gU.LJIIIIZZ = null;
            c20115513gU.LJIIIZ = vff.LJII;
            c20115513gU.LJIIJ = vff.LJIIIIZZ;
            c20115513gU.LJIIJJI = vff.LJIIIZ;
            c20115513gU.LJIIL = vff.LJIIJ;
            c20115513gU.LJIILIIL = vff.LJIIJJI;
            c20115513gU.LJIILJJIL = vff.LJIIL;
            c20115513gU.LJIILL = vff.LJIILIIL;
            c20115513gU.LJIILLIIL = vff.LJIILJJIL;
            c20115513gU.LJIIZILJ = vff.LJIILL;
            c20115513gU.LJIJ = vff.LJIILLIIL;
            c20115513gU.LJIJI = vff.LJIIZILJ;
            c20115513gU.LJIJJ = vff.LJIJ;
            c20115513gU.LJIJJLI = vff.LJIJI;
            c20115513gU.LJIL = vff.LJIJJ;
            c20115513gU.LJJ = vff.LJIJJLI;
            c20115513gU.LJJI = null;
            c20115513gU.LJJIFFI = vff.LJIL;
            c20115513gU.LJJII = vff.LJJ;
            c20115513gU.LJJIII = vff.LJJI;
            c20115513gU.LJJIIJ = vff.LJJIFFI;
            c20115513gU.LJJIIJZLJL = vff.LJJII;
            c20115513gU.LJJIIZI = vff.LJJIII;
            c20115513gU.LJJIJ = vff.LJJIIJ;
            String str = (String) vff.LJJIJIL.get("play_sess");
            C20115513gU c20115513gU2 = c20116513ge.LIZ;
            c20115513gU2.LJJIIZ = str;
            c20115513gU2.LJJIJIIJI = vff.LJJIIZI;
            c20115513gU2.LJJIJIIJIL = vff.LJJIJ;
            c20115513gU2.LJJIJIL = vff.LJJIJIIJI;
            c20115513gU2.LJJIJL = vff.LJJIJIIJIL;
            c20115513gU2.LJJIL = null;
            HashMap<String, Object> map = vff.LJJIJIL;
            Intrinsics.checkNotNullParameter(map, "map");
            for (String str2 : map.keySet()) {
                Object obj = map.get(str2);
                if (obj != null) {
                    c20116513ge.LIZ.LJJIJLIJ.put(str2, obj);
                }
            }
            final C20115513gU c20115513gU3 = c20116513ge.LIZ;
            c20115513gU3.getClass();
            if (C20098813dn.LIZ() && C20059413Tx.LIZLLL == null) {
                throw new RuntimeException("SimContext.getExecutor() is null !");
            }
            ExecutorService executorService = C20059413Tx.LIZLLL;
            if (executorService != null) {
                executorService.execute(new Runnable() { // from class: X.13gO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject.put("group_id", c20115513gU3.LIZIZ);
                            jSONObject2.put("group_id", c20115513gU3.LIZIZ);
                            jSONObject.put("access", c20115513gU3.LJIJI);
                            jSONObject.put("enter_from", c20115513gU3.LIZ);
                            jSONObject.put("is_from_feed_cache", c20115513gU3.LJJIJ);
                            jSONObject.put("duration", c20115513gU3.LIZJ);
                            jSONObject.put("pre_cache_size", c20115513gU3.LJIJJLI);
                            jSONObject.put("preload_speed", c20115513gU3.LJIL);
                            jSONObject2.put("is_surfaceview", c20115513gU3.LJIIJJI);
                            jSONObject.put("play_order", c20115513gU3.LJJIFFI);
                            jSONObject.put("is_new_user", c20115513gU3.LJJII);
                            jSONObject.put("play_sess", c20115513gU3.LJJIIZ);
                            jSONObject.put("internet_speed", c20115513gU3.LJFF);
                            jSONObject2.put("internet_speed", c20115513gU3.LJFF);
                            jSONObject.put("codec_name", c20115513gU3.LJIILJJIL);
                            jSONObject.put("hw_failed_reason", c20115513gU3.LJIILL);
                            jSONObject.put("engine_state", c20115513gU3.LJIILLIIL);
                            jSONObject.put("codec_id", c20115513gU3.LJJIII);
                            jSONObject.put("cpu_rate", c20115513gU3.LJIJ);
                            jSONObject.put("video_fps", c20115513gU3.LJIIZILJ);
                            jSONObject.put("is_bytevc1", c20115513gU3.LJJIIJZLJL);
                            jSONObject.put("pt_predictL", c20115513gU3.LJJI);
                            jSONObject.put("video_bitrate", c20115513gU3.LIZLLL);
                            jSONObject.put("inner_type", "is_surfaceview=" + c20115513gU3.LJIIJJI + "&preloader_type=" + c20115513gU3.LJIIL + "&inner_type=" + c20115513gU3.LJJ);
                            jSONObject.put("is_super_resolution", c20115513gU3.LJJIIZI);
                            jSONObject2.put("video_bitrate", c20115513gU3.LIZLLL);
                            jSONObject.put("bitrate_set", c20115513gU3.LJIIIIZZ);
                            jSONObject2.put("bitrate_set", c20115513gU3.LJIIIIZZ);
                            jSONObject.put("play_bitrate", (double) c20115513gU3.LJIIJ);
                            jSONObject2.put("play_bitrate", (double) c20115513gU3.LJIIJ);
                            jSONObject.put("vduration", Float.valueOf(c20115513gU3.LJIIIZ));
                            jSONObject.put("video_quality", c20115513gU3.LJI);
                            jSONObject.put("audio_bitrate", c20115513gU3.LJ);
                            jSONObject.put("audio_quality", c20115513gU3.LJII);
                            jSONObject.put("calc_bitrate", c20115513gU3.LJIILIIL);
                            jSONObject2.put("calc_bitrate", c20115513gU3.LJIILIIL);
                            jSONObject.put("mem_usage", Float.valueOf(c20115513gU3.LJIJJ));
                            jSONObject.put("is_battery_saver", c20115513gU3.LJJIIJ);
                            jSONObject.put("format", c20115513gU3.LJJIJIIJI);
                            jSONObject.put("format", c20115513gU3.LJJIJIIJIL);
                            jSONObject.put("format", c20115513gU3.LJJIJIL);
                            jSONObject.put("format", c20115513gU3.LJJIJL);
                            jSONObject.put("report_tag", 1);
                            for (String str3 : c20115513gU3.LJJIJLIJ.keySet()) {
                                jSONObject.put(str3, c20115513gU3.LJJIJLIJ.get(str3));
                            }
                            if (c20115513gU3.LJJIL != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("external_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                linkedHashMap.put("video_play_quality", jSONObject);
                                UpdateCallback updateCallback = c20115513gU3.LJJIL;
                                Intrinsics.checkNotNull(updateCallback);
                                updateCallback.update(1, linkedHashMap);
                            }
                            C13M4.LIZJ(c20115513gU3.LIZIZ);
                            IEvent iEventLIZJ = C20059413Tx.LIZJ();
                            if (iEventLIZJ != null) {
                                iEventLIZJ.onEvent("video_play_quality", jSONObject);
                            }
                            IMonitor iMonitorLJII = C20059413Tx.LJII();
                            if (iMonitorLJII != null) {
                                iMonitorLJII.monitorCommonLog("aweme_video_bitrate_first_frame_log", jSONObject);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla15.se.ev.VideoPlayFirstFrameEvent$post$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }

        @Override // com.ss.android.ugc.aweme.playereventreporter.service.report.IPlayerEventReporter
        public final void LJI(VideoInfo vi, C20112713g2 vpsi) {
            Intrinsics.checkNotNullParameter(vi, "vi");
            Intrinsics.checkNotNullParameter(vpsi, "vpsi");
            C20116713gg c20116713gg = new C20116713gg(0);
            boolean z = vpsi.LIZLLL;
            C20115013gP c20115013gP = c20116713gg.LIZ;
            c20115013gP.LIZIZ = z;
            c20115013gP.LIZJ = vpsi.LJ;
            c20115013gP.LJJIIJZLJL = null;
            c20115013gP.LJJIIZ = null;
            c20115013gP.LIZLLL = -1;
            c20115013gP.LJFF = vpsi.LIZJ;
            float duration = vi.getDuration();
            C20115013gP c20115013gP2 = c20116713gg.LIZ;
            c20115013gP2.LJ = duration;
            c20115013gP2.LJII = -1L;
            c20115013gP2.LJIIIIZZ = vpsi.LIZ;
            int playOrder = vi.getPlayOrder();
            C20115013gP c20115013gP3 = c20116713gg.LIZ;
            c20115013gP3.LJIIIZ = playOrder;
            c20115013gP3.LJIIJ = 0;
            c20115013gP3.LJIIJJI = -1L;
            Object obj = vpsi.LJI.get("total_net_buffer_count");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            c20116713gg.LIZ.LJIIL = ((Integer) obj).intValue();
            Object obj2 = vpsi.LJI.get("total_net_buffer_time");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj2).longValue();
            C20115013gP c20115013gP4 = c20116713gg.LIZ;
            c20115013gP4.LJIIJJI = jLongValue;
            c20115013gP4.LJJIIJ = null;
            c20116713gg.LIZ.LJIILIIL = vi.getAid();
            c20116713gg.LIZ.LJIILJJIL = vi.getVideoBitrate();
            c20116713gg.LIZ.LJIILL = vi.getAudioBitrate();
            c20116713gg.LIZ.LJI = vi.getAudioQuality();
            c20116713gg.LIZ.LJIILLIIL = vi.getInternetSpeed();
            c20116713gg.LIZ.LJIJ = vi.getCodecName();
            c20116713gg.LIZ.LJIJI = vi.getAccess2();
            c20116713gg.LIZ.LJIJJ = vi.getPtPredictL();
            c20116713gg.LIZ.LJIJJLI = vi.isNewUser();
            c20116713gg.LIZ.LJIL = vi.getCodecId();
            c20116713gg.LIZ.LJJ = vi.isBatterySaver();
            c20116713gg.LIZ.LJJI = vi.isBytevc1();
            String str = (String) vpsi.LJI.get("play_sess");
            C20115013gP c20115013gP5 = c20116713gg.LIZ;
            c20115013gP5.LJJIFFI = str;
            c20115013gP5.LJJII = vpsi.LIZIZ;
            c20115013gP5.LJJIIZI = null;
            c20115013gP5.LJJIII = 1.0f;
            String enterFrom = vi.getEnterFrom();
            final C20115013gP c20115013gP6 = c20116713gg.LIZ;
            c20115013gP6.LIZ = enterFrom;
            c20115013gP6.LJIIZILJ = vpsi.LJFF;
            HashMap<String, Object> map = vpsi.LJI;
            Intrinsics.checkNotNullParameter(map, "map");
            for (String str2 : map.keySet()) {
                Object obj3 = map.get(str2);
                if (obj3 != null) {
                    c20115013gP6.LJJIJ.put(str2, obj3);
                }
            }
            ExecutorService executorService = C20059413Tx.LIZLLL;
            if (executorService != null) {
                executorService.execute(new Runnable() { // from class: X.13gN
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:38:0x0263 A[Catch: all -> 0x036a, TryCatch #0 {all -> 0x036a, blocks: (B:2:0x0000, B:4:0x0123, B:5:0x0128, B:7:0x0141, B:8:0x0143, B:12:0x015c, B:14:0x0165, B:15:0x0178, B:17:0x017e, B:18:0x018f, B:19:0x0194, B:21:0x019a, B:24:0x01b9, B:26:0x01ca, B:27:0x01d5, B:29:0x01db, B:35:0x01ef, B:36:0x01f6, B:37:0x025f, B:56:0x02db, B:58:0x02ef, B:60:0x030a, B:62:0x030e, B:38:0x0263, B:40:0x026b, B:41:0x0272, B:43:0x0278, B:47:0x028b, B:48:0x029a, B:49:0x02a2, B:51:0x02b2, B:53:0x02c6, B:55:0x02cc, B:63:0x031c, B:64:0x032d, B:66:0x0333, B:67:0x0345, B:69:0x0364, B:9:0x014f), top: B:74:0x0000 }] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 887
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20114813gN.run():void");
                    }
                });
            }
        }

        @Override // com.ss.android.ugc.aweme.playereventreporter.service.report.IPlayerEventReporter
        public final void LJFF(int i, VideoInfo videoInfo, C20098713dm vri) {
            int iIntValue;
            ExecutorService executorService;
            Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
            Intrinsics.checkNotNullParameter(vri, "vri");
            C20116813gh c20116813gh = new C20116813gh(0);
            c20116813gh.LIZ.LJI = videoInfo.getRequestId();
            String aid = videoInfo.getAid();
            C20116113ga c20116113ga = c20116813gh.LIZ;
            c20116113ga.LJII = aid;
            c20116113ga.LIZ = i;
            String enterFrom = videoInfo.getEnterFrom();
            C20116113ga c20116113ga2 = c20116813gh.LIZ;
            c20116113ga2.LJFF = enterFrom;
            c20116113ga2.LIZIZ = vri.LIZ;
            c20116813gh.LIZ.LIZJ = videoInfo.getInternetSpeed();
            c20116813gh.LIZ.LIZLLL = videoInfo.getVideoQuality();
            String strIsFirst = videoInfo.isFirst();
            C20116113ga c20116113ga3 = c20116813gh.LIZ;
            c20116113ga3.LJIIIIZZ = strIsFirst;
            c20116113ga3.LJ = vri.LIZIZ;
            c20116813gh.LIZ.LJIIIZ = videoInfo.isFromFeedCache();
            c20116813gh.LIZ.LJIIJ = videoInfo.getTopActivity();
            c20116813gh.LIZ.LJIIJJI = videoInfo.getFeedTab();
            String str = (String) vri.LIZJ.get("play_sess");
            final C20116113ga c20116113ga4 = c20116813gh.LIZ;
            c20116113ga4.LJIIL = str;
            c20116113ga4.LJIILJJIL = null;
            HashMap<String, Object> map = vri.LIZJ;
            Intrinsics.checkNotNullParameter(map, "map");
            for (String str2 : map.keySet()) {
                Object obj = map.get(str2);
                if (obj != null) {
                    c20116113ga4.LJIILIIL.put(str2, obj);
                }
            }
            if (c20116113ga4.LJIILIIL.get("PlayerAbResponseReportLimitExp") == null) {
                iIntValue = 10;
            } else {
                Object obj2 = c20116113ga4.LJIILIIL.get("PlayerAbResponseReportLimitExp");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) obj2).intValue();
            }
            if (C20116113ga.LJIILL < iIntValue && (executorService = C20059413Tx.LIZLLL) != null) {
                executorService.execute(new Runnable() { // from class: X.13gS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C20116313gc c20116313gc = new C20116313gc();
                        c20116313gc.LIZIZ("enter_from", c20116113ga4.LJFF);
                        c20116313gc.LIZIZ("request_id", c20116113ga4.LJI);
                        c20116313gc.LIZ(Integer.valueOf(c20116113ga4.LIZ), "duration");
                        c20116313gc.LIZ(Integer.valueOf(c20116113ga4.LIZIZ), "is_success");
                        c20116313gc.LIZ(Integer.valueOf(c20116113ga4.LIZJ), "internet_speed");
                        c20116313gc.LIZ(Integer.valueOf(c20116113ga4.LIZLLL), "video_quality");
                        c20116313gc.LIZIZ("is_first", c20116113ga4.LJIIIIZZ);
                        c20116313gc.LIZIZ("group_id", c20116113ga4.LJII);
                        c20116313gc.LIZ(Integer.valueOf(c20116113ga4.LJ), "status");
                        c20116313gc.LIZIZ("is_from_feed_cache", c20116113ga4.LJIIIZ);
                        c20116313gc.LIZIZ("top_activity", c20116113ga4.LJIIJ);
                        c20116313gc.LIZIZ("feed_tab", c20116113ga4.LJIIJJI);
                        c20116313gc.LIZIZ("play_sess", c20116113ga4.LJIIL);
                        JSONObject jSONObject = new JSONObject(c20116313gc.LIZ);
                        for (String str3 : c20116113ga4.LJIILIIL.keySet()) {
                            jSONObject.put(str3, c20116113ga4.LJIILIIL.get(str3));
                        }
                        C20059413Tx.LIZJ().onEvent("video_request_response", jSONObject);
                        C20116113ga.LJIILL++;
                        if (c20116113ga4.LJIILJJIL != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("video_request_response", jSONObject);
                            UpdateCallback updateCallback = c20116113ga4.LJIILJJIL;
                            Intrinsics.checkNotNull(updateCallback);
                            updateCallback.update(2, linkedHashMap);
                        }
                    }
                });
            }
        }

        @Override // com.ss.android.ugc.aweme.playereventreporter.service.report.IPlayerEventReporter
        public final void LIZIZ(VideoInfo vi, C20112613g1 vbi, long j, boolean z) {
            Intrinsics.checkNotNullParameter(vi, "vi");
            Intrinsics.checkNotNullParameter(vbi, "vbi");
            C20116413gd c20116413gd = new C20116413gd(0);
            c20116413gd.LIZ.LIZ = z;
            c20116413gd.LIZ.LIZIZ = vi.getRequestId();
            vbi.getClass();
            c20116413gd.LIZ.LIZJ = -1;
            String enterFrom = vi.getEnterFrom();
            C20115613gV c20115613gV = c20116413gd.LIZ;
            c20115613gV.LIZLLL = enterFrom;
            c20115613gV.LJ = j;
            c20115613gV.LJFF = vbi.LIZ;
            c20115613gV.LJI = "resume";
            c20115613gV.LJII = vbi.LJFF;
            c20116413gd.LIZ.LJIIIIZZ = vi.getPlayOrder();
            c20116413gd.LIZ.LJIIIZ = (String) vbi.LJI.get("play_sess");
            int iIsNewUser = vi.isNewUser();
            C20115613gV c20115613gV2 = c20116413gd.LIZ;
            c20115613gV2.LJIIJ = iIsNewUser;
            c20115613gV2.LJIIJJI = vbi.LIZIZ;
            c20115613gV2.LJIIL = -1;
            c20115613gV2.LJIILIIL = -1;
            Float fValueOf = Float.valueOf(vi.getDuration());
            C20115613gV c20115613gV3 = c20116413gd.LIZ;
            c20115613gV3.LJIILJJIL = fValueOf;
            c20115613gV3.LJIILL = Long.valueOf(vbi.LIZJ);
            c20116413gd.LIZ.LJIILLIIL = (int) vi.getVideoBitrate();
            c20116413gd.LIZ.LJIIZILJ = vi.getVideoQuality();
            c20116413gd.LIZ.LJIJ = (int) vi.getAudioBitrate();
            c20116413gd.LIZ.LJIJI = vi.getAudioQuality();
            c20116413gd.LIZ.LJIJJ = vi.getBitRateSet();
            c20116413gd.LIZ.LJIJJLI = vi.isBytevc1();
            c20116413gd.LIZ.LJIL = vi.getInternetSpeed();
            String aid = vi.getAid();
            C20115613gV c20115613gV4 = c20116413gd.LIZ;
            c20115613gV4.LJJ = aid;
            c20115613gV4.LJJI = vbi.LIZLLL;
            c20115613gV4.LJJIFFI = null;
            long videoSize = vi.getVideoSize();
            C20115613gV c20115613gV5 = c20116413gd.LIZ;
            c20115613gV5.LJJII = videoSize;
            c20115613gV5.LJJIII = vbi.LJ;
            int iIsBatterySaver = vi.isBatterySaver();
            final C20115613gV c20115613gV6 = c20116413gd.LIZ;
            c20115613gV6.LJJIIJ = iIsBatterySaver;
            c20115613gV6.LJJIIJZLJL = 0;
            ExecutorService executorService = C20059413Tx.LIZLLL;
            if (executorService != null) {
                executorService.execute(new Runnable() { // from class: X.13gR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        String str2;
                        C20116313gc c20116313gc = new C20116313gc();
                        c20116313gc.LIZIZ("request_id", c20115613gV6.LIZIZ);
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LIZJ), "order");
                        c20116313gc.LIZIZ("enter_from", c20115613gV6.LIZLLL);
                        c20116313gc.LIZ(Long.valueOf(c20115613gV6.LJ), "duration");
                        c20116313gc.LIZ(Long.valueOf(c20115613gV6.LJFF), "position");
                        c20116313gc.LIZIZ("end_type", c20115613gV6.LJI);
                        c20116313gc.LIZIZ("player_type", c20115613gV6.LJII);
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIIIIZZ), "play_order");
                        c20116313gc.LIZIZ("play_sess", c20115613gV6.LJIIIZ);
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIIJ), "is_new_user");
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIIJJI), "is_ad");
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIIL), "is_cache");
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIILIIL), "is_first");
                        c20116313gc.LIZ(c20115613gV6.LJIILJJIL, "video_duration");
                        c20116313gc.LIZ(c20115613gV6.LJIILL, "start_t");
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIILLIIL), "video_bitrate");
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIIZILJ), "video_quality");
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIJ), "audio_bitrate");
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIJI), "audio_quality");
                        c20116313gc.LIZIZ("bitrate_set", c20115613gV6.LJIJJ);
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIJJLI), "isBytevc1");
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJIL), "internet_speed");
                        c20116313gc.LIZ(1, "report_tag");
                        c20116313gc.LIZIZ("group_id", c20115613gV6.LJJ);
                        c20116313gc.LIZ(Long.valueOf(c20115613gV6.LJJII), "video_size");
                        c20116313gc.LIZ(Integer.valueOf(c20115613gV6.LJJIIJZLJL), "is_start");
                        C20115613gV c20115613gV7 = c20115613gV6;
                        if (!c20115613gV7.LIZ) {
                            c20116313gc.LIZ(Integer.valueOf(c20115613gV7.LJJI), "drop_cnt");
                        } else {
                            c20116313gc.LIZIZ("request_info", c20115613gV7.LJJIFFI);
                        }
                        C20115613gV c20115613gV8 = c20115613gV6;
                        if (c20115613gV8.LIZ) {
                            c20116313gc.LIZ(Integer.valueOf(c20115613gV8.LJJIII), "traffic_economy_mode");
                        }
                        C20115613gV c20115613gV9 = c20115613gV6;
                        if (c20115613gV9.LIZ) {
                            c20116313gc.LIZ(Integer.valueOf(c20115613gV9.LJJIIJ), "is_battery_saver");
                        }
                        for (String str3 : c20115613gV6.LJJIIZ.keySet()) {
                            c20116313gc.LIZ(c20115613gV6.LJJIIZ.get(str3), str3);
                        }
                        c20115613gV6.getClass();
                        IMonitor iMonitorLJII = C20059413Tx.LJII();
                        if (iMonitorLJII != null) {
                            if (c20115613gV6.LIZ) {
                                str2 = "aweme_block_bitrate_netspeed_log";
                            } else {
                                str2 = "aweme_block_decoder_log";
                            }
                            iMonitorLJII.monitorCommonLog(str2, new JSONObject(c20116313gc.LIZ));
                        }
                        IEvent iEventLIZJ = C20059413Tx.LIZJ();
                        if (iEventLIZJ != null) {
                            if (c20115613gV6.LIZ) {
                                str = "video_block";
                            } else {
                                str = "video_decoder_block";
                            }
                            iEventLIZJ.onEvent(str, new JSONObject(c20116313gc.LIZ));
                        }
                    }
                });
            }
        }
    };
    public final C20098113dg LIZJ = new C20098113dg();
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;
    public long LJII;

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LIZ(String str, String str2) {
        IPlayerEventReporter iPlayerEventReporter = this.LIZIZ;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LIZIZ(String str, VideoInfo videoInfo) {
        C20098113dg c20098113dg = this.LIZJ;
        if (c20098113dg != null && !TextUtils.isEmpty(str)) {
            C20098313di c20098313di = c20098113dg.LIZIZ;
            if (c20098313di == null) {
                PlayerStateManager playerStateManager = new PlayerStateManager();
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c20098113dg.LIZIZ = new C20098313di(string, str, playerStateManager);
            } else {
                Intrinsics.checkNotNull(c20098313di);
                if (TextUtils.equals(str, c20098313di.LIZIZ)) {
                    C20098313di c20098313di2 = c20098113dg.LIZIZ;
                    Intrinsics.checkNotNull(c20098313di2);
                    c20098313di2.LIZJ.getClass();
                } else if (c20098113dg.LIZ.size() > 0) {
                    int size = c20098113dg.LIZ.size() - 1;
                    while (true) {
                        if (-1 >= size) {
                            break;
                        }
                        C20098313di c20098313di3 = c20098113dg.LIZ.get(size);
                        Intrinsics.checkNotNullExpressionValue(c20098313di3, "get(...)");
                        C20098313di c20098313di4 = c20098313di3;
                        if (TextUtils.equals(c20098313di4.LIZIZ, str)) {
                            c20098313di4.LIZJ.getClass();
                            break;
                        }
                        size--;
                    }
                }
            }
        }
        IPlayerEventReporter iPlayerEventReporter = this.LIZIZ;
        if (iPlayerEventReporter != null) {
            iPlayerEventReporter.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LIZJ(String str, C20112713g2 vpsi) {
        boolean zLIZ;
        RuntimeException runtimeException;
        String str2;
        VideoInfo videoInfoLIZIZ;
        C20098313di c20098313diLIZ;
        Intrinsics.checkNotNullParameter(vpsi, "vpsi");
        try {
            C20098113dg c20098113dg = this.LIZJ;
            if (c20098113dg != null && (c20098313diLIZ = c20098113dg.LIZ(str)) != null) {
                str2 = c20098313diLIZ.LIZ;
            } else {
                str2 = null;
            }
            vpsi.LIZ(str2, "play_sess");
            vpsi.LIZ(Integer.valueOf(this.LJI), "total_net_buffer_count");
            vpsi.LIZ(Long.valueOf(this.LJII), "total_net_buffer_time");
            C20098113dg c20098113dg2 = this.LIZJ;
            if (c20098113dg2 != null && (videoInfoLIZIZ = c20098113dg2.LIZIZ(str)) != null) {
                IPlayerEventReporter iPlayerEventReporter = this.LIZIZ;
                if (iPlayerEventReporter != null) {
                    iPlayerEventReporter.LJI(videoInfoLIZIZ, vpsi);
                }
                C20098113dg c20098113dg3 = this.LIZJ;
                if (c20098113dg3 != null) {
                    c20098113dg3.LJ(str);
                }
            }
        } finally {
            if (zLIZ) {
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LIZLLL(String str, C20098413dj vps) {
        C20098313di c20098313diLIZ;
        Intrinsics.checkNotNullParameter(vps, "vps");
        try {
            String str2 = null;
            if (this.LIZLLL > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZLLL;
                C20099013dp c20099013dp = new C20099013dp(0);
                int i = vps.LJIILJJIL;
                C20098713dm c20098713dm = c20099013dp.LIZ;
                c20098713dm.LIZ = i;
                c20098713dm.LIZIZ = vps.LJIILL;
                LJII(null, (int) jElapsedRealtime, c20098713dm);
                this.LIZLLL = 0L;
            }
            this.LIZLLL = SystemClock.elapsedRealtime();
            C20098113dg c20098113dg = this.LIZJ;
            if (c20098113dg != null) {
                c20098113dg.LJFF(str, vps);
            }
            C20098113dg c20098113dg2 = this.LIZJ;
            if (c20098113dg2 != null && (c20098313diLIZ = c20098113dg2.LIZ(str)) != null) {
                str2 = c20098313diLIZ.LIZ;
            }
            vps.getClass();
            if (str2 != null) {
                vps.LJIIZILJ.put("play_sess", str2);
            }
            IPlayerEventReporter iPlayerEventReporter = this.LIZIZ;
            if (iPlayerEventReporter != null) {
                iPlayerEventReporter.LJ(vps);
            }
            this.LJ = 0L;
            this.LJFF = 0L;
            this.LJI = 0;
            this.LJII = 0L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla15.se.pla16", "rviplst", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            if (C20098813dn.LIZ()) {
                throw new RuntimeException(th);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LJ(String str, C20112513g0 vff) {
        String str2;
        C20098313di c20098313diLIZ;
        Intrinsics.checkNotNullParameter(vff, "vff");
        try {
            C20098113dg c20098113dg = this.LIZJ;
            if (c20098113dg != null) {
                c20098113dg.LIZJ(str, vff);
            }
            C20098113dg c20098113dg2 = this.LIZJ;
            VideoInfo videoInfoLIZIZ = null;
            if (c20098113dg2 != null && (c20098313diLIZ = c20098113dg2.LIZ(str)) != null) {
                str2 = c20098313diLIZ.LIZ;
            } else {
                str2 = null;
            }
            vff.getClass();
            if (str2 != null) {
                vff.LJJIJIL.put("play_sess", str2);
            }
            C20098113dg c20098113dg3 = this.LIZJ;
            if (c20098113dg3 != null) {
                videoInfoLIZIZ = c20098113dg3.LIZIZ(str);
            }
            IPlayerEventReporter iPlayerEventReporter = this.LIZIZ;
            if (iPlayerEventReporter != null) {
                iPlayerEventReporter.LIZLLL(vff, videoInfoLIZIZ);
            }
            if (this.LIZLLL > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZLLL;
                C20099013dp c20099013dp = new C20099013dp(0);
                int i = vff.LJJIIJZLJL;
                C20098713dm c20098713dm = c20099013dp.LIZ;
                c20098713dm.LIZ = i;
                c20098713dm.LIZIZ = vff.LJJIIZ;
                LJII(str, (int) jElapsedRealtime, c20098713dm);
            }
            this.LIZLLL = 0L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla15.se.pla16", "rrenfirfra", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            if (C20098813dn.LIZ()) {
                throw new RuntimeException(th);
            }
        }
    }

    public final void LJII(String str, int i, C20098713dm c20098713dm) {
        boolean zLIZ;
        RuntimeException runtimeException;
        C20098313di c20098313diLIZ;
        VideoInfo videoInfoLIZIZ;
        IPlayerEventReporter iPlayerEventReporter;
        PlayerStateManager playerStateManager;
        try {
            String str2 = null;
            if (TextUtils.isEmpty(str)) {
                C20098113dg c20098113dg = this.LIZJ;
                if (c20098113dg != null) {
                    c20098313diLIZ = c20098113dg.LIZIZ;
                    C20098313di c20098313di = c20098113dg.LIZIZ;
                    if (c20098313di != null && (playerStateManager = c20098313di.LIZJ) != null) {
                        videoInfoLIZIZ = playerStateManager.LIZIZ;
                    }
                } else {
                    c20098313diLIZ = null;
                }
                videoInfoLIZIZ = null;
            } else {
                C20098113dg c20098113dg2 = this.LIZJ;
                if (c20098113dg2 != null) {
                    c20098313diLIZ = c20098113dg2.LIZ(str);
                } else {
                    c20098313diLIZ = null;
                }
                C20098113dg c20098113dg3 = this.LIZJ;
                if (c20098113dg3 != null) {
                    videoInfoLIZIZ = c20098113dg3.LIZIZ(str);
                } else {
                    videoInfoLIZIZ = null;
                }
            }
            if (c20098313diLIZ != null) {
                str2 = c20098313diLIZ.LIZ;
            }
            c20098713dm.getClass();
            if (str2 != null) {
                c20098713dm.LIZJ.put("play_sess", str2);
            }
            if (videoInfoLIZIZ != null && (iPlayerEventReporter = this.LIZIZ) != null) {
                Intrinsics.checkNotNull(videoInfoLIZIZ);
                iPlayerEventReporter.LJFF(i, videoInfoLIZIZ, c20098713dm);
            }
        } finally {
            if (zLIZ) {
            }
        }
    }

    public final void LJI(String str, C20112613g1 c20112613g1, long j, boolean z) {
        String str2;
        C20098313di c20098313diLIZ;
        boolean zLIZ;
        RuntimeException runtimeException;
        IPlayerEventReporter iPlayerEventReporter;
        VideoInfo videoInfoLIZIZ = null;
        if (c20112613g1 != null) {
            try {
                C20098113dg c20098113dg = this.LIZJ;
                if (c20098113dg != null && (c20098313diLIZ = c20098113dg.LIZ(str)) != null) {
                    str2 = c20098313diLIZ.LIZ;
                } else {
                    str2 = null;
                }
                c20112613g1.LIZ(str2, "play_sess");
            } finally {
                if (zLIZ) {
                }
            }
        }
        C20098113dg c20098113dg2 = this.LIZJ;
        if (c20098113dg2 != null) {
            videoInfoLIZIZ = c20098113dg2.LIZIZ(str);
        }
        if (c20112613g1 != null && (iPlayerEventReporter = this.LIZIZ) != null) {
            Intrinsics.checkNotNull(videoInfoLIZIZ);
            iPlayerEventReporter.LIZIZ(videoInfoLIZIZ, c20112613g1, j, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.playereventreporter.service.IPlayerEventReportService
    public final void LJFF(C20112613g1 c20112613g1, String str, boolean z, boolean z2) {
        long j;
        boolean zLIZ;
        RuntimeException runtimeException;
        C20098113dg c20098113dg;
        C20098113dg c20098113dg2;
        if (c20112613g1 != null) {
            j = -1;
        } else {
            j = 0;
        }
        try {
            C20098113dg c20098113dg3 = this.LIZJ;
            if (c20098113dg3 != null) {
                c20098113dg3.LIZLLL(str);
            }
            if (z) {
                if (z2) {
                    this.LJ = SystemClock.elapsedRealtime();
                    this.LJI++;
                    return;
                }
                long j2 = this.LJ;
                if (j2 != 0 || j != 0) {
                    if (j <= 0) {
                        j = j2;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                    this.LJ = 0L;
                    if (jElapsedRealtime >= 0 && (c20098113dg2 = this.LIZJ) != null && c20098113dg2.LIZIZ(str) != null) {
                        LJI(str, c20112613g1, jElapsedRealtime, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z2) {
                this.LJFF = SystemClock.elapsedRealtime();
                return;
            }
            if (this.LJFF != 0) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.LJFF;
                this.LJII += jElapsedRealtime2;
                this.LJFF = 0L;
                if (jElapsedRealtime2 >= 0 && (c20098113dg = this.LIZJ) != null && c20098113dg.LIZIZ(str) != null) {
                    LJI(str, c20112613g1, jElapsedRealtime2, false);
                }
            }
        } finally {
            if (zLIZ) {
            }
        }
    }
}
