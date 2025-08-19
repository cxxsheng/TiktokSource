package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C14IG;
import X.C281270AtW;
import X.C959270axe;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ml_channel_jx_ug_force_insert")
/* loaded from: classes36.dex */
public final class MLLocalForceInsertExp {
    public static final MLLocalForceInsertExp LIZ = new MLLocalForceInsertExp();

    @Group(isDefault = true, value = "线上对照")
    public static final C959270axe LIZIZ = new C959270axe(false, true);
    public static final Lazy LIZJ;

    public static boolean LIZ() {
        return ((C959270axe) LIZJ.getValue()).LIZIZ();
    }

    static {
        new C959270axe(true, false);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(656));
    }

    public static boolean LIZIZ(String str, String str2) {
        boolean z;
        C281270AtW c281270AtW = MLLocalForceInsertSourceConfig.LIZ;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Iterator<T> it = ((C281270AtW) MLLocalForceInsertSourceConfig.LIZIZ.getValue()).LIZ().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C14IG) next).LIZ(), str2)) {
                    if (next == null) {
                        break;
                    }
                }
            }
            C281270AtW c281270AtW2 = MLLocalForceInsertSourceConfig.LIZ;
            if (str == null && str.length() != 0) {
                for (Object obj : ((C281270AtW) MLLocalForceInsertSourceConfig.LIZIZ.getValue()).LIZ()) {
                    if (Intrinsics.areEqual(((C14IG) obj).LIZJ(), str)) {
                        if (obj == null) {
                            return false;
                        }
                    }
                }
                return false;
            }
        }
        C281270AtW c281270AtW22 = MLLocalForceInsertSourceConfig.LIZ;
        return str == null ? false : false;
        return true;
    }
}
