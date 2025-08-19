package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor;

import X.AbstractC1071590dso;
import X.C1028420clB;
import X.C1028580clR;
import X.C1075030dyM;
import X.C21598019Xr;
import X.InterfaceC1068150dnG;
import X.ViewOnLayoutChangeListenerC1071230dsE;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.ies.ugc.aweme.slides.minidetail.widget.AnchorStyleHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class GoodsAnchorPresenter extends AbstractC1071590dso {
    public C1028580clR i;
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 49), null);
    public final Lazy k = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 48));

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        View viewLJJIFFI = LJJIFFI();
        Intrinsics.checkNotNull(viewLJJIFFI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.anchor.PicGoodsAnchorView");
        C1028580clR c1028580clR = (C1028580clR) viewLJJIFFI;
        this.i = c1028580clR;
        if (c1028580clR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorView");
            c1028580clR = null;
        }
        int i = AnchorListUIModule.c;
        c1028580clR.setMaxWidth(AnchorListUIModule.c);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        C1028580clR c1028580clR = this.i;
        if (c1028580clR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorView");
            c1028580clR = null;
        }
        c1028580clR.setWeakIcon(C21598019Xr.LIZJ);
        C1028580clR c1028580clR2 = this.i;
        if (c1028580clR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorView");
            c1028580clR2 = null;
        }
        c1028580clR2.LIZ(CommonUtilsKt.LJIIJ(getContext()), LJJJI(), (C1028420clB) this.k.getValue());
        ((C1075030dyM) this.j.getValue()).Yk1(LJJIFFI().hashCode(), ViewExtensionsKt.isVisibile(LJJIFFI()));
        ViewOnLayoutChangeListenerC1071230dsE viewOnLayoutChangeListenerC1071230dsE = AnchorStyleHelper.LIZ;
        C1028580clR c1028580clR3 = this.i;
        if (c1028580clR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorView");
            return;
        }
        if (!ViewExtensionsKt.isVisibile(c1028580clR3)) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1028580clR3, R.id.yku);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f084bae);
        }
        AnchorStyleHelper.LIZ(c1028580clR3, R.id.ykq);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.yk0), Integer.valueOf(R.id.ykz)});
        Context context = c1028580clR3.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AnchorStyleHelper.LIZIZ(c1028580clR3, listListOf, R.color.TextSecondary, true, LargeFontStyleHelper.Attr.LJJIFFI(context));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1028580clR3, R.id.ykw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewExKt.updateMarginRight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
