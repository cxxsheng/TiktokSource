package com.bytedance.android.livesdkapi.feed;

import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IKtvRoomFeedView extends IInteractFeedView {
    void LJIIIIZZ();

    void LJIIJ(List<? extends ILinkPlayerInfoBridge> list);

    void LJIIJJI();

    Object getCurrentSeiParseResultData();

    String getCurrentSingUserIdString();

    HashMap<String, Object> getKtvEnterRoomExtraParam();

    Object getKtvSeiModelObject();

    void onKtvVideoStateChange(VideoStateSeiData videoStateSeiData);

    void setDataMergeCenter(Object obj);

    public static final class DefaultImpls {
        public static void onViewHolderUnBind(IKtvRoomFeedView iKtvRoomFeedView) {
            IInteractFeedView.DefaultImpls.onViewHolderUnBind(iKtvRoomFeedView);
        }

        public static FeedViewRoomInfoStore getFeedViewRoomInfoStore(IKtvRoomFeedView iKtvRoomFeedView) {
            return IInteractFeedView.DefaultImpls.getFeedViewRoomInfoStore(iKtvRoomFeedView);
        }

        public static void updateRadioTextSei(IKtvRoomFeedView iKtvRoomFeedView, JSONObject sei) {
            Intrinsics.checkNotNullParameter(sei, "sei");
            IInteractFeedView.DefaultImpls.updateRadioTextSei(iKtvRoomFeedView, sei);
        }

        public static void onScreenSizeChange(IKtvRoomFeedView iKtvRoomFeedView, int i, int i2) {
            IInteractFeedView.DefaultImpls.onScreenSizeChange(iKtvRoomFeedView, i, i2);
        }
    }
}
