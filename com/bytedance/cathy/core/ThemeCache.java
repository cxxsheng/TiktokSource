package com.bytedance.cathy.core;

import X.C14RC;
import X.C14RE;
import X.C14RF;
import X.C14RG;
import X.C14RH;
import X.C14RI;
import X.C14RK;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class ThemeCache {
    public static C14RH LIZ;

    public static TypedArray obtainTypedArray(Resources.Theme theme, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        C14RI c14ri;
        if (LIZ != null && C14RK.LIZLLL && (c14ri = (C14RI) ((ConcurrentHashMap) C14RI.LJ).get(theme)) != null) {
            TypedArray typedArray = (TypedArray) ((ConcurrentHashMap) c14ri.LIZLLL).get(new C14RE(iArr, i, i2));
            if (typedArray != null) {
                if (C14RK.LIZ().LIZIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cache hit ");
                    sb.append(C14RC.LIZLLL(i, i2, iArr));
                    String strRelease = StringBuilderCache.release(sb);
                    C14RG c14rg = C14RF.LIZ;
                    if (c14rg != null) {
                        c14rg.LIZ(strRelease, null);
                    }
                }
                return typedArray;
            }
            if (C14RK.LIZ().LIZJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cache miss ");
                sb2.append(C14RC.LIZLLL(i, i2, iArr));
                String strRelease2 = StringBuilderCache.release(sb2);
                C14RG c14rg2 = C14RF.LIZ;
                if (c14rg2 != null) {
                    c14rg2.LIZ(strRelease2, null);
                    return null;
                }
            }
        }
        return null;
    }
}
