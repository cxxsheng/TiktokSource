package com.ss.android.ugc.aweme.im.business.chat.feature.announcement;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public final class GroupAnnouncementUI extends AnnouncementUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementUI, com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public AnnounceLogic provideLogic() {
        return new GroupAnnouncementLogic(getInjectionAware());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAnnouncementUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
