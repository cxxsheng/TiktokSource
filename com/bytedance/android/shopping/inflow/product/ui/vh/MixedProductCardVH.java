package com.bytedance.android.shopping.inflow.product.ui.vh;

import X.C0D8M;
import X.C0D8N;
import X.C0DNB;
import X.C0DNM;
import X.C0DNQ;
import X.C0DQO;
import X.C0XNL;
import X.C20620215fh;
import X.C319020CVt;
import X.C338810D9w;
import X.C338820D9x;
import X.C342030DMg;
import X.C342090DMm;
import X.C342200DMx;
import X.C342250DNc;
import X.C342290DNg;
import X.InterfaceC342360DNn;
import X.InterfaceC344340DVd;
import Y.ACListenerS44S0100000_7;
import Y.AConsumerS95S0100000_7;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.inflow.cardui.mixed.productcard.indicator.MixedProductCardProgressIndicator;
import com.bytedance.android.shopping.inflow.cardui.mixed.productcard.pricesale.MixedProductCardPriceView;
import com.bytedance.android.shopping.inflow.cardui.mixed.productcard.recreason.MixedProductCardRecReason;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityComment;
import com.bytedance.android.shopping.inflow.cardui.product.header.ProductCardHeader;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.data.impression.ImpressionApi;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.ui.vh.MixedProductCardVH;
import com.bytedance.android.shopping.inflow.product.viewmodel.MixedProductFeedViewModel;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.android.shopping.widget.banner.PrimeHorizontalRecyclerView;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class MixedProductCardVH extends JediSimpleViewHolder<MixedFeedCard> implements View.OnClickListener {
    public final C0DNB a;
    public final HashMap<PromotionProductStruct, C20620215fh> b;
    public final Lazy c;
    public MixedFeedCard d;
    public boolean e;
    public BtmItemBuilder f;
    public BtmItemBuilder g;
    public BtmItemBuilder h;
    public BtmItemBuilder i;
    public BtmItemBuilder j;
    public BtmItemBuilder k;
    public BtmItemBuilder l;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final MixedProductFeedViewModel i2() {
        return (MixedProductFeedViewModel) this.c.getValue();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onStop() {
        super.onStop();
        this.a.getProgressIndicator().LIZIZ();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onResume() {
        FeedCardProduct promotion;
        super.onResume();
        MixedFeedCard mixedFeedCard = this.d;
        if (mixedFeedCard != null && (promotion = mixedFeedCard.getPromotion()) != null && promotion.getProduct() != null && this.e) {
            this.a.getProgressIndicator().LIZ();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, MixedProductCardVH.class.getName());
            h2(this, view);
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [X.0DNL] */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public final void onBind(MixedFeedCard item) {
        PromotionProductStruct product;
        int size;
        String discountContent;
        FeedCardProduct promotion;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        List<ECUrlModel> images;
        MixedFeedCard mixedFeedCard;
        FeedCardProduct promotion2;
        PromotionProductStruct product3;
        PromotionProductBaseStruct baseInfo2;
        List<ECUrlModel> images2;
        ECUrlModel eCUrlModel;
        List<ECUrlModel> images3;
        List<ECUrlModel> images4;
        ECUrlModel eCUrlModel2;
        Intrinsics.checkNotNullParameter(item, "item");
        this.d = item;
        FeedCardProduct promotion3 = item.getPromotion();
        FeedCardProduct promotion4 = item.getPromotion();
        if (promotion4 != null && (product = promotion4.getProduct()) != null) {
            C20620215fh c20620215fh = this.b.get(product);
            if (c20620215fh == null) {
                c20620215fh = new C20620215fh();
                this.b.put(product, c20620215fh);
            }
            C338820D9x c338820D9xLIZ = C338810D9w.LIZ(product);
            PromotionProductBaseStruct baseInfo3 = product.getBaseInfo();
            if (baseInfo3 != null && (images4 = baseInfo3.getImages()) != null && (eCUrlModel2 = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(images4, 0)) != null) {
                ECFrescoHelper.LIZ(this.a.getBackground(), eCUrlModel2.getFirstUrl());
            }
            this.a.getHeader().LIZ(product, c20620215fh.LIZ, c20620215fh.LIZIZ, null);
            if (item.isFake()) {
                this.a.getBottomContainer().setVisibility(4);
                return;
            }
            this.a.getBottomContainer().setVisibility(0);
            MixedProductCardProgressIndicator progressIndicator = this.a.getProgressIndicator();
            PrimeHorizontalRecyclerView recyclerView = this.a.getHeader().getRecyclerView();
            PromotionProductBaseStruct baseInfo4 = product.getBaseInfo();
            if (baseInfo4 != null && (images3 = baseInfo4.getImages()) != null) {
                size = images3.size();
            } else {
                size = 0;
            }
            int i = c20620215fh.LIZ;
            boolean z = c20620215fh.LIZIZ;
            progressIndicator.getClass();
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            progressIndicator.a = recyclerView;
            progressIndicator.c = size;
            progressIndicator.d = i;
            progressIndicator.j = z;
            progressIndicator.b.setup(size);
            if (i == size - 1) {
                progressIndicator.b.setFillCurrent(true);
                progressIndicator.j = true;
            } else {
                progressIndicator.b.setFillCurrent(false);
                progressIndicator.j = false;
            }
            progressIndicator.b.LIZIZ(0.0f, i);
            MixedProductCardPriceView price = this.a.getPrice();
            if (promotion3 != null) {
                discountContent = promotion3.getDiscountContent();
            } else {
                discountContent = null;
            }
            price.LIZ(c338820D9xLIZ, discountContent);
            this.a.getTitle().LIZ(product, c338820D9xLIZ);
            MixedProductCardRecReason recReason = this.a.getRecReason();
            Intrinsics.checkNotNull(promotion3);
            recReason.LIZ(promotion3);
            this.a.getAbilityBar().LIZ(product, c20620215fh.LIZJ, Contants$InflowType.MIXED_INFLOW_PRODUCT);
            MixedFeedCard mixedFeedCard2 = this.d;
            if (mixedFeedCard2 != null && (promotion = mixedFeedCard2.getPromotion()) != null && (product2 = promotion.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null && (images = baseInfo.getImages()) != null && images.size() > 1 && (mixedFeedCard = this.d) != null && (promotion2 = mixedFeedCard.getPromotion()) != null && (product3 = promotion2.getProduct()) != null && (baseInfo2 = product3.getBaseInfo()) != null && (images2 = baseInfo2.getImages()) != null && (eCUrlModel = images2.get(1)) != null) {
                final ?? r3 = new ECFrescoHelper.Callback() { // from class: X.0DNL
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onFailure(Exception exc) {
                    }

                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        if (dataSource != null) {
                            dataSource.close();
                        }
                    }
                };
                final ImageRequest[] imageRequestArrLIZJ = ECFrescoHelper.LIZJ(eCUrlModel, null, new IterativeBoxBlurPostProcessor(2, 24));
                final ImagePipeline imagePipeline = Fresco.getImagePipeline();
                ECFrescoHelper.LIZLLL(imagePipeline, imageRequestArrLIZJ, 0, new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0z4m
                    public int LIZ = 1;

                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        r3.onSuccess(dataSource);
                    }

                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        Throwable failureCause = dataSource.getFailureCause();
                        ImagePipeline imagePipeline2 = imagePipeline;
                        ImageRequest[] imageRequestArr = imageRequestArrLIZJ;
                        int i2 = this.LIZ;
                        this.LIZ = i2 + 1;
                        if (!ECFrescoHelper.LIZLLL(imagePipeline2, imageRequestArr, i2, this)) {
                            r3.onFailure(new RuntimeException(failureCause));
                        }
                    }
                });
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c0214.d9024_i");
        sb.append(getAdapterPosition() + 1);
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = Boolean.TRUE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strRelease, bool);
        btmItemBuilder.withView(this.a);
        this.f = btmItemBuilder;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("c72469.d6185_i");
        sb2.append(getAdapterPosition() + 1);
        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(StringBuilderCache.release(sb2), bool);
        btmItemBuilder2.withView(this.a.getAbilityBar().getAbilityBuyAndCart());
        this.g = btmItemBuilder2;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("c72469.d9367_i");
        sb3.append(getAdapterPosition() + 1);
        String strRelease2 = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNull(strRelease2);
        BtmItemBuilder btmItemBuilder3 = new BtmItemBuilder(strRelease2, bool);
        btmItemBuilder3.withView(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart());
        this.h = btmItemBuilder3;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("c72469.d3627_i");
        sb4.append(getAdapterPosition() + 1);
        String strRelease3 = StringBuilderCache.release(sb4);
        Boolean bool2 = Boolean.FALSE;
        BtmItemBuilder btmItemBuilder4 = new BtmItemBuilder(strRelease3, bool2);
        btmItemBuilder4.withView(this.a.getAbilityBar().getAbilityCollect());
        this.i = btmItemBuilder4;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("c72469.d4430_i");
        sb5.append(getAdapterPosition() + 1);
        BtmItemBuilder btmItemBuilder5 = new BtmItemBuilder(StringBuilderCache.release(sb5), bool2);
        btmItemBuilder5.withView(this.a.getAbilityBar().getAbilityShare());
        this.j = btmItemBuilder5;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("c72469.d76152_i");
        sb6.append(getAdapterPosition() + 1);
        BtmItemBuilder btmItemBuilder6 = new BtmItemBuilder(StringBuilderCache.release(sb6), bool);
        btmItemBuilder6.withView(this.a.getAbilityBar().getAbilityComment());
        this.k = btmItemBuilder6;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("c72469.d2028_i");
        sb7.append(getAdapterPosition() + 1);
        BtmItemBuilder btmItemBuilder7 = new BtmItemBuilder(StringBuilderCache.release(sb7), bool);
        btmItemBuilder7.withView(this.a.getAbilityBar().getAbilityShop());
        this.l = btmItemBuilder7;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("c72469.d6185_i");
        sb8.append(getAdapterPosition() + 1);
        new BtmItemBuilder(StringBuilderCache.release(sb8), bool).withView(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityBuy());
    }

    public final void k2(boolean z) {
        String productId;
        Integer type;
        Object objCreateFailure;
        C342200DMx c342200DMx;
        C342200DMx c342200DMx2;
        C342200DMx c342200DMx3;
        C342200DMx c342200DMx4;
        C342200DMx c342200DMx5;
        Single<CommerceBaseResponse> singleImpressionReport;
        Single singleIo2main;
        FeedCardProduct promotion;
        PromotionProductStruct product;
        PromotionProductBaseStruct baseInfo;
        FeedCardProduct promotion2;
        PromotionProductStruct product2;
        MixedFeedCard mixedFeedCard;
        FeedCardProduct promotion3;
        PromotionProductStruct product3;
        PromotionProductBaseStruct baseInfo2;
        String productId2;
        C342200DMx c342200DMx6;
        String updateProductIdLogExtra;
        MixedFeedCard mixedFeedCard2 = this.d;
        if (mixedFeedCard2 != null && mixedFeedCard2.isFake()) {
            return;
        }
        this.e = z;
        MixedProductFeedViewModel mixedProductFeedViewModelI2 = i2();
        Integer numCl1 = mixedProductFeedViewModelI2.cl1(this.d);
        if (numCl1 != null) {
            int iIntValue = numCl1.intValue();
            int i = mixedProductFeedViewModelI2.j;
            if (i == -1) {
                mixedProductFeedViewModelI2.j = iIntValue;
            } else if (iIntValue != i) {
                if (iIntValue > i) {
                    C342200DMx c342200DMx7 = mixedProductFeedViewModelI2.d;
                    if (c342200DMx7 != null) {
                        c342200DMx7.LJIIIIZZ(i);
                    }
                } else {
                    C342200DMx c342200DMx8 = mixedProductFeedViewModelI2.d;
                    if (c342200DMx8 != null) {
                        c342200DMx8.LJIIIZ(i);
                    }
                }
                mixedProductFeedViewModelI2.j = iIntValue;
            }
        }
        if (!this.e) {
            this.a.getProgressIndicator().LIZIZ();
            return;
        }
        if (z && (mixedFeedCard = this.d) != null && (promotion3 = mixedFeedCard.getPromotion()) != null && (product3 = promotion3.getProduct()) != null && (baseInfo2 = product3.getBaseInfo()) != null && (productId2 = baseInfo2.getProductId()) != null && (c342200DMx6 = i2().d) != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            InFeedParams inFeedParams = i2().b;
            if (inFeedParams == null || (updateProductIdLogExtra = inFeedParams.getUpdateProductIdLogExtra(productId2)) == null) {
                updateProductIdLogExtra = "";
            }
            pairArr[0] = TuplesKt.to("label_info", updateProductIdLogExtra);
            c342200DMx6.LIZ(pairArr);
        }
        MixedFeedCard mixedFeedCard3 = this.d;
        if (mixedFeedCard3 != null && (promotion2 = mixedFeedCard3.getPromotion()) != null && (product2 = promotion2.getProduct()) != null) {
            C20620215fh c20620215fh = this.b.get(product2);
            if (c20620215fh != null && !c20620215fh.LIZIZ) {
                this.a.getProgressIndicator().LIZ();
            }
            ProductCardAbilityComment abilityComment = this.a.getAbilityBar().getAbilityComment();
            if (C342250DNc.LIZ(abilityComment) && c20620215fh != null && !c20620215fh.LIZJ) {
                abilityComment.LIZLLL(product2);
                c20620215fh.LIZJ = true;
            }
        }
        MixedFeedCard mixedFeedCard4 = this.d;
        if (mixedFeedCard4 != null) {
            FeedCard feedCardLIZ = C0DNQ.LIZ(mixedFeedCard4);
            C342200DMx c342200DMx9 = i2().d;
            if (c342200DMx9 != null) {
                MixedFeedCard mixedFeedCard5 = this.d;
                if (mixedFeedCard5 != null && !c342200DMx9.c.contains(mixedFeedCard5)) {
                    c342200DMx9.c.add(mixedFeedCard5);
                } else {
                    return;
                }
            }
            C0DNM c0dnm = new C0DNM(null, null);
            MixedFeedCard mixedFeedCard6 = this.d;
            if (mixedFeedCard6 != null && (promotion = mixedFeedCard6.getPromotion()) != null && (product = promotion.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            c0dnm.LIZ(productId);
            MixedFeedCard mixedFeedCard7 = this.d;
            if (mixedFeedCard7 != null) {
                type = mixedFeedCard7.getType();
            } else {
                type = null;
            }
            c0dnm.LIZIZ(type);
            ArrayList arrayList = new ArrayList();
            arrayList.add(0, c0dnm);
            ImpressionApi.LIZ.getClass();
            try {
                objCreateFailure = (ImpressionApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", ImpressionApi.class);
                if (objCreateFailure == null) {
                    C0DQO.LIZJ("mixed_product_feed_impression_api");
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.inf6.com.dat.imp4.imp25", "c", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            ImpressionApi impressionApi = (ImpressionApi) objCreateFailure;
            if (impressionApi != null && (singleImpressionReport = impressionApi.impressionReport(new C0D8M(new C319020CVt("homepage_half_immersion_inner"), new C0D8N("mall__immersion"), arrayList))) != null && (singleIo2main = SchedulerUtilKt.io2main(singleImpressionReport)) != null) {
                singleIo2main.subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(227), 77), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(228), 77));
            }
            Integer numCl12 = i2().cl1(this.d);
            if (numCl12 != null) {
                int iIntValue2 = numCl12.intValue();
                C342200DMx c342200DMx10 = i2().d;
                if (c342200DMx10 != null) {
                    c342200DMx10.LJIIZILJ(iIntValue2, null);
                }
                C342200DMx c342200DMx11 = i2().d;
                if (c342200DMx11 != null) {
                    c342200DMx11.LJJ(iIntValue2, this.f, feedCardLIZ);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityShop()) && (c342200DMx5 = i2().d) != null) {
                    c342200DMx5.LJJIIJ(iIntValue2, null, null);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityComment()) && (c342200DMx4 = i2().d) != null) {
                    c342200DMx4.LJIILL(iIntValue2, null, null);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityShare()) && (c342200DMx3 = i2().d) != null) {
                    c342200DMx3.LJJIFFI(iIntValue2, null, null);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityCollect()) && (c342200DMx2 = i2().d) != null) {
                    c342200DMx2.LJIILIIL(iIntValue2, null, null);
                }
                if (C342250DNc.LIZ(this.a.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart()) && (c342200DMx = i2().d) != null) {
                    c342200DMx.LJII(iIntValue2, null, null);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixedProductCardVH(C0DNB card, HashMap<PromotionProductStruct, C20620215fh> viewStatusMap) {
        super(card);
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(viewStatusMap, "viewStatusMap");
        this.a = card;
        this.b = viewStatusMap;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MixedProductFeedViewModel.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 39));
        ACListenerS44S0100000_7 aCListenerS44S0100000_7 = new ACListenerS44S0100000_7(this, 48);
        card.getHeader().LIZIZ(new InterfaceC342360DNn() { // from class: X.0DNC
            @Override // X.InterfaceC342360DNn
            public final void LIZ(int i, boolean z, boolean z2) {
                boolean zBooleanValue;
                int iIntValue;
                FeedCardProduct promotion;
                PromotionProductStruct product;
                C20620215fh c20620215fh;
                FeedCardProduct promotion2;
                PromotionProductStruct product2;
                PromotionProductBaseStruct baseInfo;
                List<ECUrlModel> images;
                Integer numValueOf;
                MixedFeedCard mixedFeedCard;
                FeedCardProduct promotion3;
                PromotionProductStruct product3;
                PromotionProductBaseStruct baseInfo2;
                List<ECUrlModel> images2;
                ECUrlModel eCUrlModel;
                String firstUrl;
                Function1<Integer, Boolean> selectListener = this.LIZ.a.getProgressIndicator().getSelectListener();
                if (selectListener != null) {
                    zBooleanValue = selectListener.invoke(Integer.valueOf(i)).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                MixedFeedCard mixedFeedCard2 = this.LIZ.d;
                if (mixedFeedCard2 != null && (promotion2 = mixedFeedCard2.getPromotion()) != null && (product2 = promotion2.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null && (images = baseInfo.getImages()) != null && (numValueOf = Integer.valueOf(images.size())) != null) {
                    MixedProductCardVH mixedProductCardVH = this.LIZ;
                    if (i < numValueOf.intValue() && (mixedFeedCard = mixedProductCardVH.d) != null && (promotion3 = mixedFeedCard.getPromotion()) != null && (product3 = promotion3.getProduct()) != null && (baseInfo2 = product3.getBaseInfo()) != null && (images2 = baseInfo2.getImages()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(images2, i)) != null && (firstUrl = eCUrlModel.getFirstUrl()) != null) {
                        ECFrescoHelper.LIZ(mixedProductCardVH.a.getBackground(), firstUrl);
                    }
                }
                MixedFeedCard mixedFeedCard3 = this.LIZ.d;
                if (mixedFeedCard3 != null && (promotion = mixedFeedCard3.getPromotion()) != null && (product = promotion.getProduct()) != null && (c20620215fh = this.LIZ.b.get(product)) != null) {
                    c20620215fh.LIZ = i;
                    c20620215fh.LIZIZ = z;
                }
                Integer numCl1 = this.LIZ.i2().cl1(this.LIZ.d);
                if (numCl1 != null) {
                    iIntValue = numCl1.intValue();
                } else {
                    iIntValue = -1;
                }
                C342200DMx c342200DMx = this.LIZ.i2().d;
                if (c342200DMx != null) {
                    c342200DMx.LJJII(i, iIntValue, zBooleanValue, null);
                }
            }
        }, aCListenerS44S0100000_7, new InterfaceC344340DVd() { // from class: X.0DNE
            @Override // X.InterfaceC344340DVd
            public final void LIZ() {
                MixedProductFeedViewModel mixedProductFeedViewModelI2 = this.LIZ.i2();
                MixedProductCardVH mixedProductCardVH = this.LIZ;
                mixedProductFeedViewModelI2.bl1(mixedProductCardVH.d, "头图", mixedProductCardVH.f);
            }
        });
        ProductCardHeader header = card.getHeader();
        header.b.setVisibility(8);
        header.c.setVisibility(8);
        header.d.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(card.getPrice(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(card.getTitle(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(card.getRecReason(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(card.getAbilityBar().getAbilityShop(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(card.getAbilityBar().getAbilityComment(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(card.getAbilityBar().getAbilityShare(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(card.getAbilityBar().getAbilityCollect(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(card.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(card.getAbilityBar().getAbilityBuyAndCart().getAbilityBuy(), this);
    }

    public static void h2(MixedProductCardVH mixedProductCardVH, View view) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String promotionId;
        FeedCardProduct product;
        PromotionProductStruct product2;
        PromotionProductBaseStruct baseInfo;
        FeedCard feedCardLIZ;
        String strLIZ;
        C342030DMg respExtra;
        Map<String, Object> tracker;
        FeedCard feedCardLIZ2;
        FeedCard feedCardLIZ3;
        FeedCard feedCardLIZ4;
        String simpleName = null;
        if (Intrinsics.areEqual(view, mixedProductCardVH.a.getPrice())) {
            mixedProductCardVH.i2().bl1(mixedProductCardVH.d, "价格", mixedProductCardVH.f);
        } else if (Intrinsics.areEqual(view, mixedProductCardVH.a.getTitle())) {
            mixedProductCardVH.i2().bl1(mixedProductCardVH.d, "标题", mixedProductCardVH.f);
        } else if (Intrinsics.areEqual(view, mixedProductCardVH.a.getRecReason())) {
            mixedProductCardVH.i2().bl1(mixedProductCardVH.d, "推荐理由", mixedProductCardVH.f);
        } else if (Intrinsics.areEqual(view, mixedProductCardVH.a.getAbilityBar().getAbilityShop())) {
            MixedProductFeedViewModel mixedProductFeedViewModelI2 = mixedProductCardVH.i2();
            MixedFeedCard mixedFeedCard = mixedProductCardVH.d;
            BtmItemBuilder btmItemBuilder = mixedProductCardVH.l;
            Integer numCl1 = mixedProductFeedViewModelI2.cl1(mixedFeedCard);
            if (numCl1 != null) {
                int iIntValue = numCl1.intValue();
                if (btmItemBuilder != null) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilderCopy = btmItemBuilder.copy();
                    btmItemBuilderCopy.setEnterPage(true);
                    btmSDK.createBtmId(btmItemBuilderCopy.build());
                }
                InFeedCardActionHelper inFeedCardActionHelper = mixedProductFeedViewModelI2.c;
                if (inFeedCardActionHelper != null) {
                    if (mixedFeedCard != null) {
                        feedCardLIZ4 = C0DNQ.LIZ(mixedFeedCard);
                    } else {
                        feedCardLIZ4 = null;
                    }
                    inFeedCardActionHelper.LJI(feedCardLIZ4, mixedProductFeedViewModelI2.b, iIntValue, null);
                }
                C342200DMx c342200DMx = mixedProductFeedViewModelI2.d;
                if (c342200DMx != null) {
                    c342200DMx.LJJIII(iIntValue, btmItemBuilder, null);
                }
            }
        } else if (Intrinsics.areEqual(view, mixedProductCardVH.a.getAbilityBar().getAbilityComment())) {
            MixedProductFeedViewModel mixedProductFeedViewModelI22 = mixedProductCardVH.i2();
            MixedFeedCard mixedFeedCard2 = mixedProductCardVH.d;
            BtmItemBuilder btmItemBuilder2 = mixedProductCardVH.k;
            Integer numCl12 = mixedProductFeedViewModelI22.cl1(mixedFeedCard2);
            if (numCl12 != null) {
                int iIntValue2 = numCl12.intValue();
                if (btmItemBuilder2 != null) {
                    BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilderCopy2 = btmItemBuilder2.copy();
                    btmItemBuilderCopy2.setEnterPage(true);
                    btmSDK2.createBtmId(btmItemBuilderCopy2.build());
                }
                InFeedCardActionHelper inFeedCardActionHelper2 = mixedProductFeedViewModelI22.c;
                if (inFeedCardActionHelper2 != null) {
                    if (mixedFeedCard2 != null) {
                        feedCardLIZ3 = C0DNQ.LIZ(mixedFeedCard2);
                    } else {
                        feedCardLIZ3 = null;
                    }
                    inFeedCardActionHelper2.LJ(feedCardLIZ3, null);
                }
                C342200DMx c342200DMx2 = mixedProductFeedViewModelI22.d;
                if (c342200DMx2 != null) {
                    c342200DMx2.LJIILJJIL(iIntValue2, btmItemBuilder2, null);
                }
            }
        } else if (Intrinsics.areEqual(view, mixedProductCardVH.a.getAbilityBar().getAbilityShare())) {
            MixedProductFeedViewModel mixedProductFeedViewModelI23 = mixedProductCardVH.i2();
            MixedFeedCard mixedFeedCard3 = mixedProductCardVH.d;
            BtmItemBuilder btmItemBuilder3 = mixedProductCardVH.j;
            Integer numCl13 = mixedProductFeedViewModelI23.cl1(mixedFeedCard3);
            if (numCl13 != null) {
                int iIntValue3 = numCl13.intValue();
                InFeedCardActionHelper inFeedCardActionHelper3 = mixedProductFeedViewModelI23.c;
                if (inFeedCardActionHelper3 != null) {
                    if (mixedFeedCard3 != null) {
                        feedCardLIZ2 = C0DNQ.LIZ(mixedFeedCard3);
                    } else {
                        feedCardLIZ2 = null;
                    }
                    inFeedCardActionHelper3.LJIIIIZZ(feedCardLIZ2, mixedProductFeedViewModelI23.b);
                }
                C342200DMx c342200DMx3 = mixedProductFeedViewModelI23.d;
                if (c342200DMx3 != null) {
                    c342200DMx3.LJJI(iIntValue3, btmItemBuilder3, null);
                }
            }
        } else if (Intrinsics.areEqual(view, mixedProductCardVH.a.getAbilityBar().getAbilityCollect())) {
            mixedProductCardVH.i2().Zk1(mixedProductCardVH.d, mixedProductCardVH.i);
        } else if (Intrinsics.areEqual(view, mixedProductCardVH.a.getAbilityBar().getAbilityBuyAndCart().getAbilityAddCart())) {
            MixedProductFeedViewModel mixedProductFeedViewModelI24 = mixedProductCardVH.i2();
            MixedFeedCard mixedFeedCard4 = mixedProductCardVH.d;
            int adapterPosition = mixedProductCardVH.getAdapterPosition();
            mixedProductFeedViewModelI24.getClass();
            try {
                JSONObject jSONObject = new JSONObject();
                InFeedParams inFeedParams = mixedProductFeedViewModelI24.b;
                if (inFeedParams != null && (tracker = inFeedParams.getTracker()) != null) {
                    ArrayList arrayList = new ArrayList(tracker.size());
                    for (Map.Entry<String, Object> entry : tracker.entrySet()) {
                        arrayList.add(jSONObject.put(entry.getKey(), entry.getValue()));
                    }
                }
                if (mixedFeedCard4 != null && (respExtra = mixedFeedCard4.getRespExtra()) != null) {
                    strLIZ = respExtra.LIZ();
                } else {
                    strLIZ = null;
                }
                jSONObject.put("request_id", strLIZ);
                jSONObject.put("inflow_order", adapterPosition);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.pro14.vie1.mix23", "gentifoacar1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            MixedProductFeedViewModel mixedProductFeedViewModelI25 = mixedProductCardVH.i2();
            MixedFeedCard mixedFeedCard5 = mixedProductCardVH.d;
            BtmItemBuilder btmItemBuilder4 = mixedProductCardVH.h;
            Integer numCl14 = mixedProductFeedViewModelI25.cl1(mixedFeedCard5);
            if (numCl14 != null) {
                int iIntValue4 = numCl14.intValue();
                if (mixedFeedCard5 != null) {
                    C0DNQ.LIZ(mixedFeedCard5);
                }
                BcmParams bcmParams = new BcmParams();
                InFeedCardActionHelper inFeedCardActionHelper4 = mixedProductFeedViewModelI25.c;
                if (inFeedCardActionHelper4 != null) {
                    if (mixedFeedCard5 != null) {
                        feedCardLIZ = C0DNQ.LIZ(mixedFeedCard5);
                    } else {
                        feedCardLIZ = null;
                    }
                    inFeedCardActionHelper4.LIZ(feedCardLIZ, mixedProductFeedViewModelI25.b, new AddCartListener() { // from class: X.0DNe
                        @Override // com.bytedance.android.shopping.data.api.AddCartListener
                        public final boolean needToast() {
                            return true;
                        }

                        @Override // com.bytedance.android.shopping.data.api.AddCartListener
                        public final void onSuccess(int i) {
                        }
                    }, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C342290DNg.LJI(btmItemBuilder4, bcmParams));
                }
                if (mixedFeedCard5 != null && (product = C0DNQ.LIZ(mixedFeedCard5).getProduct()) != null && (product2 = product.getProduct()) != null && (baseInfo = product2.getBaseInfo()) != null) {
                    promotionId = baseInfo.getPromotionId();
                } else {
                    promotionId = null;
                }
                JSONObject jSONObjectLIZ = C342090DMm.LIZ(view, promotionId);
                C342200DMx c342200DMx4 = mixedProductFeedViewModelI25.d;
                if (c342200DMx4 != null) {
                    c342200DMx4.LJFF(iIntValue4, btmItemBuilder4, jSONObjectLIZ, null);
                }
            }
        } else if (Intrinsics.areEqual(view, mixedProductCardVH.a.getAbilityBar().getAbilityBuyAndCart().getAbilityBuy())) {
            mixedProductCardVH.i2().Yk1(mixedProductCardVH.d, mixedProductCardVH.g);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(mixedProductCardVH.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.inf6.pro14.ui.vh.MixedProductCardVH", "com_bytedance_android_shopping_inflow_product_ui_vh_MixedProductCardVH_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
