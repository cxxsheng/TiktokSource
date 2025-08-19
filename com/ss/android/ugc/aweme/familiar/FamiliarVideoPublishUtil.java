package com.ss.android.ugc.aweme.familiar;

import X.C2255171D8m;
import X.C689210Qtw;
import X.InterfaceC689180Qtt;
import android.app.Activity;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FamiliarVideoPublishUtil implements InterfaceC689180Qtt, IAVInternalFamiliarUtil {
    public static final FamiliarVideoPublishUtil LIZJ = new FamiliarVideoPublishUtil();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(113));
    public final /* synthetic */ InterfaceC689180Qtt LIZ;
    public final /* synthetic */ IAVInternalFamiliarUtil LIZIZ;

    @Override // com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil
    public final IFamiliarToolsServiceProxy LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC689180Qtt
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC689180Qtt
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC689180Qtt
    public final void LIZLLL(Activity activity, Pair<String, String>[] mobParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        this.LIZ.LIZLLL(activity, mobParam);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil
    public final boolean LJ(List<? extends AVChallenge> list, ChallengeCenter challengeCenter, CommerceModel commerceModel) {
        return this.LIZIZ.LJ(list, challengeCenter, commerceModel);
    }

    @Override // X.InterfaceC689180Qtt
    public final void beginSection(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        this.LIZ.beginSection(sectionName);
    }

    @Override // X.InterfaceC689180Qtt
    public final void endSection() {
        this.LIZ.endSection();
    }

    public FamiliarVideoPublishUtil() {
        IAVInternalFamiliarUtil iAVInternalFamiliarUtil = C689210Qtw.LIZ;
        Intrinsics.checkNotNullExpressionValue(iAVInternalFamiliarUtil, "access$getInternalFamiliarUtil$p(...)");
        iAVInternalFamiliarUtil.LIZ().LJFF();
        this.LIZ = C2255171D8m.LIZ;
        this.LIZIZ = iAVInternalFamiliarUtil;
    }
}
