package com.ss.android.ugc.aweme.feed.ui.colouring;

import X.C09FD;
import X.C2221308gK;
import android.util.LruCache;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.colouring.BitmapFetcher;
import com.ss.android.ugc.aweme.juggle.ab.FeedHorizontalColouringOptAB;
import com.ss.android.ugc.aweme.juggle.ab.FeedHorizontalColouringSceneOpt;
import com.ss.android.ugc.aweme.juggle.ab.JuggleSmartColorAb;
import com.ss.android.ugc.aweme.o.videocolouring.utils.DVideoColouring;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS86S1200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes45.dex */
public final class HorizontalVideoLocalColouring extends C09FD implements CoroutineScope {
    public static final LruCache<String, Integer> g = new LruCache<>(30);
    public final ImageView e;
    public final MainCoroutineDispatcher f;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f;
    }

    @Override // X.C09FD
    public final void LIZJ(Aweme aweme) {
        Video video = aweme.getVideo();
        if (video != null) {
            BitmapFetcher.FetchColorApi fetchColorApi = BitmapFetcher.LIZ;
            BitmapFetcher.LIZIZ(BitmapFetcher.LIZ(video.getOriginCover()), new ALambdaS888S0100000_4(this, 230));
        }
    }

    @Override // X.C09FD
    public final void LIZLLL(Aweme aweme) {
        Video video;
        String aid = aweme.getAid();
        if (aid == null || (video = aweme.getVideo()) == null) {
            return;
        }
        if (!((Boolean) JuggleSmartColorAb.LIZ.getValue()).booleanValue()) {
            Integer num = DVideoColouring.LIZ.get(aid);
            if (FeedHorizontalColouringSceneOpt.LIZ() && num != null) {
                LJ(num.intValue(), aweme);
                this.e.setVisibility(0);
                return;
            }
            Integer num2 = g.get(aid);
            if (num2 != null) {
                if (((FeedHorizontalColouringOptAB.Config) FeedHorizontalColouringOptAB.LIZIZ.getValue()).getEnableColorCache()) {
                    LJ(num2.intValue(), aweme);
                    this.e.setVisibility(0);
                    return;
                } else if (num2.intValue() == -16777216 && ((FeedHorizontalColouringOptAB.Config) FeedHorizontalColouringOptAB.LIZIZ.getValue()).getInterceptBlack()) {
                    return;
                }
            }
            if (FeedHorizontalColouringSceneOpt.LIZ()) {
                C2221308gK.LIZ(video, new ALambdaS86S1200000_4(this, aid, aweme, 2));
                return;
            } else {
                BitmapFetcher.FetchColorApi fetchColorApi = BitmapFetcher.LIZ;
                BitmapFetcher.LIZIZ(BitmapFetcher.LIZ(video.getOriginCover()), new ALambdaS86S1200000_4(this, aid, aweme, 3));
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new HorizontalVideoLocalColouring$fillColor$1(aid, aweme, this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoLocalColouring(ImageView colouringContainer, FeedItemFragmentVM feedItemFragmentVM) {
        super(colouringContainer, feedItemFragmentVM);
        Intrinsics.checkNotNullParameter(colouringContainer, "colouringContainer");
        this.e = colouringContainer;
        this.f = Dispatchers.getMain();
    }
}
