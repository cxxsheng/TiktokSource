package com.ss.android.ugc.aweme.familiar;

import X.C2268221DjV;
import X.C701580RXd;
import X.C701690RXo;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class IAVInternalFamiliarUtilImpl implements IAVInternalFamiliarUtil {
    public static volatile IAVInternalFamiliarUtilImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(138));

    public static IAVInternalFamiliarUtilImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (IAVInternalFamiliarUtilImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IAVInternalFamiliarUtilImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil
    public final IFamiliarToolsServiceProxy LIZ() {
        IFamiliarToolsServiceProxy iFamiliarToolsServiceProxy = (IFamiliarToolsServiceProxy) this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(iFamiliarToolsServiceProxy, "<get-_proxy>(...)");
        return iFamiliarToolsServiceProxy;
    }

    @Override // com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil
    public final boolean LJ(List<? extends AVChallenge> list, ChallengeCenter challengeCenter, CommerceModel commerceModel) {
        AVMusic aVMusic;
        AVChallenge aVChallenge;
        ArrayList<AVChallenge> nonRedundantChallenges;
        AVChallenge aVChallenge2;
        if (C701690RXo.LJ().LIZLLL != null || (((aVMusic = C701690RXo.LJ().LIZ) != null && (aVChallenge2 = aVMusic.challenge) != null && aVChallenge2.isCommerce) || ((aVChallenge = C701580RXd.LIZ) != null && aVChallenge.isCommerce))) {
            return true;
        }
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((AVChallenge) it.next()).isCommerce) {
                    return true;
                }
            }
        }
        if (challengeCenter != null && (nonRedundantChallenges = challengeCenter.getNonRedundantChallenges()) != null && !nonRedundantChallenges.isEmpty()) {
            Iterator<AVChallenge> it2 = nonRedundantChallenges.iterator();
            while (it2.hasNext()) {
                if (it2.next().isCommerce) {
                    return true;
                }
            }
        }
        if (!C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(commerceModel)) {
            return true;
        }
        return false;
    }
}
