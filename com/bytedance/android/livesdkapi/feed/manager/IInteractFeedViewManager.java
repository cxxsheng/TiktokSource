package com.bytedance.android.livesdkapi.feed.manager;

import X.InterfaceC21043117Gg;
import X.InterfaceC909070Zeg;
import X.InterfaceC909140Zen;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;

/* loaded from: classes52.dex */
public interface IInteractFeedViewManager extends InterfaceC909140Zen, InterfaceC21043117Gg, InterfaceC909070Zeg, ISingleBroadcastPreviewKtvComponent {
    void bind(IRoom iRoom, boolean z, String str, String str2, Runnable runnable);

    LivePlayerView getMLivePlayerView();

    int getSeiVersion();

    void onDestroy();

    void onOnlineListChangeBySei();

    @Override // X.InterfaceC909140Zen
    /* synthetic */ void onSeiUpdated(SeiAppData seiAppData);

    /* synthetic */ void onTalkStateUpdated(String[] strArr, boolean[] zArr);

    void parseSeiData(String str);

    void setMLivePlayerView(LivePlayerView livePlayerView);

    void updateSceneByVer(SeiAppData seiAppData);
}
