package com.bytedance.android.ug.expore.widget.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.main.MainPopViewTrigger;

@TriggerDescription(description = "拍摄页面按返回主页面弹窗引导")
/* loaded from: classes19.dex */
public final class BackRecordPopViewTrigger implements Trigger {
    public static final BackRecordPopViewTrigger LIZ = new BackRecordPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        MainPopViewTrigger mainPopViewTrigger = MainPopViewTrigger.LIZ;
        mainPopViewTrigger.getClass();
        return new String[]{C0LNW.LIZ(mainPopViewTrigger)};
    }
}
