package com.ss.android.ugc.aweme.ml.video.channel.card;

import X.C09CB;
import X.C0M4N;
import X.C1687080ttX;
import X.C1701930uHU;
import X.C1702030uHe;
import X.C1B52;
import X.C1B6F;
import X.C2203451B5o;
import X.C2227308hI;
import Y.ACListenerS26S0200000_13;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelBannerBigCard extends C09CB {
    public final Fragment d;
    public DuxImageView e;
    public DuxTextView f;
    public DuxImageView g;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d25c3;
    }

    public MLChannelBannerBigCard(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = fragment;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof C1687080ttX) && !MLVBannerListExp.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCreateCard(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bnc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bnd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bnb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        MLChannelFirstBannerUtils.LIZIZ("banner_big_card_has_created", "");
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        C1687080ttX c1687080ttX;
        Aweme aweme;
        C0M4N dispatcher;
        int adapterPosition;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState, c2ItemViewHolder);
        C2Model mCurrentData = null;
        if (c2ItemViewHolder != null) {
            mCurrentData = c2ItemViewHolder.getMCurrentData();
        }
        if ((mCurrentData instanceof C1687080ttX) && (c1687080ttX = (C1687080ttX) mCurrentData) != null && (aweme = c1687080ttX.a) != null && (dispatcher = getDispatcher()) != null) {
            if (c2ItemViewHolder != null) {
                adapterPosition = c2ItemViewHolder.getAdapterPosition();
            } else {
                adapterPosition = 0;
            }
            dispatcher.Ej0(new C2203451B5o(aweme, "homepage_mediumvideo", adapterPosition, aweme.getDesc(), contextState.LIZIZ, this.d), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        QStateViewModel qStateViewModel;
        int adapterPosition;
        C1687080ttX c1687080ttX;
        Aweme aweme;
        UrlModel urlModel;
        View view;
        Integer numValueOf;
        View view2;
        if ((c2Model instanceof C1687080ttX) && (c1687080ttX = (C1687080ttX) c2Model) != null && (aweme = c1687080ttX.a) != null) {
            ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
            if (chanFeedVideoStruct != null) {
                urlModel = chanFeedVideoStruct.bigCardUrl;
            } else {
                urlModel = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            DuxImageView duxImageView = this.e;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                duxImageView = null;
            }
            lightenImageRequestBuilderLoad.with(duxImageView.getContext());
            DuxImageView duxImageView2 = this.e;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                duxImageView2 = null;
            }
            lightenImageRequestBuilderLoad.intoImageView(duxImageView2);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            DuxImageView duxImageView3 = this.e;
            if (duxImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                duxImageView3 = null;
            }
            if (c2ItemViewHolder != null) {
                view = c2ItemViewHolder.itemView;
            } else {
                view = null;
            }
            AFLambdaS331S0000000_33 aFLambdaS331S0000000_33 = AFLambdaS331S0000000_33.get$arr$(507);
            if (c2ItemViewHolder != null) {
                numValueOf = Integer.valueOf(c2ItemViewHolder.getAdapterPosition());
            } else {
                numValueOf = null;
            }
            C1B6F.LIZ(lightenImageRequestBuilderLoad, duxImageView3, view, MapsKt__MapsKt.emptyMap(), aweme, null, aFLambdaS331S0000000_33, null, null, null, numValueOf);
            DuxTextView duxTextView = this.f;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                duxTextView = null;
            }
            duxTextView.setText(aweme.getDesc());
            DuxImageView duxImageView4 = this.g;
            if (duxImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
                duxImageView4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView4, new ACListenerS26S0200000_13(this, aweme, 68));
            if (c2ItemViewHolder != null && (view2 = c2ItemViewHolder.itemView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS26S0200000_13(c2ItemViewHolder, aweme, 69));
            }
            if (!MLChannelFirstBannerUtils.LIZJ) {
                MLChannelFirstBannerUtils.LIZJ = true;
                MLChannelFirstBannerUtils.LJIJI(MLChannelFirstBannerUtils.LJII() + 1);
                MLChannelFirstBannerUtils.LJIIZILJ();
            }
        }
        PageMonitor.LIZIZ(c2Model);
        C0M4N dispatcher = getDispatcher();
        if ((dispatcher instanceof C1B52) && (qStateViewModel = (QStateViewModel) dispatcher) != null) {
            C1702030uHe c1702030uHe = C1702030uHe.LIZ;
            if (c2ItemViewHolder != null) {
                adapterPosition = c2ItemViewHolder.getAdapterPosition();
            } else {
                adapterPosition = -1;
            }
            c1702030uHe.LIZ(c2Model, adapterPosition, ((C1701930uHU) qStateViewModel.al1()).LIZJ);
        }
    }
}
