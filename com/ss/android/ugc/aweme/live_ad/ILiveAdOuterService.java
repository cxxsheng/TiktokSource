package com.ss.android.ugc.aweme.live_ad;

import X.C1484910odS;
import android.content.Context;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveFeedbackParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.live_ad.feedback.LiveFeedbackManagerImpl;
import com.ss.android.ugc.aweme.live_ad.game_promote.LiveAdGameDownloader;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface ILiveAdOuterService {
    void LIZ(long j, String str);

    JSONObject LIZIZ();

    void LIZJ(long j, Context context);

    void LIZLLL();

    void LJ();

    void LJFF(long j);

    boolean LJI();

    Room LJII();

    LiveAdGameDownloader LJIIIIZZ();

    void LJIIIZ();

    LiveAdItem LJIIJ(long j);

    void LJIIJJI();

    LiveFeedbackManagerImpl createFeedbackManager(LiveFeedbackParams liveFeedbackParams);

    C1484910odS getEnterRoomClickTrackUrlList(long j);

    boolean hasLiveAdDialogShowing();
}
