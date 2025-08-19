package com.ss.android.ugc.aweme.feed.ui.colouring;

import X.C09FD;
import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.colouring.BitmapColoring;
import com.ss.android.ugc.aweme.feed.ui.colouring.BitmapFetcher;
import com.ss.android.ugc.aweme.juggle.ab.FeedColouringExperiment;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class HorizontalVideoServerColouring extends C09FD {
    public final ImageView e;

    @Override // X.C09FD
    public final void LIZLLL(Aweme aweme) {
        Video video = aweme.getVideo();
        if (video != null) {
            BitmapFetcher.FetchColorApi fetchColorApi = BitmapFetcher.LIZ;
            final ALambdaS477S0200000_4 aLambdaS477S0200000_4 = new ALambdaS477S0200000_4(this, aweme, 32);
            BitmapFetcher.FetchColorApi fetchColorApi2 = BitmapFetcher.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append(video.getOriginCover().getUri());
            sb.append("~avghue");
            fetchColorApi2.fetchColor(StringBuilderCache.release(sb)).enqueue(new Callback<BitmapColoring>() { // from class: X.02SI
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<BitmapColoring> call, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<BitmapColoring> call, SsResponse<BitmapColoring> response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    String color = response.body().getColor();
                    if (color != null) {
                        aLambdaS477S0200000_4.invoke(color);
                    }
                }
            });
        }
    }

    @Override // X.C09FD
    public final void LIZJ(Aweme aweme) {
        Video video = aweme.getVideo();
        if (video != null) {
            BitmapFetcher.FetchColorApi fetchColorApi = BitmapFetcher.LIZ;
            int serverHorizontalBlurSigma = FeedColouringExperiment.LIZ().getServerHorizontalBlurSigma();
            ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this, 231);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://p3-dy-d.byteimg.com/");
            sb.append(video.getOriginCover().getUri());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("~tplv-dy-feed-cover-coloring:");
            sb2.append(serverHorizontalBlurSigma);
            sb2.append(".image");
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(strRelease2);
            BitmapFetcher.LIZIZ(StringBuilderCache.release(sb3), aLambdaS888S0100000_4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoServerColouring(ImageView colouringContainer, FeedItemFragmentVM feedItemFragmentVM) {
        super(colouringContainer, feedItemFragmentVM);
        Intrinsics.checkNotNullParameter(colouringContainer, "colouringContainer");
        this.e = colouringContainer;
    }
}
