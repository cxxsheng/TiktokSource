package com.ss.android.ugc.aweme.feed;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class InterceptVideoPlayDefault implements IInterceptVideoPlay {
    @Override // com.ss.android.ugc.aweme.feed.IInterceptVideoPlay
    public final boolean LIZ(FragmentActivity fragmentActivity, String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.IInterceptVideoPlay
    public final void LIZIZ(boolean z, String eventType, String owner, FragmentActivity fragmentActivity, boolean z2, boolean z3, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(owner, "owner");
    }
}
