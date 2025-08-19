package com.bytedance.ttcjpaysdk.code.fkm.api.experiment;

import android.widget.FrameLayout;
import java.util.List;

/* loaded from: classes45.dex */
public interface ICJFkmHostExperimentApi {
    void clear();

    void refreshCodePolingCode(List<String> list);

    void showBatchCodeListView(FrameLayout frameLayout);

    void showCodePollingTestView(FrameLayout frameLayout);
}
