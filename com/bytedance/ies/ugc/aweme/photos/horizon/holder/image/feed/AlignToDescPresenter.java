package com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.feed;

import X.C1214150hak;
import X.C143800a1;
import X.C1659950tBm;
import X.C1660260tCH;
import X.C1660350tCQ;
import X.C1662890tGW;
import X.C1664430tJ0;
import X.C1667410tNo;
import X.C19452010wl;
import X.C418520GMl;
import X.C552300Leb;
import X.InterfaceC1660360tCR;
import Y.AObjectS170S0100000_33;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.chainlog.ChainLogScopeType;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.AlignStrategy;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesFeedAlignAndDescConfigHelper;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.PadResizePresenter;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.ability.ExtendImageHolderAbility;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS40S0010000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AlignToDescPresenter extends PadResizePresenter {
    public final View G;
    public final View H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS170S0100000_33 f7796J;
    public final AObjectS170S0100000_33 K;
    public final AObjectS170S0100000_33 L;
    public IPinchViewModel M;

    public final void LJIILLIIL() {
        if (PhotosScaleService.INSTANCE.LJIIIZ()) {
            ViewCompat.postOnAnimation(this.a, new Runnable() { // from class: X.0tH3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILLIIL();
                }
            });
        } else {
            ViewCompat.postOnAnimation(this.a, new Runnable() { // from class: X.0tGx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.o.Zk1(false, Unit.INSTANCE);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJII() {
        FragmentActivity activity;
        String eventType;
        Fragment feedItemFragment = this.k.getFeedItemFragment();
        if (feedItemFragment != null) {
            CommonUtilsKt.LJJIJIIJIL(FeedItemFragmentVM.class, feedItemFragment);
        }
        Fragment fragment = this.k.getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (eventType = this.k.getEventType()) != null) {
            this.M = FeedPinchService.INSTANCE.getPinchViewModel(activity, eventType);
        }
    }

    public final boolean LJIIZILJ() {
        int iHashCode;
        FragmentActivity activity;
        InterfaceC1660360tCR interfaceC1660360tCR;
        IHorizonProgressEnable horizonProgressEnable;
        if (this.k.LIZIZ().LJJJ != HorizonEnterFrom.FEED || !PhotosService.LIZIZ.LJJIIJ(this.k.getAweme(), this.k.getEventType())) {
            return true;
        }
        if (C1667410tNo.LJFF(this.k.getAweme()) && C19452010wl.LIZIZ.LIZLLL().LIZLLL(this.k.getEventType())) {
            return true;
        }
        IPinchViewModel iPinchViewModel = this.M;
        if (iPinchViewModel != null && iPinchViewModel.Zj()) {
            return true;
        }
        IPinchViewModel iPinchViewModel2 = this.M;
        if (iPinchViewModel2 != null && iPinchViewModel2.Eg1() && (interfaceC1660360tCR = this.k.LJJ) != null && (horizonProgressEnable = interfaceC1660360tCR.getHorizonProgressEnable()) != null && horizonProgressEnable.checkTaskEnable()) {
            return true;
        }
        PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
        if (!photosScaleService.LJIIL(this.k.getAweme())) {
            CommentService.LIZ.getClass();
            boolean zLLJZ = CommentServiceImpl.LLLL().LLJZ(this.g);
            Fragment fragment = this.k.getFragment();
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            boolean zLJIIZILJ = photosScaleService.LJIIZILJ(iHashCode);
            if (zLLJZ || zLJIIZILJ) {
                return true;
            }
        }
        return this.I;
    }

    public final void LJIJI(SlidesFeedAlignAndDescConfigHelper.SingleRule singleRule) {
        C1214150hak.LJIIIIZZ(this.G, SlidesFeedAlignAndDescConfigHelper.LIZLLL(singleRule));
        C1214150hak.LJFF(this.G, 0);
        View view = this.H;
        this.k.getAweme();
        C1214150hak.LJIIIIZZ(view, SlidesFeedAlignAndDescConfigHelper.LIZIZ());
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.AdjustSizeLocPresenter, com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        IPinchViewModel iPinchViewModel;
        super.LIZLLL(z);
        ViewUtilsKt.LJII(this.G, -1, 0, -1, 0);
        if (C143800a1.LIZ && (iPinchViewModel = this.M) != null) {
            iPinchViewModel.xe1(this.f7796J);
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJJJZI(this.K);
        PhotosScaleService.INSTANCE.LJIIIIZZ(this.L);
    }

    public final void LJIILL(int i) {
        if (i == AlignStrategy.TAB_BOTTOM.getType()) {
            View view = this.G;
            if (view != null) {
                LJIJ(view, AFLambdaS391S0000000_33.get$arr$(33));
                return;
            }
            return;
        }
        if (i == AlignStrategy.STATUS_BAR_BOTTOM.getType()) {
            View view2 = this.G;
            if (view2 == null) {
                return;
            }
            LJIJ(view2, AFLambdaS391S0000000_33.get$arr$(34));
            return;
        }
        if (i == AlignStrategy.CONTAINER_CENTER.getType()) {
            View view3 = this.G;
            if (view3 == null) {
                return;
            }
            LJIJ(view3, new ALambdaS40S0010000_33(false, 0));
            return;
        }
        View view4 = this.G;
        if (view4 == null) {
            return;
        }
        LJIJ(view4, new ALambdaS40S0010000_33(true, 0));
    }

    public static void LJIJ(View view, Function1 function1) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && layoutParams != null) {
            function1.invoke(layoutParams);
            view.requestLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlignToDescPresenter(C1662890tGW vhContext, ExtendImageHolderAbility extendImageHolderAbility) {
        super(vhContext, extendImageHolderAbility);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i20);
        this.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ez5);
        this.f7796J = new AObjectS170S0100000_33(this, 29);
        this.K = new AObjectS170S0100000_33(this, 28);
        this.L = new AObjectS170S0100000_33(this, 27);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.PadResizePresenter, com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        FragmentActivity activity;
        IPinchViewModel iPinchViewModel;
        IPinchViewModel iPinchViewModel2;
        Intrinsics.checkNotNullParameter(struct, "struct");
        super.LJIIIIZZ(struct, i);
        LifecycleOwner lifecycleOwnerLIZIZ = C1659950tBm.LIZIZ(this.k);
        PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
        if (!photosScaleService.LJIIL(this.k.getAweme()) && lifecycleOwnerLIZIZ != null) {
            photosScaleService.LIZIZ(lifecycleOwnerLIZIZ, this.L);
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJIZL(lifecycleOwnerLIZIZ, this.K);
        }
        Fragment fragment = this.k.getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (iPinchViewModel = this.M) != null && !iPinchViewModel.JK(activity, this.k.getAweme(), this.k.getEventType(), null) && (iPinchViewModel2 = this.M) != null) {
            iPinchViewModel2.V30(lifecycleOwnerLIZIZ, this.f7796J);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.AdjustSizeLocPresenter
    public final void LJIIIZ(int i, int i2) {
        float f;
        List<InteractStickerStruct> interactStickerStructs;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "adjustSizeAndLocation");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageWidth", Integer.valueOf(i));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageHeight", Integer.valueOf(i2));
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        if (C1660350tCQ.LIZ.optimizeBind) {
            LJIILIIL(i, i2);
            c1664430tJ0LIZ.LIZIZ("resizeOpt");
            c1664430tJ0LIZ.LIZJ();
            return;
        }
        int i3 = 0;
        if (LJIIZILJ()) {
            c1664430tJ0LIZ.LIZIZ("shouldUseOldRule");
            View container = this.G;
            Intrinsics.checkNotNullExpressionValue(container, "container");
            LJIIJJI(i2, i, container);
            super.LJIIIZ(i, i2);
            C1214150hak.LJIIIIZZ(this.G, 0);
            View view = this.G;
            if (view != null) {
                LJIJ(view, new ALambdaS40S0010000_33(true, 0));
            }
            c1664430tJ0LIZ.LIZJ();
            return;
        }
        if (i2 == 0) {
            f = 1.0f;
        } else {
            f = i / i2;
        }
        this.C = f;
        this.n.a = f;
        this.k.getAweme();
        SlidesFeedAlignAndDescConfigHelper.SingleRule singleRuleLIZJ = SlidesFeedAlignAndDescConfigHelper.LIZJ(this.C);
        int alignType = singleRuleLIZJ.getAlignType();
        this.k.getAweme();
        int iLIZ = SlidesFeedAlignAndDescConfigHelper.LIZ(this.a.getContext());
        int i4 = this.k.LJJIIJ;
        if (1 > i4 || i4 >= iLIZ) {
            C552300Leb.LIZLLL(this.H, iLIZ);
            i3 = alignType;
        }
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "alignType", Integer.valueOf(i3));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageRatio", Float.valueOf(this.C));
        LJIJI(singleRuleLIZJ);
        View container2 = this.G;
        Intrinsics.checkNotNullExpressionValue(container2, "container");
        LJIIJJI(i2, i, container2);
        LJIILL(i3);
        LJIIJJI(i2, i, this.s);
        LJIIJJI(i2, i, this.f7798t);
        LJIIJJI(i2, i, this.u);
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
        c1664430tJ0LIZ.LIZJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.AdjustSizeLocPresenter
    public final void LJIILIIL(int i, int i2) {
        float f;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "resizeOpt");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageWidth", Integer.valueOf(i));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageHeight", Integer.valueOf(i2));
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        int i3 = 0;
        if (LJIIZILJ()) {
            c1664430tJ0LIZ.LIZIZ("shouldUseOldRule");
            super.LJIILIIL(i, i2);
            View container = this.G;
            Intrinsics.checkNotNullExpressionValue(container, "container");
            ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.width = this.s.getLayoutParams().width;
                marginLayoutParams.height = this.s.getLayoutParams().height;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container, marginLayoutParams);
                View view = this.G;
                if (view != null) {
                    LJIJ(view, new ALambdaS40S0010000_33(true, 0));
                }
                c1664430tJ0LIZ.LIZJ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        if (i2 == 0) {
            f = 1.0f;
        } else {
            f = i / i2;
        }
        this.C = f;
        this.n.a = f;
        this.k.getAweme();
        SlidesFeedAlignAndDescConfigHelper.SingleRule singleRuleLIZJ = SlidesFeedAlignAndDescConfigHelper.LIZJ(this.C);
        int alignType = singleRuleLIZJ.getAlignType();
        this.k.getAweme();
        int iLIZ = SlidesFeedAlignAndDescConfigHelper.LIZ(this.a.getContext());
        int i4 = this.k.LJJIIJ;
        if (1 > i4 || i4 >= iLIZ) {
            C552300Leb.LIZLLL(this.H, iLIZ);
            i3 = alignType;
        }
        LJIJI(singleRuleLIZJ);
        super.LJIILIIL(i, i2);
        View container2 = this.G;
        Intrinsics.checkNotNullExpressionValue(container2, "container");
        ViewGroup.LayoutParams layoutParams2 = container2.getLayoutParams();
        if (layoutParams2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.width = this.s.getLayoutParams().width;
            marginLayoutParams2.height = this.s.getLayoutParams().height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container2, marginLayoutParams2);
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "alignType", Integer.valueOf(i3));
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "alignContainerHeight", Integer.valueOf(iLIZ));
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "imageRatio", Float.valueOf(this.C));
            c1664430tJ0LIZ.LIZJ();
            LJIILL(i3);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
