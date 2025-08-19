package com.ss.android.ugc.aweme.commerce.sdk.profile.mallcard;

import X.C01ZA;
import X.C028B;
import X.C0NFL;
import X.C1027390cjW;
import X.C1333960khz;
import X.C19408410pj;
import X.C19411410qD;
import X.C2200681Axr;
import X.C2200711Axu;
import X.C2200901AyD;
import X.C2329411G0a;
import X.C595320NGl;
import X.C618560O7v;
import X.InterfaceC19408910po;
import X.InterfaceC2200701Axt;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.mall.NativePrefetchHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MallCardEntryDelegate implements InterfaceC19408910po, InterfaceC2200701Axt {
    public final boolean a;
    public IProfileCardEntryView b;
    public C19408410pj c;
    public boolean d;
    public boolean e;
    public C2329411G0a f;
    public boolean g;
    public C2200711Axu h;
    public boolean i;
    public boolean j;
    public final Lazy k = LazyKt__LazyJVMKt.lazy((MallCardEntryDelegate$defaultOrderUrl$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.profile.mallcard.MallCardEntryDelegate$defaultOrderUrl$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C01ZA.LIZ.getClass();
            return C01ZA.LIZ();
        }
    });
    public long l;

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
    /* JADX WARN: Removed duplicated region for block: B:40:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r7 = r8.b
            X.1Axu r5 = r8.h
            if (r7 == 0) goto La7
            if (r5 == 0) goto La7
            java.lang.String r0 = r5.LIZIZ()
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L91
            int r0 = r0.length()
            if (r0 == 0) goto L91
            r0 = 0
        L17:
            r6 = 0
            if (r0 != 0) goto L86
            java.lang.String r0 = r5.LIZIZ()
        L1e:
            if (r0 != 0) goto L22
        L20:
            java.lang.String r0 = ""
        L22:
            r7.LJIIIZ(r0)
            boolean r0 = X.C2200821Ay5.LIZ(r5)
            if (r0 != 0) goto L2f
            boolean r0 = X.C3102012b.LIZ
            if (r0 == 0) goto L5e
        L2f:
            X.10pj r0 = r8.c
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.profile.model.CardEntryDiamondStruct r0 = r0.diamondStruct
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getIconDynamic()
            if (r0 == 0) goto L6a
            r6 = r0
        L42:
            X.10pj r0 = r8.c
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.profile.model.CardEntryDiamondStruct r0 = r0.diamondStruct
            if (r0 == 0) goto L68
            int r2 = r0.getIcnoType()
        L52:
            java.lang.String r1 = r5.LIZIZ()
            X.1Ay8 r0 = new X.1Ay8
            r0.<init>()
            r7.LJIIJ(r6, r1, r2, r0)
        L5e:
            boolean r0 = r5.LIZJ()
            if (r0 != 0) goto L93
            r8.LJIIIIZZ(r5, r4)
            return
        L68:
            r2 = -1
            goto L52
        L6a:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto L7b
            X.10pj r0 = r8.c
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.base.model.UrlModel r6 = r0.iconDark
            goto L42
        L7b:
            X.10pj r0 = r8.c
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.base.model.UrlModel r6 = r0.iconLight
            goto L42
        L86:
            X.10pj r0 = r8.c
            if (r0 == 0) goto L20
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r0.LIZLLL
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.subtitle
            goto L1e
        L91:
            r0 = 1
            goto L17
        L93:
            X.1Axr r0 = X.C2200681Axr.LIZ
            X.1Axp r0 = X.C2200661Axp.LIZ
            r0.getClass()
            boolean r0 = X.C2200661Axp.LIZJ()
            if (r0 == 0) goto La4
            r8.LJIIIIZZ(r5, r4)
            return
        La4:
            r8.LJIIIIZZ(r5, r3)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.profile.mallcard.MallCardEntryDelegate.LIZJ():void");
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView) {
        this.b = null;
        this.c = null;
        this.g = false;
        C2200681Axr c2200681Axr = C2200681Axr.LIZ;
        C2200681Axr.LJ(this);
    }

    public MallCardEntryDelegate(boolean z) {
        this.a = z;
        if (z) {
            C2200681Axr c2200681Axr = C2200681Axr.LIZ;
            C2200681Axr.LIZJ(this);
        }
    }

    @Override // X.InterfaceC2200701Axt
    public final void LJIILL(C2200711Axu message) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.j) {
            return;
        }
        boolean z = true;
        if (message.LIZJ() && ((strLIZIZ = message.LIZIZ()) == null || strLIZIZ.length() == 0)) {
            return;
        }
        this.h = message;
        LIZJ();
        if (!this.d || !this.e || !this.g || this.h == null) {
            z = false;
        }
        this.i = z;
    }

    public final void LJIIIIZZ(C2200711Axu c2200711Axu, boolean z) {
        IProfileCardEntryView iProfileCardEntryView = this.b;
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LJIILLIIL(z);
        }
        this.g = z;
        if (z) {
            Intrinsics.checkNotNull(c2200711Axu);
            c2200711Axu.LIZJ();
        }
    }

    @Override // X.InterfaceC19408910po
    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        boolean zIsInstalledCardEntry;
        String str;
        this.c = c19408410pj;
        User user = c19408410pj.LIZJ;
        if (user == null) {
            zIsInstalledCardEntry = false;
        } else {
            zIsInstalledCardEntry = ProfileServiceImpl.LIZ().isInstalledCardEntry(45, user);
        }
        this.j = zIsInstalledCardEntry;
        CardEntry cardEntry = c19408410pj.LIZLLL;
        if (cardEntry != null && (str = cardEntry.cardData) != null) {
            this.f = (C2329411G0a) GsonProtectorUtils.fromJson(new Gson(), str, C2329411G0a.class);
        }
        if (this.h != null && !this.j) {
            LIZJ();
        }
    }

    @Override // X.InterfaceC19408910po
    public final boolean LJFF(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        String str;
        String str2;
        String strLIZIZ;
        if (System.currentTimeMillis() - this.l < 1000) {
            return true;
        }
        this.l = System.currentTimeMillis();
        C618560O7v.LIZ();
        if (c19408410pj != null) {
            C0NFL.LIZ.getClass();
            C0NFL.LIZIZ();
            C595320NGl.LIZIZ();
            CardEntry cardEntry = c19408410pj.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(cardEntry, "getCardEntry(...)");
            String str3 = cardEntry.gotoUrl;
            if (str3 != null && str3.length() != 0) {
                str = cardEntry.gotoUrl;
            } else {
                str = (String) this.k.getValue();
            }
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri.Builder builderBuildUpon = C028B.LIZ(uri, "url", C0NFL.LIZ(), false).buildUpon();
            builderBuildUpon.appendQueryParameter("real_open_time", String.valueOf(System.currentTimeMillis()));
            Intrinsics.checkNotNull(str);
            String strLIZIZ2 = NativePrefetchHelper.LIZIZ(str);
            if (C1027390cjW.LIZ(strLIZIZ2)) {
                builderBuildUpon.appendQueryParameter("ec_request_id", strLIZIZ2);
            }
            ECPrefetchSetting.LIZ.getClass();
            builderBuildUpon.appendQueryParameter("ec_mall_preload_loadmore_image", String.valueOf(ECPrefetchSetting.LIZ().LIZJ()));
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            builderBuildUpon.appendQueryParameter("need_personal_recommend", str2);
            MixedMallPreloadUtil.LIZ.getClass();
            String strLJIIJJI = MixedMallPreloadUtil.LJIIJJI();
            if (strLJIIJJI != null) {
                builderBuildUpon.appendQueryParameter("scene_id", strLJIIJJI);
            }
            C1333960khz.LJ(builderBuildUpon.build().toString(), new HashMap(), AppContextManager.INSTANCE.getApplicationContext());
            C19408410pj c19408410pj2 = this.c;
            if (c19408410pj2 != null) {
                C2200711Axu c2200711Axu = this.h;
                CardEntry cardEntry2 = c19408410pj2.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(cardEntry2, "getCardEntry(...)");
                String strLIZIZ3 = null;
                if (c2200711Axu != null && (strLIZIZ = c2200711Axu.LIZIZ()) != null && strLIZIZ.length() != 0) {
                    if (c2200711Axu != null) {
                        strLIZIZ3 = c2200711Axu.LIZIZ();
                    }
                } else {
                    strLIZIZ3 = cardEntry2.subtitle;
                }
                C2200901AyD c2200901AyD = new C2200901AyD();
                c2200901AyD.LJ = "personal_homepage";
                c2200901AyD.LJFF = strLIZIZ3;
                c2200901AyD.LJI = cardEntry2.title;
                c2200901AyD.LJII = "card";
                c2200901AyD.LJIIIIZZ = this.g;
                c2200901AyD.LJIIIZ = Integer.valueOf(c19408410pj2.LIZ);
                c2200901AyD.LJI();
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0146  */
    @Override // X.InterfaceC19408910po
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C19408410pj r11, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.profile.mallcard.MallCardEntryDelegate.LJII(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, boolean):void");
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2, int i) {
        this.d = z2;
        if (!this.a) {
            return;
        }
        if (z2) {
            if (!this.j) {
                C2200681Axr c2200681Axr = C2200681Axr.LIZ;
                C2200681Axr.LIZJ.LIZ();
                return;
            }
            return;
        }
        if (!this.i || this.j) {
            return;
        }
        C2200681Axr c2200681Axr2 = C2200681Axr.LIZ;
        C2200681Axr.LIZLLL(1);
    }
}
