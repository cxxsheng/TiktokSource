package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public interface IMemoriesLaunchService {
    Object getMemoriesPlayerView(ViewGroup viewGroup, Object obj);

    int getPastMemoryLaunchTime(String str);

    void startEditPage(FragmentActivity fragmentActivity, LaunchConfig launchConfig, String str, String str2, IStartEditPageCallback iStartEditPageCallback);

    void startMemoriesFeedsPage(FragmentActivity fragmentActivity, LaunchConfig launchConfig, Function1<? super Boolean, Unit> function1);

    void startMemoriesFeedsPage(FragmentActivity fragmentActivity, List<? extends Aweme> list);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void startMemoriesFeedsPage$default(IMemoriesLaunchService iMemoriesLaunchService, FragmentActivity fragmentActivity, LaunchConfig launchConfig, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    function1 = null;
                }
                iMemoriesLaunchService.startMemoriesFeedsPage(fragmentActivity, launchConfig, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startMemoriesFeedsPage");
        }
    }
}
