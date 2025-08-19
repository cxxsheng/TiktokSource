package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect;

import X.C1091080eOF;
import X.C841600Wt9;
import X.InterfaceC414700G7t;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPEffectHideModule extends LongPressPanelAbsModule implements InterfaceC414700G7t {
    public final NewFaceSticker g;
    public final boolean h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPEffectHideModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_EFFECT_HIDE;
    }

    @Override // X.InterfaceC414700G7t
    public final void onSuccess() {
        int i;
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        if (this.h) {
            i = R.string.__res_0x7f111c6a;
        } else {
            i = R.string.__res_0x7f111aa7;
        }
        DmtToast.makeNeutralToast(fragmentActivityLIZIZ, i).show();
        String id = this.g.getId();
        if (id == null) {
            id = "";
        }
        EventBusWrapper.post(new C1091080eOF(id, false));
    }

    public LPPEffectHideModule(NewFaceSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.g = sticker;
        this.h = sticker.isHidden();
    }

    @Override // X.InterfaceC414700G7t
    public final void onFail(int i, String str) {
        int i2;
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        if (this.h) {
            i2 = R.string.__res_0x7f111c6c;
        } else {
            i2 = R.string.__res_0x7f111aa9;
        }
        String string = fragmentActivityLIZIZ.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            if (str == null) {
                str = "";
            }
            string = str;
        }
        DmtToast.makeNeutralToast(LJIJ().LIZIZ(), string).show();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        NewFaceSticker sticker = this.g;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (sticker.isHidden()) {
            i = R.string.__res_0x7f111c6b;
        } else {
            i = R.string.__res_0x7f111aa8;
        }
        longPressPanelCommonItemViewLIZ.d2(i);
        NewFaceSticker sticker2 = this.g;
        Intrinsics.checkNotNullParameter(sticker2, "sticker");
        if (sticker2.isHidden()) {
            i2 = R.drawable.__res_0x7f082c5e;
        } else {
            i2 = R.drawable.__res_0x7f082c64;
        }
        longPressPanelCommonItemViewLIZ.T1(i2, false);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 457));
        return longPressPanelCommonItemViewLIZ;
    }
}
