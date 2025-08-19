package com.ss.android.ugc.aweme.services.story;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.Map;

/* loaded from: classes5.dex */
public interface IAVStoryProxyService {
    String detectIsFromEditOrStory(Context context);

    Map getTrickyMapByActivity(Context context);

    void startStoryEditActivity(Activity activity, Intent intent);
}
