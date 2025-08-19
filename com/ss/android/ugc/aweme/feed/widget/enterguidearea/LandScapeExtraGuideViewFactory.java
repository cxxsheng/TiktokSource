package com.ss.android.ugc.aweme.feed.widget.enterguidearea;

import X.C07VP;
import X.C2399611Ipw;
import X.InterfaceC916530Zqi;
import X.InterfaceC920600ZxH;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewLandeScapeExp;
import com.ss.android.ugc.aweme.feed.experiments.LiveVSPreviewLandscapeExp;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LandScapeExtraGuideViewFactory implements InterfaceC916530Zqi {
    public final String LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC916530Zqi
    public final InterfaceC920600ZxH LIZIZ() {
        return (InterfaceC920600ZxH) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC916530Zqi
    public final boolean LIZ(Aweme aweme) {
        boolean z;
        IRoom liveRoom;
        IRoom liveRoom2;
        Room room;
        if (aweme == null) {
            return false;
        }
        if (C2399611Ipw.LIZ.LJII() && !LiveOuterService.LLLLLLIL().LIZIZ()) {
            return false;
        }
        Room room2 = null;
        if (((Boolean) LiveVSPreviewLandscapeExp.LIZ.getValue()).booleanValue() && LiveFeedTypeConfigKt.LIZJ.invoke(aweme).booleanValue()) {
            Set<Long> set = C07VP.LIZ;
            IRoom liveRoom3 = aweme.getLiveRoom();
            if (liveRoom3 != null) {
                room = AwemeUtilsKt.toRoom(liveRoom3);
            } else {
                room = null;
            }
            if (C07VP.LIZJ(room)) {
                return true;
            }
        }
        if (LiveFeedTypeConfigKt.LIZJ.invoke(aweme).booleanValue() || (((liveRoom = aweme.getLiveRoom()) != null && liveRoom.isPaidRoom()) || (((liveRoom2 = aweme.getLiveRoom()) != null && liveRoom2.isPaidSubscribeRoom()) || LiveFeedTypeConfigKt.LJ.invoke(aweme).booleanValue() || LiveFeedTypeConfigKt.LJFF.invoke(aweme).booleanValue()))) {
            z = false;
        } else {
            z = true;
        }
        if (!((Boolean) LivePreviewLandeScapeExp.LIZ.getValue()).booleanValue() || !z) {
            return false;
        }
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
        if (liveService == null) {
            return false;
        }
        IRoom liveRoom4 = aweme.getLiveRoom();
        if (liveRoom4 != null) {
            room2 = AwemeUtilsKt.toRoom(liveRoom4);
        }
        Boolean boolCanShowLandeScape = liveService.canShowLandeScape(room2);
        if (boolCanShowLandeScape == null || !boolCanShowLandeScape.booleanValue()) {
            return false;
        }
        return true;
    }

    public LandScapeExtraGuideViewFactory(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = str;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS547S0200000_22(context, this, 181));
    }
}
