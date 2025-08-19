package com.bytedance.locallife.aweme.groupon.guesslike.detail;

import X.C03B7;
import X.C997310bx0;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.bizmodule.common.detail.GuessLikeInnerFeedParam;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeInnerMobExtension extends DetailFeedMobExtension<GuessLikeInnerFeedParam> {
    public static final C997310bx0 Companion = new C997310bx0();

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: X.0byL
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Map<String, String> getCommonParams(Aweme aweme) {
        C997310bx0 c997310bx0 = Companion;
        GuessLikeInnerFeedParam guessLikeInnerFeedParam = (GuessLikeInnerFeedParam) getFeedParam();
        c997310bx0.getClass();
        Map<String, String> mapLIZ = C997310bx0.LIZ(aweme, guessLikeInnerFeedParam);
        mapLIZ.put("show_order", String.valueOf(getFeedContext().feedDataContext().getCurrentPosition() + 1));
        return mapLIZ;
    }

    private final void mobInnerVideoParams(C03B7 c03b7, Aweme aweme) {
        for (Map.Entry<String, String> entry : getCommonParams(aweme).entrySet()) {
            c03b7.LIZJ(entry.getValue(), entry.getKey(), false, "default");
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        mobInnerVideoParams(trackParams, aweme);
    }
}
