package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig;

import X.C1724170urM;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class SingleActionbarDataConfig extends BaseActionbarDataConfig {
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final List<String> LJI;

    public final C1724170urM LJ() {
        return (C1724170urM) this.LJ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LIZLLL() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.LIZ
            boolean r0 = r0.isSingleChat()
            r2 = 0
            if (r0 == 0) goto Ldb
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.LIZ
            com.ss.android.ugc.aweme.im.service.model.IMUser r6 = r0.getSingleChatFromUser()
            if (r6 != 0) goto L12
            return r2
        L12:
            java.lang.String r0 = r6.getSecUid()
            r4 = 1
            if (r0 == 0) goto L92
            int r0 = r0.length()
            if (r0 == 0) goto L92
            r0 = 0
        L20:
            r3 = 0
            if (r0 != 0) goto Ld4
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r5 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            java.lang.String r0 = r6.getUid()
            r5.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion.LIZJ(r0)
            if (r0 != 0) goto Ld4
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.LIZ
            boolean r0 = r0.isSingleChat()
            if (r0 == 0) goto L90
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABServiceAcbSceneUnify.LIZ()
            if (r0 == 0) goto L90
            X.0urM r1 = r7.LJ()
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C0FQE.LIZIZ()
            if (r0 == 0) goto L8e
            java.util.List r0 = r0.getRoleIds()
        L4e:
            r1.getClass()
            boolean r0 = X.C1724170urM.LIZLLL(r0)
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.LIZ
            boolean r0 = r0.isFormatChat()
            if (r0 != 0) goto L90
            r2 = 1
        L60:
            X.0urM r1 = r7.LJ()
            java.util.List r0 = r6.getRoleIds()
            r1.getClass()
            boolean r0 = X.C1724170urM.LIZLLL(r0)
            if (r0 != 0) goto Lc5
            if (r2 != 0) goto Lc5
            boolean r0 = r6.isEnterprise()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ActionBar
            java.lang.String r0 = "isSupport isEnterprise"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r3)
            kotlin.Lazy r0 = r7.LIZLLL
            java.lang.Object r0 = r0.getValue()
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImEnterPriseGuestActionBarExp.LIZ()
            return r0
        L8e:
            r0 = r3
            goto L4e
        L90:
            r2 = 0
            goto L60
        L92:
            r0 = 1
            goto L20
        L94:
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C0FQE.LIZIZ()
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = r5.fromUser(r0)
            boolean r0 = r3.isEnterprise()
            if (r0 == 0) goto Lb4
            java.util.List r2 = r3.getRoleIds()
            if (r2 == 0) goto Lb5
            r0 = 1002(0x3ea, double:4.95E-321)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r2.contains(r0)
            if (r0 != r4) goto Lb5
        Lb4:
            return r4
        Lb5:
            java.util.List r2 = r3.getRoleIds()
            if (r2 == 0) goto Lb4
            r0 = 1003(0x3eb, double:4.955E-321)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.contains(r0)
            return r4
        Lc5:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ActionBar
            java.lang.String r0 = "isSupport serviceImDelegate"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r3)
            X.0urM r0 = r7.LJ()
            r0.getClass()
            return r4
        Ld4:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ActionBar
            java.lang.String r0 = "isSupport false isSelf"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r3)
        Ldb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.SingleActionbarDataConfig.LIZLLL():boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleActionbarDataConfig(SessionInfo sessionInfo) {
        super(sessionInfo);
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(305));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(306));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(304));
        this.LJI = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x025f  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1721670unK> LIZ(com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r18, X.C1720070ukk r19) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.SingleActionbarDataConfig.LIZ(com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams, X.0ukk):java.util.List");
    }
}
