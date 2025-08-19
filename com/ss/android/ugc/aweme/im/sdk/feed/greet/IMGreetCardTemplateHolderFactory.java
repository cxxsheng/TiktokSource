package com.ss.android.ugc.aweme.im.sdk.feed.greet;

import X.C1675390tag;
import X.C2049007td;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.IMGreetCardModule;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;

/* loaded from: classes28.dex */
public final class IMGreetCardTemplateHolderFactory extends AbsAlienCardTemplateHolderFactory {
    public static IMGreetCardTemplateHolderFactory LJIIJJI() {
        return new IMGreetCardTemplateHolderFactory();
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
        return BusinessIdModel.IM_GREET_CARD;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final AbsACTContentModule LIZ() {
        return new IMGreetCardModule(AFLambdaS391S0000000_33.get$arr$(BalanceExecutionNormalLow.ID));
    }
}
