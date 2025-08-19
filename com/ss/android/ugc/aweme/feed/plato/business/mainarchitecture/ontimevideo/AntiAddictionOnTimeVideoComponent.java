package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.ontimevideo;

import X.C2399211IpI;
import X.InterfaceC1659530tB6;
import Y.AObjectS170S0100000_33;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AntiAddictionOnTimeVideoComponent extends AbsFeedComponent {
    public RemindEvent j;
    public final AObjectS170S0100000_33 k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AntiAddictionOnTimeVideoComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        C2399211IpI.LIZIZ.LJJIIZ().removeObserver(this.k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AntiAddictionOnTimeVideoComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new AObjectS170S0100000_33(this, 202);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        RemindEvent remindEvent = this.j;
        if (remindEvent != null && currentAweme != null && currentAweme.isOnTimeVideo()) {
            if (currentAweme.chimeVideoShowTime == null) {
                currentAweme.chimeVideoShowTime = Long.valueOf(System.currentTimeMillis());
            }
            C2399211IpI.LIZIZ.LJIIJ(remindEvent, currentAweme);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("播放整点报时视频：aid=");
            sb.append(currentAweme.getAid());
            sb.append(", desc=");
            sb.append(currentAweme.getDesc());
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LiveData<RemindEvent> liveDataLJJIIZ = C2399211IpI.LIZIZ.LJJIIZ();
        Activity activityP = this.a.getActivityP();
        Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        liveDataLJJIIZ.observe((ComponentActivity) activityP, this.k);
    }
}
