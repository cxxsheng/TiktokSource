package com.bytedance.android.livesdkapi.depend.live;

import X.C941030aUE;
import X.InterfaceC277070Amk;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.module.RoomService")
/* loaded from: classes25.dex */
public interface ILiveRoomService extends IService {

    /* renamed from: com.bytedance.android.livesdkapi.depend.live.ILiveRoomService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$liveLog(ILiveRoomService iLiveRoomService, String str, Map map, boolean z) {
        }
    }

    void checkAndFinishBroadcastActivityBefore();

    void createAudioRoomForTest(HashMap<String, String> map, IRoomCreatedListener iRoomCreatedListener);

    boolean getBroadcastActivityDirectlyShow();

    Room getCurrentRoom();

    Room getCurrentRoomFromRoomContext();

    String getIfClearModeValueWithClick();

    String getIfClearModeValueWithIconShow();

    String getIfClearModeValueWithIntroCardShow();

    List<Long> getLivingRoomIds();

    Room getPreviewRoomFromRoomContext(Long l, String str, String str2);

    Context getRoomContext();

    Room getStreamerRoom();

    boolean inLivingRoom();

    HashMap<String, String> initLiveParams();

    void interceptLinkRequest(String str);

    boolean isDrawerEnable(Room room);

    boolean isInteracting();

    boolean isStreaming();

    void liveLog(String str, Map<String, String> map, boolean z);

    PublishSubject<Boolean> onFollowStatusChange();

    void onRoomFragmentCreate(Context context);

    void onRoomFragmentDestroy();

    Observable<C941030aUE<Object>> preEnter(long j, long j2, int i, long j3, HashMap<String, String> map);

    boolean preEnterRoom(long j, Bundle bundle);

    void prepareLiveFeedCache(long j, Bundle bundle);

    void recordEnterStart(EntryType entryType);

    void registerInteractStateChangeListener(InterfaceC277070Amk interfaceC277070Amk);

    void removeInteractStateChangeListener(InterfaceC277070Amk interfaceC277070Amk);

    void sendLiveLogger(String str, HashMap<String, String> map);

    void setCurrentRoom(Room room);

    void setStreamerRoom(Room room);

    void switchOrientation(int i, String str);
}
