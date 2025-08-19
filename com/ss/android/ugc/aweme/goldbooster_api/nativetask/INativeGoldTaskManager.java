package com.ss.android.ugc.aweme.goldbooster_api.nativetask;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.command.Schema;

/* loaded from: classes40.dex */
public interface INativeGoldTaskManager {
    void awemeShareTaskBundleMark(Bundle bundle, Bundle bundle2);

    void awemeShareTaskBundleMark(Aweme aweme, Bundle bundle, String str);

    void feedProgressAsyncChange(Aweme aweme, Float f);

    String getTaskDoing(String str);

    void otherBusinessShareTaskStart(Aweme aweme);

    void parseCommandSchema(Schema schema);

    void setTaskDoing(String str, String str2);
}
