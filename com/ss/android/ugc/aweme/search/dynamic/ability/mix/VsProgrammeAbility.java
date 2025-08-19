package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import X.AbstractC892640YtH;
import X.C524680Kb9;
import X.C892750YtS;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.live.livesearch.ILiveMessageManagerForSearch;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class VsProgrammeAbility extends AbstractC892640YtH {
    public boolean c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(512));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 967));

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "VsProgrammeAbility";
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventBusWrapper.unregister(this);
        LJIILL();
    }

    public final void LJIILL() {
        if (!this.c) {
            return;
        }
        ((ILiveMessageManagerForSearch) this.d.getValue()).stopMessage(false);
        this.c = false;
        ILiveMessageManagerForSearch iLiveMessageManagerForSearch = (ILiveMessageManagerForSearch) this.d.getValue();
        iLiveMessageManagerForSearch.removeMessageListener("WebcastVsProgrammeStateControlMessage", (C892750YtS) this.e.getValue());
        iLiveMessageManagerForSearch.release();
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILJJIL(SearchAbilityDispatcher owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LJIILJJIL(owner);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onEvent(C524680Kb9 event) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null) {
            numValueOf = Integer.valueOf(dynamicCardContextLJIIJJI.LIZLLL());
        } else {
            numValueOf = null;
        }
        if (TextUtils.equals(str, String.valueOf(numValueOf))) {
            long j = event.LIZIZ;
            if (LJIIJJI() != null) {
                LJIILL();
                if (!this.c) {
                    this.c = true;
                    ILiveMessageManagerForSearch iLiveMessageManagerForSearch = (ILiveMessageManagerForSearch) this.d.getValue();
                    DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
                    Intrinsics.checkNotNull(dynamicCardContextLJIIJJI2);
                    iLiveMessageManagerForSearch.init(j, dynamicCardContextLJIIJJI2.a, "WebcastVsProgrammeStateControlMessage");
                    iLiveMessageManagerForSearch.addMessageListener("WebcastVsProgrammeStateControlMessage", (C892750YtS) this.e.getValue());
                    if (this.c) {
                        ((ILiveMessageManagerForSearch) this.d.getValue()).startMessage();
                        return;
                    }
                    return;
                }
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
    }
}
