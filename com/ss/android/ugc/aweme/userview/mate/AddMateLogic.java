package com.ss.android.ugc.aweme.userview.mate;

import X.AbstractC19374310kE;
import X.C103Q;
import X.C19345910fe;
import X.C19360110hw;
import X.C19366110iu;
import X.C19367810jB;
import X.C19368510jI;
import X.C1DCZ;
import X.InterfaceC1406270mac;
import X.InterfaceC19368210jF;
import X.InterfaceC19371010jh;
import Y.AObjectS91S0200000_38;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AddMateLogic extends AbstractC19374310kE<C19366110iu, C19360110hw, C19345910fe> implements InterfaceC19371010jh {
    public final InterfaceC19368210jF LJFF;
    public final String LJI;

    @Override // X.InterfaceC19371010jh
    public final InterfaceC19368210jF LJI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC19374610kH
    public final void onCreate() {
        RelationLog.i(this.LJI, "onCreate called");
        C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(this.LIZ.LIZIZ, "mate_button_component"), new ALambdaS922S0100000_38(this, 976));
    }

    @Override // X.InterfaceC19374610kH
    public final void LIZIZ(InterfaceC1406270mac interfaceC1406270mac) {
        User user;
        String uid;
        C19360110hw c19360110hw = (C19360110hw) interfaceC1406270mac;
        String str = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind called with data: ");
        sb.append(c19360110hw);
        RelationLog.i(str, StringBuilderCache.release(sb));
        LJIIIIZZ(new ALambdaS511S0200000_38(c19360110hw, this, 166));
        CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
        if (closeFriendsRelationService.LIZLLL() && (user = c19360110hw.LIZ) != null && (uid = user.getUid()) != null) {
            String str2 = this.LJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Observing single close friend for uid: ");
            sb2.append(uid);
            RelationLog.i(str2, StringBuilderCache.release(sb2));
            closeFriendsRelationService.u8(uid).e3(this.LIZ.LIZIZ, new AObjectS91S0200000_38(this, c19360110hw, 9));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.userview.mate.AddMateStateType LJIIIZ(X.C19360110hw r6) {
        /*
            r5 = this;
            java.lang.String r2 = r5.LJI
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "calculateState called with data: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.utils.RelationLog.i(r2, r0)
            java.lang.String r2 = r5.LJI
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "shouldShowCfType called with data: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.utils.RelationLog.i(r2, r0)
            com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService r0 = com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ
            boolean r0 = r0.LIZLLL()
            r1 = 1
            if (r0 == 0) goto Lda
            if (r6 == 0) goto Lda
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.LIZ
            if (r0 == 0) goto Lda
            com.ss.ugc.aweme.MateRelationStructData r0 = r0.getMateRelation()
            if (r0 == 0) goto Lda
            int r0 = r0.getMateStatus()
            if (r0 != r1) goto Lda
            com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService r2 = com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService.INSTANCE
            if (r6 == 0) goto Ld7
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.LIZ
            if (r0 == 0) goto Ld7
            java.lang.String r0 = r0.getUid()
        L51:
            com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus r0 = r2.LJIILJJIL(r0)
            boolean r0 = r0.isForwardCf()
            if (r0 == 0) goto Lda
            r4 = 1
        L5c:
            java.lang.String r3 = r5.LJI
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "shouldShowCfType result: "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.utils.RelationLog.i(r3, r0)
            if (r4 == 0) goto L8b
            com.ss.android.ugc.aweme.userview.mate.AddMateStateType r3 = com.ss.android.ugc.aweme.userview.mate.AddMateStateType.IS_FORWARD_CF
        L75:
            java.lang.String r2 = r5.LJI
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Calculated state: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.utils.RelationLog.i(r2, r0)
            return r3
        L8b:
            if (r6 == 0) goto Lb3
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.LIZ
            if (r0 == 0) goto La0
            com.ss.ugc.aweme.MateRelationStructData r0 = r0.getMateRelation()
            if (r0 == 0) goto La0
            int r0 = r0.getMateStatus()
            if (r0 != r1) goto La0
            com.ss.android.ugc.aweme.userview.mate.AddMateStateType r3 = com.ss.android.ugc.aweme.userview.mate.AddMateStateType.IS_MATE
            goto L75
        La0:
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.LIZ
            if (r0 == 0) goto Lb3
            com.ss.ugc.aweme.MateRelationStructData r0 = r0.getMateRelation()
            if (r0 == 0) goto Lb3
            int r0 = r0.getMateApplyReverse()
            if (r0 != r1) goto Lb3
            com.ss.android.ugc.aweme.userview.mate.AddMateStateType r3 = com.ss.android.ugc.aweme.userview.mate.AddMateStateType.REVERSE_APPLIED
            goto L75
        Lb3:
            X.10iI r0 = X.C19362310iI.LIZIZ
            X.10a7 r0 = r0.LJI()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld4
            if (r6 == 0) goto Ld4
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.LIZ
            if (r0 == 0) goto Ld4
            com.ss.ugc.aweme.MateRelationStructData r0 = r0.getMateRelation()
            if (r0 == 0) goto Ld4
            boolean r0 = X.C19308410Zb.LIZLLL(r0)
            if (r0 != r1) goto Ld4
            com.ss.android.ugc.aweme.userview.mate.AddMateStateType r3 = com.ss.android.ugc.aweme.userview.mate.AddMateStateType.FORWARD_APPLIED
            goto L75
        Ld4:
            com.ss.android.ugc.aweme.userview.mate.AddMateStateType r3 = com.ss.android.ugc.aweme.userview.mate.AddMateStateType.NO_RELATION
            goto L75
        Ld7:
            r0 = 0
            goto L51
        Lda:
            r4 = 0
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.userview.mate.AddMateLogic.LJIIIZ(X.10hw):com.ss.android.ugc.aweme.userview.mate.AddMateStateType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddMateLogic(C19368510jI context, C19345910fe initConfig, C19367810jB logicInitializer) {
        super(context, new C19366110iu(0), initConfig);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        Intrinsics.checkNotNullParameter(logicInitializer, "logicInitializer");
        this.LJFF = logicInitializer;
        this.LJI = "Social_Relation_AddMateLogic";
    }
}
