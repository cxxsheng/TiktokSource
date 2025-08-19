package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover;

import X.AbstractC2204171B8i;
import X.C1230120i0V;
import X.C1686130ts0;
import X.C1686140ts1;
import X.C1687270ttq;
import X.C2335241GMl;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class CoverMaskPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 650));

    public final void LIZ() {
        AppCompatImageView appCompatImageView;
        View rootView = getRootView();
        Integer numLJFF = null;
        if ((rootView instanceof DuxImageView) && (appCompatImageView = (AppCompatImageView) rootView) != null) {
            if (JXHomePageC2UIExp.LIZ()) {
                C2335241GMl c2335241GMlLIZJ = JXHomePageC2UIExp.LIZJ();
                if (c2335241GMlLIZJ != null) {
                    numLJFF = c2335241GMlLIZJ.LJFF();
                }
                if (this.a.getValue() != null && numLJFF != null) {
                    appCompatImageView.setBackground((Drawable) this.a.getValue());
                    Object parent = appCompatImageView.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    LayoutParamExtensionsKt.LIZLLL((View) parent, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJFF.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    return;
                }
                appCompatImageView.setBackgroundResource(R.drawable.__res_0x7f0848dc);
                return;
            }
            appCompatImageView.setBackgroundResource(R.drawable.__res_0x7f0848dc);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LIZ();
        View rootView = getRootView();
        if (rootView != null) {
            LayoutParamExtensionsKt.setLayoutGravity(rootView, 8388613);
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            rootView2.setVisibility(C1687270ttq.LIZ());
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1230120i0V.class), new ALambdaS917S0100000_33(this, 432));
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686130ts0.class), new ALambdaS917S0100000_33(this, 433));
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686140ts1.class), new ALambdaS917S0100000_33(this, 434));
    }
}
