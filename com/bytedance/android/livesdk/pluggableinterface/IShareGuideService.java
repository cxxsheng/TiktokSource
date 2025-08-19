package com.bytedance.android.livesdk.pluggableinterface;

import android.app.Dialog;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livehostapi.business.depend.share.ConversationCoreInfo;
import java.util.List;

/* loaded from: classes34.dex */
public interface IShareGuideService {
    boolean canShowGuide();

    void fetchSortedFansGroupFromServer(String str, long j, LifecycleOwner lifecycleOwner);

    Dialog getAutoRecordNoticeDialog(Context context);

    Dialog getFansGroupDialog(Context context, String str, String str2);

    LiveWidget getShareGuideWidget();

    void markShow(boolean z);

    void notifyEffect(String str, long j, LifecycleOwner lifecycleOwner);

    List<ConversationCoreInfo> returnSortedFansGroup();
}
