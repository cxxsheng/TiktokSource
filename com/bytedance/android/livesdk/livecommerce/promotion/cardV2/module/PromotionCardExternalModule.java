package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.live.ligo.DynamicType;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.module.PromotionCardExternalView;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardExternalModule extends QUIModule {
    public final View a;
    public final LivePromotionCardArgsV2 b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PromotionCardExternalModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.b;
        final ILigoContext<? extends ILigoContainerAbility> iLigoContext = livePromotionCardArgsV2.LJII;
        final Lazy<ILigoViewManager> lazy = livePromotionCardArgsV2.LJIIIIZZ;
        return new QPresenter(livePromotionCardArgsV2, iLigoContext, lazy) { // from class: X.0OPK
            public final LivePromotionCardArgsV2 a;
            public final ILigoContext<?> b;
            public final Lazy<ILigoViewManager> c;
            public boolean d;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C0OO5 c0oo5;
                Integer numValueOf;
                DynamicRegion bottomDynamicRegion;
                Integer numValueOf2;
                ILigoViewManager value;
                ILigoViewManager value2;
                ILigoViewManager value3;
                ILigoViewManager value4;
                Integer numValueOf3;
                Integer numValueOf4;
                ILigoViewManager value5;
                ILigoViewManager value6;
                if ((qModel instanceof C0OO5) && (c0oo5 = (C0OO5) qModel) != null) {
                    if (!this.d) {
                        this.d = true;
                        PromotionCardExternalView promotionCardExternalView = (PromotionCardExternalView) getQuery().view();
                        LivePromotionCardArgsV2 argument = this.a;
                        Lazy<ILigoViewManager> lazy2 = this.c;
                        ILigoContext<?> iLigoContext2 = this.b;
                        promotionCardExternalView.getClass();
                        Intrinsics.checkNotNullParameter(argument, "argument");
                        promotionCardExternalView.a = lazy2;
                        promotionCardExternalView.b = iLigoContext2;
                    }
                    int i = C0OPW.LIZ[c0oo5.b.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            PromotionCardExternalView promotionCardExternalView2 = (PromotionCardExternalView) getQuery().view();
                            promotionCardExternalView2.getClass();
                            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CardBottom");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("recycle card, product id=");
                            sb.append(promotionCardExternalView2.d);
                            sb.append(", bottom region=");
                            DynamicRegion dynamicRegion = promotionCardExternalView2.c;
                            if (dynamicRegion != null) {
                                numValueOf3 = Integer.valueOf(dynamicRegion.hashCode());
                            } else {
                                numValueOf3 = null;
                            }
                            sb.append(numValueOf3);
                            eCLoggerTag.d(StringBuilderCache.release(sb));
                            DynamicRegion dynamicRegion2 = promotionCardExternalView2.c;
                            if (dynamicRegion2 != null) {
                                numValueOf4 = Integer.valueOf(dynamicRegion2.getDynamicType());
                            } else {
                                numValueOf4 = null;
                            }
                            int value7 = DynamicType.NATIVE.getValue();
                            if (numValueOf4 != null && numValueOf4.intValue() == value7) {
                                Lazy<? extends ILigoViewManager> lazy3 = promotionCardExternalView2.a;
                                if (lazy3 != null && (value6 = lazy3.getValue()) != null) {
                                    value6.unload(promotionCardExternalView2);
                                }
                                promotionCardExternalView2.setVisibility(8);
                            } else {
                                int value8 = DynamicType.LYNX.getValue();
                                if (numValueOf4 != null && numValueOf4.intValue() == value8) {
                                    Lazy<? extends ILigoViewManager> lazy4 = promotionCardExternalView2.a;
                                    if (lazy4 != null && (value5 = lazy4.getValue()) != null) {
                                        value5.LIZ(promotionCardExternalView2);
                                    }
                                    promotionCardExternalView2.setVisibility(8);
                                }
                            }
                            promotionCardExternalView2.c = null;
                            promotionCardExternalView2.d = null;
                            return;
                        }
                        return;
                    }
                    PromotionCardExternalView promotionCardExternalView3 = (PromotionCardExternalView) getQuery().view();
                    promotionCardExternalView3.getClass();
                    ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("CardBottom");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bind card, product id = ");
                    sb2.append(c0oo5.a.a.getProductId());
                    sb2.append(", bottom region=");
                    DynamicRegion bottomDynamicRegion2 = c0oo5.a.a.getClientData().getBottomDynamicRegion();
                    if (bottomDynamicRegion2 != null) {
                        numValueOf = Integer.valueOf(bottomDynamicRegion2.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    eCLoggerTag2.d(StringBuilderCache.release(sb2));
                    C624140OTh dynamicSlot = c0oo5.a.a.getDynamicSlot();
                    if ((dynamicSlot == null || (bottomDynamicRegion = dynamicSlot.LIZIZ()) == null) && (bottomDynamicRegion = c0oo5.a.a.getClientData().getBottomDynamicRegion()) == null) {
                        DynamicRegion dynamicRegion3 = promotionCardExternalView3.c;
                        if (dynamicRegion3 != null) {
                            numValueOf2 = Integer.valueOf(dynamicRegion3.getDynamicType());
                        } else {
                            numValueOf2 = null;
                        }
                        int value9 = DynamicType.NATIVE.getValue();
                        if (numValueOf2 != null && numValueOf2.intValue() == value9) {
                            Lazy<? extends ILigoViewManager> lazy5 = promotionCardExternalView3.a;
                            if (lazy5 != null && (value2 = lazy5.getValue()) != null) {
                                value2.unload(promotionCardExternalView3);
                            }
                            promotionCardExternalView3.setVisibility(8);
                        } else {
                            int value10 = DynamicType.LYNX.getValue();
                            if (numValueOf2 != null && numValueOf2.intValue() == value10) {
                                Lazy<? extends ILigoViewManager> lazy6 = promotionCardExternalView3.a;
                                if (lazy6 != null && (value = lazy6.getValue()) != null) {
                                    value.LIZ(promotionCardExternalView3);
                                }
                                promotionCardExternalView3.setVisibility(8);
                            }
                        }
                        promotionCardExternalView3.c = null;
                        promotionCardExternalView3.d = null;
                        return;
                    }
                    String productId = c0oo5.a.a.getProductId();
                    promotionCardExternalView3.setVisibility(0);
                    int dynamicType = bottomDynamicRegion.getDynamicType();
                    if (dynamicType == DynamicType.NATIVE.getValue()) {
                        promotionCardExternalView3.setVisibility(0);
                        Lazy<? extends ILigoViewManager> lazy7 = promotionCardExternalView3.a;
                        if (lazy7 != null && (value4 = lazy7.getValue()) != null) {
                            ILigoViewManager.DefaultImpls.load$default(value4, promotionCardExternalView3, bottomDynamicRegion, true, null, 8, null);
                        }
                    } else if (dynamicType == DynamicType.LYNX.getValue()) {
                        promotionCardExternalView3.setVisibility(0);
                        Lazy<? extends ILigoViewManager> lazy8 = promotionCardExternalView3.a;
                        if (lazy8 != null && (value3 = lazy8.getValue()) != null) {
                            value3.LIZIZ(promotionCardExternalView3, bottomDynamicRegion, productId, true, null);
                        }
                    }
                    promotionCardExternalView3.c = bottomDynamicRegion;
                    promotionCardExternalView3.d = productId;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(livePromotionCardArgsV2, "arguments");
                Intrinsics.checkNotNullParameter(lazy, "ligoViewManager");
                this.a = livePromotionCardArgsV2;
                this.b = iLigoContext;
                this.c = lazy;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardExternalModule(View rootView, LivePromotionCardArgsV2 arguments) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.a = rootView;
        this.b = arguments;
    }
}
