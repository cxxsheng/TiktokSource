package com.ss.android.ugc.aweme.feed.ui.colouring;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.colouring.BitmapFetcher;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VerticalVideoLocalColouring extends VerticalVideoColouring {
    @Override // com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring
    public final void LJ() {
    }

    @Override // X.C532180KnF, X.InterfaceC532190KnG
    public final void LIZ(Aweme aweme) {
        UrlModel originCover;
        Video video = aweme.getVideo();
        if (video != null) {
            if (((Boolean) FeedColouringOptExperiment.LIZJ.getValue()).booleanValue()) {
                originCover = video.extractedFrame;
            } else {
                originCover = video.getOriginCover();
            }
            BitmapFetcher.FetchColorApi fetchColorApi = BitmapFetcher.LIZ;
            BitmapFetcher.LIZIZ(BitmapFetcher.LIZ(originCover), new ALambdaS896S0100000_12(this, 344));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalVideoLocalColouring(ViewGroup coverContainer, Function0<? extends View> getVideoView) {
        super(coverContainer, getVideoView);
        Intrinsics.checkNotNullParameter(coverContainer, "coverContainer");
        Intrinsics.checkNotNullParameter(getVideoView, "getVideoView");
    }
}
