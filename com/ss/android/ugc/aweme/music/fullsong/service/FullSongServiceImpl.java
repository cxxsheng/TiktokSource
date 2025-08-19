package com.ss.android.ugc.aweme.music.fullsong.service;

import X.C1348470l5O;
import X.C1375030lmE;
import X.C801502xu;
import Y.AFunctionS461S0100000_28;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.Copyright;
import com.ss.android.ugc.aweme.music.service.IFullSongService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class FullSongServiceImpl implements IFullSongService {
    public static volatile FullSongServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(771));

    public static FullSongServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (FullSongServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FullSongServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public FullSongServiceImpl() {
        EventBusWrapper.register(this);
    }

    public static IFullSongService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFullSongService.class, false);
        if (serviceFromMap != null) {
            return (IFullSongService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Subscribe
    public final void updateWStayTimeEventData(C801502xu eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        FullSongEventLoggerHelper fullSongEventLoggerHelper = (FullSongEventLoggerHelper) this.LIZ.getValue();
        fullSongEventLoggerHelper.getClass();
        ((HashMap) fullSongEventLoggerHelper.LIZ.getValue()).putAll(eventData.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IFullSongService
    public final Observable<JSONObject> LIZIZ(Music music) {
        Intrinsics.checkNotNullParameter(music, "music");
        Observable<JSONObject> map = C1375030lmE.LIZ(music).map(new AFunctionS461S0100000_28(AFLambdaS387S0000000_29.get$arr$(152), 7));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IFullSongService
    public final void LIZ(C1348470l5O params) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.getValue().getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("music_id", params.LIZ);
        eventMapBuilderNewBuilder.appendParam("meta_song_id", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam("author_id", params.LJ);
        eventMapBuilderNewBuilder.appendParam("group_id", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LJFF);
        eventMapBuilderNewBuilder.appendParam("enter_method", params.LJI);
        Copyright copyright = params.LJII;
        if (copyright != null) {
            numValueOf = Integer.valueOf(copyright.getAppFlag());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("copyright_app_flag", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_full_song_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.fullsong.service.FullSongEventLoggerHelper", "com.ss.android.ugc.aweme.music.fullsong.service.FullSongEventLoggerHelper", "logShowFullSongEntrance", "(Lcom/ss/android/ugc/aweme/music/service/EventShowParams;)V", "0");
    }
}
