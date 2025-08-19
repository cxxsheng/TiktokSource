package com.ss.android.ugc.aweme.out;

import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IOuterToolsService;
import com.ss.android.ugc.aweme.shortvideo.experiment.RecommendCoverAfterPrePublishExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.PublishTaskProgressNotify;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class OuterToolsServiceImpl implements IOuterToolsService {
    public static volatile OuterToolsServiceImpl LIZ;

    public static OuterToolsServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (OuterToolsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new OuterToolsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IOuterToolsService
    public final void addXTAnchorPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IOuterToolsService
    public final PublishCallback createPublishTaskCallback() {
        if (!RecommendCoverAfterPrePublishExperiment.LIZIZ()) {
            return null;
        }
        return PublishTaskProgressNotify.INSTANCE;
    }
}
