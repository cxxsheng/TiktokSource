package com.bytedance.livesdk.impl.feed;

import X.C16EO;
import X.C407440FrX;
import X.C917390Zs6;
import X.C923550a22;
import X.C942130aW0;
import X.InterfaceC925600a5L;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.api.LiveDislikeApi;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveHostDislikeUtils {
    public static final LiveDislikeApi LIZ;
    public static final LiveDislikeApi LIZIZ;
    public static final C942130aW0 LIZJ;

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (LiveDislikeApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(LiveDislikeApi.class);
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin2 = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        BusinessComponentServiceUtils.getLiveAllService().getClass();
        sb2.append(Live.getLiveDomain());
        LIZIZ = (LiveDislikeApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin2.createBuilder(StringBuilderCache.release(sb2)).build().create(LiveDislikeApi.class);
        Lazy lazy = ServiceCache.LIZ;
        LIZJ = (C942130aW0) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue("live_dislike_pannel_opt", new C942130aW0());
    }

    public static EventMapBuilder LIZ(Aweme aweme, ActionsManager actionManager, boolean z) {
        String str;
        String ownerUserIdString;
        Long lValueOf;
        String requestId;
        String aid;
        String ownerUserIdString2;
        String aid2;
        Room roomLIZ;
        User author;
        Intrinsics.checkNotNullParameter(actionManager, "actionManager");
        String strLJJIII = CommonAdDataBaseUtils.LJJIII(aweme, actionManager.c);
        if (aweme != null && (author = aweme.getAuthor()) != null && author.getFollowStatus() == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!z) {
            strLJJIII = actionManager.c;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", strLJJIII);
        if (z) {
            if (!TextUtils.isEmpty(CommonAdDataBaseUtils.LJIL(aweme))) {
                eventMapBuilderNewBuilder.appendParam("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(aweme));
            }
            if (!TextUtils.isEmpty(CommonAdDataBaseUtils.LJJIIZ(aweme))) {
                eventMapBuilderNewBuilder.appendParam("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
            }
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        Room room = actionManager.o;
        String str2 = null;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
        Room room2 = actionManager.o;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        Aweme aweme2 = actionManager.b;
        if (aweme2 != null) {
            requestId = aweme2.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        eventMapBuilderNewBuilder.appendParam("request_page", "long_press");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        Aweme aweme3 = actionManager.b;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", C16EO.LJIJ(aid));
        Room room3 = actionManager.o;
        if (room3 != null) {
            ownerUserIdString2 = room3.getOwnerUserIdString();
        } else {
            ownerUserIdString2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", ownerUserIdString2);
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_id", aid2);
        eventMapBuilderNewBuilder.appendParam("event_page", "live");
        eventMapBuilderNewBuilder.appendParam("is_fans", str);
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            eventMapBuilderNewBuilder.appendParam("visibility_range", String.valueOf(roomLIZ.visibilityRange));
        }
        Room room4 = actionManager.o;
        if (room4 != null) {
            str2 = room4.itemExplicitInfo;
        }
        String strLIZ = C407440FrX.LIZ(str2);
        if (strLIZ != null) {
            eventMapBuilderNewBuilder.appendParam("is_ecom_live", strLIZ);
        }
        if (AppContextManager.INSTANCE.isHotsoon() && Intrinsics.areEqual("homepage_hot", actionManager.c)) {
            eventMapBuilderNewBuilder.appendParam("homepage_hot_scene", "recommend");
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static void LIZIZ(Context context, Aweme aweme, Room room, String enterFrom, int i, Function0 adCallBack, Function0 liveCallBack) {
        long id;
        String string;
        String creativeIdStr;
        Long adId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(adCallBack, "adCallBack");
        Intrinsics.checkNotNullParameter(liveCallBack, "liveCallBack");
        if (aweme == null || room == null) {
            return;
        }
        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ != null) {
            id = roomLIZ.getId();
        } else {
            id = 0;
        }
        EventBusWrapper.post(new C923550a22(id));
        String authorUid = "0";
        String str = "";
        if (aweme.isAd()) {
            LiveDislikeApi liveDislikeApi = LIZ;
            long id2 = room.getId();
            if (!TextUtils.isEmpty(aweme.getAuthorUid())) {
                authorUid = aweme.getAuthorUid();
            }
            Intrinsics.checkNotNull(authorUid);
            long j = Long.parseLong(authorUid);
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            String logExtra = null;
            if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null) {
                string = adId.toString();
            } else {
                string = null;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                logExtra = awemeRawAdLIZIZ3.getLogExtra();
            }
            if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                str = "draw_ad";
            }
            liveDislikeApi.dislikeLiveRoomForAd(id2, j, requestId, "", enterFrom, "long_press", string, creativeIdStr, logExtra, str, "aweme_webcast", i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS890S0100000_6(adCallBack, (Function0<Unit>) 662), 117), new AConsumerS109S0100000_22((Function1) new ALambdaS893S0100000_9(context, 27), 117));
            return;
        }
        LiveDislikeApi liveDislikeApi2 = LIZIZ;
        long id3 = room.getId();
        if (!TextUtils.isEmpty(aweme.getAuthorUid())) {
            authorUid = aweme.getAuthorUid();
        }
        Intrinsics.checkNotNull(authorUid);
        long j2 = Long.parseLong(authorUid);
        String requestId2 = aweme.getRequestId();
        if (requestId2 == null) {
            requestId2 = "";
        }
        liveDislikeApi2.dislikeLiveRoom(id3, j2, requestId2, "", enterFrom, "live_cell", i, C917390Zs6.LIZ, 0L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(liveCallBack, (Function0<Unit>) 261), 117), new AConsumerS109S0100000_22((Function1) new ALambdaS893S0100000_9(context, 28), 117));
    }
}
