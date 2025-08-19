package com.ss.android.ugc.aweme.ad.c2;

import X.AbstractC1572370quW;
import X.InterfaceC1572420qub;
import X.InterfaceC2205301BCr;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class C2AdOuterDelegate implements InterfaceC2205301BCr {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(61));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(223));

    @Override // X.InterfaceC2205301BCr
    public final void LIZJ(InterfaceC1572420qub dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
    }

    @Override // X.InterfaceC2205301BCr
    public final void LIZ(InterfaceC1572420qub dataProvider) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = dataProvider.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "show", null).LJIIIZ();
    }

    @Override // X.InterfaceC2205301BCr
    public final void LIZIZ(InterfaceC1572420qub dataProvider, View.OnClickListener onClickListener) {
        String strOptString;
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Aweme aweme = dataProvider.getAweme();
        Long lValueOf = null;
        ((AbstractC1572370quW) this.LIZ.getValue()).LIZ(dataProvider.LIZ(), aweme, null);
        Map<String, Float> map = CommonAdUtilsKt.LIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null && (componentData = componentDataMap.get("3349")) != null) {
            lValueOf = Long.valueOf(componentData.getId());
        }
        if (lValueOf != null && lValueOf.longValue() == 801388) {
            if (((AbstractC1572370quW) this.LIZIZ.getValue()).LIZ(dataProvider.LIZIZ(), aweme, onClickListener)) {
                View viewLIZJ = dataProvider.LIZJ();
                if (viewLIZJ != null) {
                    viewLIZJ.setVisibility(8);
                }
            } else {
                View viewLIZJ2 = dataProvider.LIZJ();
                if (viewLIZJ2 != null) {
                    viewLIZJ2.setVisibility(0);
                }
            }
        } else {
            ViewGroup viewGroupLIZIZ = dataProvider.LIZIZ();
            if (viewGroupLIZIZ != null) {
                viewGroupLIZIZ.setVisibility(8);
            }
            View viewLIZJ3 = dataProvider.LIZJ();
            if (viewLIZJ3 != null) {
                viewLIZJ3.setVisibility(0);
            }
        }
        JSONObject jSONObjectLJI = CommonAdUtilsKt.LJI(aweme, "3349");
        TextView textView = (TextView) dataProvider.getView();
        if (textView != null && jSONObjectLJI != null && (strOptString = jSONObjectLJI.optString("ad_title")) != null && strOptString.length() != 0) {
            textView.setText(strOptString);
        }
    }
}
