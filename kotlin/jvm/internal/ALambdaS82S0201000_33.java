package kotlin.jvm.internal;

import X.C1658270t94;
import X.C1658590t9a;
import X.C1682790tmc;
import X.C1684710tpi;
import X.C1692980u33;
import X.C1695730u7U;
import X.C1696040u7z;
import X.C1972707hK;
import X.C197301121g;
import X.C20123013hh;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import X.InterfaceC1678770tg8;
import X.InterfaceC1685040tqF;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.StickerTagPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.subtitle.FeedSubtitlePresenter;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationResponse;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeSuperResolutionExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoPlayerPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeSubtitlePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.BannerTrailerPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.BannerTrailerPresenterV2$tryShowBlurView$1;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.BannerVideoPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.BannerVideoPresenterV2$tryShowBlurView$1;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoPresenterV2$tryShowBlurView$1;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntVideoPlayer;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSubtitlePresenter;
import com.ss.android.ugc.aweme.player.sdk.api.SubTitle;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.SubtitleItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS82S0201000_33;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public class ALambdaS82S0201000_33 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(int i, ViewGroup.LayoutParams layoutParams, View view, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = layoutParams;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(int i, StoryFeedViewModel storyFeedViewModel, Aweme aweme, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = storyFeedViewModel;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(EntVideoPlayer entVideoPlayer, int i, C1684710tpi c1684710tpi, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = entVideoPlayer;
        this.i2 = i;
        this.l0 = c1684710tpi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S0201000_33(Ref.IntRef intRef, Ref.IntRef intRef2, int i, List<String> list) {
        super(1);
        this.$t = list;
        this.l0 = intRef;
        this.i2 = intRef2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S0201000_33(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, int i, SeriesViewModel seriesViewModel) {
        super(1);
        this.$t = seriesViewModel;
        this.l0 = objectRef;
        this.i2 = objectRef2;
        this.l1 = i;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        ((StickerTagPresenter) aLambdaS82S0201000_33.l1).LJIIJ((CommonHorizonStruct) aLambdaS82S0201000_33.l0);
        ((StickerTagPresenter) aLambdaS82S0201000_33.l1).LJIILIIL();
        StickerTagPresenter stickerTagPresenter = (StickerTagPresenter) aLambdaS82S0201000_33.l1;
        if (stickerTagPresenter.v) {
            stickerTagPresenter.LJI().i.LJI(Integer.valueOf(aLambdaS82S0201000_33.i2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        MutableLiveData<Pair<C1684710tpi, Bitmap>> mutableLiveData;
        Bitmap bitmap = (Bitmap) obj;
        RecommendVideoPresenterV2 recommendVideoPresenterV2 = (RecommendVideoPresenterV2) aLambdaS82S0201000_33.l1;
        recommendVideoPresenterV2.f11149t = bitmap;
        HolderRootVM holderRootVM = recommendVideoPresenterV2.p;
        if (holderRootVM != null && (mutableLiveData = holderRootVM.s) != null) {
            mutableLiveData.setValue(new Pair<>((C1684710tpi) aLambdaS82S0201000_33.l0, bitmap));
        }
        int i = aLambdaS82S0201000_33.i2;
        if (i > 0) {
            C1692980u33.LIZIZ.LIZIZ(new ALambdaS82S0201000_33((RecommendVideoPresenterV2) aLambdaS82S0201000_33.l1, (C1684710tpi) aLambdaS82S0201000_33.l0, i, 9), bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        Bitmap bitmap;
        final BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
        C1692980u33 c1692980u33 = C1692980u33.LIZIZ;
        if (bitmapDrawable != null) {
            bitmap = bitmapDrawable.getBitmap();
        } else {
            bitmap = null;
        }
        final EntVideoPlayer entVideoPlayer = (EntVideoPlayer) aLambdaS82S0201000_33.l1;
        final int i = aLambdaS82S0201000_33.i2;
        final C1684710tpi c1684710tpi = (C1684710tpi) aLambdaS82S0201000_33.l0;
        c1692980u33.LIZIZ(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntVideoPlayer$showBlockView$1$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                if (!bool.booleanValue()) {
                    final EntVideoPlayer entVideoPlayer2 = entVideoPlayer;
                    TransmitHandler transmitHandler = entVideoPlayer2.k;
                    final int i2 = i;
                    final C1684710tpi c1684710tpi2 = c1684710tpi;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0tq4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1684120tol interfaceC1684120tolLIZJ;
                            int i3 = i2;
                            if (i3 > 0) {
                                EntVideoPlayer entVideoPlayer3 = entVideoPlayer2;
                                C1684710tpi c1684710tpi3 = c1684710tpi2;
                                int i4 = i3 - 1;
                                C1684220tov c1684220tov = entVideoPlayer3.n;
                                if (c1684220tov != null && (interfaceC1684120tolLIZJ = c1684220tov.LIZJ()) != null) {
                                    interfaceC1684120tolLIZJ.LIZLLL(new ALambdaS82S0201000_33(entVideoPlayer3, i4, c1684710tpi3, 12));
                                }
                            }
                        }
                    }, 200L);
                } else {
                    ImageView imageView = entVideoPlayer.x;
                    if (imageView != null) {
                        imageView.setImageDrawable(bitmapDrawable);
                    }
                    ImageView imageView2 = entVideoPlayer.x;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    ImageView imageView3 = entVideoPlayer.x;
                    if (imageView3 != null) {
                        imageView3.invalidate();
                    }
                }
                return Unit.INSTANCE;
            }
        }, bitmap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        Context context;
        int width;
        Bitmap bitmap = (Bitmap) obj;
        EntVideoPlayer entVideoPlayer = (EntVideoPlayer) aLambdaS82S0201000_33.l1;
        entVideoPlayer.z = true;
        FrameLayout frameLayout = entVideoPlayer.p;
        if (frameLayout != null && (context = frameLayout.getContext()) != null) {
            EntVideoPlayer entVideoPlayer2 = (EntVideoPlayer) aLambdaS82S0201000_33.l1;
            int i = aLambdaS82S0201000_33.i2;
            C1684710tpi c1684710tpi = (C1684710tpi) aLambdaS82S0201000_33.l0;
            C1692980u33 c1692980u33 = C1692980u33.LIZIZ;
            int height = 0;
            if (bitmap != null) {
                width = bitmap.getWidth();
                height = bitmap.getHeight();
            } else {
                width = 0;
            }
            c1692980u33.LIZ(context, bitmap, width, height, new ALambdaS82S0201000_33(entVideoPlayer2, i, c1684710tpi, 11));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        C1682790tmc generalConfig = (C1682790tmc) obj;
        Intrinsics.checkNotNullParameter(generalConfig, "$this$generalConfig");
        generalConfig.LIZLLL = Integer.valueOf(aLambdaS82S0201000_33.i2);
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aLambdaS82S0201000_33.l0;
        if (layoutParams != null) {
            generalConfig.LIZJ = layoutParams;
        }
        View view = (View) aLambdaS82S0201000_33.l1;
        if (view != null) {
            generalConfig.LJ = new ALambdaS941S0100000_4(view, 64);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            final BannerTrailerPresenterV2 bannerTrailerPresenterV2 = (BannerTrailerPresenterV2) aLambdaS82S0201000_33.l1;
            TransmitHandler transmitHandler = bannerTrailerPresenterV2.p;
            final C1684710tpi c1684710tpi = (C1684710tpi) aLambdaS82S0201000_33.l0;
            final int i = aLambdaS82S0201000_33.i2;
            transmitHandler.postDelayed(new Runnable() { // from class: X.0tx5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BannerTrailerPresenterV2 bannerTrailerPresenterV22 = bannerTrailerPresenterV2;
                    bannerTrailerPresenterV22.p.post(new BannerTrailerPresenterV2$tryShowBlurView$1(bannerTrailerPresenterV22, c1684710tpi, i - 1));
                }
            }, 200L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        BannerTrailerPresenterV2 bannerTrailerPresenterV2 = (BannerTrailerPresenterV2) aLambdaS82S0201000_33.l1;
        bannerTrailerPresenterV2.w = bitmap;
        bannerTrailerPresenterV2.j.r.setValue(new Pair<>((C1684710tpi) aLambdaS82S0201000_33.l0, bitmap));
        int i = aLambdaS82S0201000_33.i2;
        if (i > 0) {
            C1692980u33.LIZIZ.LIZIZ(new ALambdaS82S0201000_33((BannerTrailerPresenterV2) aLambdaS82S0201000_33.l1, (C1684710tpi) aLambdaS82S0201000_33.l0, i, 5), bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            final BannerVideoPresenterV2 bannerVideoPresenterV2 = (BannerVideoPresenterV2) aLambdaS82S0201000_33.l1;
            TransmitHandler transmitHandler = bannerVideoPresenterV2.p;
            final C1684710tpi c1684710tpi = (C1684710tpi) aLambdaS82S0201000_33.l0;
            final int i = aLambdaS82S0201000_33.i2;
            transmitHandler.postDelayed(new Runnable() { // from class: X.0tx6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BannerVideoPresenterV2 bannerVideoPresenterV22 = bannerVideoPresenterV2;
                    bannerVideoPresenterV22.p.post(new BannerVideoPresenterV2$tryShowBlurView$1(bannerVideoPresenterV22, c1684710tpi, i - 1));
                }
            }, 200L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        BannerVideoPresenterV2 bannerVideoPresenterV2 = (BannerVideoPresenterV2) aLambdaS82S0201000_33.l1;
        bannerVideoPresenterV2.w = bitmap;
        bannerVideoPresenterV2.j.r.setValue(new Pair<>((C1684710tpi) aLambdaS82S0201000_33.l0, bitmap));
        int i = aLambdaS82S0201000_33.i2;
        if (i > 0) {
            C1692980u33.LIZIZ.LIZIZ(new ALambdaS82S0201000_33((BannerVideoPresenterV2) aLambdaS82S0201000_33.l1, (C1684710tpi) aLambdaS82S0201000_33.l0, i, 7), bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            final RecommendVideoPresenterV2 recommendVideoPresenterV2 = (RecommendVideoPresenterV2) aLambdaS82S0201000_33.l1;
            TransmitHandler transmitHandler = recommendVideoPresenterV2.n;
            final C1684710tpi c1684710tpi = (C1684710tpi) aLambdaS82S0201000_33.l0;
            final int i = aLambdaS82S0201000_33.i2;
            transmitHandler.postDelayed(new Runnable() { // from class: X.0twv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecommendVideoPresenterV2 recommendVideoPresenterV22 = recommendVideoPresenterV2;
                    recommendVideoPresenterV22.n.post(new RecommendVideoPresenterV2$tryShowBlurView$1(recommendVideoPresenterV22, c1684710tpi, i - 1));
                }
            }, 200L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        int i;
        String folderId;
        StoryGroupStruct storyGroup;
        int iIntValue;
        C1658590t9a build = (C1658590t9a) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        int iVq = 0;
        if (aLambdaS82S0201000_33.i2 > 1) {
            StoryFeedViewModel storyFeedViewModel = (StoryFeedViewModel) aLambdaS82S0201000_33.l1;
            Aweme aweme = (Aweme) aLambdaS82S0201000_33.l0;
            if (aweme == null) {
                storyFeedViewModel.getClass();
            } else {
                Integer num = storyFeedViewModel.q.get(aweme.getAid());
                if (num != null) {
                    iIntValue = num.intValue();
                }
                i = iIntValue + 1;
            }
            iIntValue = 0;
            i = iIntValue + 1;
        } else {
            i = 0;
        }
        build.LIZ = i;
        if (aLambdaS82S0201000_33.i2 > 1) {
            iVq = ((StoryFeedViewModel) aLambdaS82S0201000_33.l1).Vq((Aweme) aLambdaS82S0201000_33.l0) + 1;
        }
        build.LIZIZ = iVq;
        Aweme aweme2 = (Aweme) aLambdaS82S0201000_33.l0;
        if (aweme2 != null && (storyGroup = aweme2.getStoryGroup()) != null) {
            folderId = storyGroup.getFolderId();
        } else {
            folderId = null;
        }
        build.LIZJ = folderId;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        List<SubtitleItem> list;
        Object next;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedPlayerContext feedPlayerContext2;
        List<SubtitleItem> list2;
        SubtitleAndTranslationResponse subtitleAndTranslationResponse = (SubtitleAndTranslationResponse) obj;
        if (subtitleAndTranslationResponse.getStatusCode() == 0) {
            ClaInfo claInfo = subtitleAndTranslationResponse.getClaInfo();
            if (claInfo != null && (list = claInfo.list) != null) {
                int i = aLambdaS82S0201000_33.i2;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((SubtitleItem) next).languageId == i) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                SubtitleItem subtitleItem = (SubtitleItem) next;
                if (subtitleItem != null) {
                    Aweme aweme = (Aweme) aLambdaS82S0201000_33.l0;
                    PinchSubtitlePresenter pinchSubtitlePresenter = (PinchSubtitlePresenter) aLambdaS82S0201000_33.l1;
                    ClaInfo claInfo2 = aweme.claInfo;
                    if (claInfo2 != null && (list2 = claInfo2.list) != null) {
                        List<SubtitleItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                        mutableList.add(subtitleItem);
                        claInfo2.list = mutableList;
                    }
                    C1658270t94 c1658270t94 = pinchSubtitlePresenter.b;
                    if (c1658270t94 != null && (interfaceC1659530tB62 = c1658270t94.LJIIZILJ) != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                        feedPlayerContext2.LJJIJIIJIL(true);
                    }
                    C1658270t94 c1658270t942 = pinchSubtitlePresenter.b;
                    if (c1658270t942 != null && (interfaceC1659530tB6 = c1658270t942.LJIIZILJ) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                        feedPlayerContext.LJJIJIIJI(C21629519e6.LIZLLL(subtitleItem), subtitleItem.subId);
                    }
                }
            }
        } else {
            ((PinchSubtitlePresenter) aLambdaS82S0201000_33.l1).k.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        List<SubtitleItem> list;
        Object next;
        List<SubtitleItem> list2;
        SubtitleAndTranslationResponse subtitleAndTranslationResponse = (SubtitleAndTranslationResponse) obj;
        if (subtitleAndTranslationResponse.getStatusCode() == 0) {
            ClaInfo claInfo = subtitleAndTranslationResponse.getClaInfo();
            if (claInfo != null && (list = claInfo.list) != null) {
                int i = aLambdaS82S0201000_33.i2;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((SubtitleItem) next).languageId == i) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                SubtitleItem subtitleItem = (SubtitleItem) next;
                if (subtitleItem != null) {
                    Aweme aweme = (Aweme) aLambdaS82S0201000_33.l0;
                    FeedSubtitlePresenter feedSubtitlePresenter = (FeedSubtitlePresenter) aLambdaS82S0201000_33.l1;
                    ClaInfo claInfo2 = aweme.claInfo;
                    if (claInfo2 != null && (list2 = claInfo2.list) != null) {
                        List<SubtitleItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                        mutableList.add(subtitleItem);
                        claInfo2.list = mutableList;
                    }
                    feedSubtitlePresenter.videoItemParams.mFeedContext.feedPlayerContext().LJJIJIIJIL(true);
                    feedSubtitlePresenter.videoItemParams.mFeedContext.feedPlayerContext().LJJIJIIJI(C21629519e6.LIZLLL(subtitleItem), subtitleItem.subId);
                }
            }
        } else {
            DuxTextView duxTextView = ((FeedSubtitlePresenter) aLambdaS82S0201000_33.l1).b;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        List<SubtitleItem> list;
        Object next;
        List<SubtitleItem> list2;
        SubtitleAndTranslationResponse subtitleAndTranslationResponse = (SubtitleAndTranslationResponse) obj;
        if (subtitleAndTranslationResponse.getStatusCode() == 0) {
            ClaInfo claInfo = subtitleAndTranslationResponse.getClaInfo();
            if (claInfo != null && (list = claInfo.list) != null) {
                int i = aLambdaS82S0201000_33.i2;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((SubtitleItem) next).languageId == i) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                SubtitleItem subtitleItem = (SubtitleItem) next;
                if (subtitleItem != null) {
                    Aweme aweme = (Aweme) aLambdaS82S0201000_33.l0;
                    LandscapeSubtitlePresenter landscapeSubtitlePresenter = (LandscapeSubtitlePresenter) aLambdaS82S0201000_33.l1;
                    ClaInfo claInfo2 = aweme.claInfo;
                    if (claInfo2 != null && (list2 = claInfo2.list) != null) {
                        List<SubtitleItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                        mutableList.add(subtitleItem);
                        claInfo2.list = mutableList;
                    }
                    landscapeSubtitlePresenter.LLLIL(true);
                    landscapeSubtitlePresenter.LLLIILIL(C21629519e6.LIZLLL(subtitleItem), subtitleItem.subId);
                }
            }
        } else {
            ((LandscapeSubtitlePresenter) aLambdaS82S0201000_33.l1).LLLILZJ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        BatchDetailList batchDetailList = (BatchDetailList) obj;
        if (batchDetailList.getItems() != null && (!r0.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            if (PlayletPlayFailedRefreshSettings.LIZ().LIZIZ()) {
                List<Aweme> items = batchDetailList.getItems();
                if (items != null) {
                    for (Aweme aweme : items) {
                        if (PlayletPlayFailedUtils.LIZLLL(aweme, "after_feed_request_check")) {
                            Intrinsics.checkNotNull(aweme);
                            arrayList.add(aweme);
                        }
                    }
                }
            } else {
                List<Aweme> items2 = batchDetailList.getItems();
                if (items2 == null) {
                    items2 = new ArrayList<>();
                }
                arrayList.addAll(items2);
            }
            Iterator it = ((ArrayList) PlayletPlayFailedUtils.LIZLLL).iterator();
            while (it.hasNext()) {
                ((InterfaceC1678770tg8) it.next()).LIZ(arrayList);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Aweme aweme2 = (Aweme) it2.next();
                AwemeService.LJIJI().LJIILJJIL(aweme2, aweme2.getAid());
            }
        }
        int i = ((Ref.IntRef) aLambdaS82S0201000_33.l0).element;
        if (i < aLambdaS82S0201000_33.i2 - 1) {
            PlayletPlayFailedUtils.LJ(i, (List) aLambdaS82S0201000_33.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        String imprId;
        String str;
        PlayletList it = (PlayletList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<Aweme> list = it.awemeList;
        if (list != null) {
            C197301121g.LIZIZ(list, new ALambdaS506S0200000_33((SeriesViewModel) aLambdaS82S0201000_33.l1, (SeriesViewModel) aLambdaS82S0201000_33.l0, (Ref.ObjectRef<String>) 83));
        }
        LogPbBean logPbBean = it.logPb;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        C1972707hK.LIZ.LJII(it.logPb, imprId);
        List<Aweme> list2 = it.awemeList;
        if (list2 != null) {
            SeriesViewModel seriesViewModel = (SeriesViewModel) aLambdaS82S0201000_33.l1;
            int i = 0;
            for (Object obj2 : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj2;
                aweme.setRequestId(imprId);
                IRequestIdService iRequestIdService = (IRequestIdService) seriesViewModel.V0.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append("56");
                iRequestIdService.LIZJ(i, StringBuilderCache.release(sb), imprId);
                i = i2;
            }
        }
        String str2 = (String) ((Ref.ObjectRef) aLambdaS82S0201000_33.l0).element;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        if (aLambdaS82S0201000_33.i2 == 2) {
            SeriesViewModel seriesViewModel2 = (SeriesViewModel) aLambdaS82S0201000_33.l1;
            C1696040u7z c1696040u7z = seriesViewModel2.T2;
            Long l = (Long) ((LinkedHashMap) seriesViewModel2.Q).get(str);
            if (l != null) {
                l.longValue();
            }
            c1696040u7z.getClass();
            if (!TextUtils.isEmpty(str2) && !TextUtils.equals(c1696040u7z.LIZ, str2)) {
                TextUtils.isEmpty(c1696040u7z.LIZ);
            }
            ((SeriesViewModel) aLambdaS82S0201000_33.l1).Q.put(str, Long.valueOf(it.cursor));
            return it;
        }
        ((SeriesViewModel) aLambdaS82S0201000_33.l1).R.put(str, Long.valueOf(it.minCursor));
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS82S0201000_33 aLambdaS82S0201000_33, Object obj) {
        float fFloatValue;
        SubTitle subTitleLJIIJ;
        Pair<Float, Integer> value;
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        C20123013hh c20123013hh = ResolutionSelectExperiment.LIZ;
        if (ResolutionSelectExperiment.LIZLLL(((OVideoPlayerPresenter) aLambdaS82S0201000_33.l1).LLJZ().g1) && ResolutionSelectExperiment.LIZIZ((Aweme) aLambdaS82S0201000_33.l0)) {
            build.LJIIZILJ(OVideoResolutionUtils.LIZIZ());
        }
        build.LJJJJL(aLambdaS82S0201000_33.i2);
        if (!((OVideoPlayerPresenter) aLambdaS82S0201000_33.l1).LLLIL() && (value = ((OVideoPlayerPresenter) aLambdaS82S0201000_33.l1).LLJLLL().d.getValue()) != null) {
            fFloatValue = value.getFirst().floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        build.setSpeed(fFloatValue);
        String str = "landscape_mode";
        build.setTag("landscape_mode");
        build.setSubTag("landscape_feed");
        Aweme aweme = (Aweme) aLambdaS82S0201000_33.l0;
        String str2 = ((OVideoPlayerPresenter) aLambdaS82S0201000_33.l1).LLJZ().g1;
        if (str2 != null) {
            str = str2;
        }
        HashMap<String, Object> mapLJIILL = C1695730u7U.LJIILL(aweme, str);
        OVideoPlayerPresenter oVideoPlayerPresenter = (OVideoPlayerPresenter) aLambdaS82S0201000_33.l1;
        mapLJIILL.put("is_landscape_status", 1);
        LandscapeFeedItem landscapeFeedItem = oVideoPlayerPresenter.u;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem.getPreRelatedItem() != null) {
            mapLJIILL.put("landscape_enter_from", "related_video_page");
        }
        build.LJJIFFI(mapLJIILL);
        if (LandscapeSuperResolutionExperiment.LIZ()) {
            build.LJJIJL(true);
        }
        if (SubtitleAndTranslationExp.LIZIZ() && (subTitleLJIIJ = C21629519e6.LJIIJ((Aweme) aLambdaS82S0201000_33.l0)) != null) {
            build.LJJIJLIJ().LJ = subTitleLJIIJ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(StickerTagPresenter stickerTagPresenter, CommonHorizonStruct commonHorizonStruct, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = stickerTagPresenter;
        this.l0 = commonHorizonStruct;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(OVideoPlayerPresenter oVideoPlayerPresenter, Aweme aweme, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = oVideoPlayerPresenter;
        this.l0 = aweme;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(BannerTrailerPresenterV2 bannerTrailerPresenterV2, C1684710tpi c1684710tpi, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = bannerTrailerPresenterV2;
        this.l0 = c1684710tpi;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(RecommendVideoPresenterV2 recommendVideoPresenterV2, C1684710tpi c1684710tpi, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = recommendVideoPresenterV2;
        this.l0 = c1684710tpi;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(BannerVideoPresenterV2 bannerVideoPresenterV2, C1684710tpi c1684710tpi, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = bannerVideoPresenterV2;
        this.l0 = c1684710tpi;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(FeedSubtitlePresenter feedSubtitlePresenter, int i, Aweme aweme, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = feedSubtitlePresenter;
        this.i2 = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(LandscapeSubtitlePresenter landscapeSubtitlePresenter, int i, Aweme aweme, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = landscapeSubtitlePresenter;
        this.i2 = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0201000_33(PinchSubtitlePresenter pinchSubtitlePresenter, int i, Aweme aweme, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = pinchSubtitlePresenter;
        this.i2 = i;
        this.l0 = aweme;
    }
}
