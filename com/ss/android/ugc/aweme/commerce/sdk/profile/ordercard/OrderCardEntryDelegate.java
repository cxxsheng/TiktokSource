package com.ss.android.ugc.aweme.commerce.sdk.profile.ordercard;

import X.C01ZA;
import X.C01ZB;
import X.C028B;
import X.C0NFL;
import X.C1027390cjW;
import X.C1281390jLC;
import X.C1333960khz;
import X.C19408410pj;
import X.C19411410qD;
import X.C2200681Axr;
import X.C2200711Axu;
import X.C2200911AyE;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C2260831DUg;
import X.C595320NGl;
import X.C618560O7v;
import X.InterfaceC19408910po;
import X.InterfaceC2200701Axt;
import X.InterfaceC789150Uqk;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.mall.NativePrefetchHelper;
import com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.model.OrderLogisticsData;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class OrderCardEntryDelegate implements InterfaceC19408910po, InterfaceC2200701Axt {
    public final Lazy a = LazyKt__LazyJVMKt.lazy((OrderCardEntryDelegate$defaultOrderUrl$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.profile.ordercard.OrderCardEntryDelegate$defaultOrderUrl$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C01ZA.LIZ.getClass();
            return C01ZA.LIZ();
        }
    });
    public IProfileCardEntryView b;
    public C19408410pj c;
    public boolean d;
    public boolean e;
    public C2200711Axu f;
    public boolean g;
    public boolean h;
    public long i;

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj, CardReportEvent cardReportEvent) {
        return null;
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJ(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJI(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r7 = r8.b
            X.1Axu r6 = r8.f
            if (r7 == 0) goto Lba
            if (r6 == 0) goto Lba
            java.lang.String r0 = r6.LIZIZ()
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L97
            int r0 = r0.length()
            if (r0 == 0) goto L97
            r0 = 0
        L17:
            r5 = 0
            if (r0 != 0) goto L8c
            java.lang.String r0 = r6.LIZIZ()
        L1e:
            if (r0 != 0) goto L22
        L20:
            java.lang.String r0 = ""
        L22:
            r7.LJIIIZ(r0)
            boolean r0 = X.C2200821Ay5.LIZ(r6)
            if (r0 != 0) goto L2f
            boolean r0 = X.C3102012b.LIZ
            if (r0 == 0) goto L5e
        L2f:
            X.10pj r0 = r8.c
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.profile.model.CardEntryDiamondStruct r0 = r0.diamondStruct
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getIconDynamic()
            if (r0 == 0) goto L70
            r5 = r0
        L42:
            X.10pj r0 = r8.c
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.profile.model.CardEntryDiamondStruct r0 = r0.diamondStruct
            if (r0 == 0) goto L6e
            int r2 = r0.getIcnoType()
        L52:
            java.lang.String r1 = r6.LIZIZ()
            X.1Ay9 r0 = new X.1Ay9
            r0.<init>()
            r7.LJIIJ(r5, r1, r2, r0)
        L5e:
            boolean r0 = r6.LIZJ()
            if (r0 != 0) goto L9a
            com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r0 = r8.b
            if (r0 == 0) goto L6b
            r0.LJIILLIIL(r3)
        L6b:
            r8.g = r3
            return
        L6e:
            r2 = -1
            goto L52
        L70:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto L81
            X.10pj r0 = r8.c
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.iconDark
            goto L42
        L81:
            X.10pj r0 = r8.c
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.iconLight
            goto L42
        L8c:
            X.10pj r0 = r8.c
            if (r0 == 0) goto L20
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.subtitle
            goto L1e
        L97:
            r0 = 1
            goto L17
        L9a:
            X.1Axr r0 = X.C2200681Axr.LIZ
            X.1Axp r0 = X.C2200661Axp.LIZ
            r0.getClass()
            boolean r0 = X.C2200661Axp.LIZJ()
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r0 = r8.b
            if (r0 == 0) goto Lae
            r0.LJIILLIIL(r3)
        Lae:
            r8.g = r3
            return
        Lb1:
            com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r0 = r8.b
            if (r0 == 0) goto Lb8
            r0.LJIILLIIL(r4)
        Lb8:
            r8.g = r4
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.profile.ordercard.OrderCardEntryDelegate.LJIIIIZZ():void");
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView) {
        this.b = null;
        this.c = null;
        this.g = false;
        C2200681Axr c2200681Axr = C2200681Axr.LIZ;
        C2200681Axr.LJ(this);
    }

    @Override // X.InterfaceC2200701Axt
    public final void LJIILL(C2200711Axu message) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        boolean z = true;
        if (message.LIZJ() && ((strLIZIZ = message.LIZIZ()) == null || strLIZIZ.length() == 0)) {
            return;
        }
        this.f = message;
        LJIIIIZZ();
        if (!this.d || !this.e || !this.g || this.f == null) {
            z = false;
        }
        this.h = z;
    }

    public final void LIZJ(C19408410pj c19408410pj) {
        String strLIZ;
        String str;
        String strLIZ2;
        C618560O7v.LIZ();
        if (c19408410pj != null) {
            C0NFL.LIZ.getClass();
            C0NFL.LIZIZ();
            C595320NGl.LIZIZ();
            C2200711Axu c2200711Axu = this.f;
            String str2 = "";
            String str3 = null;
            if (c2200711Axu != null) {
                OrderLogisticsData orderLogisticsData = c2200711Axu.LIZIZ;
                if (orderLogisticsData == null || (strLIZ = orderLogisticsData.LIZ()) == null) {
                    strLIZ = "";
                }
            } else {
                strLIZ = null;
            }
            if (strLIZ != null && strLIZ.length() != 0) {
                C2200711Axu c2200711Axu2 = this.f;
                if (c2200711Axu2 != null) {
                    OrderLogisticsData orderLogisticsData2 = c2200711Axu2.LIZIZ;
                    if (orderLogisticsData2 != null && (strLIZ2 = orderLogisticsData2.LIZ()) != null) {
                        str2 = strLIZ2;
                    }
                    str3 = str2;
                }
            } else {
                str3 = (String) this.a.getValue();
            }
            Uri uri = Uri.parse(str3);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri.Builder builderBuildUpon = C028B.LIZ(uri, "url", C0NFL.LIZ(), false).buildUpon();
            builderBuildUpon.appendQueryParameter("real_open_time", String.valueOf(System.currentTimeMillis()));
            Intrinsics.checkNotNull(str3);
            String strLIZIZ = NativePrefetchHelper.LIZIZ(str3);
            if (C1027390cjW.LIZ(strLIZIZ)) {
                builderBuildUpon.appendQueryParameter("ec_request_id", strLIZIZ);
            }
            ECPrefetchSetting.LIZ.getClass();
            builderBuildUpon.appendQueryParameter("ec_mall_preload_loadmore_image", String.valueOf(ECPrefetchSetting.LIZ().LIZJ()));
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            builderBuildUpon.appendQueryParameter("need_personal_recommend", str);
            C1333960khz.LJ(builderBuildUpon.build().toString(), new HashMap(), AppContextManager.INSTANCE.getApplicationContext());
        }
    }

    @Override // X.InterfaceC19408910po
    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        this.b = iProfileCardEntryView;
        this.c = c19408410pj;
        LJIIIIZZ();
    }

    @Override // X.InterfaceC19408910po
    public final void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z) {
        C2200711Axu c2200711Axu;
        String strLIZIZ;
        this.e = z;
        if (z && this.g && (c2200711Axu = this.f) != null) {
            this.h = true;
            C19408410pj c19408410pj2 = this.c;
            if (c19408410pj2 != null) {
                CardEntry cardEntry = c19408410pj2.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(cardEntry, "getCardEntry(...)");
                String strLIZIZ2 = c2200711Axu.LIZIZ();
                if (strLIZIZ2 != null && strLIZIZ2.length() != 0) {
                    strLIZIZ = c2200711Axu.LIZIZ();
                } else {
                    strLIZIZ = cardEntry.subtitle;
                }
                C2200911AyE c2200911AyE = new C2200911AyE();
                c2200911AyE.LJ = "personal_homepage";
                c2200911AyE.LJFF = strLIZIZ;
                c2200911AyE.LJI = cardEntry.title;
                c2200911AyE.LJII = "card";
                c2200911AyE.LJIIIIZZ = this.g;
                c2200911AyE.LJIIIZ = Integer.valueOf(c19408410pj2.LIZ);
                c2200911AyE.LJI();
            }
        }
    }

    @Override // X.InterfaceC19408910po
    public final boolean LJFF(final C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        CardEntry cardEntry;
        String str;
        if (System.currentTimeMillis() - this.i < 1000) {
            return true;
        }
        this.i = System.currentTimeMillis();
        String str2 = "";
        final C1281390jLC c1281390jLC = new C1281390jLC("personal_homepage", "", null);
        final String[] strArr = {"com.bytedance.android.shopping.lite", "m.l.live.plugin", "m.l.lynx.svs.impl", "m.l.plugin.veffect_engine"};
        final IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iPluginServiceCreateIPluginServicebyMonsterPlugin, "getService(...)");
        if (!C01ZB.LIZ) {
            C2260831DUg.LIZ.getClass();
            C2260831DUg.LIZ();
        } else {
            if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.bytedance.android.shopping.lite") || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.plugin.veffect_engine") || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.live.plugin") || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.lynx.svs.impl")) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC789150Uqk interfaceC789150Uqk = new InterfaceC789150Uqk() { // from class: X.1Ay7
                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onFailed(String str3, boolean z, int i) {
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onFailedInMainThread(String str3, boolean z, int i) {
                        C789140Uqj.LIZ(this, str3, z, i);
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onSuccessInMainThread(String str3, boolean z) {
                        C789140Uqj.LIZIZ(this, str3, z);
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final void onFailed(String str3, boolean z) {
                        C1027220cjF.LIZIZ().reportPluginInstallTime("profile_mall", System.currentTimeMillis() - jCurrentTimeMillis, false);
                        iPluginServiceCreateIPluginServicebyMonsterPlugin.reportPluginsEnter(strArr, c1281390jLC, false);
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final void onSuccess(String str3, boolean z) {
                        C1027220cjF.LIZIZ().reportPluginInstallTime("profile_mall", System.currentTimeMillis() - jCurrentTimeMillis, true);
                        this.LIZJ(c19408410pj);
                        iPluginServiceCreateIPluginServicebyMonsterPlugin.reportPluginsEnter(strArr, c1281390jLC, true);
                    }
                };
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite", "m.l.plugin.veffect_engine", "m.l.live.plugin", "m.l.lynx.svs.impl"}, c1281390jLC);
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin2 = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                Intrinsics.checkNotNullExpressionValue(iPluginServiceCreateIPluginServicebyMonsterPlugin2, "getService(...)");
                C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
                c2219431Bn0.LIZIZ = "com.bytedance.android.shopping.lite";
                c2219431Bn0.LIZ = AppContextManager.INSTANCE.getApplicationContext();
                c2219431Bn0.LIZJ = false;
                c2219431Bn0.LIZIZ("m.l.lynx.svs.impl");
                c2219431Bn0.LIZIZ("m.l.plugin.veffect_engine");
                c2219431Bn0.LIZIZ("m.l.live.plugin");
                c2219431Bn0.LJ = c1281390jLC;
                c2219431Bn0.LJIIIIZZ = interfaceC789150Uqk;
                iPluginServiceCreateIPluginServicebyMonsterPlugin2.install(new C2219421Bmz(c2219431Bn0));
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null && (str = cardEntry.title) != null) {
                str2 = str;
            }
            eventMapBuilderNewBuilder.appendParam("module_name", str2);
            eventMapBuilderNewBuilder.appendParam("enter_method", "homepage_function");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_order_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.profile.ordercard.OrderCardEntryDelegate", "com.ss.android.ugc.aweme.commerce.sdk.profile.ordercard.OrderCardEntryDelegate", "onCardClick", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Landroidx/fragment/app/FragmentActivity;Lcom/bytedance/ies/ugc/aweme/plugin/entrance/Snapshot;)V", "0");
            return true;
        }
        LIZJ(c19408410pj);
        iPluginServiceCreateIPluginServicebyMonsterPlugin.reportPluginsEnter(strArr, c1281390jLC, true);
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
        if (c19408410pj != null) {
            str2 = str;
        }
        eventMapBuilderNewBuilder2.appendParam("module_name", str2);
        eventMapBuilderNewBuilder2.appendParam("enter_method", "homepage_function");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_order_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.commerce.sdk.profile.ordercard.OrderCardEntryDelegate", "com.ss.android.ugc.aweme.commerce.sdk.profile.ordercard.OrderCardEntryDelegate", "onCardClick", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Landroidx/fragment/app/FragmentActivity;Lcom/bytedance/ies/ugc/aweme/plugin/entrance/Snapshot;)V", "0");
        return true;
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2, int i) {
        this.d = z2;
        if (z2) {
            C2200681Axr c2200681Axr = C2200681Axr.LIZ;
            C2200681Axr.LIZJ.LIZIZ();
        } else {
            if (!this.h) {
                return;
            }
            C2200681Axr c2200681Axr2 = C2200681Axr.LIZ;
            C2200681Axr.LIZLLL(1);
        }
    }
}
