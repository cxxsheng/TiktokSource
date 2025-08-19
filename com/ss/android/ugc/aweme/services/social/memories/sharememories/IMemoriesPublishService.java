package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesPublishSettings;
import java.util.ArrayList;

/* loaded from: classes24.dex */
public interface IMemoriesPublishService {
    void toPublishMemories(Activity activity, Aweme aweme, MemoriesPublishSettings memoriesPublishSettings);

    void toPublishMemories(Activity activity, ArrayList<Memento> arrayList, MemoriesPublishSettings memoriesPublishSettings);
}
