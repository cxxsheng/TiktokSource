package ms.bd.c;

import android.os.Build;
import ms.bd.c.g1;

/* loaded from: classes41.dex */
public final class x1 implements g1.b {
    public final String[] a() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        if (str != null && str.length() != 0) {
            return new String[]{Build.CPU_ABI, str};
        }
        return new String[]{Build.CPU_ABI};
    }
}
