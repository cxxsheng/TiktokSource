package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect;

import X.C405120Fnn;
import X.C841600Wt9;
import X.InterfaceC414700G7t;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LPPTemplateHideModule extends LongPressPanelAbsModule implements InterfaceC414700G7t {
    public final MaterialStruct g;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPTemplateHideModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_TEMPLATE_HIDE;
    }

    public final boolean LJJIL() {
        Long lLJIIJ = this.g.LJIIJ();
        if (lLJIIJ != null && lLJIIJ.longValue() == 3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC414700G7t
    public final void onSuccess() {
        int i;
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        if (!LJJIL()) {
            i = R.string.__res_0x7f111c6a;
        } else {
            i = R.string.__res_0x7f111aa7;
        }
        DmtToast.makeNeutralToast(fragmentActivityLIZIZ, i).show();
        String strLJFF = this.g.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        EventBusWrapper.post(new C405120Fnn(strLJFF));
    }

    public LPPTemplateHideModule(MaterialStruct material) {
        Intrinsics.checkNotNullParameter(material, "material");
        this.g = material;
    }

    @Override // X.InterfaceC414700G7t
    public final void onFail(int i, String str) {
        int i2;
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        if (!LJJIL()) {
            i2 = R.string.__res_0x7f111c6c;
        } else {
            i2 = R.string.__res_0x7f111aa9;
        }
        DmtToast.makeNeutralToast(fragmentActivityLIZIZ, i2).show();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        MaterialStruct template = this.g;
        Intrinsics.checkNotNullParameter(template, "template");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilder.appendParam("enter_method", "long_press");
        eventMapBuilder.appendParam("template_id", template.LJFF());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("template_management_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPTemplateHideModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPTemplateHideModule$Companion", "mobTemplateLongPress", "(Lcom/ss/android/ugc/aweme/material/model/MaterialStruct;)V", "0");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        MaterialStruct template2 = this.g;
        Intrinsics.checkNotNullParameter(template2, "template");
        Long lLJIIJ = template2.LJIIJ();
        if (lLJIIJ != null && lLJIIJ.longValue() == 3) {
            i = R.string.__res_0x7f111c6b;
        } else {
            i = R.string.__res_0x7f111aaa;
        }
        longPressPanelCommonItemViewLIZ.d2(i);
        MaterialStruct template3 = this.g;
        Intrinsics.checkNotNullParameter(template3, "template");
        Long lLJIIJ2 = template3.LJIIJ();
        if (lLJIIJ2 != null && lLJIIJ2.longValue() == 3) {
            i2 = R.drawable.__res_0x7f082c5e;
        } else {
            i2 = R.drawable.__res_0x7f082c64;
        }
        longPressPanelCommonItemViewLIZ.T1(i2, false);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS912S0100000_28(this, 109));
        return longPressPanelCommonItemViewLIZ;
    }
}
