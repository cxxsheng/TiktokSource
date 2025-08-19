package com.ss.android.ugc.aweme.storage.impl;

import X.AbstractC2313591FaU;
import X.C1FEY;
import X.C2268221DjV;
import X.C2313961Fb5;
import X.C426950Ghu;
import X.C530450KkS;
import X.C751650TTs;
import X.C761360Tn1;
import X.InterfaceC1900670zS2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.storage.constants.StorageType;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AVRemoteConfigStorage extends AbstractC2313591FaU {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(247));

    @Override // X.AbstractC2313591FaU
    public final String LJFF() {
        return "remoteConfigPathList";
    }

    @Override // X.AbstractC2313591FaU
    public final StorageType LJ() {
        return StorageType.RESOURCE;
    }

    @Override // X.InterfaceC2221041Bpb
    public final File LIZIZ() {
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        String sCacheDir = C1FEY.LJIILJJIL;
        Intrinsics.checkNotNullExpressionValue(sCacheDir, "sCacheDir");
        return fileProvider.getFile(sCacheDir);
    }

    @Override // X.AbstractC2313591FaU
    public final long LJII() {
        C426950Ghu c426950Ghu = new C426950Ghu(C751650TTs.LIZIZ(), C2268221DjV.LIZ().LIZ().getWhiteListService().LIZIZ());
        Iterator it = ((List) this.LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            File file = C2268221DjV.LIZ().LIZ().getFileProvider().getFile((String) it.next());
            if (file.exists()) {
                C761360Tn1 c761360Tn1 = new C761360Tn1();
                c761360Tn1.LIZ(c426950Ghu);
                c761360Tn1.LIZIZ(file, true);
            }
        }
        return c426950Ghu.LIZJ;
    }

    @Override // X.AbstractC2313591FaU
    public final void LIZLLL() {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVRemoteConfigStorage.doClean path size:");
        sb.append(((List) this.LIZJ.getValue()).size());
        sb.append(" paths:");
        sb.append(this.LIZJ.getValue());
        ToolsLogUtil.d(c530450KkS, StringBuilderCache.release(sb));
        Iterator it = ((List) this.LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            File file = C2268221DjV.LIZ().LIZ().getFileProvider().getFile((String) it.next());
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
}
