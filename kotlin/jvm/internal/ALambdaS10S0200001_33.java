package kotlin.jvm.internal;

import X.C032J;
import X.InterfaceC1678510tfi;
import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.palette.graphics.Palette;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.service.VideoLuminanceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import com.ss.android.ugc.aweme.playlet.model.PlayletInfo;
import com.ss.android.ugc.aweme.playlet.service.PlayletCinemaServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS10S0200001_33 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0200001_33 aLambdaS10S0200001_33, Object obj) {
        Integer numValueOf;
        Integer numValueOf2;
        Bitmap bitmap = (Bitmap) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentPlayLuminance: bitmap =  ");
        sb.append(bitmap);
        sb.append(" , ratio = ");
        sb.append(aLambdaS10S0200001_33.f2);
        sb.append(" , height = ");
        if (bitmap != null) {
            numValueOf = Integer.valueOf(bitmap.getHeight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" width = ");
        if (bitmap != null) {
            numValueOf2 = Integer.valueOf(bitmap.getWidth());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        StringBuilderCache.release(sb);
        final VideoLuminanceService videoLuminanceService = (VideoLuminanceService) aLambdaS10S0200001_33.l1;
        final ALambdaS506S0200000_33 aLambdaS506S0200000_33 = new ALambdaS506S0200000_33(videoLuminanceService, (VideoLuminanceService) aLambdaS10S0200001_33.l0, (Function1<? super Float, Unit>) 6);
        videoLuminanceService.getClass();
        if (bitmap == null) {
            aLambdaS506S0200000_33.invoke(null);
            EnsureManager.ensureNotReachHere("Innovation getLuminance: bitmap be Null");
        } else {
            Palette.from(bitmap).LIZJ(new InterfaceC1678510tfi() { // from class: X.0tfj
                @Override // X.InterfaceC1678510tfi
                public final void LIZ(Palette palette) {
                    Integer numValueOf3;
                    double dLJ;
                    Palette.Swatch dominantSwatch;
                    Palette.Swatch dominantSwatch2;
                    if (palette != null && (dominantSwatch2 = palette.getDominantSwatch()) != null) {
                        numValueOf3 = Integer.valueOf(dominantSwatch2.getRgb());
                    } else {
                        numValueOf3 = null;
                    }
                    videoLuminanceService.getClass();
                    if (numValueOf3 != null) {
                        numValueOf3.intValue();
                        Triple triple = new Triple(Double.valueOf(Color.red(numValueOf3.intValue()) / 255.0d), Double.valueOf(Color.green(numValueOf3.intValue()) / 255.0d), Double.valueOf(Color.blue(numValueOf3.intValue()) / 255.0d));
                        dLJ = (VideoLuminanceService.LJ(((Number) triple.getFirst()).doubleValue()) * 0.2126d) + (VideoLuminanceService.LJ(((Number) triple.getSecond()).doubleValue()) * 0.7152d) + (VideoLuminanceService.LJ(((Number) triple.getThird()).doubleValue()) * 0.0722d);
                    } else {
                        dLJ = 0.0d;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getContrast:  palette?.dominantSwatch = ");
                    if (palette != null) {
                        dominantSwatch = palette.getDominantSwatch();
                    } else {
                        dominantSwatch = null;
                    }
                    sb2.append(dominantSwatch);
                    sb2.append(",\n luminanceVideo = ");
                    sb2.append(dLJ);
                    sb2.append(", ");
                    StringBuilderCache.release(sb2);
                    aLambdaS506S0200000_33.invoke(Float.valueOf((float) dLJ));
                    VideoLuminanceService videoLuminanceService2 = videoLuminanceService;
                    if (videoLuminanceService2.LIZJ) {
                        Bitmap bitmapLJFF = videoLuminanceService2.LJFF();
                        if (bitmapLJFF != null) {
                            bitmapLJFF.recycle();
                        }
                        Bitmap bitmapLJI = videoLuminanceService2.LJI();
                        if (bitmapLJI != null) {
                            bitmapLJI.recycle();
                        }
                        videoLuminanceService2.LIZLLL = null;
                        videoLuminanceService2.LJ = null;
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0200001_33 aLambdaS10S0200001_33, Object obj) {
        PlayletInfo playletInfo = (PlayletInfo) obj;
        if (playletInfo.seriesInfo != null) {
            PlayletCinemaCardFeedStruct playletCinemaCardFeedStruct = new PlayletCinemaCardFeedStruct();
            Aweme aweme = (Aweme) aLambdaS10S0200001_33.l0;
            float f = aLambdaS10S0200001_33.f2;
            playletCinemaCardFeedStruct.cardScene = 2;
            playletCinemaCardFeedStruct.aweme = aweme;
            playletCinemaCardFeedStruct.seriesInfo = playletInfo.seriesInfo;
            playletCinemaCardFeedStruct.isRecentlyWatching = Boolean.TRUE;
            playletCinemaCardFeedStruct.forceResumePlayVideoProgress = f;
            PlayletCinemaServiceImpl playletCinemaServiceImpl = (PlayletCinemaServiceImpl) aLambdaS10S0200001_33.l1;
            if (playletCinemaServiceImpl.LIZIZ) {
                EventBusWrapper.postUseMainThread(new C032J(CollectionsKt__CollectionsKt.mutableListOf(playletCinemaCardFeedStruct), true));
            } else {
                playletCinemaServiceImpl.LIZJ = playletCinemaCardFeedStruct;
            }
        } else {
            ALog.e("PlayletCinemaServiceImpl", "insertRecentlyWatchingSeriesToFirst seriesInfo is null");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0200001_33(PlayletCinemaServiceImpl playletCinemaServiceImpl, Aweme aweme, float f, int i) {
        super(1);
        this.$t = i;
        this.l1 = playletCinemaServiceImpl;
        this.l0 = aweme;
        this.f2 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S0200001_33(VideoLuminanceService videoLuminanceService, VideoLuminanceService videoLuminanceService2, float f, Function1<? super Float, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = videoLuminanceService;
        this.f2 = videoLuminanceService2;
        this.l0 = f;
    }
}
