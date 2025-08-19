package kotlin.jvm.internal;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager;
import com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class ALambdaS27S0410000_33 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0410000_33 aLambdaS27S0410000_33) {
        Fragment fragment = (Fragment) aLambdaS27S0410000_33.l1;
        if (fragment != null && !fragment.isDetached() && ((Fragment) aLambdaS27S0410000_33.l1).getActivity() != null) {
            ((AsyncQUIManager) aLambdaS27S0410000_33.l3).LIZ.init((QUIModule) aLambdaS27S0410000_33.l2, (Context) aLambdaS27S0410000_33.l0, (Fragment) aLambdaS27S0410000_33.l1, aLambdaS27S0410000_33.z4);
            TopViewFeedModuleDelayOpt.LIZJ((Fragment) aLambdaS27S0410000_33.l1, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0410000_33 aLambdaS27S0410000_33) {
        Fragment fragment = (Fragment) aLambdaS27S0410000_33.l1;
        if (fragment != null && !fragment.isDetached() && ((Fragment) aLambdaS27S0410000_33.l1).getActivity() != null) {
            ((AsyncQUIManager) aLambdaS27S0410000_33.l3).LIZ.init((QUIModule) aLambdaS27S0410000_33.l2, (Context) aLambdaS27S0410000_33.l0, (Fragment) aLambdaS27S0410000_33.l1, aLambdaS27S0410000_33.z4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0410000_33(Fragment fragment, AsyncQUIManager asyncQUIManager, QUIModule qUIModule, Context context, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragment;
        this.l3 = asyncQUIManager;
        this.l2 = qUIModule;
        this.l0 = context;
        this.z4 = z;
    }
}
