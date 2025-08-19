package com.ss.android.ugc.aweme.flashmob.collect;

import X.C1112404Gp;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobCollectionWrapperView extends BaseIconCollectView {
    public final C1112404Gp LJ;

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView
    public final TextView textView() {
        return null;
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

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView
    public final ImageView LIZ() {
        DuxImageView iv = this.LJ.getIv();
        if (iv == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.i_5_res_0x7f0a3f56);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            return (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return iv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobCollectionWrapperView(C1112404Gp rootView) {
        super(AFLambdaS386S0000000_28.get$arr$(63));
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LJ = rootView;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView, X.InterfaceC1340780ksz
    public final void setToCollect(boolean z) {
        super.setToCollect(z);
        DuxTextView tv = this.LJ.getTv();
        if (tv != null) {
            tv.setText(this.LJ.getContext().getString(R.string.__res_0x7f1130c0));
        }
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView, X.InterfaceC1340780ksz
    public final void setToUnCollect(boolean z) {
        super.setToUnCollect(z);
        DuxTextView tv = this.LJ.getTv();
        if (tv != null) {
            tv.setText(this.LJ.getContext().getString(R.string.__res_0x7f1130cc));
        }
    }
}
