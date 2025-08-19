package com.bytedance.android.livesdkapi.feed;

import X.InterfaceC669630Q8g;
import X.InterfaceC904270ZSs;
import X.InterfaceC908010Zcy;
import X.InterfaceC908770ZeC;
import X.InterfaceC908870ZeM;
import android.view.View;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IInteractFeedView {
    void A0(String str, String str2);

    void L0(MessageHub messageHub);

    void LIZIZ();

    void LJIIIZ();

    void LJIILJJIL(String str);

    void LJIJI();

    void LJJIJIIJI(String str);

    Observable<InterfaceC908870ZeM> LJJIJIL();

    void LJJIJLIJ(String str);

    void LJJIL(String str);

    void LJJJJ(String str);

    void LJJJJI(List<? extends IMessage> list);

    void LJJJJJ();

    void LJJJJL(Map<String, ? extends InterfaceC908010Zcy> map);

    void LJJJJLI(JSONObject jSONObject);

    void LJJJLZIJ(HashMap<String, Boolean> map);

    void LJJLL(String str);

    void LJLLLL(JSONObject jSONObject);

    void LLF(Object obj, String str);

    void LLIIJLIL(IMultiScenePreviewStatistics iMultiScenePreviewStatistics);

    void LLLLIIL(Room room);

    void LLLLLLJ(int i, int i2);

    void LLLLLLL(int i, int i2);

    void e0(InteractFeedActionCaller interactFeedActionCaller);

    HashMap<String, Object> getChatRoomEnterRoomExtraParam();

    InterfaceC908770ZeC getIKtvInteractFeedView();

    InterfaceC904270ZSs getIPkFeedView();

    List<String> getImCacheTags();

    IKtvComponentFeedView getKtvComponentFeedView();

    List<ILinkPlayerInfoBridge> getOnlineList();

    View getViewCompat();

    void onSeiUpdated(SeiAppData seiAppData);

    void onViewHolderUnSelected();

    void reset();

    void setInteractPlayView(IInteractPlayView iInteractPlayView);

    void setLivePlayerClient(ILivePlayerClient iLivePlayerClient);

    void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g);

    void setLivePlayerView(IRenderView iRenderView);

    void updateRoom(IRoom iRoom);

    /* loaded from: classes8.dex */
    public static final class DefaultImpls {
        public static FeedViewRoomInfoStore getFeedViewRoomInfoStore(IInteractFeedView iInteractFeedView) {
            return null;
        }

        public static void onScreenSizeChange(IInteractFeedView iInteractFeedView, int i, int i2) {
        }

        public static void onViewHolderUnBind(IInteractFeedView iInteractFeedView) {
        }

        public static void updateRadioTextSei(IInteractFeedView iInteractFeedView, JSONObject sei) {
            Intrinsics.checkNotNullParameter(sei, "sei");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static View LIZ(IInteractFeedView iInteractFeedView) {
            if (iInteractFeedView instanceof View) {
                return (View) iInteractFeedView;
            }
            return null;
        }
    }
}
