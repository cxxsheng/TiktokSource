package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component;

import X.AbstractC623850OSe;
import X.C0A42;
import X.C0OE5;
import X.C0ONH;
import X.C0OOH;
import X.C0OOK;
import X.C0OOL;
import X.C0OOM;
import X.C0OXX;
import X.C0XNL;
import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C2345001Gk3;
import X.C321390Cc2;
import X.C346360DbD;
import X.C357840Dtj;
import X.InterfaceC622650ONo;
import X.InterfaceC623520OQx;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.event.PurchasingIntentionActionEvent;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ec.model.response.StepperActionType;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.promotion.card.Decision;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2$containerAbility$1$eventAction$1;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class PromotionCardButtonComponent extends C346360DbD {
    public C0OOK b;
    public LivePromotionCardArgsV2 c;
    public InterfaceC622650ONo d;
    public final ImageView e;
    public final TextView f;
    public final View g;
    public final ECDraweeView h;
    public final TextView i;
    public final ECDraweeView j;
    public boolean k;
    public final int l;

    public final void setAbility(InterfaceC622650ONo ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.d = ability;
    }

    public final void setArgument(LivePromotionCardArgsV2 argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.c = argument;
    }

    @Override // X.C346360DbD, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.PromotionCardButtonComponent", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_component_PromotionCardButtonComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setButtonLabel(String str) {
        ILivePromotionCardContainerHandler containerHandler;
        Boolean bool;
        ILivePromotionCardContainerHandler containerHandler2;
        this.f.setText(str);
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.c;
        if (livePromotionCardArgsV2 != null && (containerHandler2 = livePromotionCardArgsV2.getContainerHandler()) != null) {
            Boolean boolValueOf = Boolean.valueOf(containerHandler2.getDecision(Decision.SHORTEN_BTN_INSTANT_FUSION));
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                if (str != null) {
                    LIZ(3, str);
                }
            }
        }
        LivePromotionCardArgsV2 livePromotionCardArgsV22 = this.c;
        if (livePromotionCardArgsV22 != null && (containerHandler = livePromotionCardArgsV22.getContainerHandler()) != null && (bool = (Boolean) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler, ILivePromotionCardContainerHandler.Scene.BuyBtnWidthSelfAdapt, Reflection.getOrCreateKotlinClass(Boolean.TYPE), null, 4, null)) != null && bool.booleanValue()) {
            bool.booleanValue();
            if (str != null) {
                LIZ(2, str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0143 A[PHI: r5
      0x0143: PHI (r5v1 X.0z4z) = (r5v0 X.0z4z), (r5v0 X.0z4z), (r5v3 X.0z4z), (r5v3 X.0z4z) binds: [B:38:0x0117, B:40:0x011d, B:42:0x0130, B:44:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.0z4z, android.content.Context, java.lang.Integer, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C0OOK r11) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardButtonComponent.LJ(X.0OOK):void");
    }

    public final void LIZLLL(View v) {
        int i;
        String str;
        String str2;
        String strAppendIndexIfInList;
        C0OXX c0oxxLIZIZ;
        C0OOL c0ool;
        C0ONH c0onhLIZIZ;
        C0A42 c0a42LIZ;
        C0OXX c0oxxLIZIZ2;
        String strAppendIndexIfInList2;
        LivePromotionCardArgument.BtmInfo btmInfo;
        int i2;
        LivePromotionCardArgument.BtmInfo btmInfo2;
        int i3;
        String strAppendIndexIfInList3;
        boolean z;
        String str3;
        String str4;
        C0OXX c0oxxLIZIZ3;
        C0OXX c0oxxLIZIZ4;
        C0OOL c0ool2;
        C0OOM c0oomLIZ;
        C0A42 c0a42LIZ2;
        C0OOL c0ool3;
        C0OOM c0oomLIZ2;
        IECUserTrackerMarketingService marketingService;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        LivePromotionCardArgument.BtmInfo btmInfo3;
        String str5;
        LivePromotionCardArgsV2 livePromotionCardArgsV2;
        ILivePromotionCardContainerHandler containerHandler;
        ILivePromotionCardContainerHandler containerHandler2;
        Intrinsics.checkNotNullParameter(v, "v");
        EventBusWrapper.post(new PurchasingIntentionActionEvent());
        LivePromotionCardArgsV2 livePromotionCardArgsV22 = this.c;
        InterfaceC623520OQx interfaceC623520OQxLJ = null;
        if (livePromotionCardArgsV22 != null && (containerHandler2 = livePromotionCardArgsV22.getContainerHandler()) != null) {
            interfaceC623520OQxLJ = containerHandler2.LJ(null);
        }
        C0OOK c0ook = this.b;
        if (c0ook != null && (str5 = c0ook.LJ) != null && (livePromotionCardArgsV2 = this.c) != null && (containerHandler = livePromotionCardArgsV2.getContainerHandler()) != null) {
            containerHandler.LIZ(str5);
        }
        C0OOK c0ook2 = this.b;
        if (c0ook2 != null) {
            i = c0ook2.LJFF;
        } else {
            i = 0;
        }
        if (Intrinsics.areEqual(v, this.h)) {
            if (interfaceC623520OQxLJ != null) {
                interfaceC623520OQxLJ.LIZIZ("click_card", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_area", "stepper_sub")), null, null);
            }
            LIZJ(StepperActionType.STEPPER_SUB, interfaceC623520OQxLJ);
            return;
        }
        if (Intrinsics.areEqual(v, this.j)) {
            if (interfaceC623520OQxLJ != null) {
                interfaceC623520OQxLJ.LIZIZ("click_card", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_area", "stepper_add")), null, null);
            }
            LIZJ(StepperActionType.STEPPER_ADD, interfaceC623520OQxLJ);
            return;
        }
        String strCreateBtmId = "";
        if (Intrinsics.areEqual(v, this.e)) {
            if (interfaceC623520OQxLJ != null) {
                i3 = 3;
                interfaceC623520OQxLJ.LIZIZ("click_card", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_area", "add_cart")), null, null);
            } else {
                i3 = 3;
            }
            LivePromotionCardArgsV2 livePromotionCardArgsV23 = this.c;
            if (livePromotionCardArgsV23 != null && (btmInfo3 = livePromotionCardArgsV23.getBtmInfo()) != null) {
                strAppendIndexIfInList3 = btmInfo3.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardButtonComponent$doClick$btm$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((LivePromotionCardArgument.BtmInfo) obj).getAddCartBtm();
                    }
                }, i);
            } else {
                strAppendIndexIfInList3 = null;
            }
            BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) this.e), strAppendIndexIfInList3);
            if (interfaceC623520OQxLJ != null) {
                interfaceC623520OQxLJ.LIZJ(btmModelLIZLLL);
            }
            if (strAppendIndexIfInList3 != null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strAppendIndexIfInList3, Boolean.FALSE);
                btmItemBuilder.withView(this.e);
                strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
            }
            InterfaceC622650ONo interfaceC622650ONo = this.d;
            if (interfaceC622650ONo != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo.LIZIZ()) != null) {
                livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LIZ(strAppendIndexIfInList3, strCreateBtmId);
            }
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                marketingService.postAction("live_add_cart_from_cart_pendant", PostActionType.DO, "live");
            }
            C0OOK c0ook3 = this.b;
            if (c0ook3 != null && (c0ool3 = c0ook3.LIZ) != null && (c0oomLIZ2 = c0ool3.LIZ()) != null && c0oomLIZ2.LIZ() != null) {
                z = true;
            } else {
                z = false;
            }
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
            Pair[] pairArr = new Pair[i3];
            pairArr[0] = TuplesKt.to("button_enabled", String.valueOf(z));
            C0OOK c0ook4 = this.b;
            if (c0ook4 != null) {
                str3 = c0ook4.LIZLLL;
            } else {
                str3 = null;
            }
            pairArr[1] = TuplesKt.to("promotion_id", str3);
            C0OOK c0ook5 = this.b;
            if (c0ook5 != null) {
                str4 = c0ook5.LJ;
            } else {
                str4 = null;
            }
            pairArr[2] = TuplesKt.to("product_id", str4);
            c2214471Bf0LIZ.LIZLLL(MapsKt__MapsKt.mapOf(pairArr), "good_list", "cell_add_cart");
            if (z) {
                C0OOK c0ook6 = this.b;
                if (c0ook6 != null && (c0ool2 = c0ook6.LIZ) != null && (c0oomLIZ = c0ool2.LIZ()) != null && (c0a42LIZ2 = c0oomLIZ.LIZ()) != null) {
                    if (interfaceC623520OQxLJ != null) {
                        interfaceC623520OQxLJ.LIZIZ("check_add_cart", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0a42LIZ2)), null, null);
                    }
                    InterfaceC622650ONo interfaceC622650ONo2 = this.d;
                    if (interfaceC622650ONo2 != null) {
                        interfaceC622650ONo2.LIZ("button", Integer.valueOf(i3), c0a42LIZ2, 0, 0, new AddCartListener() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardButtonComponent$addCartListener$1
                            @Override // com.bytedance.android.ec.common.api.AddCartListener
                            public final AbstractC623850OSe liveAddCartSourcePage() {
                                return null;
                            }

                            @Override // com.bytedance.android.ec.common.api.AddCartListener
                            public final void onFailed() {
                                AddCartListener.DefaultImpls.onFailed(this);
                            }

                            @Override // com.bytedance.android.ec.common.api.AddCartListener
                            public final boolean needHelperFailedToast() {
                                return AddCartListener.DefaultImpls.needHelperFailedToast(this);
                            }

                            @Override // com.bytedance.android.ec.common.api.AddCartListener
                            public final void onSuccess(int i4, String str6, String str7, String str8, Integer num, String str9, String str10, Integer num2, String addType) {
                                int cartNum;
                                C0OOL c0ool4;
                                ECPromotionCartStepperInfo eCPromotionCartStepperInfoLIZJ;
                                View view;
                                boolean z2;
                                ILivePromotionCardContainerHandler containerHandler3;
                                Pair<Integer, Integer> pairLIZLLL;
                                C0OOL c0ool5;
                                ECPromotionCartStepperInfo eCPromotionCartStepperInfoLIZJ2;
                                Intrinsics.checkNotNullParameter(addType, "addType");
                                C0OOK c0ook7 = this.LIZ.b;
                                if (c0ook7 != null && (c0ool5 = c0ook7.LIZ) != null && (eCPromotionCartStepperInfoLIZJ2 = c0ool5.LIZJ()) != null) {
                                    cartNum = eCPromotionCartStepperInfoLIZJ2.getCartNum();
                                } else {
                                    cartNum = 0;
                                }
                                if ((Intrinsics.areEqual(addType, "stepper_add") || Intrinsics.areEqual(addType, "stepper_sub")) && num2 != null) {
                                    C0OOK c0ook8 = this.LIZ.b;
                                    if (c0ook8 != null && (c0ool4 = c0ook8.LIZ) != null && (eCPromotionCartStepperInfoLIZJ = c0ool4.LIZJ()) != null) {
                                        eCPromotionCartStepperInfoLIZJ.setCartNum(num2.intValue());
                                    }
                                    PromotionCardButtonComponent promotionCardButtonComponent = this.LIZ;
                                    C0OOK c0ook9 = promotionCardButtonComponent.b;
                                    if (c0ook9 != null) {
                                        promotionCardButtonComponent.LJ(c0ook9);
                                    }
                                }
                                if (Intrinsics.areEqual(addType, "stepper_sub")) {
                                    return;
                                }
                                if (this.LIZ.g.getVisibility() == 0) {
                                    if (cartNum > 0) {
                                        view = this.LIZ.i;
                                    } else {
                                        view = this.LIZ.j;
                                    }
                                } else {
                                    view = this.LIZ.e;
                                }
                                InterfaceC622650ONo interfaceC622650ONo3 = this.LIZ.d;
                                if (interfaceC622650ONo3 != null && interfaceC622650ONo3.LJI(view)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    ECLogService.INSTANCE.tag("LiveAddCart").i("PromotionCardButtonComponent addCartSuccessForAnim == true");
                                    return;
                                }
                                LivePromotionCardArgsV2 livePromotionCardArgsV24 = this.LIZ.c;
                                if (livePromotionCardArgsV24 != null && (containerHandler3 = livePromotionCardArgsV24.getContainerHandler()) != null && (pairLIZLLL = containerHandler3.LIZLLL()) != null) {
                                    int iIntValue = pairLIZLLL.getFirst().intValue();
                                    int iIntValue2 = pairLIZLLL.getSecond().intValue();
                                    if (iIntValue > 0 && iIntValue2 > 0) {
                                        PromotionCardButtonComponent promotionCardButtonComponent2 = this.LIZ;
                                        int iIntValue3 = pairLIZLLL.getFirst().intValue();
                                        int iIntValue4 = pairLIZLLL.getSecond().intValue();
                                        Context context = promotionCardButtonComponent2.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        if (C2345001Gk3.LIZ(context, C0OOH.LIZ(promotionCardButtonComponent2.e), new float[]{iIntValue3, iIntValue4}, null, null, 0L, null, null, null, false, null, AFLambdaS311S0000000_14.get$arr$(175))) {
                                            ECLogService.INSTANCE.tag("LiveAddCart").i("PromotionCardButtonComponent animPlayed");
                                            return;
                                        }
                                    }
                                }
                                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveAddCart");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("PromotionCardButtonComponent is show toast = ");
                                sb.append(Intrinsics.areEqual(addType, "normal_add"));
                                eCLoggerTag.i(StringBuilderCache.release(sb));
                                if (Intrinsics.areEqual(addType, "normal_add")) {
                                    ECToast eCToast = ECToast.INSTANCE;
                                    Context context2 = this.LIZ.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                    Context context3 = this.LIZ.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    eCToast.showToast(context2, PluginResourcesKt.string(context3, R.string.__res_0x7f11822b), null);
                                }
                            }
                        }, btmModelLIZLLL, interfaceC623520OQxLJ);
                        return;
                    }
                    return;
                }
                if (interfaceC623520OQxLJ == null || (c0oxxLIZIZ4 = interfaceC623520OQxLJ.LIZIZ("check_add_cart", "action_is_null", false, null, null, null)) == null) {
                    return;
                }
                c0oxxLIZIZ4.LIZLLL(false);
                return;
            }
            if (interfaceC623520OQxLJ != null && (c0oxxLIZIZ3 = interfaceC623520OQxLJ.LIZIZ("check_add_cart", "add_cart_disable", false, null, null, null)) != null) {
                c0oxxLIZIZ3.LIZLLL(false);
            }
            Context context = getContext();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            UIUtils.displayToast(context, PluginResourcesKt.string(context2, R.string.__res_0x7f112710));
            return;
        }
        if (!Intrinsics.areEqual(v, this.f)) {
            return;
        }
        C2214481Bf1.LIZ.getClass();
        C2214471Bf0 c2214471Bf0LIZ2 = C2214481Bf1.LIZ("Live");
        Pair[] pairArr2 = new Pair[3];
        pairArr2[0] = TuplesKt.to("button_enabled", String.valueOf(!this.k));
        C0OOK c0ook7 = this.b;
        if (c0ook7 == null || (str = c0ook7.LIZLLL) == null) {
            str = "";
        }
        pairArr2[1] = TuplesKt.to("promotion_id", str);
        C0OOK c0ook8 = this.b;
        if (c0ook8 == null || (str2 = c0ook8.LJ) == null) {
            str2 = "";
        }
        pairArr2[2] = TuplesKt.to("product_id", str2);
        c2214471Bf0LIZ2.LIZLLL(MapsKt__MapsKt.mapOf(pairArr2), "good_list", "cell_action_button");
        if (interfaceC623520OQxLJ != null) {
            interfaceC623520OQxLJ.LIZIZ("click_card", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_area", "button")), null, null);
        }
        LivePromotionCardArgsV2 livePromotionCardArgsV24 = this.c;
        if (livePromotionCardArgsV24 != null && (btmInfo2 = livePromotionCardArgsV24.getBtmInfo()) != null) {
            strAppendIndexIfInList = btmInfo2.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardButtonComponent$doClick$btm$2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LivePromotionCardArgument.BtmInfo) obj).getButtonBtm();
                }
            }, i);
        } else {
            strAppendIndexIfInList = null;
        }
        if (strAppendIndexIfInList != null) {
            strCreateBtmId = strAppendIndexIfInList;
        }
        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(strCreateBtmId, Boolean.TRUE);
        btmItemBuilder2.withView(this.f);
        BtmModel btmModelLIZLLL2 = BtmUtilsKt.LIZLLL(PageFinder.via((View) this.f), strAppendIndexIfInList);
        if (interfaceC623520OQxLJ != null) {
            interfaceC623520OQxLJ.LIZJ(btmModelLIZLLL2);
        }
        boolean z2 = this.k;
        if (!z2) {
            InterfaceC622650ONo interfaceC622650ONo3 = this.d;
            if (interfaceC622650ONo3 != null) {
                LivePromotionCardArgsV2 livePromotionCardArgsV25 = this.c;
                if (livePromotionCardArgsV25 != null && (btmInfo = livePromotionCardArgsV25.getBtmInfo()) != null) {
                    PromotionCardButtonComponent$reportClickInvalidProductEvent$1 promotionCardButtonComponent$reportClickInvalidProductEvent$1 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardButtonComponent$reportClickInvalidProductEvent$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((LivePromotionCardArgument.BtmInfo) obj).getButtonBtm();
                        }
                    };
                    C0OOK c0ook9 = this.b;
                    if (c0ook9 != null) {
                        i2 = c0ook9.LJFF;
                    } else {
                        i2 = 0;
                    }
                    strAppendIndexIfInList2 = btmInfo.appendIndexIfInList(promotionCardButtonComponent$reportClickInvalidProductEvent$1, i2);
                } else {
                    strAppendIndexIfInList2 = null;
                }
                interfaceC622650ONo3.LIZLLL("button", false, strAppendIndexIfInList2, null, v);
            }
            if (interfaceC623520OQxLJ != null && (c0oxxLIZIZ2 = interfaceC623520OQxLJ.LIZIZ("check_buy_btn", "buy_btn_disable", false, null, null, null)) != null) {
                c0oxxLIZIZ2.LIZLLL(false);
                return;
            }
            return;
        }
        InterfaceC622650ONo interfaceC622650ONo4 = this.d;
        if (interfaceC622650ONo4 != null) {
            interfaceC622650ONo4.LIZLLL("button", z2, strAppendIndexIfInList, btmItemBuilder2, this.f);
        }
        C0OOK c0ook10 = this.b;
        if (c0ook10 != null && (c0ool = c0ook10.LIZ) != null && (c0onhLIZIZ = c0ool.LIZIZ()) != null && (c0a42LIZ = c0onhLIZIZ.LIZ()) != null) {
            if (interfaceC623520OQxLJ != null) {
                interfaceC623520OQxLJ.LIZIZ("check_buy_btn", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0a42LIZ)), null, null);
            }
            InterfaceC622650ONo interfaceC622650ONo5 = this.d;
            if (interfaceC622650ONo5 == null) {
                return;
            }
            interfaceC622650ONo5.LIZ("button", 1, c0a42LIZ, 0, 0, null, btmModelLIZLLL2, interfaceC623520OQxLJ);
            return;
        }
        if (interfaceC623520OQxLJ == null || (c0oxxLIZIZ = interfaceC623520OQxLJ.LIZIZ("check_buy_btn", "buy_btn_action_is_null", false, null, null, null)) == null) {
            return;
        }
        c0oxxLIZIZ.LIZLLL(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0489  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C0OOK r18) {
        /*
            Method dump skipped, instructions count: 1178
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardButtonComponent.LIZIZ(X.0OOK):void");
    }

    public final void LIZ(int i, String str) {
        if (str.length() > i) {
            this.f.setMaxLines(1);
            int i2 = C0OE5.LIZ;
            C0OE5.LIZ(12, 4, this.f.getLayoutParams().width, str, this.f, UtilityKotlinExtentionsKt.LIZJ(6) * 2);
        } else {
            this.f.setTextSize(12.0f);
        }
        this.f.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardButtonComponent(Context context, AttributeSet attributeSet) {
        Float f;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iFloatValue = 14;
        this.l = 14;
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d348a, this, true);
        setRadius(PluginResourcesKt.pluginResources(context).getDimension(R.dimen.__res_0x7f070a37));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2cp_res_0x7f0ab876);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c6y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nl1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ECDraweeView eCDraweeView = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.h = eCDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ux_res_0x7f0ab50c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.i = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nl0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ECDraweeView eCDraweeView2 = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.j = eCDraweeView2;
        Object objLIZLLL = C357840Dtj.LIZLLL(Float.valueOf(textView2.getTextSize()));
        if ((objLIZLLL instanceof Float) && (f = (Float) objLIZLLL) != null) {
            iFloatValue = (int) f.floatValue();
        }
        this.l = iFloatValue;
        C321390Cc2.LIZIZ(imageView, null, null, new ALambdaS898S0100000_14(this, 136));
        C321390Cc2.LIZIZ(textView, null, "bind_key_live_promotion_list", new ALambdaS898S0100000_14(this, 137));
        C321390Cc2.LIZIZ(eCDraweeView, null, null, new ALambdaS898S0100000_14(this, 138));
        C321390Cc2.LIZIZ(eCDraweeView2, null, null, new ALambdaS898S0100000_14(this, 139));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imageView, new View.OnLongClickListener() { // from class: X.050W
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C050W.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C050W c050w, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c050w.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.PromotionCardButtonComponent$5", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_component_PromotionCardButtonComponent$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c050w.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.050X
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C050X.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C050X c050x, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c050x.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.PromotionCardButtonComponent$6", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_component_PromotionCardButtonComponent$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c050x.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    public final void LIZJ(StepperActionType stepperActionType, InterfaceC623520OQx interfaceC623520OQx) {
        int i;
        String strAppendIndexIfInList;
        ECPromotionCartStepperInfo eCPromotionCartStepperInfoLIZJ;
        String strCreateBtmId;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ;
        String str;
        C0A42 c0a42LIZ;
        boolean z;
        String str2;
        String str3;
        String str4;
        C0OXX c0oxxLIZIZ;
        int i2;
        InterfaceC622650ONo interfaceC622650ONo;
        int i3;
        C0OOL c0ool;
        ECPromotionCartStepperInfo eCPromotionCartStepperInfoLIZJ2;
        IECUserTrackerMarketingService marketingService;
        LivePromotionCardV2$containerAbility$1$eventAction$1 livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2;
        C0OXX c0oxxLIZIZ2;
        C0OXX c0oxxLIZIZ3;
        C0OOL c0ool2;
        LivePromotionCardArgument.BtmInfo btmInfo;
        C0OOK c0ook = this.b;
        if (c0ook != null) {
            i = c0ook.LJFF;
        } else {
            i = 0;
        }
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.c;
        if (livePromotionCardArgsV2 != null && (btmInfo = livePromotionCardArgsV2.getBtmInfo()) != null) {
            strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardButtonComponent$clickStepper$btm$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LivePromotionCardArgument.BtmInfo) obj).getStepperBtm();
                }
            }, i);
        } else {
            strAppendIndexIfInList = null;
        }
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZJ(BtmUtilsKt.LIZLLL(PageFinder.via(this.g), strAppendIndexIfInList));
        }
        C0OOK c0ook2 = this.b;
        if (c0ook2 != null && (c0ool2 = c0ook2.LIZ) != null) {
            eCPromotionCartStepperInfoLIZJ = c0ool2.LIZJ();
        } else {
            eCPromotionCartStepperInfoLIZJ = null;
        }
        if (eCPromotionCartStepperInfoLIZJ == null) {
            Context context = getContext();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            UIUtils.displayToast(context, PluginResourcesKt.string(context2, R.string.__res_0x7f112710));
            if (interfaceC623520OQx != null && (c0oxxLIZIZ3 = interfaceC623520OQx.LIZIZ("check_stepper", "stepper_info_is_null", false, null, null, null)) != null) {
                c0oxxLIZIZ3.LIZLLL(false);
                return;
            }
            return;
        }
        int cartNum = eCPromotionCartStepperInfoLIZJ.getCartNum();
        if (cartNum <= 0 && stepperActionType == StepperActionType.STEPPER_SUB) {
            if (interfaceC623520OQx != null && (c0oxxLIZIZ2 = interfaceC623520OQx.LIZIZ("check_stepper", "stepper_sub_data_error", false, null, null, null)) != null) {
                c0oxxLIZIZ2.LIZLLL(false);
                return;
            }
            return;
        }
        if (strAppendIndexIfInList != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strAppendIndexIfInList, Boolean.FALSE);
            btmItemBuilder.withView(this.g);
            strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        } else {
            strCreateBtmId = "";
        }
        StepperActionType stepperActionType2 = StepperActionType.STEPPER_ADD;
        if (stepperActionType == stepperActionType2) {
            InterfaceC622650ONo interfaceC622650ONo2 = this.d;
            if (interfaceC622650ONo2 != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2 = interfaceC622650ONo2.LIZIZ()) != null) {
                livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ2.LIZ(strAppendIndexIfInList, strCreateBtmId);
            }
        } else {
            InterfaceC622650ONo interfaceC622650ONo3 = this.d;
            if (interfaceC622650ONo3 != null && (livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ = interfaceC622650ONo3.LIZIZ()) != null) {
                livePromotionCardV2$containerAbility$1$eventAction$1LIZIZ.LJIILL(strAppendIndexIfInList, strCreateBtmId);
            }
        }
        if (stepperActionType == stepperActionType2) {
            str = "live_add_cart_from_cart_pendant";
        } else {
            str = "live_sub_cart_from_cart_pendant";
        }
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
            marketingService.postAction(str, PostActionType.DO, "live");
        }
        C0OOK c0ook3 = this.b;
        if (c0ook3 != null && (c0ool = c0ook3.LIZ) != null && (eCPromotionCartStepperInfoLIZJ2 = c0ool.LIZJ()) != null) {
            c0a42LIZ = eCPromotionCartStepperInfoLIZJ2.LIZ();
        } else {
            c0a42LIZ = null;
        }
        if (c0a42LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        if (stepperActionType == stepperActionType2) {
            str2 = "cell_add_cart";
        } else {
            str2 = "cell_sub_cart";
        }
        C2214481Bf1.LIZ.getClass();
        C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("button_enabled", String.valueOf(z));
        C0OOK c0ook4 = this.b;
        if (c0ook4 != null) {
            str3 = c0ook4.LIZLLL;
        } else {
            str3 = null;
        }
        pairArr[1] = TuplesKt.to("promotion_id", str3);
        C0OOK c0ook5 = this.b;
        if (c0ook5 != null) {
            str4 = c0ook5.LJ;
        } else {
            str4 = null;
        }
        pairArr[2] = TuplesKt.to("product_id", str4);
        c2214471Bf0LIZ.LIZLLL(MapsKt__MapsKt.mapOf(pairArr), "good_list", str2);
        if (z) {
            if (strAppendIndexIfInList != null) {
                new BtmItemBuilder(strAppendIndexIfInList, Boolean.TRUE).withView(this.g);
            }
            BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via(this.g), strAppendIndexIfInList);
            if (stepperActionType == stepperActionType2) {
                i2 = cartNum + 1;
            } else {
                i2 = cartNum - 1;
            }
            if (interfaceC623520OQx != null) {
                interfaceC623520OQx.LIZIZ("check_stepper", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("target_combo_num", String.valueOf(i2)), TuplesKt.to("action_type", stepperActionType.toString())), null, null);
            }
            C0A42 c0a42LIZ2 = eCPromotionCartStepperInfoLIZJ.LIZ();
            if (c0a42LIZ2 != null && (interfaceC622650ONo = this.d) != null) {
                if (stepperActionType == stepperActionType2) {
                    i3 = 4;
                } else {
                    i3 = 5;
                }
                interfaceC622650ONo.LIZ("button", Integer.valueOf(i3), c0a42LIZ2, i2, 0, null, btmModelLIZLLL, interfaceC623520OQx);
                return;
            }
            return;
        }
        if (interfaceC623520OQx != null && (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("check_stepper", "stepper_disable", false, null, null, null)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
        Context context3 = getContext();
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        UIUtils.displayToast(context3, PluginResourcesKt.string(context4, R.string.__res_0x7f112710));
    }
}
