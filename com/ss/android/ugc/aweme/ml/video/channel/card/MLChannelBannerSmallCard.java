package com.ss.android.ugc.aweme.ml.video.channel.card;

import X.AbstractC1700400uF1;
import X.AnonymousClass0976;
import X.C0M4N;
import X.C1B6F;
import X.C2203451B5o;
import X.C2227308hI;
import X.C945490abQ;
import Y.ACListenerS14S0300000_13;
import Y.ACListenerS26S0200000_13;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt2;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLBannerCoverPreloadExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.C2PreloadConfigExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.RealTimeBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelBannerSmallCard extends AbstractC1700400uF1 {
    public final Fragment d;
    public MLCoverLoadWithColorImageView e;
    public DuxTextView f;
    public DuxImageView g;
    public TextView h;
    public DuxImageView i;
    public TextView j;
    public DuxImageView k;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d25c8;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C945490abQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLChannelBannerSmallCard(Fragment fragmentt) {
        super(fragmentt);
        Intrinsics.checkNotNullParameter(fragmentt, "fragmentt");
        this.d = fragmentt;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCreateCard(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        if (CardUIOpt2.LIZ()) {
            AnonymousClass0976.LJFF(4, itemView);
        } else {
            AnonymousClass0976.LJFF(8, itemView);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bos);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (MLCoverLoadWithColorImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bov);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bor);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.boq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bop);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.k = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        MLChannelFirstBannerUtils.LIZIZ("banner_small_card_has_created", "");
    }

    @Override // X.InterfaceC1700700uFV
    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new C2ItemViewHolder(itemView, card);
    }

    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        C945490abQ c945490abQ;
        Aweme aweme;
        C0M4N dispatcher;
        int adapterPosition;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState, c2ItemViewHolder);
        C2Model mCurrentData = null;
        if (c2ItemViewHolder != null) {
            mCurrentData = c2ItemViewHolder.getMCurrentData();
        }
        if ((mCurrentData instanceof C945490abQ) && (c945490abQ = (C945490abQ) mCurrentData) != null && (aweme = c945490abQ.a) != null && (dispatcher = getDispatcher()) != null) {
            if (c2ItemViewHolder != null) {
                adapterPosition = c2ItemViewHolder.getAdapterPosition();
            } else {
                adapterPosition = 0;
            }
            dispatcher.Ej0(new C2203451B5o(aweme, "homepage_mediumvideo", adapterPosition, aweme.getDesc(), contextState.LIZIZ, this.d), false);
        }
    }

    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        C945490abQ c945490abQ;
        Aweme aweme;
        Integer numValueOf;
        String strLJIIL;
        UrlModel urlModel;
        CacheChoice cacheChoice;
        ImagePiplinePriority imagePiplinePriority;
        View view;
        Integer numValueOf2;
        boolean z;
        View view2;
        String str;
        if ((c2Model instanceof C945490abQ) && (c945490abQ = (C945490abQ) c2Model) != null && (aweme = c945490abQ.a) != null) {
            Map<String, String> mlVideoBannerStruct = aweme.mlVideoBannerStruct;
            Intrinsics.checkNotNullExpressionValue(mlVideoBannerStruct, "mlVideoBannerStruct");
            if (c2ItemViewHolder != null) {
                numValueOf = Integer.valueOf(c2ItemViewHolder.getAdapterPosition());
            } else {
                numValueOf = null;
            }
            mlVideoBannerStruct.put("showOrder", String.valueOf(numValueOf));
            Pair<Integer, Integer> pairLIZLLL = AnonymousClass0976.LIZLLL(aweme);
            if (pairLIZLLL == null) {
                return;
            }
            MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView = this.e;
            if (mLCoverLoadWithColorImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                mLCoverLoadWithColorImageView = null;
            }
            ViewGroup.LayoutParams layoutParams = mLCoverLoadWithColorImageView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = pairLIZLLL.getSecond().intValue();
            MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView2 = this.e;
            if (mLCoverLoadWithColorImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                mLCoverLoadWithColorImageView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mLCoverLoadWithColorImageView2, layoutParams);
            if (MLBannerCoverPreloadExp.LIZ()) {
                strLJIIL = C2PreloadConfigExp.LIZJ.LJIIL();
            } else {
                strLJIIL = null;
            }
            ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
            if (chanFeedVideoStruct != null) {
                urlModel = chanFeedVideoStruct.smallCardUrl;
            } else {
                urlModel = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.LJJJ = true;
            if (strLJIIL == null) {
                cacheChoice = CacheChoice.DEFAULT;
            } else {
                cacheChoice = CacheChoice.CUSTOM;
            }
            lightenImageRequestBuilderLoad.LJJIJ = cacheChoice;
            lightenImageRequestBuilderLoad.LJJJJI = strLJIIL;
            if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
                imagePiplinePriority = ImagePiplinePriority.HIGH;
            } else {
                imagePiplinePriority = ImagePiplinePriority.MEDIUM;
            }
            lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
            lightenImageRequestBuilderLoad.resize(pairLIZLLL.getFirst().intValue(), pairLIZLLL.getSecond().intValue());
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView3 = this.e;
            if (mLCoverLoadWithColorImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                mLCoverLoadWithColorImageView3 = null;
            }
            lightenImageRequestBuilderLoad.into(mLCoverLoadWithColorImageView3.getRealImageView());
            MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView4 = this.e;
            if (mLCoverLoadWithColorImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                mLCoverLoadWithColorImageView4 = null;
            }
            lightenImageRequestBuilderLoad.with(mLCoverLoadWithColorImageView4.getContext());
            MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView5 = this.e;
            if (mLCoverLoadWithColorImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
                mLCoverLoadWithColorImageView5 = null;
            }
            SmartImageView realImageView = mLCoverLoadWithColorImageView5.getRealImageView();
            if (c2ItemViewHolder != null) {
                view = c2ItemViewHolder.itemView;
            } else {
                view = null;
            }
            AFLambdaS331S0000000_33 aFLambdaS331S0000000_33 = AFLambdaS331S0000000_33.get$arr$(508);
            if (c2ItemViewHolder != null) {
                numValueOf2 = Integer.valueOf(c2ItemViewHolder.getAdapterPosition());
            } else {
                numValueOf2 = null;
            }
            C1B6F.LIZ(lightenImageRequestBuilderLoad, realImageView, view, MapsKt__MapsKt.emptyMap(), aweme, null, aFLambdaS331S0000000_33, null, null, null, numValueOf2);
            DuxTextView duxTextView = this.f;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                duxTextView = null;
            }
            duxTextView.setText(aweme.getDesc());
            if (pairLIZLLL.getFirst().intValue() > pairLIZLLL.getSecond().intValue()) {
                TextView textView = this.j;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moreTipView");
                    textView = null;
                }
                textView.setVisibility(0);
                DuxImageView duxImageView = this.k;
                if (duxImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moreTipIcon");
                    duxImageView = null;
                }
                duxImageView.setVisibility(0);
                DuxTextView duxTextView2 = this.f;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleView");
                    duxTextView2 = null;
                }
                duxTextView2.setLines(2);
            } else {
                TextView textView2 = this.j;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moreTipView");
                    textView2 = null;
                }
                textView2.setVisibility(8);
                DuxImageView duxImageView2 = this.k;
                if (duxImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moreTipIcon");
                    duxImageView2 = null;
                }
                duxImageView2.setVisibility(8);
            }
            Map<String, String> map = aweme.mlVideoBannerStruct;
            if (map != null && (str = map.get("showActivityTags")) != null && Integer.parseInt(str) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                DuxImageView duxImageView3 = this.i;
                if (duxImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomLayerView");
                } else {
                    duxImageView3.setVisibility(0);
                }
                TextView textView3 = this.h;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activityTagView");
                } else {
                    textView3.setVisibility(0);
                }
            } else {
                DuxImageView duxImageView4 = this.i;
                if (duxImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomLayerView");
                } else {
                    duxImageView4.setVisibility(8);
                }
                TextView textView4 = this.h;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activityTagView");
                } else {
                    textView4.setVisibility(8);
                }
            }
            DuxImageView duxImageView5 = this.g;
            if (duxImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
                duxImageView5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView5, new ACListenerS14S0300000_13(c2ItemViewHolder, this, aweme, 14));
            if (c2ItemViewHolder != null && (view2 = c2ItemViewHolder.itemView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS26S0200000_13(c2ItemViewHolder, aweme, 71));
            }
            if (!MLChannelFirstBannerUtils.LIZJ) {
                MLChannelFirstBannerUtils.LIZJ = true;
                if (MLVBannerListExp.LIZJ()) {
                    String aid = aweme.getAid();
                    if (aid != null) {
                        RealTimeBannerUtils.LIZJ(aid);
                    }
                } else {
                    MLChannelFirstBannerUtils.LJIJI(MLChannelFirstBannerUtils.LJII() + 1);
                }
                MLChannelFirstBannerUtils.LJIIZILJ();
            }
        }
        PageMonitor.LIZIZ(c2Model);
    }
}
