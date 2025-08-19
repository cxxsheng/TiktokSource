package com.tt.miniapp.msg.file;

import android.system.ErrnoException;
import android.system.Os;
import android.system.StructStat;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class Stats {
    public String filePath;
    public final StructStat stat;

    public long getLastAccessedTime() {
        return this.stat.st_atime;
    }

    public long getLastModifiedTime() {
        return this.stat.st_mtime;
    }

    public int getMode() {
        return this.stat.st_mode;
    }

    public boolean isDirectory() {
        if ((this.stat.st_mode & 61440) == 16384) {
            return true;
        }
        return false;
    }

    public long getSize() {
        if (isDirectory()) {
            return IOUtils.getFileSize(new File(this.filePath));
        }
        return this.stat.st_size;
    }

    public boolean isFile() {
        if ((this.stat.st_mode & 61440) == 32768) {
            return true;
        }
        return false;
    }

    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mode", getMode());
            jSONObject.put("size", getSize());
            jSONObject.put("lastAccessedTime", getLastAccessedTime());
            jSONObject.put("lastModifiedTime", getLastModifiedTime());
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ms.fil.sta48", "tj", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return null;
        }
    }

    public static Stats getFileStats(String str) {
        try {
            return new Stats(Os.stat(str), str);
        } catch (ErrnoException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ms.fil.sta48", "gfista10", "android/system/ErrnoException", ProfileManager.VERSION);
            return null;
        }
    }

    public Stats(StructStat structStat, String str) {
        this.stat = structStat;
        this.filePath = str;
    }
}
