package com.ss.android.ugc.aweme.ad;

import X.C0B48;
import X.C0ZP5;
import X.C0ZTC;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AdLiveWindowSession {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final ILiveSDKService LIZLLL;
    public View LJ;
    public LivePlayerView LJFF;
    public Room LJI;
    public final C0ZP5 LJII;
    public final Lazy LJIIIIZZ;
    public C0B48 LJIIIZ;

    public final ILivePlayerClient LIZ() {
        LivePlayerView livePlayerView = this.LJFF;
        if (livePlayerView != null) {
            return livePlayerView.getClient();
        }
        return null;
    }

    public final RelativeLayout LIZIZ() {
        return (RelativeLayout) this.LJIIIIZZ.getValue();
    }

    public final void LIZLLL() {
        LivePlayerView livePlayerView = this.LJFF;
        if (livePlayerView != null) {
            livePlayerView.release();
        } else {
            ILivePlayerClient iLivePlayerClientLIZ = LIZ();
            if (iLivePlayerClientLIZ != null) {
                iLivePlayerClientLIZ.stopAndRelease(this.LIZ.getContext());
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(LIZIZ(), this.LJFF);
        this.LIZIZ.setVisibility(8);
        this.LJFF = null;
    }

    public final void LIZJ() {
        Room room = this.LJI;
        if (room == null) {
            return;
        }
        LiveRequest.Builder builder = new LiveRequest.Builder();
        String multiStreamData = room.getMultiStreamData();
        Intrinsics.checkNotNullExpressionValue(multiStreamData, "getMultiStreamData(...)");
        builder.streamData(multiStreamData);
        String multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey();
        Intrinsics.checkNotNullExpressionValue(multiStreamDefaultQualitySdkKey, "getMultiStreamDefaultQualitySdkKey(...)");
        builder.LIZIZ(multiStreamDefaultQualitySdkKey);
        LiveMode streamType = room.getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        builder.LIZJ(C0ZTC.LIZ(streamType));
        LiveRequest liveRequestBuild = builder.build();
        ILivePlayerClient iLivePlayerClientLIZ = LIZ();
        if (iLivePlayerClientLIZ != null) {
            iLivePlayerClientLIZ.stream(liveRequestBuild, new ALambdaS890S0100000_6(this, 669));
        }
    }

    public AdLiveWindowSession(ViewGroup outBox, DragRelativeLayout dragView, View closeBtn, ILiveSDKService iLiveSDKService) {
        Intrinsics.checkNotNullParameter(outBox, "outBox");
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
        this.LIZ = outBox;
        this.LIZIZ = dragView;
        this.LIZJ = closeBtn;
        this.LIZLLL = iLiveSDKService;
        LivePlayerScene.LIZ.getClass();
        this.LJII = LivePlayerScene.LJII;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 276));
    }
}
