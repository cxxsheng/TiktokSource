package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect;

import X.C1090680eNb;
import X.C1090990eO6;
import X.C10W6;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPTemplateEffectFCModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPTemplateEffectFCModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        MaterialStruct materialStruct;
        NewFaceSticker newFaceSticker;
        ArrayList arrayList = new ArrayList();
        C1090990eO6 c1090990eO6 = LJIL().o;
        if (c1090990eO6 != null && (newFaceSticker = c1090990eO6.LIZ) != null) {
            IProfileService iProfileServiceLIZ = ProfileServiceImpl.LIZ();
            User userLIZJ = C10W6.LIZJ();
            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
            if (!iProfileServiceLIZ.isDouyinOfficialEffectArtist(userLIZJ)) {
                arrayList.add(new LPPEffectHideModule(newFaceSticker));
                arrayList.add(new LPPEffectPinModule(newFaceSticker));
            }
            if (ToolsDetailServiceImpl.LJJIJIIJI().LJIIIZ() && newFaceSticker.hasDynamicCover()) {
                LPPEffectCoverModule lPPEffectCoverModule = new LPPEffectCoverModule();
                lPPEffectCoverModule.g = getAweme();
                lPPEffectCoverModule.h = newFaceSticker;
                arrayList.add(lPPEffectCoverModule);
            }
        }
        C1090990eO6 c1090990eO62 = LJIL().o;
        if (c1090990eO62 != null && (materialStruct = c1090990eO62.LIZIZ) != null) {
            arrayList.add(new LPPTemplateHideModule(materialStruct));
            arrayList.add(new LPPTemplatePinModule(materialStruct));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LPPTemplateEffectFCModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_TEMPLATE_EFFECT_FC;
    }
}
