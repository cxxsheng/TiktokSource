package com.ss.android.ugc.aweme.goldbooster_api;

import X.C0WJ2;
import X.C1147000fqR;
import X.C1147230fqo;
import X.C1147300fqv;
import X.InterfaceC1147080fqZ;
import android.app.Activity;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IShortVideoTaskService {
    void completeStartRecorderTask();

    void openRedPacket(String str, String str2, String str3, InterfaceC1147080fqZ<C1147300fqv> interfaceC1147080fqZ);

    void queryInspireAfterCreationPublishChallengeTask(Map<String, String> map, InterfaceC1147080fqZ<C1147000fqR> interfaceC1147080fqZ);

    void queryRetentionDialogData(String str, String str2, int i, C0WJ2 c0wj2, InterfaceC1147080fqZ<C1147230fqo> interfaceC1147080fqZ);

    void recordClickShortVideo();

    void showNewStylePublishSuccessDialogForChallengeTask(C1147000fqR c1147000fqR, int i, Activity activity, boolean z);

    boolean showRightTopVideoRedPacketEntrance();
}
