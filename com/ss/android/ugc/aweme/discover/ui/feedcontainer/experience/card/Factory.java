package com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.card;

import X.AbstractC878530YRs;
import X.C0Y0L;
import X.C0Y5Q;
import android.view.ViewGroup;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Factory extends AbstractC878530YRs<C0Y0L> {
    public static volatile Factory LIZIZ;

    public static Factory LIZ() {
        if (LIZIZ == null) {
            synchronized (Factory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new Factory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "16";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext context, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0Y5Q(parent, context);
    }
}
