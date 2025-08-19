package com.ss.android.ugc.aweme.log;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.playerkit.log.IVideoLog;
import com.ss.android.ugc.playerkit.session.SessionManager;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AppVideoLog implements IVideoLog {
    public static final boolean DEBUG = false;
    public static boolean isOpen;

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void printLogInfo(String str, String str2) {
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void printLogInfo(String str, String str2, String str3) {
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void d(String str, String str2) throws JSONException {
        d(str, str2, SessionManager.LJJIIZ.LJI().uri);
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void e(String str, String str2) throws JSONException {
        e(str, str2, SessionManager.LJJIIZ.LJI().uri);
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void i(String str, String str2) throws JSONException {
        i(str, str2, SessionManager.LJJIIZ.LJI().uri);
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void v(String str, String str2) throws JSONException {
        v(str, str2, SessionManager.LJJIIZ.LJI().uri);
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void w(String str, String str2) throws JSONException {
        w(str, str2, SessionManager.LJJIIZ.LJI().uri);
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void d(String str, String str2, String str3) throws JSONException {
        if (!isOpen) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dmt_video_uid", AccountProxyService.userService().getCurUserId());
            jSONObject.put("dmt_video_log_tag", str);
            jSONObject.put("dmt_video_log_type", "Debug");
            jSONObject.put("dmt_video_log_msg", str2);
            if (str3 == null) {
                str3 = SessionManager.LJJIIZ.LJI().uri;
            }
            jSONObject.put("dmt_video_log_vid", str3);
            TerminalMonitor.monitorCommonLog("dmt_video_log", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log.app20", "d", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void e(String str, String str2, String str3) throws JSONException {
        if (!isOpen) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dmt_video_uid", AccountProxyService.userService().getCurUserId());
            jSONObject.put("dmt_video_log_tag", str);
            jSONObject.put("dmt_video_log_type", "Error");
            jSONObject.put("dmt_video_log_msg", str2);
            if (str3 == null) {
                str3 = SessionManager.LJJIIZ.LJI().uri;
            }
            jSONObject.put("dmt_video_log_vid", str3);
            TerminalMonitor.monitorCommonLog("dmt_video_log", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log.app20", "e", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void i(String str, String str2, String str3) throws JSONException {
        if (!isOpen) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dmt_video_uid", AccountProxyService.userService().getCurUserId());
            jSONObject.put("dmt_video_log_tag", str);
            jSONObject.put("dmt_video_log_type", "Info");
            jSONObject.put("dmt_video_log_msg", str2);
            if (str3 == null) {
                str3 = SessionManager.LJJIIZ.LJI().uri;
            }
            jSONObject.put("dmt_video_log_vid", str3);
            TerminalMonitor.monitorCommonLog("dmt_video_log", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log.app20", "i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void v(String str, String str2, String str3) throws JSONException {
        if (!isOpen) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dmt_video_uid", AccountProxyService.userService().getCurUserId());
            jSONObject.put("dmt_video_log_tag", str);
            jSONObject.put("dmt_video_log_type", "Verbose");
            jSONObject.put("dmt_video_log_msg", str2);
            if (str3 == null) {
                str3 = SessionManager.LJJIIZ.LJI().uri;
            }
            jSONObject.put("dmt_video_log_vid", str3);
            TerminalMonitor.monitorCommonLog("dmt_video_log", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log.app20", "v", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.playerkit.log.IVideoLog
    public void w(String str, String str2, String str3) throws JSONException {
        if (!isOpen) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dmt_video_uid", AccountProxyService.userService().getCurUserId());
            jSONObject.put("dmt_video_log_tag", str);
            jSONObject.put("dmt_video_log_type", "Warn");
            jSONObject.put("dmt_video_log_msg", str2);
            if (str3 == null) {
                str3 = SessionManager.LJJIIZ.LJI().uri;
            }
            jSONObject.put("dmt_video_log_vid", str3);
            TerminalMonitor.monitorCommonLog("dmt_video_log", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log.app20", "w", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
