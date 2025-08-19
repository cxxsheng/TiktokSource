package com.ss.android.ugc.aweme.sticker.preset.effectugc;

import X.C0GH8;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C970540bFp;
import X.C970550bFq;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectUGCDownloader {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final CompositeDisposable LIZLLL;

    public interface EffectUGCApi {
        @POST("/media/api/material/userinfo/precise/mget")
        Observable<MultiPreciseUserInfoResponse> requestPreciseMultiUserInfo(@Body HashMap<String, Object> map);

        @POST("/media/api/material/userinfo/precise/get")
        Observable<MaterialGetPreciseUserInfoResponse> requestPreciseUserInfo(@Body MaterialGetPreciseUserInfoRequest materialGetPreciseUserInfoRequest);

        @GET("effect/api/effectugc/list")
        Observable<EffectUGCUrlResp> requestUGCUrlByID(@Query("access_key") String str, @Query("sdk_version") String str2, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3, @Query("region") String str4, @Query("os_version") String str5, @Query("channel") String str6, @Query("device_type") String str7, @Query("device_platform") String str8, @Query("device_id") String str9, @Query("aid") Integer num, @Query("ugc_ids") String str10, @Query(Scene.SCENE_SERVICE) String str11, @Query("effect_id") String str12);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType FAILED;
        public static final EventType START;
        public static final EventType SUCCESS;
        public final String value;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("START", 0, "start");
            START = eventType;
            EventType eventType2 = new EventType("SUCCESS", 1, "success");
            SUCCESS = eventType2;
            EventType eventType3 = new EventType("FAILED", 2, "failed");
            FAILED = eventType3;
            EventType[] eventTypeArr = {eventType, eventType2, eventType3};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public EffectUGCDownloader(String shootWay, String enterFrom) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = shootWay;
        this.LIZIZ = enterFrom;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(611));
        this.LIZLLL = new CompositeDisposable();
    }

    public final Object LIZLLL(String str, Continuation<? super String> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ToolsLogUtil.d(C970540bFp.LIZIZ, "start requestUserAvatar");
        MaterialGetPreciseUserInfoRequest materialGetPreciseUserInfoRequest = new MaterialGetPreciseUserInfoRequest(4, 0, Long.parseLong(str), Boxing.boxInt(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ()));
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        this.LIZLLL.add(((EffectUGCApi) CreativeNetworkFactory.LIZ(strLIZIZ, EffectUGCApi.class, 1802, new C0GH8(0))).requestPreciseUserInfo(materialGetPreciseUserInfoRequest).flatMap(new AFunctionS443S0100000_9(AFLambdaS356S0000000_4.get$arr$(584), 9)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(safeContinuation, 64), new AConsumerS97S0100000_9(safeContinuation, 65)));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void LIZJ(String uid, Function1<? super MediaUserInfo, Unit> successCallback, Function2<? super Integer, ? super String, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        ToolsLogUtil.d(C970550bFq.LIZIZ, "start requestSingleUserInfoByUid");
        ThreadExtensionKt.LIZIZ(new ALambdaS130S0400000_9(new MaterialGetPreciseUserInfoRequest(4, 0, Long.parseLong(uid), Integer.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ())), (MaterialGetPreciseUserInfoRequest) this, (EffectUGCDownloader) successCallback, (Function1<? super MediaUserInfo, Unit>) failCallback, (Function2<? super Integer, ? super String, Unit>) 2));
    }

    public final void LJ(List<String> uidList, Function1<? super Map<Long, MediaUserInfo>, Unit> successCallback, Function2<? super Integer, ? super String, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        ToolsLogUtil.d(C970550bFq.LIZIZ, "start requestUsersInfoByUids");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(uidList, 10));
        Iterator<T> it = uidList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS130S0400000_9(this, (EffectUGCDownloader) arrayList, (List<Long>) successCallback, (Function1<? super Map<Long, MediaUserInfo>, Unit>) failCallback, (Function2<? super Integer, ? super String, Unit>) 3));
    }

    public final void LIZIZ(final int i, final long j, final boolean z, final String str, final String str2, final String str3) {
        CreativeMonitorExperiment.LJII("effect_ugc_data_follow_shoot", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader$mobFollowShootEffectUGCFailed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", this.this$0.LIZ);
                creativeMobEvent.appendParam("enter_from", this.this$0.LIZIZ);
                creativeMobEvent.appendParam("event_type", EffectUGCDownloader.EventType.FAILED.getValue());
                creativeMobEvent.appendParam("effect_id", str2);
                creativeMobEvent.appendParam("ugc_id", str);
                creativeMobEvent.appendParam("dur_ms", j);
                creativeMobEvent.appendParam("err_code", i);
                creativeMobEvent.appendParam("err_msg", str3);
                creativeMobEvent.appendParam("is_preload", Boolean.valueOf(z));
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader r22, java.lang.String r23, final java.lang.String r24, final kotlinx.coroutines.CoroutineScope r25, boolean r26, kotlin.jvm.functions.Function2 r27, kotlin.jvm.functions.Function2 r28, int r29) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader.LIZ(com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader, java.lang.String, java.lang.String, kotlinx.coroutines.CoroutineScope, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, int):void");
    }
}
