package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public interface ILiveStateRefreshService {
    LiveStateRefreshTask LIZ(SessionListLogic sessionListLogic, FragmentActivity fragmentActivity, Fragment fragment, ConcurrentHashMap concurrentHashMap);
}
