package com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.flashmob;

import X.AbstractC1676830td0;
import X.C8400039v;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.CreationFeedCardMigrate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CreationChallengeFeedCardComponent extends AbstractC1676830td0 {
    public final InterfaceC1659530tB6 b;
    public final String c;
    public final Lazy d;

    @Override // X.AbstractC1676830td0
    public boolean filterCardOnRecommendRefresh(Aweme aweme) {
        if (!((Boolean) this.d.getValue()).booleanValue() || !Intrinsics.areEqual(CreationFeedCardMigrate.LIZIZ().LIZLLL(), Boolean.TRUE) || CreationFeedCardMigrate.LIZ(this.c) == null) {
            return true;
        }
        return C8400039v.LIZ(this.c);
    }

    public CreationChallengeFeedCardComponent(InterfaceC1659530tB6 feedContext, String scene) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.b = feedContext;
        this.c = scene;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 181));
    }
}
