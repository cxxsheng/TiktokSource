package com.ss.android.ugc.aweme.trade.goods.share.qrcode;

import X.C2255171D8m;
import X.InterfaceC1094520eTn;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.trade.goods.entity.QrCodeShareInfo;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiGoodsQrCodeView implements InterfaceC1094520eTn {
    public static final PoiGoodsQrCodeView LIZ = new PoiGoodsQrCodeView();

    @Override // X.InterfaceC1094520eTn
    public final int LIZIZ() {
        return 40;
    }

    public static final class Wrapper {
        public final View target;

        public final View getTarget() {
            return this.target;
        }

        public final int getHeight() {
            return this.target.getLayoutParams().height;
        }

        public final int getWidth() {
            return this.target.getLayoutParams().width;
        }

        public Wrapper(View target) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
        }

        public final void setHeight(int i) {
            ViewGroup.LayoutParams layoutParams = this.target.getLayoutParams();
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.target, layoutParams);
        }

        public final void setWidth(int i) {
            ViewGroup.LayoutParams layoutParams = this.target.getLayoutParams();
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.target, layoutParams);
        }
    }

    public final void LJI(Paint paint) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 28 && paint != null) {
            Typeface typeface = paint.getTypeface();
            Typeface typeface2 = paint.getTypeface();
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            paint.setTypeface(Typeface.create(typeface, LivePhotoEditExperiments.DEFAULT, z));
        }
    }

    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d290d, new FrameLayout(context));
        QrCodeShareInfo qrCodeShareInfo = null;
        if (!(viewInflate instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        if (viewGroup != null) {
            QrShowInfo qrShowInfo = config.getQrShowInfo();
            Bundle bundle = qrShowInfo.i;
            PoiGoodsQrCodeView poiGoodsQrCodeView = LIZ;
            if (bundle != null) {
                Serializable serializable = bundle.getSerializable("spu_info");
                if (serializable instanceof QrCodeShareInfo) {
                    qrCodeShareInfo = (QrCodeShareInfo) serializable;
                }
                LJFF(qrCodeShareInfo, viewGroup, false);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_title);
            if (textView != null) {
                textView.setText(qrShowInfo.f);
                poiGoodsQrCodeView.LJI(textView.getPaint());
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
            if (imageView != null) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                dmtStatusView.setVisibility(0);
                dmtStatusView.showLoading();
            }
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZ(ShareQrcodeConfig config) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        QrShowInfo qrShowInfo = config.getQrShowInfo();
        QrCodeShareInfo qrCodeShareInfo = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d290e, (ViewGroup) null);
        if (!(viewInflate instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        if (viewGroup != null) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
            if (imageView != null) {
                imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
            }
            Bundle bundle = qrShowInfo.i;
            PoiGoodsQrCodeView poiGoodsQrCodeView = LIZ;
            if (bundle != null) {
                Serializable serializable = bundle.getSerializable("spu_info");
                if (serializable instanceof QrCodeShareInfo) {
                    qrCodeShareInfo = (QrCodeShareInfo) serializable;
                }
                LJFF(qrCodeShareInfo, viewGroup, true);
            }
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
            if (imageView2 != null) {
                imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView2.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92)));
                poiGoodsQrCodeView.LJII(300, 300, imageView2);
            }
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a3__res_0x7f0a0b51);
            if (imageView3 != null && (drawable3 = imageView3.getDrawable()) != null) {
                DrawableCompat.setTint(drawable3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF"));
            }
            ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tca);
            if (imageView4 != null && (drawable2 = imageView4.getDrawable()) != null) {
                DrawableCompat.setTint(drawable2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF"));
            }
            ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wu5);
            if (imageView5 != null && (drawable = imageView5.getDrawable()) != null) {
                DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF"));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_title);
            if (textView != null) {
                textView.setText(qrShowInfo.f);
                poiGoodsQrCodeView.LJI(textView.getPaint());
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qhd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Bitmap bitmap = (Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92));
                if (bitmap != null) {
                    FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
                    float[] fArr = new float[3];
                    Color.colorToHSV(C2255171D8m.LIZ.LJFF(bitmap), fArr);
                    if (fArr[2] > 0.7f || fArr[1] <= 0.0f) {
                        float f = fArr[1];
                        if (f == 0.0f) {
                            fArr[2] = 0.5f;
                        } else if (f > 0.0f) {
                            fArr[1] = f + 0.3f;
                            fArr[2] = 0.7f;
                        }
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(Color.HSVToColor(fArr));
                }
            }
            ImageView imageView6 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_5_res_0x7f0a8ba8);
            if (imageView6 != null) {
                imageView6.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getShareCardLogoDes());
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_7_res_0x7f0abde7);
            if (textView2 != null) {
                textView2.setText(DefaultShareMultiAppResServiceImp.LIZ().getShareSaveDesRes(context));
            }
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 677.0f), 1073741824));
            viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1094520eTn
    public final void LIZJ(boolean z, ShareQrcodeConfig config) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        config.getQrShowInfo().setQrDataLoadFinish(z);
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1094520eTn
    public final void LJ(int i, ShareQrcodeConfig config) {
        ViewGroup viewGroupLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(config, "config");
        if (i == R.id.k92 && (viewGroupLIZ = config.getDymModel().LIZ()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.k92)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Wrapper wrapper = new Wrapper(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            float f = 250;
            ObjectAnimator.ofInt(wrapper, "height", layoutParams.height, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), f)).setDuration(300L).start();
            ObjectAnimator.ofInt(wrapper, "width", layoutParams.width, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), f)).setDuration(300L).start();
        }
    }

    public final void LJII(int i, int i2, View view) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) UIUtils.dip2Px(view.getContext(), i);
            layoutParams.height = (int) UIUtils.dip2Px(view.getContext(), i2);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054 A[PHI: r7 r10
      0x0054: PHI (r7v10 int) = (r7v8 int), (r7v8 int), (r7v13 int), (r7v13 int) binds: [B:106:0x0227, B:108:0x022d, B:18:0x004c, B:20:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0054: PHI (r10v4 boolean) = (r10v3 boolean), (r10v3 boolean), (r10v6 boolean), (r10v6 boolean) binds: [B:106:0x0227, B:108:0x022d, B:18:0x004c, B:20:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.trade.goods.entity.QrCodeShareInfo r12, android.view.View r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.share.qrcode.PoiGoodsQrCodeView.LJFF(com.ss.android.ugc.aweme.trade.goods.entity.QrCodeShareInfo, android.view.View, boolean):void");
    }
}
