package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import X.AbstractC2235581CVd;
import X.AbstractC892640YtH;
import X.C1186230gri;
import X.C893960YvP;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.discover.model.SearchScrollerViewModel;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateScrollAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchIntermediateScrollAbility extends AbstractC892640YtH {
    public AnnieXLynxView f;
    public boolean g;
    public boolean h;
    public String i;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 933));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 982));
    public final String e = "SearchIntermediateScrollAbility";
    public final C1186230gri j = new JsEventSubscriber() { // from class: X.0gri
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            boolean z;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "middle_page_pullup_visible_change")) {
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("containerID");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, this.a.i)) {
                    SearchIntermediateScrollAbility searchIntermediateScrollAbility = this.a;
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null) {
                        z = params2.getBoolean("visible");
                    } else {
                        z = false;
                    }
                    searchIntermediateScrollAbility.h = z;
                    SearchIntermediateScrollAbility searchIntermediateScrollAbility2 = this.a;
                    boolean z2 = searchIntermediateScrollAbility2.h;
                    if (!Intrinsics.areEqual(((SearchScrollerViewModel) searchIntermediateScrollAbility2.d.getValue()).al1().getValue(), Boolean.valueOf(z2))) {
                        ((SearchScrollerViewModel) searchIntermediateScrollAbility2.d.getValue()).al1().setValue(Boolean.valueOf(z2));
                    }
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.e;
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventCenter.unregisterJsEventSubscriber("middle_page_pullup_visible_change", this.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        AnnieXLynxModel annieXLynxModel;
        final LynxFoldViewNG lynxFoldViewNG;
        AbstractC2235581CVd abstractC2235581CVd;
        AppBarLayout appBarLayout;
        AnnieXLynxView annieXLynxView = this.f;
        String sessionId = null;
        if (annieXLynxView != null) {
            lynxBaseUIFindUIByIdSelector = annieXLynxView.findUIByIdSelector("foldview-page");
        } else {
            lynxBaseUIFindUIByIdSelector = null;
        }
        if ((lynxBaseUIFindUIByIdSelector instanceof LynxFoldViewNG) && (lynxFoldViewNG = (LynxFoldViewNG) lynxBaseUIFindUIByIdSelector) != null && (abstractC2235581CVd = (AbstractC2235581CVd) lynxFoldViewNG.getView()) != null && (appBarLayout = abstractC2235581CVd.getAppBarLayout()) != null) {
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0grj
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    int height;
                    AbstractC2235581CVd abstractC2235581CVd2;
                    CollapsingToolbarLayout collapsingToolbarLayout;
                    int i2 = -i;
                    LynxFoldViewNG lynxFoldViewNG2 = lynxFoldViewNG;
                    boolean z = false;
                    if (lynxFoldViewNG2 != null && (abstractC2235581CVd2 = (AbstractC2235581CVd) lynxFoldViewNG2.getView()) != null && (collapsingToolbarLayout = abstractC2235581CVd2.getCollapsingToolbarLayout()) != null) {
                        height = collapsingToolbarLayout.getHeight();
                    } else {
                        height = 0;
                    }
                    if (i2 >= height) {
                        z = true;
                    }
                    SearchIntermediateScrollAbility searchIntermediateScrollAbility = this;
                    if (z == searchIntermediateScrollAbility.g) {
                        return;
                    }
                    searchIntermediateScrollAbility.g = z;
                    ((SearchScrollerViewModel) searchIntermediateScrollAbility.d.getValue()).Zk1().setValue(Boolean.valueOf(z));
                }
            });
        }
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null) {
            sessionId = annieXLynxModel.getSessionId();
        }
        this.i = sessionId;
        EventCenter.registerJsEventSubscriber("middle_page_pullup_visible_change", this.j);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
        this.f = annieXLynxView;
    }
}
