package com.ss.android.ugc.aweme.trends.collect;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsCollectBottomWrapperView extends BaseIconCollectView {
    public final ViewGroup LJ;
    public final CheckableImageView LJFF;
    public final DmtTextView LJI;

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView
    public final TextView textView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView
    public final ImageView LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1340780ksz
    public final View rootView() {
        return this.LJ;
    }

    @Override // X.InterfaceC1340780ksz
    public final Context context() {
        Context context = this.LJ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView, X.InterfaceC1340780ksz
    public final void setToCollect(boolean z) {
        super.setToCollect(z);
        this.LJI.setText(R.string.__res_0x7f1130c0);
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView, X.InterfaceC1340780ksz
    public final void setToUnCollect(boolean z) {
        super.setToUnCollect(z);
        this.LJI.setText(R.string.__res_0x7f118d54);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsCollectBottomWrapperView(ViewGroup rootView) {
        super(AFLambdaS386S0000000_28.get$arr$(206));
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LJ = rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0m9_res_0x7f0aad79);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJFF = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1yn_res_0x7f0ab5a2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
