package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect;

import X.C1090990eO6;
import X.C1091080eOF;
import X.C841600Wt9;
import X.InterfaceC1369005Hh;
import X.InterfaceC414700G7t;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPEffectCoverModule extends LongPressPanelAbsModule implements InterfaceC414700G7t, InterfaceC1369005Hh {
    public static final /* synthetic */ int k = 0;
    public Aweme g;
    public NewFaceSticker h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 488));
    public final LPPFeedbackAndControlSpace j = LPPFeedbackAndControlSpace.PRIORITY_EFFECT_COVER;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPEffectCoverModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.j;
    }

    @Override // X.InterfaceC1369005Hh
    public final void LJIIL() {
        LJJJJIZL("recall");
    }

    public final boolean LJJJIL() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1369005Hh
    public final void LJIIIIZZ() {
        if (LJJJJI()) {
            ToolsDetailServiceImpl.LJJIJIIJI().LJ(LJJIZ(), LJJIL(), true, this);
            LJJJJIZL("cancel_confirm");
        }
    }

    public final String LJJIL() {
        String aid;
        String coverAwemeId;
        NewFaceSticker newFaceSticker = this.h;
        if (newFaceSticker == null || (coverAwemeId = newFaceSticker.getCoverAwemeId()) == null) {
            Aweme aweme = this.g;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                return "";
            }
            return aid;
        }
        return coverAwemeId;
    }

    public final String LJJIZ() {
        NewFaceStickerBean stickerEntranceInfo;
        String str;
        String effectId;
        NewFaceSticker newFaceSticker = this.h;
        if (newFaceSticker == null || (effectId = newFaceSticker.getEffectId()) == null) {
            Aweme aweme = this.g;
            if (aweme == null || (stickerEntranceInfo = aweme.getStickerEntranceInfo()) == null || (str = stickerEntranceInfo.id) == null) {
                return "";
            }
            return str;
        }
        return effectId;
    }

    public final boolean LJJJJI() {
        if (LJJIZ().length() > 0 && LJJIL().length() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC414700G7t
    public final void onSuccess() {
        int i;
        Aweme aweme = getAweme();
        if (aweme != null) {
            aweme.selectedAsEffectCover = !LJJJIL();
        }
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        if (LJJJIL()) {
            i = R.string.__res_0x7f111a72;
        } else {
            i = R.string.__res_0x7f111a73;
        }
        DmtToast.makeNeutralToast(fragmentActivityLIZIZ, i).show();
        EventBusWrapper.post(new C1091080eOF(LJJIZ(), Intrinsics.areEqual(LJIL().LIZJ(), "long_press")));
    }

    public final void LJJJJIZL(String str) {
        Aweme aweme;
        String uid;
        User author;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("group_id", LJJIL());
        eventMapBuilderNewBuilder.appendParam("prop_id", LJJIZ());
        NewFaceSticker newFaceSticker = this.h;
        if ((newFaceSticker == null || (uid = newFaceSticker.getOwnerId()) == null) && ((aweme = getAweme()) == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null)) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("set_prop_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPEffectCoverModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPEffectCoverModule", "mobClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC414700G7t
    public final void onFail(int i, String str) {
        int i2;
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        if (LJJJIL()) {
            i2 = R.string.__res_0x7f111bf6;
        } else {
            i2 = R.string.__res_0x7f111c2a;
        }
        DmtToast.makeNeutralToast(fragmentActivityLIZIZ, i2).show();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        NewFaceSticker newFaceSticker;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        if (Intrinsics.areEqual(LJIL().g, "prop_list")) {
            C1090990eO6 c1090990eO6 = LJIL().o;
            if (c1090990eO6 != null && (newFaceSticker = c1090990eO6.LIZ) != null && newFaceSticker.hasDynamicCover()) {
                longPressPanelCommonItemViewLIZ.e2("移除特效封面");
                longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082e8e, false);
            } else {
                longPressPanelCommonItemViewLIZ.e2("设置特效封面");
                longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082e8d, false);
            }
        } else {
            Aweme aweme = getAweme();
            if (aweme != null && aweme.selectedAsEffectCover) {
                longPressPanelCommonItemViewLIZ.e2("移除特效封面");
                longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082e8e, false);
            } else {
                longPressPanelCommonItemViewLIZ.e2("设置特效封面");
                longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082e8d, false);
            }
        }
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 456));
        return longPressPanelCommonItemViewLIZ;
    }
}
