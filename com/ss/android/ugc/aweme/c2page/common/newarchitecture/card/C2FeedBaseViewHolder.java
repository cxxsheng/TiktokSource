package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card;

import X.C09HB;
import X.C1B63;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes42.dex */
public class C2FeedBaseViewHolder extends C2ItemViewHolder {
    public final C2Card h;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return this.h.LJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return this.h.LJJIJLIJ();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final boolean h2() {
        return this.h.LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() {
        this.h.LJJIJ();
    }

    /* renamed from: com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder$1, reason: invalid class name */
    /* loaded from: classes39.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Integer> {
        public AnonymousClass1(Object obj) {
            super(0, obj, C2FeedBaseViewHolder.class, "getAdapterPosition", "getAdapterPosition()I", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(((RecyclerView.ViewHolder) this.receiver).getAdapterPosition());
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder$2, reason: invalid class name */
    /* loaded from: classes39.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Integer> {
        public AnonymousClass2(Object obj) {
            super(0, obj, C2FeedBaseViewHolder.class, "getLayoutPosition", "getLayoutPosition()I", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(((RecyclerView.ViewHolder) this.receiver).getLayoutPosition());
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Float> {
        public AnonymousClass3(Object obj) {
            super(0, obj, C2FeedBaseViewHolder.class, "getVisiblePct", "getVisiblePct()F", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            float fLJI;
            OScrollStateHelper oScrollStateHelperLJIIJJI;
            C2FeedBaseViewHolder c2FeedBaseViewHolder = (C2FeedBaseViewHolder) this.receiver;
            C1B63 c1b63 = c2FeedBaseViewHolder.h.LJIJ().c.getViewContext().LIZ;
            if (c1b63 != null && (oScrollStateHelperLJIIJJI = c1b63.LJIIJJI()) != null) {
                fLJI = oScrollStateHelperLJIIJJI.LJI(c2FeedBaseViewHolder);
            } else {
                fLJI = 0.0f;
            }
            return Float.valueOf(fLJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        this.h.LJJII(contextState);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
        this.h.LJJIFFI(contextState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2FeedBaseViewHolder(C2Card card, View itemView, IC2DisplayListener displayListener) {
        super(itemView, displayListener);
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        this.h = card;
        C2CardContext c2CardContextLJIJ = card.LJIJ();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        c2CardContextLJIJ.getClass();
        c2CardContextLJIJ.g = anonymousClass1;
        C2CardContext c2CardContextLJIJ2 = card.LJIJ();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        c2CardContextLJIJ2.getClass();
        c2CardContextLJIJ2.h = anonymousClass2;
        C2CardContext c2CardContextLJIJ3 = card.LJIJ();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(this);
        c2CardContextLJIJ3.getClass();
        c2CardContextLJIJ3.f8796m = anonymousClass3;
        C2CardContext c2CardContextLJIJ4 = card.LJIJ();
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(this) { // from class: com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder.4
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C2ItemViewHolder) this.receiver).c;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2ItemViewHolder) this.receiver).c = (Integer) obj;
            }
        };
        c2CardContextLJIJ4.getClass();
        c2CardContextLJIJ4.f = mutablePropertyReference0Impl;
        C2CardContext c2CardContextLJIJ5 = card.LJIJ();
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(this) { // from class: com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder.5
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Long.valueOf(((C2ItemViewHolder) this.receiver).g);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((C2ItemViewHolder) this.receiver).g = ((Number) obj).longValue();
            }
        };
        c2CardContextLJIJ5.getClass();
        c2CardContextLJIJ5.i = mutablePropertyReference0Impl2;
        this.e = card.f8795m;
    }
}
