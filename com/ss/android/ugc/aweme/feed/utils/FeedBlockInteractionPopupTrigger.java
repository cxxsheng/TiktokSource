package com.ss.android.ugc.aweme.feed.utils;

import X.AbstractC1279570jIG;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedBlockInteractionPopupTrigger extends CommonForceTrigger {
    public final NonNullPopupInfo LIZ;

    @Override // com.ss.android.ugc.aweme.api.popview.CommonForceTrigger
    public final String LIZ() {
        return "dialog_block_interaction_popup_info";
    }

    @Override // com.ss.android.ugc.aweme.api.popview.CommonForceTrigger, com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return "trigger_user_interaction";
    }

    @Override // com.ss.android.ugc.aweme.api.popview.CommonForceTrigger
    public final AbstractC1279570jIG LIZIZ() {
        return new FeedBlockInteractionPopupHandler(this.LIZ);
    }

    public FeedBlockInteractionPopupTrigger(NonNullPopupInfo popupInfo) {
        Intrinsics.checkNotNullParameter(popupInfo, "popupInfo");
        this.LIZ = popupInfo;
    }
}
