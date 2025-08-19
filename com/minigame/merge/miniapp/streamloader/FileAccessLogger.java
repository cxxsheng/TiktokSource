package com.minigame.merge.miniapp.streamloader;

import X.C473260IaP;
import X.C480880Imh;
import X.C484670Iso;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class FileAccessLogger extends ContextService<C484670Iso> implements Handler.Callback {
    public final long a;
    public final String b;
    public final Set<String> c;
    public final List<C480880Imh> d;
    public BdpHandler e;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_minigame_merge_miniapp_streamloader_FileAccessLogger_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void logFileAccess(String str) {
        logFileAccess(str, System.currentTimeMillis());
    }

    public FileAccessLogger(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.a = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID().toString().substring(0, 6));
        sb.append(System.currentTimeMillis());
        this.b = StringBuilderCache.release(sb);
        this.c = new HashSet();
        this.d = new ArrayList();
    }

    public boolean com_minigame_merge_miniapp_streamloader_FileAccessLogger_fork_by_async_handleMessage(Message message) throws JSONException {
        int i = message.what;
        if (i == 5000) {
            QmiHandler.removeMessages2(this.e, 5000);
            try {
                if (!((ArrayList) this.d).isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = ((ArrayList) this.d).iterator();
                    while (it.hasNext()) {
                        C480880Imh c480880Imh = (C480880Imh) it.next();
                        c480880Imh.getClass();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("index", c480880Imh.LIZ);
                        jSONObject.put("name", c480880Imh.LIZIZ);
                        jSONArray.put(jSONObject);
                    }
                    ((ArrayList) this.d).clear();
                    GameAppInfo gameAppInfo = getAppContext().e;
                    if (gameAppInfo == null) {
                        AppBrandLogger.e("tmg_FileAccessLogger", "AppInfo is null!", new Throwable());
                        return true;
                    }
                    C473260IaP c473260IaP = new C473260IaP("mp_stream_load_files_index", getAppContext(), null, null);
                    c473260IaP.LIZ.kv(Constants.APP_ID, gameAppInfo.getAppId());
                    c473260IaP.LIZ.kv("version", gameAppInfo.getVersion());
                    c473260IaP.LIZ.kv("version_type", gameAppInfo.getVersionType());
                    c473260IaP.LIZ.kv("version_code", Long.valueOf(gameAppInfo.getVersionCode()));
                    c473260IaP.LIZ.kv("unique_id", this.b);
                    c473260IaP.LIZ.kv("files", jSONArray.toString());
                    c473260IaP.LIZ();
                    return true;
                }
                AppBrandLogger.w("tmg_FileAccessLogger", "RecentAccessedFile is empty!");
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.str11.fil22", "col1andr", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("tmg_FileAccessLogger", "collectAndReport", e);
                return true;
            }
        }
        if (i != 5001) {
            return false;
        }
        String str = (String) message.obj;
        int i2 = message.arg1;
        if (((HashSet) this.c).contains(str)) {
            return true;
        }
        C480880Imh c480880Imh2 = new C480880Imh();
        c480880Imh2.LIZIZ = str;
        c480880Imh2.LIZ = i2;
        ((HashSet) this.c).add(str);
        ((ArrayList) this.d).add(c480880Imh2);
        if (((ArrayList) this.d).size() >= 30) {
            this.e.sendEmptyMessage(5000);
            return true;
        }
        this.e.sendEmptyMessageDelayed(5000, PageSessionHandleDelay.DEFAULT);
        return true;
    }

    public void logFileAccess(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            AppBrandLogger.e("tmg_FileAccessLogger", "FileName is null!", new Throwable());
            return;
        }
        if (((HashSet) this.c).contains(str)) {
            return;
        }
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    BdpHandler bdpHandler = new BdpHandler(HandlerThreadUtil.getBackgroundHandlerThread().getLooper(), this);
                    QmiHandler.setName2(bdpHandler, "FileAccessLogger_logFileAccess_mHandler");
                    this.e = bdpHandler;
                }
            }
        }
        this.e.obtainMessage(5001, (int) (j - this.a), 0, str).sendToTarget();
    }
}
