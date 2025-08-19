package com.ss.android.ugc.aweme.contact.adapter.holder;

import X.C1918500zun;
import X.C19318010b9;
import X.C19318310bC;
import X.C19318410bD;
import X.InterfaceC19318110bA;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NeedCheckStateHandler implements InterfaceC19318110bA {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(BalanceExecutionNormalLow.ID));

    @Override // X.InterfaceC19318110bA
    public final void LIZ(C19318410bD param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC19318110bA
    public final void LIZIZ(User user) {
    }

    @Override // X.InterfaceC19318110bA
    public final void onCreate() {
    }

    @Override // X.InterfaceC19318110bA
    public final void onDestroy() {
    }

    @Override // X.InterfaceC19318110bA
    public final C19318010b9 LJ() {
        return (C19318010b9) this.LIZ.getValue();
    }

    @Override // X.InterfaceC19318110bA
    public final void LIZLLL(C1918500zun param) {
        String uid;
        Intrinsics.checkNotNullParameter(param, "param");
        User user = param.LIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        C19318310bC.LIZLLL(uid, "applied");
    }

    @Override // X.InterfaceC19318110bA
    public final boolean LIZJ(User user) {
        if (!C19318310bC.LIZIZ(user, "「已申请」")) {
            return false;
        }
        MateRelationStructData mateRelation = user.getMateRelation();
        if (mateRelation != null && mateRelation.getMateApplyForward() == 1) {
            MateRelationStructData mateRelation2 = user.getMateRelation();
            if (mateRelation2 != null && mateRelation2.getMateApplyReverse() == 1) {
                C19318310bC.LIZJ(user, "判断是否满足 「已申请」 Handler: 对方申请了我，应该展示通过，return false");
                return false;
            }
            MateRelationStructData mateRelation3 = user.getMateRelation();
            if (mateRelation3 != null && mateRelation3.getMateStatus() == 1) {
                C19318310bC.LIZJ(user, "判断是否满足 「已申请」 Handler: 双方已是朋友，应该展示发私信，return false");
                return false;
            }
            C19318310bC.LIZJ(user, "判断是否满足 「已申请」 Handler: 所有条件检查通过，return true");
            return true;
        }
        C19318310bC.LIZJ(user, "判断是否满足 「已申请」 Handler: 当前不是已申请状态，return false");
        return false;
    }
}
