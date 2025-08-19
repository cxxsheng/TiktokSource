package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LiveStateRefreshServiceImpl implements ILiveStateRefreshService {
    public static volatile LiveStateRefreshServiceImpl LIZ;

    public static LiveStateRefreshServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LiveStateRefreshServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveStateRefreshServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.ILiveStateRefreshService
    public final LiveStateRefreshTask LIZ(SessionListLogic refreshHelper, FragmentActivity activity, Fragment messageFragment, ConcurrentHashMap sessionInteracts) {
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        Intrinsics.checkNotNullParameter(sessionInteracts, "sessionInteracts");
        return new LiveStateRefreshTask(refreshHelper, activity, messageFragment, sessionInteracts);
    }
}
