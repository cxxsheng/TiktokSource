package com.ss.android.ugc.aweme.familiar.sticker.card.creation;

import X.AbstractC1676830td0;
import X.C1332490kfc;
import X.C1350260l8H;
import X.C460360Huh;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.CreationFeedCardMigrate;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CreationFeedCardComponentFactory implements IAlienCardComponentFactory {
    public static final /* synthetic */ int LIZ = 0;

    public static CreationFeedCardComponentFactory LIZJ() {
        return new CreationFeedCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.CREATION;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CreationFeedCardComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!C460360Huh.LIZ()) {
            return false;
        }
        AlienCardTemplateManager.LIZ.getClass();
        if (AlienCardTemplateManager.LJIL(feedParam)) {
            if (Intrinsics.areEqual(CreationFeedCardMigrate.LIZIZ().LIZLLL(), Boolean.TRUE)) {
                return false;
            }
            if (!CreationFeedCardCommonExperiment.LIZ.LIZ() || !C1350260l8H.LJ.LIZJ()) {
                DisableFrequencyControlStrategy.LIZ();
                return false;
            }
        } else {
            if (!Intrinsics.areEqual(feedParam.getEventType(), "homepage_familiar")) {
                return false;
            }
            if ((!CreationFriendsFeedCardCommonExperiment.LIZ.LIZ() || !C1332490kfc.LJ.LIZJ() || !FamiliarTabService.INSTANCE.getFamiliarFeedNonVideoContentControlManager().LIZJ()) && !DisableFamiliarFrequencyControlStrategy.LIZ()) {
                return false;
            }
        }
        return true;
    }
}
