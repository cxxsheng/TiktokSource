package com.ss.android.ugc.aweme.contact.adapter.holder;

import X.C0LKR;
import X.C1918500zun;
import X.C19318010b9;
import X.C19318310bC;
import X.C19318410bD;
import X.InterfaceC19318110bA;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AddedStateHandler implements InterfaceC19318110bA {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(156));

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
        C19318310bC.LJ(uid, "show");
    }

    @Override // X.InterfaceC19318110bA
    public final boolean LIZJ(User user) {
        if (!C19318310bC.LIZIZ(user, "「发私信」")) {
            return false;
        }
        MateRelationStructData mateRelation = user.getMateRelation();
        if (mateRelation != null && mateRelation.getMateStatus() == 1) {
            C19318310bC.LIZJ(user, "判断是否满足 「发私信」 Handler: 所有条件检查通过，return true");
            return true;
        }
        C19318310bC.LIZJ(user, "判断是否满足 「发私信」 Handler: 双方不是朋友，return false");
        return false;
    }

    @Override // X.InterfaceC19318110bA
    public final void LIZ(C19318410bD param) {
        Intrinsics.checkNotNullParameter(param, "param");
        User user = param.LIZIZ;
        if (user == null) {
            return;
        }
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = user.getUid();
        c0lkr.LIZJ = user.getSecUid();
        c0lkr.LJI = "find_contact_friends";
        IMProxy.get().getConversationService().LJIILL(param.LIZ, c0lkr.LIZ(), null);
        C19318310bC.LJ(user.getUid(), "click");
    }
}
