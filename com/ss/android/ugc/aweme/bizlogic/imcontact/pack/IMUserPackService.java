package com.ss.android.ugc.aweme.bizlogic.imcontact.pack;

import X.C380490EpA;
import X.C380960Epv;
import X.C381000Epz;
import X.C381080Eq7;
import X.C381230EqM;
import X.C381260EqP;
import X.C381290EqS;
import X.C381320EqV;
import X.InterfaceC378950Emg;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactUCAndroidSettings;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialrelation.pack.core.PackExecutor;
import com.ss.android.ugc.aweme.socialrelation.pack.mob.UserPackLoadDataMob;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class IMUserPackService {
    public static String LIZ = "";
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(124));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(125));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(NitaOptAB.OPEN_ALL));

    public static List LIZIZ() {
        return (List) LIZIZ.getValue();
    }

    public static C381290EqS LIZ(List list) {
        boolean zContains;
        AFLambdaS304S0000000_8 aFLambdaS304S0000000_8 = AFLambdaS304S0000000_8.get$arr$(126);
        List<InterfaceC378950Emg> listLIZIZ = LIZIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        for (InterfaceC378950Emg interfaceC378950Emg : listLIZIZ) {
            C380490EpA c380490EpALJ = interfaceC378950Emg.LJ();
            if (list == null) {
                zContains = c380490EpALJ.LIZIZ;
            } else {
                zContains = list.contains(interfaceC378950Emg.LIZIZ().getDataType());
            }
            arrayList.add(new C381260EqP(interfaceC378950Emg.LIZIZ(), interfaceC378950Emg.LIZJ(), c380490EpALJ.LIZ, zContains));
        }
        return new C381290EqS(IMContactUCAndroidSettings.LIZ().LIZJ(), arrayList, aFLambdaS304S0000000_8, AFLambdaS360S0000000_8.get$arr$(163));
    }

    public static C381320EqV LIZJ(C380960Epv request) {
        Intrinsics.checkNotNullParameter(request, "request");
        UserPackLoadDataMob userPackLoadDataMob = new UserPackLoadDataMob();
        userPackLoadDataMob.LIZLLL = request.LIZLLL;
        userPackLoadDataMob.LIZJ = !Intrinsics.areEqual(LIZ, AccountProxyService.userService().getCurUserId());
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        LIZ = curUserId;
        C381080Eq7 c381080Eq7 = new C381080Eq7();
        c381080Eq7.LIZ = true;
        c381080Eq7.LIZJ = true;
        C381000Epz c381000Epz = new C381000Epz(request.LIZ, request.LIZIZ, request.LIZJ, request.LIZLLL);
        c381000Epz.LIZLLL = c381080Eq7;
        PackExecutor packExecutor = new PackExecutor((C381290EqS) LIZJ.getValue(), c381000Epz, userPackLoadDataMob);
        if (request.LIZLLL) {
            packExecutor.LIZLLL = new C381230EqM();
        }
        return packExecutor.LIZ(new ALambdaS892S0100000_8(request, 117));
    }
}
