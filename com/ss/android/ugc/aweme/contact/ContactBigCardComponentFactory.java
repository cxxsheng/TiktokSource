package com.ss.android.ugc.aweme.contact;

import X.AbstractC1676830td0;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.contact.experiment.FeedInsertContactPermissionCardFrequency;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ContactBigCardComponentFactory implements IAlienCardComponentFactory {
    public static ContactBigCardComponentFactory LIZJ() {
        return new ContactBigCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_START;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.CONTACTS_BIG_CARD;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final AbstractC1676830td0 LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContactBigCardComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.component.IAlienCardComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (((Number) FeedInsertContactPermissionCardFrequency.LIZLLL.getValue()).longValue() > 0) {
            AlienCardTemplateManager.LIZ.getClass();
            if (AlienCardTemplateManager.LJIL(feedParam)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
