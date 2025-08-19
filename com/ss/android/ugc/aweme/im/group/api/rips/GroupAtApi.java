package com.ss.android.ugc.aweme.im.group.api.rips;

import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;

/* loaded from: classes29.dex */
public interface GroupAtApi extends ExposeApi {
    void atGroupAssistantAI(String str);

    boolean canFullScreenChange();

    void dismiss(boolean z);

    boolean isShowing();

    void setShowing(boolean z);

    void show(int i);

    void showMangoAIAt(int i, String str, String str2, boolean z, String str3, List<Long> list);
}
