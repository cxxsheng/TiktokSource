package kotlin.jvm.internal;

import X.C441201gt;
import X.C971603kF;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.lynx.tasm.LynxLoadMode;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ALambdaS64S0010000_23 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS64S0010000_23 aLambdaS64S0010000_23) {
        if (aLambdaS64S0010000_23.z0) {
            return LynxLoadMode.PRE_PAINTING_DRAW;
        }
        return LynxLoadMode.PRE_PAINTING;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS64S0010000_23 aLambdaS64S0010000_23) {
        if (aLambdaS64S0010000_23.z0) {
            return LynxLoadMode.PRE_PAINTING_DRAW;
        }
        return LynxLoadMode.PRE_PAINTING;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S0010000_23 aLambdaS64S0010000_23) {
        String str;
        if (aLambdaS64S0010000_23.z0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C441201gt.LIZ("groupon_container_nita_preload", str, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS64S0010000_23 aLambdaS64S0010000_23) {
        EventBusWrapper.post(new C971603kF(aLambdaS64S0010000_23.z0));
        NoticeCountServiceImpl.LIZIZ().pullUnReadSocialCountAuto(false, 0);
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if ((validTopActivity instanceof FragmentActivity) && validTopActivity != null) {
            FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
            if (familiarTabService.baseService().LLILZIL()) {
                familiarTabService.refreshTopBar();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0010000_23(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
