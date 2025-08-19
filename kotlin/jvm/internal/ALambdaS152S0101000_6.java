package kotlin.jvm.internal;

import X.C0B46;
import X.C644420P9h;
import X.InterfaceC299510Bhq;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public class ALambdaS152S0101000_6 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS152S0101000_6 aLambdaS152S0101000_6) {
        InterfaceC299510Bhq interfaceC299510Bhq;
        if (aLambdaS152S0101000_6.i1 == -1 && (interfaceC299510Bhq = ((C644420P9h) aLambdaS152S0101000_6.l0).LJIIIIZZ) != null) {
            interfaceC299510Bhq.LJFF();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS152S0101000_6 aLambdaS152S0101000_6) {
        Context context;
        if (!SharedPrefHelper.LIZIZ((Context) aLambdaS152S0101000_6.l0).LJ("live.pref.PREF_ANNOUNCE_SEQUENCE_TIP_SHOWN", false) && (context = (Context) aLambdaS152S0101000_6.l0) != null) {
            int i = aLambdaS152S0101000_6.i1;
            try {
                IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
                if (iAnnouncementService != null) {
                    iAnnouncementService.openAnnouncementSequenceTipDialog(new C0B46(context, i));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.AnnounceSequenceTipShowUtil$openAnnounceTipDialog$1$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("AnnounceSequenceTipShowUtil", e.getMessage());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S0101000_6(Context context, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = context;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S0101000_6(int i, C644420P9h c644420P9h, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c644420P9h;
    }
}
