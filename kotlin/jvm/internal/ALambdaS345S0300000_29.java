package kotlin.jvm.internal;

import X.C0JZ8;
import X.C1388100m7J;
import X.C1388180m7R;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.memories.FlashbackEntranceCategory;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.memories.flashback.FlashbackEntranceViewHolder;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes24.dex */
public class ALambdaS345S0300000_29 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS345S0300000_29 aLambdaS345S0300000_29, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        ((LocalMemoryHelperImpl) aLambdaS345S0300000_29.l2).showPermissionForbidDialog((FragmentActivity) aLambdaS345S0300000_29.l0, new ALambdaS832S0100000_1((Function1) aLambdaS345S0300000_29.l1, (Function1<? super Boolean, Unit>) 342));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS345S0300000_29 aLambdaS345S0300000_29, Object obj, Object obj2) {
        View v = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((Function0) aLambdaS345S0300000_29.l1).invoke();
        boolean z = true;
        IExternalService.Companion.asyncSpi(null).execute(AFLambdaS365S0000000_12.get$arr$(496));
        boolean zCheckLocalMemoryPermission = C0JZ8.LIZ().checkLocalMemoryPermission(((FlashbackEntranceViewHolder) aLambdaS345S0300000_29.l2).itemView.getContext());
        C1388180m7R c1388180m7R = (C1388180m7R) aLambdaS345S0300000_29.l0;
        if (c1388180m7R.LIZJ == FlashbackEntranceCategory.DEFAULT) {
            z = false;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_close_flashback_function", C1388100m7J.LIZ(z, c1388180m7R.LJ, zCheckLocalMemoryPermission, c1388180m7R).builder(), "com.ss.android.ugc.aweme.profile.memories.MemoriesMob", "com.ss.android.ugc.aweme.profile.memories.MemoriesMob", "mobFlashbackEntranceClose", "(ZIZLcom/ss/android/ugc/aweme/memories/FlashbackEntranceData;)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS345S0300000_29(LocalMemoryHelperImpl localMemoryHelperImpl, LocalMemoryHelperImpl localMemoryHelperImpl2, FragmentActivity fragmentActivity, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = localMemoryHelperImpl;
        this.l0 = localMemoryHelperImpl2;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS345S0300000_29(Function0 function0, Function0<Unit> function02, FlashbackEntranceViewHolder flashbackEntranceViewHolder, C1388180m7R c1388180m7R) {
        super(2);
        this.$t = c1388180m7R;
        this.l1 = function0;
        this.l2 = function02;
        this.l0 = flashbackEntranceViewHolder;
    }
}
