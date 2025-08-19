package com.ss.android.ugc.aweme.im.business.chat.feature.announcement;

import X.C0BDN;
import X.C1753150vc6;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.widget.ShadowLinearLayout;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public final class GroupAnnounceUINew extends AnnounceUINew implements GroupAnnouncementUIApi {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceUINew, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.GroupAnnouncementUIApi
    public boolean tryResetRemoveTv(int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.GroupAnnouncementUIApi
    public ShadowLinearLayout getShadowLayout() {
        if (getViewInstalled()) {
            return getRootContainer();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public GroupAnnounceLogicNew provideLogic() {
        return new GroupAnnounceLogicNew(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.announcement.GroupAnnouncementUIApi
    public void onFoldStatusChanged(C1753150vc6 foldStatus) {
        Intrinsics.checkNotNullParameter(foldStatus, "foldStatus");
        foldStatusChanged(foldStatus);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAnnounceUINew(InterfaceC1728110uxi ripsContext, C0BDN clickInterceptor) {
        super(ripsContext, clickInterceptor);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(clickInterceptor, "clickInterceptor");
    }
}
