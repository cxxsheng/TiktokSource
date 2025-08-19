package com.bytedance.ies.ugc.aweme.learning.api;

import X.C19258610Fx;
import X.C1AIX;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.lego.Lego;
import java.util.Map;

/* loaded from: classes42.dex */
public interface ILearningService {
    void addLearningCacheTask(Lego.Transaction transaction);

    Fragment getFeedLearningFragment();

    AbsGlobalNitaView getFeedLearningFragmentNitaView();

    Map<String, Object> getLearningCrossPlatformMethod(IESJsBridge iESJsBridge);

    C19258610Fx getRouteParams();

    void playVideoAndTriggerActivity(String str, long j);

    void setLoading(C1AIX c1aix);
}
