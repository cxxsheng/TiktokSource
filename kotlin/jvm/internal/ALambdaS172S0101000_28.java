package kotlin.jvm.internal;

import X.C1318760kJT;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS172S0101000_28 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS172S0101000_28 aLambdaS172S0101000_28) {
        DayTimeManagerDialogFragment dayTimeManagerDialogFragment = (DayTimeManagerDialogFragment) aLambdaS172S0101000_28.l0;
        BaseTimeManagerDialogFragment.reportDialogClickEvent$default(dayTimeManagerDialogFragment, "2", dayTimeManagerDialogFragment.enterFrom, null, null, Integer.valueOf(aLambdaS172S0101000_28.i1), 12, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS172S0101000_28 aLambdaS172S0101000_28) {
        DayTimeManagerDialogFragment dayTimeManagerDialogFragment = (DayTimeManagerDialogFragment) aLambdaS172S0101000_28.l0;
        BaseTimeManagerDialogFragment.reportDialogClickEvent$default(dayTimeManagerDialogFragment, ProfileManager.VERSION, dayTimeManagerDialogFragment.enterFrom, null, Integer.valueOf(aLambdaS172S0101000_28.i1), null, 20, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS172S0101000_28 aLambdaS172S0101000_28) {
        DmtTabLayout.Tab tabAt = ((DmtTabLayout) aLambdaS172S0101000_28.l0).getTabAt(aLambdaS172S0101000_28.i1 - 1);
        if (tabAt != null) {
            tabAt.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS172S0101000_28 aLambdaS172S0101000_28) {
        BaseHalfPopupDialogFragment baseHalfPopupDialogFragment = (BaseHalfPopupDialogFragment) aLambdaS172S0101000_28.l0;
        BaseTimeManagerDialogFragment.reportDialogClickEvent$default(baseHalfPopupDialogFragment, "2", baseHalfPopupDialogFragment.getEnterFrom(), ((BaseHalfPopupDialogFragment) aLambdaS172S0101000_28.l0).styleDesc(), null, Integer.valueOf(aLambdaS172S0101000_28.i1), 8, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS172S0101000_28 aLambdaS172S0101000_28) {
        BaseHalfPopupDialogFragment baseHalfPopupDialogFragment = (BaseHalfPopupDialogFragment) aLambdaS172S0101000_28.l0;
        BaseTimeManagerDialogFragment.reportDialogClickEvent$default(baseHalfPopupDialogFragment, ProfileManager.VERSION, baseHalfPopupDialogFragment.getEnterFrom(), ((BaseHalfPopupDialogFragment) aLambdaS172S0101000_28.l0).styleDesc(), Integer.valueOf(aLambdaS172S0101000_28.i1), null, 16, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS172S0101000_28 aLambdaS172S0101000_28) {
        int iIntValue;
        Integer num;
        C1318760kJT c1318760kJT = ((TeenFeedViewHolder) aLambdaS172S0101000_28.l0).z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Integer.valueOf(aLambdaS172S0101000_28.i1), "on_page_selected");
        }
        TeenFeedViewHolder teenFeedViewHolder = (TeenFeedViewHolder) aLambdaS172S0101000_28.l0;
        View view = teenFeedViewHolder.f12916Y;
        C1318760kJT c1318760kJT2 = teenFeedViewHolder.z;
        if (c1318760kJT2 != null && (num = (Integer) c1318760kJT2.get("seek_bar_visibility")) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 8;
        }
        view.setVisibility(iIntValue);
        ((TeenFeedViewHolder) aLambdaS172S0101000_28.l0).LJJIJL();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0101000_28(TeenFeedViewHolder teenFeedViewHolder, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = teenFeedViewHolder;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0101000_28(DmtTabLayout dmtTabLayout, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = dmtTabLayout;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0101000_28(DayTimeManagerDialogFragment dayTimeManagerDialogFragment, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = dayTimeManagerDialogFragment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0101000_28(BaseHalfPopupDialogFragment baseHalfPopupDialogFragment, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = baseHalfPopupDialogFragment;
        this.i1 = i;
    }
}
