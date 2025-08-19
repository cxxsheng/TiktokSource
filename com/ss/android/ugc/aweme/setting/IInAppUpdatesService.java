package com.ss.android.ugc.aweme.setting;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.uikit.base.IComponent;

/* loaded from: classes14.dex */
public interface IInAppUpdatesService {
    void checkForUpdate(Activity activity, boolean z);

    void checkNewVersion(Context context, IComponent iComponent);

    void clearRemindVersion();

    void mobUpdateEvent(String str);

    boolean needRemindNewVersionAvaliable();
}
