package com.ss.android.ugc.aweme.contact;

import X.C1675390tag;
import X.C2049007td;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.SocialBigCardModule;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;

/* loaded from: classes28.dex */
public final class ContactBigCardTemplateHolderFactory extends AbsAlienCardTemplateHolderFactory {
    public static ContactBigCardTemplateHolderFactory LJIIJJI() {
        return new ContactBigCardTemplateHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C2049007td LIZIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C1675390tag LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.CONTACTS_BIG_CARD;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final AbsACTContentModule LIZ() {
        return new SocialBigCardModule(AFLambdaS446S0000000_33.get$arr$(20));
    }
}
