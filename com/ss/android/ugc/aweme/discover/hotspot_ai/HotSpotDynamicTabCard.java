package com.ss.android.ugc.aweme.discover.hotspot_ai;

import X.C0ZEZ;
import X.C0ZFA;
import X.C1185240gq7;
import X.C1193510h3S;
import X.InterfaceC1193530h3U;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HotSpotDynamicTabCard extends SearchCommonCard<SearchMixFeed> implements C0ZFA {
    public final Lazy z;

    @Override // X.C0ZFA
    public final void onScrollStateChanged(int i) {
    }

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return this.z.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View itemView = ((RecyclerView.ViewHolder) this.z.getValue()).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0ZEZ.LIZIZ(getContext(), this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0ZEZ.LIZIZ(getContext(), this);
        C0ZEZ.LIZ(getContext(), this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotDynamicTabCard(ViewGroup parent, CachalotContext context) {
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(parent, context, 6));
    }

    @Override // X.C0ZFA
    public final void LIZIZ(int i, int i2) {
        boolean z;
        InterfaceC1193530h3U interfaceC1193530h3U;
        try {
            C1185240gq7 c1185240gq7 = (C1185240gq7) this.z.getValue();
            if (getCardLocationHelper().getCardTop() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (c1185240gq7.k != z) {
                c1185240gq7.k = z;
                C1193510h3S c1193510h3S = c1185240gq7.i.LJI;
                String strLIZ = c1193510h3S.LIZ();
                if (strLIZ != null && (interfaceC1193530h3U = c1193510h3S.LIZJ) != null) {
                    interfaceC1193530h3U.LJFF(strLIZ, z);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.hotspot_ai.HotSpotDynamicTabCard", "oscr3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7  */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(java.lang.Object r17, org.json.JSONObject r18) {
        /*
            Method dump skipped, instructions count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTabCard.onBindData(java.lang.Object, org.json.JSONObject):void");
    }
}
