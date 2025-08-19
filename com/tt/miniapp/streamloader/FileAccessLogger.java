package com.tt.miniapp.streamloader;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.tt.miniapp.event.Event;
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
public class FileAccessLogger extends ContextService<BdpAppContext> implements Handler.Callback {
    public Set<String> mAccessedFiles;
    public Handler mHandler;
    public List<FileAccessRecord> mRecentAccessedFile;
    public long mStartTime;
    public String mUniqueId;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_tt_miniapp_streamloader_FileAccessLogger_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public static class FileAccessRecord {
        public int index;
        public String name;

        public FileAccessRecord() {
        }

        public JSONObject toJSONObject() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("index", this.index);
            jSONObject.put("name", this.name);
            return jSONObject;
        }
    }

    private void collectAndReport() {
        QmiHandler.removeMessages2(this.mHandler, 5000);
        try {
            if (!this.mRecentAccessedFile.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<FileAccessRecord> it = this.mRecentAccessedFile.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().toJSONObject());
                }
                this.mRecentAccessedFile.clear();
                IAppInfo appInfo = getAppContext().getAppInfo();
                if (appInfo == null) {
                    BdpLogger.e("tma_FileAccessLogger", "AppInfo is null!", new Throwable());
                    return;
                }
                Event.Builder builder = Event.builder("mp_stream_load_files_index", getAppContext(), null, null);
                builder.kv(Constants.APP_ID, appInfo.getAppId());
                builder.kv("version", appInfo.getVersion());
                builder.kv("version_type", appInfo.getVersionType());
                builder.kv("version_code", Long.valueOf(appInfo.getVersionCode()));
                builder.kv("unique_id", this.mUniqueId);
                builder.kv("files", jSONArray.toString());
                builder.flush();
                return;
            }
            BdpLogger.w("tma_FileAccessLogger", "RecentAccessedFile is empty!");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.str11.fil22", "col1andr", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_FileAccessLogger", "collectAndReport", e);
        }
    }

    public void logFileAccess(String str) {
        logFileAccess(str, System.currentTimeMillis());
    }

    public FileAccessLogger(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mStartTime = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID().toString().substring(0, 6));
        sb.append(System.currentTimeMillis());
        this.mUniqueId = StringBuilderCache.release(sb);
        this.mAccessedFiles = new HashSet();
        this.mRecentAccessedFile = new ArrayList();
    }

    public boolean com_tt_miniapp_streamloader_FileAccessLogger_fork_by_async_handleMessage(Message message) {
        int i = message.what;
        if (i == 5000) {
            collectAndReport();
            return true;
        }
        if (i == 5001) {
            String str = (String) message.obj;
            int i2 = message.arg1;
            if (this.mAccessedFiles.contains(str)) {
                return true;
            }
            FileAccessRecord fileAccessRecord = new FileAccessRecord();
            fileAccessRecord.name = str;
            fileAccessRecord.index = i2;
            this.mAccessedFiles.add(str);
            this.mRecentAccessedFile.add(fileAccessRecord);
            if (this.mRecentAccessedFile.size() >= 30) {
                this.mHandler.sendEmptyMessage(5000);
                return true;
            }
            this.mHandler.sendEmptyMessageDelayed(5000, PageSessionHandleDelay.DEFAULT);
            return true;
        }
        return false;
    }

    public void logFileAccess(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("tma_FileAccessLogger", "FileName is null!", new Throwable());
            return;
        }
        if (this.mAccessedFiles.contains(str)) {
            return;
        }
        if (this.mHandler == null) {
            synchronized (this) {
                if (this.mHandler == null) {
                    BdpHandler bdpHandler = new BdpHandler(HandlerThreadUtil.getBackgroundHandlerThread().getLooper(), this);
                    QmiHandler.setName2(bdpHandler, "FileAccessLogger_logFileAccess_mHandler");
                    this.mHandler = bdpHandler;
                }
            }
        }
        this.mHandler.obtainMessage(5001, (int) (j - this.mStartTime), 0, str).sendToTarget();
    }
}
