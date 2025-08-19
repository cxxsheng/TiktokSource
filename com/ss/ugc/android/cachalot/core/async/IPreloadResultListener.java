package com.ss.ugc.android.cachalot.core.async;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.api.TaskInfo;

/* loaded from: classes46.dex */
public interface IPreloadResultListener {
    void onBind(boolean z, TaskInfo taskInfo, Integer num, RecyclerView.ViewHolder viewHolder, int i);

    void onCacheRecycled(TaskInfo taskInfo);
}
