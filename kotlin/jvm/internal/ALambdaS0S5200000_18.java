package kotlin.jvm.internal;

import X.C2268221DjV;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS0S5200000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S5200000_18 aLambdaS0S5200000_18, Object obj) {
        Anchor anchor;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS0S5200000_18.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S5200000_18.s2);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S5200000_18.s3);
        creativeMobEvent.appendParam("commerce_data", aLambdaS0S5200000_18.s0);
        creativeMobEvent.appendParam("step_type", aLambdaS0S5200000_18.s4);
        creativeMobEvent.appendParam("fans_count", C2268221DjV.LIZ().getAccountService().getCurUser().getFansCount());
        creativeMobEvent.appendParam("anchor_error", (Integer) aLambdaS0S5200000_18.l6);
        CommerceModel commerceModel = (CommerceModel) aLambdaS0S5200000_18.l5;
        if (commerceModel != null && (anchor = commerceModel.getAnchor()) != null) {
            creativeMobEvent.appendParam("anchor_id", anchor.getId());
            creativeMobEvent.appendParam("anchor_source", anchor.getSource());
            creativeMobEvent.appendParam("anchor_type", anchor.getType());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S5200000_18 aLambdaS0S5200000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS0S5200000_18.s0);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S5200000_18.s1);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S5200000_18.s3);
        creativeMobEvent.appendParam("commerce_data", aLambdaS0S5200000_18.s2);
        creativeMobEvent.appendParam("step_type", aLambdaS0S5200000_18.s4);
        creativeMobEvent.appendParam("fans_count", C2268221DjV.LIZ().getAccountService().getCurUser().getFansCount());
        creativeMobEvent.appendParam("anchor_error", (Integer) aLambdaS0S5200000_18.l5);
        MicroAppModel microAppModel = (MicroAppModel) aLambdaS0S5200000_18.l6;
        if (microAppModel != null) {
            creativeMobEvent.appendParam("anchor_id", microAppModel.getAppId());
            creativeMobEvent.appendParam("anchor_source", microAppModel.getAppTitle());
            creativeMobEvent.appendParam("anchor_type", microAppModel.getAnchorTitle());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S5200000_18 aLambdaS0S5200000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS0S5200000_18.s0);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S5200000_18.s1);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S5200000_18.s3);
        creativeMobEvent.appendParam("commerce_data", aLambdaS0S5200000_18.s2);
        creativeMobEvent.appendParam("step_type", aLambdaS0S5200000_18.s4);
        creativeMobEvent.appendParam("fans_count", C2268221DjV.LIZ().getAccountService().getCurUser().getFansCount());
        creativeMobEvent.appendParam("anchor_error", (Integer) aLambdaS0S5200000_18.l5);
        Mission mission = (Mission) aLambdaS0S5200000_18.l6;
        if (mission != null) {
            creativeMobEvent.appendParam("anchor_id", mission.getId());
            creativeMobEvent.appendParam("anchor_source", mission.getName());
            creativeMobEvent.appendParam("anchor_type", mission.getType());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5200000_18(String str, String str2, String str3, String str4, String str5, Integer num, Mission mission, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s3 = str3;
        this.s2 = str4;
        this.s4 = str5;
        this.l5 = num;
        this.l6 = mission;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5200000_18(String str, String str2, String str3, String str4, String str5, Integer num, MicroAppModel microAppModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s3 = str3;
        this.s2 = str4;
        this.s4 = str5;
        this.l5 = num;
        this.l6 = microAppModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S5200000_18(String str, String str2, String str3, String str4, String str5, Integer num, CommerceModel commerceModel, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s2 = str2;
        this.s3 = str3;
        this.s0 = str4;
        this.s4 = str5;
        this.l6 = num;
        this.l5 = commerceModel;
    }
}
