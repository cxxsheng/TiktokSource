package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin;

import X.C1013230cMg;
import X.C1BYQ;
import X.C1BYR;
import X.C547560LSt;
import X.C5663022o;
import X.C978570bSm;
import X.C979490bUG;
import X.C980000bV5;
import X.C981010bWi;
import X.C984140bbl;
import X.InterfaceC1009050cFw;
import X.InterfaceC1223740hqD;
import X.InterfaceC2208541BPd;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.PinTopCouponUIContainer;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.TopGuideType;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.lynx.tasm.behavior.shadow.text.ForegroundColorSpan;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class PinTopCouponUIHandler implements InterfaceC2208541BPd, InterfaceC1223740hqD {
    public final NearbyContainerViewModel a;
    public PinTopCouponUIContainer b;
    public NearbyTabPinTopConfig.PinTopCouponInfo c;
    public NearbyPageType d;
    public boolean e;

    @Override // X.InterfaceC2208541BPd
    public final void LJ(PinTopFailedReason reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.InterfaceC2208541BPd
    public final void onSuccess() {
        NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo = this.c;
        if (pinTopCouponInfo == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PinTopCouponUIHandler$onSuccess$1$1(this, pinTopCouponInfo, null), 2, null);
    }

    @Override // X.InterfaceC1223740hqD
    public final void onShow() {
        String componentId;
        final PinTopCouponUIContainer pinTopCouponUIContainer = this.b;
        if (pinTopCouponUIContainer != null) {
            pinTopCouponUIContainer.g = System.currentTimeMillis();
            final NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo = pinTopCouponUIContainer.f;
            if (pinTopCouponInfo != null) {
                NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(NearbyFeedPreloadManager.LJIIIIZZ(pinTopCouponInfo.getImageUrl()));
                lightenImageRequestBuilderLoad.autoPlayAnimations(false);
                lightenImageRequestBuilderLoad.callerId("nearby_pin_top_coupon");
                lightenImageRequestBuilderLoad.with(pinTopCouponUIContainer.getContext());
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.into(pinTopCouponUIContainer.a);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0bmW
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        final AnimatedDrawable2 animatedDrawable2;
                        Long lValueOf = null;
                        if (animatable instanceof AnimatedDrawable2) {
                            animatedDrawable2 = (AnimatedDrawable2) animatable;
                        } else {
                            animatedDrawable2 = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onComplete: ");
                        if (animatedDrawable2 != null) {
                            lValueOf = Long.valueOf(animatedDrawable2.getLoopDurationMs());
                        }
                        sb.append(lValueOf);
                        StringBuilderCache.release(sb);
                        if (animatedDrawable2 != null) {
                            animatedDrawable2.setAnimationBackend(new C1892900zFV(animatedDrawable2.getAnimationBackend(), 1));
                            animatedDrawable2.setAnimationListener(pinTopCouponUIContainer);
                        }
                        if (pinTopCouponInfo.getGuideType() == TopGuideType.GuideTypeEnhanceSnackBar) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            PinTopCouponUIContainer pinTopCouponUIContainer2 = pinTopCouponUIContainer;
                            long j = jCurrentTimeMillis - pinTopCouponUIContainer2.g;
                            if (j < 2000 && j > 0) {
                                SmartImageView smartImageView = pinTopCouponUIContainer2.a;
                                if (smartImageView != null) {
                                    TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0bmX
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            AnimatedDrawable2 animatedDrawable22 = animatedDrawable2;
                                            if (animatedDrawable22 != null) {
                                                animatedDrawable22.start();
                                            }
                                        }
                                    }, j);
                                    return;
                                }
                                return;
                            }
                            if (animatedDrawable2 == null) {
                                return;
                            }
                            animatedDrawable2.start();
                            return;
                        }
                        if (animatedDrawable2 == null) {
                            return;
                        }
                        animatedDrawable2.start();
                    }
                });
            }
        }
        if (!this.e) {
            C979490bUG.LIZ(new C980000bV5(true, ICommonResourceAbility.DialogVoidType.COLD_START, null, 28), this.d);
            C979490bUG.LIZ(new C978570bSm("dialog", "top_dialog", true), this.d);
        }
        this.e = true;
        Map<String, C984140bbl> frequencyInfoMap = this.a.getFrequencyInfoMap();
        NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo2 = this.c;
        if (pinTopCouponInfo2 != null) {
            componentId = pinTopCouponInfo2.getComponentId();
        } else {
            componentId = null;
        }
        C984140bbl c984140bbl = frequencyInfoMap.get(componentId);
        if (c984140bbl == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PinTopCouponUIHandler$onShow$1$1(c984140bbl, null), 2, null);
    }

    public PinTopCouponUIHandler(NearbyContainerViewModel containerVM) {
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        this.a = containerVM;
        this.d = NearbyPageType.TAB_GROUP_BUY;
    }

    @Override // X.InterfaceC1223740hqD
    public final void LJFF(PinTopDismissReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.e) {
            C979490bUG.LIZ(new C980000bV5(false, ICommonResourceAbility.DialogVoidType.COLD_START, null, 28), this.d);
            C979490bUG.LIZ(new C978570bSm("dialog", "top_dialog", false), this.d);
        }
        this.e = false;
    }

    public static Map LJI(NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo) {
        HashMap map = new HashMap();
        NearbyTabPinTopConfig.CouponInfo couponInfo = pinTopCouponInfo.getCouponInfo();
        String str = "";
        if (couponInfo != null) {
            String couponId = couponInfo.getCouponId();
            if (couponId == null) {
                couponId = "";
            }
            map.put("life_coupon_id", couponId);
            String couponType = couponInfo.getCouponType();
            if (couponType == null) {
                couponType = "";
            }
            map.put("life_coupon_type", couponType);
            map.put("life_coupon_amount", Integer.valueOf(C547560LSt.LIZIZ(0, couponInfo.getAmount())));
            map.put("life_coupon_full_amount", Integer.valueOf(C547560LSt.LIZIZ(0, couponInfo.getBarAmount())));
        }
        map.put("component_id", pinTopCouponInfo.getComponentId());
        String actionType = pinTopCouponInfo.getActionType();
        if (actionType != null) {
            str = actionType;
        }
        map.put("life_act_type", str);
        return map;
    }

    public static CharSequence LJII(NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo, Context context) {
        String highLightText = pinTopCouponInfo.getHighLightText();
        String text = pinTopCouponInfo.getText();
        if (highLightText != null && highLightText.length() != 0 && text.length() != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, R.color.TextReverse));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) pinTopCouponInfo.getText(), highLightText, 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0) {
                spannableStringBuilder.setSpan(foregroundColorSpan, 0, iIndexOf$default, 33);
                spannableStringBuilder.setSpan(foregroundColorSpan2, iIndexOf$default, text.length(), 33);
                return spannableStringBuilder;
            }
            return text;
        }
        return pinTopCouponInfo.getText();
    }

    public final void LJIIIIZZ(NearbyTabPinTopConfig.PinTopCouponInfo config, Context context, NearbyPageType pageType) {
        PinTopCouponUIContainer pinTopCouponUIContainer;
        Integer numValueOf;
        Integer numValueOf2;
        PinTopCouponUIContainer pinTopCouponUIContainer2;
        Integer numValueOf3;
        Integer numValueOf4;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.c = config;
        this.d = pageType;
        TopGuideType guideType = config.getGuideType();
        if (guideType != null) {
            int i = C981010bWi.LIZ[guideType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (config.getCouponInfo() == null) {
                        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
                        if (pinTopAbility != null) {
                            pinTopAbility.Mo0(new C1013230cMg(config.getComponentId(), "homepage_groupon", this, this, LJI(config), new C1BYR(config.getActionText(), LJII(config, context), config.getImageUrl(), (View) null, config.getShowTime())));
                        }
                        TopGuideType guideType2 = config.getGuideType();
                        if (guideType2 != null) {
                            numValueOf4 = Integer.valueOf(guideType2.getValue());
                        } else {
                            numValueOf4 = null;
                        }
                        C5663022o.LIZ(C547560LSt.LIZIZ(0, numValueOf4), null, config.getComponentId(), true);
                        return;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26d9, null, false);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof PinTopCouponUIContainer) {
                        pinTopCouponUIContainer2 = (PinTopCouponUIContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    } else {
                        pinTopCouponUIContainer2 = null;
                    }
                    this.b = pinTopCouponUIContainer2;
                    if (pinTopCouponUIContainer2 != null) {
                        pinTopCouponUIContainer2.f = config;
                    }
                    InterfaceC1009050cFw pinTopAbility2 = EzHomePage.getPinTopAbility();
                    if (pinTopAbility2 != null) {
                        pinTopAbility2.Mo0(new C1013230cMg(config.getComponentId(), "homepage_groupon", this, this, LJI(config), new C1BYR(config.getActionText(), LJII(config, context), config.getImageUrl(), this.b, config.getShowTime())));
                    }
                    TopGuideType guideType3 = config.getGuideType();
                    if (guideType3 != null) {
                        numValueOf3 = Integer.valueOf(guideType3.getValue());
                    } else {
                        numValueOf3 = null;
                    }
                    C5663022o.LIZ(C547560LSt.LIZIZ(0, numValueOf3), null, config.getComponentId(), true);
                    return;
                }
                return;
            }
            if (config.getCouponInfo() == null) {
                InterfaceC1009050cFw pinTopAbility3 = EzHomePage.getPinTopAbility();
                if (pinTopAbility3 != null) {
                    pinTopAbility3.Mo0(new C1013230cMg(config.getComponentId(), "homepage_groupon", this, this, LJI(config), new C1BYQ(config.getActionText(), config.getCloseActionText(), LJII(config, context), config.getImageUrl(), null, config.getShowTime())));
                }
                TopGuideType guideType4 = config.getGuideType();
                if (guideType4 != null) {
                    numValueOf2 = Integer.valueOf(guideType4.getValue());
                } else {
                    numValueOf2 = null;
                }
                C5663022o.LIZ(C547560LSt.LIZIZ(0, numValueOf2), null, config.getComponentId(), true);
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26d8, null, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 instanceof PinTopCouponUIContainer) {
                pinTopCouponUIContainer = (PinTopCouponUIContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
            } else {
                pinTopCouponUIContainer = null;
            }
            this.b = pinTopCouponUIContainer;
            if (pinTopCouponUIContainer != null) {
                pinTopCouponUIContainer.f = config;
            }
            InterfaceC1009050cFw pinTopAbility4 = EzHomePage.getPinTopAbility();
            if (pinTopAbility4 != null) {
                pinTopAbility4.Mo0(new C1013230cMg(config.getComponentId(), "homepage_groupon", this, this, LJI(config), new C1BYQ(config.getActionText(), config.getCloseActionText(), LJII(config, context), config.getImageUrl(), this.b, config.getShowTime())));
            }
            TopGuideType guideType5 = config.getGuideType();
            if (guideType5 != null) {
                numValueOf = Integer.valueOf(guideType5.getValue());
            } else {
                numValueOf = null;
            }
            C5663022o.LIZ(C547560LSt.LIZIZ(0, numValueOf), null, config.getComponentId(), true);
        }
    }
}
