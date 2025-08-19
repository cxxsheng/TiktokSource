package com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal;

import X.C1657430t7i;
import X.C1660260tCH;
import X.C1660350tCQ;
import X.C1662890tGW;
import X.C1664430tJ0;
import X.C418520GMl;
import X.C831880WdT;
import X.InterfaceC1661380tE5;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.chainlog.ChainLogScopeType;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagViewGroup;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public class AdjustSizeLocPresenter extends CommonVHPresenter {
    public final HolderAbilityVM A;
    public final Lazy B;
    public float C;
    public final ExtendImageHolderAbility p;
    public int q;
    public int r;
    public final AssembleScaleView s;

    /* renamed from: t, reason: collision with root package name */
    public final InteractTagViewGroup f7798t;
    public final SearchTagViewGroup u;
    public final InteractStickerContainer v;
    public final InteractStickerContainer w;
    public int x;
    public AObjectS170S0100000_33 y;
    public final C1657430t7i z;

    public boolean LJIIJJI(int i, int i2, View view) {
        throw null;
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1657510t7q
    public final InterfaceC1661380tE5 LJJII() {
        return this.z;
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660280tCJ, X.InterfaceC1657510t7q
    public final C1657430t7i LJJII() {
        return this.z;
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public void LIZLLL(boolean z) {
        super.LIZLLL(z);
        AObjectS170S0100000_33 aObjectS170S0100000_33 = this.y;
        if (aObjectS170S0100000_33 != null) {
            Context context = this.g;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C831880WdT.LJFF(context, aObjectS170S0100000_33);
        }
    }

    public static void LJIIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        if (view instanceof ImageView) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        } else {
            if (!(view instanceof InteractTagViewGroup)) {
                return;
            }
            ((InteractTagViewGroup) view).setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    public final void LJIILJJIL(ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            layoutParams2 = viewGroup.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.width = this.s.getLayoutParams().width;
            int i = this.s.getLayoutParams().width;
            StickerUtils stickerUtils = StickerUtils.INSTANCE;
            Aweme aweme = this.k.getAweme();
            stickerUtils.getClass();
            NormalTrackTimeStamp normalTrackTimeStampLIZLLL = StickerUtils.LIZLLL(aweme);
            Context context = this.g;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            float fLJ = StickerUtils.LJ(normalTrackTimeStampLIZLLL, context);
            Context context2 = this.g;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            layoutParams.height = (int) ((i * StickerUtils.LIZJ(normalTrackTimeStampLIZLLL, context2)) / fLJ);
        }
    }

    public void LJIIIZ(int i, int i2) {
        List<InteractStickerStruct> interactStickerStructs;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "adjustSizeAndLocation");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageWidth", Integer.valueOf(i));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageHeight", Integer.valueOf(i2));
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        float fCoerceAtLeast = i / RangesKt___RangesKt.coerceAtLeast(i2, 1);
        this.C = fCoerceAtLeast;
        this.n.a = fCoerceAtLeast;
        if (C1660350tCQ.LIZ.optimizeBind) {
            LJIILIIL(i, i2);
            c1664430tJ0LIZ.LIZIZ("reszie opt");
            c1664430tJ0LIZ.LIZJ();
            return;
        }
        LJIIJJI(i2, i, this.s);
        LJIIJJI(i2, i, this.f7798t);
        LJIIJJI(i2, i, this.u);
        InteractStickerContainer interactStickerContainer = this.v;
        if (interactStickerContainer != null) {
            LJIIJJI(i2, i, interactStickerContainer);
        }
        LJIILJJIL(this.w);
        Aweme aweme = this.k.getAweme();
        if (aweme != null) {
            interactStickerStructs = aweme.getInteractStickerStructs();
        } else {
            interactStickerStructs = null;
        }
        if (StickersContainerUnify.useNewTagViewGroupSize(interactStickerStructs)) {
            LJIILJJIL(this.f7798t);
            this.f7798t.setUseNewTagViewGroupSize(true);
            ToolsLogUtil.d(C418520GMl.LIZIZ, "[SlidesDetailPhotoItemViewHolder.kt adjustSizeAndPosition] sticker position, 设置标记容器大小为global");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustSizeLocPresenter(C1662890tGW vhContext, ExtendImageHolderAbility extendImageHolderAbility) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.p = extendImageHolderAbility;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lgv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.s = (AssembleScaleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lq4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f7798t = (InteractTagViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.xgt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.u = (SearchTagViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.v = (InteractStickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.l3n);
        this.w = (InteractStickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.j24);
        this.z = C1660260tCH.LIZIZ("SizeLoc", this.f, null);
        ViewModel viewModel = new ViewModelProvider(this.d).get((Class<ViewModel>) HolderAbilityVM.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(this).get(VM::class.java)");
        this.A = (HolderAbilityVM) viewModel;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 114));
        this.C = 1.0f;
    }

    public void LJIILIIL(int i, int i2) {
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "resizeOpt");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageWidth", Integer.valueOf(i));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageHeight", Integer.valueOf(i2));
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        LJIIJJI(i2, i, this.s);
        InteractTagViewGroup interactTagViewGroup = this.f7798t;
        ViewGroup.LayoutParams layoutParams = interactTagViewGroup.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.s.getLayoutParams().width;
            layoutParams.height = this.s.getLayoutParams().height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interactTagViewGroup, layoutParams);
            InteractTagViewGroup interactTagViewGroup2 = this.f7798t;
            ImageView.ScaleType scaleType = this.s.getScaleType();
            Intrinsics.checkNotNullExpressionValue(scaleType, "getScaleType(...)");
            interactTagViewGroup2.setScaleType(scaleType);
            SearchTagViewGroup searchTagViewGroup = this.u;
            ViewGroup.LayoutParams layoutParams2 = searchTagViewGroup.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = this.s.getLayoutParams().width;
                layoutParams2.height = this.s.getLayoutParams().height;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchTagViewGroup, layoutParams2);
                InteractStickerContainer interactStickerContainer = this.v;
                if (interactStickerContainer != null) {
                    ViewGroup.LayoutParams layoutParams3 = interactStickerContainer.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = this.s.getLayoutParams().width;
                        layoutParams3.height = this.s.getLayoutParams().height;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interactStickerContainer, layoutParams3);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(android.view.View r19, int r20, int r21, int r22, int r23, com.bytedance.android.horizon.base.model.HorizonScaleType r24, java.lang.Integer r25) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.AdjustSizeLocPresenter.LJIIL(android.view.View, int, int, int, int, com.bytedance.android.horizon.base.model.HorizonScaleType, java.lang.Integer):boolean");
    }
}
