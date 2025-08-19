package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center;

import X.C13T3;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DownloadCenterMobComponent extends AbsFeedComponent {
    public ActivityStack.OnAppBackGroundListener j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "DownloadCenterMobComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C13T3.LJFF(3, "offline_mode_management_page", "click_button");
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = this.j;
        if (onAppBackGroundListener != null) {
            ActivityStack.removeAppBackGroundListener(onAppBackGroundListener);
        }
        this.j = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadCenterMobComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C13T3.LJ("offline_mode_management_page");
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = this.j;
        if (onAppBackGroundListener != null) {
            ActivityStack.removeAppBackGroundListener(onAppBackGroundListener);
        }
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener2 = new ActivityStack.OnAppBackGroundListener() { // from class: X.0mau
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                C13T3.LJ("offline_mode_management_page");
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                C13T3.LJFF(3, "offline_mode_management_page", "session_end");
            }
        };
        this.j = onAppBackGroundListener2;
        ActivityStack.addAppBackGroundListener(onAppBackGroundListener2);
    }
}
