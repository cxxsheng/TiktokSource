package com.ss.android.ugc.aweme.feed.alien_card.template.test;

import X.C1675270taU;
import X.C1675390tag;
import X.C1675400tah;
import X.C1675410tai;
import X.C1675600tb1;
import X.C2049007td;
import X.C445801hd;
import X.C501010Je4;
import X.C501020Je5;
import X.C501030Je6;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class InHouseTestSubscribeFactory extends AbsAlienCardTemplateHolderFactory {
    public static InHouseTestSubscribeFactory LJIIJJI() {
        return new InHouseTestSubscribeFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.INHOUSE_TEST;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final AbsACTContentModule LIZ() {
        return new InHouseTestSubscribeModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C2049007td LIZIZ() {
        return new C2049007td(AFLambdaS391S0000000_33.get$arr$(108), 2);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C445801hd LIZJ() {
        return new C445801hd(AFLambdaS353S0000000_1.get$arr$(216));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C1675270taU LIZLLL() {
        return new C1675270taU(true, true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 108, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 254, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), AFLambdaS446S0000000_33.get$arr$(23));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C1675390tag LJ() {
        return new C1675390tag(new C1675410tai(AFLambdaS391S0000000_33.get$arr$(114), AFLambdaS391S0000000_33.get$arr$(115), AFLambdaS391S0000000_33.get$arr$(116), AFLambdaS446S0000000_33.get$arr$(25), 40), new C1675400tah(AFLambdaS391S0000000_33.get$arr$(111), AFLambdaS391S0000000_33.get$arr$(112), AFLambdaS391S0000000_33.get$arr$(113), (InHouseTestSubscribeFactory$getActionConfig$4) new Function1<Aweme, Object>() { // from class: com.ss.android.ugc.aweme.feed.alien_card.template.test.InHouseTestSubscribeFactory$getActionConfig$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Aweme aweme) {
                return "https://p9.ecombdimg.com/img/eden-cn/ttpqeh7nupqbfnuhd/tag/14px/flagship.png~tplv-5mmsx3fupr-image.png";
            }
        }, AFLambdaS446S0000000_33.get$arr$(24), 32), 3);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C501030Je6 LJFF() {
        return new C501030Je6(new C501010Je4(AFLambdaS365S0000000_12.get$arr$(266), AFLambdaS353S0000000_1.get$arr$(217), AFLambdaS391S0000000_33.get$arr$(109)), new C501020Je5(AFLambdaS389S0000000_31.get$arr$(100), AFLambdaS353S0000000_1.get$arr$(218), AFLambdaS391S0000000_33.get$arr$(110), 8));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final boolean LJIIJ(Aweme aweme) {
        Set<String> set = C1675600tb1.LIZ;
        return C1675600tb1.LJII(aweme);
    }
}
