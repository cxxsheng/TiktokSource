package com.ss.android.ad.splash.core.ui.material.view;

import X.AbstractC21344418Yd;
import X.AnonymousClass0425;
import X.C0X7D;
import X.C18WZ;
import X.C18X9;
import X.C18XO;
import X.C18XT;
import X.C18YA;
import X.C18YD;
import X.C18YH;
import X.C18YX;
import X.C1CIH;
import X.C21331618Tf;
import X.C21342218Xh;
import X.C21342318Xi;
import X.C21345318Ym;
import X.C21345418Yn;
import X.C21345618Yp;
import X.C21348218Zp;
import X.C21353718ai;
import X.C21353818aj;
import X.C21363818cL;
import X.C21544219Cz;
import X.InterfaceC21372118dg;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ImageSplashAdMaterialViewHolder extends AbstractC21344418Yd {
    public final Context LIZJ;
    public C18YD LIZLLL;
    public long LJ;
    public boolean LJFF;
    public C21348218Zp LJI;
    public final Lazy LJII;
    public Bitmap LJIIIIZZ;

    @Override // X.C18ZU
    public final void LIZ() {
    }

    @Override // X.C18ZU
    public final void LIZIZ() {
    }

    @Override // X.C18ZU
    public final void destroy() {
    }

    @Override // X.C18ZU
    public final void stop(int i) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LJ);
        C18YD c18yd = this.LIZLLL;
        if (c18yd != null) {
            Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
            SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
            int iLJJIZ = (int) c18yd.LJJIZ();
            splashAdViewEventDispatcherLIZ.getClass();
            if (c18yd.L == -101) {
                Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
                C21331618Tf.LIZ().getClass();
                SplashMonitorEventManager.LIZLLL(c18yd, "bdas_show_break");
                return;
            }
            HashMap<String, Object> map = new HashMap<>();
            HashMap<String, Object> map2 = new HashMap<>();
            long j = iCurrentTimeMillis;
            map2.put("duration", String.valueOf(j));
            map2.put("percent", Integer.valueOf(C21345418Yn.LIZ(j, iLJJIZ)));
            map2.put("category", "umeng");
            map.put("break_reason", Integer.valueOf(i));
            SplashAdViewEventDispatcher.LIZ(map, c18yd);
            C18XO.LIZ().LIZLLL(c18yd, c18yd.k, "show_break", map2, map);
            SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[show_break]埋点", c18yd.k);
        }
    }

    @Override // X.AbstractC21344418Yd
    public final boolean LIZJ(final C18YD splashAd) {
        String strLJIILJJIL;
        String str;
        boolean z;
        ViewStub viewStub;
        final FrameLayout frameLayout;
        String strLJIILJJIL2;
        String str2;
        final boolean zLIZ;
        C21363818cL c21363818cL;
        C21353718ai c21353718ai;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        this.LIZ.LIZLLL();
        this.LIZLLL = splashAd;
        this.LJ = System.currentTimeMillis();
        C21342218Xh c21342218XhLJJJIL = splashAd.LJJJIL();
        if (c21342218XhLJJJIL == null) {
            return false;
        }
        if (!c21342218XhLJJJIL.LJIIIIZZ) {
            str = c21342218XhLJJJIL.LJ;
            strLJIILJJIL = C21342318Xi.LJIILLIIL(c21342218XhLJJJIL);
        } else {
            if (!c21342218XhLJJJIL.LIZJ()) {
                strLJIILJJIL = null;
            } else {
                strLJIILJJIL = C21342318Xi.LJIILJJIL(c21342218XhLJJJIL.LJFF);
            }
            str = null;
        }
        if (splashAd.LJFF() == 0 && splashAd.LJJJ() == 0 && (c21363818cL = splashAd.p) != null && c21363818cL.LIZ == 13 && c21363818cL.LJIIIIZZ != null && (c21353718ai = c21363818cL.LJIIIIZZ) != null && c21353718ai.LIZ == 0) {
            C21342218Xh c21342218Xh = c21353718ai.LIZLLL;
            if (c21342218Xh != null) {
                str3 = c21342218Xh.LIZLLL;
            } else {
                str3 = null;
            }
            if (!C21353818aj.LIZIZ(C21342318Xi.LJIILJJIL(str3))) {
                C21342218Xh c21342218Xh2 = c21353718ai.LIZJ;
                if (c21342218Xh2 != null) {
                    str4 = c21342218Xh2.LIZLLL;
                } else {
                    str4 = null;
                }
                if (!C21353818aj.LIZIZ(C21342318Xi.LJIILJJIL(str4))) {
                    C21342218Xh c21342218Xh3 = c21353718ai.LIZIZ;
                    if (c21342218Xh3 != null) {
                        str5 = c21342218Xh3.LIZLLL;
                    } else {
                        str5 = null;
                    }
                    if (!C21353818aj.LIZIZ(C21342318Xi.LJIILJJIL(str5))) {
                        C21342218Xh c21342218Xh4 = c21353718ai.LJIIIIZZ;
                        if (c21342218Xh4 != null) {
                            str6 = c21342218Xh4.LIZLLL;
                        } else {
                            str6 = null;
                        }
                        if (!C21353818aj.LIZIZ(C21342318Xi.LJIILJJIL(str6))) {
                            C21342218Xh c21342218Xh5 = c21353718ai.LJIIJ;
                            if (c21342218Xh5 != null) {
                                str7 = c21342218Xh5.LIZLLL;
                            } else {
                                str7 = null;
                            }
                            if (!C21353818aj.LIZIZ(C21342318Xi.LJIILJJIL(str7))) {
                                C21342218Xh c21342218Xh6 = c21353718ai.LJIIIZ;
                                if (c21342218Xh6 != null) {
                                    str8 = c21342218Xh6.LIZLLL;
                                } else {
                                    str8 = null;
                                }
                                if (!C21353818aj.LIZIZ(C21342318Xi.LJIILJJIL(str8))) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (strLJIILJJIL == null || strLJIILJJIL.length() == 0) {
            return false;
        }
        C21348218Zp c21348218Zp = this.LJI;
        if (c21348218Zp != null) {
            AdImageParams adImageParams = new AdImageParams();
            adImageParams.LIZJ = new File(strLJIILJJIL);
            adImageParams.LJFF = str;
            if (splashAd.LJJJJIZL()) {
                adImageParams.LJI = 0;
            }
            if (splashAd.LJJJ() == 0) {
                if (C18WZ.LIZLLL().LJJIIZ) {
                    Bitmap.Config config = Bitmap.Config.RGB_565;
                    Intrinsics.checkNotNullParameter(config, "<set-?>");
                    adImageParams.LJIIIZ = config;
                }
                this.LJIIIIZZ = c21348218Zp.LIZJ(adImageParams, new IAdImageDisplayListener() { // from class: X.18Yl
                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onSuccess(AdImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onFailed(String str9, Throwable th) {
                        this.LIZ.LIZ.LJ();
                    }
                });
            } else {
                c21348218Zp.LIZIZ(new InterfaceC21372118dg() { // from class: X.18Yj
                    public boolean LIZ;

                    @Override // X.InterfaceC21372118dg
                    public final void LIZIZ() {
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onSuccess(AdImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                    }

                    @Override // X.InterfaceC21372118dg
                    public final void LIZ() {
                        if (splashAd.LJJJJIZL()) {
                            return;
                        }
                        this.LIZIZ.LIZ.LIZJ();
                    }

                    @Override // X.InterfaceC21372118dg
                    public final void LIZLLL() {
                        if (this.LIZ) {
                            return;
                        }
                        this.LIZIZ.LIZ.LJII(splashAd.LJJIZ(), false);
                        if (this.LIZIZ.LJFF) {
                            new C21544219Cz(0).LIZJ((View) this.LIZIZ.LJII.getValue(), true);
                        }
                        this.LIZ = true;
                    }

                    @Override // X.InterfaceC21372118dg
                    public final void LIZJ(InterfaceC21355618b1 animatable) {
                        Intrinsics.checkNotNullParameter(animatable, "animatable");
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onFailed(String str9, Throwable th) {
                        this.LIZIZ.LIZ.LJ();
                    }
                }, adImageParams);
            }
        }
        ((ImageView) this.LJII.getValue()).setVisibility(0);
        C21345318Ym c21345318Ym = new C21345318Ym(this.LIZIZ, this.LIZJ);
        C18YA c18ya = splashAd.s;
        C18YH c18yh = splashAd.f4462t;
        Bitmap bitmap = this.LJIIIIZZ;
        boolean zLJJJJIZL = splashAd.LJJJJIZL();
        if (c18yh != null && (viewStub = c21345318Ym.LIZIZ) != null && viewStub.getParent() != null && c18yh.LIZ == 1) {
            ViewStub viewStub2 = c21345318Ym.LIZIZ;
            if (viewStub2 != null && (frameLayout = (FrameLayout) C0X7D.LJIIIIZZ(viewStub2, new FrameLayout(c21345318Ym.LIZ))) != null) {
                if (c18ya == null) {
                    SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "SplashAdImageMaterialManager", "背景层数据为空", 0L, 4, null);
                } else {
                    final AnonymousClass0425 anonymousClass0425LIZ = new C21345618Yp(null).LIZ(c21345318Ym.LIZ, c18ya);
                    if (anonymousClass0425LIZ == null) {
                        SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "SplashAdImageMaterialManager", "背景层加载失败", 0L, 4, null);
                    } else {
                        if (bitmap != null) {
                            ImageView imageView = new ImageView(c21345318Ym.LIZ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, -1));
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            imageView.setImageBitmap(bitmap);
                            frameLayout.addView(imageView);
                            C18X9 c18x9 = C18WZ.LJJIZ;
                            if (c18x9 == null || !((C1CIH) c18x9).LIZ(imageView)) {
                                frameLayout.addView(anonymousClass0425LIZ);
                            }
                        } else {
                            if (!c21342218XhLJJJIL.LJIIIIZZ) {
                                str2 = c21342218XhLJJJIL.LJ;
                                Intrinsics.checkNotNullExpressionValue(str2, "imageInfo.secretKey");
                                strLJIILJJIL2 = C21342318Xi.LJIILLIIL(c21342218XhLJJJIL);
                            } else {
                                if (!c21342218XhLJJJIL.LIZJ()) {
                                    strLJIILJJIL2 = null;
                                } else {
                                    strLJIILJJIL2 = C21342318Xi.LJIILJJIL(c21342218XhLJJJIL.LJFF);
                                }
                                str2 = "";
                            }
                            if (strLJIILJJIL2 != null && strLJIILJJIL2.length() != 0) {
                                AdImageParams adImageParams2 = new AdImageParams();
                                adImageParams2.LIZJ = new File(strLJIILJJIL2);
                                adImageParams2.LJFF = str2;
                                if (zLJJJJIZL) {
                                    adImageParams2.LJI = 0;
                                }
                                C21348218Zp c21348218Zp2 = new C21348218Zp(c21345318Ym.LIZ);
                                ImageView imageViewLIZ = c21348218Zp2.LIZ(null);
                                C18X9 c18x92 = C18WZ.LJJIZ;
                                if (c18x92 != null) {
                                    zLIZ = ((C1CIH) c18x92).LIZ(imageViewLIZ);
                                } else {
                                    zLIZ = false;
                                }
                                frameLayout.addView(imageViewLIZ);
                                c21348218Zp2.LIZIZ(new InterfaceC21372118dg() { // from class: X.18Yk
                                    @Override // X.InterfaceC21372118dg
                                    public final void LIZ() {
                                    }

                                    @Override // X.InterfaceC21372118dg
                                    public final void LIZIZ() {
                                    }

                                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                                    public final void onSuccess(AdImageInfo imageInfo) {
                                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                                    }

                                    @Override // X.InterfaceC21372118dg
                                    public final void LIZLLL() {
                                        if (!zLIZ) {
                                            frameLayout.addView(anonymousClass0425LIZ);
                                        }
                                    }

                                    @Override // X.InterfaceC21372118dg
                                    public final void LIZJ(InterfaceC21355618b1 animatable) {
                                        Intrinsics.checkNotNullParameter(animatable, "animatable");
                                    }

                                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                                    public final void onFailed(String str9, Throwable th) {
                                        SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "SplashAdImageMaterialManager", "双素材场景，底部gif素材加载失败", 0L, 4, null);
                                    }
                                }, adImageParams2);
                            } else {
                                SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "SplashAdImageMaterialManager", "gif广告素材加载失败", 0L, 4, null);
                            }
                        }
                        z = true;
                    }
                }
            } else {
                SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "SplashAdImageMaterialManager", "背景层容器加载失败", 0L, 4, null);
            }
            z = false;
        } else {
            z = false;
        }
        this.LJFF = z;
        if (splashAd.LJJJJJ() && splashAd.LJJJ() != 1) {
            this.LIZ.LJII(splashAd.LJJIZ(), true);
            if (this.LJFF) {
                new C21544219Cz(0).LIZJ((View) this.LJII.getValue(), true);
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageSplashAdMaterialViewHolder(Context mContext, C18YX materialViewObserver) {
        super(materialViewObserver);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(materialViewObserver, "materialViewObserver");
        this.LIZJ = mContext;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 52));
    }
}
