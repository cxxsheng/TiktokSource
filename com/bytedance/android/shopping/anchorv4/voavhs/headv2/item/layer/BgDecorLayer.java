package com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer;

import X.C332600Cu7;
import X.C334350Cww;
import X.C336620D1l;
import X.C357840Dtj;
import X.InterfaceC330420Cqb;
import X.InterfaceC330490Cqi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.BgDecorLayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BgDecorLayer {
    public static final Rect LJIIJ = new Rect();
    public static final Rect LJIIJJI = new Rect();
    public static final Lazy<Paint> LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(334));
    public final InterfaceC330420Cqb LIZ;
    public final View LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public HeaderContentModel LJ;
    public Integer LJFF;
    public Bitmap LJI;
    public Bitmap LJII;
    public float LJIIIIZZ;
    public CloseableReference<Bitmap> LJIIIZ;

    public final int LIZIZ() {
        int iIntValue;
        Integer bottomHeight;
        AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZ.rS();
        if (anchorV4HeadV2VORS != null && (bottomHeight = anchorV4HeadV2VORS.getBottomHeight()) != null) {
            iIntValue = bottomHeight.intValue();
        } else {
            iIntValue = 12;
        }
        return C357840Dtj.LIZ(Integer.valueOf(iIntValue));
    }

    public final boolean LIZJ() {
        Integer num;
        HeaderMediaModel media;
        HeaderContentModel headerContentModel = this.LJ;
        VideoModel video = null;
        if (headerContentModel != null && (media = headerContentModel.getMedia()) != null) {
            video = media.getVideo();
        }
        if (video != null) {
            return true;
        }
        if (this.LIZ.me() == 1 && (num = this.LJFF) != null && num.intValue() == 0) {
            return true;
        }
        HeaderContentModel headerContentModel2 = this.LJ;
        if ((headerContentModel2 != null && headerContentModel2.getMultiPreview() != null) || this.LIZJ) {
            return true;
        }
        return false;
    }

    public final Bitmap LIZ(Bitmap bitmap) {
        int iLIZIZ = (int) (LIZIZ() / 4.0f);
        int width = (int) (this.LIZIZ.getWidth() / 4.0f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, iLIZIZ, Bitmap.Config.RGB_565);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.scale(1.0f, -1.0f);
        canvas.translate(0.0f, -iLIZIZ);
        Rect rect = LJIIJ;
        rect.set(0, bitmap.getHeight() - ((int) ((bitmap.getWidth() * iLIZIZ) / width)), bitmap.getWidth(), bitmap.getHeight());
        Rect rect2 = LJIIJJI;
        rect2.set(0, 0, width, iLIZIZ);
        canvas.drawBitmap(bitmap, rect, rect2, (Paint) null);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final void LIZLLL(Canvas canvas) {
        Bitmap bitmap;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        HeaderContentModel headerContentModel;
        HeaderContentModel headerContentModel2;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LIZIZ.getWidth() <= 0) {
            return;
        }
        CloseableReference<Bitmap> closeableReference = this.LJIIIZ;
        if (closeableReference != null) {
            bitmap = closeableReference.get();
        } else {
            bitmap = null;
        }
        if (bitmap != null && (!bitmap.isRecycled())) {
            if (LIZJ()) {
                C336620D1l c336620D1lHL = this.LIZ.HL();
                int width = this.LIZIZ.getWidth();
                int height = this.LIZIZ.getHeight() + C332600Cu7.LIZ() + LIZIZ();
                ViewGroup.LayoutParams layoutParams = this.LIZIZ.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    i3 = marginLayoutParams3.topMargin;
                } else {
                    i3 = 0;
                }
                this.LJI = c336620D1lHL.LIZ(bitmap, width, i3 + height, 1.0f, 1728053247, null);
            } else {
                this.LJI = this.LIZ.HL().LIZ(bitmap, ScreenUtils.getScreenWidth(this.LIZ.getContext()), C332600Cu7.LIZ(), 1.0f, 1728053247, new C334350Cww(0, 0, 0, bitmap.getHeight() - C332600Cu7.LIZ()));
            }
            if (!LIZJ()) {
                try {
                    this.LJII = LIZ(bitmap);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.lay1.BgDecorLayer", "prepareBitmap", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        CloseableReference<Bitmap> closeableReference2 = this.LJIIIZ;
        if (closeableReference2 != null) {
            closeableReference2.close();
        }
        this.LJIIIZ = null;
        if (!this.LIZLLL && (this.LIZJ || (((headerContentModel = this.LJ) != null && headerContentModel.getMultiPreview() != null) || ((headerContentModel2 = this.LJ) != null && headerContentModel2.getMedia() != null)))) {
            Bitmap bitmap2 = this.LJII;
            if (bitmap2 != null) {
                Rect rect = LJIIJ;
                rect.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
                Rect rect2 = LJIIJJI;
                rect2.set(0, this.LIZIZ.getHeight(), this.LIZIZ.getWidth(), this.LIZIZ.getHeight() + LIZIZ());
                canvas.drawBitmap(bitmap2, rect, rect2, (Paint) null);
            }
            canvas.save();
            canvas.translate(0.0f, this.LJIIIIZZ);
            if (LIZJ()) {
                Bitmap bitmap3 = this.LJI;
                if (bitmap3 != null) {
                    Rect rect3 = LJIIJ;
                    rect3.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
                    Rect rect4 = LJIIJJI;
                    int i4 = -C332600Cu7.LIZ();
                    ViewGroup.LayoutParams layoutParams2 = this.LIZIZ.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        i2 = marginLayoutParams2.topMargin;
                    } else {
                        i2 = 0;
                    }
                    rect4.set(0, i4 - i2, this.LIZIZ.getWidth(), this.LIZIZ.getHeight() + LIZIZ());
                    canvas.drawBitmap(bitmap3, rect3, rect4, (Paint) null);
                }
            } else {
                Bitmap bitmap4 = this.LJI;
                if (bitmap4 != null) {
                    Rect rect5 = LJIIJ;
                    rect5.set(0, 0, bitmap4.getWidth(), bitmap4.getHeight());
                    Rect rect6 = LJIIJJI;
                    rect6.set(0, -C332600Cu7.LIZ(), this.LIZIZ.getWidth(), 0);
                    canvas.drawBitmap(bitmap4, rect5, rect6, (Paint) null);
                }
            }
            canvas.restore();
            return;
        }
        Rect rect7 = LJIIJJI;
        int i5 = -C332600Cu7.LIZ();
        ViewGroup.LayoutParams layoutParams3 = this.LIZIZ.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            i = marginLayoutParams.topMargin;
        } else {
            i = 0;
        }
        rect7.set(0, i5 - i, this.LIZIZ.getWidth(), this.LIZIZ.getHeight() + LIZIZ());
        canvas.drawRect(rect7, LJIIL.getValue());
    }

    public BgDecorLayer(InterfaceC330420Cqb headAbility, View hostView, boolean z, boolean z2, int i) {
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.LIZ = headAbility;
        this.LIZIZ = hostView;
        this.LIZJ = z;
        this.LIZLLL = z2;
        headAbility.r7().LJIILLIIL(new InterfaceC330490Cqi() { // from class: X.0Crs
            @Override // X.InterfaceC330490Cqi
            public final void LIZLLL(boolean z3) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJ(int i2, boolean z3) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJFF(float f) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJI(boolean z3) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIIJ(boolean z3) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIILJJIL() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIILL() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJ() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJI(int i2, Boolean bool) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJJ(String str) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJJLI() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJ() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJI(int i2) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJIFFI(boolean z3) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJIJL(int i2) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onPageSelected(int i2) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onPause() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onResume() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onDestroy() {
                BgDecorLayer bgDecorLayer = this.a;
                CloseableReference<Bitmap> closeableReference = bgDecorLayer.LJIIIZ;
                if (closeableReference != null) {
                    closeableReference.close();
                }
                bgDecorLayer.LJIIIZ = null;
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIIZILJ(int i2, ImageInfo imageInfo, boolean z3, int i3) {
                CloseableStaticBitmap closeableStaticBitmap;
                Integer num = this.a.LJFF;
                if (((num != null && i2 == num.intValue()) || (this.a.LIZJ && i2 == 0)) && ViewCompat.isAttachedToWindow(this.a.LIZIZ) && i3 <= 0) {
                    BgDecorLayer bgDecorLayer = this.a;
                    CloseableReference<Bitmap> closeableReferenceCloneUnderlyingBitmapReference = null;
                    if ((imageInfo instanceof CloseableStaticBitmap) && (closeableStaticBitmap = (CloseableStaticBitmap) imageInfo) != null) {
                        closeableReferenceCloneUnderlyingBitmapReference = closeableStaticBitmap.cloneUnderlyingBitmapReference();
                    }
                    bgDecorLayer.LJIIIZ = closeableReferenceCloneUnderlyingBitmapReference;
                    this.a.LIZIZ.invalidate();
                }
            }
        });
    }
}
