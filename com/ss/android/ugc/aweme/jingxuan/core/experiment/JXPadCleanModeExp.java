package com.ss.android.ugc.aweme.jingxuan.core.experiment;

import X.C781140Udp;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("jx_pad_clean_exp")
/* loaded from: classes13.dex */
public final class JXPadCleanModeExp {

    @Group(isDefault = true, value = "关闭")
    public static final C781140Udp LIZ = new C781140Udp(false, PageSessionHandleDelay.DEFAULT, null);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final long LIZLLL;

    static {
        long jLIZ;
        boolean z = false;
        new C781140Udp(true, PageSessionHandleDelay.DEFAULT, null);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(738));
        LIZIZ = lazy;
        C781140Udp c781140Udp = (C781140Udp) lazy.getValue();
        if (c781140Udp != null && c781140Udp.LIZIZ()) {
            z = true;
        }
        LIZJ = z;
        C781140Udp c781140Udp2 = (C781140Udp) lazy.getValue();
        if (c781140Udp2 != null) {
            jLIZ = c781140Udp2.LIZ();
        } else {
            jLIZ = PageSessionHandleDelay.DEFAULT;
        }
        LIZLLL = jLIZ;
    }

    public static boolean LIZ(String str) {
        List<String> listLIZJ;
        if (!LIZJ || str == null) {
            return false;
        }
        C781140Udp c781140Udp = (C781140Udp) LIZIZ.getValue();
        if (c781140Udp != null && (listLIZJ = c781140Udp.LIZJ()) != null && !listLIZJ.contains(str)) {
            return false;
        }
        return true;
    }
}
