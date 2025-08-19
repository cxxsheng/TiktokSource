package com.ss.avframework.codec;

import android.media.MediaFormat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public abstract class Chipset {
    public static String TAG = "Clip";

    public abstract void setupQPConfig(MediaFormat mediaFormat, String str);

    public static Chipset create(String str) {
        if (str.startsWith("OMX.hisi.")) {
            return new HisiChipset();
        }
        if (!str.startsWith("OMX.qcom.") && !str.startsWith("c2.qti.")) {
            if (str.startsWith("OMX.Exynos.")) {
                return new ExynosChipset();
            }
            if (!str.startsWith("OMX.MTK.") && !str.startsWith("c2.mtk.")) {
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create Clip instance error. codecName:");
                sb.append(str);
                AVLog.ioe(str2, StringBuilderCache.release(sb));
                return null;
            }
            return new MTKChipset();
        }
        return new QcomChipset();
    }
}
