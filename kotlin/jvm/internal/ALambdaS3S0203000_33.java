package kotlin.jvm.internal;

import X.C1684710tpi;
import X.C1692980u33;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS3S0203000_33 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0203000_33 aLambdaS3S0203000_33, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            final LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter = (LandscapeLVideoAdsPaymentBlockPresenter) aLambdaS3S0203000_33.l1;
            final int i = aLambdaS3S0203000_33.i3;
            final C1684710tpi c1684710tpi = (C1684710tpi) aLambdaS3S0203000_33.l0;
            final int i2 = aLambdaS3S0203000_33.i4;
            final int i3 = aLambdaS3S0203000_33.i2;
            MapModeKtxKt.runOnUiThread(landscapeLVideoAdsPaymentBlockPresenter, 200L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter$setBlurBg$1$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[PHI: r1
                  0x0061: PHI (r1v2 com.ss.android.ugc.aweme.base.model.UrlModel) = 
                  (r1v0 com.ss.android.ugc.aweme.base.model.UrlModel)
                  (r1v1 com.ss.android.ugc.aweme.base.model.UrlModel)
                  (r1v4 com.ss.android.ugc.aweme.base.model.UrlModel)
                 binds: [B:24:0x005f, B:19:0x0051, B:15:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    /*
                        r7 = this;
                        int r0 = r2
                        if (r0 <= 0) goto L27
                        com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter r2 = r3
                        X.0tpi r1 = r4
                        int r0 = r0 + (-1)
                        r2.LLLJL(r1, r0)
                    Ld:
                        com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter r2 = r3
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "blur view is not valid, retryTime="
                        r1.append(r0)
                        int r0 = r2
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.LLLIZZ(r0)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L27:
                        if (r0 != 0) goto Ld
                        com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter r6 = r3
                        int r5 = r5
                        int r4 = r6
                        X.0tpi r3 = r4
                        com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r6.w
                        if (r0 == 0) goto Ld
                        com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
                        if (r2 == 0) goto Ld
                        com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
                        if (r0 == 0) goto L47
                        com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getThumbCover()
                        if (r1 != 0) goto L61
                    L47:
                        com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
                        if (r0 == 0) goto L55
                        com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getMediumCover()
                        if (r1 != 0) goto L61
                        if (r2 == 0) goto Ld
                    L55:
                        com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
                        if (r0 == 0) goto Ld
                        com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getCover()
                        if (r1 == 0) goto Ld
                    L61:
                        android.widget.ImageView r0 = r6.y
                        if (r0 == 0) goto Ld
                        X.08hE r0 = X.C2227308hI.LIZ(r1)
                        com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
                        android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
                        r1.bitmapConfig(r0)
                        r1.resize(r5, r4)
                        X.0tli r0 = new X.0tli
                        r0.<init>()
                        r1.loadBitmap(r0)
                        goto Ld
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter$setBlurBg$1$2$1.invoke():java.lang.Object");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0203000_33 aLambdaS3S0203000_33, Object obj) {
        Bitmap bitmap;
        int width;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        View renderView;
        InterfaceC1684120tol interfaceC1684120tolLIZJ2;
        View renderView2;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
        LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter = (LandscapeLVideoAdsPaymentBlockPresenter) aLambdaS3S0203000_33.l1;
        ImageView imageView = landscapeLVideoAdsPaymentBlockPresenter.y;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            InterfaceC1684230tow interfaceC1684230tow = landscapeLVideoAdsPaymentBlockPresenter.h;
            int height = 0;
            if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ2 = interfaceC1684230tow.LIZJ()) != null && (renderView2 = interfaceC1684120tolLIZJ2.getRenderView()) != null) {
                width = renderView2.getWidth();
            } else {
                width = 0;
            }
            layoutParams.width = width + 1;
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            InterfaceC1684230tow interfaceC1684230tow2 = landscapeLVideoAdsPaymentBlockPresenter.h;
            if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) != null && (renderView = interfaceC1684120tolLIZJ.getRenderView()) != null) {
                height = renderView.getHeight();
            }
            layoutParams2.height = height;
            IMExtKt.setLeftMargin(imageView, (imageView.getRootView().getWidth() - imageView.getLayoutParams().width) / 2);
        }
        ImageView imageView2 = ((LandscapeLVideoAdsPaymentBlockPresenter) aLambdaS3S0203000_33.l1).y;
        if (imageView2 != null) {
            imageView2.setBackground(bitmapDrawable);
        }
        ImageView imageView3 = ((LandscapeLVideoAdsPaymentBlockPresenter) aLambdaS3S0203000_33.l1).y;
        if (imageView3 != null) {
            ViewExtensionsKt.LJIIIIZZ(imageView3);
        }
        C1692980u33 c1692980u33 = C1692980u33.LIZIZ;
        if (bitmapDrawable != null) {
            bitmap = bitmapDrawable.getBitmap();
        } else {
            bitmap = null;
        }
        c1692980u33.LIZIZ(new ALambdaS3S0203000_33((LandscapeLVideoAdsPaymentBlockPresenter) aLambdaS3S0203000_33.l1, aLambdaS3S0203000_33.i3, (C1684710tpi) aLambdaS3S0203000_33.l0, aLambdaS3S0203000_33.i4, aLambdaS3S0203000_33.i2, 0), bitmap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0203000_33(LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter, int i, C1684710tpi c1684710tpi, int i2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l1 = landscapeLVideoAdsPaymentBlockPresenter;
        this.i3 = i;
        this.l0 = c1684710tpi;
        this.i4 = i2;
        this.i2 = i3;
    }
}
