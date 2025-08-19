package com.bytedance.android.livesdkapi.ktv;

import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IKtvComponentFeedView extends IKtvRoomFeedView {
    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    void LJIIIIZZ();

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    void LJIILJJIL(String str);

    void LJJII(ViewGroup.LayoutParams layoutParams);

    void LJJLJ(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams);

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    String getCurrentSingUserIdString();

    boolean getKtvComponentLyricsViewShowStatus();

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    Object getKtvSeiModelObject();

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    void reset();

    void updateKtvComponentLyricsViewShowStatus(boolean z);

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    void updateRoom(IRoom iRoom);

    public static final class DefaultImpls {
        public static String getCurrentSingUserIdString(IKtvComponentFeedView iKtvComponentFeedView) {
            return "";
        }

        public static void onViewHolderUnBind(IKtvComponentFeedView iKtvComponentFeedView) {
            IKtvRoomFeedView.DefaultImpls.onViewHolderUnBind(iKtvComponentFeedView);
        }

        public static FeedViewRoomInfoStore getFeedViewRoomInfoStore(IKtvComponentFeedView iKtvComponentFeedView) {
            return IKtvRoomFeedView.DefaultImpls.getFeedViewRoomInfoStore(iKtvComponentFeedView);
        }

        public static void updateRadioTextSei(IKtvComponentFeedView iKtvComponentFeedView, JSONObject sei) {
            Intrinsics.checkNotNullParameter(sei, "sei");
            IKtvRoomFeedView.DefaultImpls.updateRadioTextSei(iKtvComponentFeedView, sei);
        }

        public static void onScreenSizeChange(IKtvComponentFeedView iKtvComponentFeedView, int i, int i2) {
            IKtvRoomFeedView.DefaultImpls.onScreenSizeChange(iKtvComponentFeedView, i, i2);
        }
    }
}
