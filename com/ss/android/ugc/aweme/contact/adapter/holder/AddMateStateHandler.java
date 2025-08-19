package com.ss.android.ugc.aweme.contact.adapter.holder;

import X.C1918500zun;
import X.C19298010Vb;
import X.C19315810an;
import X.C19317410b3;
import X.C19318010b9;
import X.C19318310bC;
import X.C19318410bD;
import X.C1DCZ;
import X.InterfaceC19318110bA;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AddMateStateHandler implements InterfaceC19318110bA {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(155));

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
    public final void LIZ(C19318410bD param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C19318310bC.LIZ(param, "add_friend");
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
        C19318310bC.LIZLLL(uid, "add_friend");
    }

    @Override // X.InterfaceC19318110bA
    public final boolean LIZJ(User user) {
        boolean zLJIIJ;
        if (!C19318310bC.LIZIZ(user, "「加朋友」")) {
            return false;
        }
        MateRelationStructData mateRelation = user.getMateRelation();
        if (mateRelation != null && mateRelation.getMateApplyForward() == 1) {
            C19318310bC.LIZJ(user, "判断是否满足 「加朋友」 Handler: 已申请过对方，return false");
            return false;
        }
        MateRelationStructData mateRelation2 = user.getMateRelation();
        if (mateRelation2 != null && mateRelation2.getMateApplyReverse() == 1) {
            C19318310bC.LIZJ(user, "判断是否满足 「加朋友」 Handler: 对方已申请我，return false");
            return false;
        }
        MateRelationStructData mateRelation3 = user.getMateRelation();
        if (mateRelation3 != null && mateRelation3.getMateStatus() == 1) {
            C19318310bC.LIZJ(user, "判断是否满足 「加朋友」 Handler: 双方已是朋友，return false");
            return false;
        }
        int i = user.mateAddPermission;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        zLJIIJ = C19315810an.LIZJ(user);
                    }
                } else {
                    zLJIIJ = C19315810an.LIZIZ(user);
                }
            } else {
                zLJIIJ = C19315810an.LJIIJ(user);
            }
            if (!zLJIIJ) {
                C19318310bC.LIZJ(user, "判断是否满足 「加朋友」 Handler: 未命中对方加朋友限制范围，return false");
                return false;
            }
        }
        if (C19298010Vb.LIZ()) {
            C19318310bC.LIZJ(user, "判断是否满足 「加朋友」 Handler: 放开私密账号限制");
        } else if (user.isSecret() && !C19315810an.LIZIZ(user)) {
            C19318310bC.LIZJ(user, "判断是否满足 「加朋友」 Handler: 对方是未关注的私密账号，return false");
            return false;
        }
        if (AccountProxyService.userService().getCurUser().socialNegativeUser == 0 && user.socialNegativeUser == 0) {
            if (C19317410b3.LIZ() == 3 && !C19315810an.LIZJ(user) && !C1DCZ.LIZIZ.LIZ().LIZJ(user, "IContactCellStateHandler")) {
                C19318310bC.LIZJ(user, "判断是否满足 「加朋友」 Handler: style_3 下，客态既不是双关也不是高置信熟人，return false");
                return false;
            }
            C19318310bC.LIZJ(user, "判断是否满足 「加朋友」 Handler: 所有条件检查通过，return true");
            return true;
        }
        C19318310bC.LIZJ(user, "判断是否满足 「加朋友」 Handler: 当前账号或访问的客态账号是负向账号，return false");
        return false;
    }
}
