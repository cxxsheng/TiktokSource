package com.ss.android.ugc.aweme.album.repo.compat;

import X.C1868270ybm;
import X.C1879350yte;
import X.InterfaceC567600M7v;
import X.InterfaceC568000M9j;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DefaultDateTimeFilter implements InterfaceC567600M7v<InterfaceC568000M9j> {
    public static final Lazy<DefaultDateTimeFilter> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(427));
    public final List<C1879350yte> LIZIZ;

    public DefaultDateTimeFilter(List<C1879350yte> denyDate) {
        Intrinsics.checkNotNullParameter(denyDate, "denyDate");
        this.LIZIZ = denyDate;
    }

    @Override // X.InterfaceC567600M7v
    public final boolean LIZ(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        long jMin = Math.min(data.LIZJ() * 1000, data.LIZIZ());
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jMin);
        int i = calendar.get(2) + 1;
        int i2 = calendar.get(5);
        for (C1879350yte c1879350yte : this.LIZIZ) {
            if (c1879350yte.LIZIZ() == i && c1879350yte.LIZ() == i2) {
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("filter item:");
                sb.append(data);
                sb.append(" cause:");
                sb.append(c1879350yte);
                StringBuilderCache.release(sb);
                c1868270ybm.LIZJ();
                return true;
            }
        }
        return false;
    }
}
