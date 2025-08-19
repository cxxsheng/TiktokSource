package com.ss.android.ugc.aweme.share;

import X.C1027220cjF;
import X.C1094460eTh;
import X.C20662215mT;
import X.C20668315nS;
import com.bytedance.dux.toast.DuxToastLocation;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.profile.ShareProfileLinkSnackBarLauncher$copyLink$1;
import com.ss.android.ugc.aweme.share.utils.SocialShareExt;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ShareLinkParams extends C1094460eTh {
    public boolean LJIIIIZZ() {
        return true;
    }

    public boolean LJIILL() {
        return !(this instanceof ShareProfileLinkSnackBarLauncher$copyLink$1);
    }

    public Integer LJIILLIIL() {
        return null;
    }

    public DuxToastLocation LJIIZILJ() {
        return null;
    }

    public String LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return DefaultShortHostServiceImpl.LIZ().belong();
    }

    public String LJIIJJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return sharePackage.getDescription();
    }

    public HashMap<String, String> LJIIL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new HashMap<>();
    }

    public String LJIILJJIL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("tips");
        if (string == null) {
            return null;
        }
        return string;
    }

    public HashMap<String, String> LJIIIZ(SharePackage sharePackage) {
        HashMap<String, String> paramHashMap;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (Intrinsics.areEqual(sharePackage.getItemType(), "user")) {
            SocialShareExt socialShareExtLIZIZ = C20668315nS.LIZIZ(sharePackage);
            if (socialShareExtLIZIZ == null || (paramHashMap = socialShareExtLIZIZ.toParamHashMap()) == null) {
                return new HashMap<>();
            }
            return paramHashMap;
        }
        return new HashMap<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String LJIILIIL(com.ss.android.ugc.aweme.sharer.ui.SharePackage r10) {
        /*
            r9 = this;
            java.lang.String r0 = "sharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r6 = r10.getUrl()
            r8 = 0
            if (r6 == 0) goto L17
            int r0 = r6.length()
            if (r0 == 0) goto L17
            r0 = 0
        L13:
            if (r0 != 0) goto L5c
            r7 = 0
            goto L19
        L17:
            r0 = 1
            goto L13
        L19:
            java.net.URI r5 = new java.net.URI     // Catch: java.lang.Throwable -> L26
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L26
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L24
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L24
            goto L3a
        L24:
            r4 = move-exception
            goto L28
        L26:
            r4 = move-exception
            r5 = r7
        L28:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sha.sha181"
            java.lang.String r0 = "islininv4"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L3a:
            if (r5 == 0) goto L66
            java.lang.String r0 = r5.getHost()
        L40:
            if (r0 == 0) goto L64
            int r0 = r0.length()
            if (r0 == 0) goto L64
            r0 = 0
        L49:
            if (r0 == 0) goto L5d
            if (r5 == 0) goto L51
            java.lang.String r7 = r5.getPath()
        L51:
            if (r7 == 0) goto L62
            int r0 = r7.length()
            if (r0 == 0) goto L62
            r0 = 0
        L5a:
            if (r0 == 0) goto L5d
        L5c:
            r8 = 1
        L5d:
            if (r8 == 0) goto L68
            java.lang.String r0 = ""
            return r0
        L62:
            r0 = 1
            goto L5a
        L64:
            r0 = 1
            goto L49
        L66:
            r0 = r7
            goto L40
        L68:
            X.0nU4 r3 = new X.0nU4
            r3.<init>(r6)
            com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
            X.15nA r2 = r0.getShareService()
            android.os.Bundle r1 = r10.getExtras()
            java.lang.String r0 = "ecom_share_track_params"
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = r10.getItemType()
            java.util.Map r0 = r2.LIZ(r1, r0)
            X.C1094460eTh.LIZ(r3, r0)
            java.lang.String r1 = r3.LJ()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.ShareLinkParams.LJIILIIL(com.ss.android.ugc.aweme.sharer.ui.SharePackage):java.lang.String");
    }

    @Override // X.C1094460eTh
    public void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), ChannelKey.copyLink.getValue(), "copy", sharePackage.getExtras().getString("enter_from"), null);
    }
}
