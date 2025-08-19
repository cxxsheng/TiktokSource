package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability;

import X.AbstractC892640YtH;
import X.C893960YvP;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiShareAbility extends AbstractC892640YtH {
    public String g;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 654));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 655));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 652));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 653));
    public final AiShareAbility$eventSubscriber$1 h = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability.AiShareAbility$eventSubscriber$1
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00b9, code lost:
        
            if (r5 == com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.QueryState.STREAMING) goto L54;
         */
        /* JADX WARN: Removed duplicated region for block: B:144:0x01d2  */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r18) {
            /*
                Method dump skipped, instructions count: 837
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability.AiShareAbility$eventSubscriber$1.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
        }
    };
    public final List<String> i = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_ai_action_share", "search_ai_action_share_video", "cot_fold_status_did_change"});

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "AiShareAbility";
    }

    public final AiDataHolderViewModel LJIILLIIL() {
        return (AiDataHolderViewModel) this.f.getValue();
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        String sessionId;
        AnnieXLynxModel annieXLynxModel;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null) {
            sessionId = annieXLynxModel.getSessionId();
        } else {
            sessionId = null;
        }
        this.g = sessionId;
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.h);
        }
    }

    public final FragmentActivity LJIILL() {
        Context context;
        Lazy lazy = SearchTool.LIZ;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null) {
            context = dynamicCardContextLJIIJJI.a;
        } else {
            context = null;
        }
        return SearchTool.LJFF(context);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewRecycled() {
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.h);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.h);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJFF(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.h);
        }
    }
}
