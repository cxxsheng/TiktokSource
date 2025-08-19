package kotlin.jvm.internal;

import X.C1684710tpi;
import X.C1692980u33;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.lvideoIaa.LandscapeLVideoAdsPaymentBlockPresenter;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsBlurCoverPresenter;
import com.ss.android.ugc.aweme.payment.util.AdsPaymentUIUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes28.dex */
public class ALambdaS6S0203000_33 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0203000_33 aLambdaS6S0203000_33, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        ((Number) obj2).intValue();
        if (bitmap == null) {
            bitmap = (Bitmap) aLambdaS6S0203000_33.l0;
        }
        FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter = (FeedLVideoAdsBlurCoverPresenter) aLambdaS6S0203000_33.l1;
        int i = aLambdaS6S0203000_33.i4;
        int i2 = aLambdaS6S0203000_33.i3;
        int i3 = aLambdaS6S0203000_33.i2;
        feedLVideoAdsBlurCoverPresenter.getClass();
        AdsPaymentUIUtils.LIZJ(UGFileUtilsKt.getContext(), bitmap, i, i2, new ALambdaS133S0101000_33(feedLVideoAdsBlurCoverPresenter, i3, 15));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0203000_33 aLambdaS6S0203000_33, Object obj, Object obj2) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = (Bitmap) obj;
        ((Number) obj2).intValue();
        LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter = (LandscapeLVideoAdsPaymentBlockPresenter) aLambdaS6S0203000_33.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bitmap is ");
        sb.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        sb.append(", retryTime=");
        sb.append(aLambdaS6S0203000_33.i2);
        landscapeLVideoAdsPaymentBlockPresenter.LLLIZZ(StringBuilderCache.release(sb));
        LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter2 = (LandscapeLVideoAdsPaymentBlockPresenter) aLambdaS6S0203000_33.l1;
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(aLambdaS6S0203000_33.i4, aLambdaS6S0203000_33.i3, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        }
        int i = aLambdaS6S0203000_33.i4;
        int i2 = aLambdaS6S0203000_33.i3;
        C1684710tpi c1684710tpi = (C1684710tpi) aLambdaS6S0203000_33.l0;
        int i3 = aLambdaS6S0203000_33.i2;
        landscapeLVideoAdsPaymentBlockPresenter2.getClass();
        C1692980u33.LIZIZ.LIZ(UGFileUtilsKt.getContext(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, i, i2, new ALambdaS3S0203000_33(landscapeLVideoAdsPaymentBlockPresenter2, i3, c1684710tpi, i, i2, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0203000_33(Bitmap bitmap, FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter, int i, int i2, int i3, int i4) {
        super(2);
        this.$t = i4;
        this.l0 = bitmap;
        this.l1 = feedLVideoAdsBlurCoverPresenter;
        this.i4 = i;
        this.i3 = i2;
        this.i2 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0203000_33(LandscapeLVideoAdsPaymentBlockPresenter landscapeLVideoAdsPaymentBlockPresenter, int i, int i2, int i3, C1684710tpi c1684710tpi, int i4) {
        super(2);
        this.$t = i4;
        this.l1 = landscapeLVideoAdsPaymentBlockPresenter;
        this.i2 = i;
        this.i4 = i2;
        this.i3 = i3;
        this.l0 = c1684710tpi;
    }
}
