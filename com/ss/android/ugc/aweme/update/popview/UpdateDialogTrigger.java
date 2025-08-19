package com.ss.android.ugc.aweme.update.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes33.dex */
public final class UpdateDialogTrigger implements Trigger {
    public static final UpdateDialogTrigger LIZ = new UpdateDialogTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
