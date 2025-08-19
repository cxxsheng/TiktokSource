package com.ss.android.ugc.aweme.experiment;

import X.C20345614cV;
import X.C20347014cj;
import X.C20347414cn;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.adapter.load.LoadFactoryEnum;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("view_holder_boot_preload_exp")
/* loaded from: classes37.dex */
public final class ViewHolderBootPreloadExp {

    @Group(isDefault = true, value = "默认")
    public static final C20347414cn LIZ = new C20347414cn();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(256));

    public static C20347414cn LIZIZ() {
        return (C20347414cn) LIZIZ.getValue();
    }

    public static List LIZ() {
        int[][] iArrLIZJ = LIZIZ().LIZJ();
        ArrayList arrayList = null;
        if (iArrLIZJ != null) {
            arrayList = new ArrayList();
            for (int[] iArr : iArrLIZJ) {
                if (iArr != null && iArr.length == 2) {
                    int i = iArr[0];
                    C20345614cV c20345614cV = LoadFactoryEnum.Companion;
                    int i2 = iArr[1];
                    c20345614cV.getClass();
                    arrayList.add(new C20347014cj(i, C20345614cV.LIZ(i2)));
                }
            }
        }
        return arrayList;
    }
}
