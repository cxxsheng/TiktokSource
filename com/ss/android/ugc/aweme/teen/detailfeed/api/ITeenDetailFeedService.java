package com.ss.android.ugc.aweme.teen.detailfeed.api;

import android.view.View;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes22.dex */
public interface ITeenDetailFeedService {
    void openMineWorkDetailFeed(View view, String str, String str2, ViewModel viewModel);

    void openMineWorkDetailFeed(View view, String str, List<? extends Aweme> list);
}
