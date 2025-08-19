package com.ss.android.ugc.aweme.services.publish;

import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public interface IOuterToolsService {
    void addXTAnchorPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> arrayList);

    PublishCallback createPublishTaskCallback();
}
