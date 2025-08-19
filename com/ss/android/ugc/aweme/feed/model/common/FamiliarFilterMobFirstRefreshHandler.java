package com.ss.android.ugc.aweme.feed.model.common;

import X.C1020750cYo;
import X.C1023330ccy;
import X.C700290RSe;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarRefactor;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes17.dex */
public final class FamiliarFilterMobFirstRefreshHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    public boolean mobbed;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        if (!this.mobbed) {
            FamiliarRefactor.LIZ(FamiliarRefactor.INSTANCE, this, "mob first refresh");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deduplicateCount = ");
            sb.append(C1023330ccy.LIZJ);
            C700290RSe.LIZ(StringBuilderCache.release(sb), "updatePrivacyMobCount");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deduplicateCount = ");
            sb2.append(C1023330ccy.LJ);
            C700290RSe.LIZ(StringBuilderCache.release(sb2), "updateReduceRecommendMobCount");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("deduplicateCount = ");
            sb3.append(C1023330ccy.LJI);
            C700290RSe.LIZ(StringBuilderCache.release(sb3), "updateUnfollowMobCount");
            this.mobbed = true;
        }
        return Unit.INSTANCE;
    }
}
