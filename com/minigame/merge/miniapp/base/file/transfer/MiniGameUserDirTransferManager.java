package com.minigame.merge.miniapp.base.file.transfer;

import X.C483440Iqp;
import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameUserDirTransferManager {
    public static boolean LIZ;
    public static final ConcurrentHashMap<String, C483440Iqp> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getSharedPreferences(context, "minigame_user_transfer_record").edit().clear().apply();
    }

    public static void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ProcessUtil.isMainProcess(context)) {
            BdpLogger.e("MiniGameUserDirTransferManager", "not main process, not startTransfer and return");
        } else if (LIZ) {
            BdpLogger.i("MiniGameUserDirTransferManager", "preload transfer has started, return");
        } else {
            LIZ = true;
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(context, 362));
        }
    }

    public static boolean LIZIZ(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        File appMglUserDir = PathUtil.getAppMglUserDir(context, appId);
        ConcurrentHashMap<String, C483440Iqp> concurrentHashMap = LIZIZ;
        concurrentHashMap.putIfAbsent(appId, new C483440Iqp(appId, appMglUserDir));
        C483440Iqp c483440Iqp = concurrentHashMap.get(appId);
        if (c483440Iqp != null) {
            c483440Iqp.LIZ(context);
            if (c483440Iqp.LIZJ.get() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }
}
