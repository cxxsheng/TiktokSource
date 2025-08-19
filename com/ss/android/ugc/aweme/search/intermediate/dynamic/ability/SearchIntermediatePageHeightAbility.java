package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import X.AbstractC892640YtH;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.utility.UIUtils;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediatePageHeightAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes20.dex */
public final class SearchIntermediatePageHeightAbility extends AbstractC892640YtH {
    public final String c = "SearchIntermediatePageHeightAbility";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 932));
    public int e;
    public AnnieXLynxView f;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.c;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
        DynamicDocument dynamicDocument;
        this.f = annieXLynxView;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        View view = null;
        if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null) {
            view = (View) dynamicDocument.LIZ("parentView");
        }
        if ((view instanceof ViewGroup) && view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0hNX
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    SearchIntermediatePageHeightAbility searchIntermediatePageHeightAbility = this.a;
                    int height = view2.getHeight();
                    if (height != searchIntermediatePageHeightAbility.e) {
                        searchIntermediatePageHeightAbility.e = height;
                        AnnieXLynxView annieXLynxView2 = searchIntermediatePageHeightAbility.f;
                        if (annieXLynxView2 != null) {
                            TemplateData templateDataEmpty = TemplateData.empty();
                            templateDataEmpty.put("pageHeight", Integer.valueOf(UIUtils.px2dip((Context) searchIntermediatePageHeightAbility.d.getValue(), height)));
                            annieXLynxView2.updateData(templateDataEmpty);
                        }
                    }
                }
            });
        }
    }
}
