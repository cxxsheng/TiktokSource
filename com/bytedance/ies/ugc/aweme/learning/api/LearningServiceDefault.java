package com.bytedance.ies.ugc.aweme.learning.api;

import X.C19258610Fx;
import X.C1AIX;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.lego.Lego;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LearningServiceDefault implements ILearningService {
    public final C19258610Fx LIZ = new C19258610Fx();

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final void addLearningCacheTask(Lego.Transaction transaction) {
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final AbsGlobalNitaView getFeedLearningFragmentNitaView() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final void playVideoAndTriggerActivity(String str, long j) {
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final void setLoading(C1AIX vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final C19258610Fx getRouteParams() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final Fragment getFeedLearningFragment() {
        return new Fragment();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final Map<String, Object> getLearningCrossPlatformMethod(IESJsBridge iESJsBridge) {
        return MapsKt__MapsKt.emptyMap();
    }
}
