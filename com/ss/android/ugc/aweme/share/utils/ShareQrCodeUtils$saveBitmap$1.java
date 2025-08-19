package com.ss.android.ugc.aweme.share.utils;

import X.C20648415kF;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class ShareQrCodeUtils$saveBitmap$1 extends OnPermissionResult {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ Bitmap LIZIZ;
    public final /* synthetic */ TokenCert LIZJ;
    public final /* synthetic */ Bitmap.CompressFormat LIZLLL;
    public final /* synthetic */ int LJ;
    public final /* synthetic */ Function3<Boolean, String, String, Unit> LJFF;
    public final /* synthetic */ ShareQrcodeConfig LJI;
    public final /* synthetic */ boolean LJII;

    @Override // com.bytedance.android.ug.OnPermissionResult
    public final void onFailed() {
        if (this.LJII) {
            super.onFailed();
        }
        C20648415kF.LIZJ(this.LJ, System.currentTimeMillis() - ShareQrCodeUtils.LIZIZ, "no_permission", "save_qrcode");
        this.LJFF.invoke(Boolean.FALSE, "", "");
    }

    @Override // com.bytedance.android.ug.OnPermissionResult
    public final void onSuccess() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ShareQrCodeUtils$saveBitmap$1$onSuccess$1(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this, this.LJFF, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShareQrCodeUtils$saveBitmap$1(String str, Bitmap bitmap, TokenCert tokenCert, Bitmap.CompressFormat compressFormat, int i, Function3<? super Boolean, ? super String, ? super String, Unit> function3, ShareQrcodeConfig shareQrcodeConfig, boolean z) {
        this.LIZ = str;
        this.LIZIZ = bitmap;
        this.LIZJ = tokenCert;
        this.LIZLLL = compressFormat;
        this.LJ = i;
        this.LJFF = function3;
        this.LJI = shareQrcodeConfig;
        this.LJII = z;
    }
}
