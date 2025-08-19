package com.ss.android.ugc.aweme.xtab.old;

import X.C914370ZnE;
import X.C914380ZnF;
import X.C932530aGW;
import X.InterfaceC1659530tB6;
import X.InterfaceC914390ZnG;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.LiveMoreEntranceFloatWindowModel;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperiment;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveOldMultiTabFloatWindowComponent extends AbsFeedComponent {
    public long j;
    public long k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveOldMultiTabFloatWindowComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
    }

    public final void LJJZ() {
        Room roomLIZ;
        InterfaceC914390ZnG liveMultiTabNewService;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (roomLIZ = AwemeUtilsKt.LIZ(currentAweme)) != null) {
            long roomId = roomLIZ.getRoomId();
            this.k = roomId;
            if (roomId == this.j) {
                FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (liveMultiTabNewService = liveService.getLiveMultiTabNewService()) != null) {
                    ((C914370ZnE) liveMultiTabNewService).LIZIZ(fragmentActivityLJJLIIJ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("same cell, tryStopMultiTabFloatWindow, currentFloatRoomId:");
                sb.append(this.j);
                C932530aGW.LJ("LiveOldMultiTabFloatWindowComponent", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        InterfaceC914390ZnG liveMultiTabNewService;
        InterfaceC914390ZnG liveMultiTabNewService2;
        super.onResume();
        LJJZ();
        if (LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LIZIZ() && getNullableActivity() != null) {
            FragmentActivity nullableActivity = getNullableActivity();
            LiveMoreEntranceFloatWindowModel liveMoreEntranceFloatWindowModel = C914380ZnF.LIZ;
            if (liveMoreEntranceFloatWindowModel != null) {
                if (this.k != liveMoreEntranceFloatWindowModel.getRoom().getRoomId()) {
                    this.j = liveMoreEntranceFloatWindowModel.getRoom().getRoomId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryShowMultiTabFloatWindow ");
                    sb.append(liveMoreEntranceFloatWindowModel);
                    sb.append(", currentFloatRoomId:");
                    sb.append(this.j);
                    C932530aGW.LJ("LiveOldMultiTabFloatWindowComponent", StringBuilderCache.release(sb));
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null && (liveMultiTabNewService2 = liveService.getLiveMultiTabNewService()) != null) {
                        ((C914370ZnE) liveMultiTabNewService2).LIZ(nullableActivity, new HashMap(), null);
                    }
                } else {
                    C932530aGW.LJ("LiveOldMultiTabFloatWindowComponent", "tryShowMultiTabFloatWindow start same so ignore");
                }
            }
            if (this.j > 0) {
                FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
                ILiveService liveService2 = TTLiveService.getLiveService();
                if (liveService2 != null && (liveMultiTabNewService = liveService2.getLiveMultiTabNewService()) != null) {
                    ((C914370ZnE) liveMultiTabNewService).LIZIZ(fragmentActivityLJJLIIJ);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryStopMultiTabFloatWindow ");
                sb2.append(liveMoreEntranceFloatWindowModel);
                sb2.append(", currentFloatRoomId:");
                sb2.append(this.j);
                C932530aGW.LJ("LiveOldMultiTabFloatWindowComponent", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        LJJZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveOldMultiTabFloatWindowComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
