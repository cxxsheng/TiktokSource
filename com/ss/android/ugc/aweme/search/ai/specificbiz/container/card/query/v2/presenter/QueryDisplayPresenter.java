package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter;

import X.C01I3;
import X.C1203130hIy;
import X.C1206270hO2;
import X.C1207240hPb;
import X.C896590Yze;
import X.C896600Yzf;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class QueryDisplayPresenter extends BaseQueryCardPresenter {
    public final boolean g;
    public final C896590Yze h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 625));

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter
    public final void Y(QueryBindingStateViewModel.BindStat data) {
        boolean z;
        Integer numValueOf;
        int iRoundToInt;
        Integer num;
        C896600Yzf c896600Yzf;
        AiCardClientDataHolder localData;
        Intrinsics.checkNotNullParameter(data, "data");
        if (C1206270hO2.LIZ[data.ordinal()] == 1) {
            C1203130hIy c1203130hIy = (C1203130hIy) this.i.getValue();
            if (c1203130hIy != null && c1203130hIy.Zk1()) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePadding showSelectable=");
            sb.append(z);
            sb.append(' ');
            SearchAiQueryData searchAiQueryDataU = U();
            AiContainerScene aiContainerScene = null;
            if (searchAiQueryDataU != null && (localData = searchAiQueryDataU.getLocalData()) != null) {
                numValueOf = Integer.valueOf(localData.a);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            if (!C01I3.LIZ() && !this.g) {
                String stringValue = ABManager.getInstance().getStringValue(true, "search_ai_query_style", 31744, "blue_bubble");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                if (Intrinsics.areEqual("gray_bubble", stringValue)) {
                    C1207240hPb c1207240hPb = (C1207240hPb) this.b;
                    if (c1207240hPb != null && (c896600Yzf = c1207240hPb.e) != null) {
                        aiContainerScene = c896600Yzf.LIZIZ;
                    }
                    if (aiContainerScene == AiContainerScene.AI_ORIGINAL_PAGE) {
                        float f = 10;
                        getView().setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        return;
                    } else {
                        float f2 = 20;
                        getView().setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        return;
                    }
                }
                float f3 = 12;
                getView().setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            C896590Yze c896590Yze = this.h;
            if (c896590Yze != null && (num = c896590Yze.LJIIIZ) != null) {
                iRoundToInt = num.intValue();
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (z) {
                getView().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                float f4 = 20;
                getView().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
    }

    public QueryDisplayPresenter(boolean z, C896590Yze c896590Yze) {
        this.g = z;
        this.h = c896590Yze;
    }
}
