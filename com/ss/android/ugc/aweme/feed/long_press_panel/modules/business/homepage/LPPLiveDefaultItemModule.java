package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1090600eNT;
import X.C1092860eR7;
import X.C1621630sBy;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPLiveDefaultItemModule extends LongPressPanelAbsModule {
    public final C1092860eR7 g;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPLiveDefaultItemModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        C1092860eR7 c1092860eR7 = this.g;
        return new C1090600eNT(c1092860eR7.LIZIZ, c1092860eR7.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
        Function0<Unit> function0 = this.g.LJIIIIZZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public LPPLiveDefaultItemModule(C1092860eR7 longPressItem) {
        Intrinsics.checkNotNullParameter(longPressItem, "longPressItem");
        this.g = longPressItem;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        String str = this.g.LJI;
        if (str == null) {
            str = "";
        }
        longPressPanelCommonItemViewLIZ.e2(str);
        Drawable drawableLJIIJJI = this.g.LJFF;
        if (drawableLJIIJJI == null) {
            drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f082b49);
        }
        Intrinsics.checkNotNull(drawableLJIIJJI);
        longPressPanelCommonItemViewLIZ.V1(drawableLJIIJJI, this.g.LIZLLL);
        if (!this.g.LJ) {
            longPressPanelCommonItemViewLIZ.f2();
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 438));
        Function1<? super Function1<? super Map<String, ? extends Object>, Unit>, Unit> function1 = this.g.LJIIIZ;
        if (function1 != null) {
            function1.invoke(new ALambdaS497S0200000_24(longPressPanelCommonItemViewLIZ, this, 87));
        }
        return longPressPanelCommonItemViewLIZ;
    }
}
