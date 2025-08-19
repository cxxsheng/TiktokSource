package com.ss.android.ugc.aweme.ad_xplayer_impl.download;

import X.C19579711cG;
import X.C19766412Ff;
import X.C961240b0p;
import android.content.Context;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerInstallDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AdXPlayerInstallDialogController {
    public final Context LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public boolean LIZLLL;
    public C19766412Ff LJ;
    public AdDownloadModel LJFF;
    public AdXPlayerInstallDialog LJI;
    public C19579711cG LJII;

    public final void LIZJ() {
        C19579711cG c19579711cG = this.LJII;
        if (c19579711cG != null) {
            c19579711cG.f = false;
            String downloadUrl = null;
            c19579711cG.a = null;
            int i = c19579711cG.d;
            if (i == 4 || i == 5) {
                TTDownloader tTDownloaderInst = TTDownloader.inst(c19579711cG.c);
                AdDownloadModel adDownloadModel = c19579711cG.b;
                if (adDownloadModel != null) {
                    downloadUrl = adDownloadModel.getDownloadUrl();
                }
                tTDownloaderInst.unbind(downloadUrl, c19579711cG.e);
            }
        }
    }

    public final void LIZ() {
        String downloadUrl;
        AdXPlayerInstallDialogController$bind$1 adXPlayerInstallDialogController$bind$1 = new AdXPlayerInstallDialogController$bind$1(this);
        AdDownloadModel adDownloadModel = this.LJFF;
        Context applicationContext = this.LIZ.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C19579711cG c19579711cG = new C19579711cG(adXPlayerInstallDialogController$bind$1, adDownloadModel, applicationContext);
        c19579711cG.f = true;
        TTDownloader.inst(c19579711cG.c).bind(c19579711cG.e, c19579711cG, c19579711cG.b);
        AdDownloadModel adDownloadModel2 = c19579711cG.b;
        if (adDownloadModel2 != null) {
            downloadUrl = adDownloadModel2.getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        int i = c19579711cG.e;
        if (downloadUrl != null) {
            C961240b0p.LIZ.put(downloadUrl, Integer.valueOf(i));
        }
        this.LJII = c19579711cG;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad_xplayer_impl.download.AdXPlayerInstallDialogController.LIZIZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AdXPlayerInstallDialogController(android.content.Context r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, kotlin.jvm.functions.Function0<java.lang.Boolean> r16) throws java.lang.NumberFormatException {
        /*
            r13 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "goBack"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "canShowDialogWhenFinish"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r13.<init>()
            r13.LIZ = r14
            r13.LIZIZ = r15
            r13.LIZJ = r1
            X.0ywm r0 = X.C1881280ywl.LIZ
            X.12Ff r0 = r0.LIZ
            r13.LJ = r0
            if (r0 == 0) goto L3a
            java.lang.String r0 = r0.LIZJ     // Catch: java.lang.Exception -> L2b
            if (r0 == 0) goto L3a
            long r2 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L2b
            goto L3c
        L2b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ad_.do.adx3"
            java.lang.String r0 = "xplaadmodcon1tdowmod"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L3a:
            r2 = 0
        L3c:
            com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService r0 = com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate.LJIIL()
            X.12Ic r1 = r0.getDownloadDepend()
            X.12Ff r0 = r13.LJ
            r4 = 0
            if (r0 == 0) goto L62
            java.lang.String r4 = r0.LJIILL
            java.lang.String r5 = r0.LJFF
            java.lang.String r6 = r0.LJII
            java.lang.String r7 = r0.LJI
            java.lang.String r8 = r0.LJIILIIL
            java.lang.String r9 = r0.LJIIJJI
            java.lang.String r10 = r0.LJIIL
            java.lang.String r11 = r0.LJIJ
            java.util.List<java.lang.String> r12 = r0.LJIJI
        L5b:
            com.ss.android.downloadad.api.download.AdDownloadModel r0 = r1.LJIIIIZZ(r2, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.LJFF = r0
            return
        L62:
            r5 = r4
            r6 = r4
            r7 = r4
            r8 = r4
            r9 = r4
            r10 = r4
            r11 = r4
            r12 = r4
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad_xplayer_impl.download.AdXPlayerInstallDialogController.<init>(android.content.Context, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }
}
