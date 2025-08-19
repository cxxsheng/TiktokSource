package com.bytedance.ies.ugc.aweme.photos.model;

import X.InterfaceC1662920tGZ;
import android.content.Context;
import android.view.Surface;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;

/* loaded from: classes28.dex */
public interface ISlidesSharePlayerManager {
    void LJJL(String str);

    boolean LJJLI();

    void LJJLIIIIJ(String str, Aweme aweme, IPlayerManager iPlayerManager, Surface surface);

    IPlayerManager LJJLIIIJ(String str);

    String LJJLIIIJILLIZJL(Context context, Aweme aweme, String str);

    Aweme LJJLIIIJJI(String str);

    boolean LJJLIIIJJIZ(String str);

    void LJJLIIIJL(int i, String str);

    Surface LJJLIIIJLJLI(String str);

    void LJJLIIIJLLLLLLLZ(String str, InterfaceC1662920tGZ interfaceC1662920tGZ);

    boolean LJJLIIJ();

    OnUIPlayListener LJJLIL(String str);

    void LJJLJ(Aweme aweme, String str);

    boolean LJJLJLI(Context context, Aweme aweme, String str);

    int LJJLL(String str);

    void onStop();

    void setInterruptPauseLoop(boolean z);
}
