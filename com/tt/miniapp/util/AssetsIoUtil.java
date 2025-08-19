package com.tt.miniapp.util;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.TmpBufPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* loaded from: classes4.dex */
public class AssetsIoUtil {
    public static String getFromAssets(Context context, String str) {
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        try {
            try {
                InputStream inputStreamOpen = ResUtils.getResources().getAssets().open(str);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i = inputStreamOpen.read(bArrObtainBytes);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArrObtainBytes, 0, i);
                    } else {
                        return byteArrayOutputStream.toString("UTF-8");
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.uti.ass11", "gfass", "java/lang/Exception", ProfileManager.VERSION);
                if (DebugUtil.DEBUG) {
                    BdpLogger.printStacktrace(e);
                }
                TmpBufPool.recycleBytes(bArrObtainBytes);
                return "";
            }
        } finally {
            TmpBufPool.recycleBytes(bArrObtainBytes);
        }
    }
}
