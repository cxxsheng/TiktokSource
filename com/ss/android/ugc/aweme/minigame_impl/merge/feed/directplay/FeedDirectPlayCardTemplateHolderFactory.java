package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import X.C1675270taU;
import X.C1675390tag;
import X.C1675400tah;
import X.C1675410tai;
import X.C1676200tbz;
import X.C1676310tcA;
import X.C2049007td;
import X.C501010Je4;
import X.C501020Je5;
import X.C501030Je6;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTCustomContentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class FeedDirectPlayCardTemplateHolderFactory extends AbsAlienCardTemplateHolderFactory {
    public static FeedDirectPlayCardTemplateHolderFactory LJIIJJI() {
        return new FeedDirectPlayCardTemplateHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.FEED_MINIGAME;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final AbsACTCustomContentModule LJII() {
        return new FeedDirectPlayTryFinishModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final AbsACTCustomContentModule LJIIIIZZ() {
        return new FeedDirectPlayCustomAboveTitleModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.IAlienCardTemplateHolderFactory
    public final AbsACTContentModule LIZ() {
        return new FeedDirectPlayCardModule(AFLambdaS391S0000000_33.get$arr$(180));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C2049007td LIZIZ() {
        return new C2049007td(AFLambdaS365S0000000_12.get$arr$(525), (FeedDirectPlayCardTemplateHolderFactory$getACTBottomTipsConfig$2) new Function1<Aweme, Integer>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardTemplateHolderFactory$getACTBottomTipsConfig$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Aweme aweme) {
                try {
                    return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTBottomTipsConfig$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C1675270taU LIZLLL() {
        return new C1675270taU(true, true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((Number) FeedDirectPlayGameUiConfigSettings.LIZ().LJJJI.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((Number) FeedDirectPlayGameUiConfigSettings.LIZ().LJJJIL.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), AFLambdaS446S0000000_33.get$arr$(34));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C1675390tag LJ() {
        C1675400tah c1675400tah = new C1675400tah(AFLambdaS391S0000000_33.get$arr$(171), AFLambdaS391S0000000_33.get$arr$(172), AFLambdaS391S0000000_33.get$arr$(173), AFLambdaS391S0000000_33.get$arr$(174), AFLambdaS446S0000000_33.get$arr$(35), AFLambdaS387S0000000_29.get$arr$(148));
        return new C1675390tag(AFLambdaS353S0000000_1.get$arr$(340), AFLambdaS353S0000000_1.get$arr$(341), new C1675410tai(AFLambdaS391S0000000_33.get$arr$(175), AFLambdaS391S0000000_33.get$arr$(176), AFLambdaS391S0000000_33.get$arr$(177), AFLambdaS391S0000000_33.get$arr$(170), new ALambdaS970S0100000_33(this, 50), AFLambdaS387S0000000_29.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), c1675400tah);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final C501030Je6 LJFF() {
        return new C501030Je6(new C501010Je4(AFLambdaS353S0000000_1.get$arr$(342), AFLambdaS353S0000000_1.get$arr$(343), AFLambdaS391S0000000_33.get$arr$(178)), new C501020Je5(AFLambdaS353S0000000_1.get$arr$(344), AFLambdaS353S0000000_1.get$arr$(345), AFLambdaS391S0000000_33.get$arr$(179), AFLambdaS417S0000000_4.get$arr$(80)));
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final boolean LJIIJ(Aweme aweme) {
        return Intrinsics.areEqual(FeedDirectPlayGameConfig.LIZ().LIZJ(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory
    public final Map LJI(Aweme aweme, String eventName) {
        String aid;
        Object obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C1676200tbz c1676200tbzLJIILL = C1676310tcA.LJIILL(aid);
        if (c1676200tbzLJIILL != null && c1676200tbzLJIILL.LIZ()) {
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            C1676200tbz c1676200tbzLJIILL2 = C1676310tcA.LJIILL(aid2);
            if (c1676200tbzLJIILL2 == null || (obj = ((HashMap) c1676200tbzLJIILL2.LIZLLL.LIZLLL).get("show_type")) == null) {
                obj = "feed";
            }
            map.put("show_type", obj);
        }
        return map;
    }
}
