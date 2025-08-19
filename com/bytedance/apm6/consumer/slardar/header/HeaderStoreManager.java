package com.bytedance.apm6.consumer.slardar.header;

import X.C1284320jPv;
import X.C444010HMm;
import com.GlobalProxyLancet;
import com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper;
import com.bytedance.common.profilesdk.ProfileManager;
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
    public File directory;
    public volatile boolean initialized;

    public static class InnerHolder {
        public static final HeaderStoreManager instance = new HeaderStoreManager();
    }

    public static HeaderStoreManager getInstance() {
        return InnerHolder.instance;
    }

    public void deleteExpireFile() {
        initialize();
        File file = this.directory;
        if (file == null) {
            return;
        }
        file.listFiles(new FileFilter() { // from class: com.bytedance.apm6.consumer.slardar.header.HeaderStoreManager.1
            /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
            @Override // java.io.FileFilter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public boolean accept(java.io.File r7) {
                /*
                    r6 = this;
                    r5 = 0
                    java.lang.String r2 = r7.getName()     // Catch: java.lang.Throwable -> L27
                    java.lang.String r0 = ".bin"
                    int r1 = r2.lastIndexOf(r0)     // Catch: java.lang.Throwable -> L27
                    r0 = -1
                    if (r1 == r0) goto L33
                    java.lang.String r0 = r2.substring(r5, r1)     // Catch: java.lang.Throwable -> L27
                    long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L27
                    long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L27
                    long r0 = com.bytedance.apm6.consumer.slardar.header.HeaderUtils.getTimeByHeaderId(r0)     // Catch: java.lang.Throwable -> L27
                    long r3 = r3 - r0
                    r1 = 604800000(0x240c8400, double:2.988109026E-315)
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 < 0) goto L4b
                    goto L33
                L27:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.apm6.con37.slardar.he.HeaderStoreManager$1"
                    java.lang.String r0 = "accept"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L33:
                    boolean r0 = X.C1284350jPy.LIZ()
                    if (r0 == 0) goto L48
                    java.lang.String r2 = com.bytedance.apm6.consumer.slardar.Constants.TAG
                    java.lang.String r1 = "deleteExpireHeader:"
                    java.lang.String r0 = r7.getName()
                    java.lang.String r0 = O.O.C(r1, r0)
                    X.C1284320jPv.LIZ(r2, r0)
                L48:
                    X.C444010HMm.LIZ(r7)
                L4b:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm6.consumer.slardar.header.HeaderStoreManager.AnonymousClass1.accept(java.io.File):boolean");
            }
        });
    }

    private synchronized void initialize() {
        File file;
        if (this.initialized) {
            return;
        }
        try {
            file = new File(DiskEnvironmentHelper.getWorkingDirectory(), "header");
            this.directory = file;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.he.HeaderStoreManager", "ini", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("header store init error ");
            sb.append(th.toString());
            C1284320jPv.LIZIZ("APM", StringBuilderCache.release(sb));
        }
        if (!file.exists()) {
            this.directory.mkdirs();
            this.initialized = true;
            return;
        } else {
            this.initialized = true;
            return;
        }
    }

    private String getFileName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".bin");
        return StringBuilderCache.release(sb);
    }

    public HeaderInfo getHeaderInfo(String str) {
        byte[] bArrLIZJ;
        initialize();
        if (this.directory == null || (bArrLIZJ = C444010HMm.LIZJ(new File(this.directory, getFileName(str)))) == null) {
            return null;
        }
        return HeaderUtils.deserialize(bArrLIZJ);
    }

    public void saveHeaderInfo(String str, HeaderInfo headerInfo) {
        JSONObject jSONObjectSerialize;
        initialize();
        if (this.directory == null || (jSONObjectSerialize = HeaderUtils.serialize(headerInfo)) == null) {
            return;
        }
        FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
        try {
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(new File(this.directory, getFileName(str))));
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(ByteBuffer.wrap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSerialize).getBytes()));
        } finally {
            try {
            } finally {
            }
        }
    }
}
