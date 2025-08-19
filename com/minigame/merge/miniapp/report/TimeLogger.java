package com.minigame.merge.miniapp.report;

import X.C0JTV;
import X.C473260IaP;
import X.C482230Ios;
import X.C484670Iso;
import X.C486640Ivz;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TimeLogger extends ContextService<C484670Iso> implements Handler.Callback {
    public int a;
    public final long b;
    public long c;
    public LinkedList<C482230Ios> d;
    public volatile HandlerThread e;
    public volatile BdpHandler f;
    public boolean g;
    public String h;
    public String i;
    public boolean j;
    public int k;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_minigame_merge_miniapp_report_TimeLogger_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public String getLastErrorLog() {
        return this.h;
    }

    public long getStartTimeStamp() {
        return this.b;
    }

    public final boolean LIZIZ() {
        if (this.e != null && ThreadMethodProxy.isAlive(this.e) && this.f != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        BdpLogger.d("TimeLogger", "call stop schedule flush");
        if (LIZIZ()) {
            this.f.sendEmptyMessage(13);
        }
    }

    public void stopScheduleFlush() {
        AppBrandLogger.d("TimeLogger", "call stop schedule flush");
        if (LIZIZ()) {
            this.f.sendEmptyMessage(12);
        }
    }

    public final void start() {
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.e = HandlerThreadUtil.getNewHandlerThread("TimeLogger");
                    BdpHandler bdpHandler = new BdpHandler(this.e.getLooper(), this);
                    QmiHandler.setName2(bdpHandler, "TimeLogger_start_mH");
                    this.f = bdpHandler;
                    this.g = true;
                }
            }
        }
        if (C0JTV.LIZIZ()) {
            AppBrandLogger.d("TimeLogger", "start tiktok");
        }
    }

    public void scheduleFlush() {
        boolean z;
        if (!this.g) {
            start();
        }
        if (LIZIZ()) {
            GameAppInfo gameAppInfo = getAppContext().e;
            if (gameAppInfo != null && gameAppInfo.isGame()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.f.sendMessageDelayed(this.f.obtainMessage(11, 0), 8000L);
                this.f.sendMessageDelayed(this.f.obtainMessage(11, 1), 15000L);
            } else {
                this.f.sendMessageDelayed(this.f.obtainMessage(11, 0), 5000L);
                this.f.sendMessageDelayed(this.f.obtainMessage(11, 1), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
        }
    }

    public TimeLogger(C484670Iso c484670Iso) {
        super(c484670Iso);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.b = jCurrentTimeMillis;
        this.c = jCurrentTimeMillis;
    }

    public void logError(String... strArr) {
        if (!this.g) {
            start();
        }
        if (LIZIZ()) {
            LIZJ(true, strArr);
        }
    }

    public void logTimeDuration(String... strArr) {
        if (!this.g) {
            start();
        }
        if (LIZIZ()) {
            LIZJ(false, strArr);
        }
    }

    public final void LIZLLL(C482230Ios c482230Ios) {
        StringBuilder sb = new StringBuilder();
        for (String str : c482230Ios.LJ) {
            sb.append(" ");
            sb.append(str);
        }
        String str2 = String.format(Locale.getDefault(), "%s %s [% 4d],[% 6d] %s", getAppContext().getUniqueId(), getAppContext().c, Long.valueOf(c482230Ios.LIZJ), Long.valueOf(c482230Ios.LIZLLL), sb.toString());
        if (c482230Ios.LIZ) {
            BdpLogger.e("TimeLogger", str2);
        } else {
            BdpLogger.i("TimeLogger", str2);
        }
    }

    public boolean com_minigame_merge_miniapp_report_TimeLogger_fork_by_async_handleMessage(Message message) throws JSONException {
        LinkedList<C482230Ios> linkedList;
        String str;
        int i = message.what;
        if (i == 10) {
            C482230Ios c482230Ios = (C482230Ios) message.obj;
            LIZLLL(c482230Ios);
            int i2 = this.k;
            if (i2 <= 200 && !this.j) {
                this.k = i2 + 1;
                if (this.d == null) {
                    this.d = new LinkedList<>();
                }
                this.d.addLast(c482230Ios);
                if (c482230Ios.LIZ) {
                    LIZ("flush_error");
                }
            }
            if (c482230Ios.LIZ) {
                this.h = c482230Ios.LIZ();
                return true;
            }
            this.i = c482230Ios.LIZ();
            return true;
        }
        if (i == 11) {
            AppBrandLogger.d("TimeLogger", "schedule flush");
            if (!this.j) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j = jCurrentTimeMillis2 - this.c;
                this.c = jCurrentTimeMillis2;
                C482230Ios c482230Ios2 = new C482230Ios(false, jCurrentTimeMillis, j, System.currentTimeMillis() - this.b, new String[]{"TimeLogger_OvertimeFlush"});
                LIZLLL(c482230Ios2);
                if (this.d == null) {
                    this.d = new LinkedList<>();
                }
                this.d.addLast(c482230Ios2);
                if (((Integer) message.obj).intValue() == 0) {
                    str = "flush_overtime_0";
                } else {
                    str = "flush_overtime_1";
                }
                LIZ(str);
            }
            return true;
        }
        if (i == 12) {
            if (!TextUtils.isEmpty(this.h)) {
                LIZ("flush_flaw");
            } else {
                LinkedList<C482230Ios> linkedList2 = this.d;
                if (linkedList2 != null) {
                    linkedList2.clear();
                }
            }
            QmiHandler.removeMessages2(this.f, 11);
            this.j = true;
            return true;
        }
        if (i != 13) {
            return false;
        }
        if (!TextUtils.isEmpty(this.i) || ((linkedList = this.d) != null && !linkedList.isEmpty())) {
            LIZ("flush_flaw");
        }
        QmiHandler.removeCallbacksAndMessages2(this.f, null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    public final void LIZ(String str) throws JSONException {
        String string;
        C482230Ios c482230IosPollFirst;
        Object obj;
        String[] strArr;
        String string2;
        LinkedList<C482230Ios> linkedList = this.d;
        if (linkedList != null && !linkedList.isEmpty()) {
            LinkedList<C482230Ios> linkedList2 = this.d;
            if (linkedList2 == null || linkedList2.isEmpty()) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder();
                while (!linkedList2.isEmpty()) {
                    c482230IosPollFirst = linkedList2.pollFirst();
                    if (c482230IosPollFirst != 0 && (strArr = c482230IosPollFirst.LJ) != null && strArr.length > 0) {
                        String str2 = strArr[0];
                        if (strArr.length <= 1) {
                            string2 = "";
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            for (int i = 1; i < c482230IosPollFirst.LJ.length; i++) {
                                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                sb2.append(c482230IosPollFirst.LJ[i]);
                            }
                            string2 = sb2.toString();
                        }
                        String strReplaceAll = string2.replaceAll("\\n", "<br/>");
                        String str3 = new SimpleDateFormat("MM-dd HH:mm:ss:SS", Locale.getDefault()).format(Long.valueOf(c482230IosPollFirst.LIZIZ));
                        Locale locale = Locale.getDefault();
                        int i2 = this.a;
                        this.a = i2 + 1;
                        sb.append(String.format(locale, "%s,%d,%d,%d,%d,%s%s\n", str3, Integer.valueOf(i2), Integer.valueOf(c482230IosPollFirst.LIZ ? 1 : 0), Long.valueOf(c482230IosPollFirst.LIZJ), Long.valueOf(c482230IosPollFirst.LIZLLL), str2, strReplaceAll));
                    }
                }
                string = sb.toString();
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                c482230IosPollFirst = str;
                jSONObject.put("logContent", string);
                jSONObject2.put("_param_for_special", "micro_game");
                jSONObject2.put("flushReason", c482230IosPollFirst);
                if (!TextUtils.isEmpty(this.h)) {
                    jSONObject2.put("lastError", this.h);
                }
                if (!TextUtils.isEmpty(this.i)) {
                    jSONObject2.put("lastMsg", this.i);
                }
                jSONObject2.put("progress", ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).getLaunchProgress());
                obj = c482230IosPollFirst;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.TimeLogger", "mpLog", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("TimeLogger", "", e);
                obj = c482230IosPollFirst;
            }
            C486640Ivz.LIZ(getAppContext(), null, "mp_launch_loggers", jSONObject2, null, jSONObject);
            C473260IaP c473260IaP = new C473260IaP("mp_time_logger", getAppContext(), null, null);
            for (Map.Entry<String, Long> entry : ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).getDurationForOpen().entrySet()) {
                c473260IaP.LIZIZ(entry.getValue(), entry.getKey());
            }
            c473260IaP.LIZ.kv("flushReason", obj);
            c473260IaP.LIZ.kv("lastError", this.h);
            c473260IaP.LIZ.kv("lastMsg", this.i);
            c473260IaP.LIZ.kv("progress", Integer.valueOf(((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).getLaunchProgress()));
            c473260IaP.LIZ();
        }
        AppBrandLogger.flush();
    }

    public final void LIZJ(boolean z, String[] strArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j = jCurrentTimeMillis2 - this.c;
        this.c = jCurrentTimeMillis2;
        this.f.obtainMessage(10, new C482230Ios(z, jCurrentTimeMillis, j, System.currentTimeMillis() - this.b, strArr)).sendToTarget();
    }
}
