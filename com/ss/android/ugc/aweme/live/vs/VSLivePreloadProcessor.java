package com.ss.android.ugc.aweme.live.vs;

import Y.AConsumerS97S0100000_9;
import Y.AOSubscribeS762S0100000_9;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS16S0000100_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VSLivePreloadProcessor {
    public static final HashMap<Long, Disposable> LIZ = new HashMap<>();

    public static void LIZ(Aweme vsAweme) {
        Long lValueOf;
        IRoom liveRoom;
        long roomId;
        Intrinsics.checkNotNullParameter(vsAweme, "vsAweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadVS: ");
        IRoom liveRoom2 = vsAweme.getLiveRoom();
        if (liveRoom2 != null) {
            lValueOf = Long.valueOf(liveRoom2.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        if (vsAweme.getLiveRoom() != null && (liveRoom = vsAweme.getLiveRoom()) != null && liveRoom.isMergeVSRoom()) {
            IRoom liveRoom3 = vsAweme.getLiveRoom();
            if (liveRoom3 != null) {
                roomId = liveRoom3.getRoomId();
            } else {
                roomId = 0;
            }
            HashMap<Long, Disposable> map = LIZ;
            Disposable disposable = map.get(Long.valueOf(roomId));
            if (disposable != null) {
                disposable.dispose();
            }
            map.put(Long.valueOf(roomId), null);
            map.put(Long.valueOf(roomId), Observable.create(new AOSubscribeS762S0100000_9(vsAweme, 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS16S0000100_9(roomId, 2), 34), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(148), 34)));
        }
    }
}
