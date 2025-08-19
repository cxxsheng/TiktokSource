package com.bytedance.framwork.core.sdklib.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.SDKContext;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class DebugHelper {
    public static MappedByteBuffer sMappedByteBuffer;

    public static synchronized void addSeqNum(JSONObject jSONObject) {
        try {
            synchronized (SDKMonitor.class) {
                String curProcessName = ToolUtils.getCurProcessName(SDKContext.getContext());
                if (sMappedByteBuffer == null) {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(SDKContext.getContext());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sdk_");
                    sb.append(curProcessName);
                    sb.append("_seq_num.txt");
                    File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
                    boolean zExists = file.exists();
                    if (!zExists) {
                        file.createNewFile();
                    }
                    MappedByteBuffer map = new RandomAccessFile(file, "rws").getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, 8L);
                    sMappedByteBuffer = map;
                    if (!zExists) {
                        map.putLong(0, 0L);
                    }
                }
                long j = sMappedByteBuffer.getLong(0);
                jSONObject.put("seq_no", j);
                jSONObject.put("process_name", curProcessName);
                sMappedByteBuffer.putLong(0, j + 1);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.uti.DebugHelper", "addSeqNum", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
