package com.bytedance.locallife.host.share.pdp.qrcode;

import X.C1878450ysC;
import X.C1GA3;
import X.C20654615lF;
import X.C20654715lG;
import X.C20654815lH;
import X.C2331971G9w;
import X.InterfaceC1094520eTn;
import X.InterfaceC20655015lJ;
import Y.AComparatorS72S0000000_19;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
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
import androidx.collection.RenamedArrayMap;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.host.share.QrCodeShareInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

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
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2d2a, new FrameLayout(context));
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
        List arrayList;
        char c;
        int iRgb;
        char c2;
        float f;
        int i;
        char c3;
        float fAbs;
        char c4;
        float fAbs2;
        float f2;
        InterfaceC20655015lJ[] interfaceC20655015lJArr;
        int width;
        int i2;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        QrCodeShareInfo qrCodeShareInfo;
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        QrShowInfo qrShowInfo = config.getQrShowInfo();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2d2b, (ViewGroup) null);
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
            boolean z = true;
            if (bundle != null) {
                Serializable serializable = bundle.getSerializable("spu_info");
                if (serializable instanceof QrCodeShareInfo) {
                    qrCodeShareInfo = (QrCodeShareInfo) serializable;
                } else {
                    qrCodeShareInfo = null;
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
            char c5 = 0;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Bitmap bitmap = (Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92));
                if (bitmap != null) {
                    Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    C20654615lF c20654615lF = new C20654615lF(bitmap);
                    ((ArrayList) c20654615lF.LJ).clear();
                    List<C20654815lH> list = c20654615lF.LIZIZ;
                    if (list != null) {
                        ((ArrayList) list).clear();
                    }
                    int i3 = rect.left;
                    int i4 = rect.top;
                    int i5 = rect.right;
                    int i6 = rect.bottom;
                    if (c20654615lF.LIZ != null) {
                        if (c20654615lF.LJFF == null) {
                            c20654615lF.LJFF = new Rect();
                        }
                        c20654615lF.LJFF.set(0, 0, c20654615lF.LIZ.getWidth(), c20654615lF.LIZ.getHeight());
                        if (!c20654615lF.LJFF.intersect(i3, i4, i5, i6)) {
                            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("The given region must intersect with the Bitmap's dimensions.");
                            HostServiceUtilsKt.LJIIZILJ().LJIIIZ();
                            HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(illegalArgumentException);
                        }
                    }
                    c20654615lF.LIZJ = 15;
                    float f3 = 300;
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(bitmap.getWidth() * bitmap.getHeight(), (int) (f3 * RangesKt___RangesKt.coerceAtMost(bitmap.getWidth() / (bitmap.getHeight() * 1.0f), bitmap.getHeight() / (bitmap.getWidth() * 1.0f)) * f3));
                    c20654615lF.LIZLLL = iCoerceAtMost;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = c20654615lF.LIZ;
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != null) {
                        if (iCoerceAtMost > 0 && (width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth() * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight()) > (i2 = c20654615lF.LIZLLL)) {
                            double dSqrt = Math.sqrt(i2 / width);
                            if (dSqrt > 0.0d) {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (int) Math.ceil(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth() * dSqrt), (int) Math.ceil(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() * dSqrt), false);
                            }
                        }
                        Rect rect2 = c20654615lF.LJFF;
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != c20654615lF.LIZ && rect2 != null) {
                            double width2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth() / c20654615lF.LIZ.getWidth();
                            rect2.left = (int) Math.floor(rect2.left * width2);
                            rect2.top = (int) Math.floor(rect2.top * width2);
                            rect2.right = Math.min((int) Math.ceil(rect2.right * width2), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth());
                            rect2.bottom = Math.min((int) Math.ceil(rect2.bottom * width2), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight());
                        }
                        int width3 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth();
                        int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight();
                        int[] iArr = new int[width3 * height];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, iArr, 0, width3, 0, 0, width3, height);
                        Rect rect3 = c20654615lF.LJFF;
                        if (rect3 != null) {
                            int iWidth = rect3.width();
                            int iHeight = c20654615lF.LJFF.height();
                            int[] iArr2 = new int[iWidth * iHeight];
                            for (int i7 = 0; i7 < iHeight; i7++) {
                                Rect rect4 = c20654615lF.LJFF;
                                System.arraycopy(iArr, ((rect4.top + i7) * width3) + rect4.left, iArr2, i7 * iWidth, iWidth);
                            }
                            iArr = iArr2;
                        }
                        int i8 = c20654615lF.LIZJ;
                        if (((ArrayList) c20654615lF.LJ).isEmpty()) {
                            interfaceC20655015lJArr = null;
                        } else {
                            ArrayList arrayList2 = (ArrayList) c20654615lF.LJ;
                            interfaceC20655015lJArr = (InterfaceC20655015lJ[]) arrayList2.toArray(new InterfaceC20655015lJ[arrayList2.size()]);
                        }
                        C1GA3 c1ga3 = new C1GA3(iArr, i8, interfaceC20655015lJArr);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != c20654615lF.LIZ) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                        }
                        arrayList = c1ga3.LIZJ;
                    } else {
                        AssertionError assertionError = new AssertionError();
                        HostServiceUtilsKt.LJIIZILJ().LJIIIZ();
                        HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(assertionError);
                        arrayList = new ArrayList();
                    }
                    List<C20654815lH> list2 = c20654615lF.LIZIZ;
                    C20654715lG c20654715lG = new C20654715lG(arrayList, list2);
                    int size = ((ArrayList) list2).size();
                    int i9 = 0;
                    while (true) {
                        char c6 = 2;
                        if (i9 >= size) {
                            break;
                        }
                        C20654815lH c20654815lH = c20654715lG.LIZIZ.get(i9);
                        int length = c20654815lH.LIZJ.length;
                        float f4 = 0.0f;
                        for (int i10 = 0; i10 < length; i10++) {
                            float f5 = c20654815lH.LIZJ[i10];
                            if (f5 > 0.0f) {
                                f4 += f5;
                            }
                        }
                        if (f4 != 0.0f) {
                            int length2 = c20654815lH.LIZJ.length;
                            for (int i11 = 0; i11 < length2; i11++) {
                                float[] fArr = c20654815lH.LIZJ;
                                float f6 = fArr[i11];
                                if (f6 > 0.0f) {
                                    fArr[i11] = f6 / f4;
                                }
                            }
                        }
                        RenamedArrayMap renamedArrayMap = c20654715lG.LIZJ;
                        int size2 = c20654715lG.LIZ.size();
                        int i12 = 0;
                        float f7 = 0.0f;
                        C2331971G9w c2331971G9w = null;
                        while (i12 < size2) {
                            C2331971G9w c2331971G9w2 = c20654715lG.LIZ.get(i12);
                            float[] fArrLIZIZ = c2331971G9w2.LIZIZ();
                            float f8 = fArrLIZIZ[z ? 1 : 0];
                            float[] fArr2 = c20654815lH.LIZ;
                            if (f8 >= fArr2[c5] && f8 <= fArr2[c6]) {
                                float f9 = fArrLIZIZ[c6];
                                float[] fArr3 = c20654815lH.LIZIZ;
                                if (f9 >= fArr3[c5] && f9 <= fArr3[2] && !c20654715lG.LIZLLL.get(c2331971G9w2.LIZLLL)) {
                                    float[] fArrLIZIZ2 = c2331971G9w2.LIZIZ();
                                    C2331971G9w c2331971G9w3 = c20654715lG.LJ;
                                    if (c2331971G9w3 != null) {
                                        i = c2331971G9w3.LJ;
                                    } else {
                                        i = 1;
                                    }
                                    float f10 = c20654815lH.LIZJ[c5];
                                    if (f10 > 0.0f) {
                                        c3 = 1;
                                        fAbs = f10 * (1.0f - Math.abs(fArrLIZIZ2[1] - c20654815lH.LIZ[1]));
                                    } else {
                                        c3 = 1;
                                        fAbs = 0.0f;
                                    }
                                    float f11 = c20654815lH.LIZJ[c3];
                                    if (f11 > 0.0f) {
                                        c4 = 2;
                                        fAbs2 = f11 * (1.0f - Math.abs(fArrLIZIZ2[2] - c20654815lH.LIZIZ[c3]));
                                    } else {
                                        c4 = 2;
                                        fAbs2 = 0.0f;
                                    }
                                    float f12 = c20654815lH.LIZJ[c4];
                                    if (f12 > 0.0f) {
                                        f2 = f12 * (c2331971G9w2.LJ / i);
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    float f13 = fAbs + fAbs2 + f2;
                                    if (c2331971G9w == null || f13 > f7) {
                                        f7 = f13;
                                        c2331971G9w = c2331971G9w2;
                                    }
                                }
                            }
                            i12++;
                            c5 = 0;
                            z = true;
                            c6 = 2;
                        }
                        if (c2331971G9w != null && c20654815lH.LIZLLL) {
                            c20654715lG.LIZLLL.append(c2331971G9w.LIZLLL, z);
                        }
                        renamedArrayMap.put(c20654815lH, c2331971G9w);
                        i9++;
                        c5 = 0;
                    }
                    c20654715lG.LIZLLL.clear();
                    if (c20654715lG.LJ == null) {
                        iRgb = ViewCompat.MEASURED_STATE_MASK;
                        c = 2;
                    } else {
                        int[] iArr3 = new int[3];
                        ArrayList arrayList3 = new ArrayList();
                        List listUnmodifiableList = Collections.unmodifiableList(c20654715lG.LIZ);
                        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "palette.swatches");
                        arrayList3.addAll(listUnmodifiableList);
                        if (arrayList3.size() > 1) {
                            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new AComparatorS72S0000000_19(69));
                        }
                        float f14 = 0.0f;
                        while (arrayList3.iterator().hasNext()) {
                            f14 += ((C2331971G9w) r1.next()).LJ;
                        }
                        Iterator it = arrayList3.iterator();
                        int i13 = 0;
                        while (it.hasNext()) {
                            C2331971G9w c2331971G9w4 = (C2331971G9w) it.next();
                            if (Math.abs(c2331971G9w4.LJ - r9.LJ) / (r9.LJ * 1.0f) < 0.1f || i13 / f14 < 0.65f) {
                                int i14 = c2331971G9w4.LIZLLL;
                                int i15 = iArr3[0];
                                int i16 = c2331971G9w4.LJ;
                                iArr3[0] = i15 + (((i14 >> 16) & 255) * i16);
                                iArr3[1] = iArr3[1] + (((i14 >> 8) & 255) * i16);
                                iArr3[2] = iArr3[2] + ((i14 & 255) * i16);
                                i13 += i16;
                            }
                        }
                        c = 2;
                        iRgb = Color.rgb(iArr3[0] / i13, iArr3[1] / i13, iArr3[2] / i13);
                    }
                    float[] fArr4 = new float[3];
                    Color.colorToHSV(iRgb, fArr4);
                    if (fArr4[c] <= 0.7f) {
                        c2 = 1;
                        f = 0.0f;
                        if (fArr4[1] <= 0.0f) {
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(Color.HSVToColor(fArr4));
                    } else {
                        c2 = 1;
                        f = 0.0f;
                    }
                    float f15 = fArr4[c2];
                    if (f15 == f) {
                        fArr4[c] = 0.5f;
                    } else if (f15 > f) {
                        fArr4[1] = f15 + 0.3f;
                        fArr4[c] = 0.7f;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(Color.HSVToColor(fArr4));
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
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec((int) C1878450ysC.LIZ(context, 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) C1878450ysC.LIZ(context, 677.0f), 1073741824));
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
            ObjectAnimator.ofInt(wrapper, "height", layoutParams.height, (int) C1878450ysC.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), f)).setDuration(300L).start();
            ObjectAnimator.ofInt(wrapper, "width", layoutParams.width, (int) C1878450ysC.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), f)).setDuration(300L).start();
        }
    }

    public final void LJII(int i, int i2, View view) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) C1878450ysC.LIZ(view.getContext(), i);
            layoutParams.height = (int) C1878450ysC.LIZ(view.getContext(), i2);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e A[PHI: r7 r10
      0x004e: PHI (r7v10 int) = (r7v8 int), (r7v8 int), (r7v13 int), (r7v13 int) binds: [B:104:0x0221, B:106:0x0227, B:16:0x0046, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x004e: PHI (r10v4 boolean) = (r10v3 boolean), (r10v3 boolean), (r10v6 boolean), (r10v6 boolean) binds: [B:104:0x0221, B:106:0x0227, B:16:0x0046, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.bytedance.locallife.host.share.QrCodeShareInfo r12, android.view.View r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.host.share.pdp.qrcode.PoiGoodsQrCodeView.LJFF(com.bytedance.locallife.host.share.QrCodeShareInfo, android.view.View, boolean):void");
    }
}
