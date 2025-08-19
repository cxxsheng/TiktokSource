package com.ss.android.ttve.mediacodec;

import X.C1765120vvP;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class TEMediaCodecResourceManager {
    public static int sMaxCodecBlocksSize;
    public static int sUsedCodecBlocksSize;
    public static List<Integer> sMediaCodecInstance = new ArrayList();
    public static int sSafeLimitSize = 2304000;
    public static volatile boolean sHWEncoderStateIsBeforeRunning = false;
    public static volatile boolean sExistHWEncoder = false;

    public static synchronized int getUsedCodecBlocksSize() {
        return sUsedCodecBlocksSize;
    }

    public static int getAvailableCodecSize() {
        int maxCodecBlocksSize;
        if (!VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue() || (maxCodecBlocksSize = getMaxCodecBlocksSize()) <= 0) {
            return -1;
        }
        return maxCodecBlocksSize - sUsedCodecBlocksSize;
    }

    public static int getReuseDecoderType() {
        if (Build.MODEL.toLowerCase().contains("nth-an00")) {
            return 1;
        }
        return 0;
    }

    public static synchronized void resetCodecBlocksSize() {
        sUsedCodecBlocksSize = 0;
        sMaxCodecBlocksSize = 0;
        sMediaCodecInstance.clear();
        C1765120vvP.LIZ("TEMediaCodecResourceManager", "resetCodecBlocksSize");
    }

    public static synchronized int getMaxCodecBlocksSize() {
        if (sMaxCodecBlocksSize == 0) {
            sMaxCodecBlocksSize = TEMediaCodecDecoder.getMaxBlocksSizePerSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sMaxCodecBlocksSize: ");
            sb.append(sMaxCodecBlocksSize);
            C1765120vvP.LJI("TEMediaCodecResourceManager", StringBuilderCache.release(sb));
        }
        return sMaxCodecBlocksSize;
    }

    public static synchronized int canUseHardwareDecoder(int i) {
        int i2 = 0;
        if (!VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue()) {
            return -1;
        }
        if (sMaxCodecBlocksSize == 0) {
            sMaxCodecBlocksSize = TEMediaCodecDecoder.getMaxBlocksSizePerSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sMaxCodecBlocksSize: ");
            sb.append(sMaxCodecBlocksSize);
            C1765120vvP.LJI("TEMediaCodecResourceManager", StringBuilderCache.release(sb));
        }
        int i3 = sMaxCodecBlocksSize;
        if (i3 <= 0) {
            return -1;
        }
        if (sUsedCodecBlocksSize + i > i3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can't use hw decoder, sMaxCodecBlocksSize:");
            sb2.append(sMaxCodecBlocksSize);
            sb2.append(", sUsedCodecBlocksSize:");
            sb2.append(sUsedCodecBlocksSize);
            sb2.append(", blocksSize:");
            sb2.append(i);
            C1765120vvP.LJIIIIZZ("TEMediaCodecResourceManager", StringBuilderCache.release(sb2));
        } else {
            i2 = 1;
        }
        return i2;
    }

    public static synchronized void freeCodecBlocksSize(int i, int i2) {
        if (!sMediaCodecInstance.contains(Integer.valueOf(i2))) {
            return;
        }
        sUsedCodecBlocksSize -= i;
        sMediaCodecInstance.remove(Integer.valueOf(i2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("freeCodecBlocksSize blocksSize: ");
        sb.append(i);
        sb.append(", sUsedCodecBlocksSize: ");
        sb.append(sUsedCodecBlocksSize);
        sb.append(", ");
        sb.append(i2);
        C1765120vvP.LIZ("TEMediaCodecResourceManager", StringBuilderCache.release(sb));
        if (sUsedCodecBlocksSize < 0) {
            C1765120vvP.LJIIIIZZ("TEMediaCodecResourceManager", "freeCodecBlocksSize sUsedCodecBlocksSize < 0");
            sUsedCodecBlocksSize = 0;
        }
    }

    public static synchronized boolean tryUseCodecBlocksSize(int i, int i2) {
        if (sMaxCodecBlocksSize == 0) {
            sMaxCodecBlocksSize = TEMediaCodecDecoder.getMaxBlocksSizePerSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sMaxCodecBlocksSize: ");
            sb.append(sMaxCodecBlocksSize);
            C1765120vvP.LJI("TEMediaCodecResourceManager", StringBuilderCache.release(sb));
        }
        if (sMaxCodecBlocksSize == -1) {
            return true;
        }
        if (sMediaCodecInstance.contains(Integer.valueOf(i2))) {
            return true;
        }
        int i3 = sUsedCodecBlocksSize;
        if (i3 + i > sMaxCodecBlocksSize) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sUsedCodecBlocksSize + blocksSize > sMaxCodecBlocksSize, sUsedCodecBlocksSize: ");
            sb2.append(sUsedCodecBlocksSize);
            sb2.append(", blocksSize:");
            sb2.append(i);
            C1765120vvP.LJIIIIZZ("TEMediaCodecResourceManager", StringBuilderCache.release(sb2));
            return false;
        }
        sUsedCodecBlocksSize = i3 + i;
        sMediaCodecInstance.add(Integer.valueOf(i2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("tryUseCodecBlocksSize success blocksSize: ");
        sb3.append(i);
        sb3.append(", sUsedCodecBlocksSize: ");
        sb3.append(sUsedCodecBlocksSize);
        sb3.append(", ");
        sb3.append(i2);
        C1765120vvP.LIZ("TEMediaCodecResourceManager", StringBuilderCache.release(sb3));
        return true;
    }

    public static synchronized boolean checkCanFastImport(int i, int i2, int i3) {
        if (sMaxCodecBlocksSize == 0) {
            sMaxCodecBlocksSize = TEMediaCodecDecoder.getMaxBlocksSizePerSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sMaxCodecBlocksSize: ");
            sb.append(sMaxCodecBlocksSize);
            C1765120vvP.LJI("TEMediaCodecResourceManager", StringBuilderCache.release(sb));
        }
        int i4 = sMaxCodecBlocksSize;
        if (i4 == -1) {
            return true;
        }
        int i5 = sUsedCodecBlocksSize;
        int i6 = i * i2 * i3;
        if (i5 + i6 > i4) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkCanFastImport is false, sUsedCodecBlocksSize: ");
            sb2.append(sUsedCodecBlocksSize);
            sb2.append(", width: ");
            sb2.append(i);
            sb2.append(", height: ");
            sb2.append(i2);
            sb2.append(", fps: ");
            sb2.append(i3);
            C1765120vvP.LIZ("TEMediaCodecResourceManager", StringBuilderCache.release(sb2));
            return false;
        }
        if (i5 > 0) {
            int i7 = sSafeLimitSize;
            if (i4 - i7 > 0 && i5 + i6 > i4 - i7) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("checkCanFastImport is false, sUsedCodecBlocksSize: ");
                sb3.append(sUsedCodecBlocksSize);
                sb3.append(", width: ");
                sb3.append(i);
                sb3.append(", height: ");
                sb3.append(i2);
                sb3.append(", fps: ");
                sb3.append(i3);
                C1765120vvP.LIZ("TEMediaCodecResourceManager", StringBuilderCache.release(sb3));
                return false;
            }
        }
        C1765120vvP.LIZ("TEMediaCodecResourceManager", "checkCanFastImport is true");
        return true;
    }
}
