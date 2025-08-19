package com.ss.android.ugc.aweme.feed.alien_card.template.test;

import X.C1675270taU;
import X.C1675390tag;
import X.C1675400tah;
import X.C1675410tai;
import X.C1675600tb1;
import X.C2049007td;
import X.C445801hd;
import X.C501030Je6;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;

/* loaded from: classes28.dex */
public final class InHouseTestFactory extends AbsAlienCardTemplateHolderFactory {
    public static InHouseTestFactory LJIIJJI() {
        return new InHouseTestFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C1675270taU LIZLLL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C501030Je6 LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.INHOUSE_TEST;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final AbsACTContentModule LIZ() {
        return new InHouseTestModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C2049007td LIZIZ() {
        return new C2049007td(AFLambdaS391S0000000_33.get$arr$(102), 2);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C445801hd LIZJ() {
        return new C445801hd(AFLambdaS353S0000000_1.get$arr$(215));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C1675390tag LJ() {
        return new C1675390tag(new C1675410tai(AFLambdaS391S0000000_33.get$arr$(106), AFLambdaS391S0000000_33.get$arr$(107), null, null, 60), new C1675400tah(AFLambdaS391S0000000_33.get$arr$(103), AFLambdaS391S0000000_33.get$arr$(104), AFLambdaS391S0000000_33.get$arr$(105), (Function1) null, AFLambdaS446S0000000_33.get$arr$(22), 40), 3);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final boolean LJIIJ(Aweme aweme) {
        Set<String> set = C1675600tb1.LIZ;
        return !C1675600tb1.LJII(aweme);
    }
}
