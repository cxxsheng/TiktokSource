package com.ss.android.ugc.aweme.bizlogic.discover.loginrec;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AfterLoginRecommendUserHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public final boolean a;
    public final Set<String> b;
    public final SmartCircleImageView c;
    public final DmtTextView d;
    public final FollowUserButton e;
    public final Lazy f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AfterLoginRecommendUserHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId());
        this.b = new LinkedHashSet();
        this.c = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w0m);
        this.e = (FollowUserButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jbq);
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 112));
    }
}
