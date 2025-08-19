package kotlin.jvm.internal;

import X.C1354070lEQ;
import X.C1659250tAe;
import X.C1659340tAn;
import X.C1682310tlq;
import X.C1682330tls;
import X.C1972707hK;
import Y.ACallableS406S0100000_19;
import Y.AConsumerS120S0100000_33;
import Y.AOSubscribeS91S0101000_33;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ug.Log;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.ResizeVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.StickerVHPresenter;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.AbsAggregatedRepo;
import com.ss.android.ugc.aweme.aggregation.repository.InfiniteMixFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.MixFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.PlayletFeedRepository;
import com.ss.android.ugc.aweme.aggregation.repository.StoryFeedPagedRepo;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.closefriends.aggregation.model.MomentAggregationRepo;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsBlurCoverPresenter;
import com.ss.android.ugc.aweme.payment.util.AdsPaymentUIUtils;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayFailDetail;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.playlet.related.RelatedSeriesFlow;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFIdStruct;
import com.ss.ugc.aweme.CFStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS133S0101000_33 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(int i, ResizeVHPresenter resizeVHPresenter, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = resizeVHPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(int i, SeriesFlowVM seriesFlowVM, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = seriesFlowVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(int i, RelatedSeriesFlow relatedSeriesFlow, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = relatedSeriesFlow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(C1659250tAe c1659250tAe, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1659250tAe;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(StickerVHPresenter stickerVHPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = stickerVHPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0101000_33(AbsAggregatedRepo absAggregatedRepo, AbsAggregatedRepo<T> absAggregatedRepo2, int i) {
        super(1);
        this.$t = i;
        this.l0 = absAggregatedRepo;
        this.i1 = absAggregatedRepo2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(MixFeedRepository mixFeedRepository, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = mixFeedRepository;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0101000_33(ObservableEmitter observableEmitter, ObservableEmitter<C1682330tls> observableEmitter2, int i) {
        super(1);
        this.$t = i;
        this.l0 = observableEmitter;
        this.i1 = observableEmitter2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ResizeVHPresenter) aLambdaS133S0101000_33.l0).LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        boolean z;
        C1682330tls it = (C1682330tls) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Map) aLambdaS133S0101000_33.l0).size() >= aLambdaS133S0101000_33.i1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter = (FeedLVideoAdsBlurCoverPresenter) aLambdaS133S0101000_33.l0;
            MapModeKtxKt.runOnUiThread(feedLVideoAdsBlurCoverPresenter, 200L, new ALambdaS177S0101000_33(feedLVideoAdsBlurCoverPresenter, aLambdaS133S0101000_33.i1, 4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.create(new AOSubscribeS91S0101000_33((AbsAggregatedRepo) aLambdaS133S0101000_33.l0, aLambdaS133S0101000_33.i1, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.create(new AOSubscribeS91S0101000_33((InfiniteMixFeedRepository) aLambdaS133S0101000_33.l0, aLambdaS133S0101000_33.i1, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.create(new AOSubscribeS91S0101000_33((MixFeedRepository) aLambdaS133S0101000_33.l0, aLambdaS133S0101000_33.i1, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.create(new AOSubscribeS91S0101000_33((PlayletFeedRepository) aLambdaS133S0101000_33.l0, aLambdaS133S0101000_33.i1, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        ((StickerVHPresenter) aLambdaS133S0101000_33.l0).LJIILIIL();
        ((StickerVHPresenter) aLambdaS133S0101000_33.l0).LJIIJ();
        ((StickerVHPresenter) aLambdaS133S0101000_33.l0).LJIIIZ();
        StickerVHPresenter stickerVHPresenter = (StickerVHPresenter) aLambdaS133S0101000_33.l0;
        if (stickerVHPresenter.x) {
            stickerVHPresenter.LJI().i.LJI(Integer.valueOf(aLambdaS133S0101000_33.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        ((StoryFeedPagedRepo) aLambdaS133S0101000_33.l0).LJIIZILJ(aLambdaS133S0101000_33.i1).subscribeOn(Schedulers.io()).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(44), 25), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(172), 25));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        ScaleType scaleType;
        int i;
        int i2;
        LightenImageRequestBuilder builder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        ImageUrlStruct imageUrlStruct = (ImageUrlStruct) ((ArrayList) ((C1659340tAn) aLambdaS133S0101000_33.l0).i.a).get(aLambdaS133S0101000_33.i1);
        ScaleType scaleType2 = ScaleType.CENTER_CROP;
        if (imageUrlStruct != null && (i2 = imageUrlStruct.height) > 0 && imageUrlStruct.width / i2 > 0.5625f) {
            scaleType = ScaleType.FIT_CENTER;
        } else {
            scaleType = scaleType2;
        }
        builder.actualImageScaleType(scaleType);
        ImageUrlStruct imageUrlStruct2 = (ImageUrlStruct) ((ArrayList) ((C1659340tAn) aLambdaS133S0101000_33.l0).i.a).get(aLambdaS133S0101000_33.i1);
        if (imageUrlStruct2 != null && (i = imageUrlStruct2.height) > 0 && imageUrlStruct2.width / i > 0.5625f) {
            scaleType2 = ScaleType.FIT_CENTER;
        }
        builder.LJIILL = R.drawable.__res_0x7f081463;
        builder.LJIJ = scaleType2;
        return builder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        ScaleType scaleType;
        int i;
        int i2;
        LightenImageRequestBuilder builder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        ImageUrlStruct imageUrlStruct = (ImageUrlStruct) ((ArrayList) ((C1659250tAe) aLambdaS133S0101000_33.l0).i.a).get(aLambdaS133S0101000_33.i1);
        ScaleType scaleType2 = ScaleType.CENTER_CROP;
        if (imageUrlStruct != null && (i2 = imageUrlStruct.height) > 0 && imageUrlStruct.width / i2 > 0.5625f) {
            scaleType = ScaleType.FIT_CENTER;
        } else {
            scaleType = scaleType2;
        }
        builder.actualImageScaleType(scaleType);
        ImageUrlStruct imageUrlStruct2 = (ImageUrlStruct) ((ArrayList) ((C1659250tAe) aLambdaS133S0101000_33.l0).i.a).get(aLambdaS133S0101000_33.i1);
        if (imageUrlStruct2 != null && (i = imageUrlStruct2.height) > 0 && imageUrlStruct2.width / i > 0.5625f) {
            scaleType2 = ScaleType.FIT_CENTER;
        }
        builder.LJIILL = R.drawable.__res_0x7f081463;
        builder.LJIJ = scaleType2;
        return builder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
        FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter = (FeedLVideoAdsBlurCoverPresenter) aLambdaS133S0101000_33.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBlurBg, retryTimes=");
        sb.append(aLambdaS133S0101000_33.i1);
        sb.append(' ');
        sb.append(((FeedLVideoAdsBlurCoverPresenter) aLambdaS133S0101000_33.l0).F);
        feedLVideoAdsBlurCoverPresenter.LJJJJLI(StringBuilderCache.release(sb));
        FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter2 = (FeedLVideoAdsBlurCoverPresenter) aLambdaS133S0101000_33.l0;
        if (feedLVideoAdsBlurCoverPresenter2.F) {
            SmartImageView smartImageView = feedLVideoAdsBlurCoverPresenter2.E;
            if (smartImageView != null) {
                smartImageView.setBackground(bitmapDrawable);
            }
            SmartImageView smartImageView2 = ((FeedLVideoAdsBlurCoverPresenter) aLambdaS133S0101000_33.l0).E;
            if (smartImageView2 != null) {
                smartImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            SmartImageView smartImageView3 = ((FeedLVideoAdsBlurCoverPresenter) aLambdaS133S0101000_33.l0).E;
            if (smartImageView3 != null) {
                ViewExtensionsKt.LJIIIIZZ(smartImageView3);
            }
            if (bitmapDrawable != null) {
                bitmap = bitmapDrawable.getBitmap();
            } else {
                bitmap = null;
            }
            AdsPaymentUIUtils.LIZ(new ALambdaS133S0101000_33((FeedLVideoAdsBlurCoverPresenter) aLambdaS133S0101000_33.l0, aLambdaS133S0101000_33.i1, 14), bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        String imprId;
        PlayletList it = (PlayletList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LogPbBean logPbBean = it.logPb;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        C1972707hK.LIZ.LJII(it.logPb, imprId);
        List<Aweme> list = it.awemeList;
        if (list != null) {
            RelatedSeriesFlow relatedSeriesFlow = (RelatedSeriesFlow) aLambdaS133S0101000_33.l0;
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj2;
                aweme.setRequestId(imprId);
                IRequestIdService iRequestIdService = (IRequestIdService) relatedSeriesFlow.x.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append("56");
                iRequestIdService.LIZJ(i, StringBuilderCache.release(sb), imprId);
                i = i2;
            }
        }
        if (aLambdaS133S0101000_33.i1 == 2) {
            ((RelatedSeriesFlow) aLambdaS133S0101000_33.l0).z = it.cursor;
            return it;
        }
        ((RelatedSeriesFlow) aLambdaS133S0101000_33.l0).y = it.minCursor;
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StoryStruct storyStruct = (StoryStruct) ArraysKt___ArraysKt.getOrNull(((StoryFeedPagedRepo) aLambdaS133S0101000_33.l0).LJIIIIZZ, aLambdaS133S0101000_33.i1);
        if (storyStruct != null) {
            return Observable.fromCallable(new ACallableS406S0100000_19(storyStruct, 14)).doOnNext(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33((StoryFeedPagedRepo) aLambdaS133S0101000_33.l0, 137), 25));
        }
        return ((StoryFeedPagedRepo) aLambdaS133S0101000_33.l0).LJIILL(aLambdaS133S0101000_33.i1);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f3 A[LOOP:0: B:10:0x0018->B:45:0x00f3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x005c A[EDGE_INSN: B:50:0x005c->B:20:0x005c BREAK  A[LOOP:0: B:10:0x0018->B:45:0x00f3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce A[EDGE_INSN: B:52:0x00ce->B:38:0x00ce BREAK  A[LOOP:2: B:33:0x00b6->B:54:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS133S0101000_33 r13, java.lang.Object r14) {
        /*
            java.util.List r14 = (java.util.List) r14
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L12
            java.lang.Object r0 = r13.l0
            io.reactivex.ObservableEmitter r0 = (io.reactivex.ObservableEmitter) r0
            r0.onComplete()
        Lf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L12:
            int r0 = r13.i1
            if (r0 < 0) goto L5c
            r12 = 0
            r3 = 0
        L18:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r14, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r14.iterator()
        L2a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r0 = r1.next()
            X.0tls r0 = (X.C1682330tls) r0
            java.util.List<X.0tlq> r0 = r0.LIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            r2.add(r0)
            goto L2a
        L40:
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager r0 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZ
            java.util.List r11 = kotlin.collections.CollectionsKt.filterNotNull(r2)
            boolean r0 = r11.isEmpty()
            r2 = 0
            r5 = 1
            if (r0 != 0) goto L5c
            int r0 = r11.size()
            if (r0 != r5) goto L64
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r11)
            X.0tlq r4 = (X.C1682310tlq) r4
            if (r4 != 0) goto L9d
        L5c:
            java.lang.Object r0 = r13.l0
            io.reactivex.ObservableEmitter r0 = (io.reactivex.ObservableEmitter) r0
            r0.onComplete()
            goto Lf
        L64:
            java.util.Iterator r8 = r11.iterator()
            r9 = 0
            r0 = 0
        L6c:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L7c
            java.lang.Object r4 = r8.next()
            X.0tlq r4 = (X.C1682310tlq) r4
            double r6 = r4.LIZIZ
            double r0 = r0 + r6
            goto L6c
        L7c:
            int r4 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r4 <= 0) goto L5c
            kotlin.random.Random$Default r4 = kotlin.random.Random.Default
            double r7 = r4.nextDouble(r0)
            java.util.Iterator r6 = r11.iterator()
        L8a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r4 = r6.next()
            X.0tlq r4 = (X.C1682310tlq) r4
            double r0 = r4.LIZIZ
            double r9 = r9 + r0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 >= 0) goto L8a
        L9d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pk winner Id = "
            r1.append(r0)
            java.lang.String r0 = r4.LIZJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            java.util.Iterator r7 = r14.iterator()
        Lb6:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r6 = r7.next()
            r0 = r6
            X.0tls r0 = (X.C1682330tls) r0
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = r4.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb6
            r2 = r6
        Lce:
            X.0tls r2 = (X.C1682330tls) r2
            if (r2 == 0) goto Ld9
            java.util.List<X.0tlq> r0 = r2.LIZ
            if (r0 == 0) goto Ld9
            r0.remove(r4)
        Ld9:
            X.0tls r2 = new X.0tls
            X.0tlq[] r0 = new X.C1682310tlq[r5]
            r0[r12] = r4
            java.util.List r1 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            java.lang.String r0 = r4.LIZJ
            r2.<init>(r1, r0)
            java.lang.Object r0 = r13.l0
            io.reactivex.ObservableEmitter r0 = (io.reactivex.ObservableEmitter) r0
            r0.onNext(r2)
            int r0 = r13.i1
            if (r3 == r0) goto L5c
            int r3 = r3 + 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS133S0101000_33.invoke$11(kotlin.jvm.internal.ALambdaS133S0101000_33, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        String aid = null;
        if (((AbsChargeFeedComponent) aLambdaS133S0101000_33.l0).a.feedPlayerContext().LJIJJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startCheckPlaying, playing, aid=");
            Aweme currentAweme = ((AbsChargeFeedComponent) aLambdaS133S0101000_33.l0).getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            }
            sb.append(aid);
            sb.append(", checkTime=");
            sb.append(aLambdaS133S0101000_33.i1);
            ALog.i("AbsChargeFeedComponent", StringBuilderCache.release(sb));
            ((AbsChargeFeedComponent) aLambdaS133S0101000_33.l0).LJLIL(1, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("first_frame_method", "check_playing")));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startCheckPlaying, not playing, aid=");
            Aweme currentAweme2 = ((AbsChargeFeedComponent) aLambdaS133S0101000_33.l0).getCurrentAweme();
            if (currentAweme2 != null) {
                aid = currentAweme2.getAid();
            }
            sb2.append(aid);
            sb2.append(", checkTime=");
            sb2.append(aLambdaS133S0101000_33.i1);
            ALog.i("AbsChargeFeedComponent", StringBuilderCache.release(sb2));
            ((AbsChargeFeedComponent) aLambdaS133S0101000_33.l0).LLILLIZIL(aLambdaS133S0101000_33.i1 - 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        String imprId;
        PlayletList it = (PlayletList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS133S0101000_33.i1 == 2) {
            ((SeriesFlowVM) aLambdaS133S0101000_33.l0).z = it.cursor;
        } else {
            ((SeriesFlowVM) aLambdaS133S0101000_33.l0).getClass();
        }
        List<Aweme> list = it.awemeList;
        if (list != null) {
            SeriesFlowVM seriesFlowVM = (SeriesFlowVM) aLambdaS133S0101000_33.l0;
            for (Aweme aweme : list) {
                aweme.setFromAweme((Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) seriesFlowVM.nl1()));
                List<Aweme> list2 = seriesFlowVM.f11640J;
                Intrinsics.checkNotNull(aweme);
                ((ArrayList) list2).add(aweme);
            }
        }
        List<Aweme> list3 = it.awemeList;
        if (list3 != null && list3.isEmpty()) {
            SeriesFlowVM seriesFlowVM2 = (SeriesFlowVM) aLambdaS133S0101000_33.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PlayletVideoAutoPlayFailDetail.AWEME_LIST_IS_EMPTY.getType());
            sb.append(", impr_id: ");
            LogPbBean logPbBean = it.logPb;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            sb.append(imprId);
            seriesFlowVM2.L = StringBuilderCache.release(sb);
            ((SeriesFlowVM) aLambdaS133S0101000_33.l0).M.postValue(Boolean.FALSE);
            return it;
        }
        ((SeriesFlowVM) aLambdaS133S0101000_33.l0).M.postValue(Boolean.TRUE);
        return it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS133S0101000_33 aLambdaS133S0101000_33, Object obj) {
        int size;
        String aid;
        String aid2;
        Aweme[] awemeArr;
        String aid3;
        Integer numValueOf;
        String authorUid;
        ArrayList arrayList;
        int size2;
        CFGroupStruct cFGroupStruct;
        List<CFStruct> list;
        Object next;
        Integer numValueOf2;
        String aid4;
        Object next2;
        int offset;
        String aid5;
        Object next3;
        int offset2;
        Integer numValueOf3;
        Integer numValueOf4;
        String storyId;
        boolean z;
        StoryIdStruct storyIdStruct;
        StoryIdStruct storyIdStruct2;
        StoryGroupStruct response = (StoryGroupStruct) obj;
        MomentAggregationRepo momentAggregationRepo = (MomentAggregationRepo) aLambdaS133S0101000_33.l0;
        int i = aLambdaS133S0101000_33.i1;
        Intrinsics.checkNotNull(response);
        momentAggregationRepo.getClass();
        momentAggregationRepo.LJIIZILJ(response);
        Intrinsics.checkNotNullParameter(response, "response");
        List<StoryIdStruct> storyIdList = response.getStoryIdList();
        if (storyIdList != null) {
            size = storyIdList.size();
        } else {
            size = 0;
        }
        boolean z2 = true;
        if (size > 0) {
            List<StoryIdStruct> storyIdList2 = response.getStoryIdList();
            if (storyIdList2 != null) {
                numValueOf3 = Integer.valueOf(storyIdList2.size());
            } else {
                numValueOf3 = null;
            }
            List<StoryIdStruct> list2 = momentAggregationRepo.LJIIJJI;
            if (list2 != null) {
                numValueOf4 = Integer.valueOf(list2.size());
            } else {
                numValueOf4 = null;
            }
            if (Intrinsics.areEqual(numValueOf3, numValueOf4)) {
                List<StoryIdStruct> storyIdList3 = response.getStoryIdList();
                if (storyIdList3 != null) {
                    int i2 = 0;
                    for (Object obj2 : storyIdList3) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        StoryIdStruct storyIdStruct3 = (StoryIdStruct) obj2;
                        List<StoryIdStruct> list3 = momentAggregationRepo.LJIIJJI;
                        if (list3 != null && (storyIdStruct2 = (StoryIdStruct) CollectionsKt___CollectionsKt.getOrNull(list3, i2)) != null) {
                            storyId = storyIdStruct2.getStoryId();
                        } else {
                            storyId = null;
                        }
                        boolean zAreEqual = Intrinsics.areEqual(storyId, storyIdStruct3.getStoryId());
                        List<StoryIdStruct> list4 = momentAggregationRepo.LJIIJJI;
                        if (list4 != null && (storyIdStruct = (StoryIdStruct) CollectionsKt___CollectionsKt.getOrNull(list4, i2)) != null && storyIdStruct.getOffset() == storyIdStruct3.getOffset()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!zAreEqual || !z) {
                            break;
                        }
                        i2 = i3;
                    }
                    z2 = false;
                } else {
                    z2 = false;
                }
            }
        }
        List<StoryIdStruct> storyIdList4 = response.getStoryIdList();
        String str = "";
        if (storyIdList4 != null) {
            if (z2) {
                momentAggregationRepo.LJIIJJI = storyIdList4;
                int size3 = storyIdList4.size();
                awemeArr = new Aweme[size3];
                for (int i4 = 0; i4 < size3; i4++) {
                    awemeArr[i4] = null;
                }
                for (Aweme aweme : ArraysKt___ArraysKt.filterNotNull(momentAggregationRepo.LJII)) {
                    Iterator<T> it = storyIdList4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next3 = it.next();
                            if (Intrinsics.areEqual(aweme.getAid(), ((StoryIdStruct) next3).getStoryId())) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    StoryIdStruct storyIdStruct4 = (StoryIdStruct) next3;
                    if (storyIdStruct4 != null && (offset2 = storyIdStruct4.getOffset()) >= 0 && offset2 < size3) {
                        awemeArr[offset2] = aweme;
                    }
                }
            } else {
                awemeArr = momentAggregationRepo.LJII;
            }
            List<StoryStruct> storyList = response.getStoryList();
            if (storyList != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(storyList, 10));
                Iterator<T> it2 = storyList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((StoryStruct) it2.next()).getStory());
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Aweme aweme2 = (Aweme) it3.next();
                    List<StoryIdStruct> list5 = momentAggregationRepo.LJIIJJI;
                    if (list5 != null) {
                        Iterator<T> it4 = list5.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next2 = it4.next();
                                StoryIdStruct storyIdStruct5 = (StoryIdStruct) next2;
                                if (aweme2 != null) {
                                    aid5 = aweme2.getAid();
                                } else {
                                    aid5 = null;
                                }
                                if (Intrinsics.areEqual(aid5, storyIdStruct5.getStoryId())) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        StoryIdStruct storyIdStruct6 = (StoryIdStruct) next2;
                        if (storyIdStruct6 != null && (offset = storyIdStruct6.getOffset()) >= 0 && offset < awemeArr.length) {
                            awemeArr[offset] = AwemeService.LJIJI().LLIIIZ(aweme2);
                        }
                    }
                }
            }
            Intrinsics.checkNotNullParameter(awemeArr, "<set-?>");
            momentAggregationRepo.LJII = awemeArr;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveAggregationMoment in repo: ");
            Aweme aweme3 = momentAggregationRepo.LIZ;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            } else {
                aid3 = null;
            }
            sb.append(aid3);
            sb.append(", count ");
            List<StoryIdStruct> list6 = momentAggregationRepo.LJIIJJI;
            if (list6 != null) {
                numValueOf = Integer.valueOf(list6.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            Log.d("AGGREGATION_CACHE", StringBuilderCache.release(sb));
            CFGroupStruct cFGroupStruct2 = new CFGroupStruct();
            int length = momentAggregationRepo.LJII.length;
            Aweme[] awemeArr2 = new Aweme[length];
            for (int i5 = 0; i5 < length; i5++) {
                awemeArr2[i5] = ArraysKt___ArraysKt.getOrNull(momentAggregationRepo.LJII, i5);
            }
            Aweme aweme4 = momentAggregationRepo.LIZ;
            if (aweme4 == null || (authorUid = aweme4.getAuthorUid()) == null) {
                authorUid = "";
            }
            Aweme aweme5 = C1354070lEQ.LIZ.get(authorUid);
            if (aweme5 != null && (cFGroupStruct = aweme5.cfGroup) != null && (list = cFGroupStruct.cfList) != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it5 = list.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(((CFStruct) it5.next()).cf);
                }
                Iterator it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    Aweme aweme6 = (Aweme) it6.next();
                    List<StoryIdStruct> list7 = momentAggregationRepo.LJIIJJI;
                    if (list7 != null) {
                        Iterator<T> it7 = list7.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                next = it7.next();
                                String storyId2 = ((StoryIdStruct) next).getStoryId();
                                if (aweme6 != null) {
                                    aid4 = aweme6.getAid();
                                } else {
                                    aid4 = null;
                                }
                                if (Intrinsics.areEqual(storyId2, aid4)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        StoryIdStruct storyIdStruct7 = (StoryIdStruct) next;
                        if (storyIdStruct7 != null && (numValueOf2 = Integer.valueOf(storyIdStruct7.getOffset())) != null && numValueOf2.intValue() >= 0 && numValueOf2.intValue() < length && ArraysKt___ArraysKt.getOrNull(awemeArr2, numValueOf2.intValue()) == null) {
                            awemeArr2[numValueOf2.intValue()] = aweme6;
                        }
                    }
                }
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(ArraysKt___ArraysKt.toList(awemeArr2));
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator it8 = listFilterNotNull.iterator();
            while (it8.hasNext()) {
                arrayList4.add(new CFStruct((Aweme) it8.next()));
            }
            cFGroupStruct2.cfList = arrayList4;
            List<StoryIdStruct> list8 = momentAggregationRepo.LJIIJJI;
            if (list8 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
                for (StoryIdStruct storyIdStruct8 : list8) {
                    arrayList.add(new CFIdStruct(storyIdStruct8.getStoryId(), Integer.valueOf(storyIdStruct8.getOffset()), storyIdStruct8.picCount));
                }
            } else {
                arrayList = null;
            }
            cFGroupStruct2.cfIdList = arrayList;
            List<StoryIdStruct> list9 = momentAggregationRepo.LJIIJJI;
            if (list9 != null) {
                size2 = list9.size();
            } else {
                size2 = 0;
            }
            cFGroupStruct2.total = size2;
            Aweme aweme7 = momentAggregationRepo.LIZ;
            if (aweme7 != null) {
                aweme7.cfGroup = cFGroupStruct2;
            }
            C1354070lEQ.LIZ(aweme7);
        }
        if (z2) {
            PublishSubject<Pair<String, Integer>> publishSubject = momentAggregationRepo.LJIIIZ;
            Aweme aweme8 = momentAggregationRepo.LIZ;
            if (aweme8 != null && (aid2 = aweme8.getAid()) != null) {
                str = aid2;
            }
            publishSubject.onNext(TuplesKt.to(str, 0));
        }
        momentAggregationRepo.LJIIJ.onNext(Integer.valueOf(i));
        PublishSubject<Triple<String, Integer, List<Aweme>>> publishSubject2 = momentAggregationRepo.LIZLLL;
        Aweme aweme9 = momentAggregationRepo.LIZ;
        if (aweme9 != null) {
            aid = aweme9.getAid();
        } else {
            aid = null;
        }
        publishSubject2.onNext(new Triple<>(aid, Integer.valueOf(i), CollectionsKt___CollectionsKt.toList(ArraysKt___ArraysKt.filterNotNull(momentAggregationRepo.LJII))));
        ((MomentAggregationRepo) aLambdaS133S0101000_33.l0).LJIILIIL.set(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(MomentAggregationRepo momentAggregationRepo, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = momentAggregationRepo;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(PlayletFeedRepository playletFeedRepository, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = playletFeedRepository;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = feedLVideoAdsBlurCoverPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(C1659340tAn c1659340tAn, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1659340tAn;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(InfiniteMixFeedRepository infiniteMixFeedRepository, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = infiniteMixFeedRepository;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(StoryFeedPagedRepo storyFeedPagedRepo, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = storyFeedPagedRepo;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S0101000_33(Map map, Map<Integer, C1682310tlq> map2, int i) {
        super(1);
        this.$t = i;
        this.l0 = map;
        this.i1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S0101000_33(AbsChargeFeedComponent absChargeFeedComponent, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = absChargeFeedComponent;
        this.i1 = i;
    }
}
