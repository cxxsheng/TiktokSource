package com.ss.android.ugc.aweme.feed.adapter;

import X.C0G0D;
import X.C1653210t0u;
import X.C1654600t39;
import X.C2227308hI;
import X.InterfaceC20176913qO;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.productcard.Extra;
import com.ss.android.ugc.aweme.feed.model.productcard.ProductCard;
import com.ss.android.ugc.aweme.feed.quick.uimodule.productcard.FeedProductCardModule;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class ProductCardViewHolder extends VideoViewHolder {
    public ViewStub k4;
    public FrameLayout l4;
    public FrameLayout m4;
    public SmartImageView n4;
    public CoverImageView o4;
    public final BaseFeedPlayerView p4;
    public QUIManager q4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJLIJ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        super.LJLIL();
        QUIManager qUIManager = this.q4;
        if (qUIManager != null) {
            qUIManager.unbind(FeedProductCardModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final FrameLayout LJJJLZIJ() {
        if (this.m4 == null) {
            LJLJI();
        }
        FrameLayout frameLayout = this.m4;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardVideoContainer");
            return null;
        }
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        if (this.m4 == null) {
            LJLJI();
        }
        FrameLayout frameLayout = this.m4;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardVideoContainer");
            return null;
        }
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        super.onDestroyView();
        BaseFeedPlayerView baseFeedPlayerView = this.p4;
        if (baseFeedPlayerView != null) {
            Intrinsics.checkNotNull(baseFeedPlayerView);
            baseFeedPlayerView.release();
            BaseFeedPlayerView baseFeedPlayerView2 = this.p4;
            Intrinsics.checkNotNull(baseFeedPlayerView2);
            baseFeedPlayerView2.LJIILJJIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        super.unBind();
        this.H0.b.setValue(Boolean.FALSE);
        BaseFeedPlayerView baseFeedPlayerView = this.p4;
        Intrinsics.checkNotNull(baseFeedPlayerView);
        baseFeedPlayerView.unBind();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIZ() {
        super.LJJIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id._4le_res_0x7f0ac675).setVisibility(8);
        if (this.q4 == null) {
            this.q4 = new QUIManager();
        }
        QUIManager qUIManager = this.q4;
        if (qUIManager != null) {
            C1653210t0u c1653210t0u = this.G3;
            Intrinsics.checkNotNullExpressionValue(c1653210t0u, "getVideoPlayerView(...)");
            Context context = this.I;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            FeedProductCardModule feedProductCardModule = new FeedProductCardModule(c1653210t0u, (Activity) context);
            Context context2 = this.I;
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            qUIManager.init(feedProductCardModule, context2);
        }
        FrameLayout frameLayout = this.l4;
        View viewRootView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCardContainer");
            frameLayout = null;
        }
        QUIManager qUIManager2 = this.q4;
        if (qUIManager2 != null) {
            viewRootView = qUIManager2.rootView();
        }
        frameLayout.addView(viewRootView);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJLJ() {
        if (this.mAweme.getVideo() != null) {
            double height = r2.getHeight() / r2.getWidth();
            int screenWidth = ScreenUtils.getScreenWidth(this.I);
            Intrinsics.checkNotNullExpressionValue(this.I, "getContext(...)");
            int iDp2Px = (int) (height * (screenWidth - DimensUtilKt.dp2Px(r1, 24.0f)));
            FrameLayout frameLayout = this.m4;
            SmartImageView smartImageView = null;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardVideoContainer");
                frameLayout = null;
            }
            frameLayout.getLayoutParams().height = iDp2Px;
            SmartImageView smartImageView2 = this.n4;
            if (smartImageView2 != null) {
                smartImageView = smartImageView2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("productCover");
            }
            smartImageView.getLayoutParams().height = iDp2Px;
        }
    }

    public final void LJLJI() {
        ViewStub viewStub = this.k4;
        if (viewStub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProductCardViewStub");
            viewStub = null;
        }
        View viewInflate = viewStub.inflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ur1);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.l4 = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.usg);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        FrameLayout frameLayout2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(frameLayout2, "<set-?>");
        this.m4 = frameLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uso);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(smartImageView, "<set-?>");
        this.n4 = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uru);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        CoverImageView coverImageView = (CoverImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(coverImageView, "<set-?>");
        this.o4 = coverImageView;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void bindView() {
        super.bindView();
        QUIManager qUIManager = this.q4;
        if (qUIManager != null) {
            qUIManager.bind(FeedProductCardModule.class, this.H2);
        }
        this.A.setVisibility(8);
        int screenWidth = ScreenUtils.getScreenWidth(this.I);
        Context context = this.I;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDp2Px = screenWidth - DimensUtilKt.dp2Px(context, 24.0f);
        FrameLayout frameLayout = this.l4;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCardContainer");
            frameLayout = null;
        }
        frameLayout.getLayoutParams().width = iDp2Px;
        FrameLayout frameLayout3 = this.l4;
        if (frameLayout3 != null) {
            frameLayout2 = frameLayout3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mCardContainer");
        }
        frameLayout2.getLayoutParams().height = iDp2Px;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIL(View view) {
        new ProductCardViewHolder_ViewBinding(this, view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20176913qO interfaceC20176913qO = new InterfaceC20176913qO() { // from class: X.0t13
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        };
        C1654600t39 c1654600t39 = C1654600t39.LIZ;
        VideoPinchViewContainer mPlayerContainer = this.D;
        Intrinsics.checkNotNullExpressionValue(mPlayerContainer, "mPlayerContainer");
        c1654600t39.getClass();
        BaseFeedPlayerView baseFeedPlayerViewLIZ = C1654600t39.LIZ(mPlayerContainer, this, params, interfaceC20176913qO);
        this.p4 = baseFeedPlayerViewLIZ;
        this.H2.mProductFeedPlayerView = baseFeedPlayerViewLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJL(Video video) {
        String goodsCardStyle;
        String backgroundPicUrl;
        ProductCard productCard;
        Extra extra;
        String backgroundPicUrl2;
        ProductCard productCard2;
        Extra extra2;
        ProductCard productCard3;
        Extra extra3;
        CoverImageView coverImageView = null;
        if (video != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(video.getOriginCover()));
            lightenImageRequestBuilderLoad.callerId("VideoViewHolder");
            SmartImageView smartImageView = this.n4;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("productCover");
                smartImageView = null;
            }
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        Aweme aweme = this.mAweme;
        if (aweme != null && (productCard3 = aweme.productCard) != null && (extra3 = productCard3.getExtra()) != null) {
            goodsCardStyle = extra3.getGoodsCardStyle();
        } else {
            goodsCardStyle = null;
        }
        if (Intrinsics.areEqual(goodsCardStyle, "2")) {
            Aweme aweme2 = this.mAweme;
            if (aweme2 != null && (productCard2 = aweme2.productCard) != null && (extra2 = productCard2.getExtra()) != null) {
                backgroundPicUrl = extra2.getBackgroundPicUrl();
            } else {
                backgroundPicUrl = null;
            }
            if (!TextUtils.isEmpty(backgroundPicUrl)) {
                CoverImageView coverImageView2 = this.o4;
                if (coverImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundCover");
                    coverImageView2 = null;
                }
                coverImageView2.setVisibility(0);
                Aweme aweme3 = this.mAweme;
                if (aweme3 != null && (productCard = aweme3.productCard) != null && (extra = productCard.getExtra()) != null && (backgroundPicUrl2 = extra.getBackgroundPicUrl()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(backgroundPicUrl2);
                    lightenImageRequestBuilderLoad2.callerId("VideoViewHolder");
                    CoverImageView coverImageView3 = this.o4;
                    if (coverImageView3 != null) {
                        coverImageView = coverImageView3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("backgroundCover");
                    }
                    lightenImageRequestBuilderLoad2.into(coverImageView);
                    lightenImageRequestBuilderLoad2.display();
                    return;
                }
                return;
            }
        }
        CoverImageView coverImageView4 = this.o4;
        if (coverImageView4 != null) {
            coverImageView = coverImageView4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundCover");
        }
        coverImageView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String aid;
        Integer numValueOf;
        String promotionId;
        String productId;
        String authorUid;
        ProductCard productCard;
        ProductCard productCard2;
        ProductCard productCard3;
        super.onViewHolderSelected(i);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        String eventType = this.H2.getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("source_page", eventType);
        Aweme aweme = this.mAweme;
        Long lValueOf = null;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("follow_status", C0G0D.LJI(numValueOf));
        Aweme aweme3 = this.mAweme;
        if (aweme3 != null && (productCard3 = aweme3.productCard) != null) {
            lValueOf = Long.valueOf(productCard3.getPromotionSource());
        }
        eventMapBuilderNewBuilder.appendParam("commodity_type", C0G0D.LJII(lValueOf));
        Aweme aweme4 = this.mAweme;
        if (aweme4 == null || (productCard2 = aweme4.productCard) == null || (promotionId = productCard2.getPromotionId()) == null) {
            promotionId = "";
        }
        eventMapBuilderNewBuilder.appendParam("commodity_id", promotionId);
        Aweme aweme5 = this.mAweme;
        if (aweme5 == null || (productCard = aweme5.productCard) == null || (productId = productCard.getProductId()) == null) {
            productId = "";
        }
        eventMapBuilderNewBuilder.appendParam("product_id", productId);
        eventMapBuilderNewBuilder.appendParam("ecom_entrance_form", "shop_product_video");
        Aweme aweme6 = this.mAweme;
        if (aweme6 != null && (authorUid = aweme6.getAuthorUid()) != null) {
            str = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_product", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.ProductCardViewHolder", "com.ss.android.ugc.aweme.feed.adapter.ProductCardViewHolder", "onViewHolderSelected", "(I)V", "0");
    }
}
