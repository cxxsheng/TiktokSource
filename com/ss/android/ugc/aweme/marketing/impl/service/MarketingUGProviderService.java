package com.ss.android.ugc.aweme.marketing.impl.service;

import X.AbstractC1110790eu2;
import X.C1111040euR;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition;
import com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuideType;
import com.ss.android.ugc.aweme.homepage.tab.HomeTabServiceImpl;
import com.ss.android.ugc.aweme.marketing.api.IMarketingUGProviderService;
import com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class MarketingUGProviderService implements IMarketingUGProviderService {
    public static volatile MarketingUGProviderService LIZ;

    public static MarketingUGProviderService LIZJ() {
        if (LIZ == null) {
            synchronized (MarketingUGProviderService.class) {
                if (LIZ == null) {
                    LIZ = new MarketingUGProviderService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IMarketingUGProviderService
    public final void LIZIZ() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0euR] */
    @Override // com.ss.android.ugc.aweme.marketing.api.IMarketingUGProviderService
    public final C1111040euR LIZ() {
        return new AbstractC1110790eu2() { // from class: X.0euR
            {
                DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("ecom_desktop_icon", "ecom_shop_home_page_new", C1111150euc.h);
                LIZLLL(new C1110390etO("ecom_long_picture"));
            }

            @Override // X.AbstractC1110330etI
            public final InterfaceC1110450etU LIZ() {
                final HashMap map = new HashMap();
                map.put("ecom_shop_home_page_new", new InterfaceC1111080euV() { // from class: X.0euS
                    @Override // X.InterfaceC1111080euV
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        String strCurrentShowTab;
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        String strCurrentShowTab2 = null;
                        if (topTabAbility != null) {
                            strCurrentShowTab = topTabAbility.currentShowTab();
                        } else {
                            strCurrentShowTab = null;
                        }
                        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_mall")) {
                            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility != null) {
                                strCurrentShowTab2 = bottomTabAbility.currentShowTab();
                            }
                            if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_mall")) {
                                return false;
                            }
                            return true;
                        }
                        return true;
                    }
                });
                map.put("ecom_live_room", new InterfaceC1111080euV() { // from class: X.0euN
                    @Override // X.InterfaceC1111080euV
                    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        Activity topActivity = ActivityStack.getTopActivity();
                        if (topActivity == null) {
                            return false;
                        }
                        String localClassName = topActivity.getLocalClassName();
                        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LivePlayActivity", false, 2, (Object) null)) {
                            String localClassName2 = topActivity.getLocalClassName();
                            Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
                            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "live.LivePlayActivityV2", false, 2, (Object) null)) {
                                String localClassName3 = topActivity.getLocalClassName();
                                Intrinsics.checkNotNullExpressionValue(localClassName3, "getLocalClassName(...)");
                                if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName3, (CharSequence) "live.multitask.LivePlayShadowActivity", false, 2, (Object) null)) {
                                    String localClassName4 = topActivity.getLocalClassName();
                                    Intrinsics.checkNotNullExpressionValue(localClassName4, "getLocalClassName(...)");
                                    if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName4, (CharSequence) "live.LiveBroadcastActivity", false, 2, (Object) null)) {
                                        String localClassName5 = topActivity.getLocalClassName();
                                        Intrinsics.checkNotNullExpressionValue(localClassName5, "getLocalClassName(...)");
                                        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName5, (CharSequence) "live.TransparentLiveBroadcastActivity", false, 2, (Object) null)) {
                                            String localClassName6 = topActivity.getLocalClassName();
                                            Intrinsics.checkNotNullExpressionValue(localClassName6, "getLocalClassName(...)");
                                            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName6, (CharSequence) "live.LiveSubBroadcastActivity", false, 2, (Object) null)) {
                                                String localClassName7 = topActivity.getLocalClassName();
                                                Intrinsics.checkNotNullExpressionValue(localClassName7, "getLocalClassName(...)");
                                                if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName7, (CharSequence) "detail.ui.LiveDetailActivity", false, 2, (Object) null)) {
                                                    String localClassName8 = topActivity.getLocalClassName();
                                                    Intrinsics.checkNotNullExpressionValue(localClassName8, "getLocalClassName(...)");
                                                    if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName8, (CharSequence) "live.LiveShortVideoActivity", false, 2, (Object) null)) {
                                                        String localClassName9 = topActivity.getLocalClassName();
                                                        Intrinsics.checkNotNullExpressionValue(localClassName9, "getLocalClassName(...)");
                                                        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName9, (CharSequence) "live.LiveBgBroadcastActivity", false, 2, (Object) null) || C928740aAP.LIZIZ(-1L)) {
                                                            return false;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                });
                return new InterfaceC1110450etU(map) { // from class: X.0euX
                    public final Map<String, InterfaceC1111080euV> LIZ;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(map, "interceptorMap");
                        this.LIZ = map;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LJ(DesktopRequestData desktopRequestData) {
                        List<C405500FoP> listLIZ;
                        C405500FoP c405500FoP;
                        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
                        if (CouponUtils.LIZJ()) {
                            C364601Mz c364601MzLIZ = CouponUtils.LIZ(desktopRequestData);
                            if (c364601MzLIZ != null && (listLIZ = c364601MzLIZ.LIZ()) != null && !listLIZ.isEmpty() && (c405500FoP = c364601MzLIZ.LIZ().get(0)) != null && c405500FoP.LIZ() != null && c405500FoP.LIZIZ() != null) {
                                C1111110euY c1111110euYLIZ = c405500FoP.LIZ();
                                JSONObject jSONObject = desktopRequestData.LJI;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                try {
                                    jSONObject.put("channel", "ecom_coupon");
                                    jSONObject.put("coupon_value", c1111110euYLIZ.LJ());
                                    jSONObject.put("coupon_unit", c1111110euYLIZ.LIZLLL());
                                    jSONObject.put("coupon_desc", c1111110euYLIZ.LIZ());
                                    jSONObject.put("prize_activity_id", c405500FoP.LIZIZ().longValue());
                                    jSONObject.put("coupon_id", c1111110euYLIZ.LIZIZ());
                                    Result.m1866constructorimpl(jSONObject.put("coupon_meta_id", c1111110euYLIZ.LIZJ()));
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.int2.sho78", "pre1chser1re", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                                desktopRequestData.LJI = jSONObject;
                                return;
                            }
                            return;
                        }
                        if (CouponUtils.LIZJ.size() > 0) {
                            DesktopAppManager.INSTANCE.getClass();
                            LoadResourceAbility.LIZIZ(desktopRequestData, "ug_desktop_guide");
                        }
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        return false;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                        C1110660etp.LIZJ(context, c1110350etK);
                        return null;
                    }

                    @Override // X.InterfaceC1110450etU
                    public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                        C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                        return false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
                    @Override // X.InterfaceC1110450etU
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LIZ(X.C1110350etK r6, X.C1110520etb r7, X.C1110340etJ r8) {
                        /*
                            r5 = this;
                            java.lang.String r0 = "sceneInfo"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                            java.lang.String r0 = "desktopGuideConfig"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            java.lang.String r0 = "desktopInstallConfig"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r0 = r6.LIZLLL
                            java.lang.String r4 = r0.getEnterFrom()
                            com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r0 = r6.LIZLLL
                            org.json.JSONObject r0 = r0.LJI
                            java.lang.String r2 = "callback_id"
                            r3 = 0
                            if (r0 == 0) goto L5d
                            boolean r1 = r0.has(r2)
                        L22:
                            com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r0 = r6.LIZLLL
                            org.json.JSONObject r0 = r0.LJI
                            if (r0 == 0) goto L5b
                            java.lang.String r2 = r0.optString(r2)
                        L2c:
                            if (r1 == 0) goto L3d
                            if (r2 == 0) goto L3d
                            X.0euc r0 = X.C1111150euc.h
                            r0.getClass()
                            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0evS> r0 = r0.b
                            java.lang.Object r0 = r0.get(r2)
                            if (r0 == 0) goto L5a
                        L3d:
                            java.util.Map<java.lang.String, X.0euV> r0 = r5.LIZ
                            java.lang.Object r0 = r0.get(r4)
                            X.0euV r0 = (X.InterfaceC1111080euV) r0
                            if (r0 != 0) goto L49
                            X.0evU r0 = new X.InterfaceC1111080euV() { // from class: X.0evU
                                static {
                                    /*
                                        X.0evU r0 = new X.0evU
                                        r0.<init>()
                                        
                                        // error: 0x0005: SPUT (r0 I:X.0evU) X.0evU.LIZ X.0evU
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1111690evU.<clinit>():void");
                                }

                                {
                                    /*
                                        r0 = this;
                                        r0.<init>()
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1111690evU.<init>():void");
                                }

                                @Override // X.InterfaceC1111080euV
                                public final boolean LIZ(X.C1110350etK r4, X.C1110520etb r5, X.C1110340etJ r6) {
                                    /*
                                        r3 = this;
                                        java.lang.String r0 = "sceneInfo"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                                        java.lang.String r0 = "desktopGuideConfig"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                                        java.lang.String r0 = "desktopInstallConfig"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                        java.lang.Class<com.ss.aweme.paas.IAwemePaasTarget> r1 = com.ss.aweme.paas.IAwemePaasTarget.class
                                        r0 = 0
                                        java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r1, r0)
                                        if (r0 == 0) goto L4d
                                        com.ss.aweme.paas.IAwemePaasTarget r0 = (com.ss.aweme.paas.IAwemePaasTarget) r0
                                    L1a:
                                        r0.LIZ()
                                        com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r0 = r4.LIZLLL
                                        org.json.JSONObject r0 = r0.LJI
                                        java.lang.String r1 = "request_btm"
                                        if (r0 == 0) goto L52
                                        boolean r0 = r0.has(r1)
                                        if (r0 == 0) goto L52
                                        com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r0 = r4.LIZLLL
                                        org.json.JSONObject r0 = r0.LJI
                                        r2 = 0
                                        if (r0 == 0) goto L4b
                                        java.lang.String r1 = r0.optString(r1)
                                    L36:
                                        com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
                                        com.bytedance.android.btm.api.model.BtmPageInfo r0 = r0.getBtmPageInfo(r2)
                                        if (r0 == 0) goto L44
                                        java.lang.String r0 = r0.getPageBtm()
                                        if (r0 != 0) goto L46
                                    L44:
                                        java.lang.String r0 = "no"
                                    L46:
                                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                        return r0
                                    L4b:
                                        r1 = r2
                                        goto L36
                                    L4d:
                                        com.ss.aweme.paas.APDouyinTarget r0 = com.ss.aweme.paas.APDouyinTarget.LIZIZ()
                                        goto L1a
                                    L52:
                                        r0 = 1
                                        return r0
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1111690evU.LIZ(X.0etK, X.0etb, X.0etJ):boolean");
                                }
                            }
                        L49:
                            boolean r3 = r0.LIZ(r6, r7, r8)
                            if (r3 != 0) goto L5a
                            if (r1 == 0) goto L5a
                            if (r2 == 0) goto L5a
                            X.0euc r1 = X.C1111150euc.h
                            java.lang.String r0 = "intercept"
                            r1.LIZJ(r2, r0)
                        L5a:
                            return r3
                        L5b:
                            r2 = 0
                            goto L2c
                        L5d:
                            r1 = 0
                            goto L22
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1111100euX.LIZ(X.0etK, X.0etb, X.0etJ):boolean");
                    }

                    @Override // X.InterfaceC1110450etU
                    public final void LIZIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                        if (ABManager.getInstance().getIntValue(true, "ec_widget_guide_swap_exp", 31744, 0) == 1 && ArraysKt___ArraysKt.contains(new String[]{"ecom_shop_home_page_new", "ecom_shop_home_page", "pay_finished_page"}, sceneInfo.LIZLLL.getEnterFrom())) {
                            ShoppingAppWidgetKeva.LIZ.getClass();
                            String string = ShoppingAppWidgetKeva.LIZJ().getString("last_show_guide_widget_name", "");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            AppWidgetKey appWidgetKey = AppWidgetKey.SHOPPING_APP_WIDGET;
                            if (Intrinsics.areEqual(string, appWidgetKey.getValue())) {
                                AppWidgetKey appWidgetKey2 = AppWidgetKey.DESKTOP_ICON_SHOPPING;
                                desktopInstallConfig.LJFF(appWidgetKey2.getValue());
                                String name = appWidgetKey2.getValue();
                                Intrinsics.checkNotNullParameter(name, "name");
                                ShoppingAppWidgetKeva.LIZJ().storeString("last_show_guide_widget_name", name);
                                return;
                            }
                            AppWidgetKey appWidgetKey3 = AppWidgetKey.DESKTOP_ICON_SHOPPING;
                            if (Intrinsics.areEqual(string, appWidgetKey3.getValue())) {
                                desktopInstallConfig.LJFF(appWidgetKey.getValue());
                                String name2 = appWidgetKey.getValue();
                                Intrinsics.checkNotNullParameter(name2, "name");
                                ShoppingAppWidgetKeva.LIZJ().storeString("last_show_guide_widget_name", name2);
                                return;
                            }
                            String name3 = appWidgetKey3.getValue();
                            Intrinsics.checkNotNullParameter(name3, "name");
                            ShoppingAppWidgetKeva.LIZJ().storeString("last_show_guide_widget_name", name3);
                            desktopInstallConfig.LJFF(name3);
                        }
                    }
                };
            }

            @Override // X.AbstractC1110790eu2
            public final C1110980euL LJ(DesktopRequestData sceneDesktopRequestData, ChannelGuidePosition channelGuidePosition) {
                ChannelGuidePosition channelGuidePosition2;
                Intrinsics.checkNotNullParameter(sceneDesktopRequestData, "sceneDesktopRequestData");
                if (Intrinsics.areEqual(sceneDesktopRequestData.getEnterFrom(), "ecom_shop_home_page_new")) {
                    String strLJIJJLI = HomeTabServiceImpl.LIZ().LJIJJLI("homepage_mall");
                    int iHashCode = strLJIJJLI.hashCode();
                    if (iHashCode != -1385390180) {
                        channelGuidePosition2 = iHashCode != 910467728 ? ChannelGuidePosition.TOP_BAR : ChannelGuidePosition.TOP_BAR;
                    } else if (!strLJIJJLI.equals("homepage_bottom")) {
                        channelGuidePosition2 = ChannelGuidePosition.OTHERS;
                    } else {
                        channelGuidePosition2 = ChannelGuidePosition.BOTTOM_BAR;
                    }
                    ChannelGuideType channelGuideType = ChannelGuideType.DESKTOP_GUIDE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(sceneDesktopRequestData.LIZ);
                    sb.append('_');
                    sb.append(sceneDesktopRequestData.getEnterFrom());
                    sb.append('_');
                    sb.append(sceneDesktopRequestData.LIZJ);
                    return new C1110980euL(channelGuideType, StringBuilderCache.release(sb), channelGuidePosition2, "homepage_mall");
                }
                return super.LJ(sceneDesktopRequestData, null);
            }
        };
    }
}
