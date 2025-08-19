package kotlin.jvm.internal;

import X.AnonymousClass0873;
import X.C08SM;
import X.C091V;
import X.C2274291DtI;
import X.InterfaceC679930Qey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelComponent;
import com.ss.android.ugc.aweme.teen.profile.util.ProfileSubscribeAndBlockHelper;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes45.dex */
public class ALambdaS18S2300000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S2300000_4 aLambdaS18S2300000_4) {
        ProfileSubscribeAndBlockHelper.LIZLLL((Aweme) aLambdaS18S2300000_4.l2, (User) aLambdaS18S2300000_4.l4, (HashMap) aLambdaS18S2300000_4.l3, aLambdaS18S2300000_4.s0, new AnonymousClass0873(aLambdaS18S2300000_4.s1), C08SM.a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S2300000_4 aLambdaS18S2300000_4) {
        JobKt__JobKt.cancel$default((Job) aLambdaS18S2300000_4.l2, "dialog no need show", null, 2, null);
        InterfaceC679930Qey interfaceC679930Qey = ((LoraMultiPortraitSwitchPanelComponent) aLambdaS18S2300000_4.l4).h;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        ((IAIGCLoraService.ICreateModelCallback) aLambdaS18S2300000_4.l3).onSuccess(aLambdaS18S2300000_4.s1, null);
        C091V.LIZJ(aLambdaS18S2300000_4.s0);
        C2274291DtI.LJ((LoraMultiPortraitSwitchPanelComponent) aLambdaS18S2300000_4.l4).finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S2300000_4(Job job, LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent, IAIGCLoraService.ICreateModelCallback iCreateModelCallback, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = job;
        this.l4 = loraMultiPortraitSwitchPanelComponent;
        this.l3 = iCreateModelCallback;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S2300000_4(Aweme aweme, Aweme aweme2, User user, HashMap<String, String> map, String str, String str2) {
        super(0);
        this.$t = str2;
        this.l2 = aweme;
        this.l4 = aweme2;
        this.l3 = user;
        this.s0 = map;
        this.s1 = str;
    }
}
