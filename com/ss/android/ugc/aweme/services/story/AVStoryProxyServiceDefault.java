package com.ss.android.ugc.aweme.services.story;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.Map;

/* loaded from: classes35.dex */
public class AVStoryProxyServiceDefault implements IAVStoryProxyService {
    @Override // com.ss.android.ugc.aweme.services.story.IAVStoryProxyService
    public String detectIsFromEditOrStory(Context context) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.story.IAVStoryProxyService
    public Map getTrickyMapByActivity(Context context) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.story.IAVStoryProxyService
    public void startStoryEditActivity(Activity activity, Intent intent) {
    }
}
