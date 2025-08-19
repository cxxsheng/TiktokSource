package com.bytedance.applog.compress;

import X.C0IE8;
import X.C21662419jP;
import X.C21668519kO;
import X.InterfaceC21662319jO;
import X.InterfaceC21668419kN;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.compression.zstd.ZstdCompress;
import com.bytedance.compression.zstd.ZstdDictCompress;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;

/* loaded from: classes41.dex */
public class CompressManager {
    public static byte[] mDictionary;
    public final Context mContext;
    public final InterfaceC21668419kN mLogger;

    public static void setReportStatsEnabled(boolean z) {
    }

    private int getEncodeType(int i) {
        if (i == 2 && mDictionary == null) {
            return 1;
        }
        return i;
    }

    public static void setZstdDict(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            mDictionary = Arrays.copyOf(bArr, bArr.length);
        }
    }

    public CompressManager(Context context, InterfaceC21668419kN interfaceC21668419kN) {
        this.mContext = context;
        this.mLogger = interfaceC21668419kN == null ? C21668519kO.LJIJJ() : interfaceC21668419kN;
    }

    public byte[] compressUsingGzip(byte[] bArr, C21662419jP c21662419jP) {
        int length;
        if (bArr == null) {
            length = 0;
        } else {
            length = bArr.length;
        }
        c21662419jP.LIZ = length;
        c21662419jP.LIZJ = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrLIZ = C0IE8.LIZ(bArr);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        c21662419jP.LJ = 0;
        c21662419jP.LIZLLL = jCurrentTimeMillis2 - jCurrentTimeMillis;
        c21662419jP.LIZIZ = bArrLIZ.length;
        return bArrLIZ;
    }

    public byte[] compress(byte[] bArr, int i, C21662419jP c21662419jP) {
        int encodeType = getEncodeType(i);
        if (encodeType != 0) {
            if (encodeType == 1 || encodeType == 2) {
                bArr = compressUsingZstd(bArr, c21662419jP, i);
            }
        } else {
            bArr = compressUsingGzip(bArr, c21662419jP);
        }
        if (bArr == null || bArr.length == 0) {
            return compressUsingGzip(bArr, c21662419jP);
        }
        return bArr;
    }

    public byte[] compressUsingZstd(byte[] bArr, C21662419jP c21662419jP, int i) {
        c21662419jP.LIZ = bArr.length;
        c21662419jP.LIZJ = i;
        byte[] bArrCompress = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i == 2 && mDictionary != null) {
                bArrCompress = ZstdCompress.compress(bArr, new ZstdDictCompress(mDictionary, 15));
            } else {
                bArrCompress = ZstdCompress.compress(bArr, 15);
            }
            c21662419jP.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis;
            c21662419jP.LIZIZ = bArrCompress.length;
            c21662419jP.LJ = 0;
            return bArrCompress;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.com11.CompressManager", "compressUsingZstd", "java/lang/Throwable", ProfileManager.VERSION);
            this.mLogger.LJI(14, "compress with zstd failed", th, new Object[0]);
            c21662419jP.LJ = 1;
            return bArrCompress;
        }
    }

    public CompressManager(Context context, String str, InterfaceC21662319jO interfaceC21662319jO, InterfaceC21668419kN interfaceC21668419kN) {
        this(context, interfaceC21668419kN);
    }
}
