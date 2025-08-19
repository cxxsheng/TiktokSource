package kotlin.jvm.internal;

import X.AbstractC380560EpH;
import X.C1830460xcn;
import X.C398470Fd4;
import X.InterfaceC379550Ene;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberDetailFragment;
import com.ss.android.ugc.aweme.usercenter.experiment.LocalDataCenterSettings;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataMultiSyncTask;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ALambdaS6S0600000_8 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0600000_8 aLambdaS6S0600000_8) {
        if (((Ref.BooleanRef) aLambdaS6S0600000_8.l0).element && ((Ref.BooleanRef) aLambdaS6S0600000_8.l3).element) {
            if (((Ref.BooleanRef) aLambdaS6S0600000_8.l1).element && ((Ref.BooleanRef) aLambdaS6S0600000_8.l4).element) {
                GroupMemberDetailFragment groupMemberDetailFragment = (GroupMemberDetailFragment) aLambdaS6S0600000_8.l5;
                groupMemberDetailFragment.hideRequestLoading();
                FragmentActivity activity = groupMemberDetailFragment.getActivity();
                if (activity != null) {
                    activity.setResult(221);
                }
                FragmentActivity activity2 = groupMemberDetailFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                EventBusWrapper.post(new C1830460xcn(RefreshFrom.REMOVE_MEMBER.getValue(), groupMemberDetailFragment.f10702t, null));
            } else {
                GroupMemberDetailFragment groupMemberDetailFragment2 = (GroupMemberDetailFragment) aLambdaS6S0600000_8.l5;
                IMError iMError = (IMError) ((Ref.ObjectRef) aLambdaS6S0600000_8.l2).element;
                groupMemberDetailFragment2.hideRequestLoading();
                C398470Fd4.LIZJ(groupMemberDetailFragment2.getContext(), iMError, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0600000_8 aLambdaS6S0600000_8) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS6S0600000_8.l4;
        UCDataMultiSyncTask uCDataMultiSyncTask = (UCDataMultiSyncTask) aLambdaS6S0600000_8.l5;
        ALambdaS282S0300000_8 aLambdaS282S0300000_8 = new ALambdaS282S0300000_8((List) aLambdaS6S0600000_8.l0, (List<? extends BaseIdlModel>) aLambdaS6S0600000_8.l2, (InterfaceC379550Ene<?, ?>) aLambdaS6S0600000_8.l1, (List<? extends AbstractC380560EpH>) 51);
        int iLIZLLL = LocalDataCenterSettings.LIZ().LIZLLL();
        uCDataMultiSyncTask.getClass();
        booleanRef.element = UCDataMultiSyncTask.LIZIZ(iLIZLLL, aLambdaS282S0300000_8);
        UCDataMultiSyncTask uCDataMultiSyncTask2 = (UCDataMultiSyncTask) aLambdaS6S0600000_8.l5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("overwrite table: ");
        sb.append((UCTable) aLambdaS6S0600000_8.l3);
        sb.append(" succeed? ");
        sb.append(((Ref.BooleanRef) aLambdaS6S0600000_8.l4).element);
        uCDataMultiSyncTask2.LJFF(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0600000_8(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, UCDataMultiSyncTask uCDataMultiSyncTask, UCTable uCTable, List<? extends BaseIdlModel> list, InterfaceC379550Ene<?, ?> interfaceC379550Ene, List<? extends AbstractC380560EpH> list2) {
        super(0);
        this.$t = list2;
        this.l4 = booleanRef;
        this.l5 = booleanRef2;
        this.l3 = uCDataMultiSyncTask;
        this.l0 = uCTable;
        this.l2 = list;
        this.l1 = interfaceC379550Ene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0600000_8(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, GroupMemberDetailFragment groupMemberDetailFragment, Ref.ObjectRef<IMError> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = booleanRef;
        this.l3 = booleanRef2;
        this.l1 = booleanRef3;
        this.l4 = booleanRef4;
        this.l5 = booleanRef5;
        this.l2 = groupMemberDetailFragment;
    }
}
