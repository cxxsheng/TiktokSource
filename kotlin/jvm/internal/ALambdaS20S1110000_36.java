package kotlin.jvm.internal;

import X.C1857810yKu;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.mob.GenericTemplateMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS20S1110000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S1110000_36 aLambdaS20S1110000_36, Object obj) {
        ((GroupInfoEditFragment) aLambdaS20S1110000_36.l1).FV((Integer) obj, aLambdaS20S1110000_36.s0, aLambdaS20S1110000_36.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S1110000_36 aLambdaS20S1110000_36, Object obj) {
        ((GroupInfoEditFragment) aLambdaS20S1110000_36.l1).FV((Integer) obj, aLambdaS20S1110000_36.s0, aLambdaS20S1110000_36.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S1110000_36 aLambdaS20S1110000_36, Object obj) {
        int followerStatus;
        C1857810yKu setState = (C1857810yKu) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        IMUser fromUser = ((FollowTopBarLogic) aLambdaS20S1110000_36.l1).currentSessionInfo.getFromUser();
        if (fromUser != null) {
            followerStatus = fromUser.getFollowerStatus();
        } else {
            followerStatus = 0;
        }
        String str = aLambdaS20S1110000_36.s0;
        if (str == null) {
            str = "";
        }
        return C1857810yKu.LIZIZ(setState, false, 0, followerStatus, str, aLambdaS20S1110000_36.z2, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S1110000_36 aLambdaS20S1110000_36, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((GenericTemplateMobHelper) aLambdaS20S1110000_36.l1).LJIJJ(aLambdaS20S1110000_36.s0).builder());
        creativeMobEvent.appendParam("data_ready", Boolean.valueOf(aLambdaS20S1110000_36.z2));
        creativeMobEvent.appendParam("is_first_open", Boolean.valueOf(((GenericTemplateMobHelper) aLambdaS20S1110000_36.l1).LJI));
        creativeMobEvent.appendParam("mv_source", ((GenericTemplateMobHelper) aLambdaS20S1110000_36.l1).LJIJJLI(null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1110000_36(GenericTemplateMobHelper genericTemplateMobHelper, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = genericTemplateMobHelper;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1110000_36(GroupInfoEditFragment groupInfoEditFragment, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupInfoEditFragment;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1110000_36(FollowTopBarLogic followTopBarLogic, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = followTopBarLogic;
        this.s0 = str;
        this.z2 = z;
    }
}
