package com.ss.android.ugc.aweme.feed.digg;

import X.C0XT1;
import X.C853320XSt;
import X.InterfaceC1659530tB6;
import X.InterfaceC852610XQa;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DiggAlienationInfo;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.ugc.aweme.DiggLottie;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedDiggAlienationComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedDiggAlienationComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDiggAlienationComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("feed");
        if (interfaceC852610XQaLIZLLL != null) {
            interfaceC852610XQaLIZLLL.LJ(this.a.getFragmentP(), new C0XT1() { // from class: X.19ai
                @Override // X.C0XT1
                public final int LIZ() {
                    return 10001;
                }

                @Override // X.C0XT1
                public final void LIZIZ(C852660XQf msg) {
                    DiggLottie diggLottie;
                    String gaiyaToken;
                    DiggAlienationInfo diggAlienationInfo;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Aweme currentItem = this.LIZ.a.feedDataContext().getCurrentItem();
                    if (currentItem != null && (diggLottie = currentItem.diggLottie) != null && diggLottie.lottieId != null) {
                        String strLIZLLL = msg.LIZLLL();
                        MainArchCommon mainArchCommon = currentItem.mainArchCommon;
                        if (mainArchCommon != null && (diggAlienationInfo = mainArchCommon.diggAlienationInfo) != null) {
                            gaiyaToken = diggAlienationInfo.getGaiyaToken();
                        } else {
                            gaiyaToken = null;
                        }
                        if (Intrinsics.areEqual(strLIZLLL, gaiyaToken)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("reset double digg: lottieId = ");
                            sb.append(diggLottie.lottieId);
                            ALog.i("FeedDiggComponent", StringBuilderCache.release(sb));
                            diggLottie.lottieId = null;
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        DiggAlienationResManager.LIZJ(this.a.getFeedParamP().getEventType(), list);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        DiggAlienationResManager.LIZJ(this.a.getFeedParamP().getEventType(), list);
    }
}
