package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.C1435805cv;
import X.C1720800ulv;
import X.C1721670unK;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class BigCardActionbarButtonViewHolder extends BaseActionbarViewHolder {
    public static final Lazy<Integer> f = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(301));
    public static final Lazy<Integer> g = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(300));

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder
    public final int j2() {
        return R.drawable.im_bg_action_bar_fill_20;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigCardActionbarButtonViewHolder(View parentView, View view) {
        super(parentView, view);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder
    public final void i2(C1721670unK data, String barShowType, SessionInfo sessionInfo, Boolean bool) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(barShowType, "barShowType");
        super.i2(data, barShowType, sessionInfo, bool);
        BaseActionbarViewHolder.k2(data, (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.icon));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ob2)).setText(data.LJI);
        ((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ob2)).setFontType("medium");
        C1435805cv.LIZJ(this.b, data.LJI);
        C1720800ulv.LIZIZ(this.b);
    }
}
