package com.bytedance.android.livesdk.service;

import X.C1290790jaM;
import X.C14CY;
import X.InterfaceC890390Ype;
import Y.AConsumerS127S0100000_40;
import Y.AOSubscribeS774S0100000_29;
import android.util.LruCache;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.CachalotFeedCheckLiveModule;
import com.ss.android.ugc.aweme.experiment.SearchLiveMemOptExperiment;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class UserSearchService implements InterfaceC890390Ype {
    public static Disposable LIZJ;
    public static final UserSearchService LIZ = new UserSearchService();
    public static final LruCache<Long, Room> LIZIZ = new LruCache<>(20);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(461));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(462));

    public static boolean LIZJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    @Override // X.InterfaceC890390Ype
    public final void clear() {
        Disposable disposable = LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZJ = null;
        LIZIZ.evictAll();
        if (LIZJ()) {
            UserSearchServiceV2.LIZ.clear();
        }
        ALogger.d("UserSearchService", "_Clear");
    }

    @Override // X.InterfaceC890390Ype
    public final void unRegisterCallback(String sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        if (!LIZJ()) {
            return;
        }
        UserSearchServiceV2.LIZ.unRegisterCallback(sceneType);
    }

    public static String LIZLLL(String itemRawInfo) {
        if (!((Boolean) SearchLiveMemOptExperiment.LIZ.getValue()).booleanValue()) {
            Intrinsics.checkNotNullParameter(itemRawInfo, "itemRawInfo");
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(itemRawInfo).optJSONObject("user_info");
                if (jSONObjectOptJSONObject != null) {
                    return jSONObjectOptJSONObject.optString("room_data");
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.se.use52", "com_bytedance_android_livesdk_service_UserSearchService__obtainRoomData$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.d("UserSearchService", "obtainRoomData _Error +e=" + e);
                return null;
            }
        }
        try {
            if (itemRawInfo.contains("user_info")) {
                String strLIZ = C1290790jaM.LIZ("user_info", itemRawInfo);
                if (strLIZ.contains("room_data")) {
                    return C1290790jaM.LIZ("room_data", strLIZ);
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.se.use52", "com_bytedance_android_livesdk_service_UserSearchService_com_ss_android_ugc_aweme_lancet_JsonOptLancet_obtainRoomData", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return null;
        }
    }

    @Override // X.InterfaceC890390Ype
    public final void LIZIZ(List<C14CY> cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        if (LIZJ()) {
            UserSearchServiceV2.LIZ.LIZIZ(cache);
            return;
        }
        Object value = LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Boolean) value).booleanValue()) {
            Disposable disposable = LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZJ = Observable.create(new AOSubscribeS774S0100000_29(cache, 0)).observeOn(Schedulers.single()).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(4), 3), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(178), 3));
            return;
        }
        LJ(cache);
    }

    public static void LJ(List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((C14CY) it.next()).LIZLLL;
            if (str != null && str.length() != 0) {
                try {
                    String strLIZLLL = LIZLLL(str);
                    if (strLIZLLL != null && strLIZLLL.length() != 0) {
                        GsonUtil.LIZ.getClass();
                        Room room = (Room) GsonUtil.LIZ(strLIZLLL, Room.class);
                        if (room.getId() != 0) {
                            LIZIZ.put(Long.valueOf(room.getId()), room);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.se.use52", "setRoomCore", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("_Error +e=");
                    sb.append(e);
                    ALogger.d("UserSearchService", StringBuilderCache.release(sb));
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("_Duration=");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        ALogger.d("UserSearchService", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC890390Ype
    public final void LIZ(String sceneType, CachalotFeedCheckLiveModule callBack) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!LIZJ()) {
            return;
        }
        UserSearchServiceV2.LIZ.LIZ(sceneType, callBack);
    }
}
