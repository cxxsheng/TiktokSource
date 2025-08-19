package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent;
import com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.manager.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS0S1321000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i6;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1321000_34 aLambdaS0S1321000_34, Object obj) {
        List groupTotalMemberList = (List) obj;
        Intrinsics.checkNotNullParameter(groupTotalMemberList, "groupTotalMemberList");
        IMLog.i("callback member list");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS0S1321000_34.l2;
        if (!booleanRef.element) {
            booleanRef.element = true;
            GroupMemberTagManager groupMemberTagManager = GroupMemberTagManager.LIZ;
            String str = aLambdaS0S1321000_34.s0;
            GroupMemberTagComponent groupMemberTagComponent = (GroupMemberTagComponent) aLambdaS0S1321000_34.l3;
            long j = groupMemberTagComponent.o;
            long j2 = groupMemberTagComponent.p;
            long j3 = groupMemberTagComponent.q;
            ALambdaS2S0321000_34 aLambdaS2S0321000_34 = new ALambdaS2S0321000_34(groupMemberTagComponent, (GroupMemberTagComponent) aLambdaS0S1321000_34.z5, (boolean) aLambdaS0S1321000_34.i6, (int) aLambdaS0S1321000_34.z4, (boolean) groupTotalMemberList, (List<? extends IMMember>) aLambdaS0S1321000_34.l1, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 0);
            groupMemberTagManager.getClass();
            GroupMemberTagManager.LIZ(str, j, j2, j3, aLambdaS2S0321000_34);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1321000_34 aLambdaS0S1321000_34, Object obj) {
        List groupTotalMemberList = (List) obj;
        Intrinsics.checkNotNullParameter(groupTotalMemberList, "groupTotalMemberList");
        IMLog.i("callback member list");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS0S1321000_34.l2;
        if (!booleanRef.element) {
            booleanRef.element = true;
            GroupMemberTagManager groupMemberTagManager = GroupMemberTagManager.LIZ;
            String str = aLambdaS0S1321000_34.s0;
            GroupMemberTagComponent2 groupMemberTagComponent2 = (GroupMemberTagComponent2) aLambdaS0S1321000_34.l3;
            long j = groupMemberTagComponent2.n;
            long j2 = groupMemberTagComponent2.o;
            long j3 = groupMemberTagComponent2.p;
            ALambdaS2S0321000_34 aLambdaS2S0321000_34 = new ALambdaS2S0321000_34(groupMemberTagComponent2, (GroupMemberTagComponent2) aLambdaS0S1321000_34.z5, (boolean) aLambdaS0S1321000_34.i6, (int) aLambdaS0S1321000_34.z4, (boolean) groupTotalMemberList, (List<? extends IMMember>) aLambdaS0S1321000_34.l1, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 1);
            groupMemberTagManager.getClass();
            GroupMemberTagManager.LIZ(str, j, j2, j3, aLambdaS2S0321000_34);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1321000_34(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, String str, GroupMemberTagComponent2 groupMemberTagComponent2, boolean z, int i, boolean z2, Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = booleanRef;
        this.s0 = booleanRef2;
        this.l3 = str;
        this.z5 = groupMemberTagComponent2;
        this.i6 = z ? 1 : 0;
        this.z4 = i;
        this.l1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1321000_34(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, String str, GroupMemberTagComponent groupMemberTagComponent, boolean z, int i, boolean z2, Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l2 = booleanRef;
        this.s0 = booleanRef2;
        this.l3 = str;
        this.z5 = groupMemberTagComponent;
        this.i6 = z ? 1 : 0;
        this.z4 = i;
        this.l1 = z2;
    }
}
