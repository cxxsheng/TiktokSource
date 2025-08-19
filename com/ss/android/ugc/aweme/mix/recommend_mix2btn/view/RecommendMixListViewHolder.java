package com.ss.android.ugc.aweme.mix.recommend_mix2btn.view;

import X.InterfaceC1477705jg;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.mix.model.MixListDialogParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RecommendMixListViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final Fragment b;
    public final InterfaceC1477705jg c;
    public final MixListDialogParam d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final DuxTextView j;
    public final DuxImageView k;

    public final RemoteImageView h2() {
        return (RemoteImageView) this.e.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendMixListViewHolder(View root, Fragment fragment, InterfaceC1477705jg onItemClickListener, MixListDialogParam param) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = root;
        this.b = fragment;
        this.c = onItemClickListener;
        this.d = param;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 555));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 556));
        this.f = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 557));
        this.g = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 559));
        this.h = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 558));
        this.i = lazy4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.rei);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.j = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._420_res_0x7f0ac937);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (param.LJII) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(root.getContext(), R.color.TextPrimary);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(root.getContext(), R.color.__res_0x7f060198);
            if (h2().hasHierarchy()) {
                GenericDraweeHierarchy hierarchy = h2().getHierarchy();
                hierarchy.setPlaceholderImage(R.color.__res_0x7f06001d);
                hierarchy.setFailureImage(R.color.__res_0x7f06001d);
            }
            ((TextView) lazy.getValue()).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            ((TextView) lazy2.getValue()).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            ((TextView) lazy3.getValue()).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            ((ImageView) lazy4.getValue()).setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, PorterDuff.Mode.MULTIPLY);
            duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            Drawable drawable = ContextCompat.getDrawable(root.getContext(), R.drawable.__res_0x7f0848a5);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                drawable.mutate();
                DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                duxTextView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
    }
}
