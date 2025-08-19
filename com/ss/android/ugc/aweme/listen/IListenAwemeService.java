package com.ss.android.ugc.aweme.listen;

import X.C814430VqQ;
import X.C814540Vqb;
import X.InterfaceC20194413tD;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverModule;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.ArrayList;

/* loaded from: classes28.dex */
public interface IListenAwemeService {
    boolean LIZ();

    C814540Vqb LIZIZ();

    boolean LIZJ(Aweme aweme, String str, String str2, String str3);

    ArrayList<String> LIZLLL();

    C814430VqQ LJ();

    IPlayerManager LJFF();

    void LJI(InterfaceC20194413tD interfaceC20194413tD);

    boolean LJII(String str);

    void LJIIIIZZ(InterfaceC20194413tD interfaceC20194413tD);

    void LJIIIZ();

    FeedListenAwemeMusicCoverModule LJIIJ();

    String LJIIJJI();

    void LJIIL(Context context, EntranceParam entranceParam, FeedParam feedParam, IPlayerManager iPlayerManager, Object obj);

    String getListenAwemeTitle();
}
