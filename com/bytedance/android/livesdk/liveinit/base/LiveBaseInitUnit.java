package com.bytedance.android.livesdk.liveinit.base;

import X.C0E5W;
import X.C1484630od0;
import X.C1606010rmm;
import X.C17PQ;
import X.C19849712ei;
import X.C1GJV;
import com.bytedance.android.MultiLinkInitializer;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService;
import com.bytedance.android.live.gson.FeedItemTypeAdapter;
import com.bytedance.android.live.gson.RoomTypeAdapter;
import com.bytedance.android.live.lottie.ILottieService;
import com.bytedance.android.live.media.api.IMediaService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.model.BlackList;
import com.bytedance.android.live.network.model.IBlackList;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.performance.IPowerPerfManager;
import com.bytedance.android.livesdkapi.service.IAcceleratedService;
import com.bytedance.android.livesdkapi.service.ISummerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveBaseInitUnit extends AbsLiveInitUnit {
    public static final LiveBaseInitUnit INSTANCE = new LiveBaseInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveBaseinitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        IBlackList iBlackList;
        RoomTypeAdapter roomTypeAdapter = new RoomTypeAdapter();
        GsonBuilder gsonBuilder = C0E5W.LIZ;
        gsonBuilder.registerTypeAdapter(Room.class, roomTypeAdapter);
        gsonBuilder.registerTypeAdapter(FeedItem.class, new FeedItemTypeAdapter());
        C1484630od0.LIZ(INetworkService.class, AFLambdaS328S0000000_30.get$arr$(406));
        C17PQ.LIZ.LIZ();
        LiveServiceProviderManager.LIZ(ILottieService.class, AFLambdaS328S0000000_30.get$arr$(407));
        LiveServiceProviderManager.LIZ(IMediaService.class, AFLambdaS347S0000000_49.get$arr$(43));
        LiveServiceProviderManager.LIZ(IQRCodeService.class, AFLambdaS302S0000000_6.get$arr$(272));
        LiveServiceProviderManager.LIZ(ISummerService.class, AFLambdaS347S0000000_49.get$arr$(44));
        LiveServiceProviderManager.LIZ(IAcceleratedService.class, AFLambdaS347S0000000_49.get$arr$(45));
        LiveServiceProviderManager.LIZ(ILiveBrightnessService.class, AFLambdaS318S0000000_20.get$arr$(16));
        LiveServiceProviderManager.LIZ(IPowerPerfManager.class, AFLambdaS338S0000000_40.get$arr$(5));
        try {
            iBlackList = new IBlackList() { // from class: X.1GJK
                @Override // com.bytedance.android.live.network.model.IBlackList
                public final List<String> getBlackList() {
                    Collection value = C631920Ojj.LIZ.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    return (List) value;
                }
            };
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liveinit.ba.LiveBaseInitUnit", "ini", "java/lang/Exception", ProfileManager.VERSION);
            iBlackList = new IBlackList() { // from class: X.1GJJ
                @Override // com.bytedance.android.live.network.model.IBlackList
                public final List<String> getBlackList() {
                    Collection value = C631920Ojj.LIZ.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                    return (List) value;
                }
            };
        }
        BlackList.setBlackList(iBlackList);
        C19849712ei.LIZLLL().LJ = new C1GJV(C1606010rmm.LIZIZ.appContext().getServerDeviceId());
        MultiLinkInitializer.INSTANCE.getClass();
    }
}
