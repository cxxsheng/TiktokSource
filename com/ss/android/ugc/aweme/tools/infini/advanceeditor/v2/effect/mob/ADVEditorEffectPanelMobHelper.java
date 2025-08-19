package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob;

import X.C0SRQ;
import X.C725220SQb;
import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS117S1200000_36;
import kotlin.jvm.internal.ALambdaS13S3100000_36;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS27S2200000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ADVEditorEffectPanelMobHelper extends GenericEffectPanelMobHelper {
    @Override // com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper
    public final void LJIILJJIL(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C0SRQ.LIZIZ(this.a, eventMapBuilder);
    }

    public final void LJIIZILJ(EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel) {
        CreativeMonitorExperiment.LJII("apply_video", new ALambdaS509S0200000_36(this, editPageAdvanceEditEffectMobModel, 91));
    }

    public final void LJIJ(EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel) {
        CreativeMonitorExperiment.LJII("apply_section", new ALambdaS509S0200000_36(this, editPageAdvanceEditEffectMobModel, 92));
    }

    public static String LJJI(ADVEditorEffectApplyType aDVEditorEffectApplyType) {
        int i = C725220SQb.LIZ[aDVEditorEffectApplyType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "画面";
        }
        return "人物";
    }

    public final void LJIJJLI(EditPageAdvanceEditEffectMobModel mobModel) {
        Intrinsics.checkNotNullParameter(mobModel, "mobModel");
        CreativeMonitorExperiment.LJII("effect_copy", new ALambdaS509S0200000_36(this, mobModel, 93));
    }

    public final void LJIL(Effect curEffect) {
        Intrinsics.checkNotNullParameter(curEffect, "curEffect");
        CreativeMonitorExperiment.LJII("change_for", new ALambdaS509S0200000_36(this, curEffect, 94));
    }

    public final void LJIJJ(Effect effect, String str) {
        CreativeMonitorExperiment.LJII("cancel_effect", new ALambdaS117S1200000_36(this, str, effect, 10));
    }

    public final void LJJ(Effect effect, String str) {
        CreativeMonitorExperiment.LJII("save_effect", new ALambdaS117S1200000_36(this, str, effect, 11));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorEffectPanelMobHelper(CreationData model, IGenericEffectDataManager genericEffectDataManager) {
        super(model, genericEffectDataManager, null, "");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(genericEffectDataManager, "genericEffectDataManager");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper, com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob, com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void mobTabClick(String categoryKey, String str) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        CreativeMonitorExperiment.LJII("click_effect_category_tab", new ALambdaS161S1100000_36(this, str, 22));
    }

    public final void LJIJI(String str, String str2, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("effect_delete", new ALambdaS13S3100000_36(this, str2, str, enterMethod, 1));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper, com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIJ(Effect effect, boolean z, String str, String enterMethod, int i, boolean z2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("select_effect", new ALambdaS27S2200000_36(this, effect, enterMethod, str, 1));
    }
}
