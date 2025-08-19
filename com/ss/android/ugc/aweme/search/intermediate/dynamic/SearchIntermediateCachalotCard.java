package com.ss.android.ugc.aweme.search.intermediate.dynamic;

import X.C1169230gQI;
import X.C1169240gQJ;
import X.C1169420gQb;
import X.C890070Yp8;
import X.C893560Yul;
import X.C893960YvP;
import X.InterfaceC889970Yoy;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.intermediate.AbsSearchIntermediateCachalotCard;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchIntermediateCachalotCard extends AbsSearchIntermediateCachalotCard implements InterfaceC889970Yoy {
    public final CachalotContext c;
    public final Lazy d;
    public final View e;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.e;
    }

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardContext LJIIJJI() {
        return LJJLIIIJJI().h;
    }

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardEngine LJLILLLLZI() {
        return LJJLIIIJJI().i;
    }

    public final C893560Yul LJJLIIIJJI() {
        return (C893560Yul) this.d.getValue();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterAsyncBind() {
        super.afterAsyncBind();
        LJJLIIIJJI().LLI();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        LJJLIIIJJI().onViewRecycled();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchIntermediateCachalotCard(CachalotContext cachalotContext, ViewGroup parent) {
        super(cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.c = cachalotContext;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS546S0200000_21(this, parent, 89));
        View itemView = LJJLIIIJJI().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.e = itemView;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        FragmentActivity fragmentActivity;
        C1169230gQI c1169230gQILIZIZ;
        DynamicCardData dynamicCardData = (DynamicCardData) obj;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#onBindData");
        }
        try {
            Context context = this.c.LIZJ;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            C1169240gQJ c1169240gQJLIZ = C1169420gQb.LIZ(fragmentActivity);
            if (c1169240gQJLIZ != null && (c1169230gQILIZIZ = c1169240gQJLIZ.LIZIZ()) != null) {
                c1169230gQILIZIZ.LIZJ(Long.valueOf(System.currentTimeMillis()));
            }
            if (dynamicCardData != null) {
                LJJLIIIJJI().a = getHost();
                LJJLIIIJJI().t2(new C893960YvP(dynamicCardData, null, null, null, null, 125), getBindPosition());
            }
            C890070Yp8.LIZ = 0;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#onBindData");
            }
        }
    }
}
