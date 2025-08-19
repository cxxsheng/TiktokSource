package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance;

import X.C1839570xrU;
import X.C1840170xsS;
import X.InterfaceC1838970xqW;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.ITopEntrance;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MangoTopEntrance extends ITopEntrance {
    public final String imageUrl;
    public final String subTitleText;
    public final String titleText;

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSubTitleText() {
        return this.subTitleText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final LayoutInflater getInfalter(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        C1840170xsS pageData;
        ContactParams contactParams;
        C1839570xrU c1839570xrU;
        LayoutInflater layoutInflaterLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null && (contactParams = pageData.LIZ.r) != null && (c1839570xrU = contactParams.LIZ) != null && c1839570xrU.LJ) {
            Activity activityLIZIZ = IMExtensionsKt.LIZIZ(context);
            if (activityLIZIZ == null || (layoutInflaterLIZ = IMMediaAlbumLargeFontExpKt.LIZ(activityLIZIZ)) == null) {
                return LayoutInflater.from(context);
            }
            return layoutInflaterLIZ;
        }
        return LayoutInflater.from(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    @Override // com.ss.android.ugc.aweme.im.service.model.ITopEntrance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View getContentView(android.content.Context r10, X.InterfaceC1838970xqW r11) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            android.view.LayoutInflater r1 = r9.getInfalter(r10, r11)
            r7 = 0
            if (r1 == 0) goto Lb6
            r0 = 2131565546(0x7f0d1bea, float:1.8756609E38)
            android.view.View r6 = r1.inflate(r0, r7)
            if (r6 == 0) goto Lb7
            r0 = 2131363410(0x7f0a0652, float:1.8346628E38)
            android.view.View r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            com.facebook.drawee.view.DraweeView r7 = (com.facebook.drawee.view.DraweeView) r7
            r0 = 2131363587(0x7f0a0703, float:1.8346987E38)
            android.view.View r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.widget.TextView r8 = (android.widget.TextView) r8
            r0 = 2131363577(0x7f0a06f9, float:1.8346967E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.widget.TextView r5 = (android.widget.TextView) r5
        L30:
            java.lang.String r0 = r9.titleText
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r4 = 0
            r3 = 8
            if (r0 != 0) goto Lb0
            if (r8 == 0) goto L42
            java.lang.String r0 = r9.titleText
            r8.setText(r0)
        L42:
            com.bytedance.dux.font.DuxFontHelper r2 = com.bytedance.dux.font.DuxFontHelper.INSTANCE
            java.lang.String r1 = "DouyinSansBold.otf"
            java.lang.String r0 = "dux_typeface"
            android.graphics.Typeface r0 = r2.getFontSync(r10, r1, r0)
            if (r0 != 0) goto L50
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
        L50:
            if (r8 == 0) goto L58
            r8.setTypeface(r0)
            r8.setVisibility(r4)
        L58:
            java.lang.String r0 = r9.subTitleText
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Laa
            if (r5 == 0) goto L6a
            java.lang.String r0 = r9.subTitleText
            r5.setText(r0)
            r5.setVisibility(r4)
        L6a:
            if (r7 == 0) goto L96
            com.facebook.drawee.interfaces.DraweeHierarchy r5 = r7.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r5 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r5
            if (r5 == 0) goto L91
            com.facebook.drawee.generic.RoundingParams r4 = new com.facebook.drawee.generic.RoundingParams
            r4.<init>()
            r0 = 1090519040(0x41000000, float:8.0)
            float r3 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            float r2 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            float r1 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            float r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            r4.setCornersRadii(r3, r2, r1, r0)
            r5.setRoundingParams(r4)
        L91:
            if (r7 == 0) goto L96
            r7.setHierarchy(r5)
        L96:
            X.0Ljf r2 = new X.0Ljf
            r2.<init>(r7)
            java.lang.String r0 = "cause_MangoTopEntrance"
            r2.LIZ(r0)
            java.lang.String r1 = r9.imageUrl
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            r0.LIZLLL = r1
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
            return r6
        Laa:
            if (r5 == 0) goto L6a
            r5.setVisibility(r3)
            goto L6a
        Lb0:
            if (r8 == 0) goto L58
            r8.setVisibility(r3)
            goto L58
        Lb6:
            r6 = r7
        Lb7:
            r8 = r7
            r5 = r7
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.MangoTopEntrance.getContentView(android.content.Context, X.0xqW):android.view.View");
    }

    public MangoTopEntrance(String str, String str2, String str3) {
        super(false, false);
        this.titleText = str;
        this.subTitleText = str2;
        this.imageUrl = str3;
    }
}
