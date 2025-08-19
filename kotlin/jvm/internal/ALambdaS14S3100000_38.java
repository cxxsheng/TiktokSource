package kotlin.jvm.internal;

import X.C10ZA;
import X.C19314710ac;
import X.C19316010ap;
import X.C19316110aq;
import com.bytedance.android.gamecp.business.instantplay.GameCpInstantPlayService;
import com.bytedance.android.gamecp.business.instantplay.PlayType;
import com.bytedance.android.gamecp.business.instantplay.SchemeLaunchStatus;
import com.ss.android.ugc.aweme.bizlogic.follow.remindback.RemindFollowBackManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS214S1100000_38;

/* loaded from: classes33.dex */
public class ALambdaS14S3100000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S3100000_38 aLambdaS14S3100000_38, Object obj) {
        SchemeLaunchStatus schemeLaunchStatus;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        GameCpInstantPlayService gameCpInstantPlayService = (GameCpInstantPlayService) aLambdaS14S3100000_38.l3;
        PlayType playType = PlayType.TEAM_PLAY;
        String str = aLambdaS14S3100000_38.s1;
        String str2 = aLambdaS14S3100000_38.s2;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = aLambdaS14S3100000_38.s0;
        SchemeLaunchStatus.Companion.getClass();
        if (zBooleanValue) {
            schemeLaunchStatus = SchemeLaunchStatus.SCHEME_LAUNCH_SUCCESS;
        } else {
            schemeLaunchStatus = SchemeLaunchStatus.SCHEME_LAUNCH_FAILED;
        }
        gameCpInstantPlayService.LIZ(playType, str, str2, str3, schemeLaunchStatus);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S3100000_38 aLambdaS14S3100000_38, Object obj) {
        C19314710ac build = (C19314710ac) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = aLambdaS14S3100000_38.s0;
        build.LIZIZ = new ALambdaS869S0100000_38((C10ZA) aLambdaS14S3100000_38.l3, 630);
        final C10ZA c10za = (C10ZA) aLambdaS14S3100000_38.l3;
        final String str = aLambdaS14S3100000_38.s2;
        final String str2 = aLambdaS14S3100000_38.s1;
        build.LIZJ = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.profile.ui.action.ProfileRemindFollowBackAction$showRemindDialog$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                String uid;
                String str4 = str3;
                C10ZA c10za2 = c10za;
                String str5 = str;
                String str6 = str2;
                RelationService.INSTANCE.promoteService().LIZJ();
                RemindFollowBackManager remindFollowBackManager = RemindFollowBackManager.LIZ;
                C19316010ap c19316010ap = new C19316010ap();
                User user = c10za2.c;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                c19316010ap.LIZ = uid;
                c19316010ap.LIZJ = 43;
                c19316010ap.LIZIZ = str4;
                c19316010ap.LIZLLL = new ALambdaS214S1100000_38(c10za2, str5, 3);
                c19316010ap.LJ = new ALambdaS214S1100000_38(c10za2, str6, 4);
                remindFollowBackManager.LIZJ(new C19316110aq(c19316010ap));
                C10ZA.LIZJ(c10za, "send");
                return Unit.INSTANCE;
            }
        };
        build.LIZLLL = new ALambdaS869S0100000_38((C10ZA) aLambdaS14S3100000_38.l3, 631);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S3100000_38(GameCpInstantPlayService gameCpInstantPlayService, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = gameCpInstantPlayService;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S3100000_38(String str, C10ZA c10za, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = c10za;
        this.s2 = str2;
        this.s1 = str3;
    }
}
