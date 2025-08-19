package com.bytedance.bdp.app.miniapp.se.favorite;

import X.RunnableC2296701EoL;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.tt.miniapp.offlinezip.OfflineZipFileHelper;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import java.io.File;

/* loaded from: classes46.dex */
public class FavorOfflineResUtil {
    public static volatile boolean LIZ;
    public static volatile File LIZIZ;
    public static volatile File LIZJ;
    public static volatile File LIZLLL;
    public static volatile File LJ;

    public static File getAnimFile() {
        return LIZJ;
    }

    public static File getAnimImagePath() {
        return LIZLLL;
    }

    public static File getShadowFile() {
        return LJ;
    }

    public static void LIZ(Context context) {
        if (LIZIZ != null) {
            return;
        }
        synchronized ("favorite_guide") {
            if (LIZIZ != null) {
                return;
            }
            File moduleDir = OfflineZipFileHelper.INSTANCE.getModuleDir(context, "favorite_guide");
            if (moduleDir.exists() && moduleDir.canRead()) {
                LIZIZ = moduleDir;
                File file = new File(LIZIZ, "lottie_replay_guide.json");
                if (file.exists()) {
                    LIZJ = file;
                }
                File file2 = new File(LIZIZ, "images");
                if (file2.exists()) {
                    LIZLLL = file2;
                }
                File file3 = new File(LIZIZ, "shadow.png");
                if (file3.exists()) {
                    LJ = file3;
                }
            }
        }
    }

    public static boolean checkFiles(Context context) {
        if (!TextUtils.isEmpty(OfflineZipManager.INSTANCE.getSpecifiedOfflineModuleMd5(context, "favorite_guide"))) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("FavoriteOfflineResUtil", "Don't need preload favor offline res");
            }
            LIZ(context);
            return true;
        }
        synchronized ("favorite_guide") {
            if (LIZ) {
                BdpLogger.w("FavoriteOfflineResUtil", "Load offline res repeat");
                return false;
            }
            LIZ = true;
            BdpLogger.i("FavoriteOfflineResUtil", "Loading offline res now");
            BdpPool.execute(BdpTask.TaskType.IO, new RunnableC2296701EoL(context));
            return false;
        }
    }
}
