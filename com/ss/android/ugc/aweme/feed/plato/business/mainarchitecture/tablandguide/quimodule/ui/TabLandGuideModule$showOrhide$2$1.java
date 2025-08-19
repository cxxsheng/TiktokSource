package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui;

import X.AbstractC1022410cbU;
import X.C1022180cb7;
import X.C1022190cb8;
import X.C1027820ckD;
import X.C1035570cwi;
import X.C1049300dIr;
import X.C13IC;
import X.C13IG;
import X.C1D5G;
import X.InterfaceC1005100c9Z;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStyleType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule$showOrhide$2$1", f = "TabLandGuideModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class TabLandGuideModule$showOrhide$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Deferred<? extends Unit>>, Object> {
    public final /* synthetic */ TabLandGuideTriggerEventType $consumerAction;
    public int label;
    public final /* synthetic */ TabLandGuideModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLandGuideModule$showOrhide$2$1(TabLandGuideModule tabLandGuideModule, TabLandGuideTriggerEventType tabLandGuideTriggerEventType, Continuation<? super TabLandGuideModule$showOrhide$2$1> continuation) {
        super(2, continuation);
        this.this$0 = tabLandGuideModule;
        this.$consumerAction = tabLandGuideTriggerEventType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLandGuideModule$showOrhide$2$1(this.this$0, this.$consumerAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Deferred<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Deferred<Unit>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Deferred<Unit>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        FragmentActivity activity;
        Fragment fragment;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TabLandGuideModule tabLandGuideModule = this.this$0;
            C1027820ckD c1027820ckD = tabLandGuideModule.r;
            if (c1027820ckD != null) {
                tabLandGuideStyleType = c1027820ckD.LJ;
            } else {
                tabLandGuideStyleType = null;
            }
            final String str2 = "";
            if (tabLandGuideStyleType == TabLandGuideStyleType.GuideMask) {
                ViewGroup viewGroupLJIL = tabLandGuideModule.LJIL();
                Intrinsics.checkNotNullExpressionValue(viewGroupLJIL, "access$getItemViewContainer(...)");
                CJPayViewExtensionsKt.viewVisible(viewGroupLJIL);
                this.this$0.LJJIFFI(true);
                VideoItemParams videoItemParams = this.this$0.y;
                if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
                    activity = fragment.getActivity();
                } else {
                    activity = null;
                }
                C1049300dIr c1049300dIrLIZ = C1035570cwi.LIZ(activity);
                if (c1049300dIrLIZ != null) {
                    String str3 = this.this$0.q;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    c1049300dIrLIZ.c.setValue(str2);
                }
            } else {
                ViewGroup viewGroupLJIL2 = tabLandGuideModule.LJIL();
                Intrinsics.checkNotNullExpressionValue(viewGroupLJIL2, "access$getItemViewContainer(...)");
                CJPayViewExtensionsKt.viewGone(viewGroupLJIL2);
                this.this$0.LJJIFFI(false);
                final TabLandGuideModule tabLandGuideModule2 = this.this$0;
                final String str4 = tabLandGuideModule2.q;
                if (str4 == null) {
                    str4 = "homepage_mall";
                }
                C1027820ckD c1027820ckD2 = tabLandGuideModule2.r;
                if (c1027820ckD2 != null && (str = c1027820ckD2.LIZIZ) != null) {
                    str2 = str;
                }
                if (Intrinsics.areEqual(str4, "homepage_mall")) {
                    TabLandGuideModule.F = System.currentTimeMillis();
                    C1027820ckD c1027820ckD3 = tabLandGuideModule2.r;
                    if (c1027820ckD3 != null && (urlModel2 = c1027820ckD3.LJI) != null) {
                        uri = urlModel2.getUri();
                    } else {
                        uri = null;
                    }
                    C1027820ckD c1027820ckD4 = tabLandGuideModule2.r;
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
                C1D5G c1d5g = (C1D5G) tabLandGuideModule2.n.getValue();
                if (c1d5g != null) {
                    c1d5g.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1BTh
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
                            Aweme aweme;
                            SimplePromotion promotion;
                            Aweme aweme2;
                            AwemeRawAd awemeRawAdLIZIZ;
                            tabLandGuideModule2.LJIJ();
                            String str5 = str4;
                            if (Intrinsics.areEqual(str5, "homepage_mall")) {
                                int adType = 0;
                                ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                                if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null && (mallBubbleService = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getMallBubbleService()) != null) {
                                    String str6 = str2;
                                    VideoItemParams videoItemParams2 = tabLandGuideModule2.y;
                                    if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                        adType = awemeRawAdLIZIZ.getAdType();
                                    }
                                    VideoItemParams videoItemParams3 = tabLandGuideModule2.y;
                                    if (videoItemParams3 == null || (aweme = videoItemParams3.getAweme()) == null || (promotion = aweme.getPromotion()) == null || (productId = promotion.getProductId()) == null) {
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
                            Aweme aweme;
                            SimplePromotion promotion;
                            Aweme aweme2;
                            AwemeRawAd awemeRawAdLIZIZ;
                            String str5 = str4;
                            if (Intrinsics.areEqual(str5, "homepage_mall")) {
                                int adType = 0;
                                ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                                if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null && (mallBubbleService = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getMallBubbleService()) != null) {
                                    String str6 = str2;
                                    VideoItemParams videoItemParams2 = tabLandGuideModule2.y;
                                    if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                        adType = awemeRawAdLIZIZ.getAdType();
                                    }
                                    VideoItemParams videoItemParams3 = tabLandGuideModule2.y;
                                    if (videoItemParams3 == null || (aweme = videoItemParams3.getAweme()) == null || (promotion = aweme.getPromotion()) == null || (productId = promotion.getProductId()) == null) {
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
            TabLandGuideModule tabLandGuideModule3 = this.this$0;
            return BuildersKt__Builders_commonKt.async$default(tabLandGuideModule3.B, null, null, new AnonymousClass1(tabLandGuideModule3, this.$consumerAction, null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule$showOrhide$2$1$1", f = "TabLandGuideModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule$showOrhide$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ TabLandGuideTriggerEventType $consumerAction;
        public int label;
        public final /* synthetic */ TabLandGuideModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TabLandGuideModule tabLandGuideModule, TabLandGuideTriggerEventType tabLandGuideTriggerEventType, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = tabLandGuideModule;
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
            Aweme aweme;
            String aid;
            String authorUid;
            TabLandGuideStyleType tabLandGuideStyleType;
            String value;
            String aid2;
            int iIntValue;
            String strName;
            Aweme aweme2;
            Aweme aweme3;
            Aweme aweme4;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.this$0.q;
                if (str != null) {
                    Lazy lazy = TabLandGuideStrategy.LIZ;
                    TabLandGuideStrategy.LJIIZILJ(str);
                    TabLandGuideStrategy.LJIJJ(str);
                }
                Lazy lazy2 = TabLandGuideStrategy.LIZ;
                TabLandGuideStrategy.LJIJI(this.this$0.q);
                TabLandGuideModule tabLandGuideModule = this.this$0;
                tabLandGuideModule.f = this.$consumerAction;
                View view = tabLandGuideModule.g;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view = null;
                }
                VideoItemParams videoItemParams = this.this$0.y;
                if (videoItemParams != null) {
                    aweme = videoItemParams.getAweme();
                } else {
                    aweme = null;
                }
                String value2 = TabLandGuideMobEvent.Show.getValue();
                VideoItemParams videoItemParams2 = this.this$0.y;
                if (videoItemParams2 != null && (aweme4 = videoItemParams2.getAweme()) != null) {
                    aid = aweme4.getAid();
                } else {
                    aid = null;
                }
                VideoItemParams videoItemParams3 = this.this$0.y;
                if (videoItemParams3 != null && (aweme3 = videoItemParams3.getAweme()) != null) {
                    authorUid = aweme3.getAuthorUid();
                } else {
                    authorUid = null;
                }
                TabLandGuideModule tabLandGuideModule2 = this.this$0;
                String str2 = tabLandGuideModule2.q;
                C1027820ckD c1027820ckD = tabLandGuideModule2.r;
                if (c1027820ckD != null) {
                    tabLandGuideStyleType = c1027820ckD.LJ;
                } else {
                    tabLandGuideStyleType = null;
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
                VideoItemParams videoItemParams4 = this.this$0.y;
                String str3 = "";
                if (videoItemParams4 == null || (aweme2 = videoItemParams4.getAweme()) == null || (aid2 = aweme2.getAid()) == null) {
                    aid2 = "";
                }
                String str4 = this.this$0.q;
                if (str4 != null) {
                    str3 = str4;
                }
                TabLandGuideTriggerEventType tabLandGuideTriggerEventType = this.$consumerAction;
                Set<Map.Entry<Integer, String>> setEntrySet = TabLandGuideStrategy.LIZLLL.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object value3 = entry.getValue();
                        if (tabLandGuideTriggerEventType != null) {
                            strName = tabLandGuideTriggerEventType.name();
                        } else {
                            strName = null;
                        }
                        if (Intrinsics.areEqual(value3, strName)) {
                            Object key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                            iIntValue = ((Number) key).intValue();
                            break;
                        }
                    } else {
                        iIntValue = 0;
                        break;
                    }
                }
                EventBusWrapper.post(new C13IC(aid2, str3, iIntValue));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
