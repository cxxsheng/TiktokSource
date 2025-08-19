package com.ss.android.ugc.aweme.bigcard.viewholder;

import X.C1675390tag;
import X.C2049007td;
import X.C445801hd;
import X.C786302vS;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.SocialBigCardModule;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;

/* loaded from: classes28.dex */
public final class RecUserBigCardTemplateHolderFactory extends AbsAlienCardTemplateHolderFactory {
    public static RecUserBigCardTemplateHolderFactory LJIIJJI() {
        return new RecUserBigCardTemplateHolderFactory();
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
    public final AbsACTContentModule LIZ() {
        return new SocialBigCardModule(AFLambdaS446S0000000_33.get$arr$(10));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C445801hd LIZJ() {
        return new C445801hd(AFLambdaS391S0000000_33.get$arr$(50));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final BusinessIdModel getBusinessId() {
        if (C786302vS.LIZ()) {
            return BusinessIdModel.RECOMMEND_USER_BIG_CARD_V2;
        }
        return BusinessIdModel.RECOMMEND_USER_BIG_CARD;
    }
}
