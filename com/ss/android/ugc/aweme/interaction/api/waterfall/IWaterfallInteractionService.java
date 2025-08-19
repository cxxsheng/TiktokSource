package com.ss.android.ugc.aweme.interaction.api.waterfall;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes12.dex */
public interface IWaterfallInteractionService {
    void buildCommentViewManager(LifecycleOwner lifecycleOwner);

    QUIModule getDiggCommentListModule(int i);

    QUIModule getInteractionCommentModule(int i);

    QUIModule getInteractionDiggModule(Context context, int i);
}
