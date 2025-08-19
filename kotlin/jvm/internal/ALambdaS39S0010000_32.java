package kotlin.jvm.internal;

import X.C1643570slM;
import X.InterfaceC1162304Zu;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.interactivity.InteractivityContext;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS39S0010000_32 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0010000_32(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0010000_32 aLambdaS39S0010000_32, Object obj) {
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (aLambdaS39S0010000_32.z0) {
            GiftListRepo giftListRepo = GiftListRepo.LIZ;
            C1643570slM c1643570slM = (C1643570slM) extraResponse.LIZJ;
            giftListRepo.getClass();
            GiftListRepo.LIZLLL(c1643570slM);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S0010000_32 aLambdaS39S0010000_32, Object obj) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        InteractivityContext interactivityContext = (InteractivityContext) obj;
        if (interactivityContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactivityContext.l.LIZ(interactivityContext, InteractivityPlatformContext.f6564O[10])) != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(aLambdaS39S0010000_32.z0));
        }
        return Unit.INSTANCE;
    }
}
