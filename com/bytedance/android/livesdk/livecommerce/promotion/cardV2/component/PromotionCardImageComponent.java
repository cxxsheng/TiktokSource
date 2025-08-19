package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component;

import X.C048U;
import X.C0OIG;
import X.C0OJZ;
import X.C0ONV;
import X.C0ONW;
import X.C0ONX;
import X.C0ONZ;
import X.C0OR7;
import X.C0ORC;
import X.C0XNL;
import X.C1886380z4z;
import X.C321390Cc2;
import X.C337620D5h;
import X.C434001fj;
import X.C622520ONb;
import X.C622550ONe;
import X.InterfaceC622650ONo;
import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoBindConfig;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.response.BottomBannerType;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphereData;
import com.bytedance.android.ec.model.response.ECAuctionCountdownAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionDigitalAtmosphere;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.promotion.card.Decision;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.utils.HotAtmosphereHelperV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECPromotionImageView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.livecommerce.view.roundcorner.ECPromotionTopTagLinearlayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS590S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.ALambdaS96S1200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes7.dex */
public final class PromotionCardImageComponent extends FrameLayout {
    public LivePromotionCardArgsV2 a;
    public InterfaceC622650ONo b;
    public C0ONW c;
    public final ECPromotionImageView d;
    public final ECPromotionTopTagLinearlayout e;
    public final ECDraweeView f;
    public final TextView g;
    public final TextView h;
    public final ECDraweeView i;
    public final ECDraweeView j;
    public final ViewGroup k;
    public final ECHotAtmosphereView l;

    /* renamed from: m, reason: collision with root package name */
    public AuctionHotAtmosphereView f6834m;
    public final ViewStub n;
    public final C0ORC o;
    public HotAtmosphereHelperV2 p;
    public C0ONZ q;
    public final Function1<C622520ONb, Unit> r;
    public C622550ONe s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6835t;

    public final void setAbility(InterfaceC622650ONo ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.b = ability;
    }

    public final void setArgument(LivePromotionCardArgsV2 argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
        this.l.setDegradeModeCallback(new ALambdaS845S0100000_14(argument, 170));
    }

    public final void LIZJ(C0ONV promotionImage) {
        Intrinsics.checkNotNullParameter(promotionImage, "promotionImage");
        this.f6835t = true;
        this.s = new C622550ONe();
        String strLIZLLL = promotionImage.LIZLLL();
        C1886380z4z c1886380z4z = new C1886380z4z("ec_live", "goods_info_view");
        ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 141);
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            ImageExtensionsKt.LJFF(strLIZLLL, c1886380z4z, null, null, null, aLambdaS898S0100000_14, 96);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.PromotionCardImageComponent", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_component_PromotionCardImageComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C0ONW model) {
        C0ONV c0onv;
        String str;
        C0ONV c0onv2;
        C0ONX c0onxLIZJ;
        Long lLIZLLL;
        KProperty1<LivePromotionCardArgument.BtmInfo, String> kProperty1;
        String strAppendIndexIfInList;
        String strLIZ;
        ECEventHistoryMap historyMap;
        String str2;
        LivePromotionCardArgument.BtmInfo btmInfo;
        Integer numValueOf;
        C0OIG c0oig;
        IPromotionUIConfig.Style styleLIZ;
        Boolean boolIsVisibility;
        C0OIG c0oig2;
        IPromotionUIConfig.Style styleLIZ2;
        C0ONV c0onv3;
        boolean decision;
        C0ONV c0onv4;
        C0ONX c0onxLIZJ2;
        Long lLIZLLL2;
        KProperty1<LivePromotionCardArgument.BtmInfo, String> kProperty12;
        String strAppendIndexIfInList2;
        String strLIZ2;
        ECEventHistoryMap historyMap2;
        String str3;
        LivePromotionCardArgument.BtmInfo btmInfo2;
        int i;
        ILivePromotionCardContainerHandler containerHandler;
        ILivePromotionCardContainerHandler containerHandler2;
        C0OIG c0oig3;
        IPromotionUIConfig.Style styleLIZ3;
        IPromotionUIConfig.Design design;
        C0ONZ c0onz;
        Intrinsics.checkNotNullParameter(model, "model");
        C0ONW c0onw = this.c;
        List<C622520ONb> listLJFF = null;
        if (c0onw != null) {
            c0onv = c0onw.LIZ;
        } else {
            c0onv = null;
        }
        if (!Intrinsics.areEqual(c0onv, model.LIZ) && (c0onz = this.q) != null) {
            Lazy lazy = UIUtils.LIZ;
            QmiHandler.removeCallbacks2(UIUtils.LIZIZ(), c0onz);
        }
        this.c = model;
        this.d.setPromotionImageBindConfig(new ECFrescoBindConfig(new ECFrescoHelper.ECControllerListener() { // from class: X.0ONa
            @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ECControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str4, Throwable th) {
                String str5;
                String str6;
                C0ONW c0onw2 = this.LIZ.c;
                if (c0onw2 != null) {
                    str5 = c0onw2.LJIIIZ;
                    str6 = c0onw2.LJIIJ;
                } else {
                    str5 = null;
                    str6 = null;
                }
                C2345511Gks.LIZ(str5, str6, Action.SHOP_LIST_PIC_FAIL, null);
            }
        }, 2));
        this.d.setForceRadius(10);
        this.d.setCallerContext(new C1886380z4z("ec_live", "goods_info_view"));
        C0ONW c0onw2 = this.c;
        if (c0onw2 != null && (c0oig3 = c0onw2.LIZJ) != null && (styleLIZ3 = c0oig3.LIZ(PromotionCardModuleName.ImageAreaIndex)) != null && (design = styleLIZ3.getDesign()) != null) {
            UIConfigHelper.LIZJ(this.e, IPromotionUIConfig.Design.LIZ(design));
        }
        ECPromotionImageView eCPromotionImageView = this.d;
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.a;
        if (livePromotionCardArgsV2 == null || (containerHandler2 = livePromotionCardArgsV2.getContainerHandler()) == null || (str = (String) ILivePromotionCardContainerHandler.DefaultImpls.getSceneStyle$default(containerHandler2, ILivePromotionCardContainerHandler.Scene.ExplainBarWaveIcon, Reflection.getOrCreateKotlinClass(String.class), null, 4, null)) == null || str.length() <= 0) {
            str = "live_music_wave_icon_normal.json";
        }
        eCPromotionImageView.setAnimation(str);
        C0ONW c0onw3 = this.c;
        if (c0onw3 != null) {
            if (this.f6835t) {
                this.d.LIZ();
                C622550ONe c622550ONe = this.s;
                if (c622550ONe != null) {
                    c622550ONe.LIZIZ = 1;
                    if (!c622550ONe.LIZJ) {
                        Runnable runnable = c622550ONe.LIZ;
                        if (runnable != null) {
                            runnable.run();
                        }
                        c622550ONe.LIZJ = true;
                    }
                }
                this.f6835t = false;
            } else {
                ECPromotionImageView eCPromotionImageView2 = this.d;
                ECFrescoHelper.LIZIZ(eCPromotionImageView2.b, c0onw3.LIZ.LIZLLL(), -1, -1, eCPromotionImageView2.l);
                eCPromotionImageView2.LIZ();
            }
            String strLJI = c0onw3.LIZ.LJI();
            if (strLJI != null) {
                ECPromotionImageView eCPromotionImageView3 = this.d;
                eCPromotionImageView3.d.setText(strLJI);
                eCPromotionImageView3.d.setVisibility(0);
            }
            ECPromotionImageView eCPromotionImageView4 = this.d;
            String strLIZIZ = c0onw3.LIZ.LIZIZ();
            eCPromotionImageView4.getClass();
            if (!TextUtils.isEmpty(strLIZIZ)) {
                eCPromotionImageView4.c.setVisibility(0);
                ECLiveImageUtils.loadPromotionSmallImage(eCPromotionImageView4.c, strLIZIZ, eCPromotionImageView4.getImageRadius(), R.color.transparent, null);
            } else {
                ECNetImageView eCNetImageView = eCPromotionImageView4.c;
                if (eCNetImageView != null) {
                    eCNetImageView.setVisibility(8);
                }
            }
        }
        boolean z = model.LJFF;
        ECPromotionImageView eCPromotionImageView5 = this.d;
        eCPromotionImageView5.k.setVisibility(8);
        TextView textView = eCPromotionImageView5.j;
        textView.setText(PluginResourcesKt.string(textView.getContext(), com.ss.android.ugc.aweme.R.string.__res_0x7f1127c9));
        this.k.setVisibility(8);
        String str4 = "";
        if (z) {
            LivePromotionCardArgsV2 livePromotionCardArgsV22 = this.a;
            if (livePromotionCardArgsV22 != null && (containerHandler = livePromotionCardArgsV22.getContainerHandler()) != null) {
                decision = containerHandler.getDecision(Decision.HIDE_EXPLAINING_ANIM);
            } else {
                decision = false;
            }
            ECPromotionImageView eCPromotionImageView6 = this.d;
            eCPromotionImageView6.getClass();
            if (ECAppInfoService.INSTANCE.isAweme()) {
                eCPromotionImageView6.h.setVisibility(0);
                if (decision) {
                    eCPromotionImageView6.g.setVisibility(8);
                    eCPromotionImageView6.g.clearAnimation();
                } else {
                    eCPromotionImageView6.g.setVisibility(0);
                    eCPromotionImageView6.g.setAnimation(eCPromotionImageView6.f6837m);
                    eCPromotionImageView6.g.playAnimation();
                    eCPromotionImageView6.g.loop(true);
                }
            } else {
                eCPromotionImageView6.e.setVisibility(0);
                C048U c048u = eCPromotionImageView6.f.a;
                c048u.k = true;
                c048u.invalidate();
            }
            TextView textView2 = eCPromotionImageView6.j;
            textView2.setText(PluginResourcesKt.string(textView2.getContext(), com.ss.android.ugc.aweme.R.string.__res_0x7f1127c9));
            this.d.getExplaingingLayout().setClickable(false);
            C0ONW c0onw4 = this.c;
            if (c0onw4 != null && (c0onv4 = c0onw4.LIZ) != null && (c0onxLIZJ2 = c0onv4.LIZJ()) != null && (lLIZLLL2 = c0onxLIZJ2.LIZLLL()) != null && lLIZLLL2.longValue() > 50) {
                this.d.setBottomBannerInfo(c0onxLIZJ2);
                BottomBannerType bottomBannerTypeLIZIZ = c0onxLIZJ2.LIZIZ();
                if (bottomBannerTypeLIZIZ != null && C434001fj.LIZ[bottomBannerTypeLIZIZ.ordinal()] == 1) {
                    kProperty12 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent$update3DModelStatus$btmInfo$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((LivePromotionCardArgument.BtmInfo) obj).LJIIIIZZ;
                        }
                    };
                } else {
                    kProperty12 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent$update3DModelStatus$btmInfo$2
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((LivePromotionCardArgument.BtmInfo) obj).getPlaybackBtm();
                        }
                    };
                }
                LivePromotionCardArgsV2 livePromotionCardArgsV23 = this.a;
                if (livePromotionCardArgsV23 != null && (btmInfo2 = livePromotionCardArgsV23.getBtmInfo()) != null) {
                    C0ONW c0onw5 = this.c;
                    if (c0onw5 != null) {
                        i = c0onw5.LJI;
                    } else {
                        i = 0;
                    }
                    strAppendIndexIfInList2 = btmInfo2.appendIndexIfInList(kProperty12, i);
                } else {
                    strAppendIndexIfInList2 = null;
                }
                View explaingingLayout = this.d.getExplaingingLayout();
                Intrinsics.checkNotNullExpressionValue(explaingingLayout, "getExplaingingLayout(...)");
                C321390Cc2.LIZIZ(explaingingLayout, null, "bind_key_live_promotion_list", new ALambdaS96S1200000_14(strAppendIndexIfInList2, this, c0onxLIZJ2, 8));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livesdk_");
                C0OJZ c0ojzLJI = c0onxLIZJ2.LJI();
                if (c0ojzLJI == null || (strLIZ2 = c0ojzLJI.LIZ()) == null) {
                    strLIZ2 = "";
                }
                sb.append(strLIZ2);
                sb.append("_show");
                String strRelease = StringBuilderCache.release(sb);
                LivePromotionCardArgsV2 livePromotionCardArgsV24 = this.a;
                if (livePromotionCardArgsV24 != null && (historyMap2 = livePromotionCardArgsV24.getHistoryMap()) != null) {
                    C0ONW c0onw6 = this.c;
                    if (c0onw6 != null && (str3 = c0onw6.LIZLLL) != null) {
                        str4 = str3;
                    }
                    historyMap2.doActionIfNotContains(strRelease, str4, new ALambdaS190S1100000_14(this, strAppendIndexIfInList2, 11));
                }
            }
        } else if (!z) {
            C0ONW c0onw7 = this.c;
            if (c0onw7 != null && (c0onv2 = c0onw7.LIZ) != null && (c0onxLIZJ = c0onv2.LIZJ()) != null && (lLIZLLL = c0onxLIZJ.LIZLLL()) != null && lLIZLLL.longValue() < 50) {
                C0ONW c0onw8 = this.c;
                if (c0onw8 != null && (c0oig = c0onw8.LIZJ) != null && (styleLIZ = c0oig.LIZ(PromotionCardModuleName.ImageAreaBottomTip)) != null && (boolIsVisibility = styleLIZ.isVisibility()) != null && !boolIsVisibility.booleanValue()) {
                    this.k.setVisibility(8);
                } else {
                    BottomBannerType bottomBannerTypeLIZIZ2 = c0onxLIZJ.LIZIZ();
                    if (bottomBannerTypeLIZIZ2 != null && C434001fj.LIZ[bottomBannerTypeLIZIZ2.ordinal()] == 1) {
                        kProperty1 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent$updateExplainPlaybackOrRequestExplainInfo$btmInfo$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((LivePromotionCardArgument.BtmInfo) obj).LJIIIIZZ;
                            }
                        };
                    } else {
                        kProperty1 = new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent$updateExplainPlaybackOrRequestExplainInfo$btmInfo$2
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((LivePromotionCardArgument.BtmInfo) obj).getPlaybackBtm();
                            }
                        };
                    }
                    LivePromotionCardArgsV2 livePromotionCardArgsV25 = this.a;
                    if (livePromotionCardArgsV25 != null && (btmInfo = livePromotionCardArgsV25.getBtmInfo()) != null) {
                        C0ONW c0onw9 = this.c;
                        if (c0onw9 != null) {
                            numValueOf = Integer.valueOf(c0onw9.LJI);
                        } else {
                            numValueOf = null;
                        }
                        strAppendIndexIfInList = btmInfo.appendIndexIfInList(kProperty1, C337620D5h.LJFF(0, numValueOf));
                    } else {
                        strAppendIndexIfInList = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("livesdk_");
                    C0OJZ c0ojzLJI2 = c0onxLIZJ.LJI();
                    if (c0ojzLJI2 == null || (strLIZ = c0ojzLJI2.LIZ()) == null) {
                        strLIZ = "";
                    }
                    sb2.append(strLIZ);
                    sb2.append("_show");
                    String strRelease2 = StringBuilderCache.release(sb2);
                    LivePromotionCardArgsV2 livePromotionCardArgsV26 = this.a;
                    if (livePromotionCardArgsV26 != null && (historyMap = livePromotionCardArgsV26.getHistoryMap()) != null) {
                        C0ONW c0onw10 = this.c;
                        if (c0onw10 != null && (str2 = c0onw10.LIZLLL) != null) {
                            str4 = str2;
                        }
                        historyMap.doActionIfNotContains(strRelease2, str4, new ALambdaS190S1100000_14(this, strAppendIndexIfInList, 12));
                    }
                    String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(c0onxLIZJ.LJFF());
                    if (strTakeIfNotEmpty == null) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        strTakeIfNotEmpty = PluginResourcesKt.string(context, com.ss.android.ugc.aweme.R.string.__res_0x7f1128b0);
                    }
                    this.h.setText(strTakeIfNotEmpty);
                    this.k.setAlpha(1.0f);
                    LIZ(this.i, c0onxLIZJ.LIZJ(), "ec_promotion_card_bottom_banner_left");
                    LIZ(this.j, c0onxLIZJ.LJ(), "ec_promotion_card_bottom_banner_right");
                    this.k.setVisibility(0);
                    C321390Cc2.LIZIZ(this.k, null, "bind_key_live_promotion_list", new ALambdaS96S1200000_14(this, strAppendIndexIfInList, c0onxLIZJ, 9));
                    this.k.setFocusable(true);
                    ViewGroup viewGroup = this.k;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strTakeIfNotEmpty);
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    sb3.append(PluginResourcesKt.string(context2, com.ss.android.ugc.aweme.R.string.__res_0x7f112746));
                    viewGroup.setContentDescription(StringBuilderCache.release(sb3));
                }
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C0ONW c0onw11 = this.c;
        if (c0onw11 != null && (c0onv3 = c0onw11.LIZ) != null) {
            listLJFF = c0onv3.LJFF();
        }
        UtilityKotlinExtentionsKt.LIZLLL(c0onw11, listLJFF, new ALambdaS951S0100000_14(this, 14));
        LIZLLL(model, false);
        C0ONW c0onw12 = this.c;
        if (c0onw12 != null && (c0oig2 = c0onw12.LIZJ) != null && (styleLIZ2 = c0oig2.LIZ(PromotionCardModuleName.HotAtmosphere)) != null) {
            UIConfigHelper.LIZLLL(this.l, styleLIZ2);
            AuctionHotAtmosphereView auctionHotAtmosphereView = this.f6834m;
            if (auctionHotAtmosphereView != null) {
                UIConfigHelper.LIZLLL(auctionHotAtmosphereView, styleLIZ2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardImageComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = new ALambdaS898S0100000_14(this, 140);
        PluginResourcesKt.inflate(context, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d348d, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.te2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ECPromotionImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._0y__res_0x7f0aaf75);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ECPromotionTopTagLinearlayout eCPromotionTopTagLinearlayout = (ECPromotionTopTagLinearlayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = eCPromotionTopTagLinearlayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.nls);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._21i_res_0x7f0abc62);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._1_t_res_0x7f0ab789);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._1_u_res_0x7f0ab78a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._1_v_res_0x7f0ab78b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._1_s_res_0x7f0ab788);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.oc4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ECHotAtmosphereView eCHotAtmosphereView = (ECHotAtmosphereView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.l = eCHotAtmosphereView;
        this.n = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.oc6);
        eCPromotionTopTagLinearlayout.a.LIZLLL(UtilityKotlinExtentionsKt.LIZJ(10), 0, 0, UtilityKotlinExtentionsKt.LIZJ(10));
        this.o = new C0ORC(eCHotAtmosphereView, eCPromotionTopTagLinearlayout, new ALambdaS951S0100000_14(this, 13));
    }

    public final void LIZLLL(C0ONW c0onw, boolean z) {
        ECAuctionCountdownAtmosphere countDown;
        ECAuctionAtmosphereData data;
        String num;
        InterfaceC622650ONo interfaceC622650ONo;
        AuctionHotAtmosphereView auctionHotAtmosphereView;
        Integer intOrNull;
        ECAuctionAtmosphereData data2;
        String str;
        InterfaceC622650ONo interfaceC622650ONo2;
        Integer intOrNull2;
        ECHotAtmosphere eCHotAtmosphereLJ = c0onw.LIZ.LJ();
        ECAuctionAtmosphere eCAuctionAtmosphereLIZ = c0onw.LIZ.LIZ();
        if (eCHotAtmosphereLJ != null && (((str = eCHotAtmosphereLJ.num) == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull2.intValue() <= 0) && (interfaceC622650ONo2 = this.b) != null)) {
            interfaceC622650ONo2.LJFF(Action.SHOP_LIST_HOT_ATMOSPHERE_DATA_ERR);
        }
        if (eCAuctionAtmosphereLIZ != null) {
            ECAuctionDigitalAtmosphere digital = eCAuctionAtmosphereLIZ.getDigital();
            View viewInflate = null;
            if ((((digital == null || (data2 = digital.getData()) == null || (num = data2.getNum()) == null) && ((countDown = eCAuctionAtmosphereLIZ.getCountDown()) == null || (data = countDown.getData()) == null || (num = data.getNum()) == null)) || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(num)) == null || intOrNull.intValue() <= 0) && (interfaceC622650ONo = this.b) != null) {
                interfaceC622650ONo.LJFF(Action.SHOP_LIST_HOT_ATMOSPHERE_DATA_ERR);
            }
            if (this.f6834m == null) {
                ViewStub viewStub = this.n;
                if (viewStub != null) {
                    viewInflate = viewStub.inflate();
                }
                if ((viewInflate instanceof AuctionHotAtmosphereView) && (auctionHotAtmosphereView = (AuctionHotAtmosphereView) viewInflate) != null) {
                    this.f6834m = auctionHotAtmosphereView;
                    this.p = new HotAtmosphereHelperV2(auctionHotAtmosphereView, this.e, new ALambdaS590S0200000_14(this, auctionHotAtmosphereView, 7));
                }
            }
            HotAtmosphereHelperV2 hotAtmosphereHelperV2 = this.p;
            if (hotAtmosphereHelperV2 != null) {
                hotAtmosphereHelperV2.LIZ(c0onw, z);
            }
            HotAtmosphereHelperV2 hotAtmosphereHelperV22 = this.p;
            if (hotAtmosphereHelperV22 != null) {
                C0OR7.LIZ.LIZIZ(hotAtmosphereHelperV22);
                return;
            }
            return;
        }
        HotAtmosphereHelperV2 hotAtmosphereHelperV23 = this.p;
        if (hotAtmosphereHelperV23 != null) {
            hotAtmosphereHelperV23.LIZJ(c0onw);
        }
        C0ORC c0orc = this.o;
        if (c0orc == null) {
            return;
        }
        c0orc.LIZ(c0onw, z);
    }

    public static void LIZ(ECDraweeView eCDraweeView, ECUrlModel eCUrlModel, String str) {
        boolean z;
        if (eCUrlModel != null) {
            boolean z2 = false;
            eCDraweeView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
            if (layoutParams != null) {
                Integer numValueOf = Integer.valueOf(eCUrlModel.getWidth());
                if (numValueOf.intValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                Integer num = null;
                if (!Boolean.valueOf(z).booleanValue()) {
                    numValueOf = null;
                }
                layoutParams.width = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(C337620D5h.LJFF(12, numValueOf)));
                Integer numValueOf2 = Integer.valueOf(eCUrlModel.getHeight());
                if (numValueOf2.intValue() > 0) {
                    z2 = true;
                }
                if (Boolean.valueOf(z2).booleanValue()) {
                    num = numValueOf2;
                }
                layoutParams.height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(C337620D5h.LJFF(12, num)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
            }
            ImageHelper.LIZIZ(eCDraweeView, eCUrlModel, new C1886380z4z("ec_live", str), null, null, null, null);
            return;
        }
        eCDraweeView.setVisibility(8);
    }
}
