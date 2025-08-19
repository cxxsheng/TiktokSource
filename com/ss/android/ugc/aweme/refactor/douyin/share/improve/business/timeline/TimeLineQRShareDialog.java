package com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.timeline;

import X.C483580Ir3;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TimeLineQRShareDialog extends BusinessQRShareDialog {
    public String enterFrom;
    public final int layoutResID;
    public final Lazy mBottomImg$delegate;

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public String getEnterFrom() {
        return this.enterFrom;
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public int getLayoutResID() {
        return this.layoutResID;
    }

    private final ImageView getMBottomImg() {
        return (ImageView) this.mBottomImg$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public void gotoOtherApp(String shareType, String shareTypeName) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(shareTypeName, "shareTypeName");
        dismiss();
        if (Intrinsics.areEqual(shareType, "save_local")) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, getContext().getString(R.string.__res_0x7f1105cd), null, null, 0, false, null, false, 252, null);
            return;
        }
        ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem(shareType), getContext());
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public Uri drawQrCode(Bitmap bitMap, int i) {
        int height;
        Intrinsics.checkNotNullParameter(bitMap, "bitMap");
        int height2 = bitMap.getHeight();
        int width = bitMap.getWidth();
        ImageView mBottomImg = getMBottomImg();
        if (mBottomImg != null) {
            height = mBottomImg.getHeight();
        } else {
            height = 0;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height + height2, Bitmap.Config.RGB_565);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        canvas.drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appContextManager.getApplicationContext(), R.color.__res_0x7f060005));
        canvas.drawBitmap(bitMap, 0.0f, 0.0f, (Paint) null);
        canvas.translate(0.0f, height2);
        ImageView mBottomImg2 = getMBottomImg();
        if (mBottomImg2 != null) {
            mBottomImg2.draw(canvas);
        }
        canvas.translate(width - UnitUtils.dp2px(72.0d), UnitUtils.dp2px(16.0d));
        AnimatedImageView mQrCodeImg = getMQrCodeImg();
        if (mQrCodeImg != null) {
            mQrCodeImg.draw(canvas);
        }
        FileHelper.LIZLLL(new File(C483580Ir3.LIZ(appContextManager.getApplicationContext())));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share_");
        sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
        sb.append(".png");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/Camera/");
        sb2.append(strRelease);
        String externalStorageDirectory = UGFileUtilsKt.getExternalStorageDirectory(StringBuilderCache.release(sb2), true, false);
        UGPermissionsCert uGPermissionsCert = UGPermissionsCert.LIZ;
        uGPermissionsCert.getClass();
        TokenCert tokenCert = UGPermissionsCert.LJIJJ;
        UGFileUtilsKt.saveBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, externalStorageDirectory, tokenCert);
        uGPermissionsCert.getClass();
        return UGFileUtilsKt.createUri(externalStorageDirectory, false, tokenCert);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeLineQRShareDialog(Activity context, Bitmap bitMap, QRCodeInfo qRCodeInfo, int i, String str) {
        super(context, bitMap, qRCodeInfo, str, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitMap, "bitMap");
        this.enterFrom = "general_search";
        this.layoutResID = R.layout.__res_0x7f0d1619;
        this.mBottomImg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 516));
    }
}
