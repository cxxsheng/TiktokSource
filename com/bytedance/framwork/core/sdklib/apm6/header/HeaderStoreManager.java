package com.bytedance.framwork.core.sdklib.apm6.header;

import X.C444010HMm;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.DiskEnvironmentHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class HeaderStoreManager {

    public static class InnerHolder {
        public static final HeaderStoreManager instance = new HeaderStoreManager();
    }

    public static long getTimeByHeaderId(long j) {
        if (j < 0) {
            return 0L;
        }
        return j >> 16;
    }

    public static HeaderStoreManager getInstance() {
        return InnerHolder.instance;
    }

    public void deleteExpireFile() {
        File headerDirectory = DiskEnvironmentHelper.getHeaderDirectory();
        if (headerDirectory == null) {
            return;
        }
        headerDirectory.listFiles(new FileFilter() { // from class: com.bytedance.framwork.core.sdklib.apm6.header.HeaderStoreManager.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                if (HeaderStoreManager.this.isDelete(file)) {
                    C444010HMm.LIZ(file);
                    return false;
                }
                return false;
            }
        });
    }

    private String getFileName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".bin");
        return StringBuilderCache.release(sb);
    }

    public JSONObject getHeader(String str) {
        byte[] bArrLIZJ;
        File headerDirectory = DiskEnvironmentHelper.getHeaderDirectory();
        if (headerDirectory != null && (bArrLIZJ = C444010HMm.LIZJ(new File(headerDirectory, getFileName(str)))) != null) {
            try {
                return new JSONObject(new String(bArrLIZJ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.he.HeaderStoreManager", "ghea", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public boolean isDelete(File file) {
        try {
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(".bin");
            if (iLastIndexOf == -1) {
                return true;
            }
            String[] strArrSplit = name.substring(0, iLastIndexOf).split("_");
            if (strArrSplit.length < 2) {
                return true;
            }
            if (System.currentTimeMillis() - getTimeByHeaderId(Long.parseLong(strArrSplit[1])) >= 604800000) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.he.HeaderStoreManager", "isDelete", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public void saveHeader(String str, JSONObject jSONObject) {
        File headerDirectory = DiskEnvironmentHelper.getHeaderDirectory();
        if (headerDirectory != null && jSONObject != null) {
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
            try {
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(new File(headerDirectory, getFileName(str))));
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(ByteBuffer.wrap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes()));
            } finally {
                try {
                } finally {
                }
            }
        }
    }
}
