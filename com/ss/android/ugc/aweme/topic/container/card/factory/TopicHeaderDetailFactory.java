package com.ss.android.ugc.aweme.topic.container.card.factory;

import X.AbstractC878530YRs;
import X.C0Z68;
import X.C1329580kav;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicHeaderDetailCardStruct;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class TopicHeaderDetailFactory extends AbstractC878530YRs<TopicHeaderDetailCardStruct> {
    public static volatile TopicHeaderDetailFactory LIZJ;
    public final String LIZIZ = "3001";

    public static TopicHeaderDetailFactory LIZ() {
        if (LIZJ == null) {
            synchronized (TopicHeaderDetailFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new TopicHeaderDetailFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    public static final class TopicHeaderDetailCard extends AbstractCachalotCard<TopicHeaderDetailCardStruct> implements C0Z68 {
        public final ViewGroup e;
        public final Lazy f;
        public final C1329580kav g;

        @Override // X.C0Z68
        public final void LJIJJLI() {
        }

        @Override // X.C0Z68
        public final void LJJIJIL() {
        }

        @Override // X.C0Z68
        public final void LJIL() {
            this.g.LIZLLL = false;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final View getView() {
            Object value = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (View) value;
        }

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final void onBindData(Object obj, JSONObject jSONObject) {
            this.g.LIZIZ((TopicHeaderDetailCardStruct) obj);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopicHeaderDetailCard(CachalotContext cachalotContext, ViewGroup parent) {
            super(cachalotContext);
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.e = parent;
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 438));
            this.g = new C1329580kav(getView());
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TopicHeaderDetailCard(cachalotContext, parent);
    }
}
