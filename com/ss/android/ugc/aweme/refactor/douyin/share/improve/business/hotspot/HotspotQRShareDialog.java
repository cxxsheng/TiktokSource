package com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.hotspot;

import X.C483580Ir3;
import X.C818910Vxe;
import X.C876010YIa;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class HotspotQRShareDialog extends BusinessQRShareDialog {
    public String enterFrom;
    public final int layoutResID;
    public final Integer type;

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public String getEnterFrom() {
        return this.enterFrom;
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public int getLayoutResID() {
        return this.layoutResID;
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public void initUI() {
        super.initUI();
        TextView textView = (TextView) findViewById(R.id.b_o_res_0x7f0a1307);
        Integer num = this.type;
        if (num != null) {
            if (num.intValue() != 0 && num.intValue() != 3 && num.intValue() != 1) {
                if (num.intValue() == 4) {
                    setEnterFrom("star_board");
                    Integer cache = C818910Vxe.LIZ.LJIIJ().getCache();
                    if (cache != null && cache.intValue() == 0) {
                        textView.setText(R.string.__res_0x7f1172d1);
                    } else {
                        textView.setText(R.string.__res_0x7f1172bf);
                    }
                } else if (num.intValue() == 2) {
                    setEnterFrom("hot_search_music");
                    Integer cache2 = C818910Vxe.LIZ.LJIIJ().getCache();
                    if (cache2 != null && cache2.intValue() == 0) {
                        if (C876010YIa.LIZ()) {
                            textView.setText(R.string.__res_0x7f1172ca);
                        } else {
                            textView.setText(R.string.__res_0x7f1172d3);
                        }
                    } else if (C876010YIa.LIZ()) {
                        textView.setText(R.string.__res_0x7f1172be);
                    } else {
                        textView.setText(R.string.__res_0x7f1172c0);
                    }
                }
            } else {
                Integer cache3 = C818910Vxe.LIZ.LJIIJ().getCache();
                if (cache3 != null && cache3.intValue() == 0) {
                    textView.setText(R.string.__res_0x7f1172d3);
                } else {
                    textView.setText(R.string.__res_0x7f1172c0);
                }
                setEnterFrom("hot_search_board");
            }
        }
        View viewFindViewById = findViewById(R.id.x1x);
        if (viewFindViewById != null) {
            ViewExtensionKt.LIZJ(viewFindViewById, new ALambdaS925S0100000_41(this, 103));
        }
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog
    public Uri drawQrCode(Bitmap bitMap, int i) {
        Bitmap drawingCache;
        Intrinsics.checkNotNullParameter(bitMap, "bitMap");
        Canvas canvas = new Canvas(bitMap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        int iDp2px = i - UnitUtils.dp2px(40.0d);
        AnimatedImageView mQrCodeImg = getMQrCodeImg();
        if (mQrCodeImg != null && (drawingCache = mQrCodeImg.getDrawingCache()) != null) {
            Bitmap bitmapLJJIJIL = ShareDependServiceImpl.LJJLIIIJ().LJJIJIL(iDp2px, iDp2px, drawingCache);
            AnimatedImageView mQrCodeImg2 = getMQrCodeImg();
            if (mQrCodeImg2 != null) {
                mQrCodeImg2.setDrawingCacheEnabled(false);
            }
            canvas.drawBitmap(bitmapLJJIJIL, (bitMap.getWidth() - UnitUtils.dp2px(16.0d)) - iDp2px, (bitMap.getHeight() - i) + UnitUtils.dp2px(20.0d), paint);
        }
        FileHelper.LIZLLL(new File(C483580Ir3.LIZ(AppContextManager.INSTANCE.getApplicationContext())));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share_");
        sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
        sb.append(".png");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/Camera/");
        sb2.append(strRelease);
        String externalStorageDirectory = UGFileUtilsKt.getExternalStorageDirectory(StringBuilderCache.release(sb2), true, false);
        UGPermissionsCert.LIZ.getClass();
        TokenCert tokenCert = UGPermissionsCert.LJIJJ;
        UGFileUtilsKt.saveBitmap(bitMap, externalStorageDirectory, tokenCert);
        return UGFileUtilsKt.createUri(externalStorageDirectory, false, tokenCert);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotspotQRShareDialog(Activity context, Bitmap bitMap, QRCodeInfo qRCodeInfo, int i, String str, Integer num) {
        super(context, bitMap, qRCodeInfo, str, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitMap, "bitMap");
        this.type = num;
        this.enterFrom = "";
        this.layoutResID = R.layout.__res_0x7f0d0ba7;
    }
}
