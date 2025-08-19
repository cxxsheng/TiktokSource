package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AbstractC19460410y7;
import X.C1065250dia;
import X.C19442610vF;
import X.C19460310y6;
import X.C19462310yQ;
import X.C19463010yX;
import X.C217000lp;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowButtonCellBlock extends AbstractC19460410y7<C19463010yX, C19462310yQ> {
    public final FollowUserButton LJIIIZ;
    public final Lazy LJIIJ;

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "follow_button_block";
    }

    @Override // X.AbstractC19460410y7
    public final void LIZIZ(C19463010yX data) {
        String uid;
        User user;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        ((C19442610vF) this.LJIIJ.getValue()).LJ(data.LIZ);
        T t2 = this.LJII;
        if (t2 != 0 && (user = t2.LIZ) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId()) || (data.LIZ.isUserCancelled() && !C217000lp.LIZ)) {
            this.LJIIIZ.setVisibility(8);
        } else {
            this.LJIIIZ.setVisibility(0);
        }
        Map<Integer, String> map = C19460310y6.LIZ;
        boolean zIsUserCancelled = data.LIZ.isUserCancelled();
        FollowUserButton txtFollow = this.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(txtFollow, "txtFollow");
        C19460310y6.LJJIII(zIsUserCancelled, ViewExtensionsKt.isVisibile(txtFollow));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowButtonCellBlock(View view, C19462310yQ config) {
        super(view, config, 4);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        FollowUserButton followUserButton = (FollowUserButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._3o9_res_0x7f0ac0c0);
        C1065250dia.LJ(followUserButton);
        followUserButton.LIZ(R.drawable.__res_0x7f080ea7, R.drawable.__res_0x7f080eac, R.drawable.__res_0x7f080ea9);
        followUserButton.setUnFollowBgResId(R.drawable.__res_0x7f08528e);
        followUserButton.setShowFollowBackState(config.LJFF);
        this.LJIIIZ = followUserButton;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS563S0200000_38(this, config, 57));
    }
}
