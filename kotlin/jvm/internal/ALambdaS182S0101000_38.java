package kotlin.jvm.internal;

import X.C10TV;
import X.C10TZ;
import X.C415230G9u;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.panda.bubble.CollectBubbleDotManager;
import com.ss.android.ugc.aweme.profile.ui.commercialize.AvatarDecorationEntryDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class ALambdaS182S0101000_38 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS182S0101000_38 aLambdaS182S0101000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AvatarDecorationEntryDelegate) aLambdaS182S0101000_38.l0).b, aLambdaS182S0101000_38.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS182S0101000_38 aLambdaS182S0101000_38) {
        C415230G9u.LIZ("一级收藏tab气泡红点 走到click");
        C10TZ c10tz = ((CollectBubbleDotManager) aLambdaS182S0101000_38.l0).LIZ;
        int i = aLambdaS182S0101000_38.i1;
        c10tz.getClass();
        C10TV c10tvLIZLLL = c10tz.LIZLLL(PandaTabLayout.class);
        if (c10tvLIZLLL != null) {
            c10tvLIZLLL.LJJIL().LIZLLL.LIZ = i;
        }
        C10TZ c10tz2 = ((CollectBubbleDotManager) aLambdaS182S0101000_38.l0).LIZ;
        c10tz2.getClass();
        PandaTabLayout pandaTabLayout = (PandaTabLayout) c10tz2.LIZLLL(PandaTabLayout.class);
        if (pandaTabLayout != null) {
            pandaTabLayout.LJZI(16);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS182S0101000_38(CollectBubbleDotManager collectBubbleDotManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = collectBubbleDotManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS182S0101000_38(AvatarDecorationEntryDelegate avatarDecorationEntryDelegate, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = avatarDecorationEntryDelegate;
        this.i1 = i;
    }
}
