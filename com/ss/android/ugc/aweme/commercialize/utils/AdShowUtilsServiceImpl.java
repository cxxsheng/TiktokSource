package com.ss.android.ugc.aweme.commercialize.utils;

import X.C10787043q;
import X.C1565130qiq;
import X.C19818112Zc;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* loaded from: classes26.dex */
public class AdShowUtilsServiceImpl implements IAdShowUtilsService {
    public static volatile AdShowUtilsServiceImpl LIZ;

    public static AdShowUtilsServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (AdShowUtilsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdShowUtilsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdShowUtilsService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdShowUtilsService.class, false);
        if (serviceFromMap != null) {
            return (IAdShowUtilsService) serviceFromMap;
        }
        return LJII();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L3b
            boolean r0 = r7.isAd()
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r4 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r4 == 0) goto L3b
            boolean r0 = r4.isDisableUserprofileAdLabel()
            if (r0 != 0) goto L3b
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r0 = com.ss.android.ugc.aweme.feed.model.landpage.AwemeRawAdUserExtensions.LIZIZ(r4)
            if (r0 != 0) goto L3b
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            java.lang.String r3 = r0.getType()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L3b
            java.lang.String r2 = r4.getOpenUrl()
            java.lang.String r1 = r4.getWebUrl()
            r3.getClass()
            int r0 = r3.hashCode()
            switch(r0) {
                case -1354573786: goto L9e;
                case 96801: goto Lb4;
                case 117588: goto L95;
                case 3083120: goto L78;
                case 3148996: goto L5f;
                case 957829685: goto L4e;
                case 1893962841: goto L3c;
                default: goto L3b;
            }
        L3b:
            return r5
        L3c:
            java.lang.String r0 = "redpacket"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3b
            java.lang.String r0 = r4.getRedUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            goto Lce
        L4e:
            java.lang.String r0 = "counsel"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3b
            java.lang.String r0 = r4.getConsultUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            goto Lce
        L5f:
            java.lang.String r0 = "form"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3b
            java.lang.String r0 = r4.getFormUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Ld2
            com.ss.android.ugc.aweme.feed.model.CardStruct r0 = X.C1564560qhv.LJFF(r7)
            if (r0 == 0) goto L3b
            goto Ld2
        L78:
            java.lang.String r0 = "dial"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3b
            java.lang.String r0 = r4.getPhoneNumber()
            java.lang.String r1 = r4.getPhoneKey()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Ld2
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L3b
            goto Ld2
        L95:
            java.lang.String r0 = "web"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto La7
            return r5
        L9e:
            java.lang.String r0 = "coupon"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto La7
            return r5
        La7:
            boolean r0 = X.AbstractC1566370qkq.LJJII(r2)
            if (r0 != 0) goto Ld2
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L3b
            goto Ld2
        Lb4:
            java.lang.String r0 = "app"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3b
            java.lang.String r0 = r4.getOpenUrl()
            java.lang.String r1 = r4.getDownloadUrl()
            boolean r0 = X.AbstractC1566370qkq.LJJII(r0)
            if (r0 != 0) goto Ld2
            boolean r0 = android.text.TextUtils.isEmpty(r1)
        Lce:
            r0 = r0 ^ 1
            if (r0 == 0) goto L3b
        Ld2:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl.LJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService
    public final boolean LIZ(AwemeRawAd awemeRawAd, String str) {
        if (!C1565130qiq.LIZIZ(str) || awemeRawAd == null || awemeRawAd.getProfileWithIM() != 4) {
            return false;
        }
        AdLogService.LJI().LJ("homepage_landing_ad", awemeRawAd, "button_show", null).LJIIIZ();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService
    public final boolean LIZLLL(AwemeRawAd awemeRawAd, String str) {
        if (!C1565130qiq.LIZIZ(str) || awemeRawAd == null || awemeRawAd.getProfileWithIM() != 3) {
            return false;
        }
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("homepage_ad", awemeRawAd, "message_guide_pupup_show_ad", null);
        c19818112ZcLJ.LIZLLL("show", "refer");
        c19818112ZcLJ.LJIIIZ();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService
    public final boolean LJFF(Aweme aweme, String str) {
        if (aweme == null) {
            return false;
        }
        if ("homepage_hot".equals(str)) {
            if (!LJ(aweme)) {
                return false;
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if ((!C1565130qiq.LIZIZ(str) || awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.getProfileWithIM() != 0) && !LIZ(AwemeRawAdExtensions.LIZIZ(aweme), str)) {
                return false;
            }
            return true;
        }
        return LJ(aweme);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r2.equals("redpacket") == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (r2.equals("form") == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        if (r2.equals("dial") == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c9, code lost:
    
        if (r2.equals("follow") == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e1, code lost:
    
        if (r2.equals("coupon") == false) goto L12;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ(android.content.Context r4, com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L2c
            if (r5 == 0) goto L2c
            boolean r0 = r5.isAd()
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            if (r1 == 0) goto L2c
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            java.lang.String r2 = r0.getType()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L2c
            java.lang.String r1 = r1.getButtonText()
            r2.getClass()
            int r0 = r2.hashCode()
            switch(r0) {
                case -1354573786: goto Ldb;
                case -1268958287: goto Lc3;
                case -958252434: goto Lb9;
                case 96801: goto L5e;
                case 117588: goto L54;
                case 3083120: goto L4b;
                case 3148996: goto L42;
                case 957829685: goto L38;
                case 1893962841: goto L2f;
                default: goto L2c;
            }
        L2c:
            java.lang.String r1 = ""
        L2e:
            return r1
        L2f:
            java.lang.String r0 = "redpacket"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6e
            goto L2c
        L38:
            java.lang.String r0 = "counsel"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2c
            r0 = 7
            goto L67
        L42:
            java.lang.String r0 = "form"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L87
            goto L2c
        L4b:
            java.lang.String r0 = "dial"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L95
            goto L2c
        L54:
            java.lang.String r0 = "web"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2c
            r0 = 4
            goto L67
        L5e:
            java.lang.String r0 = "app"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2c
            r0 = 3
        L67:
            r2 = 2131821217(0x7f1102a1, float:1.927517E38)
            switch(r0) {
                case 0: goto Le5;
                case 1: goto Lcd;
                case 2: goto L2e;
                case 3: goto Lae;
                case 4: goto La3;
                case 5: goto L95;
                case 6: goto L87;
                case 7: goto L7c;
                case 8: goto L6e;
                default: goto L6d;
            }
        L6d:
            goto L2c
        L6e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L2e
            r0 = 2131821207(0x7f110297, float:1.927515E38)
            java.lang.String r1 = r4.getString(r0)
            return r1
        L7c:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L2e
            java.lang.String r1 = r4.getString(r2)
            return r1
        L87:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L2e
            r0 = 2131821174(0x7f110276, float:1.9275084E38)
            java.lang.String r1 = r4.getString(r0)
            return r1
        L95:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L2e
            r0 = 2131821202(0x7f110292, float:1.927514E38)
            java.lang.String r1 = r4.getString(r0)
            return r1
        La3:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L2e
            java.lang.String r1 = r4.getString(r2)
            return r1
        Lae:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L2e
            java.lang.String r1 = r4.getString(r2)
            return r1
        Lb9:
            java.lang.String r0 = "live_appoint"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2e
            goto L2c
        Lc3:
            java.lang.String r0 = "follow"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Lcd
            goto L2c
        Lcd:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L2e
            r0 = 2131821180(0x7f11027c, float:1.9275096E38)
            java.lang.String r1 = r4.getString(r0)
            return r1
        Ldb:
            java.lang.String r0 = "coupon"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Le5
            goto L2c
        Le5:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L2e
            r0 = 2131821158(0x7f110266, float:1.9275051E38)
            java.lang.String r1 = r4.getString(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService
    public final void LIZJ(View view, int i, int i2, boolean z) {
        if (view != null) {
            int i3 = ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin;
            if (z) {
                if (i3 < 0) {
                    C10787043q.LIZIZ(i3, i, i2, view).start();
                }
            } else {
                if (i3 < 0) {
                    return;
                }
                C10787043q.LIZIZ(i3, i, i2, view).start();
            }
        }
    }
}
