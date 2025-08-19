package com.ss.android.ugc.aweme.familiar.dot.registry;

import X.C119Z;
import X.C19362310iI;
import X.C1D3Z;
import X.C1D4H;
import X.C1D4K;
import X.C1D4L;
import X.C1D4N;
import X.C1D4P;
import X.C1D4R;
import X.C2254021D4b;
import android.os.Bundle;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.familiar.notice.FamiliarDotNoticeSettingManager;
import com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.ALambdaS92S0201000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NewFriendRegistry implements IFTDRegistry {
    public static volatile NewFriendRegistry LIZ;

    public static NewFriendRegistry LJII() {
        if (LIZ == null) {
            synchronized (NewFriendRegistry.class) {
                if (LIZ == null) {
                    LIZ = new NewFriendRegistry();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final int getPriority() {
        return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final FamiliarDotType getType() {
        return FamiliarDotType.TRUE_NUMBER_DOT_NEW_FRIEND;
    }

    public static boolean LJIIIIZZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_friends_request_bubble_type", 31744, 1) == 2 && C19362310iI.LIZIZ.LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final void LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final void LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.C1D44
    public final C1D4K LJFF(C1D3Z trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C119Z c119z = C119Z.LIZ;
        int iLJII = C119Z.LJII();
        ALambdaS92S0201000_48 aLambdaS92S0201000_48 = new ALambdaS92S0201000_48(this, trigger, iLJII, 0);
        C1D4P c1d4p = new C1D4P(iLJII);
        aLambdaS92S0201000_48.invoke(c1d4p);
        return new C1D4K(c1d4p);
    }

    public final boolean LJI(int i) {
        if (!FamiliarDotNoticeSettingManager.LIZ.LIZ()) {
            C1D4H.LIZLLL(this, "朋友页红点开关关闭，不能展示新朋友红点");
            return false;
        }
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            C1D4H.LIZLLL(this, "未命中实验");
            return false;
        }
        if (i <= 0) {
            C1D4H.LIZLLL(this, "无新朋友");
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final boolean LIZLLL(C1D3Z trigger, C1D4K data) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(data, "data");
        return LJI(data.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final C1D4L LIZJ(C1D3Z trigger, C1D4K data) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = data.LIZ;
        Bundle bundle = new Bundle();
        C1D4H.LJ(bundle, "familiar_friends_request_number_dot");
        bundle.putString("dot_type", "new_mate_number");
        C1D4R c1d4r = new C1D4R(bundle, i, new C2254021D4b(false, false, true));
        ALambdaS92S0201000_48 aLambdaS92S0201000_48 = new ALambdaS92S0201000_48(data, this, i, 1);
        C1D4N c1d4n = new C1D4N(c1d4r);
        aLambdaS92S0201000_48.invoke(c1d4n);
        return new C1D4L(c1d4n);
    }
}
