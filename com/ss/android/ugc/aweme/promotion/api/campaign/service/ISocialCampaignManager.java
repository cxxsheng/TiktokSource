package com.ss.android.ugc.aweme.promotion.api.campaign.service;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import java.util.Map;

/* loaded from: classes5.dex */
public interface ISocialCampaignManager {
    boolean LIZ(int i);

    void LIZIZ(String str);

    void LIZJ(Bundle bundle);

    String LIZLLL();

    void LJ(Bundle bundle, LifecycleOwner lifecycleOwner);

    void LJFF(Bundle bundle);

    String getEnterFrom(Bundle bundle);

    void initTask(Bundle bundle, Map<String, String> map);

    boolean isTaskActive(Bundle bundle);
}
