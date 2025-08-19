package kotlin.jvm.internal;

import X.C1050920dLT;
import X.C14FR;
import X.C1HOU;
import X.C801500VPl;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.openplatform.auth.AuthUIHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.LabelCandidate;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes36.dex */
public class ALambdaS616S0200000_40 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS616S0200000_40(C1HOU c1hou, GameStickerInfo gameStickerInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1hou;
        this.l0 = gameStickerInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS616S0200000_40(AuthUIHelper authUIHelper, C801500VPl c801500VPl, int i) {
        super(2);
        this.$t = i;
        this.l1 = authUIHelper;
        this.l0 = c801500VPl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS616S0200000_40 aLambdaS616S0200000_40, Object obj, Object obj2) {
        C14FR invoke = (C14FR) obj;
        LabelCandidate it = (LabelCandidate) obj2;
        Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
        Intrinsics.checkNotNullParameter(it, "it");
        invoke.LIZJ((CommonFeedTagManager) aLambdaS616S0200000_40.l1, it, (C1050920dLT) aLambdaS616S0200000_40.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS616S0200000_40(CommonFeedTagManager commonFeedTagManager, C1050920dLT c1050920dLT, int i) {
        super(2);
        this.$t = i;
        this.l1 = commonFeedTagManager;
        this.l0 = c1050920dLT;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS616S0200000_40 aLambdaS616S0200000_40, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1HOU c1hou = (C1HOU) aLambdaS616S0200000_40.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshComponent success code:");
        sb.append(iIntValue);
        sb.append(" msg:");
        sb.append(msg);
        c1hou.LJIILJJIL(StringBuilderCache.release(sb));
        ((C1HOU) aLambdaS616S0200000_40.l1).LJIILL((GameStickerInfo) aLambdaS616S0200000_40.l0, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS616S0200000_40 aLambdaS616S0200000_40, Object obj, Object obj2) {
        FragmentActivity fragmentActivity;
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((AuthUIHelper) aLambdaS616S0200000_40.l1).LJ((C801500VPl) aLambdaS616S0200000_40.l0);
        } else if (str != null && StringUtilsKt.isNonNullOrEmpty(str) && (fragmentActivity = ((AuthUIHelper) aLambdaS616S0200000_40.l1).LIZ.e.get()) != null) {
            DmtToast.makeNeutralToast(fragmentActivity.getApplicationContext(), str).show();
        }
        return Unit.INSTANCE;
    }
}
