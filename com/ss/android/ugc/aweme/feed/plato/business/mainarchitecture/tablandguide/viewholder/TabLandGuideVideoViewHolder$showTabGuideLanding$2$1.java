package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder;

import X.AbstractC1022410cbU;
import X.C1022180cb7;
import X.C1022190cb8;
import X.C1027820ckD;
import X.C1035570cwi;
import X.C1049300dIr;
import X.C13IG;
import X.C1D5G;
import X.InterfaceC1005100c9Z;
import android.view.View;
import android.view.ViewGroup;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStyleType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$showTabGuideLanding$2$1", f = "TabLandGuideVideoViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class TabLandGuideVideoViewHolder$showTabGuideLanding$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Deferred<? extends Unit>>, Object> {
    public final /* synthetic */ TabLandGuideTriggerEventType $consumerAction;
    public int label;
    public final /* synthetic */ TabLandGuideVideoViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLandGuideVideoViewHolder$showTabGuideLanding$2$1(TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder, TabLandGuideTriggerEventType tabLandGuideTriggerEventType, Continuation<? super TabLandGuideVideoViewHolder$showTabGuideLanding$2$1> continuation) {
        super(2, continuation);
        this.this$0 = tabLandGuideVideoViewHolder;
        this.$consumerAction = tabLandGuideTriggerEventType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLandGuideVideoViewHolder$showTabGuideLanding$2$1(this.this$0, this.$consumerAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Deferred<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Deferred<Unit>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Deferred<Unit>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$showTabGuideLanding$2$1$1", f = "TabLandGuideVideoViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$showTabGuideLanding$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ TabLandGuideTriggerEventType $consumerAction;
        public int label;
        public final /* synthetic */ TabLandGuideVideoViewHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder, TabLandGuideTriggerEventType tabLandGuideTriggerEventType, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = tabLandGuideVideoViewHolder;
            this.$consumerAction = tabLandGuideTriggerEventType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$consumerAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws NumberFormatException {
            String aid;
            String authorUid;
            String value;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.this$0.w4;
                if (str != null) {
                    Lazy lazy = TabLandGuideStrategy.LIZ;
                    TabLandGuideStrategy.LJIIZILJ(str);
                    TabLandGuideStrategy.LJIJJ(str);
                }
                Lazy lazy2 = TabLandGuideStrategy.LIZ;
                TabLandGuideStrategy.LJIJI(this.this$0.w4);
                TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = this.this$0;
                tabLandGuideVideoViewHolder.n4 = this.$consumerAction;
                View view = tabLandGuideVideoViewHolder.p4;
                Aweme aweme = tabLandGuideVideoViewHolder.mAweme;
                String value2 = TabLandGuideMobEvent.Show.getValue();
                Aweme aweme2 = this.this$0.mAweme;
                TabLandGuideStyleType tabLandGuideStyleType = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme3 = this.this$0.mAweme;
                if (aweme3 != null) {
                    authorUid = aweme3.getAuthorUid();
                } else {
                    authorUid = null;
                }
                TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder2 = this.this$0;
                String str2 = tabLandGuideVideoViewHolder2.w4;
                C1027820ckD c1027820ckD = tabLandGuideVideoViewHolder2.B4;
                if (c1027820ckD != null) {
                    tabLandGuideStyleType = c1027820ckD.LJ;
                }
                if (tabLandGuideStyleType == TabLandGuideStyleType.GuideMask) {
                    if (c1027820ckD != null && c1027820ckD.LJI != null) {
                        value = "new_btn";
                    } else {
                        value = MobEventParamsKey.TransTypeBtn.getValue();
                    }
                } else {
                    value = MobEventParamsKey.TransTypeBubble.getValue();
                }
                C13IG.LIZ(view, aweme, this.$consumerAction, value2, "homepage_hot", aid, authorUid, str2, value);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TabLandGuideStyleType tabLandGuideStyleType;
        AbstractC1022410cbU c1022180cb7;
        String uri;
        List<String> urlList;
        UrlModel urlModel;
        UrlModel urlModel2;
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = this.this$0;
            C1027820ckD c1027820ckD = tabLandGuideVideoViewHolder.B4;
            if (c1027820ckD != null) {
                tabLandGuideStyleType = c1027820ckD.LJ;
            } else {
                tabLandGuideStyleType = null;
            }
            final String str2 = "";
            if (tabLandGuideStyleType == TabLandGuideStyleType.GuideMask) {
                ViewGroup viewGroup = tabLandGuideVideoViewHolder.o4;
                Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getItemViewContainer$p(...)");
                CJPayViewExtensionsKt.viewVisible(viewGroup);
                PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.this$0.q4;
                Intrinsics.checkNotNullExpressionValue(penetrateTouchRelativeLayout, "access$getActionAreaContainer$p(...)");
                CJPayViewExtensionsKt.viewGone(penetrateTouchRelativeLayout);
                this.this$0.openCleanMode(true);
                C1049300dIr c1049300dIrLIZ = C1035570cwi.LIZ(this.this$0.k4.LJ.getActivity());
                if (c1049300dIrLIZ != null) {
                    String str3 = this.this$0.w4;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    c1049300dIrLIZ.c.setValue(str2);
                }
            } else {
                ViewGroup viewGroup2 = tabLandGuideVideoViewHolder.o4;
                Intrinsics.checkNotNullExpressionValue(viewGroup2, "access$getItemViewContainer$p(...)");
                CJPayViewExtensionsKt.viewGone(viewGroup2);
                PenetrateTouchRelativeLayout penetrateTouchRelativeLayout2 = this.this$0.q4;
                if (penetrateTouchRelativeLayout2 != null) {
                    CJPayViewExtensionsKt.viewVisible(penetrateTouchRelativeLayout2);
                }
                this.this$0.openCleanMode(false);
                final TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder2 = this.this$0;
                final String str4 = tabLandGuideVideoViewHolder2.w4;
                if (str4 == null) {
                    str4 = "homepage_mall";
                }
                C1027820ckD c1027820ckD2 = tabLandGuideVideoViewHolder2.B4;
                if (c1027820ckD2 != null && (str = c1027820ckD2.LIZIZ) != null) {
                    str2 = str;
                }
                if (Intrinsics.areEqual(str4, "homepage_mall")) {
                    TabLandGuideModule.F = System.currentTimeMillis();
                    C1027820ckD c1027820ckD3 = tabLandGuideVideoViewHolder2.B4;
                    if (c1027820ckD3 != null && (urlModel2 = c1027820ckD3.LJI) != null) {
                        uri = urlModel2.getUri();
                    } else {
                        uri = null;
                    }
                    C1027820ckD c1027820ckD4 = tabLandGuideVideoViewHolder2.B4;
                    if (c1027820ckD4 != null && (urlModel = c1027820ckD4.LJI) != null) {
                        urlList = urlModel.getUrlList();
                    } else {
                        urlList = null;
                    }
                    c1022180cb7 = new C1022190cb8(str4, 6, new UrlStruct(uri, urlList), null, null, str2, 24);
                    c1022180cb7.LIZIZ = "mall_product_guide_bubble";
                } else {
                    c1022180cb7 = new C1022180cb7(str4, str2, 5);
                    c1022180cb7.LIZIZ = "hot_guide_to_other_tab_bubble";
                }
                c1022180cb7.LIZJ = 6;
                c1022180cb7.LIZLLL = true;
                C1D5G c1d5g = (C1D5G) tabLandGuideVideoViewHolder2.x4.getValue();
                if (c1d5g != null) {
                    c1d5g.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1BTg
                        @Override // X.InterfaceC1005100c9Z
                        public final void onDismiss() {
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onFail(String failMessage) {
                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void LIZ() {
                            IGrowthShoppingService iGrowthShoppingServiceLJIL;
                            IMallBubbleService mallBubbleService;
                            String productId;
                            SimplePromotion promotion;
                            AwemeRawAd awemeRawAdLIZIZ;
                            tabLandGuideVideoViewHolder2.LJLJL();
                            String str5 = str4;
                            if (Intrinsics.areEqual(str5, "homepage_mall")) {
                                int adType = 0;
                                ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                                if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null && (mallBubbleService = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getMallBubbleService()) != null) {
                                    String str6 = str2;
                                    Aweme aweme = tabLandGuideVideoViewHolder2.mAweme;
                                    if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                                        adType = awemeRawAdLIZIZ.getAdType();
                                    }
                                    Aweme aweme2 = tabLandGuideVideoViewHolder2.mAweme;
                                    if (aweme2 == null || (promotion = aweme2.getPromotion()) == null || (productId = promotion.getProductId()) == null) {
                                        productId = "";
                                    }
                                    mallBubbleService.LIZLLL(adType, str6, productId);
                                    return;
                                }
                                return;
                            }
                            if (!Intrinsics.areEqual(str5, "homepage_shopping_lite") || (iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL()) == null) {
                                return;
                            }
                            iGrowthShoppingServiceLJIL.LJIILLIIL("click");
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onShow() {
                            IGrowthShoppingService iGrowthShoppingServiceLJIL;
                            IMallBubbleService mallBubbleService;
                            String productId;
                            SimplePromotion promotion;
                            AwemeRawAd awemeRawAdLIZIZ;
                            String str5 = str4;
                            if (Intrinsics.areEqual(str5, "homepage_mall")) {
                                int adType = 0;
                                ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                                if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null && (mallBubbleService = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getMallBubbleService()) != null) {
                                    String str6 = str2;
                                    Aweme aweme = tabLandGuideVideoViewHolder2.mAweme;
                                    if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                                        adType = awemeRawAdLIZIZ.getAdType();
                                    }
                                    Aweme aweme2 = tabLandGuideVideoViewHolder2.mAweme;
                                    if (aweme2 == null || (promotion = aweme2.getPromotion()) == null || (productId = promotion.getProductId()) == null) {
                                        productId = "";
                                    }
                                    mallBubbleService.LIZJ(adType, str6, productId);
                                    return;
                                }
                                return;
                            }
                            if (!Intrinsics.areEqual(str5, "homepage_shopping_lite") || (iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL()) == null) {
                                return;
                            }
                            iGrowthShoppingServiceLJIL.LJ();
                            iGrowthShoppingServiceLJIL.LJIILLIIL("show");
                        }
                    });
                }
            }
            TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder3 = this.this$0;
            return BuildersKt__Builders_commonKt.async$default(tabLandGuideVideoViewHolder3.M4, null, null, new AnonymousClass1(tabLandGuideVideoViewHolder3, this.$consumerAction, null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
