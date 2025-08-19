package com.ss.android.ugc.aweme.storage.impl;

import X.AbstractC2313591FaU;
import X.C1FEY;
import X.C2268221DjV;
import X.C2313961Fb5;
import X.C426950Ghu;
import X.C751650TTs;
import X.C761360Tn1;
import X.InterfaceC1900670zS2;
import com.ss.android.ugc.aweme.storage.constants.StorageType;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AVKtvStorage extends AbstractC2313591FaU {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(170));

    @Override // X.AbstractC2313591FaU
    public final String LJFF() {
        return "ktv";
    }

    @Override // X.AbstractC2313591FaU
    public final StorageType LJ() {
        return StorageType.RESOURCE;
    }

    @Override // X.InterfaceC2221041Bpb
    public final File LIZIZ() {
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        String sKtvVideoDir = C1FEY.LJJIIJZLJL;
        Intrinsics.checkNotNullExpressionValue(sKtvVideoDir, "sKtvVideoDir");
        return fileProvider.getFile(sKtvVideoDir);
    }

    @Override // X.AbstractC2313591FaU
    public final void LIZLLL() {
        for (String str : (List) this.LIZJ.getValue()) {
            InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
            Intrinsics.checkNotNull(str);
            File file = fileProvider.getFile(str);
            if (file.exists()) {
                C2313961Fb5 c2313961Fb5 = new C2313961Fb5(C751650TTs.LIZIZ(), C2268221DjV.LIZ().LIZ().getWhiteListService().LIZIZ(), false, null, 12);
                c2313961Fb5.LJ = true;
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c2313961Fb5);
                c761360Tn1.LIZIZ(file, true);
                c2313961Fb5.LIZIZ();
            }
        }
    }

    @Override // X.AbstractC2313591FaU
    public final long LJII() {
        C426950Ghu c426950Ghu = new C426950Ghu(C751650TTs.LIZIZ(), C2268221DjV.LIZ().LIZ().getWhiteListService().LIZIZ());
        for (String str : (List) this.LIZJ.getValue()) {
            InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
            Intrinsics.checkNotNull(str);
            File file = fileProvider.getFile(str);
            if (file.exists()) {
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c426950Ghu);
                c761360Tn1.LIZIZ(file, true);
            }
        }
        return c426950Ghu.LIZJ;
    }
}
